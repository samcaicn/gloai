package com.yunke.helper.ui.materialHome.windowReply.viewModel;
public final class WindowNotificationAnswerSchemeViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private int a;
    private int b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;

    static WindowNotificationAnswerSchemeViewModel()
    {
        return;
    }

    public WindowNotificationAnswerSchemeViewModel()
    {
        this.a = 1;
        this.b = 10;
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.c;
    }

    public final void d(boolean p4)
    {
        if (p4 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        retrofit2.Call v4_4 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.common.net.request.SourcePagingBody v1_2 = new com.yunke.common.net.request.SourcePagingBody().pageNum(this.a).pageSize(this.b).source("4");
        Integer v2_5 = ((Integer) this.e.getValue());
        if (v2_5 == null) {
            v2_5 = Integer.valueOf(1);
        }
        v4_4.B1(v1_2.type(v2_5.intValue())).enqueue(new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$loadData$1(this));
        return;
    }

    public void extras(android.os.Bundle p4)
    {
        com.yunke.util.LogUtils v4_2;
        super.extras(p4);
        String v0_0 = this.e;
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = Integer.valueOf(p4.getInt("type", 1));
        }
        v0_0.setValue(v4_2);
        String v0_2 = this.e.getValue();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("---viewmodel---extras---");
        v1_1.append(v0_2);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        return;
    }

    public final void f(int p2)
    {
        com.yunke.common.net.entity.AutoReplyEntity v0_2 = ((com.yunke.common.net.entity.AutoReplyEntity) this.d.getValue());
        if (v0_2 != null) {
            v0_2.setStatus(p2);
        }
        return;
    }

    public final kotlinx.coroutines.flow.Flow g(String p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        return kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.callbackFlow(new com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel$updateStatusFlow$1(p3, p4, p5, 0)), kotlinx.coroutines.Dispatchers.getIO());
    }

    public final int getPageNum()
    {
        return this.a;
    }

    public final int getPageSize()
    {
        return this.b;
    }

    public final void setPageNum(int p1)
    {
        this.a = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.b = p1;
        return;
    }
}
