package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executeActiveFirstThenPassive$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic com.yunke.common.net.AutoMaticFriendVerificationModel b;
    final synthetic com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode c;
    final synthetic java.util.ArrayList d;

    FriendVerificationTaskManager$executeActiveFirstThenPassive$1$1(String p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p3, java.util.ArrayList p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(1);
        return;
    }

    public static synthetic void a(String p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p2, java.util.ArrayList p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executeActiveFirstThenPassive$1$1.b(p0, p1, p2, p3);
        return;
    }

    private static final void b(String p1, com.yunke.common.net.AutoMaticFriendVerificationModel p2, com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode p3, java.util.ArrayList p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$logTag");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$executionMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$downloadedResources");
        com.yunke.util.j.a(p1, "延迟等待完成，现在开始执行被动验证脚本");
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.b(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a, p2, p1, p3, p4);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p6)
    {
        String v0_0 = this.a;
        com.yunke.common.net.AutoMaticFriendVerificationModel v1_1 = new StringBuilder();
        v1_1.append("主动加好友脚本执行完成，结果: ");
        v1_1.append(p6);
        com.yunke.util.j.a(v0_0, v1_1.toString());
        if (p6 == null) {
            com.yunke.util.j.c(this.a, "主动加好友脚本执行失败，跳过被动加好友脚本");
            return;
        } else {
            if (!com.yunke.helper.autoTask.AiAutoDBUtil.a.F(0)) {
                com.yunke.util.j.a(this.a, "被动验证功能已关闭，跳过被动验证脚本");
                return;
            } else {
                com.yunke.helper.script.Script.a.b0();
                com.yunke.util.j.a(this.a, "主动验证完成，等待1500ms后开始执行被动验证脚本");
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.materialHome.aiWork.utils.a(this.a, this.b, this.c, this.d), 1500);
                return;
            }
        }
    }
}
