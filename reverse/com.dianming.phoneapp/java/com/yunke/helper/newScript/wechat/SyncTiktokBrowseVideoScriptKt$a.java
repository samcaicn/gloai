package com.yunke.helper.newScript.wechat;
final class SyncTiktokBrowseVideoScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    SyncTiktokBrowseVideoScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p4)
    {
        this.a = p4;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScriptKt.startSyncTiktokBrowseVideoScript(0, 0, 0, this);
    }
}
