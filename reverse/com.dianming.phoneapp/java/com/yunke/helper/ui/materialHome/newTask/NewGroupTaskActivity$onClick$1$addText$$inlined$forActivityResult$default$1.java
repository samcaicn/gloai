package com.yunke.helper.ui.materialHome.newTask;
public final class NewGroupTaskActivity$onClick$1$addText$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;

    public NewGroupTaskActivity$onClick$1$addText$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p5)
    {
        String v5_2;
        String v5_1 = p5.getData();
        if (v5_1 == null) {
            v5_2 = "";
        } else {
            v5_2 = v5_1.getStringExtra("message");
            if (v5_2 == null) {
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "it?.getStringExtra(\"message\") ?: \"\"");
        String v2_1 = new StringBuilder();
        v2_1.append("跳转页面返回值：");
        v2_1.append(v5_2);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        if (!android.text.TextUtils.isEmpty(v5_2)) {
            com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.J(this.a, "1", v5_2, "");
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
