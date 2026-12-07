package com.yunke.helper.script.bilibili;
final class BiliBiliSocialMediaScriptKt$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    int c;

    BiliBiliSocialMediaScriptKt$d(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.bilibili.BiliBiliSocialMediaScriptKt.access$isSearchPage(this);
    }
}
