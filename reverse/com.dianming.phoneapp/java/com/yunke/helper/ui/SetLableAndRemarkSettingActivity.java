package com.yunke.helper.ui;
public class SetLableAndRemarkSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.LinearLayout a;
    private com.yunke.view.TitlebarUI b;
    private android.widget.Button c;
    private android.widget.TextView d;
    private android.widget.EditText e;
    private android.widget.TextView f;
    private android.widget.EditText g;
    private android.widget.TextView h;
    private android.widget.RelativeLayout i;
    private android.widget.TextView j;
    private android.widget.TextView k;
    private android.widget.TextView l;
    private android.widget.LinearLayout m;
    private android.widget.LinearLayout n;
    private android.widget.LinearLayout o;
    private java.util.ArrayList p;
    private android.widget.ImageView q;
    private int r;

    public SetLableAndRemarkSettingActivity()
    {
        return;
    }

    static bridge synthetic android.widget.RelativeLayout J(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.TextView L(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.LinearLayout N(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic android.widget.LinearLayout O(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic android.widget.LinearLayout P(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0, int p1)
    {
        p0.r = p1;
        return;
    }

    static bridge synthetic String R(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        return p0.T();
    }

    static bridge synthetic void S(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p0)
    {
        p0.U();
        return;
    }

    private String T()
    {
        String v0_3 = this.p.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void U()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.T())) {
            v0_1 = this.j.getText().toString();
        } else {
            v0_1 = this.k.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.SetLableAndRemarkSettingActivity$3(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.SetLableAndRemarkSettingActivity$4(this)).show();
        return;
    }

    public static void V(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.SetLableAndRemarkSettingActivity));
        return;
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "标签备注");
        this.a = ((android.widget.LinearLayout) this.findViewById(2131362831));
        this.b = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.d = ((android.widget.TextView) this.findViewById(2131364841));
        this.e = ((android.widget.EditText) this.findViewById(2131363102));
        this.f = ((android.widget.TextView) this.findViewById(2131364844));
        this.g = ((android.widget.EditText) this.findViewById(2131363077));
        this.h = ((android.widget.TextView) this.findViewById(2131364827));
        this.c = ((android.widget.Button) this.findViewById(2131361952));
        this.q = ((android.widget.ImageView) this.findViewById(2131363351));
        this.i = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.j = ((android.widget.TextView) this.findViewById(2131364836));
        this.k = ((android.widget.TextView) this.findViewById(2131364837));
        this.l = ((android.widget.TextView) this.findViewById(2131364838));
        this.p = new java.util.ArrayList();
        android.widget.RelativeLayout v0_47 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.m = v0_47;
        this.p.add(v0_47);
        this.m.setSelected(1);
        android.widget.RelativeLayout v0_51 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.n = v0_51;
        this.p.add(v0_51);
        android.widget.RelativeLayout v0_54 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.o = v0_54;
        this.p.add(v0_54);
        this.c.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.i.setVisibility(8);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(29).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.SetLableAndRemarkSettingActivity$1(this));
        }
        this.i.setOnClickListener(new com.yunke.helper.ui.SetLableAndRemarkSettingActivity$2(this));
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        android.widget.TextView v6_28 = this.r;
                        if (v6_28 != 1) {
                            if (v6_28 != 2) {
                                if (v6_28 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 29).show();
                                return;
                            }
                        }
                    }
                    android.widget.TextView v6_31 = this.e.getText().toString();
                    String v2_4 = this.g.getText().toString();
                    if ((!android.text.TextUtils.isEmpty(v6_31)) || (!android.text.TextUtils.isEmpty(v2_4))) {
                        if ((!com.yunke.common.utils.b0.n()) && (this.r == 1)) {
                            com.yunke.helper.task.data.b0.b(29, 10);
                        }
                        String v1_9;
                        android.widget.LinearLayout v0_1 = this.T();
                        String v1_1 = new StringBuilder();
                        v1_1.append(v2_4);
                        v1_1.append(" #,# ");
                        v1_1.append(v6_31);
                        android.widget.TextView v6_1 = v1_1.toString();
                        if (!"0".equals(v0_1)) {
                            String v1_6;
                            if (!"1".equals(v0_1)) {
                                v1_6 = this.j;
                            } else {
                                v1_6 = this.k;
                            }
                            v1_9 = v1_6.getText().toString();
                        } else {
                            v1_9 = "";
                        }
                        if (!com.yunke.helper.task.m4.D4(this, v6_1, v1_9, v0_1)) {
                        } else {
                            this.finish();
                        }
                    } else {
                        com.yunke.helper.util.f.a("请输入备注或标签");
                        return;
                    }
                }
            case 2131365354:
            case 2131365356:
            case 2131365613:
                android.widget.LinearLayout v0_6 = this.p.iterator();
                while (v0_6.hasNext()) {
                    String v4;
                    int v3_1 = ((android.widget.LinearLayout) v0_6.next());
                    if (v3_1 != p6) {
                        v4 = 0;
                    } else {
                        v4 = 1;
                    }
                    v3_1.setSelected(v4);
                }
                if (p6 != this.m) {
                    if (p6 != this.n) {
                        if (p6 != this.o) {
                        } else {
                            this.i.setVisibility(0);
                            this.j.setVisibility(0);
                            this.k.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.j.getText().toString())) {
                                this.l.setVisibility(8);
                                return;
                            } else {
                                this.U();
                                return;
                            }
                        }
                    } else {
                        this.i.setVisibility(0);
                        this.k.setVisibility(0);
                        this.j.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.k.getText().toString().trim())) {
                            this.l.setVisibility(8);
                            return;
                        } else {
                            this.U();
                            return;
                        }
                    }
                } else {
                    this.i.setVisibility(8);
                    return;
                }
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
        return 2131558661;
    }
}
