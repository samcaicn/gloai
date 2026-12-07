package com.yunke.helper.ui.materialHome.newTask;
public final class NewGroupTaskActivity$startPeopleActivity$$inlined$forActivityResult$default$1 implements androidx.activity.result.ActivityResultCallback {
    final synthetic com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity a;

    public NewGroupTaskActivity$startPeopleActivity$$inlined$forActivityResult$default$1(com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(androidx.activity.result.ActivityResult p3)
    {
        android.content.Intent v3_1 = p3.getData();
        if (v3_1 != null) {
            com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity v0_1 = v3_1.getStringExtra("type");
            if (v0_1 != null) {
                com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.U(this.a, v0_1);
                com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity.R(this.a, v3_1);
            }
        }
        return;
    }

    public bridge synthetic void onActivityResult(Object p1)
    {
        this.a(((androidx.activity.result.ActivityResult) p1));
        return;
    }
}
