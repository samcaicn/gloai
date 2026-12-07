package com.yunke.api.live.model;
public final class AudioInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private long duration;
    private String id;
    private String materialId;
    private final String name;
    private String sourceUrl;
    private String tag;

    static AudioInfo()
    {
        com.yunke.api.live.model.AudioInfo.CREATOR = new com.yunke.api.live.model.AudioInfo$Creator();
        return;
    }

    public AudioInfo(String p2, String p3, String p4, String p5, long p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "sourceUrl");
        this.id = p2;
        this.materialId = p3;
        this.name = p4;
        this.sourceUrl = p5;
        this.duration = p6;
        this.tag = "";
        return;
    }

    public synthetic AudioInfo(String p8, String p9, String p10, String p11, long p12, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 2) != 0) {
            com.yunke.api.live.model.AudioInfo v0_1 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "toString(...)");
            p9 = kotlin.text.t.B(v0_1, "-", "", 0, 4, 0);
        }
        this(p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.api.live.model.AudioInfo copy$default(com.yunke.api.live.model.AudioInfo p0, String p1, String p2, String p3, String p4, long p5, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.materialId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.sourceUrl;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.duration;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public static synthetic void getTag$annotations()
    {
        return;
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.materialId;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.sourceUrl;
    }

    public final long component5()
    {
        return this.duration;
    }

    public final com.yunke.api.live.model.AudioInfo copy(String p8, String p9, String p10, String p11, long p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "sourceUrl");
        return new com.yunke.api.live.model.AudioInfo(p8, p9, p10, p11, p12);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.api.live.model.AudioInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.AudioInfo) p6).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.live.model.AudioInfo) p6).materialId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.AudioInfo) p6).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceUrl, ((com.yunke.api.live.model.AudioInfo) p6).sourceUrl)) {
                                if (this.duration == ((com.yunke.api.live.model.AudioInfo) p6).duration) {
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

    public final long getDuration()
    {
        return this.duration;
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

    public final String getTag()
    {
        return this.tag;
    }

    public int hashCode()
    {
        long v1_6;
        int v0_8 = (this.id.hashCode() * 31);
        long v1_5 = this.materialId;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        return (((((((v0_8 + v1_6) * 31) + this.name.hashCode()) * 31) + this.sourceUrl.hashCode()) * 31) + Long.hashCode(this.duration));
    }

    public final void setDuration(long p1)
    {
        this.duration = p1;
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

    public final void setTag(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.tag = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.materialId;
        String v2 = this.name;
        String v3 = this.sourceUrl;
        long v4 = this.duration;
        String v7_2 = new StringBuilder;
        v7_2();
        v7_2.append("AudioInfo(id=");
        v7_2.append(v0_0);
        v7_2.append(", materialId=");
        v7_2.append(v1);
        v7_2.append(", name=");
        v7_2.append(v2);
        v7_2.append(", sourceUrl=");
        v7_2.append(v3);
        v7_2.append(", duration=");
        v7_2.append(v4);
        v7_2.append(")");
        return v7_2.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeString(this.id);
        p3.writeString(this.materialId);
        p3.writeString(this.name);
        p3.writeString(this.sourceUrl);
        p3.writeLong(this.duration);
        return;
    }
}
