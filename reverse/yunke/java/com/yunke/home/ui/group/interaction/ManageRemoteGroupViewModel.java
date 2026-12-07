package com.yunke.home.ui.group.interaction;
public final class ManageRemoteGroupViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final com.yunke.home.data.InteractionMaterialRepository b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;

    public ManageRemoteGroupViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$interactionRepository$2.INSTANCE);
        this.b = new com.yunke.home.data.InteractionMaterialRepository();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionRepository a(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0)
    {
        return p0.m();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0)
    {
        return p0.c;
    }

    public static synthetic void f(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.e(p1, p2);
        return;
    }

    public static synthetic void l(com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 30;
        }
        p0.k(p1, p2);
        return;
    }

    public final void e(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupName");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$addGroup$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final void g(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupId");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$deleteGroup$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.d;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.c;
    }

    public final void k(int p9, int p10)
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.group.interaction.ManageRemoteGroupViewModel$getGroupList$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.InteractionRepository m()
    {
        return ((com.yunke.home.data.InteractionRepository) this.a.getValue());
    }
}
