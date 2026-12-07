package com.yunke.home.ui.pasterbank.add.local;
public final class LocalPasterTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public LocalPasterTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel$voiceMaterialRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.PasterMaterialRepository a(com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel p0)
    {
        return p0.g();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel p0)
    {
        return p0.c;
    }

    public final void d(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "filePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel$deleteVideoMaterial$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final void f(long p9)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel$getVideoListByGroupId$1(this, p9, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.PasterMaterialRepository g()
    {
        return ((com.yunke.home.data.PasterMaterialRepository) this.a.getValue());
    }

    public final void h(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel$renameVideo$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void i(com.yunke.home.model.db.table.PasterMaterialEntity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "entity");
        return;
    }

    public final void j(long p8, int p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterTabViewModel$updateOrder$1(this, p8, p10, 0), 3, 0);
        return;
    }
}
