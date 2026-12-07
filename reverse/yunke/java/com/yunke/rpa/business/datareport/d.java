package com.yunke.rpa.business.datareport;
public final class d {
    public final com.yunke.api.live.model.LiveInfo a;
    public final long b;
    public final com.yunke.rpa.data.h c;
    public final String d;
    public final long e;
    public final String f;
    public boolean g;
    public kotlinx.coroutines.u1 h;
    public int i;
    public com.yunke.rpa.model.LivingData j;
    public long k;
    public long l;
    public final kotlinx.coroutines.sync.a m;
    public kotlinx.coroutines.channels.h n;
    public kotlinx.coroutines.u1 o;
    public kotlinx.coroutines.m0 p;
    public final java.util.concurrent.atomic.AtomicInteger q;
    public final java.util.concurrent.atomic.AtomicInteger r;

    public d(com.yunke.api.live.model.LiveInfo p2, long p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        this.a = p2;
        this.b = p3;
        this.c = new com.yunke.rpa.data.h();
        int v3_1 = p2.getLiveTaskId();
        if (v3_1 == 0) {
            v3_1 = "";
        }
        java.util.concurrent.atomic.AtomicInteger v2_1;
        this.d = v3_1;
        this.e = p2.getTaskInfo().getTaskId();
        if (!p2.isBaiduDigitalType()) {
            v2_1 = 0;
        } else {
            v2_1 = p2.getHumanRoomId();
        }
        this.f = v2_1;
        this.m = kotlinx.coroutines.sync.MutexKt.b(0, 1, 0);
        this.q = new java.util.concurrent.atomic.AtomicInteger(0);
        this.r = new java.util.concurrent.atomic.AtomicInteger(0);
        return;
    }

