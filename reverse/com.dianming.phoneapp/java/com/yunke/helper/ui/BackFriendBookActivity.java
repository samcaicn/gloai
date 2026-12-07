package com.yunke.helper.ui;
public class BackFriendBookActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.view.TitlebarUI a;
    private android.widget.Button b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private java.util.ArrayList e;

    public BackFriendBookActivity()
    {
        return;
    }

    protected void initView()
    {
        this.a = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.b = ((android.widget.Button) this.findViewById(2131361952));
        this.c = ((android.widget.TextView) this.findViewById(2131365129));
        this.d = ((android.widget.TextView) this.findViewById(2131365130));
        this.a.a(this, "恢复好友");
        this.c.setSelected(1);
        android.widget.TextView v0_11 = new java.util.ArrayList();
        this.e = v0_11;
        v0_11.add(this.c);
        this.e.add(this.d);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.d.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p4)
    {
        switch (p4.getId()) {
            case 2131361952:
                if (!com.yunke.helper.task.m4.E2(this)) {
                } else {
                    this.finish();
                }
                break;
            case 2131365129:
            case 2131365130:
                java.util.Iterator v0_2 = this.e.iterator();
                while (v0_2.hasNext()) {
                    int v2;
                    android.widget.TextView v1_1 = ((android.widget.TextView) v0_2.next());
                    if (v1_1 != p4) {
                        v2 = 0;
                    } else {
                        v2 = 1;
                    }
                    v1_1.setSelected(v2);
                }
                break;
            default:
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558516;
    }
}
