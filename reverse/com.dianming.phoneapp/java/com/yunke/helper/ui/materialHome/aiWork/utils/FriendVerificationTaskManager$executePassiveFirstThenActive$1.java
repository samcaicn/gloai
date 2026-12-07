package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executePassiveFirstThenActive$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    FriendVerificationTaskManager$executePassiveFirstThenActive$1(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(String p0, com.yunke.repository.db.table.NotificationMessageModel p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$executePassiveFirstThenActive$1.b(p0, p1);
        return;
    }

    private static final void b(String p1, com.yunke.repository.db.table.NotificationMessageModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$logTag");
        com.yunke.util.j.a(p1, "延迟等待完成，现在开始执行主动验证脚本");
        if (p2 != null) {
            com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a(com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a, p2, p1);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1).booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(boolean p6)
    {
        android.os.Handler v0_0 = this.a;
        String v1_1 = new StringBuilder();
        v1_1.append("被动加好友脚本执行完成，结果: ");
        v1_1.append(p6);
        com.yunke.util.j.a(v0_0, v1_1.toString());
        if (p6 == null) {
            com.yunke.util.j.c(this.a, "被动加好友脚本执行失败，跳过主动加好友脚本");
            return;
        } else {
            String v6_2 = com.yunke.helper.autoTask.AiAutoDBUtil.a;
            if (!v6_2.F(1)) {
                com.yunke.util.j.a(this.a, "主动验证功能已关闭，跳过主动验证脚本");
                return;
            } else {
                com.yunke.util.j.a(this.a, "被动验证完成，等待1500ms后开始执行主动验证脚本");
                String v6_4 = v6_2.q(0);
                if (v6_4 != null) {
                    com.yunke.helper.script.Script.a.b0();
                }
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new com.yunke.helper.ui.materialHome.aiWork.utils.b(this.a, v6_4), 1500);
                return;
            }
        }
    }
}
