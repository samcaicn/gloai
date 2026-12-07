package com.yunke.helper.ui.wxWindows.chatGpt;
public final class ChatGptShareActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.helper.ui.databinding.ActivityChatGptShareBinding a;

    static ChatGptShareActivity()
    {
        return;
    }

    public ChatGptShareActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.chatGpt.ChatGptShareActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxWindows.chatGpt.ChatGptShareActivity.K(p0, p1);
        return;
    }

    private static final void K(com.yunke.helper.ui.wxWindows.chatGpt.ChatGptShareActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvCancel.setOnClickListener(new com.yunke.helper.ui.wxWindows.chatGpt.a(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityChatGptShareBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…is@ChatGptShareActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
