package com.yunke.helper.entity;
public final class PrivateSendMessageMqttEntity {
    public static final int $stable = 8;
    private String id;
    private java.util.List msgContentList;
    private String nickName;
    private String receiverWechatId;
    private String senderWechatId;

    static PrivateSendMessageMqttEntity()
    {
        return;
    }

    public PrivateSendMessageMqttEntity(String p2, String p3, String p4, String p5, java.util.List p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "receiverWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "senderWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "msgContentList");
        this.id = p2;
        this.nickName = p3;
        this.receiverWechatId = p4;
        this.senderWechatId = p5;
        this.msgContentList = p6;
        return;
    }

    public synthetic PrivateSendMessageMqttEntity(String p2, String p3, String p4, String p5, java.util.List p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        String v6_1;
        String v7_2;
        if ((p7 & 8) == 0) {
            v7_2 = p6;
            v6_1 = p5;
        } else {
            v7_2 = p6;
            v6_1 = "";
        }
        this(p2, p3, p4, v6_1, v7_2);
        return;
    }

    public static synthetic com.yunke.helper.entity.PrivateSendMessageMqttEntity copy$default(com.yunke.helper.entity.PrivateSendMessageMqttEntity p0, String p1, String p2, String p3, String p4, java.util.List p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.nickName;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.receiverWechatId;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.senderWechatId;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.msgContentList;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.nickName;
    }

    public final String component3()
    {
        return this.receiverWechatId;
    }

    public final String component4()
    {
        return this.senderWechatId;
    }

    public final java.util.List component5()
    {
        return this.msgContentList;
    }

    public final com.yunke.helper.entity.PrivateSendMessageMqttEntity copy(String p8, String p9, String p10, String p11, java.util.List p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "nickName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "receiverWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "senderWechatId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "msgContentList");
        return new com.yunke.helper.entity.PrivateSendMessageMqttEntity(p8, p9, p10, p11, p12);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.helper.entity.PrivateSendMessageMqttEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.helper.entity.PrivateSendMessageMqttEntity) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.helper.entity.PrivateSendMessageMqttEntity) p5).nickName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiverWechatId, ((com.yunke.helper.entity.PrivateSendMessageMqttEntity) p5).receiverWechatId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.senderWechatId, ((com.yunke.helper.entity.PrivateSendMessageMqttEntity) p5).senderWechatId)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgContentList, ((com.yunke.helper.entity.PrivateSendMessageMqttEntity) p5).msgContentList)) {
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
            return 1;
        }
    }

    public final String getId()
    {
        return this.id;
    }

    public final java.util.List getMsgContentList()
    {
        return this.msgContentList;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getReceiverWechatId()
    {
        return this.receiverWechatId;
    }

    public final String getSenderWechatId()
    {
        return this.senderWechatId;
    }

    public int hashCode()
    {
        return ((((((((this.id.hashCode() * 31) + this.nickName.hashCode()) * 31) + this.receiverWechatId.hashCode()) * 31) + this.senderWechatId.hashCode()) * 31) + this.msgContentList.hashCode());
    }

    public final void setId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.id = p2;
        return;
    }

    public final void setMsgContentList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgContentList = p2;
        return;
    }

    public final void setNickName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickName = p2;
        return;
    }

    public final void setReceiverWechatId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.receiverWechatId = p2;
        return;
    }

    public final void setSenderWechatId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.senderWechatId = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.nickName;
        String v2 = this.receiverWechatId;
        String v3 = this.senderWechatId;
        java.util.List v4 = this.msgContentList;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("PrivateSendMessageMqttEntity(id=");
        v5_1.append(v0_0);
        v5_1.append(", nickName=");
        v5_1.append(v1);
        v5_1.append(", receiverWechatId=");
        v5_1.append(v2);
        v5_1.append(", senderWechatId=");
        v5_1.append(v3);
        v5_1.append(", msgContentList=");
        v5_1.append(v4);
        v5_1.append(")");
        return v5_1.toString();
    }
}
