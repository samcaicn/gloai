package com.yunke.rpa.model;
public final class UploadMsgRequest {
    private final String baiduRoomId;
    private final String content;
    private final int isSender;
    private final int kind;
    private final String nickName;
    private final String roomId;
    private final String taskId;

    public UploadMsgRequest(String p2, String p3, String p4, int p5, int p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskId");
        this.taskId = p2;
        this.roomId = p3;
        this.baiduRoomId = p4;
        this.kind = p5;
        this.isSender = p6;
        this.content = p7;
        this.nickName = p8;
        return;
    }

    public synthetic UploadMsgRequest(String p2, String p3, String p4, int p5, int p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 2) != 0) {
            p3 = 0;
        }
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 1;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.rpa.model.UploadMsgRequest copy$default(com.yunke.rpa.model.UploadMsgRequest p0, String p1, String p2, String p3, int p4, int p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.taskId;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.roomId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.baiduRoomId;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.kind;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.isSender;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.content;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.nickName;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.roomId;
    }

    public final String component3()
    {
        return this.baiduRoomId;
    }

    public final int component4()
    {
        return this.kind;
    }

    public final int component5()
    {
        return this.isSender;
    }

    public final String component6()
    {
        return this.content;
    }

    public final String component7()
    {
        return this.nickName;
    }

    public final com.yunke.rpa.model.UploadMsgRequest copy(String p9, String p10, String p11, int p12, int p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        return new com.yunke.rpa.model.UploadMsgRequest(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.rpa.model.UploadMsgRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.taskId, ((com.yunke.rpa.model.UploadMsgRequest) p5).taskId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.rpa.model.UploadMsgRequest) p5).roomId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.baiduRoomId, ((com.yunke.rpa.model.UploadMsgRequest) p5).baiduRoomId)) {
                            if (this.kind == ((com.yunke.rpa.model.UploadMsgRequest) p5).kind) {
                                if (this.isSender == ((com.yunke.rpa.model.UploadMsgRequest) p5).isSender) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.rpa.model.UploadMsgRequest) p5).content)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickName, ((com.yunke.rpa.model.UploadMsgRequest) p5).nickName)) {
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

    public final String getBaiduRoomId()
    {
        return this.baiduRoomId;
    }

    public final String getContent()
    {
        return this.content;
    }

    public final int getKind()
    {
        return this.kind;
    }

    public final String getNickName()
    {
        return this.nickName;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        int v2_0;
        int v0_11 = (this.taskId.hashCode() * 31);
        int v2_7 = this.roomId;
        int v3 = 0;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.baiduRoomId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_6;
        int v0_7 = com.yunke.live.business.avsync.i.a(this.isSender, com.yunke.live.business.avsync.i.a(this.kind, ((v0_2 + v2_2) * 31), 31), 31);
        int v2_5 = this.content;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_9 = ((v0_7 + v2_6) * 31);
        String v4_1 = this.nickName;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_9 + v3);
    }

    public final int isSender()
    {
        return this.isSender;
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        String v1 = this.roomId;
        String v2 = this.baiduRoomId;
        int v3 = this.kind;
        int v4 = this.isSender;
        String v5 = this.content;
        String v8_3 = this.nickName;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("UploadMsgRequest(taskId=");
        v6_1.append(v0_0);
        v6_1.append(", roomId=");
        v6_1.append(v1);
        v6_1.append(", baiduRoomId=");
        v6_1.append(v2);
        v6_1.append(", kind=");
        v6_1.append(v3);
        v6_1.append(", isSender=");
        v6_1.append(v4);
        v6_1.append(", content=");
        v6_1.append(v5);
        v6_1.append(", nickName=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
