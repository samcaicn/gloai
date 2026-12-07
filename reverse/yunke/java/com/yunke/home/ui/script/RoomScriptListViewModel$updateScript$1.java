package com.yunke.home.ui.script;
final class RoomScriptListViewModel$updateScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.LiveScriptEntity $entity;
    final synthetic String $newName;
    final synthetic String $newSpeakerId;
    final synthetic String $newSpeakerName;
    final synthetic String $newSpeakerResourceId;
    final synthetic String $newSpeakerVersion;
    int label;
    final synthetic com.yunke.home.ui.script.RoomScriptListViewModel this$0;

    public RoomScriptListViewModel$updateScript$1(com.yunke.home.ui.script.RoomScriptListViewModel p1, com.yunke.api.home.model.LiveScriptEntity p2, String p3, String p4, String p5, String p6, String p7, kotlin.coroutines.c p8)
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
        return new com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1(this.this$0, this.$entity, this.$newName, this.$newSpeakerId, this.$newSpeakerName, this.$newSpeakerVersion, this.$newSpeakerResourceId, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p13);
                com.yunke.home.ui.script.RoomScriptListViewModel.e(this.this$0).setValue(com.android.lib.base.data.a.a);
                com.yunke.home.ui.script.RoomScriptListViewModel v13_1 = kotlinx.coroutines.x0.b();
                com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1$1 v3_1 = new com.yunke.home.ui.script.RoomScriptListViewModel$updateScript$1$1(this.this$0, this.$entity, this.$newName, this.$newSpeakerId, this.$newSpeakerName, this.$newSpeakerVersion, this.$newSpeakerResourceId, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v13_1, v3_1, this) != v0_0) {
                    com.yunke.home.ui.script.RoomScriptListViewModel.e(this.this$0).setValue(new p.a(kotlin.l.a));
                    this.this$0.o();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v12_1 = new IllegalStateException;
                    v12_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v12_1;
                } else {
                    kotlin.e.b(p13);
                }
            }
        } catch (p.b v0_1) {
            com.yunke.home.ui.script.RoomScriptListViewModel.e(this.this$0).setValue(new p.b(v0_1));
        }
        return kotlin.l.a;
    }
}
