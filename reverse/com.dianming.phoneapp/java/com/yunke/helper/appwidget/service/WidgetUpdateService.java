package com.yunke.helper.appwidget.service;
public final class WidgetUpdateService extends android.app.Service {
    public static final int $stable = 8;
    private long getTime;
    private com.yunke.helper.receiver.LiveStateReceiver receiver;
    private kotlinx.coroutines.Job refreshJob;
    private kotlinx.coroutines.Job refreshJob2;
    private final kotlinx.coroutines.CoroutineScope scope;
    private java.util.List showList;
    private final long sleepTime;
    private final long timeSleep;

    static WidgetUpdateService()
    {
        return;
    }

    public WidgetUpdateService()
    {
        this.timeSleep = 15;
        this.sleepTime = 30;
        this.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        this.showList = new java.util.ArrayList();
        return;
    }

    public static final synthetic Object access$addPermission(com.yunke.helper.appwidget.service.WidgetUpdateService p0, kotlin.coroutines.Continuation p1)
    {
        return p0.addPermission(p1);
    }

    public static final synthetic Object access$addPermission1(com.yunke.helper.appwidget.service.WidgetUpdateService p0, kotlin.coroutines.Continuation p1)
    {
        return p0.addPermission1(p1);
    }

    public static final synthetic Object access$fetchAndUpdateData(com.yunke.helper.appwidget.service.WidgetUpdateService p0, kotlin.coroutines.Continuation p1)
    {
        return p0.fetchAndUpdateData(p1);
    }

    public static final synthetic Object access$getNetModel(com.yunke.helper.appwidget.service.WidgetUpdateService p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.getNetModel(p1, p2);
    }

    public static final synthetic Object access$getQuickMsgConfigSetting(com.yunke.helper.appwidget.service.WidgetUpdateService p0, kotlin.coroutines.Continuation p1)
    {
        return p0.getQuickMsgConfigSetting(p1);
    }

    public static final synthetic java.util.List access$getShowList$p(com.yunke.helper.appwidget.service.WidgetUpdateService p0)
    {
        return p0.showList;
    }

    public static final synthetic long access$getSleepTime$p(com.yunke.helper.appwidget.service.WidgetUpdateService p2)
    {
        return p2.sleepTime;
    }

    public static final synthetic long access$getTimeSleep$p(com.yunke.helper.appwidget.service.WidgetUpdateService p2)
    {
        return p2.timeSleep;
    }

    public static final synthetic Object access$getWorkDetails(com.yunke.helper.appwidget.service.WidgetUpdateService p0, String p1, kotlin.coroutines.Continuation p2)
    {
        return p0.getWorkDetails(p1, p2);
    }

    public static final synthetic Object access$open(com.yunke.helper.appwidget.service.WidgetUpdateService p0, boolean p1, kotlin.coroutines.Continuation p2)
    {
        return p0.open(p1, p2);
    }

    public static final synthetic void access$sendBroadcastTo(com.yunke.helper.appwidget.service.WidgetUpdateService p0)
    {
        p0.sendBroadcastTo();
        return;
    }

