package com.yunke.home.ui.digitalperson;
public final class DigitalPersonViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.home.ui.digitalperson.DigitalPersonViewModel$Companion Companion;
    public final com.yunke.home.data.HBXDataRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public kotlinx.coroutines.u1 g;
    public kotlinx.coroutines.u1 h;
    public kotlinx.coroutines.u1 i;
    public int j;
    public boolean k;
    public long l;
    public final androidx.lifecycle.MutableLiveData m;
    public final androidx.lifecycle.MutableLiveData n;
    public final androidx.lifecycle.MutableLiveData o;
    public final androidx.lifecycle.MutableLiveData p;
    public boolean q;

    static DigitalPersonViewModel()
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel.Companion = new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$Companion(0);
        return;
    }

    public DigitalPersonViewModel()
    {
        this.a = new com.yunke.home.data.HBXDataRepository();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        this.f = new androidx.lifecycle.MutableLiveData(Boolean.FALSE);
        this.j = 1;
        this.m = new androidx.lifecycle.MutableLiveData();
        this.n = new com.android.lib.base.utils.common.SingleLiveData();
        this.o = new com.android.lib.base.utils.common.SingleLiveData();
        this.p = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static synthetic void K(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, com.yunke.home.model.response.HBScriptInfo p1, long p2, j4.l p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 10000;
        }
        p0.J(p1, p2, p4);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, com.yunke.home.model.response.HBScriptInfo p1, long p2, j4.q p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 10000;
        }
        p0.L(p1, p2, p4);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.R(p1);
        return;
    }

    public static synthetic void V(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, long p1, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 10000;
        }
        p0.U(p1);
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, java.util.List p1)
    {
        p0.t(p1);
        return;
    }

    public static final synthetic int b(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.data.HBXDataRepository c(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.n;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData h(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.p;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData i(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.m;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData j(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData k(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.o;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData l(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic boolean m(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, com.yunke.home.model.response.HBScriptInfo p1)
    {
        return p0.G(p1);
    }

    public static final synthetic boolean n(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0)
    {
        return p0.k;
    }

    public static final synthetic void o(com.yunke.home.ui.digitalperson.DigitalPersonViewModel p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    public final void A(int p9)
    {
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getPlayStreamUrl$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData B()
    {
        return this.b;
    }

    public final void C(Integer p2)
    {
        if (!this.k) {
            this.j = 1;
            this.I(1, p2);
            return;
        } else {
            return;
        }
    }

    public final androidx.lifecycle.LiveData D()
    {
        return this.o;
    }

    public final androidx.lifecycle.LiveData E()
    {
        return this.c;
    }

    public final void F(com.yunke.home.model.response.HBScriptInfo p8, j4.q p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scriptInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onProgress");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getStreamInfo$1(p8, this, p9, 0), 3, 0);
        return;
    }

    public final boolean G(com.yunke.home.model.response.HBScriptInfo p1)
    {
        return com.yunke.home.model.response.CarouselGenPolicy.INSTANCE.isCarouselEnabled(p1.getCarousel());
    }

    public final void H(Integer p3)
    {
        if ((!this.k) && (kotlin.jvm.internal.Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE))) {
            this.j = (this.j + 1);
            this.I(0, p3);
        }
        return;
    }

    public final void I(boolean p8, Integer p9)
    {
        this.k = 1;
        if (p8 != 0) {
            this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$loadScriptList$1(this, p9, 0), 3, 0);
        return;
    }

    public final void J(com.yunke.home.model.response.HBScriptInfo p10, long p11, j4.l p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "scriptInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onProgress");
        this.p();
        this.i = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorCarouselProgress$1(p11, this, p10, p13, 0), 3, 0);
        return;
    }

    public final void L(com.yunke.home.model.response.HBScriptInfo p10, long p11, j4.q p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "scriptInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onProgress");
        this.r();
        this.g = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$monitorMergeProgress$1(p11, this, p10, p13, 0), 3, 0);
        return;
    }

    public final void N(com.yunke.home.model.response.HBScriptInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scriptInfo");
        if ((!this.G(p8)) || (p8.getExternal_room_info().getRoom_id() != 0)) {
            this.r();
        } else {
            this.p();
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performCancelMergeOperation$1(this, p8, 0), 3, 0);
        return;
    }

    public final void O(com.yunke.home.model.response.HBScriptInfo p9, j4.p p10, j4.l p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "scriptInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onProgress");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onCarouselStarted");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performMergeOperation$2(this, p9, p11, p10, 0), 3, 0);
        return;
    }

    public final void P(com.yunke.home.model.response.HBScriptInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scriptInfo");
        this.r();
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performPushOperation$1(this, p8, 0), 3, 0);
        return;
    }

    public final void Q(com.yunke.home.model.response.HBScriptInfo p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "scriptInfo");
        this.r();
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$performStopOperation$1(this, p8, 0), 3, 0);
        return;
    }

    public final void R(boolean p10)
    {
        long v1 = android.os.SystemClock.elapsedRealtime();
        if ((p10) || (!com.yunke.home.model.response.DigitalPersonListPolicy.shouldThrottle$default(com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE, v1, this.l, 0, 4, 0))) {
            this.l = v1;
            this.s();
            return;
        } else {
            return;
        }
    }

    public final void T(boolean p1)
    {
        this.q = p1;
        if (!p1) {
            this.q();
        }
        return;
    }

    public final void U(long p9)
    {
        if (this.q) {
            int v0_2 = this.h;
            if ((v0_2 == 0) || (v0_2.isActive() != 1)) {
                this.h = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$startListPolling$1(p9, this, 0), 3, 0);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public void onCleared()
    {
        this.r();
        this.p();
        this.q();
        super.onCleared();
        return;
    }

    public final void p()
    {
        kotlinx.coroutines.u1 v0 = this.i;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.i = 0;
        return;
    }

    public final void q()
    {
        kotlinx.coroutines.u1 v0 = this.h;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.h = 0;
        return;
    }

    public final void r()
    {
        kotlinx.coroutines.u1 v0 = this.g;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.g = 0;
        return;
    }

    public final void s()
    {
        if (!this.k) {
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$doSilentRefresh$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void t(java.util.List p4)
    {
        if (!com.yunke.home.model.response.DigitalPersonListPolicy.INSTANCE.shouldPollWhileVisible(p4, this.q)) {
            this.q();
            return;
        } else {
            com.yunke.home.ui.digitalperson.DigitalPersonViewModel.V(this, 0, 1, 0);
            return;
        }
    }

    public final androidx.lifecycle.LiveData u()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData v()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData w()
    {
        return this.f;
    }

    public final void x(int p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$getLiveStreamUrl$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData y()
    {
        return this.n;
    }

    public final androidx.lifecycle.LiveData z()
    {
        return this.p;
    }
}
