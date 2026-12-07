package com.yunke.home.model.response;
public final class AudioLibrary implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String createTime;
    private long duration;
    private final String id;
    private String name;
    private int order;
    private final String url;

    static AudioLibrary()
    {
        com.yunke.home.model.response.AudioLibrary.CREATOR = new com.yunke.home.model.response.AudioLibrary$Creator();
        return;
    }

    public AudioLibrary(String p2, String p3, String p4, long p5, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        this.id = p2;
        this.name = p3;
        this.url = p4;
        this.duration = p5;
        this.createTime = p7;
        return;
    }

    public synthetic AudioLibrary(String p8, String p9, String p10, long p11, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p13);
        return;
    }

    public static synthetic com.yunke.home.model.response.AudioLibrary copy$default(com.yunke.home.model.response.AudioLibrary p0, String p1, String p2, String p3, long p4, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.duration;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p6);
    }

    public static synthetic void getOrder$annotations()
    {
        return;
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
        return this.url;
    }

    public final long component4()
    {
        return this.duration;
    }

    public final String component5()
    {
        return this.createTime;
    }

    public final com.yunke.home.model.response.AudioLibrary copy(String p8, String p9, String p10, long p11, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "url");
        return new com.yunke.home.model.response.AudioLibrary(p8, p9, p10, p11, p13);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.response.AudioLibrary)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.AudioLibrary) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.AudioLibrary) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.response.AudioLibrary) p8).url)) {
                            if (this.duration == ((com.yunke.home.model.response.AudioLibrary) p8).duration) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.AudioLibrary) p8).createTime)) {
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

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final long getDuration()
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

    public final int getOrder()
    {
        return this.order;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v3_2;
        int v0_4 = (((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.url.hashCode()) * 31) + Long.hashCode(this.duration)) * 31);
        int v3_1 = this.createTime;
        if (v3_1 != 0) {
            v3_2 = v3_1.hashCode();
        } else {
            v3_2 = 0;
        }
        return (v0_4 + v3_2);
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setOrder(int p1)
    {
        this.order = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.url;
        long v3 = this.duration;
        String v7_3 = this.createTime;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("AudioLibrary(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", url=");
        v5_1.append(v2);
        v5_1.append(", duration=");
        v5_1.append(v3);
        v5_1.append(", createTime=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.id);
        p3.writeString(this.name);
        p3.writeString(this.url);
        p3.writeLong(this.duration);
        p3.writeString(this.createTime);
        return;
    }
}
