package com.yunke.home.ui.liveStream.checker;
public final class LiveCheckerFragment extends com.android.lib.base.fragment.BaseUIDialogFragment {
    public static final com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$Companion Companion;
    public final kotlin.c g;
    public com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$a h;
    public final kotlin.c i;
    public com.yunke.api.live.model.LiveInfo j;
    public final kotlin.c k;

    static LiveCheckerFragment()
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Companion = new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$Companion(0);
        return;
    }

    public LiveCheckerFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_7 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$special$$inlined$viewModels$default$1(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel), new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$special$$inlined$viewModels$default$3(v0_7), new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$special$$inlined$viewModels$default$4(0, v0_7), new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$special$$inlined$viewModels$default$5(this, v0_7));
        this.i = kotlin.d.b(v1, com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$adapter$2.INSTANCE);
        this.k = kotlin.d.a(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$wakeLock$2.INSTANCE);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0, android.content.DialogInterface p1)
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.M(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.Q(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment.P(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerAdapter E(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0)
    {
        return p0.I();
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo F(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.databinding.FragmentLiveCheckerBinding G(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0)
    {
        return ((com.yunke.home.databinding.FragmentLiveCheckerBinding) p0.getVb());
    }

    public static final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel H(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p0)
    {
        return p0.J();
    }

    public static final void M(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p2, android.content.DialogInterface p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        Object[] v0_1 = new Object[0];
        timber.log.Timber.a.a("setOnCancelListener", v0_1);
        com.yunke.api.live.LiveService v3_1 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v2_1 = p2.j;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v2_1 = 0;
        }
        v3_1.stopTask(v2_1);
        return;
    }

    private final void O()
    {
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v0_8 = ((com.yunke.home.databinding.FragmentLiveCheckerBinding) this.getVb()).baseListLayout;
        v0_8.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 0));
        v0_8.setAdapter(this.I());
        ((com.yunke.home.databinding.FragmentLiveCheckerBinding) this.getVb()).btnCancel.setOnClickListener(new com.yunke.home.ui.liveStream.checker.b(this));
        ((com.yunke.home.databinding.FragmentLiveCheckerBinding) this.getVb()).slBtnCancel.setOnClickListener(new com.yunke.home.ui.liveStream.checker.c(this));
        this.R();
        com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel v0_9 = this.J();
        int v5_1 = this.j;
        if (v5_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v5_1 = 0;
        }
        v0_9.n(v5_1);
        return;
    }

    public static final void P(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$a v2_8 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v0_0 = p1.j;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v0_0 = 0;
        }
        v2_8.stopTask(v0_0);
        p1.J().s();
        if (!(p1.getActivity() instanceof com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity)) {
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$a v2_5 = p1.h;
            if (v2_5 != null) {
                v2_5.onDismiss();
            }
            p1.dismiss();
            return;
        } else {
            com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$a v2_6 = p1.h;
            if (v2_6 != null) {
                v2_6.onDismiss();
            }
            p1.dismiss();
            androidx.fragment.app.FragmentActivity v1_1 = p1.getActivity();
            if (v1_1 != null) {
                v1_1.finish();
            }
            return;
        }
    }

    public static final void Q(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        p8.J().s();
        boolean v9_7 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v0_0 = p8.j;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v0_0 = 0;
        }
        v9_7.stopTask(v0_0);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$setupViews$3$1(p8, 0), 3, 0);
        boolean v9_1 = p8.h;
        if (v9_1) {
            v9_1.onDismiss();
        }
        p8.dismiss();
        if ((p8.getActivity() instanceof com.yunke.home.ui.liveStream.checker.TimerLiveCheckerActivity)) {
            androidx.fragment.app.FragmentActivity v8_1 = p8.getActivity();
            if (v8_1 != null) {
                v8_1.finish();
            }
        }
        return;
    }

    public final com.yunke.home.ui.liveStream.checker.LiveCheckerAdapter I()
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerAdapter) this.i.getValue());
    }

    public final com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel J()
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel) this.g.getValue());
    }

    public final android.os.PowerManager$WakeLock K()
    {
        android.os.PowerManager$WakeLock v1_2 = this.k.getValue();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getValue(...)");
        return ((android.os.PowerManager$WakeLock) v1_2);
    }

    public final void L()
    {
        this.K().acquire();
        return;
    }

    public final void N(com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$a p1)
    {
        this.h = p1;
        return;
    }

    public final void R()
    {
        this.J().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$b(new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$subscribeData$1(this)));
        this.J().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$b(new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$subscribeData$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.J().q();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$b v4_1 = new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$b;
        v4_1(new com.yunke.home.ui.liveStream.checker.LiveCheckerFragment$subscribeData$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_3;
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.TransparentDialog);
        int v2_5 = this.getArguments();
        if (v2_5 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = ((com.yunke.api.live.model.LiveInfo) v2_5.getParcelable("live_info"));
        }
        if (v2_3 != 0) {
            this.j = v2_3;
            v2_3.setComponents(v2_3.syncContentToComponents());
            this.setCancelable(0);
            return;
        } else {
            this.dismiss();
            return;
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "onCreateDialog(...)");
        com.yunke.home.ui.liveStream.checker.a v0_1 = ((int) (((double) this.getResources().getDisplayMetrics().widthPixels) * 4604930618986332160));
        android.view.Window v1 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1);
        v1.setLayout(v0_1, -2);
        v5_1.setCanceledOnTouchOutside(0);
        v5_1.setCancelable(0);
        v5_1.setOnCancelListener(new com.yunke.home.ui.liveStream.checker.a(this));
        return v5_1;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(1);
        this.L();
        return;
    }

    public void onStop()
    {
        super.onStop();
        try {
            this.K().release();
            return;
        } catch (Throwable v1_2) {
            timber.log.Timber.a.s(v1_2);
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O();
        return;
    }
}
