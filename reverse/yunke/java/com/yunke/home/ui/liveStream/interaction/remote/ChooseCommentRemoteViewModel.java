package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseCommentRemoteViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;

    public ChooseCommentRemoteViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData c(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p0)
    {
        return p0.d;
    }

    private final com.yunke.home.data.HomeRepository i()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public static synthetic void k(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel p8, java.util.List p9, com.yunke.api.live.model.LivePlatform p10, int p11, int p12, String p13, int p14, com.yunke.api.live.model.RoomType p15, int p16, Object p17)
    {
        if ((p16 & 8) != 0) {
            p12 = 20;
        }
        p8.j(p9, p10, p11, p12, p13, p14, p15);
        return;
    }

    public final void e()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final void f(String p9, com.yunke.api.live.model.RoomType p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "roomType");
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getAllTypeGroup$1(p10, p9, this, 0), 3, 0);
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

    public final void j(java.util.List p12, com.yunke.api.live.model.LivePlatform p13, int p14, int p15, String p16, int p17, com.yunke.api.live.model.RoomType p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "selectedList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "groupId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "roomType");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel$getRemoteDataList$1(p18, p17, this, p13, p14, p15, p16, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData l()
    {
        return this.d;
    }
}
