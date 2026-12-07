package com.yunke.home.ui.goods;
public final class GoodsViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.LiveData b;
    public final int c;
    public final com.yunke.home.data.HomeRepository d;

    public GoodsViewModel()
    {
        com.yunke.home.data.HomeRepository v0_1 = new androidx.lifecycle.MutableLiveData();
        this.a = v0_1;
        this.b = v0_1;
        this.c = 20;
        this.d = new com.yunke.home.data.HomeRepository();
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.goods.GoodsViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.goods.GoodsViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.goods.GoodsViewModel p0)
    {
        return p0.a;
    }

    public final void d(long p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.goods.GoodsViewModel$deleteById$1(this, p7, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.b;
    }

    public final void f(int p9)
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.goods.GoodsViewModel$loadPage$1(this, p9, 0), 3, 0);
        return;
    }
}
