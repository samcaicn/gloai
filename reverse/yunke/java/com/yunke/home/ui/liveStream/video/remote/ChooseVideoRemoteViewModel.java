package com.yunke.home.ui.liveStream.video.remote;
public final class ChooseVideoRemoteViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public ChooseVideoRemoteViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel p0)
    {
        return p0.f();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository f()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void d()
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final void h(String p9, java.util.List p10, int p11, com.yunke.api.live.model.LivePlatform p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "selectedList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "livePlatform");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel$getVideoListByGroupId$1(this, p9, p11, p10, 0), 3, 0);
        return;
    }
}
