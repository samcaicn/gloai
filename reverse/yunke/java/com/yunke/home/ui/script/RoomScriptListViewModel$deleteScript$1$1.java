package com.yunke.home.ui.script;
final class RoomScriptListViewModel$deleteScript$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.LiveScriptEntity $entity;
    int label;

    public RoomScriptListViewModel$deleteScript$1$1(com.yunke.api.home.model.LiveScriptEntity p1, kotlin.coroutines.c p2)
    {
        this.$entity = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1$1(this.$entity, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.model.LiveScriptEntity v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_1 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().liveScriptDao();
            long v4 = this.$entity.getId();
            this.label = 1;
            if (v7_1.deleteById(v4, this) != v0) {
                String v7_5 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().scriptDao();
                long v3_0 = this.$entity.getId();
                this.label = 2;
                if (v7_5.deleteByRoomScriptId(v3_0, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_1 != 2) {
                    kotlin.l v6_2 = new IllegalStateException;
                    v6_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_2;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
