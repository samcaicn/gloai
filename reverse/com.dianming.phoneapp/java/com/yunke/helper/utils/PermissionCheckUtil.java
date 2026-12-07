package com.yunke.helper.utils;
public final class PermissionCheckUtil {
    public static final com.yunke.helper.utils.PermissionCheckUtil a;
    public static final int b;

    static PermissionCheckUtil()
    {
        com.yunke.helper.utils.PermissionCheckUtil.a = new com.yunke.helper.utils.PermissionCheckUtil();
        return;
    }

    private PermissionCheckUtil()
    {
        return;
    }

    public static synthetic boolean b(com.yunke.helper.utils.PermissionCheckUtil p0, android.content.Context p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.a(p1, p2);
    }

    public final boolean a(android.content.Context p7, boolean p8)
    {
        android.content.Intent v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        com.yunke.util.j.c("PermissionCheckUtil", "---开始检查自动化任务权限--");
        if (com.yunke.helper.task.TaskId.get().mCurrentId <= 0) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("---TaskId当前状态:");
        v4_1.append(v0_1);
        com.yunke.util.j.c("PermissionCheckUtil", v4_1.toString());
        com.yunke.helper.script.Script.a.Q();
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("--Script取消状态:");
        v4_3.append(kotlin.Unit.INSTANCE);
        com.yunke.util.j.c("PermissionCheckUtil", v4_3.toString());
        android.content.Intent v0_8 = com.yunke.util.TaskAutoManager.a.k();
        StringBuilder v4_5 = new StringBuilder();
        v4_5.append("--自动任务运行状态:");
        v4_5.append(v0_8);
        com.yunke.util.j.c("PermissionCheckUtil", v4_5.toString());
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            if (com.yunke.helper.UiApp.mContext != null) {
                com.yunke.util.j.c("PermissionCheckUtil", "权限检查通过");
                return 1;
            } else {
                com.yunke.util.j.c("PermissionCheckUtil", "应用上下文为空，尝试启动主界面");
                android.content.Intent v0_15 = new android.content.Intent(p7, com.yunke.helper.ui.newMain.NewMainActivity);
                v0_15.setFlags(268435456);
                p7.startActivity(v0_15);
                com.yunke.helper.autoTask.AiRestUtil.a.b(p8);
                return 0;
            }
        } else {
            com.yunke.util.j.c("PermissionCheckUtil", "无障碍权限缺失，发送通知提醒");
            com.yunke.common.utils.x.c(p7, "【自动托管失败】无障碍权限缺失。");
            return 0;
        }
    }

    public final boolean c()
    {
        return com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0());
    }

    public final boolean d()
    {
        if (com.yunke.helper.UiApp.mContext == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void e(android.content.Context p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        com.yunke.common.utils.x.c(p2, p3);
        return;
    }
}
