package com.yunke.home.model.db.livetask;
public final class LiveTaskDetailEntity {
    private final String aspect;
    private final long duration;
    private final long endTime;
    private final int height;
    private final String id;
    private final boolean isAudio;
    private boolean isDownloadCompleted;
    private final String name;
    private final int portrait;
    private final String sourceUrl;
    private final long startTime;
    private final long taskId;
    private final String transcodeUrl;
    private final int width;

    public LiveTaskDetailEntity(String p2, String p3, long p4, long p6, long p8, String p10, String p11, int p12, int p13, boolean p14, String p15, int p16, long p17, boolean p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "sourceUrl");
        this.id = p2;
        this.name = p3;
        this.startTime = p4;
        this.endTime = p6;
        this.duration = p8;
        this.sourceUrl = p10;
        this.transcodeUrl = p11;
        this.width = p12;
        this.height = p13;
        this.isAudio = p14;
        this.aspect = p15;
        this.portrait = p16;
        this.taskId = p17;
        this.isDownloadCompleted = p19;
        return;
    }

    public synthetic LiveTaskDetailEntity(String p23, String p24, long p25, long p27, long p29, String p31, String p32, int p33, int p34, boolean p35, String p36, int p37, long p38, boolean p40, int p41, kotlin.jvm.internal.DefaultConstructorMarker p42)
    {
        String v13;
        if ((p41 & 64) == 0) {
            v13 = p32;
        } else {
            v13 = 0;
        }
        boolean v16;
        if ((p41 & 512) == 0) {
            v16 = p35;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p41 & 1024) == 0) {
            v17 = p36;
        } else {
            v17 = 0;
        }
        String v5;
        int v14;
        long v19;
        int v15;
        com.yunke.home.model.db.livetask.LiveTaskDetailEntity v3_0;
        String v4;
        long v6;
        String v12;
        long v8;
        boolean v21;
        int v18;
        long v10;
        if ((p41 & 8192) == 0) {
            v21 = p40;
            v3_0 = this;
            v4 = p23;
            v5 = p24;
            v6 = p25;
            v8 = p27;
            v10 = p29;
            v12 = p31;
            v14 = p33;
            v15 = p34;
            v18 = p37;
            v19 = p38;
        } else {
            v21 = 0;
            v4 = p23;
            v5 = p24;
            v6 = p25;
            v8 = p27;
            v10 = p29;
            v12 = p31;
            v14 = p33;
            v15 = p34;
            v18 = p37;
            v19 = p38;
            v3_0 = this;
        }
        v3_0(v4, v5, v6, v8, v10, v12, v13, v14, v15, v16, v17, v18, v19, v21);
        return;
    }

    public static synthetic com.yunke.home.model.db.livetask.LiveTaskDetailEntity copy$default(com.yunke.home.model.db.livetask.LiveTaskDetailEntity p16, String p17, String p18, long p19, long p21, long p23, String p25, String p26, int p27, int p28, boolean p29, String p30, int p31, long p32, boolean p34, int p35, Object p36)
    {
        long v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.name;
        }
        long v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.startTime;
        }
        long v6_1;
        if ((p35 & 8) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.endTime;
        }
        long v8_1;
        if ((p35 & 16) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.duration;
        }
        String v10_1;
        if ((p35 & 32) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.sourceUrl;
        }
        String v11_1;
        if ((p35 & 64) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.transcodeUrl;
        }
        int v12_1;
        if ((p35 & 128) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.width;
        }
        int v13_1;
        if ((p35 & 256) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.height;
        }
        boolean v14_1;
        if ((p35 & 512) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.isAudio;
        }
        String v15_1;
        if ((p35 & 1024) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.aspect;
        }
        long v2_3;
        if ((p35 & 2048) == 0) {
            v2_3 = p31;
        } else {
            v2_3 = p16.portrait;
        }
        long v2_5;
        if ((p35 & 4096) == 0) {
            v2_5 = p32;
        } else {
            v2_5 = p16.taskId;
        }
        boolean v35_1;
        if ((p35 & 8192) == 0) {
            v35_1 = p34;
        } else {
            v35_1 = p16.isDownloadCompleted;
        }
        return p16.copy(v2_1, v3_1, v4_1, v6_1, v8_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v2_3, v2_5, v35_1);
    }

    public final String component1()
    {
        return this.id;
    }

    public final boolean component10()
    {
        return this.isAudio;
    }

    public final String component11()
    {
        return this.aspect;
    }

    public final int component12()
    {
        return this.portrait;
    }

    public final long component13()
    {
        return this.taskId;
    }

    public final boolean component14()
    {
        return this.isDownloadCompleted;
    }

    public final String component2()
    {
        return this.name;
    }

    public final long component3()
    {
        return this.startTime;
    }

    public final long component4()
    {
        return this.endTime;
    }

    public final long component5()
    {
        return this.duration;
    }

    public final String component6()
    {
        return this.sourceUrl;
    }

    public final String component7()
    {
        return this.transcodeUrl;
    }

    public final int component8()
    {
        return this.width;
    }

    public final int component9()
    {
        return this.height;
    }

    public final com.yunke.home.model.db.livetask.LiveTaskDetailEntity copy(String p21, String p22, long p23, long p25, long p27, String p29, String p30, int p31, int p32, boolean p33, String p34, int p35, long p36, boolean p38)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "sourceUrl");
        return new com.yunke.home.model.db.livetask.LiveTaskDetailEntity(p21, p22, p23, p25, p27, p29, p30, p31, p32, p33, p34, p35, p36, p38);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.livetask.LiveTaskDetailEntity)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).name)) {
                        if (this.startTime == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).startTime) {
                            if (this.endTime == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).endTime) {
                                if (this.duration == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).duration) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sourceUrl, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).sourceUrl)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.transcodeUrl, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).transcodeUrl)) {
                                            if (this.width == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).width) {
                                                if (this.height == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).height) {
                                                    if (this.isAudio == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).isAudio) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.aspect, ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).aspect)) {
                                                            if (this.portrait == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).portrait) {
                                                                if (this.taskId == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).taskId) {
                                                                    if (this.isDownloadCompleted == ((com.yunke.home.model.db.livetask.LiveTaskDetailEntity) p8).isDownloadCompleted) {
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
            return 1;
        }
    }

    public final String getAspect()
    {
        return this.aspect;
    }

    public final long getDuration()
    {
        return this.duration;
    }

    public final long getEndTime()
    {
        return this.endTime;
    }

    public final int getHeight()
    {
        return this.height;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getPortrait()
    {
        return this.portrait;
    }

    public final String getSourceUrl()
    {
        return this.sourceUrl;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public final String getTranscodeUrl()
    {
        return this.transcodeUrl;
    }

    public final int getWidth()
    {
        return this.width;
    }

    public int hashCode()
    {
        int v1_8;
        int v0_9 = (((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.duration)) * 31) + this.sourceUrl.hashCode()) * 31);
        int v1_7 = this.transcodeUrl;
        int v2 = 0;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_18 = ((((((((v0_9 + v1_8) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Boolean.hashCode(this.isAudio)) * 31);
        int v1_16 = this.aspect;
        if (v1_16 != 0) {
            v2 = v1_16.hashCode();
        }
        return (((((((v0_18 + v2) * 31) + Integer.hashCode(this.portrait)) * 31) + Long.hashCode(this.taskId)) * 31) + Boolean.hashCode(this.isDownloadCompleted));
    }

    public final boolean isAudio()
    {
        return this.isAudio;
    }

    public final boolean isDownloadCompleted()
    {
        return this.isDownloadCompleted;
    }

    public final void setDownloadCompleted(boolean p1)
    {
        this.isDownloadCompleted = p1;
        return;
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.name;
        long v3 = this.startTime;
        long v5 = this.endTime;
        long v7 = this.duration;
        String v9 = this.sourceUrl;
        String v10 = this.transcodeUrl;
        int v11 = this.width;
        int v12 = this.height;
        boolean v13 = this.isAudio;
        String v16 = this.aspect;
        int v17 = this.portrait;
        String v14_1 = this.taskId;
        boolean v20_1 = this.isDownloadCompleted;
        String v0_3 = new StringBuilder();
        long v18 = v14_1;
        v0_3.append("LiveTaskDetailEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", name=");
        v0_3.append(v2);
        v0_3.append(", startTime=");
        v0_3.append(v3);
        v0_3.append(", endTime=");
        v0_3.append(v5);
        v0_3.append(", duration=");
        v0_3.append(v7);
        v0_3.append(", sourceUrl=");
        v0_3.append(v9);
        v0_3.append(", transcodeUrl=");
        v0_3.append(v10);
        v0_3.append(", width=");
        v0_3.append(v11);
        v0_3.append(", height=");
        v0_3.append(v12);
        v0_3.append(", isAudio=");
        v0_3.append(v13);
        v0_3.append(", aspect=");
        v0_3.append(v16);
        v0_3.append(", portrait=");
        v0_3.append(v17);
        v0_3.append(", taskId=");
        v0_3.append(v18);
        v0_3.append(", isDownloadCompleted=");
        v0_3.append(v20_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
