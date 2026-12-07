package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptWeChatChatHistoryActivity$initList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity a;

    GptWeChatChatHistoryActivity$initList$1(com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p1)
    {
        super.onError(p1);
        com.lxj.xpopup.core.BasePopupView v1_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.L(this.a);
        if (v1_2 != null) {
            v1_2.t();
        }
        return;
    }

    public void b(com.yunke.entity.YunkeDataListEntity p4)
    {
        int v0_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.L(this.a);
        if (v0_2 != 0) {
            v0_2.t();
        }
        if ((p4 != null) && (p4.getData() != null)) {
            int v0_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.K(this.a);
            com.yunke.helper.ui.wxWindows.chatGpt.adapter.ChatGptWeChatChattingAdapter v2 = 0;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_1 = 0;
            }
            v0_1.setNewInstance(p4.getData());
            androidx.recyclerview.widget.LinearLayoutManager v4_3 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.J(this.a);
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            androidx.recyclerview.widget.LinearLayoutManager v4_6 = v4_3.rv.getLayoutManager();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_6, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            androidx.recyclerview.widget.LinearLayoutManager v4_7 = ((androidx.recyclerview.widget.LinearLayoutManager) v4_6);
            int v0_5 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.K(this.a);
            if (v0_5 != 0) {
                v2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_7.scrollToPositionWithOffset((v2.getData().size() - 1), 0);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.lxj.xpopup.core.BasePopupView v2_2 = com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity.L(this.a);
        if (v2_2 != null) {
            v2_2.t();
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
