package com.yunke.helper.script.wework;
public final class WeworkSendFiendsScript$pushResult$1 extends com.yunke.net.a {
    final synthetic String a;

    WeworkSendFiendsScript$pushResult$1(String p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskLog p4)
    {
        String v4_2;
        super.onError(p4);
        String v0_1 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_2 = 0;
        } else {
            v4_2 = p4.getMsg();
        }
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("-----上传失败---");
        v1_1.append(v4_2);
        com.yunke.util.j.c(v0_1, v1_1.toString());
        return;
    }

    public void b(com.yunke.common.net.entity.TaskLog p4)
    {
        com.yunke.helper.autoTask.TaskWindowsManager v4_3;
        android.app.Application v0_2 = com.yunke.helper.script.Script.a.n();
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = p4.getMsg();
        }
        String v1_4 = new StringBuilder();
        v1_4.append("-----上传成功---");
        v1_4.append(v4_3);
        com.yunke.util.j.c(v0_2, v1_4.toString());
        android.app.Application v0_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "mContext");
        String v1_2 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getNotNullAPPUser().userId");
        com.yunke.helper.autoTask.TaskWindowsManager.a.m(v0_1, v1_2, this.a);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        com.yunke.util.j.c(com.yunke.helper.script.Script.a.n(), "-----上传失败---网络错误");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskLog) p1));
        return;
    }
}
