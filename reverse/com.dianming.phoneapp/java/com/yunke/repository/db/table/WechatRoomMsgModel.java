package com.yunke.repository.db.table;
public final class WechatRoomMsgModel {
    private String content;
    private String contentReply;
    private int id;
    private boolean isSend;
    private String msgId;
    private String roomId;
    private String roomName;
    private String sendId;
    private String sendName;
    private long time;

    public WechatRoomMsgModel()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
        return;
    }

    public WechatRoomMsgModel(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, boolean p10, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "roomName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "contentReply");
        this.id = p2;
        this.msgId = p3;
        this.roomId = p4;
        this.roomName = p5;
        this.sendId = p6;
        this.sendName = p7;
        this.content = p8;
        this.contentReply = p9;
        this.isSend = p10;
        this.time = p11;
        return;
    }

    public synthetic WechatRoomMsgModel(int p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, boolean p11, long p12, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = 0;
        }
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = "";
        }
        if ((p14 & 8) != 0) {
            p6 = "";
        }
        if ((p14 & 16) != 0) {
            p7 = "";
        }
        if ((p14 & 32) != 0) {
            p8 = "";
        }
        if ((p14 & 64) != 0) {
            p9 = "";
        }
        if ((p14 & 128) != 0) {
            p10 = "";
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
        return;
    }

    public static synthetic com.yunke.repository.db.table.WechatRoomMsgModel copy$default(com.yunke.repository.db.table.WechatRoomMsgModel p0, int p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9, long p10, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.msgId;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.roomId;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.roomName;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.sendId;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.sendName;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.content;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.contentReply;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.isSend;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.time;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
    }

    public final int component1()
    {
        return this.id;
    }

    public final long component10()
    {
        return this.time;
    }

    public final String component2()
    {
        return this.msgId;
    }

    public final String component3()
    {
        return this.roomId;
    }

    public final String component4()
    {
        return this.roomName;
    }

    public final String component5()
    {
        return this.sendId;
    }

    public final String component6()
    {
        return this.sendName;
    }

    public final String component7()
    {
        return this.content;
    }

    public final String component8()
    {
        return this.contentReply;
    }

    public final boolean component9()
    {
        return this.isSend;
    }

    public final com.yunke.repository.db.table.WechatRoomMsgModel copy(int p14, String p15, String p16, String p17, String p18, String p19, String p20, String p21, boolean p22, long p23)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "msgId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "roomName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "sendId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "sendName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "contentReply");
        return new com.yunke.repository.db.table.WechatRoomMsgModel(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.repository.db.table.WechatRoomMsgModel)) {
                if (this.id == ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgId, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).msgId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).roomId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomName, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).roomName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendId, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).sendId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sendName, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).sendName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).content)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentReply, ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).contentReply)) {
                                                if (this.isSend == ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).isSend) {
                                                    if (this.time == ((com.yunke.repository.db.table.WechatRoomMsgModel) p8).time) {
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

    public final String getContent()
    {
        return this.content;
    }

    public final String getContentReply()
    {
        return this.contentReply;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getMsgId()
    {
        return this.msgId;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getRoomName()
    {
        return this.roomName;
    }

    public final String getSendId()
    {
        return this.sendId;
    }

    public final String getSendName()
    {
        return this.sendName;
    }

    public final long getTime()
    {
        return this.time;
    }

    public int hashCode()
    {
        int v0_13 = ((((((((((((((Integer.hashCode(this.id) * 31) + this.msgId.hashCode()) * 31) + this.roomId.hashCode()) * 31) + this.roomName.hashCode()) * 31) + this.sendId.hashCode()) * 31) + this.sendName.hashCode()) * 31) + this.content.hashCode()) * 31) + this.contentReply.hashCode());
        int v1_11 = this.isSend;
        if (v1_11 != 0) {
            v1_11 = 1;
        }
        return ((((v0_13 * 31) + v1_11) * 31) + Long.hashCode(this.time));
    }

    public final boolean isSend()
    {
        return this.isSend;
    }

    public final void setContent(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.content = p2;
        return;
    }

    public final void setContentReply(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.contentReply = p2;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setMsgId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.msgId = p2;
        return;
    }

    public final void setRoomId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roomId = p2;
        return;
    }

    public final void setRoomName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.roomName = p2;
        return;
    }

    public final void setSend(boolean p1)
    {
        this.isSend = p1;
        return;
    }

    public final void setSendId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendId = p2;
        return;
    }

    public final void setSendName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.sendName = p2;
        return;
    }

    public final void setTime(long p1)
    {
        this.time = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.msgId;
        String v2 = this.roomId;
        String v3 = this.roomName;
        String v4 = this.sendId;
        String v5 = this.sendName;
        String v6 = this.content;
        String v7 = this.contentReply;
        boolean v8 = this.isSend;
        long v9 = this.time;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("WechatRoomMsgModel(id=");
        v11_1.append(v0_0);
        v11_1.append(", msgId=");
        v11_1.append(v1);
        v11_1.append(", roomId=");
        v11_1.append(v2);
        v11_1.append(", roomName=");
        v11_1.append(v3);
        v11_1.append(", sendId=");
        v11_1.append(v4);
        v11_1.append(", sendName=");
        v11_1.append(v5);
        v11_1.append(", content=");
        v11_1.append(v6);
        v11_1.append(", contentReply=");
        v11_1.append(v7);
        v11_1.append(", isSend=");
        v11_1.append(v8);
        v11_1.append(", time=");
        v11_1.append(v9);
        v11_1.append(")");
        return v11_1.toString();
    }
}
