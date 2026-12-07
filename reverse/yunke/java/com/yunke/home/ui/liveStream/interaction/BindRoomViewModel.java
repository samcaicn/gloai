package com.yunke.home.ui.liveStream.interaction;
public final class BindRoomViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public BindRoomViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel p0)
    {
        return p0.f();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.HomeRepository f()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final void d(com.yunke.api.live.model.LivePlatform p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "link");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$getDyRoomInfo$1(this, p10, p9, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.c;
    }

    public final void h(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "link");
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.BindRoomViewModel$parseKsRoomInfo$1(this, p9, 0), 3, 0);
        return;
    }
}
