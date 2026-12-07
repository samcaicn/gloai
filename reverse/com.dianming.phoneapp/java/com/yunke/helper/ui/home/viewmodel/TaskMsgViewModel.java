package com.yunke.helper.ui.home.viewmodel;
public final class TaskMsgViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private String a;
    private int b;
    private int c;
    private final com.yunke.helper.utils.MutableLiveDataStatus d;

    static TaskMsgViewModel()
    {
        return;
    }

    public TaskMsgViewModel()
    {
        this.a = "";
        this.b = 1;
        this.c = 10;
        this.d = new com.yunke.helper.utils.MutableLiveDataStatus();
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.b(p1);
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus a()
    {
        return this.d;
    }

    public final void b(boolean p3)
    {
        if (p3 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 1;
        }
        this.d.setStart();
        com.yunke.common.net.d.witchNewWxz().o1(new com.yunke.common.net.request.TaskSystemMsgBody().setType(1).setPageNum(this.b).setPageSize(this.c)).enqueue(new com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel$loadTaskMsgData$1(this));
        return;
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
