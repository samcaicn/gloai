package com.yunke.home.ui.liveStream.bgmusic.local;
final class ChooseLocalBGMusicViewModel$getVideoList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel this$0;

    public ChooseLocalBGMusicViewModel$getVideoList$1(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageSize = p2;
        this.$pageNum = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getVideoList$1(this.this$0, this.$pageSize, this.$pageNum, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getVideoList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p8);
                com.android.lib.base.data.Resource v8_6 = kotlinx.coroutines.x0.b();
                com.android.lib.base.data.Resource$Companion v1_0 = new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getVideoList$1$result$1(this.this$0, this.$pageSize, this.$pageNum, 0);
                this.label = 1;
                p8 = kotlinx.coroutines.g.e(v8_6, v1_0, this);
                if (p8 != v0_0) {
                    com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p8)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v7_1 = new IllegalStateException;
                    v7_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_1;
                } else {
                    kotlin.e.b(p8);
                }
            }
        } catch (com.android.lib.base.data.Resource v8_2) {
            com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v8_2));
        }
        return kotlin.l.a;
    }
}
