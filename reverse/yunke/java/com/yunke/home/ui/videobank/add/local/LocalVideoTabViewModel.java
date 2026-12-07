package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoTabViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final kotlin.c b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final com.android.lib.base.utils.common.SingleLiveData e;

    public LocalVideoTabViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$videoMaterialRepository$2.INSTANCE);
        this.b = kotlin.d.a(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$localTaskFileRepository$2.INSTANCE);
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.LocalTaskFileRepository a(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic com.yunke.home.data.VideoMaterialRepository b(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p0)
    {
        return p0.m();
    }

    public static final synthetic com.android.lib.base.utils.common.SingleLiveData c(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p0)
    {
        return p0.d;
    }

    private final com.yunke.home.data.LocalTaskFileRepository j()
    {
        return ((com.yunke.home.data.LocalTaskFileRepository) this.b.getValue());
    }

    private final com.yunke.home.data.VideoMaterialRepository m()
    {
        return ((com.yunke.home.data.VideoMaterialRepository) this.a.getValue());
    }

    public final void f(int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "filePath");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$deleteVideoMaterial$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void g()
    {
        this.c.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$getAllGroup$1(this, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData h()
    {
        return this.e;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData k()
    {
        return this.d;
    }

    public final void l(int p9)
    {
        this.d.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$getVideoListByGroupId$1(this, p9, 0), 3, 0);
        return;
    }

    public final void n(int p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "newName");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$renameVideo$1(this, p8, p9, 0), 3, 0);
        return;
    }

    public final void o(java.util.ArrayList p10, int p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "localMedias");
        this.e.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1(p12, p10, this, p11, 0), 3, 0);
        return;
    }

    public final void p(int p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$updateOrder$1(this, p7, p8, 0), 3, 0);
        return;
    }
}
