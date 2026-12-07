package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddWeworkGroupViewModel$loadTaskData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel a;

    NewAddWeworkGroupViewModel$loadTaskData$1(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.SuccessBooleanEntity p3)
    {
        super.onError(p3);
        if (p3 != null) {
            String v1_0;
            String v0_5 = this.a.getAddGrowType();
            if (!p3.isSuccess()) {
                v1_0 = p3.getMessage();
            } else {
                v1_0 = "";
            }
            v0_5.setValue(v1_0);
            String v3_1 = com.yunke.util.GsonUtils.a.d(p3);
            String v0_2 = new StringBuilder();
            v0_2.append("body===error");
            v0_2.append(v3_1);
            com.yunke.util.j.a("loadTaskData===", v0_2.toString());
            return;
        } else {
            return;
        }
    }

    public void b(com.yunke.common.net.entity.SuccessBooleanEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        this.a.getAddGrowType().setValue("");
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        this.a.getAddGrowType().setValue("提交失败");
        com.yunke.util.j.a("loadTaskData===", "body===fail");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.SuccessBooleanEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.SuccessBooleanEntity) p1));
        return;
    }
}
