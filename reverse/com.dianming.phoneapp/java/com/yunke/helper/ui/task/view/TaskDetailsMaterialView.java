package com.yunke.helper.ui.task.view;
 class TaskDetailsMaterialView extends androidx.constraintlayout.widget.ConstraintLayout {
    private com.yunke.material.ui.MaterialAllView a;

    public TaskDetailsMaterialView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560478, this);
        this.a = ((com.yunke.material.ui.MaterialAllView) this.findViewById(2131366271));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p3)
    {
        this.a.d(java.util.Arrays.asList(p3.getRemark().split(",")), 1);
        return;
    }
}
