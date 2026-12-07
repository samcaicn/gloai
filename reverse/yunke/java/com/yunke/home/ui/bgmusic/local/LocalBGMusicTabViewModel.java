package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;

    public LocalBGMusicTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$voiceMaterialRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$localTaskFileRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository a(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0)
    {
        return p0.l();
    }

    public static final synthetic com.yunke.home.data.BGMusicMaterialRepository b(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0)
    {
        return p0.o();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0)
    {
        return p0.d;
    }

    public static synthetic void g(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel p0, com.yunke.home.model.db.table.BGMusicMaterialEntity p1, Long p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.f(p1, p2);
        return;
    }

    private final com.yunke.home.data.LocalTaskFileRepository l()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }

    private final com.yunke.home.data.BGMusicMaterialRepository o()
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository) this.a.getValue());
    }

    public final void f(com.yunke.home.model.db.table.BGMusicMaterialEntity p9, Long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "entity");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.x0.b(), 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$copyLocalFile$1(p10, p9, this, 0), 2, 0);
        return;
    }

    public final void h(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "filePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$deleteVideoMaterial$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void i()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData j()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.d;
    }

    public final void n(long p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$getVideoListByGroupId$1(this, p9, 0), 3, 0);
        return;
    }

    public final void p(long p9, String p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$renameVideo$1(this, p9, p11, 0), 3, 0);
        return;
    }

    public final void q(long p8, int p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel$updateOrder$1(this, p8, p10, 0), 3, 0);
        return;
    }
}
