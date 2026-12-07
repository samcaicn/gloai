package com.yunke.repository.model;
public final class WechatInfoReceiverModel {
    private com.yunke.repository.model.WechatInfoReceiverItemModel friend;
    private com.yunke.repository.model.WechatInfoReceiverItemModel user;

    public WechatInfoReceiverModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public WechatInfoReceiverModel(com.yunke.repository.model.WechatInfoReceiverItemModel p1, com.yunke.repository.model.WechatInfoReceiverItemModel p2)
    {
        this.user = p1;
        this.friend = p2;
        return;
    }

    public synthetic WechatInfoReceiverModel(com.yunke.repository.model.WechatInfoReceiverItemModel p2, com.yunke.repository.model.WechatInfoReceiverItemModel p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.WechatInfoReceiverModel copy$default(com.yunke.repository.model.WechatInfoReceiverModel p0, com.yunke.repository.model.WechatInfoReceiverItemModel p1, com.yunke.repository.model.WechatInfoReceiverItemModel p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.user;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.friend;
        }
        return p0.copy(p1, p2);
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel component1()
    {
        return this.user;
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel component2()
    {
        return this.friend;
    }

    public final com.yunke.repository.model.WechatInfoReceiverModel copy(com.yunke.repository.model.WechatInfoReceiverItemModel p2, com.yunke.repository.model.WechatInfoReceiverItemModel p3)
    {
        return new com.yunke.repository.model.WechatInfoReceiverModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.WechatInfoReceiverModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.user, ((com.yunke.repository.model.WechatInfoReceiverModel) p5).user)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.friend, ((com.yunke.repository.model.WechatInfoReceiverModel) p5).friend)) {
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

    public final com.yunke.repository.model.WechatInfoReceiverItemModel getFriend()
    {
        return this.friend;
    }

    public final com.yunke.repository.model.WechatInfoReceiverItemModel getUser()
    {
        return this.user;
    }

    public int hashCode()
    {
        int v0_2;
        int v0_0 = this.user;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_2 = v0_0.hashCode();
        } else {
            v0_2 = 0;
        }
        int v0_3 = (v0_2 * 31);
        com.yunke.repository.model.WechatInfoReceiverItemModel v2 = this.friend;
        if (v2 != null) {
            v1 = v2.hashCode();
        }
        return (v0_3 + v1);
    }

    public final void setFriend(com.yunke.repository.model.WechatInfoReceiverItemModel p1)
    {
        this.friend = p1;
        return;
    }

    public final void setUser(com.yunke.repository.model.WechatInfoReceiverItemModel p1)
    {
        this.user = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.user;
        com.yunke.repository.model.WechatInfoReceiverItemModel v1 = this.friend;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("WechatInfoReceiverModel(user=");
        v2_1.append(v0_0);
        v2_1.append(", friend=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
