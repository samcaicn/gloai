package com.yunke.home.model.response;
public final class VideoLibraries {
    private final int count;
    private final int duration;
    private final Integer hasChild;
    private final String id;
    private final java.util.List materials;
    private final String name;

    public VideoLibraries(String p2, String p3, int p4, int p5, java.util.List p6, Integer p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.count = p4;
        this.duration = p5;
        this.materials = p6;
        this.hasChild = p7;
        return;
    }

    public synthetic VideoLibraries(String p8, String p9, int p10, int p11, java.util.List p12, Integer p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 32) != 0) {
            p13 = Integer.valueOf(0);
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    public static synthetic com.yunke.home.model.response.VideoLibraries copy$default(com.yunke.home.model.response.VideoLibraries p0, String p1, String p2, int p3, int p4, java.util.List p5, Integer p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.count;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.duration;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.materials;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.hasChild;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.count;
    }

    public final int component4()
    {
        return this.duration;
    }

    public final java.util.List component5()
    {
        return this.materials;
    }

    public final Integer component6()
    {
        return this.hasChild;
    }

    public final com.yunke.home.model.response.VideoLibraries copy(String p8, String p9, int p10, int p11, java.util.List p12, Integer p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        return new com.yunke.home.model.response.VideoLibraries(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.VideoLibraries)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.VideoLibraries) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.VideoLibraries) p5).name)) {
                        if (this.count == ((com.yunke.home.model.response.VideoLibraries) p5).count) {
                            if (this.duration == ((com.yunke.home.model.response.VideoLibraries) p5).duration) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materials, ((com.yunke.home.model.response.VideoLibraries) p5).materials)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.hasChild, ((com.yunke.home.model.response.VideoLibraries) p5).hasChild)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int getCount()
    {
        return this.count;
    }

    public final int getDuration()
    {
        return this.duration;
    }

    public final Integer getHasChild()
    {
        return this.hasChild;
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getMaterials()
    {
        return this.materials;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v1_4;
        int v0_4 = (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31);
        int v1_3 = this.materials;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v0_7 = ((v0_4 + v1_4) * 31);
        Integer v3_1 = this.hasChild;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        int v2 = this.count;
        int v3 = this.duration;
        java.util.List v4 = this.materials;
        String v7_3 = this.hasChild;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("VideoLibraries(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", count=");
        v5_1.append(v2);
        v5_1.append(", duration=");
        v5_1.append(v3);
        v5_1.append(", materials=");
        v5_1.append(v4);
        v5_1.append(", hasChild=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
