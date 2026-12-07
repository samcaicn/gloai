package com.yunke.home.ui.pasterbank.add.local;
public final class LocalPasterViewModel extends androidx.lifecycle.AndroidViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;

    public LocalPasterViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$pasterMaterialRepository$2.INSTANCE);
        super.b = kotlin.d.a(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$localTaskFileRepository$2.INSTANCE);
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new androidx.lifecycle.MutableLiveData();
        super.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0, java.util.List p1, Long p2)
    {
        p0.f(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.data.PasterMaterialRepository b(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0)
    {
        return p0.n();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0)
    {
        return p0.d;
    }

    public static synthetic void l(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 20;
        }
        p0.k(p1, p2);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p0, String p1, int p2, int p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 20;
        }
        p0.r(p1, p2, p3);
        return;
    }

    public final void f(java.util.List p7, Long p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$copyLocalFile$1(p7, p8, this, 0), 3, 0);
        return;
    }

    public final void g(long p9, Long p11, int p12, int p13)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$deleteVoice$1(p11, this, p9, p12, p13, 0), 2, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.e;
    }

    public final void i(long p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getLocalPasterList$1(this, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.c;
    }

    public final void k(int p9, int p10)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$getPasterGroupList$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.d;
    }

    public final com.yunke.home.data.PasterMaterialRepository n()
    {
        return ((com.yunke.home.data.PasterMaterialRepository) this.a.getValue());
    }

    public final void o(long p10, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$renameGroup$1(this, p12, p10, 0), 2, 0);
        return;
    }

    public final void p(long p10, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "name");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$renamePaster$1(this, p12, p10, 0), 2, 0);
        return;
    }

    public final void q(com.yunke.home.model.db.table.PasterMaterialGroupEntity p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "videoMaterialEntities");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final void r(String p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "name");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$searchPasterGroupList$1(this, p10, p12, p11, 0), 3, 0);
        return;
    }

    public final void t(com.yunke.home.model.db.table.PasterMaterialGroupEntity p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "videoMaterialEntities");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
