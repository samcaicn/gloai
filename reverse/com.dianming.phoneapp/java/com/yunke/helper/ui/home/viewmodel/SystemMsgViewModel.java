package com.yunke.helper.ui.home.viewmodel;
public final class SystemMsgViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private int a;
    private int b;
    private final com.yunke.helper.utils.MutableLiveDataStatus c;

    static SystemMsgViewModel()
    {
        return;
    }

    public SystemMsgViewModel()
    {
        this.a = 1;
        this.b = 10;
        this.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.b(p1);
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus a()
    {
        return this.c;
    }

    public final void b(boolean p3)
    {
        if (p3 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        this.c.setStart();
        com.yunke.common.net.d.witchNewWxz().o1(new com.yunke.common.net.request.TaskSystemMsgBody().setType(2).setPageNum(this.a).setPageSize(this.b)).enqueue(new com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel$loadSysMsgData$1(this));
        return;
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
