package com.yunke.home.ui.remotescript.cloud;
public final class ScriptCategoryManageViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.HomeRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.LiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.LiveData e;

    public ScriptCategoryManageViewModel()
    {
        this.a = new com.yunke.home.data.HomeRepository();
        androidx.lifecycle.MutableLiveData v0_3 = new androidx.lifecycle.MutableLiveData();
        this.b = v0_3;
        this.c = v0_3;
        androidx.lifecycle.MutableLiveData v0_5 = new androidx.lifecycle.MutableLiveData();
        this.d = v0_5;
        this.e = v0_5;
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p0)
    {
        return p0.d;
    }

    public static synthetic void j(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel p0, String p1, Integer p2, int p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.i(p1, p2, p3);
        return;
    }

    public final void d()
    {
        this.d.setValue(0);
        return;
    }

    public final void e(int p9)
    {
        this.d.setValue(com.android.lib.base.data.a.a);
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$deleteCategory$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.e;
    }

    public final void h()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$loadCategories$1(this, 0), 3, 0);
        return;
    }

    public final void i(String p10, Integer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        String v2 = kotlin.text.StringsKt__StringsKt.T0(p10).toString();
        if (v2.length() != 0) {
            this.d.setValue(com.android.lib.base.data.a.a);
            kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageViewModel$saveCategory$1(this, v2, p12, p11, 0), 3, 0);
            return;
        } else {
            this.d.setValue(new p.b(new IllegalArgumentException("请输入分类名称")));
            return;
        }
    }
}
