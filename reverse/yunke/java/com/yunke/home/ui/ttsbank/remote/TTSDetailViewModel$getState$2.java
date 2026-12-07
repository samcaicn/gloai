package com.yunke.home.ui.ttsbank.remote;
final class TTSDetailViewModel$getState$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.response.TTSLibrary $videoLibrary;
    int label;

    public TTSDetailViewModel$getState$2(com.yunke.home.model.response.TTSLibrary p1, kotlin.coroutines.c p2)
    {
        this.$videoLibrary = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getState$2(this.$videoLibrary, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.ttsbank.remote.TTSDetailViewModel$getState$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            com.yunke.home.view.MaterialState v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.view.MaterialState v2_1 = this.$videoLibrary.getTargetUrl();
            if ((v2_1 != null) && (v2_1.length() != 0)) {
                if (!w.b.a(new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v2_1)))) {
                    if (!com.yunke.home.model.MaterialDownloadManager.INSTANCE.isDownloading(v2_1)) {
                        return com.yunke.home.view.MaterialState.INIT;
                    } else {
                        return com.yunke.home.view.MaterialState.DOWNLOADING;
                    }
                } else {
                    return com.yunke.home.view.MaterialState.DOWNLOAD;
                }
            } else {
                return com.yunke.home.view.MaterialState.INIT;
            }
        }
    }
}
