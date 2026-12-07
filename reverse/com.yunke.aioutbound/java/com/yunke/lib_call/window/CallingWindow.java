package com.yunke.lib_call.window;
public final class CallingWindow extends com.yunke.lib_call.window.BaseWindow {
    public static final com.yunke.lib_call.window.CallingWindow$Companion Companion = None;
    public static final String KNOWLEDGE_QUERYING_TIP_ID = "kb_querying_tip";
    private final int COUNT_DOWN_TIME;
    private boolean backKeyEnabled;
    private kotlinx.coroutines.Job bleConnWatchJob;
    private final kotlinx.coroutines.CoroutineScope bleStatsScope;
    private kotlinx.coroutines.Job bleSysCollectJob;
    private final long bleSysPollIntervalMs;
    private kotlinx.coroutines.Job bleSysPollJob;
    private int countDown;
    private final kotlin.jvm.functions.Function1 customerGainListener;
    private final kotlin.jvm.functions.Function1 customerLevelListener;
    private boolean isCancel;
    private boolean keepStateOnShow;
    private com.yunke.lib_call.window.CallingAdapter mAdapter;
    private com.yunke.lib_call.window.CallingWindow$OnClickListener mListener;
    private kotlinx.coroutines.Job micTxCollectJob;
    private kotlin.jvm.functions.Function0 onBackPressed;
    private final com.yunke.lib_call.window.OpeningMuteCountdown openingMuteCountdown;

    static CallingWindow()
    {
        com.yunke.lib_call.window.CallingWindow.Companion = new com.yunke.lib_call.window.CallingWindow$Companion(0);
        return;
    }

