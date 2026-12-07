package com.yunke.helper.script;
final class WechatAutomaticFriendVerificationSuspendScript$h extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$h a;

    static WechatAutomaticFriendVerificationSuspendScript$h()
    {
        com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$h.a = new com.yunke.helper.script.WechatAutomaticFriendVerificationSuspendScript$h();
        return;
    }

    WechatAutomaticFriendVerificationSuspendScript$h()
    {
        super(0);
        return;
    }

    public final com.yunke.rpa.uni.BySelector a()
    {
        return com.yunke.rpa.api.By.a.q("android.widget.TextView").n0("发消息").w0(1);
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
