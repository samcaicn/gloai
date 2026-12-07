package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel extends androidx.lifecycle.ViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private final kotlin.Lazy c;

    static MainViewModel()
    {
        return;
    }

    public MainViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = kotlin.LazyKt.lazy(com.yunke.helper.ui.home.viewmodel.MainViewModel$registWechatState$2.a);
        return;
    }

    private final void A()
    {
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("2")).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getWwWindowShowLatestTask$1());
        return;
    }

    private final void B(String p5)
    {
        com.yunke.helper.ui.home.viewmodel.MainViewModel$getWxOpenId$1 v0_3 = com.yunke.common.i.d().getUserId();
        String v2_2 = new StringBuilder();
        v2_2.append("userId: ");
        v2_2.append(v0_3);
        v2_2.append("--appid:");
        v2_2.append(p5);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if ((!android.text.TextUtils.isEmpty(p5)) && (!android.text.TextUtils.isEmpty(v0_3))) {
            com.yunke.common.net.d.F().m(new com.yunke.common.net.request.ObtainCashBody().appId(p5)).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getWxOpenId$1());
        }
        return;
    }

    private final void C()
    {
        com.yunke.common.net.d.with().P(new com.yunke.common.net.request.RequestLastestTaskBody().taskTypeQ("1")).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getWxWindowShowLatestTask$1());
        return;
    }

    private final void D()
    {
        retrofit2.Call v0_2 = com.yunke.common.utils.b0.h("key_appid", "");
        if (android.text.TextUtils.isEmpty(v0_2)) {
            com.yunke.common.net.d.with().s1().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$initWxId$1(this));
            return;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "idStr");
            this.H(v0_2);
            return;
        }
    }

    private final void H(String p4)
    {
        try {
            String v4_1 = com.yunke.helper.vip.a.a(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "temp1");
            int v0_0 = new String[0];
            String v4_3 = ((String[]) new kotlin.text.Regex("x-").split(v4_1, 0).toArray(v0_0));
        } catch (Exception) {
            this.w().setValue(Boolean.TRUE);
            return;
        }
        if (v4_3.length != 4) {
            this.w().setValue(Boolean.TRUE);
            return;
        } else {
            com.yunke.helper.vip.c.c = com.yunke.helper.vip.a.a(v4_3[0]);
            com.yunke.helper.vip.c.b = com.yunke.helper.vip.a.a(v4_3[1]);
            com.yunke.helper.vip.c.d = com.yunke.helper.vip.a.a(v4_3[2]);
            com.yunke.helper.vip.c.e = com.yunke.helper.vip.a.a(v4_3[3]);
            this.w().setValue(Boolean.TRUE);
            return;
        }
    }

    public static final synthetic void a(com.yunke.helper.ui.home.viewmodel.MainViewModel p0)
    {
        p0.e();
        return;
    }

    public static final synthetic void b(com.yunke.helper.ui.home.viewmodel.MainViewModel p0)
    {
        p0.f();
        return;
    }

    public static final synthetic void c(com.yunke.helper.ui.home.viewmodel.MainViewModel p0, int p1, String p2)
    {
        p0.i(p1, p2);
        return;
    }

    public static final synthetic void d(com.yunke.helper.ui.home.viewmodel.MainViewModel p0, String p1)
    {
        p0.H(p1);
        return;
    }

    private final void e()
    {
        com.yunke.common.utils.b0.s("KEY_NEW_FUNCTION_SETTING", "");
        com.yunke.helper.utils.j.a();
        return;
    }

    private final void f()
    {
        com.yunke.common.net.d.with().a1().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchFallbackMenu$1(this));
        return;
    }

    private final void g(int p3)
    {
        com.yunke.common.net.d.witchNewWxz().a0(new com.yunke.common.net.request.TypeIntBody().setType(p3)).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchNewMenu$1(this));
        return;
    }

    private final void h()
    {
        com.yunke.common.net.d.with().r(1).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchOldMenu$1(this));
        return;
    }

    private final void i(int p2, String p3)
    {
        com.yunke.common.net.d.with().n0(p2).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchOldWindowFunctionList$1(p3));
        return;
    }

    private final void j()
    {
        com.yunke.common.net.d.witchNewWxz().w2().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchVoiceKeywords$1());
        return;
    }

    private final void k(int p6, String p7, String p8)
    {
        com.yunke.common.net.d.witchNewWxz().M0(new com.yunke.common.net.request.FunctionListBody(p6, 1, 100, 0)).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$fetchWindowFunctionList$1(p6, p7, p8, this));
        return;
    }

    private final void l()
    {
        this.k(2, "key_new_window_main_menu", "key_windown_main_menu");
        this.k(3, "key_new_window_chat_menu", "key_windown_chat_menu");
        this.k(4, "key_new_window_group_chat_menu", "key_windown_chat_menu");
        this.k(7, "key_new_window_chat_menu_qiwei", "");
        this.k(8, "key_new_window_group_chat_menu_qiwei", "");
        this.k(9, "key_new_window_chat_menu_douyin", "");
        this.k(10, "key_new_window_chat_menu_xhs", "");
        return;
    }

    private final void x()
    {
        com.yunke.common.net.d.with().w0().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getShareUrl$1());
        return;
    }

    private final void y()
    {
        com.yunke.common.net.d.with().k0(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getUiShowLatestTask$1());
        return;
    }

    public final void E(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        com.yunke.helper.a0 v0_3 = com.yunke.common.i.c().o();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getInterface().wxid");
        this.B(v0_3);
        if (!com.yunke.helper.util.g.a) {
            com.yunke.helper.a0.n().s(p3);
        }
        return;
    }

    public final void F()
    {
        this.D();
        this.x();
        return;
    }

    public final void G(android.content.Context p2)
    {
        int v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if (!com.yunke.helper.utils.k.d(p2)) {
            v2_2 = 2;
        } else {
            v2_2 = 1;
        }
        com.yunke.common.utils.b0.q("key_work_phone_install", v2_2);
        return;
    }

    public final androidx.lifecycle.MutableLiveData m()
    {
        return this.b;
    }

    public final void n()
    {
        retrofit2.Call v0_0 = System.currentTimeMillis();
        String v2_0 = com.yunke.helper.UiApp.lastApkConfigRequestTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "lastApkConfigRequestTime");
        if ((v0_0 - v2_0.longValue()) >= 120000) {
            com.yunke.helper.UiApp.lastApkConfigRequestTime = Long.valueOf(v0_0);
            if ((!com.yunke.helper.script.Script.a.o()) && (com.yunke.helper.task.TaskId.get().mCurrentId <= 0)) {
                retrofit2.Call v0_6 = com.yunke.common.net.d.witchNewWxz();
                com.yunke.helper.ui.home.viewmodel.MainViewModel$getAppApkConfig$2 v1_1 = new com.yunke.common.module.AppApkConfigPostModel(0, 0, 3, 0);
                String v2_2 = com.blankj.utilcode.util.h.n();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getAppPackageName()");
                v1_1.h(v2_2);
                v1_1.g(String.valueOf(com.blankj.utilcode.util.h.E()));
                v0_6.T2(v1_1).enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getAppApkConfig$2(this));
            }
            return;
        } else {
            com.yunke.util.j.a("", "时间不够2分钟");
            return;
        }
    }

    public final void o()
    {
        com.yunke.common.net.d.witchNewWxz().K().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getChannelConfigInfo$1());
        return;
    }

    public final void p()
    {
        com.yunke.common.net.d.witchNewWxz().q2().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getChooseRobot$1());
        return;
    }

    public final void q()
    {
        com.yunke.util.LogUtils.a.c("-------首页任务===");
        this.y();
        return;
    }

    public final void r()
    {
        this.g(1);
        this.j();
        this.l();
        return;
    }

    public final void s()
    {
        this.h();
        this.g(1);
        this.j();
        this.l();
        return;
    }

    public final androidx.lifecycle.MutableLiveData t()
    {
        return this.a;
    }

    public final com.yunke.repository.db.table.FunctionalFrequencyModel u(com.yunke.common.net.entity.FunctionOprateLimitEntity p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "model");
        return new com.yunke.repository.db.table.FunctionalFrequencyModel(com.yunke.repository.entity.FunctionalFrequencyType.WXZ_FUNCTIONAL.name(), 1, p26.getAddFriendActiveCountPerDay(), p26.getAddFriendActiveCountPerTime(), 60, 0, 0, 1, p26.getAddFriendPassiveCountPerDay(), 1, 1000, p26.getBatchSendMsgCountPerHourMax(), p26.getBatchSendMsgDurationMin(), p26.getBatchSendMsgDurationMax(), p26.getBatchSendMsgDurationMin(), p26.getBatchSendMsgDurationMax(), 100, p26.getAssFriendNum(), 0, 0, 300, 786432, 0);
    }

    public final void v()
    {
        com.yunke.common.net.d.witchNewWxz().w().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getQuickMsgConfigSetting$1());
        return;
    }

    public final androidx.lifecycle.MutableLiveData w()
    {
        return ((androidx.lifecycle.MutableLiveData) this.c.getValue());
    }

    public final void z()
    {
        com.yunke.common.net.d.with().M0().enqueue(new com.yunke.helper.ui.home.viewmodel.MainViewModel$getUserInfo$1());
        return;
    }
}
