package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
public final class HBXGoodsChooseViewModel extends androidx.lifecycle.ViewModel {
    public static final com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel$Companion Companion;
    public final com.yunke.home.data.HBXDataRepository a;
    public int b;
    public boolean c;
    public int d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.LiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.LiveData h;

    static HBXGoodsChooseViewModel()
    {
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel.Companion = new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel$Companion(0);
        return;
    }

    public HBXGoodsChooseViewModel()
    {
        this.a = new com.yunke.home.data.HBXDataRepository();
        this.b = 1;
        androidx.lifecycle.MutableLiveData v0_6 = new androidx.lifecycle.MutableLiveData();
        this.e = v0_6;
        this.f = v0_6;
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData(Boolean.FALSE);
        this.g = v0_2;
        this.h = v0_2;
        return;
    }

    public static final synthetic int a(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic int b(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.data.HBXDataRepository c(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void g(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0, boolean p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void h(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel p0, int p1)
    {
        p0.b = p1;
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.h;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.f;
    }

    public final void k()
    {
        this.c = 1;
        if (this.b == 1) {
            this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel$load$1(this, 0), 3, 0);
        return;
    }

    public final void l()
    {
        if ((!this.c) && (kotlin.jvm.internal.Intrinsics.areEqual(this.g.getValue(), Boolean.TRUE))) {
            this.k();
        }
        return;
    }

    public final void m()
    {
        if (!this.c) {
            this.b = 1;
            this.d = 0;
            this.k();
            return;
        } else {
            return;
        }
    }
}
