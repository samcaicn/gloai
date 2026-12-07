package com.yunke.home.ui.goods.add;
public final class AddGoodsViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;

    public AddGoodsViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        this.c = v0_3;
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_5;
        this.e = v0_5;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.goods.add.AddGoodsViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.goods.add.AddGoodsViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.goods.add.AddGoodsViewModel p0)
    {
        return p0.b;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final void f(long p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.goods.add.AddGoodsViewModel$loadDetail$1(this, p9, 0), 3, 0);
        return;
    }

    public final void g(com.yunke.home.model.request.GoodsInsertRequest p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "request");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.goods.add.AddGoodsViewModel$submit$1(p9, this, 0), 3, 0);
        return;
    }
}
