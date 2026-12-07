package com.yunke.helper.script.bilibili;
public final class BiliBiliNodes$USER_PROFILE$1 implements com.yunke.helper.newScript.core.PageNode {
    private final String a;

    BiliBiliNodes$USER_PROFILE$1()
    {
        this.a = "哔哩哔哩用户主页";
        return;
    }

    public Object a(kotlin.coroutines.Continuation p1)
    {
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
    }

    public Object b(kotlin.coroutines.Continuation p1)
    {
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.access$isUserProfilePage(p1);
    }

    public com.yunke.helper.newScript.core.PageNode c()
    {
        return com.yunke.helper.script.bilibili.BiliBiliNodes.a.f();
    }

    public String getName()
    {
        return this.a;
    }
}
