package com.yunke.material;
public final class WindowQuickReplyActivity extends com.yunke.view.YunkeBaseActivity {
    private com.yunke.material.databinding.ActivityWindowQuickReplyBinding a;

    public WindowQuickReplyActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.material.WindowQuickReplyActivity p0, android.view.View p1)
    {
        com.yunke.material.WindowQuickReplyActivity.N(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.material.WindowQuickReplyActivity p0, android.view.View p1)
    {
        com.yunke.material.WindowQuickReplyActivity.O(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.ActivityWindowQuickReplyBinding L(com.yunke.material.WindowQuickReplyActivity p0)
    {
        return p0.a;
    }

    private final void M(java.util.List p3)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this);
        v0_1.setAdjustMode(1);
        v0_1.setAdapter(new com.yunke.material.WindowQuickReplyActivity$initIndicator$1(p3, this));
        net.lucode.hackware.magicindicator.MagicIndicator v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.magicIndicator.setNavigator(v0_1);
        return;
    }

    private static final void N(com.yunke.material.WindowQuickReplyActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void O(com.yunke.material.WindowQuickReplyActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_2 = p3.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        String v4_1;
        String v4_5 = v4_2.viewPager.getCurrentItem();
        if (v4_5 == null) {
            v4_1 = "1";
        } else {
            if (v4_5 == 1) {
                v4_1 = "2";
            } else {
                v4_1 = "4";
            }
        }
        android.content.Intent v0_2 = new android.content.Intent(p3, com.yunke.material.WindowQuickReplySearchActivity);
        v0_2.putExtra("type", v4_1);
        com.demon.core.DeMonActivityResult v1_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p3);
        if (v1_2 != null) {
            v1_2.c(v0_2, 0, new com.yunke.material.WindowQuickReplyActivity$initView$lambda$3$$inlined$forActivityResult$default$1(v4_1, p3));
            return;
        } else {
            return;
        }
    }

    private final void P(java.util.List p5)
    {
        com.yunke.material.WindowQuickReplyActivity$initViewPager$2 v0_0 = this.a;
        com.yunke.material.databinding.ActivityWindowQuickReplyBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.viewPager.setAdapter(new com.yunke.material.WindowQuickReplyActivity$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v5_1 = this.a;
        if (v5_1 != null) {
            v1 = v5_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.viewPager.registerOnPageChangeCallback(new com.yunke.material.WindowQuickReplyActivity$initViewPager$2(this));
        return;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = new java.util.ArrayList();
        if (com.yunke.login.l0.A().x()) {
            v0_1.add("企业素材");
            v0_1.add("部门素材");
        }
        if (!com.yunke.common.i.c().q()) {
            v0_1.add("个人素材");
        }
        if (!v0_1.isEmpty()) {
            this.P(v0_1);
            this.M(v0_1);
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
            com.yunke.material.j1 v1_4 = 0;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.ivBack.setOnClickListener(new com.yunke.material.i1(this));
            androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
            if (v0_4 != null) {
                v1_4 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_4.rlSearch.setOnClickListener(new com.yunke.material.j1(this));
            return;
        } else {
            this.finish();
            return;
        }
    }

    public void onBackPressed()
    {
        super.onBackPressed();
        this.overridePendingTransition(com.yunke.material.R$anim.activity_enter_right, com.yunke.material.R$anim.activity_exit_left);
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.common.utils.f.a();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityWindowQuickReplyBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…indowQuickReplyActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