    public static final Object a(com.yunke.rpa.business.datareport.d p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        long v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.rpa.business.datareport.LivingDataReportService$captureOnlineAudience$1)) {
            v0_1 = new com.yunke.rpa.business.datareport.LivingDataReportService$captureOnlineAudience$1(p5, p6);
        } else {
            v0_1 = ((com.yunke.rpa.business.datareport.LivingDataReportService$captureOnlineAudience$1) p6);
            Object v1_2 = ((com.yunke.rpa.business.datareport.LivingDataReportService$captureOnlineAudience$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.LivingDataReportService$captureOnlineAudience$1) p6).label = (v1_2 - -2147483648);
            }
        }
        long v0_4;
        IllegalStateException v6_9;
        long v0_3;
        IllegalStateException v6_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int[] v2_0 = v0_1.label;
        if (v2_0 == null) {
            kotlin.e.b(v6_1);
            if (com.yunke.rpa.business.datareport.b.a[p5.a.getTaskInfo().getLivePlatform().ordinal()] != 1) {
                v0_3 = 0;
            } else {
                v0_1.L$0 = p5;
                v0_1.L$1 = p5;
                v0_1.label = 1;
                IllegalStateException v6_8 = com.yunke.rpa.business.scripts.douyin.f.a.a(v0_1);
                if (v6_8 != v1_1) {
                    v0_4 = v6_8;
                    v6_9 = p5;
                    long v0_7 = ((Long) v0_4);
                    if (v0_7 == 0) {
                        v0_3 = p5.l;
                    } else {
                        v0_3 = v0_7.longValue();
                    }
                    p5 = v6_9;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                IllegalStateException v5_4 = ((com.yunke.rpa.business.datareport.d) v0_1.L$1);
                long v0_6 = ((com.yunke.rpa.business.datareport.d) v0_1.L$0);
                kotlin.e.b(v6_1);
                v6_9 = v5_4;
                p5 = v0_6;
                v0_4 = v6_1;
            }
        }
        p5.l = v0_3;
        return kotlin.l.a;
    }

    public static final Object e(com.yunke.rpa.business.datareport.d p6, kotlin.coroutines.jvm.internal.ContinuationImpl p7)
    {
        com.yunke.rpa.business.datareport.LivingDataReportService$upload$1 v0_1;
        p6.getClass();
        if (!(p7 instanceof com.yunke.rpa.business.datareport.LivingDataReportService$upload$1)) {
            v0_1 = new com.yunke.rpa.business.datareport.LivingDataReportService$upload$1(p6, p7);
        } else {
            v0_1 = ((com.yunke.rpa.business.datareport.LivingDataReportService$upload$1) p7);
            Object v1_2 = ((com.yunke.rpa.business.datareport.LivingDataReportService$upload$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.LivingDataReportService$upload$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlinx.coroutines.sync.a v2_2;
        kotlin.l v7_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.sync.a v2_0 = v0_1.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.l v7_2 = p6.m;
                v0_1.L$0 = p6;
                v0_1.L$1 = v7_2;
                v0_1.label = 1;
                if (v7_2.lock(0, v0_1) != v1_1) {
                    v2_2 = p6;
                    p6 = v7_2;
                    kotlin.l v7_3 = kotlinx.coroutines.x0.b();
                    com.yunke.rpa.business.datareport.LivingDataReportService$upload$2$1 v4_2 = new com.yunke.rpa.business.datareport.LivingDataReportService$upload$2$1(v2_2, 0);
                    v0_1.L$0 = p6;
                    v0_1.L$1 = 0;
                    v0_1.label = 2;
                    if (kotlinx.coroutines.g.e(v7_3, v4_2, v0_1) == v1_1) {
                        return v1_1;
                    }
                }
            } else {
                if (v2_0 == 1) {
                    p6 = ((kotlinx.coroutines.sync.a) v0_1.L$1);
                    v2_2 = ((com.yunke.rpa.business.datareport.d) v0_1.L$0);
                    kotlin.e.b(v7_1);
                } else {
                    if (v2_0 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        p6 = ((kotlinx.coroutines.sync.a) v0_1.L$0);
                        kotlin.e.b(v7_1);
                    }
                }
            }
        } catch (kotlin.l v7_6) {
            p6.unlock(0);
            throw v7_6;
        }
        p6.unlock(0);
        return kotlin.l.a;
    }

    public final Object b(Object p20, kotlin.coroutines.jvm.internal.ContinuationImpl p21)
    {
        long v3_4;
        if (!(p21 instanceof com.yunke.rpa.business.datareport.LivingDataReportService$processMsg$1)) {
            v3_4 = new com.yunke.rpa.business.datareport.LivingDataReportService$processMsg$1(this, p21);
        } else {
            v3_4 = ((com.yunke.rpa.business.datareport.LivingDataReportService$processMsg$1) p21);
            Object v4_2 = ((com.yunke.rpa.business.datareport.LivingDataReportService$processMsg$1) p21).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.LivingDataReportService$processMsg$1) p21).label = (v4_2 - -2147483648);
            }
        }
        int v0_5;
        String v2_5 = v3_4.result;
        Object v4_1 = kotlin.coroutines.intrinsics.a.e();
        int v5_0 = v3_4.label;
        String v6_0 = 0;
        try {
            if (v5_0 == 0) {
                kotlin.e.b(v2_5);
                boolean v16;
                int v14;
                int v15;
                int v13;
                if (!(p20 instanceof com.yunke.rpa.model.db.BarrageEntity)) {
                    int v5_1;
                    String v2_13;
                    if (!(p20 instanceof com.yunke.rpa.model.db.AudienceEntity)) {
                        if (!(p20 instanceof com.yunke.rpa.model.db.FollowEntity)) {
                            if (!(p20 instanceof com.yunke.rpa.model.db.LikeEntity)) {
                                return kotlin.l.a;
                            } else {
                                v2_13 = ((com.yunke.rpa.model.db.LikeEntity) p20).getNickname();
                                v5_1 = 4;
                            }
                        } else {
                            v2_13 = ((com.yunke.rpa.model.db.FollowEntity) p20).getNickname();
                            v5_1 = 3;
                        }
                    } else {
                        v2_13 = ((com.yunke.rpa.model.db.AudienceEntity) p20).getNickname();
                        v5_1 = 2;
                    }
                    v16 = v2_13;
                    v13 = v5_1;
                    v15 = 0;
                    v14 = 0;
                } else {
                    com.yunke.rpa.model.UploadMsgRequest v9_4;
                    String v2_20 = ((com.yunke.rpa.model.db.BarrageEntity) p20).getNickname();
                    int v5_4 = ((com.yunke.rpa.model.db.BarrageEntity) p20).getMsg();
                    com.yunke.rpa.model.UploadMsgRequest v9_2 = ((com.yunke.rpa.model.db.BarrageEntity) p20).getMsgType();
                    if (v9_2 != null) {
                        if (v9_2.intValue() != 1) {
                            v9_4 = 0;
                        } else {
                            v9_4 = 1;
                        }
                    } else {
                    }
                    v16 = v2_20;
                    v15 = v5_4;
                    v13 = 1;
                    v14 = v9_4;
                }
                String v2_21 = this.c;
                com.yunke.rpa.model.UploadMsgRequest v9_6 = new com.yunke.rpa.model.UploadMsgRequest(this.d, 0, this.f, v13, v14, v15, v16, 2, 0);
                v3_4.L$0 = p20;
                v3_4.label = 1;
                v2_5 = v2_21.j(v9_6, v3_4);
                if (v2_5 != v4_1) {
                    v0_5 = p20;
                    String v2_22 = ((com.yunke.rpa.model.UploadMsgRecord) v2_5);
                    if ((v0_5 instanceof com.yunke.rpa.model.db.BarrageEntity)) {
                        if (v2_22 != null) {
                            v6_0 = v2_22.getUuid();
                        }
                        if (v6_0 != null) {
                            if (v6_0.length() != 0) {
                                com.yunke.rpa.model.db.dao.LiveBarrageDao v1_4 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao();
                                long v3_3 = ((com.yunke.rpa.model.db.BarrageEntity) v0_5).getId();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_22);
                                String v2_0 = v2_22.getUuid();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                                v1_4.updateCloudUuid(v3_3, v2_0);
                            } else {
                            }
                        }
                    }
                    String v2_2 = new StringBuilder();
                    v2_2.append("processMsg: ");
                    v2_2.append(v0_5);
                    String v2_3 = new Object[0];
                    timber.log.Timber.a.a(v2_2.toString(), v2_3);
                } else {
                    return v4_1;
                }
            } else {
                if (v5_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v0_5 = v3_4.L$0;
                    kotlin.e.b(v2_5);
                }
            }
        } catch (int v0_2) {
            String v2_4 = new Object[0];
            timber.log.Timber.a.t(v0_2, "processMsg upload error", v2_4);
        }
        return kotlin.l.a;
    }

    public final void c()
    {
        if ((System.currentTimeMillis() - this.k) >= 2000) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.datareport.LivingDataReportService$reportNow$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void d(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "msgList");
        if ((!p3.isEmpty()) && (this.g)) {
            Object[] v0_8 = this.n;
            if (v0_8 != null) {
                timber.log.Timber$a v3_1 = v0_8.trySend-JP2dKIU(p3);
                if ((!kotlinx.coroutines.channels.ChannelResult.j(v3_1)) && (!kotlinx.coroutines.channels.ChannelResult.i(v3_1))) {
                    String v2_2 = this.q.incrementAndGet();
                    if ((v2_2 == 1) || ((v2_2 % 20) == 0)) {
                        Object[] v0_3 = new StringBuilder();
                        v0_3.append("LivingDataReportService: 互动消息批次入队失败(已累计 ");
                        v0_3.append(v2_2);
                        v0_3.append(" 次)，可能因队列已关闭");
                        Object[] v0_6 = new Object[0];
                        timber.log.Timber.a.r(v0_3.toString(), v0_6);
                    }
                }
            }
        }
        return;
    }

    public final void f()
    {
        if (!this.g) {
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.rpa.business.datareport.LivingDataReportService$reportStartLive$1(this, this.d, 0), 3, 0);
            this.g = 1;
            this.q.set(0);
            this.r.set(0);
            this.n = kotlinx.coroutines.channels.j.a(64, kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST, new com.yunke.rpa.business.datareport.LivingDataReportService$createMsgChannel$1(this));
            int v1_4 = this.p;
            if (v1_4 != 0) {
                kotlinx.coroutines.n0.c(v1_4, 0, 1, 0);
            }
            int v1_5 = this.n;
            if (v1_5 != 0) {
                int v1_7;
                kotlinx.coroutines.m0 v8_0 = kotlinx.coroutines.n0.a(kotlinx.coroutines.x0.b().plus(kotlinx.coroutines.m2.b(0, 1, 0)));
                this.p = v8_0;
                if (v8_0 == null) {
                    v1_7 = 0;
                } else {
                    v1_7 = kotlinx.coroutines.g.b(v8_0, 0, 0, new com.yunke.rpa.business.datareport.LivingDataReportService$startMsgProcessor$1(v1_5, this, 0), 3, 0);
                }
                this.o = v1_7;
            }
            int v1_8 = this.h;
            if (v1_8 != 0) {
                kotlinx.coroutines.u1$a.b(v1_8, 0, 1, 0);
            }
            this.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.datareport.LivingDataReportService$timerReport$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void g()
    {
        this.g = 0;
        String v1_2 = this.h;
        if (v1_2 != null) {
            kotlinx.coroutines.u1$a.b(v1_2, 0, 1, 0);
        }
        this.h = 0;
        String v1_4 = this.o;
        if (v1_4 != null) {
            kotlinx.coroutines.u1$a.b(v1_4, 0, 1, 0);
        }
        this.o = 0;
        String v1_0 = this.p;
        if (v1_0 != null) {
            kotlinx.coroutines.n0.c(v1_0, 0, 1, 0);
        }
        this.p = 0;
        String v1_1 = this.n;
        if (v1_1 != null) {
            kotlinx.coroutines.channels.r$a.a(v1_1, 0, 1, 0);
        }
        this.n = 0;
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.k("stop", v0_1);
        return;
    }
}
