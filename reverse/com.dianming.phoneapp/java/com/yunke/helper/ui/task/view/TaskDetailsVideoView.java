package com.yunke.helper.ui.task.view;
public class TaskDetailsVideoView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private android.widget.ImageView b;

    public TaskDetailsVideoView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560480, this);
        this.a = ((android.widget.TextView) this.findViewById(2131365207));
        this.b = ((android.widget.ImageView) this.findViewById(2131363594));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p7)
    {
        if (!android.text.TextUtils.isEmpty(p7.getVideoUrl())) {
            String v4_3;
            android.widget.TextView v0_17 = com.yunke.common.h.a();
            android.content.Context v3 = this.getContext();
            if ((!"3".equals(p7.getIsCondition())) || (p7.getBulkFriends() == null)) {
                v4_3 = p7.getVideoUrl();
            } else {
                v4_3 = ((String) ((com.yunke.common.net.entity.BulkFriendsEntity) p7.getBulkFriends().get(0)).getUrls().get(0));
            }
            v0_17.l(v3, v4_3, this.b);
        }
        if (android.text.TextUtils.isEmpty(p7.getRemark())) {
            if ((!"3".equals(p7.getIsCondition())) || ((p7.getBulkFriends() == null) || (android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.BulkFriendsEntity) p7.getBulkFriends().get(0)).getRemark())))) {
                this.a.setVisibility(8);
                return;
            } else {
                this.a.setVisibility(0);
                this.a.setText(((com.yunke.common.net.entity.BulkFriendsEntity) p7.getBulkFriends().get(0)).getRemark());
                return;
            }
        } else {
            this.a.setVisibility(0);
            this.a.setText(p7.getRemark());
            return;
        }
    }
}
