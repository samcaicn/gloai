package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;

    public RemoteInteractionTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$homeRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$interactionRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new com.android.lib.base.utils.common.SingleLiveData();
        this.g = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.o();
    }

    public static final synthetic com.yunke.home.data.InteractionRepository b(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.q();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.g;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel p0)
    {
        return p0.d;
    }

    private final com.yunke.home.data.HomeRepository o()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    private final com.yunke.home.data.InteractionRepository q()
    {
        return ((com.yunke.home.data.InteractionRepository) this.b.getValue());
    }

    public final void h(String p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        this.g.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$deleteInteraction$1(this, p9, p10, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.f;
    }

    public final void j()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final void k(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupId");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getAllTypeGroup$1(p9, this, 0), 3, 0);
        return;
    }

    public final void l(String p8, int p9, int p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$getByGroupAndAction$1(p9, this, p10, p8, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.g;
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData p()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData r()
    {
        return this.d;
    }

    public final void s(com.yunke.api.live.model.InteractionAction p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "interactionAction");
        this.f.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel$updateInteraction$1(this, p9, p10, 0), 3, 0);
        return;
    }
}