    private final Object addPermission(kotlin.coroutines.Continuation p6)
    {
        try {
            com.yunke.util.j.a("widget-----", "addPermission");
            String v0_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putString("packageName", com.blankj.utilcode.util.h.n());
            this.getContentResolver().call(v0_3, "grantRuntimePermission1", 0, v1_1);
        } catch (Exception) {
            com.yunke.util.j.a("widget-----", "addPermission失败");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object addPermission1(kotlin.coroutines.Continuation p6)
    {
        try {
            com.yunke.util.j.a("widget-----", "addPermission");
            String v0_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putString("packageName", com.blankj.utilcode.util.h.n());
            this.getContentResolver().call(v0_3, "setIgnoringBatteryOptimizations", 0, v1_1);
        } catch (Exception) {
            com.yunke.util.j.a("widget-----", "addPermission失败");
        }
        return kotlin.Unit.INSTANCE;
    }

    private final String createNotificationChannel(String p3, String p4)
    {
        android.app.NotificationChannel v0_1 = new android.app.NotificationChannel(p3, p4, 1);
        v0_1.setLightColor(-16776961);
        v0_1.setLockscreenVisibility(0);
        android.app.NotificationManager v4_5 = this.getSystemService("notification");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5, "null cannot be cast to non-null type android.app.NotificationManager");
        ((android.app.NotificationManager) v4_5).createNotificationChannel(v0_1);
        return p3;
    }

    private final java.util.List fetchAllWidgetIds()
    {
        java.util.List v0_5 = kotlin.collections.ArraysKt.toList(this.getWidgetIds(com.yunke.helper.appwidget.widget.GroupWidget));
        java.util.List v1_2 = kotlin.collections.ArraysKt.toList(this.getWidgetIds(com.yunke.helper.appwidget.widget.GroupWidgetTwo));
        java.util.List[] v2_1 = new java.util.List[2];
        v2_1[0] = v0_5;
        v2_1[1] = v1_2;
        return kotlin.collections.CollectionsKt.flatten(kotlin.collections.CollectionsKt.listOf(v2_1));
    }

    private final Object fetchAndUpdateData(kotlin.coroutines.Continuation p7)
    {
        if ((System.currentTimeMillis() - this.getTime) >= ((this.timeSleep * ((long) 60)) * ((long) 1000))) {
            this.getTime = System.currentTimeMillis();
            kotlin.Unit v7_1 = this.getNetModel(1, p7);
            if (v7_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v7_1;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object getNetModel(boolean p4, kotlin.coroutines.Continuation p5)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            com.yunke.common.utils.b0.s("KEY_WIDGET_MODEL_LIST", "");
            kotlin.Unit v4_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.appwidget.service.WidgetUpdateService$getNetModel$2(this, p4, 0), p5);
            if (v4_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v4_1;
            }
        } else {
            com.yunke.util.j.a("小组件", "不是公版，出去");
            return kotlin.Unit.INSTANCE;
        }
    }

    private final Object getQuickMsgConfigSetting(kotlin.coroutines.Continuation p4)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            kotlin.Unit v4_1 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.appwidget.service.WidgetUpdateService$getQuickMsgConfigSetting$2(0), p4);
            if (v4_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v4_1;
            }
        } else {
            com.yunke.util.j.a("小组件", "不是公版，出去");
            return kotlin.Unit.INSTANCE;
        }
    }

    private final int[] getWidgetIds(Class p3)
    {
        int[] v3_1 = android.appwidget.AppWidgetManager.getInstance(this).getAppWidgetIds(new android.content.ComponentName(this, p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getInstance(this@WidgetU…getUpdateService, clazz))");
        return v3_1;
    }

    private final Object getWorkDetails(String p1, kotlin.coroutines.Continuation p2)
    {
        com.yunke.util.j.a("widget-----", "启动--start");
        com.yunke.common.net.d.witchNewWxz().q2().enqueue(new com.yunke.helper.appwidget.service.WidgetUpdateService$getWorkDetails$2(this));
        return kotlin.Unit.INSTANCE;
    }

    private final Object open(boolean p6, kotlin.coroutines.Continuation p7)
    {
        Integer v6_2;
        if (!(p7 instanceof com.yunke.helper.appwidget.service.WidgetUpdateService$g)) {
            v6_2 = new com.yunke.helper.appwidget.service.WidgetUpdateService$g(this, p7);
        } else {
            v6_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService$g) p7);
            Object v0_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService$g) p7).c;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.service.WidgetUpdateService$g) p7).c = (v0_2 - -2147483648);
            }
        }
        boolean v7_1 = v6_2.a;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1_0 = v6_2.c;
        try {
            if (v1_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                    if (!com.yunke.util.TaskAutoManager.a.k()) {
                        return kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.helper.script.addwidget.AddWidgetScript.a.a());
                    } else {
                    }
                }
                v6_2.c = 1;
                if (kotlinx.coroutines.DelayKt.delay(3000, v6_2) == v0_1) {
                    return v0_1;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (Exception) {
            return kotlin.coroutines.jvm.internal.Boxing.boxInt(-1);
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxInt(1);
    }

    private final void sendBroadcastTo()
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO()), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$k(this, 0), 3, 0);
        return;
    }

    private final void triggerWidgetUpdate()
    {
        android.appwidget.AppWidgetManager v0 = android.appwidget.AppWidgetManager.getInstance(this);
        v0.notifyAppWidgetViewDataChanged(v0.getAppWidgetIds(new android.content.ComponentName(this, com.yunke.helper.appwidget.widget.GroupWidget)), 2131363312);
        v0.notifyAppWidgetViewDataChanged(v0.getAppWidgetIds(new android.content.ComponentName(this, com.yunke.helper.appwidget.widget.GroupWidgetTwo)), 2131363312);
        return;
    }

    public final void createWidget(android.content.Context p7, String p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "widgetKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        try {
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$a(p7, this, 0), 3, 0);
        } catch (Exception) {
        }
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("An operation is not implemented: ");
        v0_1.append("Not yet implemented");
        throw new kotlin.NotImplementedError(v0_1.toString());
    }

    public void onCreate()
    {
        super.onCreate();
        com.yunke.helper.receiver.LiveStateReceiver v1_3 = this.getString(2132017213);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(R.string.app_name)");
        android.content.IntentFilter v0_14 = this.getString(2132017213);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "getString(R.string.app_name)");
        android.content.IntentFilter v0_1 = this.createNotificationChannel(v1_3, v0_14);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        android.content.IntentFilter v0_7 = new androidx.core.app.NotificationCompat$Builder(this, v0_1).setSmallIcon(2131233240).setSilent(1).setContentText("").setPriority(-1).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "builder.setSmallIcon(R.d…\n                .build()");
        this.startForeground(1, v0_7);
        com.yunke.util.j.a("widget-----", "init");
        com.yunke.helper.appwidget.widget.GroupWidget.a.a().clear();
        com.yunke.helper.appwidget.widget.GroupWidgetTwo.a.a().clear();
        this.refreshJob = kotlinx.coroutines.BuildersKt.launch$default(this.scope, 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$b(this, 0), 3, 0);
        this.refreshJob2 = kotlinx.coroutines.BuildersKt.launch$default(this.scope, 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$c(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$d(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getIO().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0))), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$e(this, 0), 3, 0);
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$f(this, 0), 3, 0);
        android.content.IntentFilter v0_16 = new android.content.IntentFilter("com.yunke.live.state");
        com.yunke.helper.receiver.LiveStateReceiver v1_9 = new com.yunke.helper.receiver.LiveStateReceiver();
        this.receiver = v1_9;
        this.registerReceiver(v1_9, v0_16);
        return;
    }

    public void onDestroy()
    {
        super.onDestroy();
        String v0_0 = this.refreshJob;
        String v2 = 0;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        String v0_1 = this.receiver;
        if (v0_1 != null) {
            v2 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("receiver");
        }
        this.unregisterReceiver(v2);
        this.stopForeground(1);
        return;
    }

    public int onStartCommand(android.content.Intent p2, int p3, int p4)
    {
        String v3_0;
        if (p2 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = p2.getAction();
        }
        String v4_2 = new StringBuilder();
        v4_2.append("onStartCommand");
        v4_2.append(v3_0);
        com.yunke.util.j.a("widget-----", v4_2.toString());
        if (p2 != 0) {
            p2.getAction();
        }
        return 3;
    }

    public final void openAi(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "json");
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.appwidget.service.WidgetUpdateService$h(this, p8, 0), 3, 0);
        return;
    }

    public final Object scrollUnlockDevice(android.content.Context p6, kotlin.coroutines.Continuation p7)
    {
        String v0_2;
        if (!(p7 instanceof com.yunke.helper.appwidget.service.WidgetUpdateService$i)) {
            v0_2 = new com.yunke.helper.appwidget.service.WidgetUpdateService$i(this, p7);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService$i) p7);
            Object v1_2 = ((com.yunke.helper.appwidget.service.WidgetUpdateService$i) p7).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.service.WidgetUpdateService$i) p7).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v7_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.appwidget.service.WidgetUpdateService$j v2_0 = v0_2.c;
        try {
            if (v2_0 == null) {
                kotlin.ResultKt.throwOnFailure(v7_1);
                com.yunke.util.j.d("---ssssssssss---scrollUnlockDevice");
                StringBuilder v7_3 = kotlinx.coroutines.Dispatchers.getIO();
                com.yunke.helper.appwidget.service.WidgetUpdateService$j v2_2 = new com.yunke.helper.appwidget.service.WidgetUpdateService$j(p6, 0);
                v0_2.c = 1;
                if (kotlinx.coroutines.BuildersKt.withContext(v7_3, v2_2, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v7_1);
                }
            }
        } catch (String v6_4) {
            String v6_5 = v6_4.getMessage();
            StringBuilder v7_6 = new StringBuilder();
            v7_6.append("---解锁异常--");
            v7_6.append(v6_5);
            com.yunke.util.j.d(v7_6.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
