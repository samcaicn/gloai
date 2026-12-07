package com.yunke.helper.ui.contacts;
public class GroupSettingNameActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.TextView a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.EditText e;

    public GroupSettingNameActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.contacts.GroupSettingNameActivity p0, android.view.View p1)
    {
        p0.e.setText("");
        return;
    }

    static bridge synthetic android.widget.EditText K(com.yunke.helper.ui.contacts.GroupSettingNameActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.contacts.GroupSettingNameActivity p0)
    {
        return p0.c;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "");
        this.b = ((android.widget.TextView) this.findViewById(2131365627));
        this.a = ((android.widget.TextView) this.findViewById(2131366053));
        this.c = ((android.widget.TextView) this.findViewById(2131365313));
        this.d = ((android.widget.TextView) this.findViewById(2131365383));
        String v0_14 = this.getIntent();
        if (v0_14 != null) {
            android.widget.TextView v1_3 = v0_14.getStringExtra("title");
            if ((v1_3 != null) && (!android.text.TextUtils.isEmpty(v1_3))) {
                String v3_4;
                this.a.setText(v1_3);
                if (!v1_3.equals("修改群聊名称")) {
                    if (!v1_3.equals("我在群里的昵称")) {
                        v3_4 = "群聊的备注仅自己可见";
                    } else {
                        v3_4 = "昵称修改后，只会在此群内显示，群内成员都可见。";
                    }
                } else {
                    v3_4 = "修改群聊名称后，将在群内通知其他成员。";
                }
                this.b.setText(v3_4);
                if (v1_3.equals("备注")) {
                    String v0_16 = v0_14.getStringExtra("groupName");
                    if (!android.text.TextUtils.isEmpty(v0_16)) {
                        this.d.setVisibility(0);
                        android.widget.TextView v1_9 = this.d;
                        StringBuilder v2_6 = new StringBuilder();
                        v2_6.append("群聊名称：");
                        v2_6.append(v0_16);
                        v1_9.setText(v2_6.toString());
                    }
                }
            }
        }
        this.e = ((android.widget.EditText) this.findViewById(2131362946));
        this.findViewById(2131363489).setOnClickListener(new com.yunke.helper.ui.contacts.f(this));
        this.e.addTextChangedListener(new com.yunke.helper.ui.contacts.GroupSettingNameActivity$1(this));
        this.c.setOnClickListener(new com.yunke.helper.ui.contacts.GroupSettingNameActivity$2(this));
        return;
    }

    public void onClick(android.view.View p1)
    {
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558568;
    }
}
