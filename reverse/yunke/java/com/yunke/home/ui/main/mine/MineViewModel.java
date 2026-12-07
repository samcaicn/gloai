package com.yunke.home.ui.main.mine;
public final class MineViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final kotlin.c d;
    public final kotlin.c e;

    public MineViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = kotlin.d.a(com.yunke.home.ui.main.mine.MineViewModel$homeRepository$2.INSTANCE);
        this.e = kotlin.d.a(com.yunke.home.ui.main.mine.MineViewModel$newAiRepository$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.main.mine.MineViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic com.yunke.home.data.NewAiRepository b(com.yunke.home.ui.main.mine.MineViewModel p0)
    {
        return p0.k();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.main.mine.MineViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.main.mine.MineViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic boolean e(com.yunke.home.ui.main.mine.MineViewModel p0, com.yunke.home.model.vo.PostInsertNumber p1)
    {
        return p0.n(p1);
    }

    private final com.yunke.home.data.HomeRepository j()
    {
        return ((com.yunke.home.data.HomeRepository) this.d.getValue());
    }

    private final com.yunke.home.data.NewAiRepository k()
    {
        return ((com.yunke.home.data.NewAiRepository) this.e.getValue());
    }

    public final void f()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineViewModel$getBindRobot$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.c;
    }

    public final void h()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineViewModel$getHBXBindInfo$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.b;
    }

    public final void l()
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineViewModel$getUserInfo$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.a;
    }

    public final boolean n(com.yunke.home.model.vo.PostInsertNumber p1)
    {
        if (p1.getRobotType() != 6) {
            return 0;
        } else {
            return 1;
        }
    }

    public final Object o(String p1, kotlin.coroutines.c p2)
    {
        kotlin.l v0_2 = this.j().l(p1, p2);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }

    public final Object p(kotlin.coroutines.c p1)
    {
        kotlin.l v0_2 = this.j().t0(p1);
        if (v0_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v0_2;
        }
    }
}
