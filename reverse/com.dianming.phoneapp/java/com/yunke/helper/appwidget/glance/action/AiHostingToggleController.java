package com.yunke.helper.appwidget.glance.action;
public final class AiHostingToggleController {
    public static final int $stable = 0;
    private static final long DEBOUNCE_MS = 2000;
    public static final com.yunke.helper.appwidget.glance.action.AiHostingToggleController INSTANCE = None;
    private static final String TAG = "AiHostingToggle";
    private static final java.util.concurrent.atomic.AtomicLong lastClickAt;
    private static final kotlinx.coroutines.CoroutineScope toggleScope;
    private static final kotlinx.coroutines.sync.Mutex toggling;

    static AiHostingToggleController()
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.INSTANCE = new com.yunke.helper.appwidget.glance.action.AiHostingToggleController();
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.lastClickAt = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling = kotlinx.coroutines.sync.MutexKt.Mutex$default(0, 1, 0);
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggleScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain()));
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.$stable = 8;
        return;
    }

    private AiHostingToggleController()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0, String p1)
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toastMain$lambda$9(p0, p1);
        return;
    }

    public static final synthetic Object access$executeClose(com.yunke.helper.appwidget.glance.action.AiHostingToggleController p0, android.content.Context p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.executeClose(p1, p2, p3);
    }

    public static final synthetic Object access$executeOpen(com.yunke.helper.appwidget.glance.action.AiHostingToggleController p0, android.content.Context p1, com.yunke.repository.model.GetChooseEnterpriseBodyModel p2, kotlin.coroutines.Continuation p3)
    {
        return p0.executeOpen(p1, p2, p3);
    }

    private final void applyRunningLocal(com.yunke.repository.model.GetChooseEnterpriseBodyModel p4)
    {
        android.app.Application v0_0 = this.readHostingEntity();
        v0_0.r(p4.getType());
        v0_0.j(System.currentTimeMillis());
        String v1_5 = Boolean.TRUE;
        v0_0.p(v1_5);
        v0_0.q(v1_5);
        v0_0.l(p4.getRobotId());
        v0_0.m(p4.getRobotName());
        v0_0.n(p4.getRobotType());
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        android.app.Application v0_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "mContext");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.l(v0_2);
        return;
    }

    private final void applyStoppedLocal()
    {
        com.yunke.util.TaskAutoManager v0_0 = this.readHostingEntity();
        int v1_3 = Boolean.FALSE;
        v0_0.p(v1_3);
        v0_0.q(v1_3);
        v0_0.j(System.currentTimeMillis());
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        int v1_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.a(v1_1);
        com.yunke.helper.ui.windows.Windows.a.w("msg_deposit_ai");
        com.yunke.util.TaskAutoManager v0_4 = com.yunke.helper.script.Script.a;
        v0_4.x(0);
        v0_4.y(0);
        com.yunke.util.TaskAutoManager.a.v(0);
        return;
    }

    private final Object executeClose(android.content.Context p12, com.yunke.repository.model.GetChooseEnterpriseBodyModel p13, kotlin.coroutines.Continuation p14)
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1 v0_2;
        if (!(p14 instanceof com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1)) {
            v0_2 = new com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1(this, p14);
        } else {
            v0_2 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1) p14);
            Object v1_2 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeClose$1) p14).label = (v1_2 - -2147483648);
            }
        }
        void v12_4;
        String v2_3;
        Object v14_4 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_1 = v0_2.label;
        try {
            if (v2_1 == null) {
                kotlin.ResultKt.throwOnFailure(v14_4);
                com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "true");
                this.writeStartFlagLocal(0);
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.a(p12);
                try {
                    Object v14_12 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                    v0_2.L$0 = this;
                    v0_2.L$1 = p12;
                    v0_2.L$2 = p13;
                    v0_2.label = 1;
                    v14_4 = v14_12.D(v0_2);
                } catch (Object v14_13) {
                    v2_3 = this;
                    Object v14_15 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v14_13));
                    void v12_17 = v2_3;
                    String v2_6 = v14_15;
                    if (kotlin.Result.isFailure-impl(v2_6)) {
                        v2_6 = 0;
                    }
                    String v4_2;
                    String v2_7 = ((com.yunke.entity.YunkeStatusEntity) v2_6);
                    if (v2_7 == null) {
                        v4_2 = 0;
                    } else {
                        v4_2 = v2_7.getCode();
                    }
                    int v7;
                    if (v2_7 == null) {
                        v7 = 0;
                    } else {
                        v7 = v2_7.getMsg();
                    }
                    String v2_8;
                    StringBuilder v8_1 = new StringBuilder();
                    v8_1.append("stopWork code=");
                    v8_1.append(v4_2);
                    v8_1.append(" msg=");
                    v8_1.append(v7);
                    com.yunke.util.j.a("AiHostingToggle", v8_1.toString());
                    if (v2_7 == null) {
                        v2_8 = 0;
                    } else {
                        v2_8 = v2_7.getCode();
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_8, "10000")) {
                        v12_17 = v12_17.toastMain(p12, "操作失败，请重试");
                    }
                    v12_4 = v12_17.applyStoppedLocal();
                    if (p13.getRobotId().length() <= 0) {
                        void v12_9 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    } else {
                        Object v14_3;
                        com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v13_4 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                        String v2_0 = p13.getRobotId();
                        Object v14_2 = kotlin.text.StringsKt.toIntOrNull(p13.getRobotType());
                        if (v14_2 == null) {
                            v14_3 = 2;
                        } else {
                            v14_3 = v14_2.intValue();
                        }
                        v0_2.L$0 = v12_4;
                        v0_2.L$1 = 0;
                        v0_2.L$2 = 0;
                        v0_2.label = 2;
                        v14_4 = v13_4.u(v2_0, v14_3, v0_2);
                        if (v14_4 != v1_1) {
                            Object v14_5 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v14_4);
                            void v12_5 = v12_4.readHostingEntity();
                            v12_5.o(v14_5);
                            com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v12_5));
                        } else {
                            return v1_1;
                        }
                    }
                }
                if (v14_4 != v1_1) {
                    v2_3 = this;
                    v14_15 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v14_4));
                }
            } else {
                if (v2_1 == 1) {
                    p13 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v0_2.L$2);
                    p12 = ((android.content.Context) v0_2.L$1);
                    v2_3 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController) v0_2.L$0);
                    kotlin.ResultKt.throwOnFailure(v14_4);
                } else {
                    if (v2_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v12_4 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController) v0_2.L$0);
                        kotlin.ResultKt.throwOnFailure(v14_4);
                    }
                }
            }
        } catch (Object v14_13) {
        } catch (void v12_7) {
            v12_9 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v12_7));
        }
        void v12_11 = kotlin.Result.exceptionOrNull-impl(v12_9);
        if (v12_11 != 0) {
            void v12_12 = v12_11.getMessage();
            com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository v13_8 = new StringBuilder();
            v13_8.append("close getConfig 失败：");
            v13_8.append(v12_12);
            com.yunke.util.j.c("AiHostingToggle", v13_8.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final Object executeOpen(android.content.Context p18, com.yunke.repository.model.GetChooseEnterpriseBodyModel p19, kotlin.coroutines.Continuation p20)
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v3_1;
        void v2_0 = p18;
        if (!(p20 instanceof com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeOpen$1)) {
            v3_1 = new com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeOpen$1(this, p20);
        } else {
            v3_1 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeOpen$1) p20);
            String v4_3 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeOpen$1) p20).label;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$executeOpen$1) p20).label = (v4_3 - -2147483648);
            }
        }
        Object v0_28;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v5_4;
        void v2_1;
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v3_2;
        int v10_3;
        Object v0_4 = v3_1.result;
        String v4_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v5_1 = v3_1.label;
        try {
            if (v5_1 == null) {
                kotlin.ResultKt.throwOnFailure(v0_4);
                com.yunke.util.TaskAutoManager.a.q(p18);
                com.yunke.common.utils.b0.s("KEY_CUSTODY_CLOSED_TYPE", "");
                void v1_1 = this.writeStartFlagLocal(1);
                com.yunke.util.TaskGlobalTimesManager.a.l("key_start_time");
                com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.n(p18, 0);
                try {
                    Object v0_25 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                    v3_1.L$0 = v1_1;
                    v3_1.L$1 = p18;
                    v5_4 = p19;
                    try {
                        v3_1.L$2 = p19;
                        v3_1.label = 1;
                        v0_4 = v0_25.C(v3_1);
                    } catch (Object v0_26) {
                        v10_3 = v1_1;
                        v0_28 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_26));
                        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v5_7 = v2_0;
                        void v2_12 = v10_3;
                        int v10_5 = v5_4;
                        if (kotlin.Result.isFailure-impl(v0_28)) {
                            v0_28 = 0;
                        }
                        String v11_4;
                        Object v0_30 = ((com.yunke.entity.YunkeStatusEntity) v0_28);
                        if (v0_30 == null) {
                            v11_4 = 0;
                        } else {
                            v11_4 = v0_30.getCode();
                        }
                        int v13;
                        if (v0_30 == null) {
                            v13 = 0;
                        } else {
                            v13 = v0_30.getMsg();
                        }
                        Object v0_0;
                        StringBuilder v14_1 = new StringBuilder();
                        v14_1.append("startWork code=");
                        v14_1.append(v11_4);
                        v14_1.append(" msg=");
                        v14_1.append(v13);
                        com.yunke.util.j.a("AiHostingToggle", v14_1.toString());
                        if (v0_30 == null) {
                            v0_0 = 0;
                        } else {
                            v0_0 = v0_30.getCode();
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "10000")) {
                            v2_1 = v2_12.applyRunningLocal(v10_5);
                            int v10_2;
                            Object v0_3 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                            String v11_2 = v10_5.getRobotId();
                            int v10_1 = kotlin.text.StringsKt.toIntOrNull(v10_5.getRobotType());
                            if (v10_1 == 0) {
                                v10_2 = 2;
                            } else {
                                v10_2 = v10_1.intValue();
                            }
                            v3_1.L$0 = v5_7;
                            v3_1.L$1 = v2_1;
                            v3_1.L$2 = 0;
                            v3_1.label = 2;
                            v0_4 = v0_3.u(v11_2, v10_2, v3_1);
                            if (v0_4 != v4_2) {
                                v3_2 = v5_7;
                                Object v0_12 = ((com.yunke.repository.model.GetEnterpriseBodyDetailsModel) v0_4);
                                void v2_5 = v2_1.readHostingEntity();
                                v2_5.o(v0_12);
                                com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v2_5));
                                void v2_7 = com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a;
                                v2_7.n(v3_2, 0);
                                Object v0_11 = kotlin.Result.constructor-impl(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_7.f(v0_12, v3_2, 1)));
                            } else {
                                return v4_2;
                            }
                        } else {
                            v2_12.toastMain(v5_7, "操作失败，请重试").applyStoppedLocal();
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    if (v0_4 != v4_2) {
                        v10_3 = v1_1;
                        try {
                            v0_28 = kotlin.Result.constructor-impl(((com.yunke.entity.YunkeStatusEntity) v0_4));
                        } catch (Object v0_26) {
                        }
                    }
                } catch (Object v0_26) {
                    v5_4 = p19;
                }
            } else {
                if (v5_1 == 1) {
                    void v2_11 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v3_1.L$2);
                    com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm v5_6 = ((android.content.Context) v3_1.L$1);
                    v10_3 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController) v3_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_4);
                        v5_4 = v2_11;
                        v2_0 = v5_6;
                    } catch (Object v0_26) {
                        com.yunke.util.GsonUtils v16_1 = v5_4;
                        v5_4 = v2_0;
                        v2_0 = v16_1;
                    }
                } else {
                    if (v5_1 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v2_1 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController) v3_1.L$1);
                        v3_2 = ((android.content.Context) v3_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v0_4);
                    }
                }
            }
        } catch (Object v0_9) {
            v0_11 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_9));
        }
        Object v0_15 = kotlin.Result.exceptionOrNull-impl(v0_11);
        if (v0_15 != null) {
            Object v0_16 = v0_15.getMessage();
            void v2_9 = new StringBuilder();
            v2_9.append("open getConfig 失败：");
            v2_9.append(v0_16);
            com.yunke.util.j.c("AiHostingToggle", v2_9.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void launchHostingTab(android.content.Context p4)
    {
        try {
            p4.startActivity(new android.content.Intent(p4, com.yunke.helper.ui.newMain.NewMainActivity).putExtra("tab", "hosting").addFlags(268435456));
            String v4_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v4_3) {
            v4_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_3));
        }
        String v4_5 = kotlin.Result.exceptionOrNull-impl(v4_2);
        if (v4_5 != null) {
            String v4_6 = v4_5.getMessage();
            String v0_3 = new StringBuilder();
            v0_3.append("launch hosting tab failed: ");
            v0_3.append(v4_6);
            com.yunke.util.j.c("AiHostingToggle", v0_3.toString());
        }
        return;
    }

    private final com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity readHostingEntity()
    {
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "string");
        if (v0_5.length() <= 0) {
            return new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        } else {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v0_3 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity));
            if (v0_3 == null) {
                v0_3 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
            }
            return v0_3;
        }
    }

    private final void toastMain(android.content.Context p3, String p4)
    {
        new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.appwidget.glance.action.a(p3, p4));
        return;
    }

    private static final void toastMain$lambda$9(android.content.Context p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$message");
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.showGlanceToast(p1, p2);
        return;
    }

    private final void writeStartFlagLocal(boolean p4)
    {
        String v0_0 = this.readHostingEntity();
        v0_0.p(Boolean.valueOf(p4));
        v0_0.q(Boolean.valueOf(p4));
        if (p4 != null) {
            v0_0.j(System.currentTimeMillis());
        }
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v0_0));
        return;
    }

    public final Object onToggleClicked(android.content.Context p14, kotlin.coroutines.Continuation p15)
    {
        com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1 v1_1;
        if (!(p15 instanceof com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1)) {
            v1_1 = new com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1(this, p15);
        } else {
            v1_1 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1) p15);
            Object v2_2 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1) p15).label;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController$onToggleClicked$1) p15).label = (v2_2 - -2147483648);
            }
        }
        try {
            Object v14_32;
            kotlinx.coroutines.sync.Mutex v15_19;
            android.content.Context v3_2;
            Object v14_4;
            kotlinx.coroutines.sync.Mutex v15_1 = v1_1.result;
            Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (v1_1.label) {
                case 0:
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    v3_2 = p14.getApplicationContext();
                    if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
                        Object v14_35 = android.os.SystemClock.elapsedRealtime();
                        String v8_12 = com.yunke.helper.appwidget.glance.action.AiHostingToggleController.lastClickAt;
                        if ((v14_35 - v8_12.get()) >= 2000) {
                            v8_12.set(v14_35);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                            this.toastMain(v3_2, "正在操作托管…");
                            if (com.yunke.login.m1.b() != null) {
                                if (kotlinx.coroutines.sync.Mutex$DefaultImpls.tryLock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0)) {
                                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(1);
                                    try {
                                        Object v14_42 = new com.yunke.helper.ui.newMain.aiHosting.repository.HostingSettingsRepository();
                                        v1_1.L$0 = v3_2;
                                        v1_1.L$1 = this;
                                        v1_1.label = 1;
                                        v15_1 = v14_42.v(v1_1);
                                    } catch (kotlinx.coroutines.sync.Mutex v15_17) {
                                        v14_32 = this;
                                        v15_19 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v15_17));
                                        if (kotlin.Result.isFailure-impl(v15_19)) {
                                            v15_19 = 0;
                                        }
                                        kotlinx.coroutines.sync.Mutex v15_21 = ((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v15_19);
                                        if (v15_21 != null) {
                                            String v8_15;
                                            if (v15_21.getStatus() == 2) {
                                                v8_15 = 0;
                                            } else {
                                                v8_15 = 1;
                                            }
                                            int v9_1;
                                            int v9_0 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.loadHosting();
                                            if (v9_0 == 0) {
                                                v9_1 = 0;
                                            } else {
                                                v9_1 = kotlin.jvm.internal.Intrinsics.areEqual(v9_0.getRunning(), kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                                            }
                                            String v10_1 = v15_21.getRobotId();
                                            StringBuilder v11_1 = new StringBuilder();
                                            v11_1.append("branch: server=");
                                            v11_1.append(v8_15);
                                            v11_1.append(" shown=");
                                            v11_1.append(v9_1);
                                            v11_1.append(" robotId=");
                                            v11_1.append(v10_1);
                                            com.yunke.util.j.a("AiHostingToggle", v11_1.toString());
                                            if (v8_15 == v9_1) {
                                                if (v8_15 == null) {
                                                    if ((!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) || ((!com.hjq.permissions.g0.j(v3_2, new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) || ((!com.hjq.permissions.g0.j(v3_2, new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))) || (v15_21.getRobotId().length() <= 0)))) {
                                                        com.yunke.util.j.a("AiHostingToggle", "branch=open-precheck-fail 拉起托管 Tab");
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                                                        v14_32.launchHostingTab(v3_2);
                                                        com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                                                        kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                                                        return kotlin.Unit.INSTANCE;
                                                    } else {
                                                        com.yunke.util.j.a("AiHostingToggle", "branch=open startWork");
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                                                        v1_1.L$0 = v3_2;
                                                        v1_1.L$1 = 0;
                                                        v1_1.label = 5;
                                                        if (v14_32.executeOpen(v3_2, v15_21, v1_1) == v2_1) {
                                                            return v2_1;
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.util.j.a("AiHostingToggle", "branch=close stopWork");
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                                                    v1_1.L$0 = v3_2;
                                                    v1_1.L$1 = 0;
                                                    v1_1.label = 4;
                                                    if (v14_32.executeClose(v3_2, v15_21, v1_1) == v2_1) {
                                                        return v2_1;
                                                    }
                                                }
                                                v14_4 = v3_2;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_4, "appContext");
                                                v1_1.L$0 = 0;
                                                v1_1.label = 6;
                                                if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshHostingStandalone(v14_4, 1, v1_1) != v2_1) {
                                                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                                                    kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v2_1;
                                                }
                                            } else {
                                                com.yunke.util.j.a("AiHostingToggle", "branch=drift 静默刷新（不开关）");
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                                                v1_1.L$0 = 0;
                                                v1_1.L$1 = 0;
                                                v1_1.label = 3;
                                                if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshHostingStandalone(v3_2, 1, v1_1) != v2_1) {
                                                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                                                    kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                                                    return kotlin.Unit.INSTANCE;
                                                } else {
                                                    return v2_1;
                                                }
                                            }
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                                            v14_32.toastMain(v3_2, "操作失败，请重试");
                                            v1_1.L$0 = 0;
                                            v1_1.L$1 = 0;
                                            v1_1.label = 2;
                                            if (com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.refreshHostingStandalone(v3_2, 1, v1_1) != v2_1) {
                                                com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                                                kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                                                return kotlin.Unit.INSTANCE;
                                            } else {
                                                return v2_1;
                                            }
                                        }
                                    }
                                    if (v15_1 != v2_1) {
                                        v14_32 = this;
                                        v15_19 = kotlin.Result.constructor-impl(((com.yunke.repository.model.GetChooseEnterpriseBodyModel) v15_1));
                                    } else {
                                        return v2_1;
                                    }
                                } else {
                                    this.toastMain(v3_2, "操作过于频繁，请稍后再试");
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                try {
                                    v3_2.startActivity(new android.content.Intent(v3_2, com.yunke.login.CodeLoginActivity).addFlags(268435456));
                                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                                } catch (Object v14_23) {
                                    kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v14_23));
                                }
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "appContext");
                            this.toastMain(v3_2, "操作过于频繁，请稍后再试");
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                case 1:
                    v14_32 = ((com.yunke.helper.appwidget.glance.action.AiHostingToggleController) v1_1.L$1);
                    v3_2 = ((android.content.Context) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    break;
                case 2:
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                    kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                    return kotlin.Unit.INSTANCE;
                case 3:
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                    kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                    return kotlin.Unit.INSTANCE;
                case 4:
                    v14_4 = ((android.content.Context) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    break;
                case 5:
                    v14_4 = ((android.content.Context) v1_1.L$0);
                    break;
                case 6:
                    kotlin.ResultKt.throwOnFailure(v15_1);
                    com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
                    kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
                    return kotlin.Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        } catch (Object v14_16) {
        } catch (kotlinx.coroutines.sync.Mutex v15_17) {
        }
        com.yunke.helper.appwidget.glance.data.WidgetAggregator.INSTANCE.setHostingBusy(0);
        kotlinx.coroutines.sync.Mutex$DefaultImpls.unlock$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggling, 0, 1, 0);
        throw v14_16;
    }

    public final void submit(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.appwidget.glance.action.AiHostingToggleController.toggleScope, 0, 0, new com.yunke.helper.appwidget.glance.action.AiHostingToggleController$submit$1(p8, 0), 3, 0);
        return;
    }
}
