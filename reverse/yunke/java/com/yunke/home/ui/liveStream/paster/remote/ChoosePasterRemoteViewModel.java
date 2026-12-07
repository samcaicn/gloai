package com.yunke.home.ui.liveStream.paster.remote;
public final class ChoosePasterRemoteViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public ChoosePasterRemoteViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel p0)
    {
        return p0.c();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository c()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public static synthetic void e(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel p0, int p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 20;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.d(p1, p2, p3);
        return;
    }

    public final void d(int p10, int p11, String p12)
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel$getRemoteVideoList$1(this, p10, p11, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.b;
    }
}
