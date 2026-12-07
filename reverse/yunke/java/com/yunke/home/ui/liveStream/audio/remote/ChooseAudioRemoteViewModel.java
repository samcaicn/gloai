package com.yunke.home.ui.liveStream.audio.remote;
public final class ChooseAudioRemoteViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final kotlin.c e;

    public ChooseAudioRemoteViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = kotlin.d.a(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$playOnLine$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic boolean b(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.HomeRepository i()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void f()
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final void g(String p10, java.util.List p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "selectedList");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$getAudioListByGroupId$1(this, p10, p12, p11, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.d;
    }

    public final boolean j()
    {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.c;
    }
}
