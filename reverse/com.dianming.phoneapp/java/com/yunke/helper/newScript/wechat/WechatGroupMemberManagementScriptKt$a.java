package com.yunke.helper.newScript.wechat;
final class WechatGroupMemberManagementScriptKt$a extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    int b;

    WechatGroupMemberManagementScriptKt$a(kotlin.coroutines.Continuation p1)
    {
        super(p1);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.b = (this.b | -2147483648);
        return com.yunke.helper.newScript.wechat.WechatGroupMemberManagementScriptKt.startGroupMemberManagement(0, 0, this);
    }
}
