package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.SyncWechatLabelScript c;

    SyncWechatLabelScript$g(com.yunke.helper.newScript.wechat.SyncWechatLabelScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(4, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g v2_1 = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g(this.c, p4);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) p1), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p26)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p26);
            IllegalStateException v1_0 = ((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) this.b);
            com.yunke.helper.newScript.nodes.WechatNodes v12 = com.yunke.helper.newScript.nodes.WechatNodes.a;
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Action[] {new com.yunke.helper.newScript.core.ScriptStep$Action("搜索好友", v12.e(), new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g$a(this.c, v1_0, 0), 0, 0, 0, 0, 120, 0), new com.yunke.helper.newScript.core.ScriptStep$Action("进入好友详情", v12.c(), new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g$b(this.c, 0), 0, 0, 0, 0, 120, 0), new com.yunke.helper.newScript.core.ScriptStep$Action("设置好友标签", v12.f(), new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$g$c(this.c, v1_0, 0), 0, 0, 0, 0, 120, 0)}));
        }
    }
}
