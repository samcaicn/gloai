package com.yunke.home.ui.script.create;
final class CreateRoomScriptViewModel$loadForEdit$1$entity$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $scriptId;
    int label;

    public CreateRoomScriptViewModel$loadForEdit$1$entity$1(long p1, kotlin.coroutines.c p3)
    {
        this.$scriptId = p1;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1$entity$1(this.$scriptId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.script.create.CreateRoomScriptViewModel$loadForEdit$1$entity$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p6);
            String v6_1 = com.yunke.api.home.model.ScriptDatabase.Companion.getInstance().liveScriptDao();
            long v3 = this.$scriptId;
            this.label = 1;
            IllegalStateException v5_1 = v6_1.getById(v3, this);
            if (v5_1 != v0) {
                return v5_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
                return p6;
            }
        }
    }
}
