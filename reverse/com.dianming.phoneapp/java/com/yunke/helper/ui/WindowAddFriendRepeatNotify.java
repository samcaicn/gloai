package com.yunke.helper.ui;
public class WindowAddFriendRepeatNotify extends android.widget.FrameLayout implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private com.yunke.common.net.entity.TaskEntity f;
    private androidx.constraintlayout.widget.ConstraintLayout g;

    public WindowAddFriendRepeatNotify(android.content.Context p1)
    {
        super(p1);
        super.a(p1);
        return;
    }

    private void a(android.content.Context p7)
    {
        android.view.LayoutInflater.from(p7).inflate(2131560516, this);
        this.findViewById(2131365114).setOnClickListener(this);
        this.findViewById(2131364997).setOnClickListener(this);
        this.a = ((android.widget.TextView) this.findViewById(2131365517));
        this.b = ((android.widget.TextView) this.findViewById(2131365949));
        this.c = ((android.widget.TextView) this.findViewById(2131365400));
        this.d = ((android.widget.TextView) this.findViewById(2131365313));
        this.e = ((android.widget.TextView) this.findViewById(2131365779));
        this.g = ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362203));
        this.d.setOnClickListener(this);
        android.widget.TextView v7_24 = com.yunke.common.utils.b0.h("key_task_add_friend_repeat", "");
        if (!android.text.TextUtils.isEmpty(v7_24.trim())) {
            android.widget.TextView v7_26 = ((com.yunke.common.net.entity.TaskEntity) com.yunke.util.GsonUtils.a.a(v7_24, com.yunke.common.net.entity.TaskEntity));
            this.f = v7_26;
            if ((v7_26 != null) && ((v7_26.getAddFriendInfo() != null) && (this.f.getAddFriendInfo().size() > 0))) {
                android.widget.TextView v7_33 = this.f.getAddFriendInfo();
                if (v7_33.size() > 0) {
                    String v0_8 = new StringBuilder();
                    android.widget.TextView v1_1 = v7_33.iterator();
                    int v2_0 = 0;
                    while (v1_1.hasNext()) {
                        String v3_1 = ((com.yunke.common.net.entity.AddFriendItemEntity) v1_1.next());
                        if (1 == v3_1.getRepeat()) {
                            v0_8.append(v3_1.getFriendKey());
                            v0_8.append("\n");
                            v3_1.getFriendKey();
                            v2_0++;
                        }
                    }
                    this.e.setText(String.valueOf(v2_0));
                    android.widget.TextView v1_3 = this.b;
                    int v2_3 = new StringBuilder();
                    v2_3.append("/");
                    v2_3.append(v7_33.size());
                    v1_3.setText(v2_3.toString());
                    this.a.setText(v0_8.toString());
                }
            }
        }
        return;
    }

    private void b(java.util.List p3, boolean p4)
    {
        com.yunke.helper.task.TaskId.get().mBreak = 0;
        com.yunke.helper.task.TaskId.get().mCancel = 0;
        com.yunke.helper.task.TaskId.get().mInputCancel = 0;
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.WindowAddFriendRepeatNotify$1(this, p3, p4), 200);
        return;
    }

    private void c(java.util.List p10, String p11, String p12, int p13)
    {
        if (com.yunke.helper.task.m4.l2(0, p10, p11, p12, com.yunke.helper.utils.k.c(), this.getAddTime(), 0, p13, 1)) {
            com.yunke.common.utils.b0.s("key_task_add_friend_repeat", "");
            this.f = 0;
        }
        return;
    }

    private int getAddTime()
    {
        if (!com.yunke.common.utils.b0.b("key_task_add_friend_interval_setting", 1)) {
            return 0;
        } else {
            return com.yunke.common.utils.b0.e("key_task_add_friend_interval", 0);
        }
    }

    public void onClick(android.view.View p7)
    {
        java.util.List v7_1 = p7.getId();
        if (v7_1 == 2131364997) {
            java.util.List v7_10 = this.f;
            if ((v7_10 != null) && ((v7_10.getAddFriendInfo() != null) && (this.f.getAddFriendInfo().size() > 0))) {
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_task_repeat_wechat");
                this.c(this.f.getAddFriendInfo(), this.f.getCoverPhone(), this.f.getCondition(), this.f.getSearchType());
            }
        } else {
            if ((v7_1 == 2131365114) || (v7_1 == 2131365313)) {
                java.util.List v7_9 = new java.util.ArrayList();
                String v0_6 = new java.util.ArrayList();
                int v2_2 = this.f;
                int v3 = 1;
                if ((v2_2 != 0) && ((v2_2.getAddFriendInfo() != null) && (this.f.getAddFriendInfo().size() > 0))) {
                    int v2_9 = this.f.getAddFriendInfo().iterator();
                    while (v2_9.hasNext()) {
                        com.yunke.common.net.entity.AddFriendItemEntity v4_2 = ((com.yunke.common.net.entity.AddFriendItemEntity) v2_9.next());
                        if (1 != v4_2.getRepeat()) {
                            v7_9.add(v4_2);
                        } else {
                            v0_6.add(v4_2);
                        }
                    }
                }
                if (v7_9.size() <= 0) {
                    v3 = 0;
                }
                this.b(v0_6, v3);
                com.yunke.helper.ui.FloatWindowUtils.Q().R("fl_task_repeat_wechat");
                if (v7_9.size() > 0) {
                    this.c(v7_9, this.f.getCoverPhone(), this.f.getCondition(), this.f.getSearchType());
                    return;
                }
            }
        }
        return;
    }
}
