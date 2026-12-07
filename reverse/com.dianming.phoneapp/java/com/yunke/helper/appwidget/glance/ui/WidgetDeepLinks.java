package com.yunke.helper.appwidget.glance.ui;
public final class WidgetDeepLinks {
    public static final int $stable;
    public static final com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks INSTANCE;

    static WidgetDeepLinks()
    {
        com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE = new com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks();
        return;
    }

    private WidgetDeepLinks()
    {
        return;
    }

    private final androidx.glance.action.Action action(android.content.Intent p3)
    {
        return androidx.glance.appwidget.action.StartActivityIntentActionKt.actionStartActivity$default(p3, 0, 2, 0);
    }

    private final android.content.Intent newTask(android.content.Intent p2)
    {
        android.content.Intent v2_1 = p2.addFlags(268435456);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)");
        return v2_1;
    }

    public final androidx.glance.action.Action home(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_4 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.NewMainActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "Intent().setClass(contex…MainActivity::class.java)");
        androidx.glance.action.Action v3_2 = this.newTask(v3_4).addFlags(67108864);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "newTask(Intent().setClas….FLAG_ACTIVITY_CLEAR_TOP)");
        return this.action(v3_2);
    }

    public final androidx.glance.action.Action hostingSettings(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_3 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "Intent().setClass(contex…ingsActivity::class.java)");
        return this.action(this.newTask(v3_3));
    }

    public final androidx.glance.action.Action hostingTab(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_4 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.NewMainActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "Intent().setClass(contex…MainActivity::class.java)");
        androidx.glance.action.Action v3_2 = this.newTask(v3_4).putExtra("tab", "hosting");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "newTask(Intent().setClas…utExtra(\"tab\", \"hosting\")");
        return this.action(v3_2);
    }

    public final androidx.glance.action.Action login(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_3 = new android.content.Intent().setClass(p3, com.yunke.login.CodeLoginActivity);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "Intent().setClass(contex…oginActivity::class.java)");
        return this.action(this.newTask(v3_3));
    }

    public final androidx.glance.action.Action pendingList(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.TaskStatListActivity).putExtra("section", "PENDING");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(contex…tra(\"section\", \"PENDING\")");
        return this.action(this.newTask(v3_1));
    }

    public final androidx.glance.action.Action reachList(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.CusListActivity).putExtra("cus_list_type", "REACH_NEW");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(contex…_list_type\", \"REACH_NEW\")");
        return this.action(this.newTask(v3_1));
    }

    public final androidx.glance.action.Action taskDetail(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskKey");
        androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity).putExtra("task_key", p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(contex…xtra(\"task_key\", taskKey)");
        return this.action(this.newTask(v3_1));
    }

    public final androidx.glance.action.Action todoList(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.TaskStatListActivity).putExtra("section", "TODO");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(contex…tExtra(\"section\", \"TODO\")");
        return this.action(this.newTask(v3_1));
    }

    public final androidx.glance.action.Action toolAction(android.content.Context p3, com.yunke.helper.appwidget.glance.data.WidgetQuickTool p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tool");
        androidx.glance.action.Action v3_3;
        androidx.glance.action.Action v3_9;
        android.content.Intent v0_5 = com.yunke.helper.utils.FunctionConfigHelper.a.c(p4.getTaskId());
        if (v0_5 == null) {
            androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, Class.forName(p4.getTargetClassName()));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(context, target)");
            v3_3 = this.action(this.newTask(v3_1));
        } else {
            androidx.glance.action.Action v3_5 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.function.FunctionActivity).putExtra("functionItem", v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "Intent().setClass(contex…unctionItem\", integrated)");
            v3_3 = this.action(this.newTask(v3_5));
        }
        v3_9 = kotlin.Result.constructor-impl(v3_3);
        if (kotlin.Result.isFailure-impl(v3_9)) {
            v3_9 = 0;
        }
        return ((androidx.glance.action.Action) v3_9);
    }

    public final androidx.glance.action.Action wakeupList(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        androidx.glance.action.Action v3_1 = new android.content.Intent().setClass(p3, com.yunke.helper.ui.newMain.CusListActivity).putExtra("cus_list_type", "WAKEUP");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "Intent().setClass(contex…cus_list_type\", \"WAKEUP\")");
        return this.action(this.newTask(v3_1));
    }
}
