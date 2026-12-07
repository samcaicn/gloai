package com.yunke.helper.ui.materialHome.newTask;
public final class TaskVisibleSelectionActivity$startLabelActivity$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity a;

    public TaskVisibleSelectionActivity$startLabelActivity$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p10)
    {
        com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity v10_5;
        com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity v10_1 = p10.getData();
        if (v10_1 == null) {
            v10_5 = 0;
        } else {
            v10_5 = v10_1.getStringArrayListExtra("labels");
        }
        String v0_2 = v10_5;
        if ((v0_2 != null) && (v0_2.size() > 0)) {
            com.yunke.helper.ui.materialHome.newTask.TaskVisibleSelectionActivity.J(this.a, v0_2);
            this.a.M(kotlin.collections.CollectionsKt.joinToString$default(v0_2, ",", 0, 0, 0, 0, 0, 62, 0));
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
