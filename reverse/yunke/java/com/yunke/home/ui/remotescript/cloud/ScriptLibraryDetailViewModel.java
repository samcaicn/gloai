package com.yunke.home.ui.remotescript.cloud;
public final class ScriptLibraryDetailViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.LiveData g;

    public ScriptLibraryDetailViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_5;
        this.c = v0_5;
        androidx.lifecycle.MutableLiveData v0_7 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_7;
        this.e = v0_7;
        androidx.lifecycle.MutableLiveData v0_2 = new androidx.lifecycle.MutableLiveData();
        this.f = v0_2;
        this.g = v0_2;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel p0)
    {
        return p0.b;
    }

    public final void e()
    {
        this.f.setValue(0);
        return;
    }

    public final void f()
    {
        this.d.setValue(0);
        return;
    }

    public final void g(long p9)
    {
        this.f.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$deleteScript$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.g;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.c;
    }

    public final void k(long p9)
    {
        this.b.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$loadScriptDetail$1(this, p9, 0), 3, 0);
        return;
    }

    public final void l(com.yunke.home.model.response.ScriptLibrary p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "script");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "content");
        String v2 = kotlin.text.StringsKt__StringsKt.T0(p12).toString();
        String v3 = kotlin.text.StringsKt__StringsKt.T0(p13).toString();
        if (v2.length() != 0) {
            if (v3.length() != 0) {
                this.d.setValue(com.android.lib.base.data.a.a);
                kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel$saveScript$1(this, v2, v3, p11, 0), 3, 0);
                return;
            } else {
                this.d.setValue(new p.b(new IllegalArgumentException("剧本内容不能为空")));
                return;
            }
        } else {
            this.d.setValue(new p.b(new IllegalArgumentException("请输入剧本标题")));
            return;
        }
    }
}
