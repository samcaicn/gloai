package com.yunke.common.net.entity;
public final class WindowWebVariables implements x2.b {
    private String friendPhone;
    private String friendRemark;
    private String friendWxAlias;
    private String friendWxid;
    private String platform;
    private String userAlias;
    private String userId;
    private String userPhone;

    public WindowWebVariables()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public WindowWebVariables(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userPhone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "friendWxAlias");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "friendPhone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "friendWxid");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "friendRemark");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "platform");
        this.userId = p2;
        this.userPhone = p3;
        this.userAlias = p4;
        this.friendWxAlias = p5;
        this.friendPhone = p6;
        this.friendWxid = p7;
        this.friendRemark = p8;
        this.platform = p9;
        return;
    }

    public synthetic WindowWebVariables(String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = "";
        }
        if ((p10 & 2) != 0) {
            p3 = "";
        }
        if ((p10 & 4) != 0) {
            p4 = "";
        }
        if ((p10 & 8) != 0) {
            p5 = "";
        }
        if ((p10 & 16) != 0) {
            p6 = "";
        }
        if ((p10 & 32) != 0) {
            p7 = "";
        }
        if ((p10 & 64) != 0) {
            p8 = "";
        }
        String v10_2;
        if ((p10 & 128) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public final String getFriendPhone()
    {
        return this.friendPhone;
    }

    public final String getFriendRemark()
    {
        return this.friendRemark;
    }

    public final String getFriendWxAlias()
    {
        return this.friendWxAlias;
    }

    public final String getFriendWxid()
    {
        return this.friendWxid;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final String getUserAlias()
    {
        return this.userAlias;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final String getUserPhone()
    {
        return this.userPhone;
    }

    public final void setFriendPhone(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendPhone = p2;
        return;
    }

    public final void setFriendRemark(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendRemark = p2;
        return;
    }

    public final void setFriendWxAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxAlias = p2;
        return;
    }

    public final void setFriendWxid(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.friendWxid = p2;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setUserAlias(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userAlias = p2;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }

    public final void setUserPhone(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userPhone = p2;
        return;
    }
}
