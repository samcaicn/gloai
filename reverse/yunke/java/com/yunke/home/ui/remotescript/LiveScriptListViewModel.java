package com.yunke.home.ui.remotescript;
public final class LiveScriptListViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.StudioRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;

    public LiveScriptListViewModel()
    {
        this.a = new com.yunke.home.data.StudioRepository();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        this.c = v0_3;
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_5;
        this.e = v0_5;
        return;
    }

    public static final synthetic com.yunke.home.data.StudioRepository a(com.yunke.home.ui.remotescript.LiveScriptListViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.remotescript.LiveScriptListViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.remotescript.LiveScriptListViewModel p0)
    {
        return p0.b;
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.c;
    }

    public final void e(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "roomId");
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.LiveScriptListViewModel$loadScriptList$1(this, p9, 0), 3, 0);
        return;
    }
}
