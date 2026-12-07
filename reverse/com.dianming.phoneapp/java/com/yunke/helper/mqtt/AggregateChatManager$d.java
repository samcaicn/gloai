package com.yunke.helper.mqtt;
final class AggregateChatManager$d extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.mqtt.AggregateChatManager b;
    final synthetic com.yunke.repository.db.table.AggregateChatModel c;

    AggregateChatManager$d(com.yunke.helper.mqtt.AggregateChatManager p1, com.yunke.repository.db.table.AggregateChatModel p2, kotlin.coroutines.Continuation p3)
    {
        this.b = p1;
        this.c = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.mqtt.AggregateChatManager$d(this.b, this.c, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.mqtt.AggregateChatManager$d) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p15)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p15);
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.mqtt.AggregateChatManager$d$a(this.b, this.c, 0), 3, 0);
            com.yunke.helper.mqtt.AggregateChatManager v15_4 = com.yunke.helper.mqtt.AggregateChatManager.d(this.b).get();
            android.content.Context v0_4 = com.yunke.helper.mqtt.AggregateChatManager.c(this.b).get();
            android.content.Intent v1_1 = new StringBuilder();
            v1_1.append("--");
            v1_1.append(v15_4);
            v1_1.append("---");
            v1_1.append(v0_4);
            com.yunke.util.j.c("AggregateChatManager", v1_1.toString());
            if ((!com.yunke.helper.mqtt.AggregateChatManager.d(this.b).get()) && (!com.yunke.helper.mqtt.AggregateChatManager.c(this.b).get())) {
                com.yunke.helper.mqtt.AggregateChatManager v15_15 = this.b;
                android.content.Context v0_7 = com.yunke.helper.mqtt.AggregateChatManager.a(v15_15);
                android.content.Intent v1_3 = new android.content.Intent();
                kotlin.Unit v2_2 = this.c;
                Class v3_1 = this.b;
                v1_3.putExtra("type", "WXZ_WGK_TASK");
                v1_3.putExtra("data", com.yunke.util.GsonUtils.a.d(v2_2));
                v1_3.setClass(com.yunke.helper.mqtt.AggregateChatManager.a(v3_1), com.yunke.helper.autoTask.AggregateChatStartActivity);
                v15_15.l(v0_7, v1_3);
                kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.mqtt.AggregateChatManager$d$b(this.b, 0), 3, 0);
            }
            return kotlin.Unit.INSTANCE;
        }
    }
}
