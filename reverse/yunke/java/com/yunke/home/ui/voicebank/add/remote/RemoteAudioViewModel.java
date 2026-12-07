package com.yunke.home.ui.voicebank.add.remote;
public final class RemoteAudioViewModel extends androidx.lifecycle.ViewModel implements com.yunke.home.model.DownloadCallback {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public RemoteAudioViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel$homeRepository$2.INSTANCE);
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        com.yunke.home.model.MaterialDownloadManager.INSTANCE.addProgressCallback(this);
        return;
    }

    public static final synthetic void a(com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel p0, com.yunke.home.model.vo.ChooseAudioLibraryVO p1, int p2)
    {
        p0.c(p1, p2);
        return;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel p0)
    {
        return p0.b;
    }

    public static synthetic void e(com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel p0, com.yunke.home.model.vo.ChooseAudioLibraryVO p1, com.yunke.api.live.model.LivePlatform p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.d(p1, p2, p3);
        return;
    }

    public final void c(com.yunke.home.model.vo.ChooseAudioLibraryVO p1, int p2)
    {
        p1.addOrUpdateProgress(com.yunke.home.view.MaterialState.DOWNLOADING, p2);
        return;
    }

    public final void d(com.yunke.home.model.vo.ChooseAudioLibraryVO p7, com.yunke.api.live.model.LivePlatform p8, String p9)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel$download$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData g()
    {
        return this.b;
    }

    public final void h(com.yunke.home.model.vo.ChooseAudioLibraryVO p8, com.yunke.api.live.model.LivePlatform p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "chooseVideoLibraryVO");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "livePlatform");
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioViewModel.e(this, p8, p9, 0, 4, 0);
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
        this.c.postValue(new com.yunke.home.model.vo.UpdateMaterialItemVO(p2, p3, com.yunke.home.view.MaterialState.DOWNLOAD, 100));
        return;
    }

    public void onFailure(String p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, Exception p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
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
