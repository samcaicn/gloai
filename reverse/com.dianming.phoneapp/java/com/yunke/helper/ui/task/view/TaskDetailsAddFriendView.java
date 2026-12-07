package com.yunke.helper.ui.task.view;
public class TaskDetailsAddFriendView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.TextView b;

    public TaskDetailsAddFriendView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560473, this);
        this.b = ((android.widget.TextView) this.findViewById(2131364979));
        this.a = ((android.widget.TextView) this.findViewById(2131364978));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p3)
    {
        if (p3 != null) {
            this.b.setText(String.format("%s / %s", new Object[] {Integer.valueOf(p3.getDoneQuan()), Integer.valueOf(p3.getTaskQuan())})));
            return;
        } else {
            return;
        }
    }
}
