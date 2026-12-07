package com.yunke.home.ui.script.create;
final class CreateRoomScriptViewModel$loadForEdit$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $scriptId;
    int label;
    final synthetic com.yunke.home.ui.script.create.CreateRoomScriptViewModel this$0;

    public CreateRoomScriptViewModel$loadForEdit$1(long p1, com.yunke.home.ui.script.create.CreateRoomScriptViewModel p3, kotlin.coroutines.c p4)
    {
        this.$scriptId = p1;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1(this.$scriptId, this.this$0, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1$entity$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            com.yunke.api.home.model.LiveScriptEntity v7_3 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1$entity$1 v1_0 = new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1$entity$1(this.$scriptId, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_3, v1_0, this);
            if (p7 == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        if (((com.yunke.api.home.model.LiveScriptEntity) p7) != null) {
            com.yunke.home.ui.script.create.CreateRoomScriptViewModel.a(this.this$0).postValue(((com.yunke.api.home.model.LiveScriptEntity) p7));
        }
        return kotlin.l.a;
    }
}
