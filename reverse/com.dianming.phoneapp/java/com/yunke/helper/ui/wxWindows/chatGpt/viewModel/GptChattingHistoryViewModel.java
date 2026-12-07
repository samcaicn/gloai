package com.yunke.helper.ui.wxWindows.chatGpt.viewModel;
public final class GptChattingHistoryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private int b;
    private int c;

    static GptChattingHistoryViewModel()
    {
        return;
    }

    public GptChattingHistoryViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = 1;
        this.c = 10;
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.a(p1, p2);
        return;
    }

    public final void a(String p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wxid");
        if (p5 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 1;
        }
        com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel$getHistoryList$1 v5_5 = com.yunke.common.net.d.witchNewWxz();
        if (android.text.TextUtils.isEmpty(p4)) {
            p4 = 0;
        }
        v5_5.J2(new com.yunke.common.net.request.gptChatting.GptHistoryPageBody(p4, this.b, this.c)).enqueue(new com.yunke.helper.ui.wxWindows.chatGpt.viewModel.GptChattingHistoryViewModel$getHistoryList$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getHistoryLiveData()
    {
        return this.a;
    }

    public final int getPageNum()
    {
        return this.b;
    }

    public final int getPageSize()
    {
        return this.c;
    }

    public final void setPageNum(int p1)
    {
        this.b = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.c = p1;
        return;
    }
}
