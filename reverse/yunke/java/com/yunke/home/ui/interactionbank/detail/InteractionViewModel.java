package com.yunke.home.ui.interactionbank.detail;
public final class InteractionViewModel extends androidx.lifecycle.AndroidViewModel {
    public final int a;
    public final com.yunke.home.data.InteractionMaterialRepository b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public InteractionViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = 20;
        super.b = new com.yunke.home.data.InteractionMaterialRepository();
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionMaterialRepository a(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic int b(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.interactionbank.detail.InteractionViewModel p0)
    {
        return p0.d;
    }

    public final void d(com.yunke.home.model.db.table.InteractionMaterialEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "interactionMaterialEntity");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$delete$1(this, p8, 0), 3, 0);
        return;
    }

    public final Object e(int p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getGroupNameById$2(this, p4, 0), p5);
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.d;
    }

    public final void g(int p11, String p12, int p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "typeName");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$getInteractionDetailList$1(this, p11, p13, p14, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.c;
    }

    public final void i(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$rename$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void j(com.yunke.home.model.db.table.InteractionMaterialEntity p8, com.yunke.home.model.db.table.InteractionMaterialEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item2");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.detail.InteractionViewModel$switchOrder$1(this, p8, p9, 0), 3, 0);
        return;
    }
}
