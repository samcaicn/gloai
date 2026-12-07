package com.yunke.helper.ui.workmanager;
public final class MqttWorkManger extends androidx.work.CoroutineWorker {
    public static final com.yunke.helper.ui.workmanager.MqttWorkManger$Companion a;
    public static final int b;
    private static boolean c;
    private static String d;

    static MqttWorkManger()
    {
        com.yunke.helper.ui.workmanager.MqttWorkManger.a = new com.yunke.helper.ui.workmanager.MqttWorkManger$Companion(0);
        com.yunke.helper.ui.workmanager.MqttWorkManger.c = 1;
        com.yunke.helper.ui.workmanager.MqttWorkManger.d = "";
        return;
    }

    public MqttWorkManger(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workerParams");
        super(p2, p3);
        return;
    }

    public static final synthetic Object a(com.yunke.helper.ui.workmanager.MqttWorkManger p0, kotlin.coroutines.Continuation p1)
    {
        return p0.i(p1);
    }

    public static final synthetic String b()
    {
        return com.yunke.helper.ui.workmanager.MqttWorkManger.d;
    }

    public static final synthetic boolean c()
    {
        return com.yunke.helper.ui.workmanager.MqttWorkManger.c;
    }

    public static final synthetic Object d(com.yunke.helper.ui.workmanager.MqttWorkManger p0, kotlin.coroutines.Continuation p1)
    {
        return p0.j(p1);
    }

    public static final synthetic Object e(com.yunke.helper.ui.workmanager.MqttWorkManger p0, com.yunke.helper.mqtt.b p1, kotlin.coroutines.Continuation p2)
    {
        return p0.k(p1, p2);
    }

    public static final synthetic Object f(com.yunke.helper.ui.workmanager.MqttWorkManger p0, kotlin.coroutines.Continuation p1)
    {
        return p0.l(p1);
    }

    public static final synthetic void g(boolean p0)
    {
        com.yunke.helper.ui.workmanager.MqttWorkManger.c = p0;
        return;
    }

    public static final synthetic void h(String p0)
    {
        com.yunke.helper.ui.workmanager.MqttWorkManger.d = p0;
        return;
    }

    private final Object i(kotlin.coroutines.Continuation p10)
    {
        Boolean v10_0 = "通知权限检查";
        int v0_2 = com.yunke.helper.UiApp.mContext.getPackageName();
        StringBuilder v1_1 = com.yunke.helper.service.NotificationService.getName();
        String v3_1 = android.provider.Settings$Secure.getString(com.yunke.helper.UiApp.mContext.getContentResolver(), "enabled_notification_listeners");
        int v4_2 = new StringBuilder();
        v4_2.append("enabled_notification_listeners: ");
        v4_2.append(v3_1);
        com.yunke.util.j.a("通知权限检查", v4_2.toString());
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            if (v3_1 != null) {
                String v3_2 = new kotlin.text.Regex(":").split(v3_1, 0);
                if (v3_2 != null) {
                    int v4_7 = new String[0];
                    String v3_4 = ((String[]) v3_2.toArray(v4_7));
                    if (v3_4 != null) {
                        int v4_8 = v3_4.length;
                        int v5_2 = 0;
                        while (v5_2 < v4_8) {
                            String v6_1 = android.content.ComponentName.unflattenFromString(v3_4[v5_2]);
                            if ((v6_1 != null) && (android.text.TextUtils.equals(v0_2, v6_1.getPackageName()))) {
                                if (!android.text.TextUtils.equals(v1_1, v6_1.getClassName())) {
                                    String v6_2 = v6_1.getClassName();
                                    StringBuilder v7_5 = new StringBuilder();
                                    v7_5.append("包名匹配但服务类名不匹配: ");
                                    v7_5.append(v6_2);
                                    v7_5.append("，期望: ");
                                    v7_5.append(v1_1);
                                    com.yunke.util.j.a("通知权限检查", v7_5.toString());
                                } else {
                                    int v0_4 = v6_1.getClassName();
                                    StringBuilder v1_3 = new StringBuilder();
                                    v1_3.append("找到已授权的服务: ");
                                    v1_3.append(v0_4);
                                    com.yunke.util.j.a("通知权限检查", v1_3.toString());
                                    v10_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                                    return v10_0;
                                }
                            }
                            v5_2++;
                        }
                        com.yunke.util.j.a("通知权限检查", "未找到匹配的通知监听服务");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    } else {
                    }
                }
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            com.yunke.util.j.a("通知权限检查", "未找到已授权的通知监听服务");
            v10_0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            return v10_0;
        }
    }

