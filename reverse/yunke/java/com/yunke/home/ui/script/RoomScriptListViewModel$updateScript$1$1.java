package com.yunke.home.ui.script;
final class RoomScriptListViewModel$updateScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.LiveScriptEntity $entity;
    final synthetic String $newName;
    final synthetic String $newSpeakerId;
    final synthetic String $newSpeakerName;
    final synthetic String $newSpeakerResourceId;
    final synthetic String $newSpeakerVersion;
    int label;
    final synthetic com.yunke.home.ui.script.RoomScriptListViewModel this$0;

    public RoomScriptListViewModel$updateScript$1$1(com.yunke.home.ui.script.RoomScriptListViewModel p1, com.yunke.api.home.model.LiveScriptEntity p2, String p3, String p4, String p5, String p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$entity = p2;
        this.$newName = p3;
        this.$newSpeakerId = p4;
        this.$newSpeakerName = p5;
        this.$newSpeakerVersion = p6;
        this.$newSpeakerResourceId = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1$1(this.this$0, this.$entity, this.$newName, this.$newSpeakerId, this.$newSpeakerName, this.$newSpeakerVersion, this.$newSpeakerResourceId, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p15);
            com.yunke.api.home.model.LiveScriptDao v3 = com.yunke.home.ui.script.RoomScriptListViewModel.b(this.this$0);
            long v4 = this.$entity.getId();
            String v6 = this.$newName;
            String v7 = this.$newSpeakerId;
            String v8 = this.$newSpeakerName;
            String v9 = this.$newSpeakerVersion;
            String v10 = this.$newSpeakerResourceId;
            long v11 = System.currentTimeMillis();
            this.label = 1;
            if (v3.updateScript(v4, v6, v7, v8, v9, v10, v11, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                kotlin.l v14_2 = new IllegalStateException;
                v14_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v14_2;
            } else {
                kotlin.e.b(p15);
            }
        }
        return kotlin.l.a;
    }
}
