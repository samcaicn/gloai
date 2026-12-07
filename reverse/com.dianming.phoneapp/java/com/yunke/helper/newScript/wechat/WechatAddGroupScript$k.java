package com.yunke.helper.newScript.wechat;
final class WechatAddGroupScript$k extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function4 {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.newScript.wechat.WechatAddGroupScript c;

    WechatAddGroupScript$k(com.yunke.helper.newScript.wechat.WechatAddGroupScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(4, p2);
        return;
    }

    public final Object a(com.yunke.common.net.entity.GroupSettingEntity p1, int p2, Integer p3, kotlin.coroutines.Continuation p4)
    {
        com.yunke.helper.newScript.wechat.WechatAddGroupScript$k v2_1 = new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k(this.c, p4);
        v2_1.b = p1;
        return v2_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        return this.a(((com.yunke.common.net.entity.GroupSettingEntity) p1), ((Number) p2).intValue(), ((Integer) p3), ((kotlin.coroutines.Continuation) p4));
    }

    public final Object invokeSuspend(Object p25)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p25);
            IllegalStateException v1_0 = ((com.yunke.common.net.entity.GroupSettingEntity) this.b);
            int v18_1 = 0;
            int v19_2 = 0;
            return kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.newScript.core.ScriptStep$Logic[] {new com.yunke.helper.newScript.core.ScriptStep$Logic("发起群聊并按批次选人（首批≤40）", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k$a(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("提交建群并校验进入新群聊页", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k$b(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("配置群信息（群名/公告/管理员）", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k$c(this.c, v1_0, 0), 0, 0, 0, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("批次续拉剩余成员（企微25补拉逻辑）", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k$d(this.c, v1_0, 0), 0, v18_1, v19_2, 0, 60, 0), new com.yunke.helper.newScript.core.ScriptStep$Logic("上报本群结果并返回首页", new com.yunke.helper.newScript.wechat.WechatAddGroupScript$k$e(this.c, v1_0, 0), v18_1, v19_2, 0, 0, 60, 0)}));
        }
    }
}
