package com.yunke.home.ui.remotescript.detail;
public final class LiveScriptDetailViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.StudioRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;

    public LiveScriptDetailViewModel()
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

    public static final synthetic com.yunke.home.data.StudioRepository a(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel p0)
    {
        return p0.b;
    }

    public final void d(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "roomId");
        this.d.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$deleteScript$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.c;
    }

    public final void g(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "roomId");
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.detail.LiveScriptDetailViewModel$loadScriptDetail$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
