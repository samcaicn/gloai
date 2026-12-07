package com.yunke.common.net.entity;
public final class FriendVerificationAssTemplateIdModel {
    private int id;

    public FriendVerificationAssTemplateIdModel()
    {
        this(0, 1, 0);
        return;
    }

    public FriendVerificationAssTemplateIdModel(int p1)
    {
        this.id = p1;
        return;
    }

    public synthetic FriendVerificationAssTemplateIdModel(int p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel copy$default(com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.id;
        }
        return p0.copy(p1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel copy(int p2)
    {
        return new com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel)) {
                if (this.id == ((com.yunke.common.net.entity.FriendVerificationAssTemplateIdModel) p4).id) {
                    return 1;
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

    public final int getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return Integer.hashCode(this.id);
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("FriendVerificationAssTemplateIdModel(id=");
        v0_1.append(this.id);
        v0_1.append(41);
        return v0_1.toString();
    }
}
