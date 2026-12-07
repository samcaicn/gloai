package com.yunke.helper.ui.materialHome.newTask;
public final class NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity a;

    public NewAddFriendTaskActivity$onClick$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p12)
    {
        java.util.ArrayList v12_7;
        java.util.ArrayList v12_1 = p12.getData();
        android.widget.TextView v0_0 = 0;
        if (v12_1 == null) {
            v12_7 = 0;
        } else {
            v12_7 = v12_1.getStringExtra("data");
        }
        if ((v12_7 != null) && (v12_7.length() != 0)) {
            java.util.ArrayList v12_2 = new com.google.gson.Gson().fromJson(v12_7, new com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$1$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "Gson().fromJson(extra, type)");
            java.util.List v2_3 = ((java.util.List) v12_2);
            if (v2_3.isEmpty()) {
                java.util.ArrayList v12_5 = com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity.L(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v12_5);
                v12_5.clear();
                return;
            } else {
                com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity.M(this.a, new java.util.ArrayList(v2_3));
                java.util.ArrayList v12_8 = kotlin.collections.CollectionsKt.joinToString$default(v2_3, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity$onClick$1$label$1.a, 30, 0);
                String v1_8 = com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity.K(this.a);
                if (v1_8 != null) {
                    v0_0 = v1_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvPersonnel.setText(v12_8);
                return;
            }
        } else {
            java.util.ArrayList v12_10 = com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity.L(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v12_10);
            v12_10.clear();
            return;
        }
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
