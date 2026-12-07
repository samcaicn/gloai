package com.yunke.repository.model;
public final class PostWechatInfoReceiverModel {
    private String friendWxid;
    private String userWxid;

    public PostWechatInfoReceiverModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public PostWechatInfoReceiverModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "friendWxid");
        this.userWxid = p2;
        this.friendWxid = p3;
        return;
    }

    public synthetic PostWechatInfoReceiverModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.PostWechatInfoReceiverModel copy$default(com.yunke.repository.model.PostWechatInfoReceiverModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.userWxid;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.friendWxid;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.userWxid;
    }

    public final String component2()
    {
        return this.friendWxid;
    }

    public final com.yunke.repository.model.PostWechatInfoReceiverModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "friendWxid");
        return new com.yunke.repository.model.PostWechatInfoReceiverModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.PostWechatInfoReceiverModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.userWxid, ((com.yunke.repository.model.PostWechatInfoReceiverModel) p5).userWxid)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendWxid, ((com.yunke.repository.model.PostWechatInfoReceiverModel) p5).friendWxid)) {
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

    public final String getFriendWxid()
    {
        return this.friendWxid;
    }

    public final String getUserWxid()
    {
        return this.userWxid;
    }

    public int hashCode()
    {
        return ((this.userWxid.hashCode() * 31) + this.friendWxid.hashCode());
    }

    public final void setFriendWxid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxid = p2;
        return;
    }

    public final void setUserWxid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userWxid = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.userWxid;
        String v1 = this.friendWxid;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("PostWechatInfoReceiverModel(userWxid=");
        v2_1.append(v0_0);
        v2_1.append(", friendWxid=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
