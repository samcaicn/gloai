package com.yunke.helper.ui.wxWindows.chatGpt;
final class GptChattingResultWindowActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity a;

    GptChattingResultWindowActivity$initLiveData$3(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Integer p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("----subTypeLiveData--");
        v1_2.append(p4);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        if ((p4 != 0) && (p4.intValue() == 1)) {
            int v4_3 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.Q(this.a);
            if ((v4_3 == 0) || (!v4_3.isEmpty())) {
                int v4_4 = v4_3.iterator();
                while (v4_4.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.gpt.GptQuestionEntity) v4_4.next()).e(), "帮我分析这个客户的画像")) {
                        return;
                    }
                }
            }
            com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.Q(this.a).add(new com.yunke.common.net.entity.gpt.GptQuestionEntity("帮我分析这个客户的画像", 1));
            int v4_8 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingResultWindowActivity.O(this.a);
            if (v4_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mQuestionAdapter");
                v4_8 = 0;
            }
            v4_8.notifyDataSetChanged();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
