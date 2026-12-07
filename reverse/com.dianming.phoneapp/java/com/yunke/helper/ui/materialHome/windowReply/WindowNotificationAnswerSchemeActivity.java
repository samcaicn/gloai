package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding a;

    static WindowNotificationAnswerSchemeActivity()
    {
        return;
    }

    public WindowNotificationAnswerSchemeActivity()
    {
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding J(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity p0)
    {
        return p0.a;
    }

    private final void K()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.a;
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vp.setAdapter(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity$initViewPager$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vp.registerOnPageChangeCallback(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeActivity$initViewPager$2(this));
        return;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "自动应答方案");
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTabLeft.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTabRight.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvTabLeft.setSelected(1);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        int v3_1 = 0;
        v0_7.tvTabRight.setSelected(0);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.a;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v1_2 = com.yunke.login.l0.C().companyCode;
        if ((v1_2 == 0) || (v1_2.length() == 0)) {
            v3_1 = 8;
        }
        v1_0.clTab.setVisibility(v3_1);
        this.K();
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1_0;
        androidx.viewpager2.widget.ViewPager2 v0_0 = 0;
        if (p6 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = Integer.valueOf(p6.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.tvTabLeft.getId();
        if ((v1_0 == null) || (v1_0.intValue() != v2_2)) {
            int v2_3 = this.a;
            if (v2_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            int v2_5 = v2_3.tvTabRight.getId();
            if ((v1_0 != null) && (v1_0.intValue() == v2_5)) {
                int v6_1 = p6.getId();
                com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1_2 = this.a;
                if (v1_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_2 = 0;
                }
                int v6_2;
                if (v6_1 != v1_2.tvTabRight.getId()) {
                    v6_2 = 0;
                } else {
                    v6_2 = 1;
                }
                com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                v1_6.tvTabRight.setSelected(v6_2);
                com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1_8 = this.a;
                if (v1_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_8 = 0;
                }
                v1_8.tvTabLeft.setSelected((v6_2 ^ 1));
                com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding v1_10 = this.a;
                if (v1_10 != null) {
                    v0_0 = v1_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.vp.setCurrentItem(v6_2, 1);
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.helper.ui.notificationAuto.NotificationUtil.INSTANCE.refreshNotificationReply(this);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWindowNotificationAnswerSchemeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ionAnswerSchemeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
