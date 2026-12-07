package com.yunke.helper.ui.wxWindows.chatGpt.viewModel;
public final class GptChattingResultViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.MutableLiveData c;
    private int d;
    private int e;

    static GptChattingResultViewModel()
    {
        return;
    }

    public GptChattingResultViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = 1;
        this.e = 10;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel p1, String p2, boolean p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.b(p2, p3, p4);
        return;
    }

    public final void a(com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        retrofit2.Call v0_5 = com.yunke.util.GsonUtils.a.d(p4);
        com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel$chattingAnalysis$1 v1_3 = new StringBuilder();
        v1_3.append("---chattingAnalysis---body--");
        v1_3.append(v0_5);
        com.yunke.util.j.d(v1_3.toString());
        com.yunke.common.net.d.witchNewWxz().B0(p4).enqueue(new com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel$chattingAnalysis$1(p4));
        return;
    }

    public final void b(String p4, boolean p5, boolean p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        if (p5 == null) {
            this.d = (this.d + 1);
        } else {
            this.d = 1;
        }
        com.yunke.common.net.d.witchNewWxz().G1(new com.yunke.common.net.request.gptChatting.GptPageBody(p4, this.d, this.e)).enqueue(new com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingResultViewModel$getResultList$1(this, p6));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus d()
    {
        return this.a;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData f()
    {
        return this.c;
    }

    public final int getPageNum()
    {
        return this.d;
    }

    public final int getPageSize()
    {
        return this.e;
    }

    public final void setPageNum(int p1)
    {
        this.d = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.e = p1;
        return;
    }
}
