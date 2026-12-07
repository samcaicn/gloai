package com.yunke.home.model.db.livetask;
public final class LiveInfoEntity {
    private final String content;
    private final long duration;
    private final long endTime;
    private final int livePlatform;
    private final String liveTaskId;
    private final long startTime;
    private final int status;
    private final long taskId;

    public LiveInfoEntity(long p2, String p4, long p5, long p7, long p9, int p11, int p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        this.taskId = p2;
        this.liveTaskId = p4;
        this.startTime = p5;
        this.endTime = p7;
        this.duration = p9;
        this.status = p11;
        this.livePlatform = p12;
        this.content = p13;
        return;
    }

    public static synthetic com.yunke.home.model.db.livetask.LiveInfoEntity copy$default(com.yunke.home.model.db.livetask.LiveInfoEntity p13, long p14, String p16, long p17, long p19, long p21, int p23, int p24, String p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p14 = p13.taskId;
        }
        String v3;
        if ((p26 & 2) == 0) {
            v3 = p16;
        } else {
            v3 = p13.liveTaskId;
        }
        long v4;
        if ((p26 & 4) == 0) {
            v4 = p17;
        } else {
            v4 = p13.startTime;
        }
        long v6;
        if ((p26 & 8) == 0) {
            v6 = p19;
        } else {
            v6 = p13.endTime;
        }
        long v8;
        if ((p26 & 16) == 0) {
            v8 = p21;
        } else {
            v8 = p13.duration;
        }
        int v10;
        if ((p26 & 32) == 0) {
            v10 = p23;
        } else {
            v10 = p13.status;
        }
        int v11;
        if ((p26 & 64) == 0) {
            v11 = p24;
        } else {
            v11 = p13.livePlatform;
        }
        String v12;
        if ((p26 & 128) == 0) {
            v12 = p25;
        } else {
            v12 = p13.content;
        }
        return p13.copy(p14, v3, v4, v6, v8, v10, v11, v12);
    }

    public final long component1()
    {
        return this.taskId;
    }

    public final String component2()
    {
        return this.liveTaskId;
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

    public final int component6()
    {
        return this.status;
    }

    public final int component7()
    {
        return this.livePlatform;
    }

    public final String component8()
    {
        return this.content;
    }

    public final com.yunke.home.model.db.livetask.LiveInfoEntity copy(long p14, String p16, long p17, long p19, long p21, int p23, int p24, String p25)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "content");
        return new com.yunke.home.model.db.livetask.LiveInfoEntity(p14, p16, p17, p19, p21, p23, p24, p25);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.db.livetask.LiveInfoEntity)) {
                if (this.taskId == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).taskId) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.liveTaskId, ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).liveTaskId)) {
                        if (this.startTime == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).startTime) {
                            if (this.endTime == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).endTime) {
                                if (this.duration == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).duration) {
                                    if (this.status == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).status) {
                                        if (this.livePlatform == ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).livePlatform) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.db.livetask.LiveInfoEntity) p8).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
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

    public final String getLiveTaskId()
    {
        return this.liveTaskId;
    }

    public final long getStartTime()
    {
        return this.startTime;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public final long getTaskId()
    {
        return this.taskId;
    }

    public int hashCode()
    {
        return ((((((((((((((Long.hashCode(this.taskId) * 31) + this.liveTaskId.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Long.hashCode(this.duration)) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.livePlatform)) * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.taskId;
        String v2 = this.liveTaskId;
        long v3 = this.startTime;
        long v5 = this.endTime;
        long v7 = this.duration;
        int v9 = this.status;
        int v10 = this.livePlatform;
        String v13_3 = this.content;
        StringBuilder v11_1 = new StringBuilder();
        v11_1.append("LiveInfoEntity(taskId=");
        v11_1.append(v0_0);
        v11_1.append(", liveTaskId=");
        v11_1.append(v2);
        v11_1.append(", startTime=");
        v11_1.append(v3);
        v11_1.append(", endTime=");
        v11_1.append(v5);
        v11_1.append(", duration=");
        v11_1.append(v7);
        v11_1.append(", status=");
        v11_1.append(v9);
        v11_1.append(", livePlatform=");
        v11_1.append(v10);
        v11_1.append(", content=");
        v11_1.append(v13_3);
        v11_1.append(")");
        return v11_1.toString();
    }
}
