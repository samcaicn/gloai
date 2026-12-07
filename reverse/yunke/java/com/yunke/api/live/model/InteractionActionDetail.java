package com.yunke.api.live.model;
public final class InteractionActionDetail implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final java.util.List keyword;
    private final com.yunke.api.rpa.model.ReplyDetail replyDetail;

    static InteractionActionDetail()
    {
        com.yunke.api.live.model.InteractionActionDetail.CREATOR = new com.yunke.api.live.model.InteractionActionDetail$Creator();
        return;
    }

    public InteractionActionDetail(java.util.List p2, com.yunke.api.rpa.model.ReplyDetail p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replyDetail");
        this.keyword = p2;
        this.replyDetail = p3;
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionActionDetail copy$default(com.yunke.api.live.model.InteractionActionDetail p0, java.util.List p1, com.yunke.api.rpa.model.ReplyDetail p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.keyword;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.replyDetail;
        }
        return p0.copy(p1, p2);
    }

    public final java.util.List component1()
    {
        return this.keyword;
    }

    public final com.yunke.api.rpa.model.ReplyDetail component2()
    {
        return this.replyDetail;
    }

    public final com.yunke.api.live.model.InteractionActionDetail copy(java.util.List p1, com.yunke.api.rpa.model.ReplyDetail p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "keyword");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "replyDetail");
        com.yunke.api.live.model.InteractionActionDetail v0_2 = new com.yunke.api.live.model.InteractionActionDetail;
        v0_2(p1, p2);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.InteractionActionDetail)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.keyword, ((com.yunke.api.live.model.InteractionActionDetail) p5).keyword)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.replyDetail, ((com.yunke.api.live.model.InteractionActionDetail) p5).replyDetail)) {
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

    public final java.util.List getKeyword()
    {
        return this.keyword;
    }

    public final com.yunke.api.rpa.model.ReplyDetail getReplyDetail()
    {
        return this.replyDetail;
    }

    public int hashCode()
    {
        return ((this.keyword.hashCode() * 31) + this.replyDetail.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.keyword;
        String v3_1 = this.replyDetail;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("InteractionActionDetail(keyword=");
        v1_1.append(v0_0);
        v1_1.append(", replyDetail=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeStringList(this.keyword);
        this.replyDetail.writeToParcel(p2, p3);
        return;
    }
}
