package com.yunke.helper.ui.materialHome.newTask;
public final class LocalityWechatSendVideoTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity a;

    public LocalityWechatSendVideoTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p15)
    {
        android.widget.TextView v15_15;
        android.widget.TextView v15_1 = p15.getData();
        String v0_0 = 0;
        if (v15_1 == null) {
            v15_15 = 0;
        } else {
            v15_15 = v15_1.getStringExtra("data");
        }
        int v1_14 = new StringBuilder();
        v1_14.append("extra==");
        v1_14.append(v15_15);
        com.yunke.util.j.a("extra====返回", v1_14.toString());
        if (android.text.TextUtils.isEmpty(v15_15)) {
            android.widget.TextView v15_9 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.M(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v15_9);
            v15_9.clear();
            android.widget.TextView v15_11 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
            if (v15_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v15_11 = 0;
            }
            v15_11.slPersonnel.setVisibility(8);
            android.widget.TextView v15_14 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
            if (v15_14 != null) {
                v0_0 = v15_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvPersonnel.setText("全部员工");
            return;
        } else {
            android.widget.TextView v15_17 = new com.google.gson.Gson().fromJson(v15_15, new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$1$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_17, "Gson().fromJson(extra, type)");
            java.util.List v5_3 = ((java.util.List) v15_17);
            if (v5_3.isEmpty()) {
                android.widget.TextView v15_20 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.M(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v15_20);
                v15_20.clear();
                android.widget.TextView v15_22 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
                if (v15_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v15_22 = 0;
                }
                v15_22.slPersonnel.setVisibility(8);
                android.widget.TextView v15_25 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
                if (v15_25 != null) {
                    v0_0 = v15_25;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvPersonnel.setText("全部员工");
                return;
            } else {
                com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.R(this.a, new java.util.ArrayList(v5_3));
                android.widget.TextView v15_28 = kotlin.collections.CollectionsKt.joinToString$default(v5_3, ",", 0, 0, 0, 0, com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$1$label$1.a, 30, 0);
                String v2_5 = new StringBuilder();
                v2_5.append("--label--");
                v2_5.append(v15_28);
                com.yunke.util.LogUtils.a.c(v2_5.toString());
                int v1_1 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
                if (v1_1 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_1 = 0;
                }
                v1_1.tvPersonnelText.setText(v15_28);
                android.widget.TextView v15_3 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
                if (v15_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v15_3 = 0;
                }
                v15_3.slPersonnel.setVisibility(0);
                android.widget.TextView v15_6 = com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.L(this.a);
                if (v15_6 != null) {
                    v0_0 = v15_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvPersonnel.setText("请选择");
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
