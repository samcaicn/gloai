package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddWeworkGroupTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity a;
    final synthetic kotlin.jvm.functions.Function1 b;

    public NewAddWeworkGroupTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p12)
    {
        kotlin.jvm.functions.Function1 v12_5;
        kotlin.jvm.functions.Function1 v12_1 = p12.getData();
        if (v12_1 == null) {
            v12_5 = 0;
        } else {
            v12_5 = v12_1.getStringExtra("data");
        }
        kotlin.jvm.functions.Function1 v0_11 = new StringBuilder();
        v0_11.append("extra==");
        v0_11.append(v12_5);
        com.yunke.util.j.a("extra====返回", v0_11.toString());
        if (android.text.TextUtils.isEmpty(v12_5)) {
            kotlin.jvm.functions.Function1 v12_3 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Y(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v12_3);
            v12_3.clear();
            this.b.invoke("");
            return;
        } else {
            kotlin.jvm.functions.Function1 v12_6 = new com.google.gson.Gson().fromJson(v12_5, new com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$showTaskPeople$1$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_6, "Gson().fromJson(extra, type)");
            java.util.List v2_3 = ((java.util.List) v12_6);
            if (v2_3.isEmpty()) {
                kotlin.jvm.functions.Function1 v12_9 = com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.Y(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_9);
                v12_9.clear();
                this.b.invoke("");
                return;
            } else {
                com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity.b0(this.a, new java.util.ArrayList(v2_3));
                this.b.invoke(kotlin.collections.CollectionsKt.joinToString$default(v2_3, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.newTask.NewAddWeworkGroupTaskActivity$showTaskPeople$1$label$1.a, 30, 0));
                return;
            }
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
