package com.yunke.helper.assistreply;
public final class AssistReplyEnableChecker {
    public static final com.yunke.helper.assistreply.AssistReplyEnableChecker a = None;
    private static final String b = "assist_reply_switch";
    public static final int c;

    static AssistReplyEnableChecker()
    {
        com.yunke.helper.assistreply.AssistReplyEnableChecker.a = new com.yunke.helper.assistreply.AssistReplyEnableChecker();
        return;
    }

    private AssistReplyEnableChecker()
    {
        return;
    }

    public final boolean a()
    {
        return 0;
    }

    public final boolean b()
    {
        return com.yunke.common.utils.b0.b("assist_reply_switch", 1);
    }

    public final boolean c()
    {
        try {
            boolean v0_3 = kotlin.Result.constructor-impl(Boolean.valueOf(com.yunke.helper.accessibility.chatdetect.WechatChatDetectDelegate.y.a().I()));
        } catch (boolean v0_1) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
        }
        if (kotlin.Result.isFailure-impl(v0_3)) {
            v0_3 = Boolean.FALSE;
        }
        return ((Boolean) v0_3).booleanValue();
    }

    public final boolean d()
    {
        if ((!this.b()) || (this.a())) {
            return 0;
        } else {
            return 1;
        }
    }
}
