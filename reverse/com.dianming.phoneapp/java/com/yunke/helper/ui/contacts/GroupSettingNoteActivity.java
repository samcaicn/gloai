package com.yunke.helper.ui.contacts;
public class GroupSettingNoteActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.EditText a;
    private android.widget.TextView b;

    public GroupSettingNoteActivity()
    {
        return;
    }

    static bridge synthetic android.widget.EditText J(com.yunke.helper.ui.contacts.GroupSettingNoteActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.contacts.GroupSettingNoteActivity p0)
    {
        return p0.b;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "群公告");
        this.a = ((android.widget.EditText) this.findViewById(2131362946));
        android.widget.EditText v0_7 = ((android.widget.TextView) this.findViewById(2131365728));
        this.b = v0_7;
        v0_7.setOnClickListener(new com.yunke.helper.ui.contacts.GroupSettingNoteActivity$1(this));
        this.a.addTextChangedListener(new com.yunke.helper.ui.contacts.GroupSettingNoteActivity$2(this));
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
        return 2131558569;
    }
}
