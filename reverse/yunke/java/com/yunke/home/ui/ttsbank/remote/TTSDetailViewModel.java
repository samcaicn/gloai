package com.yunke.home.ui.ttsbank.remote;
public final class TTSDetailViewModel extends androidx.lifecycle.ViewModel implements com.yunke.home.model.DownloadCallback {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public long e;

    public TTSDetailViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$homeRepository$2.INSTANCE);
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new com.android.lib.base.utils.common.SingleLiveData();
        this.d = new com.android.lib.base.utils.common.SingleLiveData();
        com.yunke.home.model.MaterialDownloadManager.INSTANCE.addProgressCallback(this);
        return;
    }

    public static final synthetic Object a(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p0, com.yunke.home.model.response.TTSLibrary p1, kotlin.coroutines.c p2)
    {
        return p0.f(p1, p2);
    }

    public static final synthetic void b(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p0, com.yunke.home.model.response.TTSLibrary p1, int p2)
    {
        p0.g(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository c(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p0)
    {
        return p0.j();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData d(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p0)
    {
        return p0.d;
    }

    public static final synthetic androidx.lifecycle.MutableLiveData e(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p0)
    {
        return p0.b;
    }

    public final Object f(com.yunke.home.model.response.TTSLibrary p12, kotlin.coroutines.c p13)
    {
        com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1 v0_2;
        if (!(p13 instanceof com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1)) {
            v0_2 = new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1(this, p13);
        } else {
            v0_2 = ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1) p13);
            Object v1_2 = ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$addMaterialPlatformItem$1) p13).label = (v1_2 - -2147483648);
            }
        }
        com.yunke.home.view.MaterialState v13_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.e.b(v13_1);
            p12.setMaterialItem(new com.yunke.home.model.vo.MaterialPlatformItem(com.yunke.home.view.MaterialState.INIT, 0, com.yunke.home.R$drawable.icon_download, android.graphics.Color.parseColor("#0270F5"), 2, 0));
            v0_2.L$0 = p12;
            v0_2.label = 1;
            v13_1 = this.k(p12, v0_2);
            if (v13_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                kotlin.l v11_1 = new IllegalStateException;
                v11_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_1;
            } else {
                p12 = ((com.yunke.home.model.response.TTSLibrary) v0_2.L$0);
                kotlin.e.b(v13_1);
            }
        }
        com.yunke.home.view.MaterialState v13_3 = ((com.yunke.home.view.MaterialState) v13_1);
        kotlin.l v11_3 = com.yunke.home.view.MaterialState.INIT;
        if (v13_3 == v11_3) {
            p12.addOrUpdateState(v11_3);
        } else {
            p12.addOrUpdateState(v13_3);
        }
        return kotlin.l.a;
    }

    public final void g(com.yunke.home.model.response.TTSLibrary p1, int p2)
    {
        p1.addOrUpdateProgress(com.yunke.home.view.MaterialState.DOWNLOADING, p2);
        return;
    }

    public final void h(com.yunke.home.model.response.TTSLibrary p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "tTSLibrary");
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$download$1(this, p8, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData i()
    {
        return this.d;
    }

    public final com.yunke.home.data.HomeRepository j()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final Object k(com.yunke.home.model.response.TTSLibrary p3, kotlin.coroutines.c p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getState$2(p3, 0), p4);
    }

    public final void l(int p10, int p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "packageId");
        if (p10 == 1) {
            this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        }
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getTTSDetailList$1(this, p10, p11, p12, 0), 3, 0);
        return;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData n()
    {
        return this.c;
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
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$onFailure$1(p11, 0), 3, 0);
        return;
    }

    public void onProgress(String p4, com.yunke.api.live.model.LivePlatform p5, String p6, String p7, long p8, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        int v7_4 = ((int) (((((float) p8) * 1065353216) / ((float) p10)) * ((float) 100)));
        StringBuilder v0_6 = new StringBuilder();
        v0_6.append("onProgress: ");
        v0_6.append(p4);
        v0_6.append(", ");
        v0_6.append(p5);
        v0_6.append(",");
        v0_6.append(p8);
        v0_6.append(", ");
        v0_6.append(p10);
        v0_6.append(",  ");
        v0_6.append(v7_4);
        Object[] v9_1 = new Object[0];
        timber.log.Timber.a.p(v0_6.toString(), v9_1);
        if ((System.currentTimeMillis() - this.e) >= 3000) {
            this.e = System.currentTimeMillis();
            this.c.postValue(new com.yunke.home.model.vo.UpdateMaterialItemVO(p4, p5, com.yunke.home.view.MaterialState.DOWNLOADING, v7_4));
            return;
        } else {
            return;
        }
    }
}
