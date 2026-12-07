package com.yunke.helper.ui.materialHome.newTask;
final class NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$11$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;

    NewAddWeworkGroupTaskActivity$ComposeInputSection$1$1$11$1(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        this.invoke();
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke()
    {
        if (!android.text.TextUtils.isEmpty(kotlin.text.StringsKt.trim(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getGroupNameText()).toString())) {
            if ((android.text.TextUtils.isEmpty(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getStartTime())) || ((android.text.TextUtils.isEmpty(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getEndTime())) || (com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getEndTime().compareTo(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).getStartTime()) > 0))) {
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity v0_17 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
                java.util.ArrayList v1_4 = new StringBuilder();
                v1_4.append("企微创建群聊任务");
                v1_4.append(v0_17);
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity v0_19 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).buildSubmitModel(v1_4.toString());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Z(this.a), "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Z(this.a), "2"))) {
                    java.util.ArrayList v1_14 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Y(this.a);
                    if ((v1_14 != null) && (!v1_14.isEmpty())) {
                        java.util.ArrayList v1_16 = this.a;
                        java.util.ArrayList v2_3 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Y(v1_16);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_3);
                        v0_19.setDoMansElement(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.X(v1_16, v2_3));
                    } else {
                        com.yunke.common.util.a.b(this.a, "执行人员不能为空");
                        return;
                    }
                }
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.a0(this.a).loadTaskData(v0_19);
                return;
            } else {
                com.yunke.common.util.a.b(this.a, "结束时间必须晚于开始时间");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this.a, "请输入群名称");
            return;
        }
    }
}
