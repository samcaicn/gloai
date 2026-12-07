package com.yunke.helper.script.bilibili;
public final class BiliBiliNodes$CONTENT_DETAIL$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    BiliBiliNodes$CONTENT_DETAIL$1()
    {
        this.a = "哔哩哔哩作品详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.access$isContentDetailPage(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.bilibili.BiliBiliNodes.a.c();
    }

    public String getName()
    {
        return this.a;
    }
}
