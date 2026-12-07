package com.yunke.home.ui.ttsbank.choose;
public final class TTSPackageChooseViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public TTSPackageChooseViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel p0)
    {
        return p0.d();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository d()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void e(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "ttsInfos");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSDetailList$1(p9, this, 0), 3, 0);
        return;
    }

    public final void f(java.util.List p11, int p12, int p13, String p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "selectInfoList");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.choose.TTSPackageChooseViewModel$getTTSPackageList$1(this, p12, p13, p14, p11, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.b;
    }
}
