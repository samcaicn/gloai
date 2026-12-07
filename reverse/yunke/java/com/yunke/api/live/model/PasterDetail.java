package com.yunke.api.live.model;
public final class PasterDetail {
    private final int duration;
    private final String materialId;
    private final com.yunke.api.live.model.SceneConfig scene;
    private final int sequence;

    public PasterDetail(String p2, int p3, int p4, com.yunke.api.live.model.SceneConfig p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "scene");
        this.materialId = p2;
        this.duration = p3;
        this.sequence = p4;
        this.scene = p5;
        return;
    }

    public static synthetic com.yunke.api.live.model.PasterDetail copy$default(com.yunke.api.live.model.PasterDetail p0, String p1, int p2, int p3, com.yunke.api.live.model.SceneConfig p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.materialId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.duration;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.sequence;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.scene;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.materialId;
    }

    public final int component2()
    {
        return this.duration;
    }

    public final int component3()
    {
        return this.sequence;
    }

    public final com.yunke.api.live.model.SceneConfig component4()
    {
        return this.scene;
    }

    public final com.yunke.api.live.model.PasterDetail copy(String p1, int p2, int p3, com.yunke.api.live.model.SceneConfig p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "materialId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scene");
        com.yunke.api.live.model.PasterDetail v0_2 = new com.yunke.api.live.model.PasterDetail;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.PasterDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.live.model.PasterDetail) p5).materialId)) {
                    if (this.duration == ((com.yunke.api.live.model.PasterDetail) p5).duration) {
                        if (this.sequence == ((com.yunke.api.live.model.PasterDetail) p5).sequence) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.scene, ((com.yunke.api.live.model.PasterDetail) p5).scene)) {
                                return 1;
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final com.yunke.api.live.model.SceneConfig getScene()
    {
        return this.scene;
    }

    public final int getSequence()
    {
        return this.sequence;
    }

    public int hashCode()
    {
        return ((((((this.materialId.hashCode() * 31) + Integer.hashCode(this.duration)) * 31) + Integer.hashCode(this.sequence)) * 31) + this.scene.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.materialId;
        int v1 = this.duration;
        int v2 = this.sequence;
        String v5_3 = this.scene;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PasterDetail(materialId=");
        v3_1.append(v0_0);
        v3_1.append(", duration=");
        v3_1.append(v1);
        v3_1.append(", sequence=");
        v3_1.append(v2);
        v3_1.append(", scene=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
