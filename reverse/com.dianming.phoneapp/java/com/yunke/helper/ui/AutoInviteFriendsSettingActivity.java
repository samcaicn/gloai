package com.yunke.helper.ui;
public class AutoInviteFriendsSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private static final String p = "extra_bitmap";
    private android.widget.Switch a;
    private android.widget.Switch b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.Button f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.Switch j;
    private android.widget.TextView k;
    private android.widget.TextView l;
    private android.widget.TextView m;
    private int n;
    private int o;

    public AutoInviteFriendsSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p2, android.content.DialogInterface p3)
    {
        p2.b.setChecked(0);
        p2.g.setVisibility(4);
        p2.i.setVisibility(0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        if (p4 == null) {
            p2.l.setText("");
            p2.l.setVisibility(4);
            p2.k.setVisibility(0);
            return;
        } else {
            p2.getClass();
            android.widget.TextView v4_2 = new android.widget.EditText(p2);
            v4_2.setHint(String.format("上次邀请到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_auto_invite_friends_count", 0))})));
            v4_2.setInputType(2);
            new androidx.appcompat.app.AlertDialog$Builder(p2).setTitle("起点设置").setView(v4_2).setPositiveButton("确定", new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$5(p2, v4_2)).setNeutralButton("取消", new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$4(p2)).setCancelable(0).show();
            return;
        }
    }

    public static synthetic void L(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        if (p2 == 0) {
            p0.g.setText("");
            p0.g.setVisibility(4);
            p0.i.setVisibility(0);
            return;
        } else {
            new com.yunke.helper.ui.SelectSpreadMessageDialog(p0, p0.g.getText().toString()).c(new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$3(p0)).setOnCancelListener(new com.yunke.helper.ui.u(p0)).show();
            return;
        }
    }

    public static synthetic void M(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p6, android.widget.CompoundButton p7, boolean p8)
    {
        if (p8 == null) {
            p6.e.setText("");
            p6.e.setVisibility(4);
            p6.c.setVisibility(0);
            return;
        } else {
            p6.getClass();
            java.util.HashSet v4_1 = new java.util.HashSet();
            if (!android.text.TextUtils.isEmpty(p6.e.getText())) {
                v4_1.addAll(java.util.Arrays.asList(p6.e.getText().toString().split(",")));
            }
            java.util.HashSet v5_1 = new java.util.HashSet();
            java.util.Collection v7_1 = com.yunke.common.utils.b0.h("key_wechat_labels", "");
            if (!android.text.TextUtils.isEmpty(v7_1)) {
                v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v7_1, new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$1(p6).getType())));
            }
            new com.yunke.helper.ui.SelectLabelDialog("选择需要屏蔽的微信标签", "更新微信好友标签", p6, v4_1, v5_1).d(new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$2(p6)).show();
            return;
        }
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.TextView O(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView P(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.Switch Q(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.Switch R(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic android.widget.Switch S(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.TextView U(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic android.widget.TextView V(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic void W(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p0, int p1)
    {
        p0.n = p1;
        return;
    }

    public static void X(android.app.Activity p2, android.graphics.Bitmap p3, int p4)
    {
        android.content.Intent v0_1 = new android.content.Intent(p2, com.yunke.helper.ui.AutoInviteFriendsSettingActivity);
        v0_1.putExtra("taskId", p4);
        p2.startActivity(v0_1);
        com.yunke.helper.ui.PictureUtil.e(p2, p3);
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "邀请");
        this.a = ((android.widget.Switch) this.findViewById(2131364738));
        this.b = ((android.widget.Switch) this.findViewById(2131364739));
        this.c = ((android.widget.TextView) this.findViewById(2131364842));
        this.i = ((android.widget.TextView) this.findViewById(2131364843));
        this.d = ((android.widget.TextView) this.findViewById(2131364840));
        this.h = ((android.widget.TextView) this.findViewById(2131364841));
        this.e = ((android.widget.TextView) this.findViewById(2131364846));
        this.g = ((android.widget.TextView) this.findViewById(2131364847));
        android.widget.Switch v0_26 = ((android.widget.Button) this.findViewById(2131361952));
        this.f = v0_26;
        v0_26.setOnClickListener(this);
        this.o = this.getIntent().getIntExtra("taskId", 0);
        this.a.setOnCheckedChangeListener(new com.yunke.helper.ui.v(this));
        this.b.setOnCheckedChangeListener(new com.yunke.helper.ui.w(this));
        this.j = ((android.widget.Switch) this.findViewById(2131364740));
        this.k = ((android.widget.TextView) this.findViewById(2131364832));
        this.l = ((android.widget.TextView) this.findViewById(2131364834));
        this.m = ((android.widget.TextView) this.findViewById(2131364831));
        this.j.setOnCheckedChangeListener(new com.yunke.helper.ui.x(this));
        return;
    }

    public void onClick(android.view.View p4)
    {
        if (p4.getId() == 2131361952) {
            boolean v4_9 = this.o;
            if (v4_9) {
                if (v4_9 != 150) {
                    com.yunke.helper.task.data.b0.b(v4_9, 10);
                } else {
                    com.yunke.common.net.d.witchNewWxz().r2(new com.yunke.common.net.request.StatsCountBody().setType(150).setCount(1)).enqueue(new com.yunke.helper.ui.AutoInviteFriendsSettingActivity$6(this));
                }
            }
            boolean v4_6;
            String v1_4 = 0;
            if (!this.b.isChecked()) {
                v4_6 = 0;
            } else {
                v4_6 = this.g.getText().toString();
            }
            if (this.a.isChecked()) {
                v1_4 = this.e.getText().toString();
            }
            int v2_6;
            if (!this.j.isChecked()) {
                v2_6 = 0;
            } else {
                v2_6 = (this.n - 1);
            }
            if (com.yunke.helper.task.m4.A2(this, v4_6, v1_4, v2_6)) {
                this.finish();
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558507;
    }
}
