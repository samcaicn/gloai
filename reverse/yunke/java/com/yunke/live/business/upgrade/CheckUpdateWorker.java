package com.yunke.live.business.upgrade;
public final class CheckUpdateWorker extends androidx.work.CoroutineWorker {
    private final android.content.Context context;

    public CheckUpdateWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "params");
        super(p2, p3);
        super.context = p2;
        return;
    }

    public static final synthetic Object access$checkServerForUpdate(com.yunke.live.business.upgrade.CheckUpdateWorker p0, kotlin.coroutines.c p1)
    {
        return p0.checkServerForUpdate(p1);
    }

    public static final synthetic android.content.Context access$getContext$p(com.yunke.live.business.upgrade.CheckUpdateWorker p0)
    {
        return p0.context;
    }

    private final Object checkServerForUpdate(kotlin.coroutines.c p5)
    {
        Object[] v0_2;
        if (!(p5 instanceof com.yunke.live.business.upgrade.CheckUpdateWorker$checkServerForUpdate$1)) {
            v0_2 = new com.yunke.live.business.upgrade.CheckUpdateWorker$checkServerForUpdate$1(this, p5);
        } else {
            v0_2 = ((com.yunke.live.business.upgrade.CheckUpdateWorker$checkServerForUpdate$1) p5);
            String v1_3 = ((com.yunke.live.business.upgrade.CheckUpdateWorker$checkServerForUpdate$1) p5).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.upgrade.CheckUpdateWorker$checkServerForUpdate$1) p5).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.live.model.info.VersionInfo v4_1 = v0_2.result;
        timber.log.Timber$a v5_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v4_1);
                com.yunke.live.model.info.VersionInfo v4_2 = new com.yunke.live.data.UpgradeRepository;
                v4_2();
                v0_2.label = 1;
                v4_1 = v4_2.b(v0_2);
                if (v4_1 == v5_1) {
                    return v5_1;
                }
            } else {
                if (v1_1 != 1) {
                    com.yunke.live.model.info.VersionInfo v4_3 = new IllegalStateException;
                    v4_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_3;
                } else {
                    kotlin.e.b(v4_1);
                }
            }
        } catch (com.yunke.live.model.info.VersionInfo v4_4) {
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.t(v4_4, "检查服务器更新失败", v0_4);
            return 0;
        }
        return ((com.yunke.live.model.info.VersionInfo) v4_1);
    }

    private final boolean isAllowInstall()
    {
        if (!com.yunke.api.live.g.a.a()) {
            int v2_6 = com.yunke.live.YKLiveService.Companion;
            if ((!v2_6.getInstance().isLiving()) && (!com.yunke.rpa.YKRpaService.Companion.getInstance().isLiving())) {
                if (!v2_6.getInstance().isPreparing()) {
                    if (!com.android.lib.base.utils.a.h()) {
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
    }

    public Object doWork(kotlin.coroutines.c p14)
    {
        androidx.work.ListenableWorker$Result v0_9;
        if (!(p14 instanceof com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$1)) {
            v0_9 = new com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$1(this, p14);
        } else {
            v0_9 = ((com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$1) p14);
            String v1_3 = ((com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$1) p14).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$1) p14).label = (v1_3 - -2147483648);
            }
        }
        androidx.work.ListenableWorker$Result v0_2;
        String v13_1;
        String v14_2 = v0_9.result;
        String v1_1 = kotlin.coroutines.intrinsics.a.e();
        long v2_0 = v0_9.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v14_2);
                String v14_6 = timber.log.Timber.a;
                long v2_1 = android.os.Process.myPid();
                kotlinx.coroutines.m0 v7_0 = com.android.lib.base.utils.h.a();
                int v8_1 = new StringBuilder();
                v8_1.append("doWork: ");
                v8_1.append(v2_1);
                v8_1.append("-");
                v8_1.append(v7_0);
                kotlinx.coroutines.m0 v7_1 = new Object[0];
                v14_6.k(v8_1.toString(), v7_1);
                if (this.isAllowInstall()) {
                    v0_9.L$0 = this;
                    v0_9.label = 1;
                    v14_2 = this.checkServerForUpdate(v0_9);
                    if (v14_2 != v1_1) {
                        String v14_7 = ((com.yunke.live.model.info.VersionInfo) v14_2);
                        if (v14_7 != null) {
                            if (v14_7.getUrl().length() != 0) {
                                String v14_8 = v14_7.getUrl();
                                long v2_8 = com.yunke.live.business.upgrade.AppDownloadManager.a;
                                v2_8.i(v14_8, v14_8);
                                if (this.isAllowInstall()) {
                                    String v14_9 = v2_8.g(com.yunke.base.YKAppContext.Companion.getContext(), v14_8);
                                    if (w.b.a(new java.io.File(v14_9))) {
                                        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$2(this, 0), 3, 0);
                                        v0_9.L$0 = this;
                                        v0_9.L$1 = v14_9;
                                        v0_9.label = 2;
                                        if (kotlinx.coroutines.DelayKt.b(2000, v0_9) != v1_1) {
                                            v0_2 = this;
                                            v13_1 = v14_9;
                                        } else {
                                            return v1_1;
                                        }
                                    } else {
                                        String v13_2 = androidx.work.ListenableWorker$Result.success();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_2, "success(...)");
                                        return v13_2;
                                    }
                                } else {
                                    androidx.work.ListenableWorker$Result v0_3 = new Object[0];
                                    timber.log.Timber.a.k("downloaded isAllowInstall = false", v0_3);
                                    String v13_4 = androidx.work.ListenableWorker$Result.success();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_4, "success(...)");
                                    return v13_4;
                                }
                            } else {
                                String v13_5 = androidx.work.ListenableWorker$Result.success();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_5, "success(...)");
                                return v13_5;
                            }
                        } else {
                            String v13_6 = androidx.work.ListenableWorker$Result.success();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_6, "success(...)");
                            return v13_6;
                        }
                    } else {
                        return v1_1;
                    }
                } else {
                    androidx.work.ListenableWorker$Result v0_10 = new Object[0];
                    v14_6.k("isAllowInstall = false", v0_10);
                    String v13_12 = androidx.work.ListenableWorker$Result.success();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_12, "success(...)");
                    return v13_12;
                }
            } else {
                if (v2_0 == 1) {
                    this = ((com.yunke.live.business.upgrade.CheckUpdateWorker) v0_9.L$0);
                    kotlin.e.b(v14_2);
                } else {
                    if (v2_0 != 2) {
                        String v13_7 = new IllegalStateException;
                        v13_7("call to \'resume\' before \'invoke\' with coroutine");
                        throw v13_7;
                    } else {
                        v13_1 = ((String) v0_9.L$1);
                        v0_2 = ((com.yunke.live.business.upgrade.CheckUpdateWorker) v0_9.L$0);
                        kotlin.e.b(v14_2);
                    }
                }
            }
        } catch (Exception) {
            String v13_9 = androidx.work.ListenableWorker$Result.retry();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_9, "retry(...)");
            return v13_9;
        }
        androidx.work.ListenableWorker$Result v0_6 = v0_2.context.getApplicationContext();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6, "null cannot be cast to non-null type android.app.Application");
        com.yunke.base.utils.k.a.a(((android.app.Application) v0_6), v13_1);
        String v13_10 = androidx.work.ListenableWorker$Result.success();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_10, "success(...)");
        return v13_10;
    }
}
