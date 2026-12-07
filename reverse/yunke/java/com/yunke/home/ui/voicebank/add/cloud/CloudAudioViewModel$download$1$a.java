package com.yunke.home.ui.voicebank.add.cloud;
public final class CloudAudioViewModel$download$1$a implements com.yunke.home.model.DownloadCallback {
    public final synthetic com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel a;
    public final synthetic com.yunke.home.model.vo.TreeGroupVO b;

    public CloudAudioViewModel$download$1$a(com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel p1, com.yunke.home.model.vo.TreeGroupVO p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void onComplete(String p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "localFile");
        this.b.addOrUpdateState(com.yunke.home.view.MaterialState.DOWNLOAD);
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel.b(this.a).postValue(com.android.lib.base.data.Resource.Companion.success(this.b));
        return;
    }

    public void onFailure(String p1, com.yunke.api.live.model.LivePlatform p2, String p3, String p4, Exception p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.t(p5, "download onFailure", v1_1);
        return;
    }

    public void onProgress(String p2, com.yunke.api.live.model.LivePlatform p3, String p4, String p5, long p6, long p8)
    {
        androidx.lifecycle.MutableLiveData v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "url");
        if (p8 <= 0) {
            v2_1 = 0;
        } else {
            v2_1 = ((int) ((p6 * ((long) 100)) / p8));
        }
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel.a(this.a, this.b, v2_1);
        com.yunke.home.ui.voicebank.add.cloud.CloudAudioViewModel.b(this.a).postValue(com.android.lib.base.data.Resource.Companion.success(this.b));
        return;
    }
}
