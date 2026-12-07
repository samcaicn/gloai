package com.yunke.home.ui.liveStream.bgmusic.local;
final class ChooseLocalBGMusicViewModel$searchVideoGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel this$0;

    public ChooseLocalBGMusicViewModel$searchVideoGroup$1(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel p1, String p2, int p3, int p4, kotlin.coroutines.c p5)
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
        return new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1(this.this$0, this.$name, this.$pageSize, this.$pageNum, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.android.lib.base.data.Resource$Companion v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p10);
                com.android.lib.base.data.Resource v10_6 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1 v3_0 = new com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel$searchVideoGroup$1$result$1(this.this$0, this.$name, this.$pageSize, this.$pageNum, 0);
                this.label = 1;
                p10 = kotlinx.coroutines.g.e(v10_6, v3_0, this);
                if (p10 != v0_0) {
                    com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p10)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v9_1 = new IllegalStateException;
                    v9_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_1;
                } else {
                    kotlin.e.b(p10);
                }
            }
        } catch (com.android.lib.base.data.Resource$Companion v0_1) {
            com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_1));
        }
        return kotlin.l.a;
    }
}
