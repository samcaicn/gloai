package com.yunke.home.business.report;
public final class EndLiveDataReportService {
    public final com.yunke.home.data.HomeLiveRepository a;
    public final kotlin.c b;
    public boolean c;
    public kotlinx.coroutines.u1 d;

    public EndLiveDataReportService()
    {
        this.a = new com.yunke.home.data.HomeLiveRepository();
        this.b = kotlin.d.a(com.yunke.home.business.report.EndLiveDataReportService$taskContentDao$2.INSTANCE);
        return;
    }

    public static final synthetic boolean a(com.yunke.home.business.report.EndLiveDataReportService p0)
    {
        return p0.c;
    }

    public static final synthetic Object b(com.yunke.home.business.report.EndLiveDataReportService p0, kotlin.coroutines.c p1)
    {
        return p0.d(p1);
    }

    public final com.yunke.home.model.db.livetask.TaskContentDao c()
    {
        return ((com.yunke.home.model.db.livetask.TaskContentDao) this.b.getValue());
    }

    public final Object d(kotlin.coroutines.c p13)
    {
        com.yunke.home.business.report.EndLiveDataReportService$reportNow$1 v0_2;
        if (!(p13 instanceof com.yunke.home.business.report.EndLiveDataReportService$reportNow$1)) {
            v0_2 = new com.yunke.home.business.report.EndLiveDataReportService$reportNow$1(this, p13);
        } else {
            v0_2 = ((com.yunke.home.business.report.EndLiveDataReportService$reportNow$1) p13);
            Object v1_2 = ((com.yunke.home.business.report.EndLiveDataReportService$reportNow$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.business.report.EndLiveDataReportService$reportNow$1) p13).label = (v1_2 - -2147483648);
            }
        }
        java.util.Iterator v2_0;
        IllegalStateException v7_0;
        java.util.Iterator v2_5;
        com.yunke.home.model.db.livetask.TaskContent v12_1;
        com.yunke.home.model.db.livetask.TaskContent v13_1;
        kotlin.l v8_1;
        com.yunke.home.model.db.livetask.TaskContent v12_2;
        IllegalStateException v7_2;
        com.yunke.home.model.db.livetask.TaskContent v13_2 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        java.util.Iterator v2_1 = v0_2.label;
        try {
            if (v2_1 == null) {
                kotlin.e.b(v13_2);
                IllegalStateException v7_1;
                com.yunke.home.model.db.livetask.TaskContent v13_9 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService().getLivingInfo();
                if (v13_9 == null) {
                    v7_1 = -1;
                } else {
                    java.util.Iterator v2_2 = v13_9.getTaskInfo();
                    if (v2_2 == null) {
                    } else {
                        v7_1 = v2_2.getTaskId();
                    }
                }
                v2_5 = this.c().getErrorTask(System.currentTimeMillis(), v7_1).iterator();
                v7_2 = v13_9;
                while (v2_5.hasNext()) {
                    kotlin.l v8_5;
                    v13_1 = ((com.yunke.home.model.db.livetask.TaskContent) v2_5.next());
                    if (v7_2 == null) {
                        v8_5 = 0;
                    } else {
                        v8_5 = v7_2.getLiveTaskId();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_5, v13_1.getLiveTaskId())) {
                        if ((v7_2 == null) || (v7_2.isAllowReportStartAndEnd() != 1)) {
                            kotlin.l v8_2 = this.a;
                            com.yunke.home.model.response.EndLive v9_1 = v13_1.getTaskId();
                            v0_2.L$0 = this;
                            v0_2.L$1 = v7_2;
                            v0_2.L$2 = v2_5;
                            v0_2.L$3 = 0;
                            v0_2.label = 2;
                            if (v8_2.w(v9_1, v0_2) != v1_1) {
                                v7_0 = this;
                                v12_2 = v2_5;
                                v2_0 = v7_2;
                                v0_2.L$0 = v7_0;
                                v0_2.L$1 = v2_0;
                                v0_2.L$2 = v12_2;
                                v0_2.label = 3;
                                if (kotlinx.coroutines.DelayKt.b(2000, v0_2) == v1_1) {
                                    return v1_1;
                                } else {
                                    v2_5 = v12_2;
                                    this = v7_0;
                                    v7_2 = v2_0;
                                }
                            } else {
                                return v1_1;
                            }
                        } else {
                            kotlin.l v8_8 = this.a;
                            com.yunke.home.model.response.EndLive v9_0 = new com.yunke.home.model.response.EndLive(v13_1.getLiveTaskId());
                            v0_2.L$0 = this;
                            v0_2.L$1 = v7_2;
                            v0_2.L$2 = v2_5;
                            v0_2.L$3 = v13_1;
                            v0_2.label = 1;
                            if (v8_8.y(v9_0, v0_2) != v1_1) {
                                v8_1 = this;
                                v12_1 = v13_1;
                                v13_1 = v12_1;
                                this = v8_1;
                            } else {
                                return v1_1;
                            }
                        }
                    }
                }
            } else {
                if (v2_1 == 1) {
                    v12_1 = ((com.yunke.home.model.db.livetask.TaskContent) v0_2.L$3);
                    v2_5 = ((java.util.Iterator) v0_2.L$2);
                    v7_2 = ((com.yunke.api.live.model.LiveInfo) v0_2.L$1);
                    v8_1 = ((com.yunke.home.business.report.EndLiveDataReportService) v0_2.L$0);
                    kotlin.e.b(v13_2);
                } else {
                    if (v2_1 == 2) {
                        v12_2 = ((java.util.Iterator) v0_2.L$2);
                        v2_0 = ((com.yunke.api.live.model.LiveInfo) v0_2.L$1);
                        v7_0 = ((com.yunke.home.business.report.EndLiveDataReportService) v0_2.L$0);
                        kotlin.e.b(v13_2);
                    } else {
                        if (v2_1 != 3) {
                            com.yunke.home.model.db.livetask.TaskContent v12_7 = new IllegalStateException;
                            v12_7("call to \'resume\' before \'invoke\' with coroutine");
                            throw v12_7;
                        } else {
                            v12_2 = ((java.util.Iterator) v0_2.L$2);
                            v2_0 = ((com.yunke.api.live.model.LiveInfo) v0_2.L$1);
                            v7_0 = ((com.yunke.home.business.report.EndLiveDataReportService) v0_2.L$0);
                            kotlin.e.b(v13_2);
                        }
                    }
                }
            }
        } catch (com.yunke.home.model.db.livetask.TaskContent v12_3) {
            timber.log.Timber.a.s(v12_3);
        }
        return kotlin.l.a;
    }

    public final void e()
    {
        if (!this.c) {
            this.c = 1;
            this.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.home.business.report.EndLiveDataReportService$start$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }
}
