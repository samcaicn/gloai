package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingSelectInformationActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding a;

    static GptChattingSelectInformationActivity()
    {
        return;
    }

    public GptChattingSelectInformationActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity.M(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p0, String p1, boolean p2, android.view.View p3)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity.N(p0, p1, p2, p3);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity.O(p0, p1);
        return;
    }

    private static final void M(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void N(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p2, String p3, boolean p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$analysisType");
        com.yunke.helper.script.CoroutineScriptExecutor.a.e(new com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity$initView$2$1(p3, p4, 0), "获取分析内容");
        p2.finish();
        return;
    }

    private static final void O(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingSelectInformationActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        android.content.Intent v2_2 = new android.content.Intent();
        v2_2.setClass(p1, com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity);
        p1.startActivity(v2_2);
        p1.finish();
        return;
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
        com.yunke.helper.ui.wxWindows.chatGpt.p v1_0;
        com.yunke.helper.ui.wxWindows.chatGpt.p v1_10 = this.getIntent();
        com.yunke.helper.ui.wxWindows.chatGpt.o v2_0 = 0;
        com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding v3 = 0;
        if (v1_10 == null) {
            v1_0 = 0;
        } else {
            v1_0 = Boolean.valueOf(v1_10.getBooleanExtra("news", 0));
        }
        int v4_2;
        int v4_1 = this.getIntent();
        if (v4_1 == 0) {
            v4_2 = 0;
        } else {
            v4_2 = v4_1.getBooleanExtra("group", 0);
        }
        android.widget.ImageView v5_1 = this.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        Boolean v7_2;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, Boolean.TRUE)) {
            v7_2 = 8;
        } else {
            v7_2 = 0;
        }
        v5_1.ivNews.setVisibility(v7_2);
        android.widget.ImageView v5_3 = this.a;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, Boolean.FALSE)) {
            v2_0 = 8;
        }
        v5_3.ivHistory.setVisibility(v2_0);
        com.yunke.helper.ui.wxWindows.chatGpt.p v1_4 = this.a;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        v1_4.clClose.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.n(this));
        com.yunke.helper.ui.wxWindows.chatGpt.p v1_6 = this.a;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        v1_6.btn.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.o(this, v0_1, v4_2));
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
        if (v0_2 != null) {
            v3 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.clHistory.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.p(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…lectInformationActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
