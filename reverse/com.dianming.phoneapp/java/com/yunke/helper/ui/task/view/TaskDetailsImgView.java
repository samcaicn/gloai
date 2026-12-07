package com.yunke.helper.ui.task.view;
public class TaskDetailsImgView extends androidx.constraintlayout.widget.ConstraintLayout {
    private android.widget.TextView a;
    private com.yunke.material.ui.Image9View b;

    public TaskDetailsImgView(android.content.Context p1)
    {
        super(p1);
        super.b();
        return;
    }

    private void b()
    {
        android.view.LayoutInflater.from(this.getContext()).inflate(2131560476, this);
        this.a = ((android.widget.TextView) this.findViewById(2131365207));
        this.b = ((com.yunke.material.ui.Image9View) this.findViewById(2131363595));
        return;
    }

    public void setData(com.yunke.common.net.entity.TaskEntity p6)
    {
        com.yunke.material.ui.Image9View v1_4;
        int v0_0 = this.a;
        if ((!"3".equals(p6.getIsCondition())) || (p6.getBulkFriends() == null)) {
            v1_4 = p6.getContent();
        } else {
            v1_4 = ((com.yunke.common.net.entity.BulkFriendsEntity) p6.getBulkFriends().get(0)).getRemark();
        }
        v0_0.setText(v1_4);
        if (p6.getType() != 9) {
            if ((!"3".equals(p6.getIsCondition())) || ((p6.getBulkFriends() == null) || (((com.yunke.common.net.entity.BulkFriendsEntity) p6.getBulkFriends().get(0)).getUrls().size() <= 0))) {
                if ((p6.getPics() != null) && (p6.getPics().size() > 0)) {
                    this.b.b(p6.getPics(), (this.getContext().getResources().getDisplayMetrics().widthPixels - com.yunke.helper.ui.DpUtil.a(this.getContext(), 34)));
                }
            } else {
                this.b.b(((com.yunke.common.net.entity.BulkFriendsEntity) p6.getBulkFriends().get(0)).getUrls(), (this.getContext().getResources().getDisplayMetrics().widthPixels - com.yunke.helper.ui.DpUtil.a(this.getContext(), 34)));
                return;
            }
        } else {
            if ((p6.getPosters() != null) && (p6.getPosters().size() > 0)) {
                int v0_5 = (this.getContext().getResources().getDisplayMetrics().widthPixels - com.yunke.helper.ui.DpUtil.a(this.getContext(), 34));
                com.yunke.material.ui.Image9View v1_3 = new java.util.ArrayList();
                com.yunke.material.ui.Image9View v6_2 = p6.getPosters().iterator();
                while (v6_2.hasNext()) {
                    String v2_2 = ((com.yunke.common.net.entity.TaskPostersEntity) v6_2.next());
                    if (v2_2.getAliossUrl() != null) {
                        v1_3.add(v2_2.getAliossUrl());
                    }
                }
                this.b.b(v1_3, v0_5);
                this.b.setClickState(0);
                return;
            }
        }
        return;
    }
}
