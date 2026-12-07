package com.yunke.home.ui.main.quick;
public final class QuickBroadcastingViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public kotlinx.coroutines.u1 e;
    public final kotlin.c f;

    public QuickBroadcastingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.f = kotlin.d.a(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$homeRepository$2.INSTANCE);
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0, java.util.List p1)
    {
        return p0.g(p1);
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0)
    {
        return p0.k();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.HomeRepository k()
    {
        return ((com.yunke.home.data.HomeRepository) this.f.getValue());
    }

    public final int g(java.util.List p4)
    {
        this = 0;
        if (p4 != null) {
            java.util.Iterator v4_1 = p4.iterator();
            while (v4_1.hasNext()) {
                boolean v0_0 = ((com.yunke.api.live.model.VideoInfo) v4_1.next());
                String v1_0 = v0_0.getRealSourceUrl();
                if (com.yunke.base.utils.u.a.a(v1_0)) {
                    v1_0 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v0_0.getRealSourceUrl());
                }
                if (w.b.a(new java.io.File(v1_0))) {
                    this++;
                }
            }
        }
        return this;
    }

    public final void h()
    {
        kotlinx.coroutines.u1 v0 = this.e;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.e = 0;
        return;
    }

    public final com.yunke.home.model.vo.PlatformVersionVo i()
    {
        return this.k().s();
    }

    public final com.yunke.home.model.vo.PlatformVersionVo j()
    {
        return this.k().t();
    }

    public final androidx.lifecycle.LiveData l()
    {
        return this.a;
    }

    public final void m()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivePlatformList$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.d;
    }

    public final void o()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivingTask$1(this, 0), 3, 0);
        return;
    }

    public void onCleared()
    {
        kotlinx.coroutines.u1 v0 = this.e;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        this.e = 0;
        super.onCleared();
        return;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData q()
    {
        return this.c;
    }

    public final void r(boolean p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getPreLiveTask$1(this, p7, 0), 3, 0);
        return;
    }

    public final Object s(kotlin.coroutines.c p1)
    {
        return this.k().P(p1);
    }

    public final void t(com.yunke.home.model.vo.PlatformVersionVo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "version");
        this.k().k0(p2);
        return;
    }

    public final void u(com.yunke.home.model.vo.PlatformVersionVo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "version");
        this.k().l0(p2);
        return;
    }

    public final void v()
    {
        kotlinx.coroutines.u1 v0_0 = this.e;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        kotlinx.coroutines.u1 v0_3 = new kotlin.jvm.internal.Ref$BooleanRef();
        v0_3.element = 1;
        this.e = kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$startGetLiveTaskTimer$1(this, v0_3, 0), 3, 0);
        return;
    }
}
