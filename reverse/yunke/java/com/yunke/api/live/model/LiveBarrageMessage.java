package com.yunke.api.live.model;
public final class LiveBarrageMessage implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private Integer friendType;
    private String id;
    private String msgContent;
    private String nickName;
    private String receiverWechatId;
    private String senderWechatId;
    private Integer wechatType;

    static LiveBarrageMessage()
    {
        com.yunke.api.live.model.LiveBarrageMessage.CREATOR = new com.yunke.api.live.model.LiveBarrageMessage$Creator();
        return;
    }

    public LiveBarrageMessage()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public LiveBarrageMessage(Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
    {
        this.friendType = p1;
        this.id = p2;
        this.msgContent = p3;
        this.nickName = p4;
        this.receiverWechatId = p5;
        this.senderWechatId = p6;
        this.wechatType = p7;
        return;
    }

    public synthetic LiveBarrageMessage(Integer p3, String p4, String p5, String p6, String p7, String p8, Integer p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        Integer v11_1 = Integer.valueOf(0);
        if ((p10 & 1) != 0) {
            p3 = v11_1;
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = "";
        }
        if ((p10 & 16) != 0) {
            p7 = "";
        }
        if ((p10 & 32) != 0) {
            p8 = "";
        }
        if ((p10 & 64) != 0) {
            p9 = v11_1;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.api.live.model.LiveBarrageMessage copy$default(com.yunke.api.live.model.LiveBarrageMessage p0, Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.friendType;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.id;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.msgContent;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.nickName;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.receiverWechatId;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.senderWechatId;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.wechatType;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final Integer component1()
    {
        return this.friendType;
    }

    public final String component2()
    {
        return this.id;
    }

    public final String component3()
    {
        return this.msgContent;
    }

    public final String component4()
    {
        return this.nickName;
    }

    public final String component5()
    {
        return this.receiverWechatId;
    }

    public final String component6()
    {
        return this.senderWechatId;
    }

    public final Integer component7()
    {
        return this.wechatType;
    }

    public final com.yunke.api.live.model.LiveBarrageMessage copy(Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7)
    {
        return new com.yunke.api.live.model.LiveBarrageMessage(p1, p2, p3, p4, p5, p6, p7);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.LiveBarrageMessage)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.friendType, ((com.yunke.api.live.model.LiveBarrageMessage) p5).friendType)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.LiveBarrageMessage) p5).id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgContent, ((com.yunke.api.live.model.LiveBarrageMessage) p5).msgContent)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.api.live.model.LiveBarrageMessage) p5).nickName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiverWechatId, ((com.yunke.api.live.model.LiveBarrageMessage) p5).receiverWechatId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.senderWechatId, ((com.yunke.api.live.model.LiveBarrageMessage) p5).senderWechatId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.wechatType, ((com.yunke.api.live.model.LiveBarrageMessage) p5).wechatType)) {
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

    public final Integer getFriendType()
    {
        return this.friendType;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getMsgContent()
    {
        return this.msgContent;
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

    public final Integer getWechatType()
    {
        return this.wechatType;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.friendType;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_13 = (v0_9 * 31);
        int v2_9 = this.id;
        if (v2_9 != 0) {
            v2_0 = v2_9.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_13 + v2_0) * 31);
        int v2_1 = this.msgContent;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.nickName;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.receiverWechatId;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.senderWechatId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v0_11 = ((v0_8 + v2_8) * 31);
        Integer v3_1 = this.wechatType;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_11 + v1);
    }

    public final void setFriendType(Integer p1)
    {
        this.friendType = p1;
        return;
    }

    public final void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public final void setMsgContent(String p1)
    {
        this.msgContent = p1;
        return;
    }

    public final void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public final void setReceiverWechatId(String p1)
    {
        this.receiverWechatId = p1;
        return;
    }

    public final void setSenderWechatId(String p1)
    {
        this.senderWechatId = p1;
        return;
    }

    public final void setWechatType(Integer p1)
    {
        this.wechatType = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.friendType;
        String v1 = this.id;
        String v2 = this.msgContent;
        String v3 = this.nickName;
        String v4 = this.receiverWechatId;
        String v5 = this.senderWechatId;
        String v8_3 = this.wechatType;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("LiveBarrageMessage(friendType=");
        v6_1.append(v0_0);
        v6_1.append(", id=");
        v6_1.append(v1);
        v6_1.append(", msgContent=");
        v6_1.append(v2);
        v6_1.append(", nickName=");
        v6_1.append(v3);
        v6_1.append(", receiverWechatId=");
        v6_1.append(v4);
        v6_1.append(", senderWechatId=");
        v6_1.append(v5);
        v6_1.append(", wechatType=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        String v4_6 = this.friendType;
        if (v4_6 != null) {
            p3.writeInt(1);
            p3.writeInt(v4_6.intValue());
        } else {
            p3.writeInt(0);
        }
        p3.writeString(this.id);
        p3.writeString(this.msgContent);
        p3.writeString(this.nickName);
        p3.writeString(this.receiverWechatId);
        p3.writeString(this.senderWechatId);
        int v2_1 = this.wechatType;
        if (v2_1 != 0) {
            p3.writeInt(1);
            p3.writeInt(v2_1.intValue());
            return;
        } else {
            p3.writeInt(0);
            return;
        }
    }
}
