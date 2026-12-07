package com.yunke.aioutbound.view.browser;
public final class BrowserViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public kotlinx.coroutines.Job a;
    public boolean b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final StringBuilder k;
    public final x00 l;

    public BrowserViewModel()
    {
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.k = new StringBuilder();
        this.l = new x00(this);
        return;
    }

    public final void b(String p9)
    {
        p9.getClass();
        if (!kotlin.text.StringsKt.Y(p9, "http")) {
            p9 = "https://".concat(p9);
        }
        android.util.Log.d(this.getTAG(), "navigateTo: ".concat(p9));
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new b10(this, p9, 0), 3, 0);
        return;
    }

    public final void c(String p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new c10(p7, 0), 3, 0);
        return;
    }

    public final void d(boolean p8)
    {
        if (p8 != this.b) {
            this.b = p8;
            if (p8 == null) {
                this.e();
                return;
            } else {
                this.e();
                android.util.Log.d(this.getTAG(), "startAutoRefresh: 200ms interval");
                this.a = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new i10(this, 0), 3, 0);
                return;
            }
        } else {
            return;
        }
    }

    public final void e()
    {
        String v0_0 = this.a;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.a = 0;
        android.util.Log.d(this.getTAG(), "stopAutoRefresh");
        return;
    }

    public final void onCleared()
    {
        this.e();
        x00 v0 = this.l;
        v0.getClass();
        c00.d.remove(v0);
        super.onCleared();
        return;
    }
}
