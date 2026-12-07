package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoViewModel$download$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.vo.TreeGroupVO $chooseVideoLibraryVO;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel this$0;

    public CloudVideoViewModel$download$1(com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel p1, com.yunke.home.model.vo.TreeGroupVO p2, com.yunke.api.live.model.LivePlatform p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$chooseVideoLibraryVO = p2;
        this.$livePlatform = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel$download$1(this.this$0, this.$chooseVideoLibraryVO, this.$livePlatform, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel$download$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel.a(this.this$0, this.$chooseVideoLibraryVO, 0);
            com.android.lib.base.data.Resource$Companion v0_1 = com.android.lib.base.data.Resource.Companion;
            com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel.b(this.this$0).setValue(v0_1.success(this.$chooseVideoLibraryVO));
            com.android.lib.base.data.Resource v9_5 = ((com.yunke.home.model.response.VideoLibrary) this.$chooseVideoLibraryVO.getPayload());
            if (v9_5 != null) {
                String v5 = v9_5.getUrl();
                if (v5 != null) {
                    String v2_2 = com.yunke.home.model.MaterialDownloadManager.INSTANCE;
                    if (!v2_2.isDownloading(v5)) {
                        v2_2.download(this.$chooseVideoLibraryVO.getId(), this.$chooseVideoLibraryVO.getName(), v5, this.$livePlatform, new com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel$download$1$a(this.this$0, this.$chooseVideoLibraryVO));
                        return kotlin.l.a;
                    } else {
                        this.$chooseVideoLibraryVO.addOrUpdateState(com.yunke.home.view.MaterialState.DOWNLOADING);
                        com.yunke.home.ui.videobank.add.cloud.CloudVideoViewModel.b(this.this$0).postValue(v0_1.success(this.$chooseVideoLibraryVO));
                        this = kotlin.l.a;
                        return this;
                    }
                }
            }
            return kotlin.l.a;
        }
    }
}
