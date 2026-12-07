package com.yunke.helper.newScript.wechat;
final class SyncWechatLabelScript$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.newScript.wechat.SyncWechatLabelScript$f a;

    static SyncWechatLabelScript$f()
    {
        com.yunke.helper.newScript.wechat.SyncWechatLabelScript$f.a = new com.yunke.helper.newScript.wechat.SyncWechatLabelScript$f();
        return;
    }

    SyncWechatLabelScript$f()
    {
        super(3);
        return;
    }

    public final String a(com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity p1, int p2, Integer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "customer");
        String v1_2 = p1.getCustomerWechatAlias();
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("当前正在操作");
        v2_2.append(v1_2);
        v2_2.append("的微信好友数据");
        return v2_2.toString();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.a(((com.yunke.common.net.entity.SyncLableEntity$SyncLableItemEntity) p1), ((Number) p2).intValue(), ((Integer) p3));
    }
}
