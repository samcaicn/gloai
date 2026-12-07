package com.yunke.api.live.model;
public final class SceneConfig {
    private final java.util.List contents;
    private int height;
    private final String id;
    private final String imageUrl;
    private final String name;
    private final String sceneConfig;
    private int width;

    public SceneConfig(String p2, String p3, String p4, String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "contents");
        this.id = p2;
        this.name = p3;
        this.sceneConfig = p4;
        this.imageUrl = p5;
        this.contents = p6;
        return;
    }

    public synthetic SceneConfig(String p7, String p8, String p9, String p10, java.util.List p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p9 = "";
        }
        if ((p12 & 8) != 0) {
            p10 = 0;
        }
        this(p7, p8, p9, p10, p11);
        return;
    }

    public static synthetic com.yunke.api.live.model.SceneConfig copy$default(com.yunke.api.live.model.SceneConfig p0, String p1, String p2, String p3, String p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.sceneConfig;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.imageUrl;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.contents;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.sceneConfig;
    }

    public final String component4()
    {
        return this.imageUrl;
    }

    public final java.util.List component5()
    {
        return this.contents;
    }

    public final com.yunke.api.live.model.SceneConfig copy(String p7, String p8, String p9, String p10, java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "contents");
        return new com.yunke.api.live.model.SceneConfig(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.SceneConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.SceneConfig) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.SceneConfig) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sceneConfig, ((com.yunke.api.live.model.SceneConfig) p5).sceneConfig)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageUrl, ((com.yunke.api.live.model.SceneConfig) p5).imageUrl)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.contents, ((com.yunke.api.live.model.SceneConfig) p5).contents)) {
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

    public final java.util.List getContents()
    {
        return this.contents;
    }

    public final int getHeight()
    {
        String v0_0 = this.height;
        if (v0_0 == null) {
            String v0_2 = com.android.lib.base.utils.e.c(this.sceneConfig, "screen_resolution_height", v0_0);
            this.height = v0_2;
            Object[] v2_4 = new StringBuilder();
            v2_4.append("height=");
            v2_4.append(v0_2);
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.r(v2_4.toString(), v2_1);
        }
        return this.height;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getImageUrl()
    {
        return this.imageUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSceneConfig()
    {
        return this.sceneConfig;
    }

    public final int getWidth()
    {
        String v0_0 = this.width;
        if (v0_0 == null) {
            String v0_2 = com.android.lib.base.utils.e.c(this.sceneConfig, "screen_resolution_width", v0_0);
            this.width = v0_2;
            Object[] v2_4 = new StringBuilder();
            v2_4.append("width=");
            v2_4.append(v0_2);
            Object[] v2_1 = new Object[0];
            timber.log.Timber.a.r(v2_4.toString(), v2_1);
        }
        return this.width;
    }

    public int hashCode()
    {
        String v1_0;
        int v0_9 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        String v1_4 = this.sceneConfig;
        int v2 = 0;
        if (v1_4 != null) {
            v1_0 = v1_4.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_9 + v1_0) * 31);
        String v1_1 = this.imageUrl;
        if (v1_1 != null) {
            v2 = v1_1.hashCode();
        }
        return (((v0_2 + v2) * 31) + this.contents.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.sceneConfig;
        String v3 = this.imageUrl;
        String v6_3 = this.contents;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("SceneConfig(id=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", sceneConfig=");
        v4_1.append(v2);
        v4_1.append(", imageUrl=");
        v4_1.append(v3);
        v4_1.append(", contents=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
