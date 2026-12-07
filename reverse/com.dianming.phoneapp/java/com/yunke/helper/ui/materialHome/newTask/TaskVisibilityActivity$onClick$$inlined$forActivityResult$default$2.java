package com.yunke.helper.ui.materialHome.newTask;
public final class TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity a;

    public TaskVisibilityActivity$onClick$$inlined$forActivityResult$default$2(com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p14)
    {
        String v14_5;
        String v14_1 = p14.getData();
        android.widget.TextView v0_0 = 0;
        if (v14_1 == null) {
            v14_5 = 0;
        } else {
            v14_5 = v14_1.getStringExtra("data");
        }
        if ((v14_5 != null) && (v14_5.length() != 0)) {
            String v14_2 = new com.google.gson.Gson().fromJson(v14_5, new com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$2$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "Gson().fromJson(extra, type)");
            String v14_3 = ((java.util.HashMap) v14_2);
            com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity.K(this.a, new java.util.ArrayList(v14_3.values()));
            java.util.Collection v4 = v14_3.values();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "hashMap.values");
            String v14_6 = kotlin.collections.CollectionsKt.joinToString$default(v4, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity$onClick$2$label$1.a, 30, 0);
            String v1_7 = com.yunke.helper.ui.materialHome.newTask.TaskVisibilityActivity.J(this.a);
            if (v1_7 != null) {
                v0_0 = v1_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvPeople.setText(v14_6);
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
