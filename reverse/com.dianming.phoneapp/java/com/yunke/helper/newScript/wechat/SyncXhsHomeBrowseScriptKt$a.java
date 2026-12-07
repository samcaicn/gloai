package com.yunke.helper.newScript.wechat;
final class SyncXhsHomeBrowseScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    SyncXhsHomeBrowseScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncXhsHomeBrowseScriptKt.startSyncXhsHomeBrowseScript(0, 0, this);
    }
}
