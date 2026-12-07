package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingFirstUseAgreementActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityGptChattingFirstUseAgreementBinding a;

    static GptChattingFirstUseAgreementActivity()
    {
        return;
    }

    public GptChattingFirstUseAgreementActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity.P(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity.Q(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p0, String p1, Boolean p2, boolean p3, android.view.View p4)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity.O(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void M()
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity.N();
        return;
    }

    private static final void N()
    {
        com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.ui.chatting.ChattingUI");
        return;
    }

    private static final void O(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p1, String p2, Boolean p3, boolean p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$analysisType");
        p1.hideIM();
        com.yunke.common.net.d.witchNewWxz().c3().enqueue(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity$initView$1$1(p1, p2, p3, p4));
        return;
    }

    private static final void P(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_1 = com.yunke.common.net.d.b();
        String v0_1 = com.blankj.utilcode.util.h.l();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("AI数据保密承诺");
        com.yunke.common.module.web.WebActivity.O(p2, v3_1, v1_1.toString());
        return;
    }

    private static final void Q(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingFirstUseAgreementActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private final boolean R(android.view.View p6, int p7, int p8)
    {
        if (p6 != 0) {
            int v1_1 = new int[2];
            p6.getLocationOnScreen(v1_1);
            int v2 = v1_1[0];
            int v1_2 = v1_1[1];
            int v4_0 = (p6.getMeasuredWidth() + v2);
            int v6_1 = p6.getMeasuredHeight();
            if ((v1_2 > p8) || ((p8 > (v6_1 + v1_2)) || ((p7 < v2) || (p7 > v4_0)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public boolean dispatchTouchEvent(android.view.MotionEvent p5)
    {
        if ((p5) && (p5.getAction() == 1)) {
            android.os.Handler v0_7 = ((int) p5.getRawX());
            com.yunke.helper.ui.wxWindows.chatGpt.b v1_0 = ((int) p5.getRawY());
            long v2_0 = this.a;
            if (v2_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            if (!this.R(v2_0.clData, v0_7, v1_0)) {
                com.yunke.util.LogUtils.a.c("---2222222");
                new android.os.Handler().postDelayed(new com.yunke.helper.ui.wxWindows.chatGpt.b(), 300);
                this.finish();
            } else {
                com.yunke.util.LogUtils.a.c("---11111111");
            }
        }
        return super.dispatchTouchEvent(p5);
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1;
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.getIntent();
        if (v0_0 == null) {
            v0_1 = "18";
        } else {
            v0_1 = v0_0.getStringExtra("analysisType");
            if (v0_1 == null) {
            }
        }
        com.yunke.helper.ui.wxWindows.chatGpt.e v1_0;
        com.yunke.helper.ui.wxWindows.chatGpt.e v1_7 = this.getIntent();
        boolean v2 = 0;
        com.yunke.helper.ui.databinding.ActivityGptChattingFirstUseAgreementBinding v3 = 0;
        if (v1_7 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Boolean.valueOf(v1_7.getBooleanExtra("news", 0));
        }
        com.lihang.ShadowLayout v4_1 = this.getIntent();
        if (v4_1 != null) {
            v2 = v4_1.getBooleanExtra("group", 0);
        }
        com.lihang.ShadowLayout v4_2 = this.a;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.tvTitle.setText("欢迎使用AI助手");
        com.lihang.ShadowLayout v4_4 = this.a;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        com.lihang.ShadowLayout v4_5 = v4_4.tvAgreement;
        com.yunke.helper.ui.wxWindows.chatGpt.c v6_1 = com.blankj.utilcode.util.h.l();
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("《");
        v7_1.append(v6_1);
        v7_1.append("AI数据保密承诺》");
        v4_5.setText(v7_1.toString());
        com.lihang.ShadowLayout v4_6 = this.a;
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        v4_6.tvBtn.setText("领取AI助手");
        com.lihang.ShadowLayout v4_8 = this.a;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        com.blankj.utilcode.util.u.q(v4_8.btn, 3000, new com.yunke.helper.ui.wxWindows.chatGpt.c(this, v0_1, v1_0, v2));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvAgreement.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.d(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 != null) {
            v3 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.clClose.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.e(this));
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityGptChattingFirstUseAgreementBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…rstUseAgreementActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
