package com.yunke.home.ui.videobank.add.remote;
public final class RemoteVideoViewModel extends androidx.lifecycle.ViewModel implements com.yunke.home.model.DownloadCallback {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public RemoteVideoViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel$homeRepository$2.INSTANCE);
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        com.yunke.home.model.MaterialDownloadManager.INSTANCE.addProgressCallback(this);
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel p0, com.yunke.home.model.vo.ChooseVideoLibraryVO p1, int p2)
    {
        p0.c(p1, p2);
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel p0)
    {
        return p0.b;
    }

    public final void c(com.yunke.home.model.vo.ChooseVideoLibraryVO p1, int p2)
    {
        p1.addOrUpdateProgress(com.yunke.home.view.MaterialState.DOWNLOADING, p2);
        return;
    }

    public final void d(com.yunke.home.model.vo.ChooseVideoLibraryVO p7, com.yunke.api.live.model.LivePlatform p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel$download$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData e()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.b;
    }

    public final void g(com.yunke.home.model.vo.ChooseVideoLibraryVO p2, com.yunke.api.live.model.LivePlatform p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "chooseVideoLibraryVO");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        p2.getVideo().getUrl();
        this.d(p2, p3);
        return;
    }

    public void onCleared()
    {
        super.onCleared();
        com.yunke.home.model.MaterialDownloadManager.INSTANCE.removeProgressCallback(this);
        return;
    }

    public void onComplete(String p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "localFile");
        int v6_2 = new StringBuilder();
        v6_2.append("onComplete: ");
        v6_2.append(p2);
        v6_2.append(", ");
        v6_2.append(p3);
        v6_2.append(", ");
        v6_2.append(p5);
        int v6_4 = new Object[0];
        timber.log.Timber.a.a(v6_2.toString(), v6_4);
        this.c.postValue(new com.yunke.home.model.vo.UpdateMaterialItemVO(p2, p3, com.yunke.home.view.MaterialState.DOWNLOAD, 100));
        return;
    }

    public void onFailure(String p9, com.yunke.api.live.model.LivePlatform p10, String p11, String p12, Exception p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "url");
        int v1_0 = new StringBuilder();
        v1_0.append("onFailure: ");
        v1_0.append(p9);
        v1_0.append(", ");
        v1_0.append(p10);
        v1_0.append(", ");
        v1_0.append(p12);
        kotlinx.coroutines.m0 v2_2 = new Object[0];
        timber.log.Timber.a.c(p13, v1_0.toString(), v2_2);
        this.c.postValue(new com.yunke.home.model.vo.UpdateMaterialItemVO(p9, p10, com.yunke.home.view.MaterialState.INIT, 0));
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel$onFailure$1(p10, p11, 0), 3, 0);
        return;
    }

    public void onProgress(String p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, long p6, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        this.c.postValue(new com.yunke.home.model.vo.UpdateMaterialItemVO(p2, p3, com.yunke.home.view.MaterialState.DOWNLOADING, ((int) (((((float) p6) * 1065353216) / ((float) p8)) * ((float) 100)))));
        return;
    }
}
