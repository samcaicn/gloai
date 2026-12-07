package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTabViewModel extends androidx.lifecycle.ViewModel {
    public final com.yunke.home.data.InteractionMaterialRepository a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public LocalInteractionTabViewModel()
    {
        this.a = new com.yunke.home.data.InteractionMaterialRepository();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.InteractionMaterialRepository a(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p0)
    {
        return p0.a;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p0)
    {
        return p0.c;
    }

    public static synthetic void f(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel p0, String p1, com.yunke.api.live.model.RoomType p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = com.yunke.api.live.model.RoomType.NORMAL;
        }
        p0.e(p1, p2);
        return;
    }

    public final void d()
    {
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final void e(String p9, com.yunke.api.live.model.RoomType p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "roomType");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel$getAllTypeGroup$1(p10, p9, this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.c;
    }
}
