package com.yunke.api.rpa.model;
public final class ReplyDetail implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private java.util.List textList;
    private java.util.List voiceList;

    static ReplyDetail()
    {
        com.yunke.api.rpa.model.ReplyDetail.CREATOR = new com.yunke.api.rpa.model.ReplyDetail$Creator();
        return;
    }

    public ReplyDetail(java.util.List p1, java.util.List p2)
    {
        this.textList = p1;
        this.voiceList = p2;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.ReplyDetail copy$default(com.yunke.api.rpa.model.ReplyDetail p0, java.util.List p1, java.util.List p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.textList;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.voiceList;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.textList;
    }

    public final java.util.List component2()
    {
        return this.voiceList;
    }

    public final com.yunke.api.rpa.model.ReplyDetail copy(java.util.List p1, java.util.List p2)
    {
        this = new com.yunke.api.rpa.model.ReplyDetail;
        this(p1, p2);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.ReplyDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textList, ((com.yunke.api.rpa.model.ReplyDetail) p5).textList)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceList, ((com.yunke.api.rpa.model.ReplyDetail) p5).voiceList)) {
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
            return 1;
        }
    }

    public final java.util.List getTextList()
    {
        return this.textList;
    }

    public final java.util.List getVoiceList()
    {
        return this.voiceList;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.textList;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        java.util.List v2_1 = this.voiceList;
        if (v2_1 != null) {
            v1 = v2_1.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setTextList(java.util.List p1)
    {
        this.textList = p1;
        return;
    }

    public final void setVoiceList(java.util.List p1)
    {
        this.voiceList = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.textList;
        String v3_1 = this.voiceList;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("RD(text=");
        v1_1.append(v0_0);
        v1_1.append(", voice=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        com.yunke.api.live.model.InteractionReplyDetail v0_2 = this.textList;
        if (v0_2 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_2.size());
            com.yunke.api.live.model.InteractionReplyDetail v0_1 = v0_2.iterator();
            while (v0_1.hasNext()) {
                ((com.yunke.api.live.model.InteractionReplyDetail) v0_1.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v4_1 = this.voiceList;
        if (v4_1 != null) {
            p5.writeInt(1);
            p5.writeInt(v4_1.size());
            java.util.Iterator v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                ((com.yunke.api.live.model.InteractionReplyDetail) v4_2.next()).writeToParcel(p5, p6);
            }
            return;
        } else {
            p5.writeInt(0);
            return;
        }
    }
}
