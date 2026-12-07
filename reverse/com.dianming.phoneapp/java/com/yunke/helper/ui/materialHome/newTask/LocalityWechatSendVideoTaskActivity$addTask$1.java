package com.yunke.helper.ui.materialHome.newTask;
public final class LocalityWechatSendVideoTaskActivity$addTask$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity a;

    LocalityWechatSendVideoTaskActivity$addTask$1(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        String v3_4;
        kotlin.Pair[] v0_2 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.O(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        v0_2.t();
        if (p3 == null) {
            v3_4 = 0;
        } else {
            v3_4 = p3.getMessage();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, "操作成功")) {
            com.yunke.helper.util.f.a("创建失败!");
            return;
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("success", Boolean.TRUE)}));
            return;
        }
    }

    public void b(com.yunke.entity.YunkeStatusEntity p3)
    {
        com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity v3_1 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.O(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        v3_1.t();
        com.demon.corektx.ActivityResultApiKt.finishResult(this.a, new kotlin.Pair[] {kotlin.TuplesKt.to("success", Boolean.TRUE)}));
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        String v2_3 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.O(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
        v2_3.t();
        com.yunke.helper.util.f.a("网络异常!");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
