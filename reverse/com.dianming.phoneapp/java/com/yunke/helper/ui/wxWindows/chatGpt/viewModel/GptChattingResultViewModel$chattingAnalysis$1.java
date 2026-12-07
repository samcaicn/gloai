package com.yunke.helper.ui.wxWindows.chatGpt.viewModel;
public final class GptChattingResultViewModel$chattingAnalysis$1 extends com.yunke.net.a {
    final synthetic com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody a;

    GptChattingResultViewModel$chattingAnalysis$1(com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStringDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---chattingAnalysis---onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public void b(com.yunke.entity.YunkeStringDataEntity p3)
    {
        String v3_2;
        if (p3 == null) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getData();
        }
        String v3_3 = com.yunke.util.GsonUtils.a.d(v3_2);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---chattingAnalysis---onSuccess--");
        v0_2.append(v3_3);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = com.yunke.util.GsonUtils.a.d(this.a);
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("---chattingAnalysis---onFailure--");
        v3_1.append(v2_3);
        com.yunke.util.j.d(v3_1.toString());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStringDataEntity) p1));
        return;
    }
}
