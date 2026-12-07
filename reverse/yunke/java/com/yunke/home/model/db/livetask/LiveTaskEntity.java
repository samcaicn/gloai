package com.yunke.home.model.db.livetask;
public final class LiveTaskEntity {
    private final int autoStart;
    private final String date;
    private final long duration;
    private final long endTime;
    private final boolean isCreateByUser;
    private final int livePlatform;
    private final int liveRadio;
    private final String liveTitle;
    private final String liveUrl;
    private final String name;
    private final String roomCode;
    private final String roomNumber;
    private final long startTime;
    private final boolean stopByUser;
    private final long taskId;
    private final int type;

    public LiveTaskEntity(long p3, String p5, String p6, String p7, long p8, long p10, long p12, int p14, int p15, String p16, boolean p17, boolean p18, int p19, String p20, String p21, int p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "roomCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "roomNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "date");
        this.taskId = p3;
        this.name = p5;
        this.roomCode = p6;
        this.roomNumber = p7;
        this.startTime = p8;
        this.endTime = p10;
        this.duration = p12;
        this.liveRadio = p14;
        this.autoStart = p15;
        this.date = p16;
        this.isCreateByUser = p17;
        this.stopByUser = p18;
        this.livePlatform = p19;
        this.liveTitle = p20;
        this.liveUrl = p21;
        this.type = p22;
        return;
    }

    public synthetic LiveTaskEntity(long p25, String p27, String p28, String p29, long p30, long p32, long p34, int p36, int p37, String p38, boolean p39, boolean p40, int p41, String p42, String p43, int p44, int p45, kotlin.jvm.internal.DefaultConstructorMarker p46)
    {
        boolean v18;
        if ((p45 & 1024) == 0) {
            v18 = p39;
        } else {
            v18 = 0;
        }
        boolean v19;
        if ((p45 & 2048) == 0) {
            v19 = p40;
        } else {
            v19 = 0;
        }
        int v20;
        if ((p45 & 4096) == 0) {
            v20 = p41;
        } else {
            v20 = 1;
        }
        String v21;
        if ((p45 & 8192) == 0) {
            v21 = p42;
        } else {
            v21 = 0;
        }
        String v22;
        if ((p45 & 16384) == 0) {
            v22 = p43;
        } else {
            v22 = 0;
        }
        int v23;
        if ((p45 & 32768) == 0) {
            v23 = p44;
        } else {
            v23 = 1;
        }
        this(p25, p27, p28, p29, p30, p32, p34, p36, p37, p38, v18, v19, v20, v21, v22, v23);
        return;
    }

    public static synthetic com.yunke.home.model.db.livetask.LiveTaskEntity copy$default(com.yunke.home.model.db.livetask.LiveTaskEntity p19, long p20, String p22, String p23, String p24, long p25, long p27, long p29, int p31, int p32, String p33, boolean p34, boolean p35, int p36, String p37, String p38, int p39, int p40, Object p41)
    {
        String v2_1;
        if ((p40 & 1) == 0) {
            v2_1 = p20;
        } else {
            v2_1 = p19.taskId;
        }
        String v4_1;
        if ((p40 & 2) == 0) {
            v4_1 = p22;
        } else {
            v4_1 = p19.name;
        }
        String v5_1;
        if ((p40 & 4) == 0) {
            v5_1 = p23;
        } else {
            v5_1 = p19.roomCode;
        }
        String v6_1;
        if ((p40 & 8) == 0) {
            v6_1 = p24;
        } else {
            v6_1 = p19.roomNumber;
        }
        long v7_1;
        if ((p40 & 16) == 0) {
            v7_1 = p25;
        } else {
            v7_1 = p19.startTime;
        }
        long v9_1;
        if ((p40 & 32) == 0) {
            v9_1 = p27;
        } else {
            v9_1 = p19.endTime;
        }
        long v11_1;
        if ((p40 & 64) == 0) {
            v11_1 = p29;
        } else {
            v11_1 = p19.duration;
        }
        int v13_1;
        if ((p40 & 128) == 0) {
            v13_1 = p31;
        } else {
            v13_1 = p19.liveRadio;
        }
        int v14_1;
        if ((p40 & 256) == 0) {
            v14_1 = p32;
        } else {
            v14_1 = p19.autoStart;
        }
        String v15_1;
        if ((p40 & 512) == 0) {
            v15_1 = p33;
        } else {
            v15_1 = p19.date;
        }
        String v2_3;
        if ((p40 & 1024) == 0) {
            v2_3 = p34;
        } else {
            v2_3 = p19.isCreateByUser;
        }
        boolean v3_1;
        if ((p40 & 2048) == 0) {
            v3_1 = p35;
        } else {
            v3_1 = p19.stopByUser;
        }
        String v2_5;
        if ((p40 & 4096) == 0) {
            v2_5 = p36;
        } else {
            v2_5 = p19.livePlatform;
        }
        String v2_7;
        if ((p40 & 8192) == 0) {
            v2_7 = p37;
        } else {
            v2_7 = p19.liveTitle;
        }
        String v2_9;
        if ((p40 & 16384) == 0) {
            v2_9 = p38;
        } else {
            v2_9 = p19.liveUrl;
        }
        int v40_1;
        if ((p40 & 32768) == 0) {
            v40_1 = p39;
        } else {
            v40_1 = p19.type;
        }
        return p19.copy(v2_1, v4_1, v5_1, v6_1, v7_1, v9_1, v11_1, v13_1, v14_1, v15_1, v2_3, v3_1, v2_5, v2_7, v2_9, v40_1);
    }

    public final long component1()
    {
        return this.taskId;
    }

    public final String component10()
    {
        return this.date;
    }

    public final boolean component11()
    {
        return this.isCreateByUser;
    }

    public final boolean component12()
    {
        return this.stopByUser;
    }

    public final int component13()
    {
        return this.livePlatform;
    }

    public final String component14()
    {
        return this.liveTitle;
    }

    public final String component15()
    {
        return this.liveUrl;
    }

    public final int component16()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.roomCode;
    }

    public final String component4()
    {
        return this.roomNumber;
    }

    public final long component5()
    {
        return this.startTime;
    }

    public final long component6()
    {
        return this.endTime;
    }

    public final long component7()
    {
        return this.duration;
    }

    public final int component8()
    {
        return this.liveRadio;
    }

    public final int component9()
    {
        return this.autoStart;
    }

    public final com.yunke.home.model.db.livetask.LiveTaskEntity copy(long p23, String p25, String p26, String p27, long p28, long p30, long p32, int p34, int p35, String p36, boolean p37, boolean p38, int p39, String p40, String p41, int p42)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "roomCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "roomNumber");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "date");
        return new com.yunke.home.model.db.livetask.LiveTaskEntity(p23, p25, p26, p27, p28, p30, p32, p34, p35, p36, p37, p38, p39, p40, p41, p42);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.livetask.LiveTaskEntity)) {
                if (this.taskId == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).taskId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomCode, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).roomCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomNumber, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).roomNumber)) {
                                if (this.startTime == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).startTime) {
                                    if (this.endTime == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).endTime) {
                                        if (this.duration == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).duration) {
                                            if (this.liveRadio == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).liveRadio) {
                                                if (this.autoStart == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).autoStart) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.date, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).date)) {
                                                        if (this.isCreateByUser == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).isCreateByUser) {
                                                            if (this.stopByUser == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).stopByUser) {
                                                                if (this.livePlatform == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).livePlatform) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTitle, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).liveTitle)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveUrl, ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).liveUrl)) {
                                                                            if (this.type == ((com.yunke.home.model.db.livetask.LiveTaskEntity) p8).type) {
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

    public final int getAutoStart()
    {
        return this.autoStart;
    }

    public final String getDate()
    {
        return this.date;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final int getLivePlatform()
    {
        return this.livePlatform;
    }

    public final int getLiveRadio()
    {
        return this.liveRadio;
    }

    public final String getLiveTitle()
    {
        return this.liveTitle;
    }

    public final String getLiveUrl()
    {
        return this.liveUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getRoomCode()
    {
        return this.roomCode;
    }

    public final String getRoomNumber()
    {
        return this.roomNumber;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final boolean getStopByUser()
    {
        return this.stopByUser;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        String v1_23;
        int v0_10 = (Long.hashCode(this.taskId) * 31);
        String v1_9 = this.name;
        int v2 = 0;
        if (v1_9 != null) {
            v1_23 = v1_9.hashCode();
        } else {
            v1_23 = 0;
        }
        String v1_21;
        int v0_26 = ((((((((((((((((((((((((v0_10 + v1_23) * 31) + this.roomCode.hashCode()) * 31) + this.roomNumber.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.liveRadio)) * 31) + Integer.hashCode(this.autoStart)) * 31) + this.date.hashCode()) * 31) + Boolean.hashCode(this.isCreateByUser)) * 31) + Boolean.hashCode(this.stopByUser)) * 31) + Integer.hashCode(this.livePlatform)) * 31);
        String v1_20 = this.liveTitle;
        if (v1_20 != null) {
            v1_21 = v1_20.hashCode();
        } else {
            v1_21 = 0;
        }
        int v0_28 = ((v0_26 + v1_21) * 31);
        String v1_22 = this.liveUrl;
        if (v1_22 != null) {
            v2 = v1_22.hashCode();
        }
        return (((v0_28 + v2) * 31) + Integer.hashCode(this.type));
    }

    public final boolean isCreateByUser()
    {
        return this.isCreateByUser;
    }

    public String toString()
    {
        String v1_0 = this.taskId;
        String v3 = this.name;
        String v4 = this.roomCode;
        String v5 = this.roomNumber;
        long v6 = this.startTime;
        long v8 = this.endTime;
        long v10 = this.duration;
        int v12 = this.liveRadio;
        int v13 = this.autoStart;
        String v14 = this.date;
        boolean v16 = this.isCreateByUser;
        boolean v17 = this.stopByUser;
        int v18 = this.livePlatform;
        String v19 = this.liveTitle;
        String v15_4 = this.liveUrl;
        int v21_1 = this.type;
        String v0_3 = new StringBuilder();
        String v20 = v15_4;
        v0_3.append("LiveTaskEntity(taskId=");
        v0_3.append(v1_0);
        v0_3.append(", name=");
        v0_3.append(v3);
        v0_3.append(", roomCode=");
        v0_3.append(v4);
        v0_3.append(", roomNumber=");
        v0_3.append(v5);
        v0_3.append(", startTime=");
        v0_3.append(v6);
        v0_3.append(", endTime=");
        v0_3.append(v8);
        v0_3.append(", duration=");
        v0_3.append(v10);
        v0_3.append(", liveRadio=");
        v0_3.append(v12);
        v0_3.append(", autoStart=");
        v0_3.append(v13);
        v0_3.append(", date=");
        v0_3.append(v14);
        v0_3.append(", isCreateByUser=");
        v0_3.append(v16);
        v0_3.append(", stopByUser=");
        v0_3.append(v17);
        v0_3.append(", livePlatform=");
        v0_3.append(v18);
        v0_3.append(", liveTitle=");
        v0_3.append(v19);
        v0_3.append(", liveUrl=");
        v0_3.append(v20);
        v0_3.append(", type=");
        v0_3.append(v21_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
