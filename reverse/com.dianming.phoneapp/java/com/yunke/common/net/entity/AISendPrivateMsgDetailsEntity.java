package com.yunke.common.net.entity;
public final class AISendPrivateMsgDetailsEntity {
    private String reply;
    private String text;
    private String thirdFriendId;
    private String thirdFriendNickName;
    private String thirdUserId;
    private String thirdUserNickName;
    private String type;

    public AISendPrivateMsgDetailsEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public AISendPrivateMsgDetailsEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "text");
        this.type = p2;
        this.thirdUserId = p3;
        this.thirdUserNickName = p4;
        this.thirdFriendId = p5;
        this.thirdFriendNickName = p6;
        this.reply = p7;
        this.text = p8;
        return;
    }

    public synthetic AISendPrivateMsgDetailsEntity(String p2, String p3, String p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 1) != 0) {
            p2 = "";
        }
        if ((p9 & 2) != 0) {
            p3 = "";
        }
        if ((p9 & 4) != 0) {
            p4 = "";
        }
        if ((p9 & 8) != 0) {
            p5 = "";
        }
        if ((p9 & 16) != 0) {
            p6 = "";
        }
        if ((p9 & 32) != 0) {
            p7 = "";
        }
        String v9_2;
        if ((p9 & 64) == 0) {
            v9_2 = p8;
        } else {
            v9_2 = "";
        }
        this(p2, p3, p4, p5, p6, p7, v9_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity copy$default(com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.thirdUserId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.thirdUserNickName;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.thirdFriendId;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.thirdFriendNickName;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.reply;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.text;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.type;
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

    public final String component6()
    {
        return this.reply;
    }

    public final String component7()
    {
        return this.text;
    }

    public final com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity copy(String p10, String p11, String p12, String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "thirdUserId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "thirdUserNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "thirdFriendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "thirdFriendNickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "reply");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "text");
        return new com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.type, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).type)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserId, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).thirdUserId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdUserNickName, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).thirdUserNickName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendId, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).thirdFriendId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.thirdFriendNickName, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).thirdFriendNickName)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.reply, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).reply)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.text, ((com.yunke.common.net.entity.AISendPrivateMsgDetailsEntity) p5).text)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getReply()
    {
        return this.reply;
    }

    public final String getText()
    {
        return this.text;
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

    public final String getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        return ((((((((((((this.type.hashCode() * 31) + this.thirdUserId.hashCode()) * 31) + this.thirdUserNickName.hashCode()) * 31) + this.thirdFriendId.hashCode()) * 31) + this.thirdFriendNickName.hashCode()) * 31) + this.reply.hashCode()) * 31) + this.text.hashCode());
    }

    public final void setReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.reply = p2;
        return;
    }

    public final void setText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.text = p2;
        return;
    }

    public final void setThirdFriendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendId = p2;
        return;
    }

    public final void setThirdFriendNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdFriendNickName = p2;
        return;
    }

    public final void setThirdUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserId = p2;
        return;
    }

    public final void setThirdUserNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.thirdUserNickName = p2;
        return;
    }

    public final void setType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.type = p2;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("AISendPrivateMsgDetailsEntity(type=");
        v0_1.append(this.type);
        v0_1.append(", thirdUserId=");
        v0_1.append(this.thirdUserId);
        v0_1.append(", thirdUserNickName=");
        v0_1.append(this.thirdUserNickName);
        v0_1.append(", thirdFriendId=");
        v0_1.append(this.thirdFriendId);
        v0_1.append(", thirdFriendNickName=");
        v0_1.append(this.thirdFriendNickName);
        v0_1.append(", reply=");
        v0_1.append(this.reply);
        v0_1.append(", text=");
        v0_1.append(this.text);
        v0_1.append(41);
        return v0_1.toString();
    }
}
