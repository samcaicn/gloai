package com.yunke.helper.ui.contacts;
public class MyClientCreateGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private java.util.ArrayList a;
    private android.widget.GridView b;
    private android.widget.BaseAdapter c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private android.widget.TextView g;

    public MyClientCreateGroupActivity()
    {
        this.c = 0;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1, android.view.View p2)
    {
        p1.P(p1, "备注", 103);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1, android.view.View p2)
    {
        p1.P(p1, "修改群聊名称", 100);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1, android.view.View p2)
    {
        p1.getClass();
        p1.startActivityForResult(new android.content.Intent(p1, com.yunke.helper.ui.contacts.GroupSettingNoteActivity), 102);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1, android.view.View p2)
    {
        p1.P(p1, "我在群里的昵称", 104);
        return;
    }

    private void N()
    {
        this.b = ((android.widget.GridView) this.findViewById(2131363255));
        android.widget.GridView v0_5 = new com.yunke.helper.ui.contacts.MyClientCreateGroupActivity$1(this, this.a, 2131559594);
        this.c = v0_5;
        this.b.setAdapter(v0_5);
        this.b.setOnTouchListener(new com.yunke.helper.ui.contacts.MyClientCreateGroupActivity$2(this));
        return;
    }

    private void O(androidx.constraintlayout.widget.Group p4, android.view.View$OnClickListener p5)
    {
        int[] v4_1 = p4.getReferencedIds();
        int v0 = v4_1.length;
        int v1 = 0;
        while (v1 < v0) {
            this.findViewById(v4_1[v1]).setOnClickListener(p5);
            v1++;
        }
        return;
    }

    private void P(android.app.Activity p3, String p4, int p5)
    {
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.helper.ui.contacts.GroupSettingNameActivity);
        v0_1.putExtra("title", p4);
        if ("备注".equals(p4)) {
            v0_1.putExtra("groupName", this.d.getText().toString());
        }
        p3.startActivityForResult(v0_1, p5);
        return;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.Group v0_0 = this.getIntent();
        if (v0_0 != null) {
            this.a = ((java.util.ArrayList) v0_0.getSerializableExtra("data"));
        }
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "创建群聊");
        this.d = ((android.widget.TextView) this.findViewById(2131365384));
        this.e = ((android.widget.TextView) this.findViewById(2131365878));
        this.f = ((android.widget.TextView) this.findViewById(2131365385));
        this.g = ((android.widget.TextView) this.findViewById(2131365382));
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363286)), new com.yunke.helper.ui.contacts.k(this));
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363298)), new com.yunke.helper.ui.contacts.l(this));
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363287)), new com.yunke.helper.ui.contacts.m(this));
        this.O(((androidx.constraintlayout.widget.Group) this.findViewById(2131363299)), new com.yunke.helper.ui.contacts.n(this));
        this.N();
        return;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if (p4 != null) {
            android.widget.TextView v3_4 = p4.getStringExtra("message");
            if (!android.text.TextUtils.isEmpty(v3_4)) {
                if (p2 != 100) {
                    if (p2 != 103) {
                        if (p2 == 104) {
                            this.g.setText(v3_4);
                        }
                    } else {
                        this.f.setText(v3_4);
                    }
                } else {
                    this.d.setText(v3_4);
                }
            }
            android.widget.TextView v2_5 = p4.getStringExtra("group_note");
            if (!android.text.TextUtils.isEmpty(v2_5)) {
                this.e.setText(v2_5);
            }
        }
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
        return 2131558545;
    }
}
