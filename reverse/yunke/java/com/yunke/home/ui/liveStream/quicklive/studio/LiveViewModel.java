package com.yunke.home.ui.liveStream.quicklive.studio;
public final class LiveViewModel extends com.yunke.home.ui.liveStream.BaseLiveViewModel {
    public final com.yunke.home.data.o i;
    public final com.yunke.home.data.l j;
    public final kotlin.c k;
    public final kotlin.c l;
    public com.yunke.api.studio.model.NewShopCarRuleVO m;
    public int n;
    public String o;
    public final com.android.lib.base.utils.common.SingleLiveData p;
    public int q;
    public com.yunke.api.live.model.LiveType r;
    public final androidx.lifecycle.MutableLiveData s;
    public final androidx.lifecycle.MutableLiveData t;
    public final com.android.lib.base.utils.common.SingleLiveData u;

    public LiveViewModel()
    {
        this.i = new com.yunke.home.data.o();
        this.j = new com.yunke.home.data.l();
        this.k = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$homeRepository$2.INSTANCE);
        this.l = kotlin.d.a(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$liveTaskRepository$2.INSTANCE);
        this.p = new com.android.lib.base.utils.common.SingleLiveData();
        this.q = 2;
        this.r = com.yunke.api.live.model.LiveType.LIVE_STUDIO;
        this.s = new com.android.lib.base.utils.common.SingleLiveData();
        this.t = new com.android.lib.base.utils.common.SingleLiveData();
        this.u = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData A(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.u;
    }

    private final com.yunke.home.data.HomeRepository I()
    {
        return ((com.yunke.home.data.HomeRepository) this.k.getValue());
    }

    private final com.yunke.home.data.LiveTaskRepository J()
    {
        return ((com.yunke.home.data.LiveTaskRepository) this.l.getValue());
    }

    public static final synthetic Object t(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0, long p1, com.yunke.api.live.model.LivePlatform p3, com.yunke.api.live.model.LiveType p4, int p5, int p6, String p7, String p8, String p9, String p10, String p11, com.yunke.api.live.model.RoomType p12, com.yunke.api.live.model.RatioType p13, kotlin.coroutines.c p14)
    {
        return p0.B(p1, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14);
    }

    public static final synthetic com.yunke.home.data.HomeRepository u(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.I();
    }

    public static final synthetic com.yunke.home.data.LiveTaskRepository v(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.J();
    }

    public static final synthetic com.yunke.api.live.model.LiveType w(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.r;
    }

    public static final synthetic com.yunke.home.data.l x(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData y(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.s;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData z(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel p0)
    {
        return p0.t;
    }

    public final Object B(long p35, com.yunke.api.live.model.LivePlatform p37, com.yunke.api.live.model.LiveType p38, int p39, int p40, String p41, String p42, String p43, String p44, String p45, com.yunke.api.live.model.RoomType p46, com.yunke.api.live.model.RatioType p47, kotlin.coroutines.c p48)
    {
        int v1_3;
        com.yunke.api.live.model.TaskInfo v8_0 = this.i.b(p35, p37, p38, this.n, p39, p40, p41, p42, p47);
        com.yunke.api.rpa.model.InteractionNewRule v12 = this.j.o(this.c(), this.j(), p46);
        String v11_1 = this.g();
        int v1_2 = this.m;
        if (v1_2 != 0) {
            String v2_1 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            v1_3 = v2_1.c(v1_2);
        } else {
            v1_3 = 0;
        }
        String v2_7;
        com.yunke.api.rpa.model.ShopCarRule v13 = v1_3;
        int v1_4 = this.q;
        String v2_4 = com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$a.a[p37.ordinal()];
        if (v2_4 == 1) {
            v2_7 = this.I().s().getPackageName();
        } else {
            if (v2_4 == 2) {
                v2_7 = this.I().t().getPackageName();
            } else {
                v2_7 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p37);
            }
        }
        return new com.yunke.api.live.model.LiveInfo(v8_0, 0, 0, v11_1, v12, v13, 0, 0, this.d(), this.i(), 0, 0, 0, v1_4, v2_7, p43, p44, p45, p46, 0, 0, 0, 0, 0, 16260290, 0);
    }

    public final androidx.lifecycle.LiveData C()
    {
        return this.s;
    }

    public final androidx.lifecycle.LiveData D()
    {
        return this.t;
    }

    public final int E()
    {
        return this.n;
    }

    public final String F()
    {
        return this.o;
    }

    public final androidx.lifecycle.LiveData G()
    {
        return this.p;
    }

    public final int H()
    {
        return this.q;
    }

    public final com.yunke.api.studio.model.NewShopCarRuleVO K()
    {
        return this.m;
    }

    public final androidx.lifecycle.LiveData L()
    {
        return this.u;
    }

    public final void M()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$restoreLiveState$1(0), 3, 0);
        return;
    }

    public final void N(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "replayItems");
        this.n(p2);
        this.q(p3);
        return;
    }

    public final void O(String p1, int p2)
    {
        this.o = p1;
        if (p1 != null) {
            if (p2 > 0) {
                this.n = p2;
            }
        } else {
            this.n = p2;
        }
        this.p.setValue(Integer.valueOf(this.n));
        return;
    }

    public final void P(int p1)
    {
        this.n = p1;
        return;
    }

    public final void Q(int p1)
    {
        this.q = p1;
        return;
    }

    public final void R(com.yunke.api.studio.model.NewShopCarRuleVO p1)
    {
        this.m = p1;
        return;
    }

    public final void S(com.yunke.api.live.model.LiveInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "liveInfo");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$startLive$1(p8, this, 0), 3, 0);
        return;
    }

    public final void T(String p17, String p18, String p19, String p20, String p21, java.util.List p22, com.yunke.home.model.response.DigitalStreamInfoData p23, String p24, com.yunke.api.live.model.RoomType p25, com.yunke.api.live.model.RatioType p26, int p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "ratioType");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalImmediateTask2Server$1(this, p27, p28, p20, p21, p17, p18, p19, p25, p26, p22, p24, p23, 0), 3, 0);
        return;
    }

    public final void U(String p19, String p20, String p21, String p22, String p23, long p24, java.util.List p26, com.yunke.home.model.response.DigitalStreamInfoData p27, String p28, com.yunke.api.live.model.RoomType p29, com.yunke.api.live.model.RatioType p30, int p31, int p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "roomType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "ratioType");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel$submitLocalTimerTask2Server$1(this, p24, p31, p32, p22, p23, p19, p20, p21, p29, p30, p26, p28, p27, 0), 3, 0);
        return;
    }
}
