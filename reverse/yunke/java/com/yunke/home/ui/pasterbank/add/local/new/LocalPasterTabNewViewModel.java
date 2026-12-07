package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterTabNewViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public LocalPasterTabNewViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$pasterLayerConfigRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.PasterLayerConfigRepository a(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel p0)
    {
        return p0.g();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.PasterLayerConfigRepository g()
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository) this.a.getValue());
    }

    public final void d(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "configs");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$deleteMaterial$1(p11, this, p9, 0), 3, 0);
        return;
    }

    public final void e()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.c;
    }

    public final void i(long p9)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$getVideoListByGroupId$1(this, p9, 0), 3, 0);
        return;
    }

    public final void j(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel$renameVideo$1(this, p9, p11, 0), 3, 0);
        return;
    }
}
