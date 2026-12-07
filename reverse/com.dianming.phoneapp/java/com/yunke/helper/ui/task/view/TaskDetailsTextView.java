package com.yunke.helper.ui.task.view;
public class TaskDetailsTextView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private com.yunke.common.net.entity.TaskEntity b;

    public TaskDetailsTextView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560479, this);
        this.a = ((android.widget.TextView) this.findViewById(2131365207));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p4)
    {
        String v4_1;
        this.b = p4;
        android.widget.TextView v0 = this.a;
        if ((!"3".equals(p4.getIsCondition())) || (this.b.getBulkFriends() == null)) {
            v4_1 = p4.getContent();
        } else {
            v4_1 = ((com.yunke.common.net.entity.BulkFriendsEntity) this.b.getBulkFriends().get(0)).getContent();
        }
        v0.setText(v4_1);
        return;
    }
}
