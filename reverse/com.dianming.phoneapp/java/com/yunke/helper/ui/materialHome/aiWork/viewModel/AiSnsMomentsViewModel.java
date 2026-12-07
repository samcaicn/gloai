package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiSnsMomentsViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int l = 8;
    private final com.yunke.helper.utils.MutableLiveDataStatus a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private final androidx.lifecycle.MutableLiveData c;
    private final androidx.lifecycle.MutableLiveData d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;
    private int h;
    private int i;
    private int j;
    private int k;

    static AiSnsMomentsViewModel()
    {
        return;
    }

    public AiSnsMomentsViewModel()
    {
        this.a = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        Boolean v0_4 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_4;
        androidx.lifecycle.MutableLiveData v1_1 = new androidx.lifecycle.MutableLiveData();
        this.f = v1_1;
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = 1;
        this.j = 1;
        this.i = 10;
        this.k = 10;
        v0_4.setValue(Boolean.FALSE);
        v1_1.setValue(Boolean.valueOf((android.text.TextUtils.isEmpty(com.yunke.login.l0.C().getCompanyCode()) ^ 1)));
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.getHistoryList(p1);
        return;
    }

    private final void m(String p2)
    {
        com.yunke.common.net.d.witchNewWxz().s0(p2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getVideoStatsInfo$1(this));
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel p0, boolean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.n(p1, p2);
        return;
    }

    public static synthetic void r(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.q(p1);
        return;
    }

    public final void a()
    {
        com.yunke.common.net.d.witchNewWxz().b0(new com.yunke.common.net.request.AiCountTypeBody().setAnalysisType(3)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getAiCount$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.e;
    }

    public final void c()
    {
        if (!com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            com.yunke.common.net.d.F().a().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getAiQuota$2(this));
        } else {
            com.yunke.common.net.d.A().f("WXZ").enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getAiQuota$1(this));
        }
        com.yunke.common.net.d.witchNewWxz().L().enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getAiQuota$3(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.g;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.f;
    }

    public final int f()
    {
        return com.yunke.common.utils.b0.e("key_ai_sns_count", 50);
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.c;
    }

    public final void getHistoryList(boolean p3)
    {
        if (p3 == null) {
            this.h = (this.h + 1);
        } else {
            this.h = 1;
        }
        com.yunke.common.net.d.witchNewWxz().J(new com.yunke.common.net.request.PagingBody().pageSize(this.i).pageNum(this.h)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getHistoryList$1(this));
        return;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus getHistoryLiveData()
    {
        return this.a;
    }

    public final int getPageNum()
    {
        return this.h;
    }

    public final int getPageSize()
    {
        return this.i;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus i()
    {
        return this.b;
    }

    public final int j()
    {
        return this.j;
    }

    public final int k()
    {
        return this.k;
    }

    public final boolean l()
    {
        return com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
    }

    public final void n(boolean p2, int p3)
    {
        if (p2 == null) {
            this.j = (this.j + 1);
        } else {
            this.j = 1;
        }
        retrofit2.Call v2_1;
        if (p3 == 1) {
            v2_1 = "tiktok";
        } else {
            if (p3 == 2) {
                v2_1 = "xhs";
            } else {
                v2_1 = "wechat";
            }
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getWechatVideoCommentHistoryList$1 v3_2 = new java.util.LinkedHashMap();
        v3_2.put("platform", v2_1);
        v3_2.put("pageNum", Integer.valueOf(this.j));
        v3_2.put("pageSize", Integer.valueOf(this.k));
        com.yunke.common.net.d.witchNewWxz().Z2(v3_2).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$getWechatVideoCommentHistoryList$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData p()
    {
        return this.d;
    }

    public final void q(boolean p1)
    {
        String v1_1;
        if (p1 == null) {
            v1_1 = "wechat";
        } else {
            v1_1 = "tiktok";
        }
        this.m(v1_1);
        return;
    }

    public final void s()
    {
        this.m("xhs");
        return;
    }

    public final void setPageNum(int p1)
    {
        this.h = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.i = p1;
        return;
    }

    public final void t(int p1)
    {
        this.j = p1;
        return;
    }

    public final void u(int p1)
    {
        this.k = p1;
        return;
    }

    public final void v(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        new com.lxj.xpopup.XPopup$Builder(p4).r(new com.yunke.helper.dialog.AiPointReminderDialog(p4, p5).a0(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiSnsMomentsViewModel$showAiDialog$1(p5, p4, this))).P();
        return;
    }
}
