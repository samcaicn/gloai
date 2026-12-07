package com.yunke.helper.ui.followersWork.viewmodel;
public final class TiktokFollowersVM extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final com.yunke.helper.utils.MutableLiveDataStatus c;
    private final com.yunke.helper.utils.MutableLiveDataStatus d;
    private int e;
    private int f;

    static TiktokFollowersVM()
    {
        return;
    }

    public TiktokFollowersVM()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.d = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.e = 1;
        this.f = 10;
        return;
    }

    public static synthetic void g(com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM p0, String p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = "";
        }
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.f(p1, p2, p3);
        return;
    }

    public final void a(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platform");
        com.yunke.common.net.d.witchNewWxz().i0(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("platform", p3))).enqueue(new com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM$getFollowersStats$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus b()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.a;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus e()
    {
        return this.c;
    }

    public final void f(String p5, int p6, boolean p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "platform");
        if (p7 == null) {
            this.e = (this.e + 1);
        } else {
            this.e = 1;
        }
        String v1_2 = this.e;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("-----loadTokerRecordData---platform");
        v2_1.append(p5);
        v2_1.append("--timeType");
        v2_1.append(p6);
        v2_1.append("---");
        v2_1.append(v1_2);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        com.yunke.common.net.d.witchNewWxz().u(kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("platform", p5), kotlin.TuplesKt.to("pageNum", Integer.valueOf(this.e)), kotlin.TuplesKt.to("pageSize", Integer.valueOf(this.f))}))).enqueue(new com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM$loadTokerRecordData$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.e;
    }

    public final int getPageSize()
    {
        return this.f;
    }

    public final void h(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platform");
        com.yunke.common.net.d.witchNewWxz().Q1(kotlin.collections.MapsKt.mapOf(kotlin.TuplesKt.to("platform", p3))).enqueue(new com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM$taskConfigInfo$1(this));
        return;
    }

    public final void i(com.yunke.repository.model.TiktokFollowersTaskModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        com.yunke.common.net.d.witchNewWxz().w0(p2).enqueue(new com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM$taskConfigUpdate$1(this));
        return;
    }

    public final void setPageNum(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.f = p1;
        return;
    }
}
