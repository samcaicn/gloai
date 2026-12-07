package com.yunke.home.model.response;
public final class VideoLibrary implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String createTime;
    private long duration;
    private int height;
    private final String id;
    private String name;
    private int order;
    private String url;
    private int width;

    static VideoLibrary()
    {
        com.yunke.home.model.response.VideoLibrary.CREATOR = new com.yunke.home.model.response.VideoLibrary$Creator();
        return;
    }

    public VideoLibrary(String p2, String p3, String p4, long p5, int p7, int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        this.id = p2;
        this.name = p3;
        this.url = p4;
        this.duration = p5;
        this.width = p7;
        this.height = p8;
        this.createTime = p9;
        return;
    }

    public synthetic VideoLibrary(String p12, String p13, String p14, long p15, int p17, int p18, String p19, int p20, kotlin.jvm.internal.DefaultConstructorMarker p21)
    {
        long v6;
        if ((p20 & 8) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        int v8;
        if ((p20 & 16) == 0) {
            v8 = p17;
        } else {
            v8 = 0;
        }
        int v9;
        if ((p20 & 32) == 0) {
            v9 = p18;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p20 & 64) == 0) {
            v10 = p19;
        } else {
            v10 = 0;
        }
        this(p12, p13, p14, v6, v8, v9, v10);
        return;
    }

    public static synthetic com.yunke.home.model.response.VideoLibrary copy$default(com.yunke.home.model.response.VideoLibrary p0, String p1, String p2, String p3, long p4, int p6, int p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.duration;
        }
        if ((p9 & 16) != 0) {
            p6 = p0.width;
        }
        if ((p9 & 32) != 0) {
            p7 = p0.height;
        }
        if ((p9 & 64) != 0) {
            p8 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4, p6, p7, p8);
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

    public final int component5()
    {
        return this.width;
    }

    public final int component6()
    {
        return this.height;
    }

    public final String component7()
    {
        return this.createTime;
    }

    public final com.yunke.home.model.response.VideoLibrary copy(String p10, String p11, String p12, long p13, int p15, int p16, String p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "url");
        return new com.yunke.home.model.response.VideoLibrary(p10, p11, p12, p13, p15, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p3)
    {
        if (this != p3) {
            String v0_0;
            if (p3 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p3.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.response.VideoLibrary, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.response.VideoLibrary");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.VideoLibrary) p3).id);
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

    public final int getHeight()
    {
        return this.height;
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

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        return this.id.hashCode();
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
        return;
    }

    public final void setHeight(int p1)
    {
        this.height = p1;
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

    public final void setUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.url = p2;
        return;
    }

    public final void setWidth(int p1)
    {
        this.width = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.url;
        long v3 = this.duration;
        int v5 = this.width;
        int v6 = this.height;
        String v9_3 = this.createTime;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("VideoLibrary(id=");
        v7_1.append(v0_0);
        v7_1.append(", name=");
        v7_1.append(v1);
        v7_1.append(", url=");
        v7_1.append(v2);
        v7_1.append(", duration=");
        v7_1.append(v3);
        v7_1.append(", width=");
        v7_1.append(v5);
        v7_1.append(", height=");
        v7_1.append(v6);
        v7_1.append(", createTime=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.id);
        p3.writeString(this.name);
        p3.writeString(this.url);
        p3.writeLong(this.duration);
        p3.writeInt(this.width);
        p3.writeInt(this.height);
        p3.writeString(this.createTime);
        return;
    }
}
