package com.yunke.helper.ui.tiktok.viewmodel;
public final class TokerRecordVM extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private int c;
    private int d;

    static TokerRecordVM()
    {
        return;
    }

    public TokerRecordVM()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.b(p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM p1, int p2, int p3, boolean p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 1;
        }
        if ((p5 & 2) != 0) {
            p3 = 1;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        p1.e(p2, p3, p4);
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus a()
    {
        return this.a;
    }

    public final void b(int p3)
    {
        com.yunke.common.net.d.witchNewWxz().g1(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("type", Integer.valueOf(p3)))).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM$getExecuteStats$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus d()
    {
        return this.b;
    }

    public final void e(int p4, int p5, boolean p6)
    {
        if (p6 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        kotlin.Pair v0_5 = this.c;
        String v1_2 = new StringBuilder();
        v1_2.append("-----loadTokerRecordData---type");
        v1_2.append(p4);
        v1_2.append("--timeType");
        v1_2.append(p5);
        v1_2.append("---");
        v1_2.append(v0_5);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.common.net.d.witchNewWxz().D1(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("type", Integer.valueOf(p4)), kotlin.TuplesKt.to("pageNum", Integer.valueOf(this.c)), kotlin.TuplesKt.to("pageSize", Integer.valueOf(this.d))}))).enqueue(new com.yunke.helper.ui.tiktok.viewmodel.TokerRecordVM$loadTokerRecordData$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void setPageNum(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
