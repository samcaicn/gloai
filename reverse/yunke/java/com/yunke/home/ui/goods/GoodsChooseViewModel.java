package com.yunke.home.ui.goods;
public final class GoodsChooseViewModel extends androidx.lifecycle.ViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.LiveData b;
    public final com.yunke.home.data.HomeRepository c;
    public final int d;

    public GoodsChooseViewModel()
    {
        int v0_1 = new androidx.lifecycle.MutableLiveData();
        this.a = v0_1;
        this.b = v0_1;
        this.c = new com.yunke.home.data.HomeRepository();
        this.d = 20;
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.goods.GoodsChooseViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.data.HomeRepository b(com.yunke.home.ui.goods.GoodsChooseViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.goods.GoodsChooseViewModel p0)
    {
        return p0.a;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }

    public final void e(int p9)
    {
        this.a.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.goods.GoodsChooseViewModel$loadPage$1(this, p9, 0), 3, 0);
        return;
    }
}
