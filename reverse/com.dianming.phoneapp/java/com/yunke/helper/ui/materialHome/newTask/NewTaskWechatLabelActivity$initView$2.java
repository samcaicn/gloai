package com.yunke.helper.ui.materialHome.newTask;
public final class NewTaskWechatLabelActivity$initView$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity a;

    NewTaskWechatLabelActivity$initView$2(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p7)
    {
        android.widget.CheckBox v7_2;
        android.widget.CheckBox v7_1 = String.valueOf(p7);
        int v1 = 1;
        if (v7_1.length() != 0) {
            java.util.Iterator v0_7 = com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.L(this.a);
            boolean v2_0 = new java.util.ArrayList();
            java.util.Iterator v0_0 = v0_7.iterator();
            while (v0_0.hasNext()) {
                String v3_1 = v0_0.next();
                Boolean v4_4 = ((com.yunke.helper.task.data.LabelEntity) v3_1).getLabelName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "it.labelName");
                if (kotlin.text.StringsKt.contains(v4_4, v7_1, 1)) {
                    v2_0.add(v3_1);
                }
            }
            v7_2 = v2_0;
        } else {
            v7_2 = com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.L(this.a);
        }
        java.util.Iterator v0_2 = this.a;
        boolean v2_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_2, 10));
        android.widget.CheckBox v7_4 = v7_2.iterator();
        while (v7_4.hasNext()) {
            String v3_8 = ((com.yunke.helper.task.data.LabelEntity) v7_4.next());
            Boolean v4_1 = ((Boolean) com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.N(v0_2).get(v3_8.getLabelName()));
            if (v4_1 == null) {
                v4_1 = Boolean.FALSE;
            }
            v3_8.setFlag(v4_1);
            v2_2.add(v3_8);
        }
        android.widget.CheckBox v7_6 = com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.M(this.a);
        String v3_5 = 0;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v7_6 = 0;
        }
        v7_6.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v2_2));
        android.widget.CheckBox v7_8 = com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.K(this.a);
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        android.widget.CheckBox v7_10 = v7_8.checkboxAll;
        boolean v2_5 = com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.M(this.a);
        if (v2_5) {
            v3_5 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        java.util.Iterator v0_5 = v3_5.getData();
        if ((v0_5 == null) || (!v0_5.isEmpty())) {
            java.util.Iterator v0_6 = v0_5.iterator();
            while (v0_6.hasNext()) {
                boolean v2_10 = ((com.yunke.helper.task.data.LabelEntity) v0_6.next()).getFlag();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "it.flag");
                if (!v2_10.booleanValue()) {
                    v1 = 0;
                    break;
                }
            }
        }
        v7_10.setChecked(v1);
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
