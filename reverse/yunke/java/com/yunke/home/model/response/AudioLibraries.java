package com.yunke.home.model.response;
public final class AudioLibraries {
    private final int count;
    private final int duration;
    private final String id;
    private final java.util.List materials;
    private final String name;

    public AudioLibraries(String p2, String p3, int p4, int p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.count = p4;
        this.duration = p5;
        this.materials = p6;
        return;
    }

    public static synthetic com.yunke.home.model.response.AudioLibraries copy$default(com.yunke.home.model.response.AudioLibraries p0, String p1, String p2, int p3, int p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.count;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.duration;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.materials;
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

    public final com.yunke.home.model.response.AudioLibraries copy(String p7, String p8, int p9, int p10, java.util.List p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "name");
        return new com.yunke.home.model.response.AudioLibraries(p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.AudioLibraries)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.AudioLibraries) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.AudioLibraries) p5).name)) {
                        if (this.count == ((com.yunke.home.model.response.AudioLibraries) p5).count) {
                            if (this.duration == ((com.yunke.home.model.response.AudioLibraries) p5).duration) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materials, ((com.yunke.home.model.response.AudioLibraries) p5).materials)) {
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

    public final int getCount()
    {
        return this.count;
    }

    public final int getDuration()
    {
        return this.duration;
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
        int v2_2;
        int v0_4 = (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration)) * 31);
        int v2_1 = this.materials;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_4 + v2_2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        int v2 = this.count;
        int v3 = this.duration;
        String v6_3 = this.materials;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("AudioLibraries(id=");
        v4_1.append(v0_0);
        v4_1.append(", name=");
        v4_1.append(v1);
        v4_1.append(", count=");
        v4_1.append(v2);
        v4_1.append(", duration=");
        v4_1.append(v3);
        v4_1.append(", materials=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
