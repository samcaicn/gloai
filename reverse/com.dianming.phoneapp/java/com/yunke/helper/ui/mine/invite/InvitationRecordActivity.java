package com.yunke.helper.ui.mine.invite;
public final class InvitationRecordActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityInvitationRecordBinding a;
    private com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter b;
    private com.yunke.helper.ui.mine.adapter.VipGradeRatioAdapter c;
    private final kotlin.Lazy d;

    static InvitationRecordActivity()
    {
        return;
    }

    public InvitationRecordActivity()
    {
        this.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel), new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.invite.InvitationRecordActivity.Q(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.invite.InvitationRecordActivity.R(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityInvitationRecordBinding L(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter M(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.VipGradeRatioAdapter N(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel O(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p0)
    {
        return p0.P();
    }

    private final com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel P()
    {
        return ((com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel) this.d.getValue());
    }

    private static final void Q(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        android.widget.TextView v5_4 = p4.a;
        String v0_0 = 0;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        v5_4.tvInvitationLeft.setSelected(1);
        android.widget.TextView v5_1 = p4.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.tvInvitationRight.setSelected(0);
        android.widget.TextView v5_3 = p4.a;
        if (v5_3 != null) {
            v0_0 = v5_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.tvVipTimeTitle.setText("下单时间");
        p4.P().d(1, 1);
        return;
    }

    private static final void R(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        android.widget.TextView v5_4 = p4.a;
        String v0_0 = 0;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        v5_4.tvInvitationLeft.setSelected(0);
        android.widget.TextView v5_1 = p4.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.tvInvitationRight.setSelected(1);
        android.widget.TextView v5_3 = p4.a;
        if (v5_3 != null) {
            v0_0 = v5_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.tvVipTimeTitle.setText("注册时间");
        p4.P().d(0, 1);
        return;
    }

    private final void initLiveData()
    {
        this.P().b();
        this.P().d(1, 1);
        this.P().c().observe(this, new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$initLiveData$1(this)));
        this.P().a().observe(this, new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.mine.invite.InvitationRecordActivity$initLiveData$2(this)));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter();
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        String v2 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.rvInvitation.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.rvInvitation;
        androidx.recyclerview.widget.LinearLayoutManager v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
            v3_2 = 0;
        }
        v0_3.setAdapter(v3_2);
        this.c = new com.yunke.helper.ui.mine.adapter.VipGradeRatioAdapter();
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rvReward.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.rvReward;
        String v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVipAdapter");
        }
        v0_10.setAdapter(v2);
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.mine.invite.b v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.setBackground(android.graphics.Color.parseColor("#00000000"));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.a(this, "");
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvInvitationLeft.setSelected(1);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvInvitationRight.setSelected(0);
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvInvitationLeft.setOnClickListener(new com.yunke.helper.ui.mine.invite.a(this));
        android.widget.TextView v0_9 = this.a;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvInvitationRight.setOnClickListener(new com.yunke.helper.ui.mine.invite.b(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityInvitationRecordBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…nvitationRecordActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
