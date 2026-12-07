package com.yunke.home.model.response;
public final class VideoGroup {
    private final int count;
    private final int duration;
    private final String id;
    private final String name;

    public VideoGroup(String p2, String p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.count = p4;
        this.duration = p5;
        return;
    }

    public static synthetic com.yunke.home.model.response.VideoGroup copy$default(com.yunke.home.model.response.VideoGroup p0, String p1, String p2, int p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.count;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.duration;
        }
        return p0.copy(p1, p2, p3, p4);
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

    public final com.yunke.home.model.response.VideoGroup copy(String p1, String p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.model.response.VideoGroup v0_2 = new com.yunke.home.model.response.VideoGroup;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.VideoGroup)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.VideoGroup) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.VideoGroup) p5).name)) {
                        if (this.count == ((com.yunke.home.model.response.VideoGroup) p5).count) {
                            if (this.duration == ((com.yunke.home.model.response.VideoGroup) p5).duration) {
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

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.duration));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        int v2 = this.count;
        String v5_3 = this.duration;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("VideoGroup(id=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", count=");
        v3_1.append(v2);
        v3_1.append(", duration=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
