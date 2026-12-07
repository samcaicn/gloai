package com.yunke.helper.ui.wxWindows.chatGpt;
public final class GptChattingResultWindowActivity$onItemChildClickListener$1 implements com.chad.library.adapter.base.listener.OnItemClickListener {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity a;

    GptChattingResultWindowActivity$onItemChildClickListener$1(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemClick(com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity v5_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(this.a);
        String v6_1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            v5_1 = 0;
        }
        if (((com.yunke.common.net.entity.gpt.GptChattingResultEntity) v5_1.getData().get(p7)).getQuestionType() == 1) {
            com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity v5_7 = this.a;
            android.content.Intent v1_2 = new android.content.Intent(this.a, com.yunke.helper.ui.wxWindows.chatGpt.GptWeChatChatHistoryActivity);
            com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity v2_1 = this.a;
            String v3_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(v2_1);
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
                v3_1 = 0;
            }
            v1_2.putExtra("id", ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) v3_1.getData().get(p7)).getYxzChatRecordId());
            String v7_4 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.P(v2_1);
            if (v7_4 != null) {
                v6_1 = v7_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mResultAdapter");
            }
            v1_2.putExtra("remark", ((com.yunke.common.net.entity.gpt.GptChattingResultEntity) v6_1.getData().get(0)).getThirdFriendNickName());
            v5_7.startActivity(v1_2);
        }
        return;
    }
}
