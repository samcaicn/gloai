package com.yunke.helper.script.gongzhonghao;
public final class GZHNodes$ARTICLE_DETAIL$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    GZHNodes$ARTICLE_DETAIL$1()
    {
        this.a = "文章详情页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.gongzhonghao.GZHSocialMediaScriptKt.access$isArticleDetailPage(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.gongzhonghao.GZHNodes.a.d();
    }

    public String getName()
    {
        return this.a;
    }
}
