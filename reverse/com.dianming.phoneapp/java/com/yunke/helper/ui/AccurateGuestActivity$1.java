package com.yunke.helper.ui;
 class AccurateGuestActivity$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.AccurateGuestActivity a;

    AccurateGuestActivity$1(com.yunke.helper.ui.AccurateGuestActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.common.net.entity.GuestEntity v0_2;
        com.yunke.helper.ui.AccurateGuestRecyclerAdapter v3_1 = com.yunke.helper.ui.AccurateGuestActivity.M(this.a);
        if (!com.yunke.helper.ui.AccurateGuestActivity.K(this.a).isChecked()) {
            v0_2 = "全选（0）";
        } else {
            com.yunke.common.net.entity.GuestEntity v0_1 = new StringBuilder();
            v0_1.append("取消（");
            v0_1.append(com.yunke.helper.ui.AccurateGuestActivity.L(this.a).a().size());
            v0_1.append("）");
            v0_2 = v0_1.toString();
        }
        v3_1.setText(v0_2);
        com.yunke.helper.ui.AccurateGuestRecyclerAdapter v3_5 = com.yunke.helper.ui.AccurateGuestActivity.L(this.a).a().iterator();
        while (v3_5.hasNext()) {
            com.yunke.common.net.entity.GuestEntity v0_6 = ((com.yunke.common.net.entity.GuestEntity) v3_5.next());
            com.yunke.helper.ui.AccurateGuestActivity.K(this.a).isChecked();
            v0_6.setSelected(com.yunke.helper.ui.AccurateGuestActivity.K(this.a).isChecked());
        }
        com.yunke.helper.ui.AccurateGuestActivity.L(this.a).notifyDataSetChanged();
        return;
    }
}
