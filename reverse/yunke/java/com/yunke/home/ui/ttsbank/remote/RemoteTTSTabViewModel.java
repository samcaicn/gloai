package com.yunke.home.ui.ttsbank.remote;
public final class RemoteTTSTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public RemoteTTSTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel p0)
    {
        return p0.c();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository c()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void d(int p10, int p11, String p12)
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.remote.RemoteTTSTabViewModel$getTTSPackageList$1(this, p10, p11, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.b;
    }
}
