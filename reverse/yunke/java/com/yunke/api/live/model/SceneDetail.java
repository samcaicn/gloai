package com.yunke.api.live.model;
public final class SceneDetail {
    private final String config;
    private final String imageUrl;
    private final String name;
    private float rotate;
    private final int sequence;
    private final int type;

    public SceneDetail(String p2, int p3, int p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "config");
        this.name = p2;
        this.type = p3;
        this.sequence = p4;
        this.imageUrl = p5;
        this.config = p6;
        return;
    }

    public static synthetic com.yunke.api.live.model.SceneDetail copy$default(com.yunke.api.live.model.SceneDetail p0, String p1, int p2, int p3, String p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.name;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.sequence;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.imageUrl;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.config;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.name;
    }

    public final int component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.sequence;
    }

    public final String component4()
    {
        return this.imageUrl;
    }

    public final String component5()
    {
        return this.config;
    }

    public final com.yunke.api.live.model.SceneDetail copy(String p7, int p8, int p9, String p10, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "imageUrl");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "config");
        return new com.yunke.api.live.model.SceneDetail(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.SceneDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.SceneDetail) p5).name)) {
                    if (this.type == ((com.yunke.api.live.model.SceneDetail) p5).type) {
                        if (this.sequence == ((com.yunke.api.live.model.SceneDetail) p5).sequence) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageUrl, ((com.yunke.api.live.model.SceneDetail) p5).imageUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.config, ((com.yunke.api.live.model.SceneDetail) p5).config)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getConfig()
    {
        return this.config;
    }

    public final String getImageUrl()
    {
        return this.imageUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final float getRotate()
    {
        if (this.rotate == 0) {
            String v0_5 = ((float) com.android.lib.base.utils.e.a(this.config, "rotate", 0));
            this.rotate = v0_5;
            Object[] v2_1 = new StringBuilder();
            v2_1.append("rotate=");
            v2_1.append(v0_5);
            Object[] v2_3 = new Object[0];
            timber.log.Timber.a.r(v2_1.toString(), v2_3);
        }
        return this.rotate;
    }

    public final int getSequence()
    {
        return this.sequence;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_7;
        int v0_0 = this.name;
        if (v0_0 != 0) {
            v0_7 = v0_0.hashCode();
        } else {
            v0_7 = 0;
        }
        return ((((((((v0_7 * 31) + Integer.hashCode(this.type)) * 31) + Integer.hashCode(this.sequence)) * 31) + this.imageUrl.hashCode()) * 31) + this.config.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.name;
        int v1 = this.type;
        int v2 = this.sequence;
        String v3 = this.imageUrl;
        String v6_3 = this.config;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("SceneDetail(name=");
        v4_1.append(v0_0);
        v4_1.append(", type=");
        v4_1.append(v1);
        v4_1.append(", sequence=");
        v4_1.append(v2);
        v4_1.append(", imageUrl=");
        v4_1.append(v3);
        v4_1.append(", config=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
