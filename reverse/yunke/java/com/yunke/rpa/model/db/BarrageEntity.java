package com.yunke.rpa.model.db;
public final class BarrageEntity {
    private String cloudUuid;
    private final boolean hideNickName;
    private long id;
    private boolean isUpload;
    private final String msg;
    private String msgKey;
    private final Integer msgType;
    private final String nickname;
    private java.util.Date recordTime;
    private final long taskId;
    private final String uid;

    public BarrageEntity(long p2, long p4, String p6, String p7, boolean p8, String p9, java.util.Date p10, boolean p11, String p12, Integer p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "msg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "recordTime");
        this.id = p2;
        this.taskId = p4;
        this.nickname = p6;
        this.uid = p7;
        this.hideNickName = p8;
        this.msg = p9;
        this.recordTime = p10;
        this.isUpload = p11;
        this.msgKey = p12;
        this.msgType = p13;
        this.cloudUuid = p14;
        return;
    }

    public synthetic BarrageEntity(long p18, long p20, String p22, String p23, boolean p24, String p25, java.util.Date p26, boolean p27, String p28, Integer p29, String p30, int p31, kotlin.jvm.internal.DefaultConstructorMarker p32)
    {
        long v4;
        if ((p31 & 1) == 0) {
            v4 = p18;
        } else {
            v4 = 0;
        }
        String v8;
        if ((p31 & 4) == 0) {
            v8 = p22;
        } else {
            v8 = "";
        }
        String v9;
        if ((p31 & 8) == 0) {
            v9 = p23;
        } else {
            v9 = "";
        }
        String v11;
        if ((p31 & 32) == 0) {
            v11 = p25;
        } else {
            v11 = "";
        }
        java.util.Date v12;
        if ((p31 & 64) == 0) {
            v12 = p26;
        } else {
            v12 = new java.util.Date();
        }
        boolean v13;
        if ((p31 & 128) == 0) {
            v13 = p27;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p31 & 256) == 0) {
            v14 = p28;
        } else {
            v14 = "";
        }
        Integer v15;
        if ((p31 & 512) == 0) {
            v15 = p29;
        } else {
            v15 = Integer.valueOf(0);
        }
        String v16;
        if ((p31 & 1024) == 0) {
            v16 = p30;
        } else {
            v16 = 0;
        }
        this(v4, p20, v8, v9, p24, v11, v12, v13, v14, v15, v16);
        return;
    }

    public static synthetic com.yunke.rpa.model.db.BarrageEntity copy$default(com.yunke.rpa.model.db.BarrageEntity p13, long p14, long p16, String p18, String p19, boolean p20, String p21, java.util.Date p22, boolean p23, String p24, Integer p25, String p26, int p27, Object p28)
    {
        long v1_1;
        if ((p27 & 1) == 0) {
            v1_1 = p14;
        } else {
            v1_1 = p13.id;
        }
        long v3_1;
        if ((p27 & 2) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p13.taskId;
        }
        String v5_0;
        if ((p27 & 4) == 0) {
            v5_0 = p18;
        } else {
            v5_0 = p13.nickname;
        }
        String v6_1;
        if ((p27 & 8) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p13.uid;
        }
        boolean v7_1;
        if ((p27 & 16) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p13.hideNickName;
        }
        String v8_1;
        if ((p27 & 32) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p13.msg;
        }
        java.util.Date v9_1;
        if ((p27 & 64) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p13.recordTime;
        }
        boolean v10_1;
        if ((p27 & 128) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p13.isUpload;
        }
        String v11_1;
        if ((p27 & 256) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p13.msgKey;
        }
        Integer v12_1;
        if ((p27 & 512) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = p13.msgType;
        }
        String v27_1;
        if ((p27 & 1024) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = p13.cloudUuid;
        }
        return p13.copy(v1_1, v3_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
    }

    public final long component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.msgType;
    }

    public final String component11()
    {
        return this.cloudUuid;
    }

    public final long component2()
    {
        return this.taskId;
    }

    public final String component3()
    {
        return this.nickname;
    }

    public final String component4()
    {
        return this.uid;
    }

    public final boolean component5()
    {
        return this.hideNickName;
    }

    public final String component6()
    {
        return this.msg;
    }

    public final java.util.Date component7()
    {
        return this.recordTime;
    }

    public final boolean component8()
    {
        return this.isUpload;
    }

    public final String component9()
    {
        return this.msgKey;
    }

    public final com.yunke.rpa.model.db.BarrageEntity copy(long p15, long p17, String p19, String p20, boolean p21, String p22, java.util.Date p23, boolean p24, String p25, Integer p26, String p27)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "nickname");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "msg");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "recordTime");
        return new com.yunke.rpa.model.db.BarrageEntity(p15, p17, p19, p20, p21, p22, p23, p24, p25, p26, p27);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.rpa.model.db.BarrageEntity)) {
                if (this.id == ((com.yunke.rpa.model.db.BarrageEntity) p8).id) {
                    if (this.taskId == ((com.yunke.rpa.model.db.BarrageEntity) p8).taskId) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.rpa.model.db.BarrageEntity) p8).nickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.uid, ((com.yunke.rpa.model.db.BarrageEntity) p8).uid)) {
                                if (this.hideNickName == ((com.yunke.rpa.model.db.BarrageEntity) p8).hideNickName) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msg, ((com.yunke.rpa.model.db.BarrageEntity) p8).msg)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.recordTime, ((com.yunke.rpa.model.db.BarrageEntity) p8).recordTime)) {
                                            if (this.isUpload == ((com.yunke.rpa.model.db.BarrageEntity) p8).isUpload) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgKey, ((com.yunke.rpa.model.db.BarrageEntity) p8).msgKey)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.msgType, ((com.yunke.rpa.model.db.BarrageEntity) p8).msgType)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.cloudUuid, ((com.yunke.rpa.model.db.BarrageEntity) p8).cloudUuid)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCloudUuid()
    {
        return this.cloudUuid;
    }

    public final boolean getHideNickName()
    {
        return this.hideNickName;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getMsg()
    {
        return this.msg;
    }

    public final String getMsgKey()
    {
        return this.msgKey;
    }

    public final Integer getMsgType()
    {
        return this.msgType;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final java.util.Date getRecordTime()
    {
        return this.recordTime;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final String getUid()
    {
        return this.uid;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = b.a.a(com.yunke.live.business.avsync.j.a(this.taskId, (Long.hashCode(this.id) * 31), 31), this.nickname, 31);
        int v2_0 = this.uid;
        int v3 = 0;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        int v2_11;
        int v0_10 = ((Boolean.hashCode(this.isUpload) + ((this.recordTime.hashCode() + b.a.a(((Boolean.hashCode(this.hideNickName) + ((v0_1 + v2_1) * 31)) * int v1), this.msg, 31)) * 31)) * 31);
        int v2_10 = this.msgKey;
        if (v2_10 != 0) {
            v2_11 = v2_10.hashCode();
        } else {
            v2_11 = 0;
        }
        int v2_13;
        int v0_13 = ((v0_10 + v2_11) * 31);
        int v2_12 = this.msgType;
        if (v2_12 != 0) {
            v2_13 = v2_12.hashCode();
        } else {
            v2_13 = 0;
        }
        int v0_15 = ((v0_13 + v2_13) * 31);
        String v4_1 = this.cloudUuid;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_15 + v3);
    }

    public final boolean isUpload()
    {
        return this.isUpload;
    }

    public final void setCloudUuid(String p1)
    {
        this.cloudUuid = p1;
        return;
    }

    public final void setId(long p1)
    {
        this.id = p1;
        return;
    }

    public final void setMsgKey(String p1)
    {
        this.msgKey = p1;
        return;
    }

    public final void setRecordTime(java.util.Date p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.recordTime = p2;
        return;
    }

    public final void setUpload(boolean p1)
    {
        this.isUpload = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v2 = this.taskId;
        String v4 = this.nickname;
        String v5 = this.uid;
        boolean v6 = this.hideNickName;
        String v7 = this.msg;
        java.util.Date v8 = this.recordTime;
        boolean v9 = this.isUpload;
        String v10 = this.msgKey;
        Integer v11 = this.msgType;
        String v14_1 = this.cloudUuid;
        StringBuilder v12_1 = new StringBuilder();
        v12_1.append("BarrageEntity(id=");
        v12_1.append(v0_0);
        v12_1.append(", taskId=");
        v12_1.append(v2);
        v12_1.append(", nickname=");
        v12_1.append(v4);
        v12_1.append(", uid=");
        v12_1.append(v5);
        v12_1.append(", hideNickName=");
        v12_1.append(v6);
        v12_1.append(", msg=");
        v12_1.append(v7);
        v12_1.append(", recordTime=");
        v12_1.append(v8);
        v12_1.append(", isUpload=");
        v12_1.append(v9);
        v12_1.append(", msgKey=");
        v12_1.append(v10);
        v12_1.append(", msgType=");
        v12_1.append(v11);
        v12_1.append(", cloudUuid=");
        v12_1.append(v14_1);
        v12_1.append(")");
        return v12_1.toString();
    }
}
