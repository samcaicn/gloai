package com.yunke.home.ui.liveStream;
public class BaseLiveViewModel extends androidx.lifecycle.ViewModel {
    public com.yunke.api.live.model.LivePlatform a;
    public String b;
    public java.util.List c;
    public boolean d;
    public int e;
    public int f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;

    public BaseLiveViewModel()
    {
        this.a = com.yunke.api.live.model.LivePlatform.CUSTOM;
        this.e = 100;
        this.f = 50;
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.k();
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData a(com.yunke.home.ui.liveStream.BaseLiveViewModel p0)
    {
        return p0.g;
    }

    public final java.util.List b(boolean p1)
    {
        if (!p1) {
            if (!this.d) {
                java.util.List v0_3 = this.c;
                if (v0_3 == null) {
                    v0_3 = kotlin.collections.o.j();
                }
                return v0_3;
            } else {
                return kotlin.collections.o.j();
            }
        } else {
            if (!this.d) {
                return kotlin.collections.o.j();
            } else {
                java.util.List v0_2 = this.c;
                if (v0_2 == null) {
                    v0_2 = kotlin.collections.o.j();
                }
                return v0_2;
            }
        }
    }

    public final java.util.List c()
    {
        return this.c;
    }

    public final int d()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.g;
    }

    public com.yunke.api.live.model.LivePlatform f()
    {
        return this.a;
    }

    public final String g()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.h;
    }

    public final int i()
    {
        return this.f;
    }

    public final boolean j()
    {
        return this.d;
    }

    public final void k()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.BaseLiveViewModel$loadInteractiveStrategy$1(this, 0), 3, 0);
        return;
    }

    public final void l(com.yunke.home.model.vo.InteractiveStrategyVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "interactiveStrategyVO");
        this.g.setValue(p8);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.BaseLiveViewModel$saveInteractiveStrategy$1(p8, 0), 3, 0);
        return;
    }

    public void m(java.util.List p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "replayItems");
        this.c = p3;
        this.d = p4;
        String v0_3 = new StringBuilder();
        v0_3.append("保存已选择的回复：");
        v0_3.append(p3);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v0_3.toString(), v1_1);
        this.h.setValue(Integer.valueOf(p3.size()));
        return;
    }

    public final void n(java.util.List p1)
    {
        this.c = p1;
        return;
    }

    public final void o(int p1)
    {
        this.e = p1;
        return;
    }

    public void p(com.yunke.api.live.model.LivePlatform p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void q(boolean p1)
    {
        this.d = p1;
        return;
    }

    public final void r(String p1)
    {
        this.b = p1;
        return;
    }

    public final void s(int p1)
    {
        this.f = p1;
        return;
    }
}