    private final Object j(kotlin.coroutines.Continuation p4)
    {
        com.yunke.util.j.a("MqttHelper", "后台线程启动");
        if (!com.yunke.helper.script.Script.a.o()) {
            kotlin.Unit v4_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.workmanager.MqttWorkManger$performDetection$2(this, 0), p4);
            if (v4_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v4_1;
            }
        } else {
            com.yunke.util.j.a("MqttHelper", "在执行任务，进入下一步");
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object k(com.yunke.helper.mqtt.b p1, kotlin.coroutines.Continuation p2)
    {
        return kotlin.Unit.INSTANCE;
    }

    private final Object l(kotlin.coroutines.Continuation p9)
    {
        String v0_2;
        if (!(p9 instanceof com.yunke.helper.ui.workmanager.MqttWorkManger$restartNotificationService$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.MqttWorkManger$restartNotificationService$1(this, p9);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.MqttWorkManger$restartNotificationService$1) p9);
            StringBuilder v1_3 = ((com.yunke.helper.ui.workmanager.MqttWorkManger$restartNotificationService$1) p9).e;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.MqttWorkManger$restartNotificationService$1) p9).e = (v1_3 - -2147483648);
            }
        }
        String v0_5;
        StringBuilder v1_5;
        String v9_4 = v0_2.c;
        StringBuilder v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.e;
        try {
            if (v2_1 == null) {
                kotlin.ResultKt.throwOnFailure(v9_4);
                String v9_6 = new android.content.ComponentName(com.yunke.helper.UiApp.mContext, com.yunke.helper.service.NotificationService);
                com.yunke.util.j.a("通知权限检查", "开始重启通知服务");
                String v2_5 = com.yunke.helper.UiApp.mContext.getPackageManager();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "mContext.packageManager");
                try {
                    v2_5.setComponentEnabledSetting(v9_6, 2, 1);
                    com.yunke.util.j.a("通知权限检查", "组件已禁用");
                    v0_2.a = v9_6;
                    v0_2.b = v2_5;
                    v0_2.e = 1;
                } catch (String v0_4) {
                    v0_5 = v9_6;
                    String v9_7 = v0_4;
                    v1_5 = v2_5;
                    String v2_7 = v9_7.getMessage();
                    String v9_10 = kotlin.ExceptionsKt.stackTraceToString(v9_7);
                    StringBuilder v6_6 = new StringBuilder();
                    v6_6.append("禁用组件时发生异常: ");
                    v6_6.append(v2_7);
                    v6_6.append(", 堆栈: ");
                    v6_6.append(v9_10);
                    com.yunke.util.j.c("通知权限检查", v6_6.toString());
                    try {
                        v1_5.setComponentEnabledSetting(v0_5, 1, 1);
                        com.yunke.util.j.a("通知权限检查", "组件已启用");
                    } catch (String v9_13) {
                        String v0_9 = v9_13.getMessage();
                        String v9_14 = kotlin.ExceptionsKt.stackTraceToString(v9_13);
                        StringBuilder v1_8 = new StringBuilder();
                        v1_8.append("启用组件时发生异常: ");
                        v1_8.append(v0_9);
                        v1_8.append(", 堆栈: ");
                        v1_8.append(v9_14);
                        com.yunke.util.j.c("通知权限检查", v1_8.toString());
                    }
                }
                if (kotlinx.coroutines.DelayKt.delay(500, v0_2) != v1_2) {
                    v0_5 = v9_6;
                    v1_5 = v2_5;
                } else {
                    return v1_2;
                }
            } else {
                if (v2_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v1_5 = ((android.content.pm.PackageManager) v0_2.b);
                    v0_5 = ((android.content.ComponentName) v0_2.a);
                    try {
                        kotlin.ResultKt.throwOnFailure(v9_4);
                    } catch (String v9_7) {
                    }
                }
            }
        } catch (String v9_16) {
            String v0_10 = v9_16.getMessage();
            String v9_17 = kotlin.ExceptionsKt.stackTraceToString(v9_16);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("重启服务过程中发生异常: ");
            v1_1.append(v0_10);
            v1_1.append(", 堆栈: ");
            v1_1.append(v9_17);
            com.yunke.util.j.c("通知权限检查", v1_1.toString());
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object doWork(kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$1)) {
            v0_2 = new com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$1(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$1) p7);
            Object v1_2 = ((com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$1) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$1) p7).c = (v1_2 - -2147483648);
            }
        }
        Object v7_8;
        Object v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                if (!com.yunke.helper.ui.workmanager.MqttWorkManger.c) {
                    long v4 = kotlin.time.DurationKt.toDuration(5, kotlin.time.DurationUnit.MINUTES);
                    Object v7_5 = new com.yunke.helper.ui.workmanager.MqttWorkManger$doWork$2(this, 0);
                    v0_2.c = 1;
                    if (kotlinx.coroutines.TimeoutKt.withTimeout-KLykuaI(v4, v7_5, v0_2) != v1_1) {
                        v7_8 = androidx.work.ListenableWorker$Result.success();
                    } else {
                        return v1_1;
                    }
                } else {
                    com.yunke.helper.ui.workmanager.MqttWorkManger.c = 0;
                    v7_8 = androidx.work.ListenableWorker$Result.success();
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            Object v7_11 = androidx.work.ListenableWorker$Result.failure();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "{\n            Result.failure()\n        }");
            return v7_11;
        } catch (kotlinx.coroutines.TimeoutCancellationException) {
            v7_11 = androidx.work.ListenableWorker$Result.retry();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "{\n            Result.retry()\n        }");
            return v7_11;
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "override suspend fun doW…t.retry()\n        }\n    }");
        return v7_8;
    }
}
