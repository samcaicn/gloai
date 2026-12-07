package com.yunke.helper.script.dazhongdianping;
public final class DZDPNodes$MERCHANT_DETAIL$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    DZDPNodes$MERCHANT_DETAIL$1()
    {
        this.a = "大众点评商家详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.dazhongdianping.DaZhongDianPingSocialMediaScriptKt.access$isMerchantDetailPage(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.dazhongdianping.DZDPNodes.a.e();
    }

    public String getName()
    {
        return this.a;
    }
}
