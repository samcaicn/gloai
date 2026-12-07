package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptWeChatChatHistoryActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityGptWechatChatHistoryBinding a;
    private com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter b;
    private String c;
    private com.lxj.xpopup.core.BasePopupView d;

    static GptWeChatChatHistoryActivity()
    {
        return;
    }

    public GptWeChatChatHistoryActivity()
    {
        this.c = "";
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityGptWechatChatHistoryBinding J(com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter K(com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView L(com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity p0)
    {
        return p0.d;
    }

    private final void M()
    {
        com.yunke.common.net.d.witchNewWxz().W1(new com.yunke.common.net.request.gptChatting.GptChatHistoryBody(this.c)).enqueue(new com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity$initList$1(this));
        return;
    }

    protected void initView()
    {
        androidx.recyclerview.widget.RecyclerView v0_1;
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getIntent();
        String v1 = 0;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getStringExtra("id");
        }
        String v2_0 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.c = v0_1;
        androidx.recyclerview.widget.RecyclerView v0_2 = this.getIntent();
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.getStringExtra("remark");
            if (v0_3 != null) {
                v2_0 = v0_3;
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_5 = v0_4.titleBar;
        androidx.recyclerview.widget.LinearLayoutManager v4_1 = new StringBuilder();
        v4_1.append("与");
        v4_1.append(v2_0);
        v4_1.append("的聊天记录");
        v0_5.Y(v4_1.toString());
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.titleBar.D(new com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity$initView$1(this));
        androidx.recyclerview.widget.LinearLayoutManager v4_2 = Boolean.FALSE;
        androidx.recyclerview.widget.RecyclerView v0_14 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v4_2).Z(1).S(v4_2).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在加载"));
        this.d = v0_14;
        if (v0_14 != null) {
            v0_14.P();
        }
        this.b = new com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter();
        androidx.recyclerview.widget.RecyclerView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_20 = v0_19.rv;
        String v2_7 = this.b;
        if (v2_7 != null) {
            v1 = v2_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_20.setAdapter(v1);
        this.M();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0 = this.d;
        if (v0 != null) {
            v0.t();
        }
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityGptWechatChatHistoryBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…ChatChatHistoryActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
