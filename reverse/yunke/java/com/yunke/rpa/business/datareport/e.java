package com.yunke.rpa.business.datareport;
public final class e {
    public final com.yunke.api.live.model.LiveInfo a;
    public final long b;
    public final String c;
    public boolean d;
    public final com.yunke.rpa.data.h e;

    public e(com.yunke.api.live.model.LiveInfo p2, long p3, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "liveInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "liveTaskId");
        this.a = p2;
        this.b = p3;
        this.c = p5;
        this.e = new com.yunke.rpa.data.h();
        return;
    }

    public static com.yunke.api.live.model.LiveLoginInfo a()
    {
        com.yunke.api.live.model.LiveLoginInfo v0_7 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.base.utils.JsonUtils v1_4 = com.yunke.api.live.model.LivePlatform.DY.getValue();
        Class v2_1 = new StringBuilder();
        v2_1.append("home_platform_login_info");
        v2_1.append(v1_4);
        com.yunke.api.live.model.LiveLoginInfo v0_1 = v0_7.b(v2_1.toString());
        if ((v0_1 != null) && (v0_1.length() != 0)) {
            return ((com.yunke.api.live.model.LiveLoginInfo) com.yunke.base.utils.JsonUtils.a.a(v0_1, com.yunke.api.live.model.LiveLoginInfo));
        } else {
            return 0;
        }
    }

    public static final Object b(com.yunke.rpa.business.datareport.e p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        Object[] v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$1)) {
            v0_1 = new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$1(p5, p6);
        } else {
            v0_1 = ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$1) p6);
            String v1_3 = ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$1) p6).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$1) p6).label = (v1_3 - -2147483648);
            }
        }
        timber.log.Timber$a v6_1 = v0_1.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$2 v2_0 = v0_1.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v6_1);
                timber.log.Timber$a v6_2 = kotlinx.coroutines.x0.b();
                com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$2 v2_2 = new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$reportNow$2(p5, 0);
                v0_1.label = 1;
                if (kotlinx.coroutines.g.e(v6_2, v2_2, v0_1) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(v6_1);
                }
            }
        } catch (kotlin.l v5_4) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.f(v5_4, "uploadBarrageData error", v0_4);
        }
        return kotlin.l.a;
    }

    public static final Object c(com.yunke.rpa.business.datareport.e p19, kotlin.coroutines.jvm.internal.ContinuationImpl p20)
    {
        Object v2_1;
        java.util.ArrayList v0_0 = p19;
        p19.getClass();
        if (!(p20 instanceof com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadBarrageData$1)) {
            v2_1 = new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadBarrageData$1(p19, p20);
        } else {
            v2_1 = ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadBarrageData$1) p20);
            Object[] v3_3 = ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadBarrageData$1) p20).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadBarrageData$1) p20).label = (v3_3 - -2147483648);
            }
        }
        timber.log.Timber$a v1_8;
        timber.log.Timber$a v1_4 = v2_1.result;
        Object[] v3_2 = kotlin.coroutines.intrinsics.a.e();
        java.util.ArrayList v4_0 = v2_1.label;
        try {
            if (v4_0 == null) {
                kotlin.e.b(v1_4);
                v1_8 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao().findUnUploadBarrageList(p19.b);
                if (!v1_8.isEmpty()) {
                    java.util.ArrayList v4_3 = new java.util.ArrayList(kotlin.collections.p.t(v1_8, 10));
                    com.yunke.rpa.data.h v8_2 = v1_8.iterator();
                    while (v8_2.hasNext()) {
                        int v12;
                        com.yunke.rpa.model.UploadMsgDataRequest v9_4 = ((com.yunke.rpa.model.db.BarrageEntity) v8_2.next());
                        int v11_1 = v9_4.getMsgType();
                        if (v11_1 != 0) {
                            if (v11_1.intValue() != 1) {
                                v12 = 0;
                            } else {
                                v12 = 1;
                            }
                        } else {
                        }
                        v4_3.add(new com.yunke.rpa.model.UploadBarrageRequest(1, v12, v9_4.getMsg(), v9_4.getNickname(), 0, 0, 48, 0));
                    }
                    if (!v4_3.isEmpty()) {
                        com.yunke.rpa.data.h v8_4 = p19.e;
                        com.yunke.rpa.model.UploadMsgDataRequest v9_2 = new com.yunke.rpa.model.UploadMsgDataRequest(0, p19.c, 0, v4_3);
                        v2_1.L$0 = p19;
                        v2_1.L$1 = v1_8;
                        v2_1.label = 1;
                        if (v8_4.i(v9_2, v2_1) != v3_2) {
                            Object v2_10 = com.yunke.rpa.model.db.LiveDatabase.Companion.getInstance().liveBarrageDao();
                            Object[] v3_4 = v0_0.b;
                            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.p.t(v1_8, 10));
                            timber.log.Timber$a v1_1 = v1_8.iterator();
                            while (v1_1.hasNext()) {
                                v0_2.add(d4.a.d(((com.yunke.rpa.model.db.BarrageEntity) v1_1.next()).getId()));
                            }
                            v2_10.updateUploadState(v3_4, v0_2);
                        } else {
                            return v3_2;
                        }
                    }
                }
            } else {
                if (v4_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    java.util.ArrayList v0_9 = ((java.util.List) v2_1.L$1);
                    Object v2_7 = ((com.yunke.rpa.business.datareport.e) v2_1.L$0);
                    kotlin.e.b(v1_4);
                    v1_8 = v0_9;
                    v0_0 = v2_7;
                }
            }
        } catch (java.util.ArrayList v0_4) {
            timber.log.Timber.a.s(v0_4);
        } catch (java.util.ArrayList v0_3) {
            Object[] v3_0 = new Object[0];
            timber.log.Timber.a.t(v0_3, "弹幕消息上传失败", v3_0);
        }
        return kotlin.l.a;
    }

    public final void d()
    {
        if (!this.d) {
            this.d = 1;
            com.yunke.api.live.model.LiveInfo v9_1 = this.a;
            if ((v9_1.isLiveTask()) && ((v9_1.getTaskInfo().getLivePlatform() == com.yunke.api.live.model.LivePlatform.DY) && (v9_1.getLiveTaskId() != null))) {
                com.yunke.api.live.model.LiveLoginInfo v0_3 = com.yunke.rpa.business.datareport.e.a();
                if (v0_3 != null) {
                    kotlin.jvm.internal.Ref$ObjectRef v1_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                    v1_2.element = v0_3.getHeadUrl();
                    kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.business.datareport.NewLiveBarrageDataReportingService$uploadPlatformInfo$1(v0_3, v1_2, v9_1, 0), 3, 0);
                }
            }
        }
        return;
    }
}
