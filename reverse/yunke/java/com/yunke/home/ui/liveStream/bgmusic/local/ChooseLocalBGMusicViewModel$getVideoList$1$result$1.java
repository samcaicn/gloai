package com.yunke.home.ui.liveStream.bgmusic.local;
final class ChooseLocalBGMusicViewModel$getVideoList$1$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel this$0;

    public ChooseLocalBGMusicViewModel$getVideoList$1$result$1(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p1, int p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$pageSize = p2;
        this.$pageNum = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getVideoList$1$result$1(this.this$0, this.$pageSize, this.$pageNum, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$getVideoList$1$result$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            int v0_2 = this.$pageSize;
            return com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.e(this.this$0, com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).voiceMaterialGroupDao().getVoiceMaterialGroups(v0_2, (this.$pageNum * v0_2)));
        }
    }
}
