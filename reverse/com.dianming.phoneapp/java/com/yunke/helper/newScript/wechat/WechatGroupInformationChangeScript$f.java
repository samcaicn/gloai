package com.yunke.helper.newScript.wechat;
final class WechatGroupInformationChangeScript$f extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript c;

    WechatGroupInformationChangeScript$f(com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(4, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupSettingEntity p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f v2_1 = new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f(this.c, p4);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((com.yunke.common.net.entity.GroupSettingEntity) p1), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p23)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p23);
            IllegalStateException v1_0 = ((com.yunke.common.net.entity.GroupSettingEntity) this.b);
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("搜索群并进入群信息页", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f$a(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("执行变更操作（公告/群名/群主转移）", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f$b(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("上报本群结果并返回首页", new com.yunke.helper.newScript.wechat.WechatGroupInformationChangeScript$f$c(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0)}));
        }
    }
}
