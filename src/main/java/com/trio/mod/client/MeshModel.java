package com.trio.mod.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.trio.mod.TrioMod;
import com.trio.mod.TrioMonster;
import net.minecraft.client.model.EntityModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * Renders a smooth triangle mesh (assets/trio/meshes/<id>.bin) instead of a blocky Minecraft model.
 * Mesh coordinates: +x = entity left, +y = up, +z = forward, units = blocks.
 */
public class MeshModel extends EntityModel<TrioMonster> {
    private static final class Group {
        String name;
        String anim;
        float px, py, pz;
        boolean followsHead;
        int verts;
        float[] data; // 8 floats per vertex: x y z u v nx ny nz
        float pitch, yaw;
    }

    private final List<Group> groups = new ArrayList<>();
    private final float legAmp;
    private float headPitch, headYaw;
    private float hpx, hpy, hpz;

    public MeshModel(ResourceManager manager, String id, float legAmp) {
        this.legAmp = legAmp;
        ResourceLocation loc = new ResourceLocation(TrioMod.MODID, "meshes/" + id + ".bin");
        try (InputStream in = manager.getResourceOrThrow(loc).open();
             DataInputStream din = new DataInputStream(new BufferedInputStream(in))) {
            int count = din.readInt();
            for (int i = 0; i < count; i++) {
                Group g = new Group();
                g.name = din.readUTF();
                g.anim = din.readUTF();
                g.px = din.readFloat();
                g.py = din.readFloat();
                g.pz = din.readFloat();
                g.followsHead = din.readBoolean();
                g.verts = din.readInt(); // number of vertices
                g.data = new float[g.verts * 8];
                for (int k = 0; k < g.data.length; k++) {
                    g.data[k] = din.readFloat();
                }
                if (g.anim.equals("head")) {
                    hpx = g.px;
                    hpy = g.py;
                    hpz = g.pz;
                }
                groups.add(g);
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot load mesh " + loc, e);
        }
    }

    @Override
    public void setupAnim(TrioMonster entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.headYaw = netHeadYaw * 0.017453292F;
        this.headPitch = headPitch * 0.017453292F;
        for (Group g : groups) {
            g.pitch = 0.0F;
            g.yaw = 0.0F;
            switch (g.anim) {
                case "head":
                    g.yaw = this.headYaw;
                    g.pitch = this.headPitch;
                    break;
                case "legA":
                    g.pitch = Mth.cos(limbSwing * 0.6662F) * legAmp * limbSwingAmount;
                    break;
                case "legB":
                    g.pitch = Mth.cos(limbSwing * 0.6662F + 3.1415927F) * legAmp * limbSwingAmount;
                    break;
                case "sway":
                    g.yaw = Mth.sin(ageInTicks * 0.07F) * 0.12F;
                    break;
                case "trunk":
                    g.pitch = Mth.sin(ageInTicks * 0.06F) * 0.12F;
                    break;
                default:
                    break;
            }
        }
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float red, float green, float blue, float alpha) {
        PoseStack.Pose pose = poseStack.last();
        Matrix4f mat = pose.pose();
        Matrix3f nmat = pose.normal();
        float hcp = Mth.cos(headPitch), hsp = Mth.sin(headPitch);
        float hcy = Mth.cos(headYaw), hsy = Mth.sin(headYaw);
        for (Group g : groups) {
            float cp = Mth.cos(g.pitch), sp = Mth.sin(g.pitch);
            float cy = Mth.cos(g.yaw), sy = Mth.sin(g.yaw);
            float[] d = g.data;
            for (int t = 0; t + 2 < g.verts; t += 3) {
                for (int k = 0; k < 4; k++) {
                    int vi = (t + Math.min(k, 2)) * 8;
                    float x = d[vi] - g.px;
                    float y = d[vi + 1] - g.py;
                    float z = d[vi + 2] - g.pz;
                    float nx = d[vi + 5];
                    float ny = d[vi + 6];
                    float nz = d[vi + 7];
                    // own rotation: pitch (y,z) then yaw (x,z)
                    float y1 = y * cp - z * sp;
                    float z1 = y * sp + z * cp;
                    float ny1 = ny * cp - nz * sp;
                    float nz1 = ny * sp + nz * cp;
                    float x2 = x * cy - z1 * sy;
                    float z2 = x * sy + z1 * cy;
                    float nx2 = nx * cy - nz1 * sy;
                    float nz2 = nx * sy + nz1 * cy;
                    x = x2 + g.px;
                    y = y1 + g.py;
                    z = z2 + g.pz;
                    nx = nx2;
                    ny = ny1;
                    nz = nz2;
                    if (g.followsHead) {
                        x -= hpx;
                        y -= hpy;
                        z -= hpz;
                        float hy1 = y * hcp - z * hsp;
                        float hz1 = y * hsp + z * hcp;
                        float hny1 = ny * hcp - nz * hsp;
                        float hnz1 = ny * hsp + nz * hcp;
                        float hx2 = x * hcy - hz1 * hsy;
                        float hz2 = x * hsy + hz1 * hcy;
                        float hnx2 = nx * hcy - hnz1 * hsy;
                        float hnz2 = nx * hsy + hnz1 * hcy;
                        x = hx2 + hpx;
                        y = hy1 + hpy;
                        z = hz2 + hpz;
                        nx = hnx2;
                        ny = hny1;
                        nz = hnz2;
                    }
                    // mesh frame (x left, y up, z forward) -> vanilla entity model frame
                    buffer.vertex(mat, x, 1.501F - y, -z)
                            .color(red, green, blue, alpha)
                            .uv(d[vi + 3], d[vi + 4])
                            .overlayCoords(packedOverlay)
                            .uv2(packedLight)
                            .normal(nmat, nx, -ny, -nz)
                            .endVertex();
                }
            }
        }
    }
}
