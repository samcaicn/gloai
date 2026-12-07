package com.yunke.home.ui.script;
final class RoomScriptListViewModel$deleteScript$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.home.model.LiveScriptEntity $entity;
    int label;
    final synthetic com.yunke.home.ui.script.RoomScriptListViewModel this$0;

    public RoomScriptListViewModel$deleteScript$1(com.yunke.home.ui.script.RoomScriptListViewModel p1, com.yunke.api.home.model.LiveScriptEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$entity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1(this.this$0, this.$entity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        p.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v1_1 = this.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(p6);
                com.yunke.home.ui.script.RoomScriptListViewModel v6_7 = kotlinx.coroutines.x0.b();
                kotlin.l v1_0 = new com.yunke.home.ui.script.RoomScriptListViewModel$deleteScript$1$1(this.$entity, 0);
                this.label = 1;
                if (kotlinx.coroutines.g.e(v6_7, v1_0, this) != v0_0) {
                    com.yunke.home.ui.script.RoomScriptListViewModel.c(this.this$0).setValue(new p.a(kotlin.l.a));
                    this.this$0.o();
                } else {
                    return v0_0;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(p6);
                }
            }
        } catch (com.yunke.home.ui.script.RoomScriptListViewModel v6_3) {
            com.yunke.home.ui.script.RoomScriptListViewModel.c(this.this$0).setValue(new p.b(v6_3));
        }
        return kotlin.l.a;
    }
}
