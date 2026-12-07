package com.yunke.home.ui.liveStream.bgmusic.local;
final class ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel this$0;

    public ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$pageSize = p3;
        this.$pageNum = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1(this.this$0, this.$name, this.$pageSize, this.$pageNum, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v3_1 = new IllegalStateException;
            v3_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v3_1;
        } else {
            kotlin.e.b(p4);
            String v4_2 = com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).voiceMaterialGroupDao();
            String v0_2 = this.$name;
            int v1_1 = new StringBuilder();
            v1_1.append("%");
            v1_1.append(v0_2);
            v1_1.append("%");
            int v1_2 = this.$pageSize;
            return com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.e(this.this$0, v4_2.searchMaterialGroup(v1_1.toString(), v1_2, (this.$pageNum * v1_2)));
        }
    }
}
