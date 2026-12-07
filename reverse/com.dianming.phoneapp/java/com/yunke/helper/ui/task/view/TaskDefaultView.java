package com.yunke.helper.ui.task.view;
public class TaskDefaultView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.ImageView b;
    private android.widget.TextView c;
    private com.yunke.common.net.entity.TaskEntity d;

    public TaskDefaultView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560477, this);
        this.a = ((android.widget.TextView) this.findViewById(2131365770));
        this.b = ((android.widget.ImageView) this.findViewById(2131363594));
        this.c = ((android.widget.TextView) this.findViewById(2131365479));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p4)
    {
        this.d = p4;
        if ((!p4.getTaskType().equals("2")) || ((!this.d.getIsCondition().equals("3")) || ((this.d.getBulkFriends() == null) || ((this.d.getBulkFriends().size() <= 0) || (((com.yunke.common.net.entity.BulkFriendsEntity) this.d.getBulkFriends().get(0)).getUrls().size() <= 0))))) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(8);
            return;
        } else {
            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) this.d.getBulkFriends().get(0)).getRemark())) {
                this.a.setVisibility(8);
            } else {
                this.a.setVisibility(0);
                this.a.setText(((com.yunke.common.net.entity.BulkFriendsEntity) this.d.getBulkFriends().get(0)).getRemark());
            }
            this.b.setImageResource(2131232500);
            if (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) this.d.getBulkFriends().get(0)).getLabel())) {
                this.c.setVisibility(8);
                return;
            } else {
                this.c.setVisibility(0);
                this.c.setText(((com.yunke.common.net.entity.BulkFriendsEntity) this.d.getBulkFriends().get(0)).getLabel());
                return;
            }
        }
    }
}