    public CallingWindow(android.content.Context p3)
    {
        p3.getClass();
        super(p3);
        super.COUNT_DOWN_TIME = 1;
        super.countDown = 1;
        super.openingMuteCountdown = new com.yunke.lib_call.window.OpeningMuteCountdown();
        super.customerLevelListener = new nc0(super, 1);
        super.customerGainListener = new nc0(super, 2);
        super.bleStatsScope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain().plus(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)));
        super.bleSysPollIntervalMs = 5000;
        return;
    }

    public static final synthetic Object access$countDown(com.yunke.lib_call.window.CallingWindow p0, kotlin.coroutines.Continuation p1)
    {
        return p0.countDown(p1);
    }

    public static final synthetic long access$getBleSysPollIntervalMs$p(com.yunke.lib_call.window.CallingWindow p2)
    {
        return p2.bleSysPollIntervalMs;
    }

    public static final synthetic int access$getCOUNT_DOWN_TIME$p(com.yunke.lib_call.window.CallingWindow p0)
    {
        return p0.COUNT_DOWN_TIME;
    }

    public static final synthetic void access$setCancel$p(com.yunke.lib_call.window.CallingWindow p0, boolean p1)
    {
        p0.isCancel = p1;
        return;
    }

    public static final synthetic void access$setCountDown$p(com.yunke.lib_call.window.CallingWindow p0, int p1)
    {
        p0.countDown = p1;
        return;
    }

    public static final synthetic void access$showFloating(com.yunke.lib_call.window.CallingWindow p0)
    {
        p0.showFloating();
        return;
    }

    public static final synthetic void access$updateBleCpuUI(com.yunke.lib_call.window.CallingWindow p0, jt p1)
    {
        p0.updateBleCpuUI(p1);
        return;
    }

    public static final synthetic void access$updateEarphoneChip(com.yunke.lib_call.window.CallingWindow p0, ud1 p1, boolean p2)
    {
        p0.updateEarphoneChip(p1, p2);
        return;
    }

    public static final synthetic void access$updateMicTxUI(com.yunke.lib_call.window.CallingWindow p0, bt p1)
    {
        p0.updateMicTxUI(p1);
        return;
    }

    public static synthetic kotlin.Unit c(com.yunke.lib_call.window.CallingWindow p0, float p1)
    {
        return com.yunke.lib_call.window.CallingWindow.customerGainListener$lambda$0(p0, p1);
    }

    private final void closeMic()
    {
        android.media.AudioManager v1_2 = this.getContext().getSystemService("audio");
        v1_2.getClass();
        android.media.AudioManager v1_3 = ((android.media.AudioManager) v1_2);
        v1_3.setMicrophoneMute(v1_3.isMicrophoneMute());
        return;
    }

    private final Object countDown(kotlin.coroutines.Continuation p13)
    {
        com.yunke.lib_call.window.CallingWindow$countDown$1 v0_2;
        if (!(p13 instanceof com.yunke.lib_call.window.CallingWindow$countDown$1)) {
            v0_2 = new com.yunke.lib_call.window.CallingWindow$countDown$1(this, p13);
        } else {
            v0_2 = ((com.yunke.lib_call.window.CallingWindow$countDown$1) p13);
            Object v1_2 = ((com.yunke.lib_call.window.CallingWindow$countDown$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.window.CallingWindow$countDown$1) p13).label = (v1_2 - -2147483648);
            }
        }
        Object v13_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            if (!this.isCancel) {
                this.setConfirm(this.countDown);
                Object v13_5 = (this.countDown - 1);
                this.countDown = v13_5;
                if (v13_5 >= null) {
                    v0_2.label = 1;
                    if (kotlinx.coroutines.DelayKt.delay(1000, v0_2) != v1_1) {
                        v0_2.label = 2;
                        if (this.countDown(v0_2) == v1_1) {
                            return v1_1;
                        }
                    }
                } else {
                    kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.lib_call.window.CallingWindow$countDown$2(this, 0), 2, 0);
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v13_1);
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v13_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit customerGainListener$lambda$0(com.yunke.lib_call.window.CallingWindow p1, float p2)
    {
        kotlin.Unit v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) p1.getMViewBinding());
        if (v1_2 != null) {
            kotlin.Unit v1_3 = v1_2.customerLevelBars;
            if (v1_3 != null) {
                v1_3.post(new lc0(v1_3, p2));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final void customerGainListener$lambda$0$0$0(com.yunke.lib_call.window.MicLevelBarsView p0, float p1)
    {
        p0.setGain(p1);
        return;
    }

    private static final kotlin.Unit customerLevelListener$lambda$0(com.yunke.lib_call.window.CallingWindow p0, float p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) p0.getMViewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.customerLevelBars;
            if (v0_3 != null) {
                v0_3.setLevel(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void d(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$10(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.lib_call.window.MicLevelBarsView p0, float p1)
    {
        com.yunke.lib_call.window.CallingWindow.customerGainListener$lambda$0$0$0(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$7(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit g(com.yunke.lib_call.window.CallingWindow p0)
    {
        return com.yunke.lib_call.window.CallingWindow.showOpeningMuteTip$lambda$1(p0);
    }

    public static synthetic void h(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$9(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit i(com.yunke.lib_call.window.CallingWindow p0, int p1)
    {
        return com.yunke.lib_call.window.CallingWindow.showOpeningMuteTip$lambda$0(p0, p1);
    }

    private final boolean isPureUsbLink()
    {
        try {
            int v1_1 = this.getContext();
            v1_1.getClass();
            return pq.o.l(v1_1).a.N0;
        } catch (Exception) {
            return 0;
        }
    }

    public static synthetic kotlin.Unit j(com.yunke.lib_call.window.CallingWindow p0, float p1)
    {
        return com.yunke.lib_call.window.CallingWindow.customerLevelListener$lambda$0(p0, p1);
    }

    public static synthetic void k(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$8(p0, p1);
        return;
    }

    public static synthetic boolean l(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1, int p2, android.view.KeyEvent p3)
    {
        return com.yunke.lib_call.window.CallingWindow.setListener$lambda$1$0(p0, p1, p2, p3);
    }

    public static synthetic void m(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$3(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$5(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$4(p0, p1);
        return;
    }

    public static synthetic void p(android.view.View p0)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$2(p0);
        return;
    }

    public static synthetic void q(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$6(p0, p1);
        return;
    }

    public static synthetic void r(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        com.yunke.lib_call.window.CallingWindow.setListener$lambda$0(p0, p1);
        return;
    }

    private final void setConfirm(int p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.lib_call.window.CallingWindow$setConfirm$1(this, p7, 0), 2, 0);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        kotlin.jvm.functions.Function0 v0_1 = p0.onBackPressed;
        if (v0_1 != null) {
            v0_1.invoke();
        }
        return;
    }

    private static final boolean setListener$lambda$1$0(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1, int p2, android.view.KeyEvent p3)
    {
        if ((!p0.backKeyEnabled) || (p2 != 4)) {
            return 0;
        } else {
            if (p3.getAction() == 1) {
                kotlin.jvm.functions.Function0 v0_1 = p0.onBackPressed;
                if (v0_1 != null) {
                    v0_1.invoke();
                }
            }
            return 1;
        }
    }

    private static final void setListener$lambda$10(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        int v1_2;
        int v1_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) p0.getMViewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvByte;
        }
        p0.setTextColor(v1_2);
        return;
    }

    private static final void setListener$lambda$2(android.view.View p3)
    {
        q40.H(2, "action_call_end", 0, "ACTION_CALL_END=通话窗口,手动点击");
        return;
    }

    private static final void setListener$lambda$3(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        p0.showFloating();
        return;
    }

    private static final void setListener$lambda$4(com.yunke.lib_call.window.CallingWindow p2, android.view.View p3)
    {
        int v3_4 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        if (v3_4 == 0) {
            v3_4 = p2.getContext();
            v3_4.getClass();
        }
        v3_4.getClass();
        int v3_1 = v3_4.getSystemService("audio");
        v3_1.getClass();
        int v3_3 = ((android.media.AudioManager) v3_1).isSpeakerphoneOn();
        ec4.p("开免提 toggleSpeakerphone  isOpen=", p2.getTAG(), v3_3);
        if (v3_3 == 0) {
            android.widget.ImageButton v2_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) p2.getMViewBinding());
            if (v2_2 != null) {
                android.widget.ImageButton v2_3 = v2_2.ibOnSpeakerphone;
                if (v2_3 != null) {
                    v2_3.setImageResource(com.yunke.module_call.R$mipmap.ic_calling_on_speakerphone_p);
                }
            }
            return;
        } else {
            android.widget.ImageButton v2_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) p2.getMViewBinding());
            if (v2_5 != null) {
                android.widget.ImageButton v2_6 = v2_5.ibOnSpeakerphone;
                if (v2_6 != null) {
                    v2_6.setImageResource(com.yunke.module_call.R$mipmap.ic_calling_on_speakerphone);
                }
            }
            return;
        }
    }

    private static final void setListener$lambda$5(com.yunke.lib_call.window.CallingWindow p3, android.view.View p4)
    {
        android.content.Context v4_1 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        if (v4_1 == null) {
            v4_1 = p3.getContext();
            v4_1.getClass();
        }
        String v1_0 = v4_1.getApplicationContext();
        v1_0.getClass();
        int v0_2 = pq.o.l(v1_0).a.W;
        String v2 = 0;
        if ((v0_2 != 0) && (v0_2.b == 1)) {
            v2 = 1;
        }
        u63.a.c(v4_1, "通话浮窗手动切换", (v2 ^ 1));
        return;
    }

    private static final void setListener$lambda$6(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        p0.hideWarningView();
        return;
    }

    private static final void setListener$lambda$7(com.yunke.lib_call.window.CallingWindow p1, android.view.View p2)
    {
        android.content.Context v0_0 = p1.getContext();
        v0_0.getClass();
        com.yunke.lib_common.util.VibrationUtils.INSTANCE.cancel(v0_0);
        try {
            android.content.Context v0_1 = p1.getContext();
            v0_1.getClass();
            tn4.a.b(v0_1);
        } catch (Throwable) {
        }
        p1.showFloating();
        return;
    }

    private static final void setListener$lambda$8(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        int v1_2;
        int v1_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) p0.getMViewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvNiu;
        }
        p0.setTextColor(v1_2);
        return;
    }

    private static final void setListener$lambda$9(com.yunke.lib_call.window.CallingWindow p0, android.view.View p1)
    {
        int v1_2;
        int v1_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) p0.getMViewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvIFly;
        }
        p0.setTextColor(v1_2);
        return;
    }

    private final void setTextColor(android.widget.TextView p4)
    {
        int v0_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_4 != 0) {
            int v0_9 = v0_4.tvNiu;
            if (v0_9 != 0) {
                v0_9.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_6C7B92));
            }
        }
        int v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvByte;
            if (v0_3 != 0) {
                v0_3.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_6C7B92));
            }
        }
        int v0_6 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_6 != 0) {
            int v0_7 = v0_6.tvIFly;
            if (v0_7 != 0) {
                v0_7.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_6C7B92));
            }
        }
        if (p4 != null) {
            p4.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.card_outline));
        }
        return;
    }

    private final void showFloating()
    {
        com.yunke.lib_call.window.CallingWindow$OnClickListener v0_1 = this.mListener;
        if (v0_1 != null) {
            v0_1.onClick();
        }
        return;
    }

    private static final kotlin.Unit showOpeningMuteTip$lambda$0(com.yunke.lib_call.window.CallingWindow p2, int p3)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) p2.getMViewBinding());
        if (v0_1 != null) {
            v0_1.tvOpeningMuteCountdown.setText(p2.getContext().getString(com.yunke.lib_common.R$string.opening_playing_user_muted_countdown, new Object[] {Integer.valueOf(p3)})));
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit showOpeningMuteTip$lambda$1(com.yunke.lib_call.window.CallingWindow p0)
    {
        p0.hideOpeningMuteTip();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void showWarningView$default(com.yunke.lib_call.window.CallingWindow p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.showWarningView(p1, p2);
        return;
    }

    private final void startBleCpuMonitor()
    {
        int v1_0 = this.bleSysCollectJob;
        if ((v1_0 == 0) || (v1_0.isActive() != 1)) {
            int v1_5 = pq.o;
            kotlinx.coroutines.CoroutineScope v2_4 = com.yunke.lib_call.CallApp.INSTANCE;
            int v3_0 = v2_4.getContext();
            if (v3_0 == 0) {
                v3_0 = this.getContext();
                v3_0.getClass();
            }
            int v3_1 = v1_5.l(v3_0);
            this.bleSysCollectJob = kotlinx.coroutines.BuildersKt.launch$default(this.bleStatsScope, 0, 0, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$1(v3_1, this, 0), 3, 0);
            this.bleSysPollJob = kotlinx.coroutines.BuildersKt.launch$default(this.bleStatsScope, 0, 0, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$2(v3_1, this, 0), 3, 0);
            this.bleConnWatchJob = kotlinx.coroutines.BuildersKt.launch$default(this.bleStatsScope, 0, 0, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$3(v3_1, this, 0), 3, 0);
            int v3_3 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v3_3.isOutbotBtMode()) {
                if (!v3_3.isOutbotEarphoneMode()) {
                    android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                    if (v0_2 != null) {
                        android.widget.TextView v0_3 = v0_2.tvMicTx;
                        if (v0_3 != null) {
                            v0_3.setVisibility(8);
                        }
                    }
                } else {
                    this.micTxCollectJob = kotlinx.coroutines.BuildersKt.launch$default(this.bleStatsScope, 0, 0, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$5(this, 0), 3, 0);
                    return;
                }
            } else {
                kotlinx.coroutines.CoroutineScope v2_2 = v2_4.getContext();
                if (v2_2 == null) {
                    v2_2 = this.getContext();
                    v2_2.getClass();
                }
                kotlinx.coroutines.CoroutineScope v2_3 = v2_2.getApplicationContext();
                v2_3.getClass();
                android.widget.TextView v0_4 = this.updateMicTxUI(v1_5.l(v2_3).a.W);
                v0_4.micTxCollectJob = kotlinx.coroutines.BuildersKt.launch$default(v0_4.bleStatsScope, 0, 0, new com.yunke.lib_call.window.CallingWindow$startBleCpuMonitor$4(v0_4, 0), 3, 0);
                return;
            }
        }
        return;
    }

    private final void stopBleCpuMonitor()
    {
        android.widget.TextView v0_0 = this.bleSysCollectJob;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.bleSysCollectJob = 0;
        android.widget.TextView v0_6 = this.bleSysPollJob;
        if (v0_6 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_6, 0, 1, 0);
        }
        this.bleSysPollJob = 0;
        android.widget.TextView v0_1 = this.bleConnWatchJob;
        if (v0_1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
        }
        this.bleConnWatchJob = 0;
        android.widget.TextView v0_2 = this.micTxCollectJob;
        if (v0_2 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_2, 0, 1, 0);
        }
        this.micTxCollectJob = 0;
        android.widget.TextView v0_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_4 != null) {
            android.widget.TextView v0_5 = v0_4.tvBleCpu;
            if (v0_5 != null) {
                v0_5.setVisibility(8);
            }
        }
        android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.tvMicTx;
            if (v3_3 != null) {
                v3_3.setVisibility(8);
            }
        }
        return;
    }

    private final void updateBleCpuUI(jt p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvBleCpu;
            if (v0_2 != null) {
                kotlin.Pair v1_5;
                String v6_2 = kotlin.ranges.RangesKt.coerceIn((((p6.a + p6.b) + 1) / 2), 0, 100);
                if (v6_2 >= 80) {
                    if (v6_2 >= 90) {
                        v1_5 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.module_call.R$color.exception), Integer.valueOf(com.yunke.module_call.R$drawable.shape_network_exception_bg));
                    } else {
                        v1_5 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.module_call.R$color.goods), Integer.valueOf(com.yunke.module_call.R$drawable.shape_network_good_bg));
                    }
                } else {
                    v1_5 = kotlin.TuplesKt.to(Integer.valueOf(com.yunke.module_call.R$color.excellence), Integer.valueOf(com.yunke.module_call.R$drawable.shape_network_excellence_bg));
                }
                Integer v3_8 = ((Number) v1_5.component1()).intValue();
                kotlin.Pair v1_12 = ((Number) v1_5.component2()).intValue();
                Integer v3_9 = fn0.a(this.getContext(), v3_8);
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append(v6_2);
                v4_2.append("%");
                v0_2.setText(v4_2.toString());
                v0_2.setTextColor(v3_9);
                v0_2.setBackground(en0.b(this.getContext(), v1_12));
                tk4.f(v0_2, android.content.res.ColorStateList.valueOf(v3_9));
                v0_2.setVisibility(0);
            }
        }
        return;
    }

    private final void updateChatData()
    {
        com.yunke.lib_call.window.CallingAdapter v0_0 = this.mAdapter;
        if (v0_0 != null) {
            com.yunke.lib_call.window.CallingAdapter v0_5 = v0_0.getList();
            if ((v0_5 != null) && ((((java.util.Collection) v0_5).isEmpty() ^ 1) == 1)) {
                com.yunke.lib_call.window.CallingAdapter v0_3;
                com.yunke.lib_call.window.CallingAdapter v0_1 = this.mAdapter;
                if (v0_1 == null) {
                    v0_3 = 0;
                } else {
                    com.yunke.lib_call.window.CallingAdapter v0_2 = v0_1.getList();
                    if (v0_2 == null) {
                    } else {
                        v0_3 = ((k70) kotlin.collections.CollectionsKt.last(v0_2));
                    }
                }
                k70 v2_0;
                if (v0_3 == null) {
                    v2_0 = 0;
                } else {
                    v2_0 = v0_3.a;
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_0, this.getContext().getString(com.yunke.lib_common.R$string.data_matching))) {
                    k70 v2_2 = this.mAdapter;
                    if (v2_2 != null) {
                        v2_2.removeData(v0_3);
                    }
                    com.yunke.lib_call.window.CallingAdapter v0_6 = this.mAdapter;
                    if (v0_6 != null) {
                        String v5_2 = this.getContext().getString(com.yunke.lib_common.R$string.cancel_matching);
                        v5_2.getClass();
                        v0_6.addData(new k70(v5_2, 0, if0.a));
                    }
                }
            }
        }
        return;
    }

    private final void updateDeviceModeBadge()
    {
        android.widget.ImageView v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.ImageView v0_2 = v0_1.ivModeBadge;
            if (v0_2 != null) {
                if (!this.isPureUsbLink()) {
                    int v1_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
                    if (!v1_0.isOutbotBtMode()) {
                        if (!v1_0.isOutbotEarphoneMode()) {
                            if (!v1_0.isBluetoothMode()) {
                                if (!v1_0.isTutuMode()) {
                                    v0_2.setVisibility(8);
                                } else {
                                    v0_2.setImageResource(com.yunke.module_call.R$drawable.ic_tutu_logo);
                                    v0_2.setImageTintList(android.content.res.ColorStateList.valueOf(fn0.a(this.getContext(), com.yunke.module_call.R$color.excellence)));
                                    v0_2.setVisibility(0);
                                    return;
                                }
                            } else {
                                v0_2.setImageResource(com.yunke.module_call.R$drawable.ic_bluetooth);
                                v0_2.setImageTintList(0);
                                v0_2.setVisibility(0);
                                return;
                            }
                        } else {
                            v0_2.setImageResource(com.yunke.module_call.R$drawable.ic_outbot_earphone);
                            v0_2.setImageTintList(0);
                            v0_2.setVisibility(0);
                            return;
                        }
                    } else {
                        v0_2.setImageResource(com.yunke.module_call.R$drawable.ic_outbot_bt);
                        v0_2.setImageTintList(0);
                        v0_2.setVisibility(0);
                        return;
                    }
                } else {
                    v0_2.setImageResource(com.yunke.module_call.R$drawable.ic_usb);
                    v0_2.setImageTintList(0);
                    v0_2.setVisibility(0);
                    return;
                }
            }
        }
        return;
    }

    private final void updateEarphoneChip(ud1 p4, boolean p5)
    {
        Integer v0_1 = Integer.valueOf(-678365);
        android.widget.TextView v1_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v1_1 != null) {
            android.widget.TextView v1_2 = v1_1.tvMicTx;
            if (v1_2 != null) {
                String v4_1 = p4.ordinal();
                if (v4_1 == null) {
                    v1_2.setVisibility(8);
                } else {
                    kotlin.Pair v3_3;
                    if (v4_1 == 1) {
                        v3_3 = kotlin.TuplesKt.to("耳机 连接中", v0_1);
                    } else {
                        if (v4_1 == 2) {
                            if (p5 == 0) {
                                v3_3 = kotlin.TuplesKt.to("耳机 AI", Integer.valueOf(fn0.a(this.getContext(), com.yunke.module_call.R$color.excellence)));
                            } else {
                                v3_3 = kotlin.TuplesKt.to("耳机 AI·右耳无声", v0_1);
                            }
                        } else {
                            if (v4_1 == 3) {
                                v3_3 = kotlin.TuplesKt.to("耳机 人工", Integer.valueOf(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194)));
                            } else {
                                if (v4_1 == 4) {
                                    v3_3 = kotlin.TuplesKt.to("耳机 恢复中", v0_1);
                                } else {
                                    if (v4_1 != 5) {
                                        wq1.q();
                                        return;
                                    } else {
                                        v3_3 = kotlin.TuplesKt.to("耳机 异常", Integer.valueOf(-1754827));
                                    }
                                }
                            }
                        }
                    }
                    String v4_8 = ((String) v3_3.component1());
                    kotlin.Pair v3_18 = ((Number) v3_3.component2()).intValue();
                    v1_2.setVisibility(0);
                    v1_2.setText(v4_8);
                    v1_2.setCompoundDrawablesRelativeWithIntrinsicBounds(com.yunke.module_call.R$drawable.ic_outbot_earphone, 0, 0, 0);
                    v1_2.setTextColor(v3_18);
                    tk4.f(v1_2, android.content.res.ColorStateList.valueOf(v3_18));
                    return;
                }
            }
        }
        return;
    }

    private final void updateMicTxUI(bt p6)
    {
        android.widget.TextView v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvMicTx;
            if (v0_2 != null) {
                int v1_0 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                if (v1_0 == 0) {
                    v1_0 = this.getContext();
                    v1_0.getClass();
                }
                if ((com.yunke.lib_http.account.AccountManage.INSTANCE.isOutbotBtMode()) && (u63.a(v1_0))) {
                    int v3_1;
                    v0_2.setVisibility(0);
                    if ((p6 == 0) || (p6.b != 1)) {
                        v3_1 = 0;
                    } else {
                        v3_1 = 1;
                    }
                    int v4_0;
                    if (v3_1 == 0) {
                        v4_0 = "麦克风 关";
                    } else {
                        v4_0 = "麦克风 开";
                    }
                    int v4_1;
                    v0_2.setText(v4_0);
                    if (v3_1 == 0) {
                        v4_1 = com.yunke.module_call.R$drawable.ic_chip_mic_off;
                    } else {
                        v4_1 = com.yunke.module_call.R$drawable.ic_chip_mic_on;
                    }
                    android.content.res.ColorStateList v5_2;
                    v0_2.setCompoundDrawablesRelativeWithIntrinsicBounds(v4_1, 0, 0, 0);
                    if ((p6 == 0) || (p6.c != 1)) {
                        if (v3_1 == 0) {
                            v5_2 = fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_748194);
                        } else {
                            v5_2 = -678365;
                        }
                    } else {
                        v5_2 = fn0.a(this.getContext(), com.yunke.module_call.R$color.excellence);
                    }
                    v0_2.setTextColor(v5_2);
                    tk4.f(v0_2, android.content.res.ColorStateList.valueOf(v5_2));
                    return;
                } else {
                    v0_2.setVisibility(8);
                }
            }
        }
        return;
    }

    public final void addChatData(k70 p2)
    {
        p2.getClass();
        this.updateChatData();
        int v0_3 = this.mAdapter;
        if (v0_3 != 0) {
            v0_3.addData(p2);
        }
        int v0_0;
        int v0_4 = this.mAdapter;
        if (v0_4 == 0) {
            v0_0 = 0;
        } else {
            int v0_5 = v0_4.getList();
            if (v0_5 == 0) {
            } else {
                v0_0 = Integer.valueOf(v0_5.size());
            }
        }
        int v2_1 = com.yunke.lib_common.util.SettingUtil.INSTANCE.nonEmpty(v0_0);
        if (v2_1 > 2) {
            androidx.recyclerview.widget.RecyclerView v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v1_2 != null) {
                androidx.recyclerview.widget.RecyclerView v1_3 = v1_2.recyclerView;
                if (v1_3 != null) {
                    v1_3.scrollToPosition((v2_1 - 1));
                }
            }
        }
        return;
    }

    public final void applyCallAudio()
    {
        if (!y35.B0()) {
            int v7_6 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
            v7_6.getClass();
            y35.z0(v7_6, 1);
            com.yunke.lib_common.util.LogUtil.w("AudioSetting", "setMicrophoneMute 通话界面显示 准备开启静音（延迟1秒）");
            kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, kotlinx.coroutines.Dispatchers.getMain(), 0, new com.yunke.lib_call.window.CallingWindow$applyCallAudio$1(0), 2, 0);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("AudioSetting", "跳过本机 MIC 静音：".concat(y35.E0()));
            return;
        }
    }

    public final void clearData()
    {
        com.yunke.lib_common.util.LogUtil.w(this.getTAG(), "CallingWindow clearData() 开始清理数据");
        this.isCancel = 1;
        String v0_4 = this.mAdapter;
        if (v0_4 != null) {
            v0_4.clearAllData();
        }
        com.yunke.lib_common.util.LogUtil.w(this.getTAG(), "CallingWindow clearData() 数据清理完成");
        return;
    }

    public final kotlin.jvm.functions.Function0 getOnBackPressed()
    {
        return this.onBackPressed;
    }

    public final void hideMaxCallDurationCountdown()
    {
        android.widget.TextView v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.TextView v1_3 = v1_2.tvMaxCallDurationCountdown;
            if (v1_3 != null) {
                v1_3.setVisibility(8);
            }
        }
        return;
    }

    public final void hideOpeningMuteTip()
    {
        this.openingMuteCountdown.cancel();
        android.widget.LinearLayout v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v1_2 != null) {
            android.widget.LinearLayout v1_3 = v1_2.layoutOpeningMute;
            if (v1_3 != null) {
                v1_3.setVisibility(8);
            }
        }
        return;
    }

    public final void hideWarningView()
    {
        this.isCancel = 1;
        int v1_2 = this.getContext();
        v1_2.getClass();
        com.yunke.lib_common.util.VibrationUtils.INSTANCE.cancel(v1_2);
        int v1_3 = this.getContext();
        v1_3.getClass();
        tn4.a.b(v1_3);
        int v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.warningLayout;
            if (v0_3 != 0) {
                if (v0_3.getVisibility() == 8) {
                    return;
                }
            }
        }
        int v0_7 = new com.yunke.lib_common.animation.AnimationUtil();
        int v1_1 = this.getContext();
        v1_1.getClass();
        int v2_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v2_1 == 0) {
            int v2_2 = 0;
        } else {
            v2_2 = v2_1.warningLayout;
        }
        v0_7.startAnimation(v1_1, v2_2, com.yunke.module_base.R$anim.view_out_from_top, new com.yunke.lib_call.window.CallingWindow$hideWarningView$1(this));
        return;
    }

    public void initData()
    {
        int v0_10 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1092616192);
        int v1_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v1_4 != 0) {
            int v1_5 = v1_4.recyclerView;
            if (v1_5 != 0) {
                ee.x(v0_10, 0, v0_10, 0, v1_5);
            }
        }
        this.mAdapter = new com.yunke.lib_call.window.CallingAdapter();
        int v0_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_4 != 0) {
            int v0_5 = v0_4.recyclerView;
            if (v0_5 != 0) {
                v0_5.setAdapter(this.mAdapter);
            }
        }
        int v0_7 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_7 != 0) {
            int v0_8 = v0_7.recyclerView;
            if (v0_8 != 0) {
                v0_8.setItemAnimator(0);
            }
        }
        android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v3_2 != null) {
            android.widget.TextView v3_3 = v3_2.tvSimulatorTips;
            if (v3_3 != null) {
                v3_3.setVisibility(8);
            }
        }
        return;
    }

    public final boolean isAITelephone()
    {
        boolean v0_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_3) {
            boolean v0_4 = v0_3.getRoot();
            if (v0_4) {
                return v0_4.isAttachedToWindow();
            }
        }
        return 0;
    }

    public void onDismiss()
    {
        this.stopBleCpuMonitor();
        java.util.concurrent.CopyOnWriteArrayList v0_0 = com.yunke.lib_call.window.MicLevelMeter.INSTANCE;
        v0_0.unsubscribe(this.customerLevelListener);
        v0_0.reset();
        kotlin.jvm.functions.Function1 v2_1 = this.customerGainListener;
        v2_1.getClass();
        gi.n.remove(v2_1);
        return;
    }

    public void onShow()
    {
        if (!this.keepStateOnShow) {
            this.hideWarningView();
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = this.mAdapter;
        if (v0_6 != null) {
            androidx.recyclerview.widget.RecyclerView v0_10 = v0_6.getList();
            if ((v0_10 != null) && ((((java.util.Collection) v0_10).isEmpty() ^ 1) == 1)) {
                androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v0_4 != null) {
                    androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.recyclerView;
                    if (v0_5 != null) {
                        int v2_1;
                        int v2_0 = this.mAdapter;
                        if (v2_0 == 0) {
                            v2_1 = 0;
                        } else {
                            v2_1 = v2_0.getList();
                        }
                        v2_1.getClass();
                        v0_5.scrollToPosition((v2_1.size() - 1));
                    }
                }
            }
        }
        this.updateDeviceModeBadge();
        this.startBleCpuMonitor();
        com.yunke.lib_call.window.MicLevelMeter.INSTANCE.subscribe(this.customerLevelListener);
        androidx.recyclerview.widget.RecyclerView v0_8 = this.customerGainListener;
        v0_8.getClass();
        gi.n.addIfAbsent(v0_8);
        try {
            v0_8.invoke(Float.valueOf(gi.b));
        } catch (Throwable) {
        }
        if (this.backKeyEnabled) {
            android.widget.FrameLayout v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_2 != null) {
                android.widget.FrameLayout v3_3 = v3_2.getRoot();
                if (v3_3 != null) {
                    v3_3.requestFocus();
                }
            }
        }
        return;
    }

    public final void releaseCallAudio()
    {
        com.yunke.lib_common.util.LogUtil.w("AudioSetting", "setMicrophoneMute 通话界面显示 关闭静音");
        android.content.Context v0_2 = com.yunke.lib_call.CallApp.INSTANCE;
        if (v0_2.getContext() == null) {
            this.getContext().getClass();
        }
        android.content.Context v0_1 = v0_2.getContext();
        v0_1.getClass();
        y35.z0(v0_1, 0);
        this.hideOpeningMuteTip();
        this.hideMaxCallDurationCountdown();
        return;
    }

    public final void removeChatByExactContent(String p5)
    {
        p5.getClass();
        if (p5.length() != 0) {
            java.util.List v0_1 = this.mAdapter;
            if (v0_1 != null) {
                java.util.List v0_2 = v0_1.getList();
                if (v0_2 != null) {
                    int v1_1 = (v0_2.size() - 1);
                    while (-1 < v1_1) {
                        k70 v2_2 = ((k70) v0_2.get(v1_1));
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.a, p5)) {
                            v1_1--;
                        } else {
                            com.yunke.lib_call.window.CallingAdapter v4_1 = this.mAdapter;
                            if (v4_1 == null) {
                                break;
                            }
                            v4_1.removeData(v2_2);
                            return;
                        }
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public final void removeChatData()
    {
        k70 v0_0 = this.mAdapter;
        if (v0_0 != null) {
            k70 v0_5 = v0_0.getList();
            if ((v0_5 != null) && ((((java.util.Collection) v0_5).isEmpty() ^ 1) == 1)) {
                k70 v0_3;
                k70 v0_1 = this.mAdapter;
                boolean v1_0 = 0;
                if (v0_1 == null) {
                    v0_3 = 0;
                } else {
                    k70 v0_2 = v0_1.getList();
                    if (v0_2 == null) {
                    } else {
                        v0_3 = ((k70) kotlin.collections.CollectionsKt.last(v0_2));
                    }
                }
                if (v0_3 != null) {
                    v1_0 = v0_3.a;
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v1_0, this.getContext().getString(com.yunke.lib_common.R$string.data_matching))) {
                    com.yunke.lib_call.window.CallingAdapter v4_1 = this.mAdapter;
                    if (v4_1 != null) {
                        v4_1.removeData(v0_3);
                    }
                }
            }
        }
        return;
    }

    public final void removeLastChatOfType(if0 p5)
    {
        p5.getClass();
        java.util.List v0_0 = this.mAdapter;
        if (v0_0 != null) {
            java.util.List v0_1 = v0_0.getList();
            if (v0_1 != null) {
                int v1_0 = (v0_1.size() - 1);
                while (-1 < v1_0) {
                    k70 v2_1 = ((k70) v0_1.get(v1_0));
                    if (v2_1.b != p5) {
                        v1_0--;
                    } else {
                        com.yunke.lib_call.window.CallingAdapter v4_1 = this.mAdapter;
                        if (v4_1 == null) {
                            break;
                        }
                        v4_1.removeData(v2_1);
                        return;
                    }
                }
            }
        }
        return;
    }

    public final boolean replaceChatByRawContent(String p8, String p9, if0 p10)
    {
        p8.getClass();
        p9.getClass();
        p10.getClass();
        if ((p8.length() != 0) && ((p9.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(p8, p9)))) {
            String v0_1 = this.mAdapter;
            if (v0_1 != null) {
                String v0_2 = v0_1.getList();
                if (v0_2 != null) {
                    String v2_1 = v0_2.listIterator(v0_2.size());
                    while (v2_1.hasPrevious()) {
                        String v3_2 = ((k70) v2_1.previous());
                        if ((v3_2.b == p10) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.a, p8))) {
                            int v8_1 = v2_1.nextIndex();
                        }
                        if (v8_1 >= 0) {
                            String v0_5 = ((k70) v0_2.get(v8_1));
                            k70 v1_0 = this.getTAG();
                            String v2_4 = qq0.m("replaceChatByRawContent() 替换气泡：原文[", kotlin.text.StringsKt.take(v0_5.a, 40), "] -> 新文[", kotlin.text.StringsKt.take(p9, 40), "]，类型[");
                            v2_4.append(p10);
                            v2_4.append("]，索引[");
                            v2_4.append(v8_1);
                            v2_4.append("]");
                            com.yunke.lib_common.util.LogUtil.w(v1_0, v2_4.toString());
                            int v7_1 = this.mAdapter;
                            if (v7_1 != 0) {
                                v7_1.setData(v8_1, new k70(p9, v0_5.c, p10));
                            }
                            return 1;
                        } else {
                            return 0;
                        }
                    }
                    v8_1 = -1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final void setBackKeyEnabled(boolean p4)
    {
        if ((this.backKeyEnabled != p4) || (this.windowLayoutParams() == null)) {
            this.backKeyEnabled = p4;
            android.view.WindowManager$LayoutParams v0_6 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v0_6 != null) {
                android.view.WindowManager$LayoutParams v0_1 = v0_6.ibBack;
                if (v0_1 != null) {
                    int v2_0;
                    if (!p4) {
                        v2_0 = 8;
                    } else {
                        v2_0 = 0;
                    }
                    v0_1.setVisibility(v2_0);
                }
            }
            android.view.WindowManager$LayoutParams v0_2 = this.windowLayoutParams();
            if (v0_2 == null) {
                v0_2 = com.yunke.lib_call.window.WindowManage.INSTANCE.fullScreen();
                this.setWindow(v0_2);
            }
            int v1_0;
            if (!p4) {
                v1_0 = (8 | v0_2.flags);
            } else {
                v1_0 = (v0_2.flags & -9);
            }
            v0_2.flags = v1_0;
            this.updateWindowLayout();
            if (p4) {
                android.widget.FrameLayout v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v3_2 != null) {
                    android.widget.FrameLayout v3_3 = v3_2.getRoot();
                    if (v3_3 != null) {
                        v3_3.requestFocus();
                    }
                }
            }
        }
        return;
    }

    public final void setCustomerName(String p2)
    {
        p2.getClass();
        String v2_2 = y60.e(p2);
        if (v2_2.length() != 0) {
            android.widget.TextView v1_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v1_3 != null) {
                android.widget.TextView v1_1 = v1_3.tvName;
                if (v1_1 != null) {
                    v1_1.setText(tm2.L(v2_2));
                }
            }
        }
        return;
    }

    public final void setCustomerRemark(String p3)
    {
        p3.getClass();
        if (p3.length() <= 0) {
            String v3_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_3 != null) {
                String v3_4 = v3_3.tvRemark;
                if (v3_4 != null) {
                    v3_4.setVisibility(8);
                }
            }
            android.widget.TextView v2_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v2_2 != null) {
                android.widget.TextView v2_3 = v2_2.tvRemark;
                if (v2_3 != null) {
                    v2_3.setText("");
                }
            }
        } else {
            int v0_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v0_3 != 0) {
                int v0_4 = v0_3.tvRemark;
                if (v0_4 != 0) {
                    v0_4.setVisibility(0);
                }
            }
            android.widget.TextView v2_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v2_5 != null) {
                android.widget.TextView v2_6 = v2_5.tvRemark;
                if (v2_6 != null) {
                    v2_6.setText(p3);
                    return;
                }
            }
        }
        return;
    }

    public final com.yunke.lib_call.window.CallingWindow setData(String p3, com.yunke.lib_call.window.CallingWindow$OnClickListener p4)
    {
        p3.getClass();
        p4.getClass();
        android.widget.TextView v3_8 = tm2.L(p3);
        android.graphics.drawable.Drawable v0_13 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_13 != null) {
            android.graphics.drawable.Drawable v0_17 = v0_13.tvName;
            if (v0_17 != null) {
                v0_17.setText(v3_8);
            }
        }
        android.graphics.drawable.Drawable v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_1 != null) {
            android.graphics.drawable.Drawable v0_2 = v0_1.tvPhoneNum;
            if (v0_2 != null) {
                v0_2.setText(v3_8);
            }
        }
        if (p70.j != com.yunke.module_api.bean.CallTypeEnum.CALL_IN) {
            android.widget.TextView v3_3 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_3 != null) {
                android.widget.TextView v3_4 = v3_3.tvCallType;
                if (v3_4 != null) {
                    v3_4.setText(this.getContext().getString(com.yunke.lib_common.R$string.call_out));
                }
            }
            android.widget.TextView v3_6 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_6 != null) {
                android.widget.TextView v3_7 = v3_6.tvCallType;
                if (v3_7 != null) {
                    v3_7.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.color_21BA72));
                }
            }
            android.widget.TextView v3_10 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_10 != null) {
                android.widget.TextView v3_11 = v3_10.tvCallType;
                if (v3_11 != null) {
                    v3_11.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_call_type_tag_out));
                }
            }
        } else {
            android.widget.TextView v3_13 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_13 != null) {
                android.widget.TextView v3_14 = v3_13.tvCallType;
                if (v3_14 != null) {
                    v3_14.setText(this.getContext().getString(com.yunke.lib_common.R$string.call_in));
                }
            }
            android.widget.TextView v3_16 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_16 != null) {
                android.widget.TextView v3_17 = v3_16.tvCallType;
                if (v3_17 != null) {
                    v3_17.setTextColor(fn0.a(this.getContext(), com.yunke.lib_common.R$color.colorAccent));
                }
            }
            android.widget.TextView v3_19 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v3_19 != null) {
                android.widget.TextView v3_20 = v3_19.tvCallType;
                if (v3_20 != null) {
                    v3_20.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_call_type_tag_in));
                }
            }
        }
        this.mListener = p4;
        return this;
    }

    public void setListener()
    {
        android.widget.TextView v0_7 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_7 != null) {
            android.widget.TextView v0_14 = v0_7.ibBack;
            if (v0_14 != null) {
                v0_14.setOnClickListener(new mc0(this, 4));
            }
        }
        android.widget.TextView v0_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.getRoot();
            if (v0_6 != null) {
                v0_6.setFocusableInTouchMode(1);
                v0_6.setOnKeyListener(new b9(this, 1));
            }
        }
        android.widget.TextView v0_9 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_9 != null) {
            android.widget.TextView v0_10 = v0_9.ibDisConnected;
            if (v0_10 != null) {
                v0_10.setOnClickListener(new u2(5));
            }
        }
        android.widget.TextView v0_12 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_12 != null) {
            android.widget.TextView v0_13 = v0_12.ibConnected;
            if (v0_13 != null) {
                v0_13.setOnClickListener(new mc0(this, 6));
            }
        }
        android.widget.TextView v0_16 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_16 != null) {
            android.widget.TextView v0_17 = v0_16.ibOnSpeakerphone;
            if (v0_17 != null) {
                v0_17.setOnClickListener(new mc0(this, 7));
            }
        }
        android.widget.TextView v0_19 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_19 != null) {
            android.widget.TextView v0_20 = v0_19.tvMicTx;
            if (v0_20 != null) {
                v0_20.setOnClickListener(new mc0(this, 8));
            }
        }
        android.widget.TextView v0_22 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_22 != null) {
            android.widget.TextView v0_23 = v0_22.tvCancel;
            if (v0_23 != null) {
                v0_23.setOnClickListener(new mc0(this, 0));
            }
        }
        android.widget.TextView v0_25 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_25 != null) {
            android.widget.TextView v0_26 = v0_25.tvConfirm;
            if (v0_26 != null) {
                v0_26.setOnClickListener(new mc0(this, 1));
            }
        }
        android.widget.TextView v0_28 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_28 != null) {
            android.widget.TextView v0_29 = v0_28.tvNiu;
            if (v0_29 != null) {
                v0_29.setOnClickListener(new mc0(this, 2));
            }
        }
        android.widget.TextView v0_31 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_31 != null) {
            android.widget.TextView v0_32 = v0_31.tvIFly;
            if (v0_32 != null) {
                v0_32.setOnClickListener(new mc0(this, 3));
            }
        }
        android.widget.TextView v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_2 != null) {
            android.widget.TextView v0_3 = v0_2.tvByte;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new mc0(this, 5));
            }
        }
        return;
    }

    public final void setOnBackPressed(kotlin.jvm.functions.Function0 p1)
    {
        this.onBackPressed = p1;
        return;
    }

    public final void showKeepingState()
    {
        this.keepStateOnShow = 1;
        try {
            this.show();
            this.keepStateOnShow = 0;
            return;
        } catch (Throwable v1) {
            this.keepStateOnShow = 0;
            throw v1;
        }
    }

    public final void showKnowledgeQueryingTip(String p4)
    {
        p4.getClass();
        if (p4.length() != 0) {
            java.util.Iterator v0_6;
            java.util.Iterator v0_5 = this.mAdapter;
            if (v0_5 == null) {
                v0_6 = 0;
            } else {
                v0_6 = v0_5.getList();
            }
            if (v0_6 != null) {
                java.util.Iterator v0_0 = ((Iterable) v0_6);
                if ((!(v0_0 instanceof java.util.Collection)) || (!((java.util.Collection) v0_0).isEmpty())) {
                    java.util.Iterator v0_1 = v0_0.iterator();
                    while (v0_1.hasNext()) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((k70) v0_1.next()).a, p4)) {
                            return;
                        }
                    }
                }
            }
            this.addChatData(new k70(p4, "kb_querying_tip", if0.a));
            return;
        } else {
            return;
        }
    }

    public final void showOpeningMuteTip(long p5)
    {
        com.yunke.lib_call.window.OpeningMuteCountdown v0_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_2 != null) {
            if (p5 > 0) {
                v0_2.layoutOpeningMute.setVisibility(0);
                this.openingMuteCountdown.start(p5, new nc0(this, 0), new f(this, 15));
                return;
            } else {
                this.hideOpeningMuteTip();
                return;
            }
        } else {
            return;
        }
    }

    public final void showWarningView(String p5, boolean p6)
    {
        p5.getClass();
        android.content.Context v0_8 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_8 != null) {
            android.content.Context v0_9 = v0_8.warningLayout;
            if ((v0_9 != null) && (v0_9.getVisibility() == 0)) {
                return;
            }
        }
        try {
            android.content.Context v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        } catch (Exception v4_1) {
            v4_1.printStackTrace();
            return;
        }
        if (v0_1 != null) {
            android.content.Context v0_2 = v0_1.warningLayout;
            if (v0_2 != null) {
                v0_2.setVisibility(0);
            }
        }
        android.content.Context v0_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_5 != null) {
            android.content.Context v0_6 = v0_5.tvTipTitle;
            if (v0_6 != null) {
                v0_6.setText(p5);
            }
        }
        int v1_3;
        com.yunke.lib_common.animation.AnimationUtil v5_2 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v0_7 = this.getContext();
        v0_7.getClass();
        int v1_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v1_2 == 0) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.warningLayout;
        }
        v5_2.startAnimation(v0_7, v1_3, com.yunke.module_base.R$anim.view_in_from_up, new com.yunke.lib_call.window.CallingWindow$showWarningView$1(this, p6));
        return;
    }

    public final void updateChatProgress(k70 p8)
    {
        int v0_3;
        p8.getClass();
        int v0_0 = this.mAdapter;
        if (v0_0 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_0.getList();
        }
        com.yunke.lib_call.window.CallingAdapter v1_3 = p8.c;
        if0 v2 = p8.b;
        if (v0_3 != 0) {
            boolean v4_0 = 1;
            if ((((java.util.Collection) v0_3).isEmpty() ^ 1) == 1) {
                if ((v1_3 != null) && (v1_3.length() != 0)) {
                    int v0_1 = v0_3.listIterator(v0_3.size());
                    while (v0_1.hasPrevious()) {
                        if0 v3_7 = ((k70) v0_1.previous());
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_7.c, v1_3)) && (v3_7.b == v2)) {
                            int v0_2 = v0_1.nextIndex();
                        }
                        if (v0_2 < 0) {
                            this.addChatData(p8);
                            return;
                        } else {
                            com.yunke.lib_call.window.CallingAdapter v1_0 = this.mAdapter;
                            if (v1_0 != null) {
                                v1_0.setData(v0_2, p8);
                            }
                            androidx.recyclerview.widget.RecyclerView v7_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                            if (v7_2 != null) {
                                androidx.recyclerview.widget.RecyclerView v7_3 = v7_2.recyclerView;
                                if (v7_3 != null) {
                                    v7_3.scrollToPosition(v0_2);
                                    return;
                                }
                            }
                        }
                    }
                    v0_2 = -1;
                } else {
                    com.yunke.lib_call.window.CallingAdapter v1_2 = (v0_3.size() - 1);
                    int v0_5 = ((k70) v0_3.get(v1_2));
                    if0 v3_9 = v0_5.c;
                    String v5 = p8.c;
                    if (v0_5.b == v2) {
                        if ((v5 != null) && (v5.length() != 0)) {
                            v4_0 = kotlin.jvm.internal.Intrinsics.areEqual(v3_9, v5);
                        } else {
                            if ((v3_9 != null) && (v3_9.length() != 0)) {
                                v4_0 = 0;
                            }
                        }
                    }
                    if (!v4_0) {
                        this.addChatData(p8);
                        return;
                    } else {
                        int v0_9 = this.mAdapter;
                        if (v0_9 != 0) {
                            v0_9.setData(v1_2, p8);
                        }
                        androidx.recyclerview.widget.RecyclerView v7_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                        if (v7_5 != null) {
                            androidx.recyclerview.widget.RecyclerView v7_6 = v7_5.recyclerView;
                            if (v7_6 != null) {
                                v7_6.scrollToPosition(v1_2);
                            }
                        }
                    }
                }
                return;
            }
        }
        this.addChatData(p8);
        return;
    }

    public final void updateMaxCallDurationCountdown(long p1)
    {
        return;
    }

    public final void updateNetState(ks2 p5, String p6)
    {
        p5.getClass();
        p6.getClass();
        int v0_13 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_13 != 0) {
            int v0_16 = v0_13.tvNetState;
            if (v0_16 != 0) {
                v0_16.setVisibility(0);
            }
        }
        com.yunke.lib_common.text.TextViewUtil v5_6 = com.yunke.lib_call.window.CallingWindow$WhenMappings.$EnumSwitchMapping$1[p5.ordinal()];
        android.widget.TextView v1_0 = 0;
        if (v5_6 == 1) {
            com.yunke.lib_common.text.TextViewUtil v5_18 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v5_18 != null) {
                com.yunke.lib_common.text.TextViewUtil v5_19 = v5_18.tvNetState;
                if (v5_19 != null) {
                    v5_19.setTextColor(fn0.a(this.getContext(), com.yunke.module_call.R$color.excellence));
                }
            }
            com.yunke.lib_common.text.TextViewUtil v5_21 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v5_21 != null) {
                com.yunke.lib_common.text.TextViewUtil v5_22 = v5_21.tvNetState;
                if (v5_22 != null) {
                    int v0_14 = this.getContext().getString(com.yunke.lib_common.R$string.network_excellence);
                    StringBuilder v3_7 = new StringBuilder();
                    v3_7.append(v0_14);
                    v3_7.append("  ");
                    v3_7.append(p6);
                    v5_22.setText(v3_7.toString());
                }
            }
            com.yunke.lib_common.text.TextViewUtil v5_24 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v5_24 != null) {
                com.yunke.lib_common.text.TextViewUtil v5_25 = v5_24.tvNetState;
                if (v5_25 != null) {
                    v5_25.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_network_excellence_bg));
                }
            }
            android.graphics.drawable.Drawable v6_12 = this.getContext();
            v6_12.getClass();
            int v4_8 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v4_8 != 0) {
                v1_0 = v4_8.tvNetState;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v6_12, v1_0, com.yunke.module_call.R$mipmap.ic_network_excellence);
            return;
        } else {
            if (v5_6 == 2) {
                com.yunke.lib_common.text.TextViewUtil v5_28 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v5_28 != null) {
                    com.yunke.lib_common.text.TextViewUtil v5_29 = v5_28.tvNetState;
                    if (v5_29 != null) {
                        v5_29.setTextColor(fn0.a(this.getContext(), com.yunke.module_call.R$color.goods));
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v5_31 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v5_31 != null) {
                    com.yunke.lib_common.text.TextViewUtil v5_32 = v5_31.tvNetState;
                    if (v5_32 != null) {
                        int v0_21 = this.getContext().getString(com.yunke.lib_common.R$string.network_goods);
                        StringBuilder v3_11 = new StringBuilder();
                        v3_11.append(v0_21);
                        v3_11.append("  ");
                        v3_11.append(p6);
                        v5_32.setText(v3_11.toString());
                    }
                }
                com.yunke.lib_common.text.TextViewUtil v5_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v5_2 != null) {
                    com.yunke.lib_common.text.TextViewUtil v5_3 = v5_2.tvNetState;
                    if (v5_3 != null) {
                        v5_3.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_network_good_bg));
                    }
                }
                android.graphics.drawable.Drawable v6_4 = this.getContext();
                v6_4.getClass();
                int v4_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v4_2 != 0) {
                    v1_0 = v4_2.tvNetState;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v6_4, v1_0, com.yunke.module_call.R$mipmap.ic_network_goods);
                return;
            } else {
                if (v5_6 != 3) {
                    wq1.q();
                    return;
                } else {
                    com.yunke.lib_common.text.TextViewUtil v5_8 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                    if (v5_8 != null) {
                        com.yunke.lib_common.text.TextViewUtil v5_9 = v5_8.tvNetState;
                        if (v5_9 != null) {
                            v5_9.setTextColor(fn0.a(this.getContext(), com.yunke.module_call.R$color.exception));
                        }
                    }
                    com.yunke.lib_common.text.TextViewUtil v5_11 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                    if (v5_11 != null) {
                        com.yunke.lib_common.text.TextViewUtil v5_12 = v5_11.tvNetState;
                        if (v5_12 != null) {
                            int v0_7 = this.getContext().getString(com.yunke.lib_common.R$string.network_exception);
                            StringBuilder v3_3 = new StringBuilder();
                            v3_3.append(v0_7);
                            v3_3.append("  ");
                            v3_3.append(p6);
                            v5_12.setText(v3_3.toString());
                        }
                    }
                    com.yunke.lib_common.text.TextViewUtil v5_14 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                    if (v5_14 != null) {
                        com.yunke.lib_common.text.TextViewUtil v5_15 = v5_14.tvNetState;
                        if (v5_15 != null) {
                            v5_15.setBackground(this.getContext().getDrawable(com.yunke.module_call.R$drawable.shape_network_exception_bg));
                        }
                    }
                    android.graphics.drawable.Drawable v6_8 = this.getContext();
                    v6_8.getClass();
                    int v4_5 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                    if (v4_5 != 0) {
                        v1_0 = v4_5.tvNetState;
                    }
                    com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextLeftImage(v6_8, v1_0, com.yunke.module_call.R$mipmap.ic_network_exception);
                    return;
                }
            }
        }
    }

    public final void updatePhoneNumber(String p4)
    {
        p4.getClass();
        String v4_1 = tm2.L(p4);
        boolean v0_11 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        if (v0_11) {
            boolean v0_12 = v0_11.tvPhoneNum;
            if (v0_12) {
                v0_12.setText(v4_1);
            }
        }
        boolean v0_3;
        boolean v0_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
        CharSequence v1 = 0;
        if (!v0_1) {
            v0_3 = 0;
        } else {
            boolean v0_2 = v0_1.tvName;
            if (!v0_2) {
            } else {
                v0_3 = v0_2.getText();
            }
        }
        if ((v0_3) && (v0_3.length() != 0)) {
            boolean v0_8;
            boolean v0_6 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (!v0_6) {
                v0_8 = 0;
            } else {
                boolean v0_7 = v0_6.tvName;
                if (!v0_7) {
                } else {
                    v0_8 = v0_7.getText();
                }
            }
            android.widget.TextView v2_1 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
            if (v2_1 != null) {
                android.widget.TextView v2_2 = v2_1.tvPhoneNum;
                if (v2_2 != null) {
                    v1 = v2_2.getText();
                }
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_8, v1)) {
                android.widget.TextView v3_2 = ((com.yunke.module_call.databinding.WindowCallingBinding) this.getMViewBinding());
                if (v3_2 != null) {
                    android.widget.TextView v3_3 = v3_2.tvName;
                    if (v3_3 != null) {
                        v3_3.setText(v4_1);
                    }
                }
            }
        }
        return;
    }
}
