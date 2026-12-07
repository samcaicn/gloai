package com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider;
public final class GptChattingResultProvider$addCardItemViewToLayout$1 implements com.yunke.helper.ui.wxWindows.chatGpt.view.ChatGptCardItemView$OnCardItemClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingResultProvider a;

    GptChattingResultProvider$addCardItemViewToLayout$1(com.yunke.helper.ui.wxWindows.chatGpt.adapter.provider.GptChattingResultProvider p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p3, String p4)
    {
        int v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "content");
        int v0_2 = this.a.getContext();
        if (!(v0_2 instanceof com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity)) {
            v0_3 = 0;
        } else {
            v0_3 = ((com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity) v0_2);
        }
        if (v0_3 != 0) {
            v0_3.a0(p3, p4);
        }
        return;
    }
}
