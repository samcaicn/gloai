package com.yunke.api.live.model;
public final class InteractionReplyDetail implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final Integer duration;
    private final String name;
    private String reply;
    private String type;

    static InteractionReplyDetail()
    {
        com.yunke.api.live.model.InteractionReplyDetail.CREATOR = new com.yunke.api.live.model.InteractionReplyDetail$Creator();
        return;
    }

    public InteractionReplyDetail(String p1, String p2, Integer p3, String p4)
    {
        this.reply = p1;
        this.type = p2;
        this.duration = p3;
        this.name = p4;
        return;
    }

    public synthetic InteractionReplyDetail(String p2, String p3, Integer p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionReplyDetail copy$default(com.yunke.api.live.model.InteractionReplyDetail p0, String p1, String p2, Integer p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.reply;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.duration;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.name;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.reply;
    }

    public final String component2()
    {
        return this.type;
    }

    public final Integer component3()
    {
        return this.duration;
    }

    public final String component4()
    {
        return this.name;
    }

    public final com.yunke.api.live.model.InteractionReplyDetail copy(String p1, String p2, Integer p3, String p4)
    {
        this = new com.yunke.api.live.model.InteractionReplyDetail;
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
            if ((p5 instanceof com.yunke.api.live.model.InteractionReplyDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.api.live.model.InteractionReplyDetail) p5).reply)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.api.live.model.InteractionReplyDetail) p5).type)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.duration, ((com.yunke.api.live.model.InteractionReplyDetail) p5).duration)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.InteractionReplyDetail) p5).name)) {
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

    public final Integer getDuration()
    {
        return this.duration;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.reply;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.type;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.duration;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.name;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public final void setReply(String p1)
    {
        this.reply = p1;
        return;
    }

    public final void setType(String p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        return String.valueOf(this.reply);
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeString(this.reply);
        p2.writeString(this.type);
        int v3_4 = this.duration;
        if (v3_4 != 0) {
            p2.writeInt(1);
            v3_1 = v3_4.intValue();
        } else {
            v3_1 = 0;
        }
        p2.writeInt(v3_1);
        p2.writeString(this.name);
        return;
    }
}
