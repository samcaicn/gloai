package com.yunke.api.live.model;
public final class VideoInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private long duration;
    private int height;
    private String id;
    private String materialId;
    private final String name;
    private String sourceUrl;
    private int width;

    static VideoInfo()
    {
        com.yunke.api.live.model.VideoInfo.CREATOR = new com.yunke.api.live.model.VideoInfo$Creator();
        return;
    }

    public VideoInfo(String p2, String p3, String p4, String p5, long p6, int p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sourceUrl");
        this.id = p2;
        this.name = p3;
        this.materialId = p4;
        this.sourceUrl = p5;
        this.duration = p6;
        this.width = p8;
        this.height = p9;
        return;
    }

    public synthetic VideoInfo(String p10, String p11, String p12, String p13, long p14, int p16, int p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 4) != 0) {
            com.yunke.api.live.model.VideoInfo v0_2 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toString(...)");
            p12 = kotlin.text.t.B(v0_2, "-", "", 0, 4, 0);
        }
        int v7;
        if ((p18 & 32) == 0) {
            v7 = p16;
        } else {
            v7 = 1080;
        }
        int v8;
        if ((p18 & 64) == 0) {
            v8 = p17;
        } else {
            v8 = 1920;
        }
        this(p10, p11, p12, p13, p14, v7, v8);
        return;
    }

    public static synthetic com.yunke.api.live.model.VideoInfo copy$default(com.yunke.api.live.model.VideoInfo p0, String p1, String p2, String p3, String p4, long p5, int p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.materialId;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.sourceUrl;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.duration;
        }
        if ((p9 & 32) != 0) {
            p7 = p0.width;
        }
        if ((p9 & 64) != 0) {
            p8 = p0.height;
        }
        return p0.copy(p1, p2, p3, p4, p5, p7, p8);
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
        return this.materialId;
    }

    public final String component4()
    {
        return this.sourceUrl;
    }

    public final long component5()
    {
        return this.duration;
    }

    public final int component6()
    {
        return this.width;
    }

    public final int component7()
    {
        return this.height;
    }

    public final com.yunke.api.live.model.VideoInfo copy(String p10, String p11, String p12, String p13, long p14, int p16, int p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "sourceUrl");
        return new com.yunke.api.live.model.VideoInfo(p10, p11, p12, p13, p14, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.live.model.VideoInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.VideoInfo) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.VideoInfo) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.live.model.VideoInfo) p8).materialId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceUrl, ((com.yunke.api.live.model.VideoInfo) p8).sourceUrl)) {
                                if (this.duration == ((com.yunke.api.live.model.VideoInfo) p8).duration) {
                                    if (this.width == ((com.yunke.api.live.model.VideoInfo) p8).width) {
                                        if (this.height == ((com.yunke.api.live.model.VideoInfo) p8).height) {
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
                return 0;
            }
        } else {
            return 1;
        }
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

    public final String getMaterialId()
    {
        return this.materialId;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRealSourceUrl()
    {
        return this.sourceUrl;
    }

    public final String getSourceUrl()
    {
        return this.sourceUrl;
    }

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_13 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        int v1_9 = this.materialId;
        if (v1_9 != 0) {
            v1_0 = v1_9.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((((((v0_13 + v1_0) * 31) + this.sourceUrl.hashCode()) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height));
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

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setMaterialId(String p1)
    {
        this.materialId = p1;
        return;
    }

    public final void setSourceUrl(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sourceUrl = p2;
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
        String v2 = this.materialId;
        String v3 = this.sourceUrl;
        long v4 = this.duration;
        int v6 = this.width;
        String v9_3 = this.height;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("VideoInfo(id=");
        v7_1.append(v0_0);
        v7_1.append(", name=");
        v7_1.append(v1);
        v7_1.append(", materialId=");
        v7_1.append(v2);
        v7_1.append(", sourceUrl=");
        v7_1.append(v3);
        v7_1.append(", duration=");
        v7_1.append(v4);
        v7_1.append(", width=");
        v7_1.append(v6);
        v7_1.append(", height=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.id);
        p3.writeString(this.name);
        p3.writeString(this.materialId);
        p3.writeString(this.sourceUrl);
        p3.writeLong(this.duration);
        p3.writeInt(this.width);
        p3.writeInt(this.height);
        return;
    }
}
