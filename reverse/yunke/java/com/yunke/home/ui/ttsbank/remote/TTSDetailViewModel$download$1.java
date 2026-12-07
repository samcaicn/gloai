package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailViewModel$download$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.TTSLibrary $tTSLibrary;
    int label;
    final synthetic com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel this$0;

    public TTSDetailViewModel$download$1(com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel p1, com.yunke.home.model.response.TTSLibrary p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$tTSLibrary = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$download$1(this.this$0, this.$tTSLibrary, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$download$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            kotlin.e.b(p9);
            com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.b(this.this$0, this.$tTSLibrary, 0);
            com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.d(this.this$0).postValue(this.$tTSLibrary);
            String v5 = this.$tTSLibrary.getTargetUrl();
            if (v5 != null) {
                com.yunke.home.model.MaterialDownloadManager v2 = com.yunke.home.model.MaterialDownloadManager.INSTANCE;
                if (!v2.isDownloading(v5)) {
                    v2.download(this.$tTSLibrary.getUuid(), this.$tTSLibrary.getTargetUrl(), v5, com.yunke.api.live.model.LivePlatform.CUSTOM, new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$download$1$a(this.this$0, this.$tTSLibrary));
                    return kotlin.l.a;
                } else {
                    this.$tTSLibrary.addOrUpdateState(com.yunke.home.view.MaterialState.DOWNLOADING);
                    com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel.d(this.this$0).postValue(this.$tTSLibrary);
                    return kotlin.l.a;
                }
            } else {
                return kotlin.l.a;
            }
        }
    }
}
