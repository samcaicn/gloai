package com.yunke.helper.newScript.wechat;
final class SyncTiktokSendScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    SyncTiktokSendScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p8)
    {
        this.a = p8;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokSendScriptKt.startSyncTiktokSendScript(0, 0, 0, 0, 0, 0, this);
    }
}
