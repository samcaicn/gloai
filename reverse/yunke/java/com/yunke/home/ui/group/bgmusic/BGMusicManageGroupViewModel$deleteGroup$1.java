package com.yunke.home.ui.group.bgmusic;
final class BGMusicManageGroupViewModel$deleteGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    int label;
    final synthetic com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel this$0;

    public BGMusicManageGroupViewModel$deleteGroup$1(com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel$deleteGroup$1(this.this$0, this.$groupId, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel$deleteGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel.l(this.this$0);
            long v3 = Long.parseLong(this.$groupId);
            this.label = 1;
            if (v6_3.a(v3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
