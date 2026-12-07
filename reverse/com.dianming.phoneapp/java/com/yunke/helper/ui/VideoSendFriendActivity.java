package com.yunke.helper.ui;
public class VideoSendFriendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.kyleduo.switchbutton.SwitchButton a;
    private android.widget.Button b;
    private int c;
    private com.yunke.view.TitlebarUI d;
    private com.yunke.helper.ui.navigation.AppBarUi e;
    private int f;
    private android.widget.EditText g;
    private android.widget.RelativeLayout h;

    public VideoSendFriendActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.VideoSendFriendActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "转发视频", String.valueOf(41));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi K(com.yunke.helper.ui.VideoSendFriendActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic android.widget.RelativeLayout L(com.yunke.helper.ui.VideoSendFriendActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic void M(com.yunke.helper.ui.VideoSendFriendActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    static bridge synthetic void N(com.yunke.helper.ui.VideoSendFriendActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    private void O(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(41)).enqueue(new com.yunke.helper.ui.VideoSendFriendActivity$4(this, p4));
        return;
    }

    private void P()
    {
        this.d.a(this, "转发视频");
        this.d.d();
        this.d.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.d.setLeftIvResId(2131232111);
        this.d.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        this.d.setRightText("视频教程");
        this.d.setRightColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.d.setTitleClickListener(new com.yunke.helper.ui.VideoSendFriendActivity$3(this));
        return;
    }

    protected void initView()
    {
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.a = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.d = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.e = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        android.view.View v0_10 = ((android.widget.Button) this.findViewById(2131361952));
        this.b = v0_10;
        v0_10.setOnClickListener(this);
        this.a.setChecked(1);
        this.P();
        this.O(this);
        this.g = ((android.widget.EditText) this.findViewById(2131363102));
        this.h = ((android.widget.RelativeLayout) this.findViewById(2131364367));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(41).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.VideoSendFriendActivity$1(this));
        }
        this.a.setOnCheckedChangeListener(new com.yunke.helper.ui.VideoSendFriendActivity$2(this));
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.f8(this));
        return;
    }

    public void onClick(android.view.View p4)
    {
        if ((p4.getId() == 2131361952) && (com.yunke.helper.f0.a())) {
            if (!com.yunke.common.utils.b0.n()) {
                int v4_2 = this.c;
                if (v4_2 != 1) {
                    if (v4_2 != 2) {
                        if (v4_2 != 0) {
                            return;
                        } else {
                            new com.yunke.helper.r0(this).show();
                            return;
                        }
                    } else {
                        new com.yunke.helper.s0(this, 0, 41).show();
                        return;
                    }
                }
            }
            if (com.yunke.helper.task.m4.P4(this)) {
                if (!this.a.isChecked()) {
                    com.yunke.helper.task.data.y0.B0(1, "");
                } else {
                    com.yunke.helper.task.data.y0.B0(0, this.g.getText().toString());
                }
                if ((!com.yunke.common.utils.b0.n()) && (this.c == 1)) {
                    com.yunke.helper.task.data.b0.b(41, this.f);
                }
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
        return 2131558691;
    }
}
