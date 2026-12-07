package com.yunke.api.live.model;
public final class PasterSceneDetail implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int duration;
    private final String materialId;
    private final int sequence;
    private final String url;

    static PasterSceneDetail()
    {
        com.yunke.api.live.model.PasterSceneDetail.CREATOR = new com.yunke.api.live.model.PasterSceneDetail$Creator();
        return;
    }

    public PasterSceneDetail(String p1, int p2, String p3, int p4)
    {
        this.materialId = p1;
        this.duration = p2;
        this.url = p3;
        this.sequence = p4;
        return;
    }

    public static synthetic com.yunke.api.live.model.PasterSceneDetail copy$default(com.yunke.api.live.model.PasterSceneDetail p0, String p1, int p2, String p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.materialId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.duration;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.url;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.sequence;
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

    public final String component3()
    {
        return this.url;
    }

    public final int component4()
    {
        return this.sequence;
    }

    public final com.yunke.api.live.model.PasterSceneDetail copy(String p1, int p2, String p3, int p4)
    {
        this = new com.yunke.api.live.model.PasterSceneDetail;
        this(p1, p2, p3, p4);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.PasterSceneDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.materialId, ((com.yunke.api.live.model.PasterSceneDetail) p5).materialId)) {
                    if (this.duration == ((com.yunke.api.live.model.PasterSceneDetail) p5).duration) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.api.live.model.PasterSceneDetail) p5).url)) {
                            if (this.sequence == ((com.yunke.api.live.model.PasterSceneDetail) p5).sequence) {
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

    public final int getSequence()
    {
        return this.sequence;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.materialId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v0_2 = (((v0_6 * 31) + Integer.hashCode(this.duration)) * 31);
        String v2_0 = this.url;
        if (v2_0 != null) {
            v1 = v2_0.hashCode();
        }
        return (((v0_2 + v1) * 31) + Integer.hashCode(this.sequence));
    }

    public String toString()
    {
        String v0_0 = this.materialId;
        int v1 = this.duration;
        String v2 = this.url;
        String v5_3 = this.sequence;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PasterSceneDetail(materialId=");
        v3_1.append(v0_0);
        v3_1.append(", duration=");
        v3_1.append(v1);
        v3_1.append(", url=");
        v3_1.append(v2);
        v3_1.append(", sequence=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.materialId);
        p1.writeInt(this.duration);
        p1.writeString(this.url);
        p1.writeInt(this.sequence);
        return;
    }
}
