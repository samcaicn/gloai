package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoViewModel extends androidx.lifecycle.AndroidViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final com.android.lib.base.utils.common.SingleLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;
    public final androidx.lifecycle.MutableLiveData f;

    public LocalVideoViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.a = kotlin.d.a(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$videoMaterialRepository$2.INSTANCE);
        super.b = kotlin.d.a(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$localTaskFileRepository$2.INSTANCE);
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = new com.android.lib.base.utils.common.SingleLiveData();
        super.e = new com.android.lib.base.utils.common.SingleLiveData();
        super.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0, java.util.List p1, Integer p2)
    {
        p0.h(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository b(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.i();
    }

    public static final synthetic com.yunke.home.data.VideoMaterialRepository c(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData d(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData e(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData f(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData g(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p0)
    {
        return p0.c;
    }

    private final com.yunke.home.data.VideoMaterialRepository j()
    {
        return ((com.yunke.home.data.VideoMaterialRepository) this.a.getValue());
    }

    public final void h(java.util.List p7, Integer p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$copyLocalFile$1(p7, p8, this, 0), 3, 0);
        return;
    }

    public final com.yunke.home.data.LocalTaskFileRepository i()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }
}
