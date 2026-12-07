package com.yunke.home.ui.group.bgmusic;
final class BGMusicManageGroupViewModel$updateGroupName$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupId;
    final synthetic String $newName;
    int label;
    final synthetic com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel this$0;

    public BGMusicManageGroupViewModel$updateGroupName$1(com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupId = p2;
        this.$newName = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel$updateGroupName$1(this.this$0, this.$groupId, this.$newName, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel$updateGroupName$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_3 = com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel.l(this.this$0);
            long v3 = Long.parseLong(this.$groupId);
            String v1_0 = this.$newName;
            this.label = 1;
            if (v6_3.h(v3, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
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
