package com.yunke.repository.model;
public final class ChatMessageModel {
    private java.util.List msgs;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String title;

    public ChatMessageModel()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public ChatMessageModel(String p2, String p3, String p4, String p5, String p6, java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "msgs");
        this.title = p2;
        this.thirdUserId = p3;
        this.thirdUserNickName = p4;
        this.thirdFriendId = p5;
        this.thirdFriendNickName = p6;
        this.msgs = p7;
        return;
    }

    public synthetic ChatMessageModel(String p2, String p3, String p4, String p5, String p6, java.util.List p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.repository.model.ChatMessageModel copy$default(com.yunke.repository.model.ChatMessageModel p0, String p1, String p2, String p3, String p4, String p5, java.util.List p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.title;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.thirdUserId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.thirdUserNickName;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.thirdFriendId;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.thirdFriendNickName;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.msgs;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.title;
    }

    public final String component2()
    {
        return this.thirdUserId;
    }

    public final String component3()
    {
        return this.thirdUserNickName;
    }

    public final String component4()
    {
        return this.thirdFriendId;
    }

    public final String component5()
    {
        return this.thirdFriendNickName;
    }

    public final java.util.List component6()
    {
        return this.msgs;
    }

    public final com.yunke.repository.model.ChatMessageModel copy(String p9, String p10, String p11, String p12, String p13, java.util.List p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "msgs");
        return new com.yunke.repository.model.ChatMessageModel(p9, p10, p11, p12, p13, p14);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.ChatMessageModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.repository.model.ChatMessageModel) p5).title)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.repository.model.ChatMessageModel) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.repository.model.ChatMessageModel) p5).thirdUserNickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.repository.model.ChatMessageModel) p5).thirdFriendId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.repository.model.ChatMessageModel) p5).thirdFriendNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgs, ((com.yunke.repository.model.ChatMessageModel) p5).msgs)) {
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
            return 1;
        }
    }

    public final java.util.List getMsgs()
    {
        return this.msgs;
    }

    public final String getThirdFriendId()
    {
        return this.thirdFriendId;
    }

    public final String getThirdFriendNickName()
    {
        return this.thirdFriendNickName;
    }

    public final String getThirdUserId()
    {
        return this.thirdUserId;
    }

    public final String getThirdUserNickName()
    {
        return this.thirdUserNickName;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.title;
        int v1_0 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        String v2_0;
        int v0_11 = (v0_10 * 31);
        String v2_6 = this.thirdUserId;
        if (v2_6 != null) {
            v2_0 = v2_6.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        String v2_1 = this.thirdUserNickName;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.thirdFriendId;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_6 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.thirdFriendNickName;
        if (v2_5 != null) {
            v1_0 = v2_5.hashCode();
        }
        return (((v0_6 + v1_0) * 31) + this.msgs.hashCode());
    }

    public final void setMsgs(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgs = p2;
        return;
    }

    public final void setThirdFriendId(String p1)
    {
        this.thirdFriendId = p1;
        return;
    }

    public final void setThirdFriendNickName(String p1)
    {
        this.thirdFriendNickName = p1;
        return;
    }

    public final void setThirdUserId(String p1)
    {
        this.thirdUserId = p1;
        return;
    }

    public final void setThirdUserNickName(String p1)
    {
        this.thirdUserNickName = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.title;
        String v1 = this.thirdUserId;
        String v2 = this.thirdUserNickName;
        String v3 = this.thirdFriendId;
        String v4 = this.thirdFriendNickName;
        java.util.List v5 = this.msgs;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ChatMessageModel(title=");
        v6_1.append(v0_0);
        v6_1.append(", thirdUserId=");
        v6_1.append(v1);
        v6_1.append(", thirdUserNickName=");
        v6_1.append(v2);
        v6_1.append(", thirdFriendId=");
        v6_1.append(v3);
        v6_1.append(", thirdFriendNickName=");
        v6_1.append(v4);
        v6_1.append(", msgs=");
        v6_1.append(v5);
        v6_1.append(")");
        return v6_1.toString();
    }
}
