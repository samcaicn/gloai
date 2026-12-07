package com.yunke.helper.ui;
public class WeWorkMassSendFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private static int R = 1;
    private static int S = 3;
    private com.kyleduo.switchbutton.SwitchButton A;
    private android.widget.RelativeLayout B;
    private android.widget.TextView C;
    android.widget.GridView D;
    private String E;
    private com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter F;
    private java.util.ArrayList G;
    private java.util.ArrayList H;
    private int I;
    private android.widget.TextView J;
    private String K;
    private com.google.android.material.appbar.AppBarLayout L;
    private android.widget.RelativeLayout M;
    private com.yunke.helper.ui.navigation.AppBarUi N;
    private int O;
    java.util.ArrayList P;
    java.util.ArrayList Q;
    private com.yunke.view.TitlebarUI a;
    private android.widget.TextView b;
    private android.widget.TextView c;
    private android.widget.TextView d;
    private android.widget.TextView e;
    private android.widget.TextView f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.Button i;
    private int j;
    private java.util.ArrayList k;
    private java.util.ArrayList l;
    private java.util.ArrayList m;
    private java.util.ArrayList n;
    private android.widget.LinearLayout o;
    private android.widget.LinearLayout p;
    private android.widget.LinearLayout q;
    private android.widget.RelativeLayout r;
    private android.widget.LinearLayout s;
    private android.widget.LinearLayout t;
    private android.widget.EditText u;
    private android.widget.TextView v;
    private android.widget.TextView w;
    private android.widget.RelativeLayout x;
    private android.widget.RelativeLayout y;
    private android.widget.RelativeLayout z;

    static WeWorkMassSendFriendSettingActivity()
    {
        return;
    }

    public WeWorkMassSendFriendSettingActivity()
    {
        this.P = new java.util.ArrayList();
        this.Q = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p6, java.util.LinkedList p7)
    {
        p6.getClass();
        long v0_3 = new java.io.File(com.yunke.helper.task.m4.a).listFiles();
        int v1_1 = v0_3.length;
        int v2_2 = 0;
        while (v2_2 < v1_1) {
            String v3_3 = v0_3[v2_2];
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.i0(p6, v3_3.getAbsolutePath());
            v3_3.delete();
            v2_2++;
        }
        long v0_1 = System.currentTimeMillis();
        int v2_1 = (p7.size() - 1);
        while (v2_1 >= 0) {
            String v3_1 = new StringBuilder();
            v3_1.append(com.yunke.helper.task.m4.a);
            v3_1.append(System.currentTimeMillis());
            v3_1.append(".jpg");
            String v3_2 = v3_1.toString();
            com.yunke.common.utils.m.c(((java.io.File) p7.get(v2_1)).getAbsolutePath(), v3_2);
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.m0(p6, v3_2, v0_1, (p7.size() - v2_1));
            v2_1--;
        }
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p6, java.util.LinkedList p7)
    {
        p6.getClass();
        long v0_3 = new java.io.File(com.yunke.helper.task.m4.a).listFiles();
        int v1_1 = v0_3.length;
        int v2_2 = 0;
        while (v2_2 < v1_1) {
            String v3_5 = v0_3[v2_2];
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.i0(p6, v3_5.getAbsolutePath());
            v3_5.delete();
            v2_2++;
        }
        long v0_1 = System.currentTimeMillis();
        int v2_1 = (p7.size() - 1);
        while (v2_1 >= 0) {
            ((java.io.File) p7.get(v2_1)).getAbsolutePath();
            String v3_3 = new StringBuilder();
            v3_3.append(com.yunke.helper.task.m4.a);
            v3_3.append(System.currentTimeMillis());
            v3_3.append(".jpg");
            String v3_4 = v3_3.toString();
            com.yunke.common.utils.m.c(((java.io.File) p7.get(v2_1)).getAbsolutePath(), v3_4);
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.m0(p6, v3_4, v0_1, (p7.size() - v2_1));
            v2_1--;
        }
        return;
    }

    static bridge synthetic String L(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.E;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi N(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.N;
    }

    static bridge synthetic android.widget.TextView O(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.J;
    }

    static bridge synthetic int P(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic java.util.ArrayList Q(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.H;
    }

    static bridge synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter R(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.F;
    }

    static bridge synthetic android.widget.RelativeLayout S(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.r;
    }

    static bridge synthetic android.widget.TextView T(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView U(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView V(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic com.yunke.view.TitlebarUI W(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic android.widget.LinearLayout X(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic android.widget.LinearLayout Y(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic android.widget.LinearLayout Z(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.q;
    }

    static bridge synthetic void a0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0, int p1)
    {
        p0.O = p1;
        return;
    }

    static bridge synthetic void b0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0, int p1)
    {
        p0.j = p1;
        return;
    }

    static bridge synthetic void c0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0, int p1)
    {
        p0.I = p1;
        return;
    }

    static bridge synthetic void d0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0, String p1)
    {
        p0.K = p1;
        return;
    }

    static bridge synthetic String e0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        return p0.n0();
    }

    static bridge synthetic void f0(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p0)
    {
        p0.u0();
        return;
    }

    static bridge synthetic int g0()
    {
        return com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.R;
    }

    static bridge synthetic int h0()
    {
        return com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S;
    }

    public static void i0(android.content.Context p2, String p3)
    {
        try {
            p2.getContentResolver().delete(android.provider.MediaStore$Images$Media.EXTERNAL_CONTENT_URI, "_data=?", new String[] {p3}));
        } catch (Exception) {
        }
        return;
    }

    private void j0(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(81)).enqueue(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$3(this, p4));
        return;
    }

    private void k0(android.app.Activity p3)
    {
        this.L.addOnOffsetChangedListener(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$4(this, p3));
        return;
    }

    private void l0()
    {
        this.a.d();
        this.a.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.a.setLeftIvResId(2131232111);
        return;
    }

    public static void m0(android.content.Context p0, String p1, long p2, int p4)
    {
        com.yunke.helper.task.m4.S1(p0, p1, p2, p4);
        return;
    }

    private String n0()
    {
        String v0_3 = this.k.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private String o0()
    {
        String v0_3 = this.l.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    public static void p0(android.content.Context p1, java.util.ArrayList p2, long p3)
    {
        try {
            java.util.Iterator v2_1 = p2.iterator();
        } catch (Exception) {
            return;
        }
        while (v2_1.hasNext()) {
            com.yunke.helper.task.m4.U1(p1, ((String) v2_1.next()), p3);
        }
        return;
    }

    private String q0()
    {
        String v0_3 = this.n.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void r0(java.util.ArrayList p4)
    {
        this.Q.clear();
        int v0_1 = 0;
        while (v0_1 < p4.size()) {
            String v1_1 = ((String) p4.get(v0_1));
            if (!this.P.contains(v1_1)) {
                this.Q.add(v1_1);
            }
            v0_1++;
        }
        new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$7(this).start();
        return;
    }

    private boolean s0(String p3)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        v0_1.add(new java.io.File(p3));
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.m8(this, v0_1));
        return 1;
    }

    private boolean t0(java.util.List p4)
    {
        java.util.LinkedList v0_1 = new java.util.LinkedList();
        int v4_2 = p4.iterator();
        while (v4_2.hasNext()) {
            v0_1.add(new java.io.File(((String) v4_2.next())));
        }
        com.yunke.helper.w0.a().c(new com.yunke.helper.ui.n8(this, v0_1));
        return 1;
    }

    private void u0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.n0())) {
            v0_1 = this.f.getText().toString();
        } else {
            v0_1 = this.g.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$8(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$9(this)).show();
        return;
    }

    private String v0()
    {
        String v0_3 = this.m.iterator();
        while (v0_3.hasNext()) {
            android.widget.RelativeLayout v1_0 = ((android.widget.RelativeLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    protected void initView()
    {
        this.E = this.getExternalCacheDir().getAbsolutePath();
        retrofit2.Call v0_140 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.a = v0_140;
        v0_140.a(this, "客户分享");
        this.b = ((android.widget.TextView) this.findViewById(2131361890));
        this.i = ((android.widget.Button) this.findViewById(2131361952));
        this.L = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.M = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.N = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        this.l = new java.util.ArrayList();
        this.c = ((android.widget.TextView) this.findViewById(2131366215));
        this.d = ((android.widget.TextView) this.findViewById(2131365610));
        this.e = ((android.widget.TextView) this.findViewById(2131365922));
        this.d.setSelected(1);
        this.l.add(this.c);
        this.l.add(this.d);
        this.l.add(this.e);
        this.k = new java.util.ArrayList();
        retrofit2.Call v0_137 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.o = v0_137;
        this.k.add(v0_137);
        this.o.setSelected(1);
        retrofit2.Call v0_142 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.p = v0_142;
        this.k.add(v0_142);
        retrofit2.Call v0_145 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.q = v0_145;
        this.k.add(v0_145);
        retrofit2.Call v0_148 = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.r = v0_148;
        v0_148.setVisibility(8);
        this.f = ((android.widget.TextView) this.findViewById(2131364836));
        this.g = ((android.widget.TextView) this.findViewById(2131364837));
        this.h = ((android.widget.TextView) this.findViewById(2131364838));
        this.s = ((android.widget.LinearLayout) this.findViewById(2131363997));
        this.t = ((android.widget.LinearLayout) this.findViewById(2131364001));
        this.u = ((android.widget.EditText) this.findViewById(2131363120));
        this.v = ((android.widget.TextView) this.findViewById(2131365694));
        this.w = ((android.widget.TextView) this.findViewById(2131366117));
        retrofit2.Call v0_28 = new java.util.ArrayList();
        this.n = v0_28;
        v0_28.add(this.v);
        this.v.setSelected(1);
        this.n.add(this.w);
        this.x = ((android.widget.RelativeLayout) this.findViewById(2131365654));
        this.y = ((android.widget.RelativeLayout) this.findViewById(2131365653));
        this.z = ((android.widget.RelativeLayout) this.findViewById(2131365695));
        retrofit2.Call v0_42 = new java.util.ArrayList();
        this.m = v0_42;
        v0_42.add(this.x);
        this.x.setSelected(1);
        this.t.setVisibility(8);
        this.m.add(this.y);
        this.m.add(this.z);
        this.A = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364738));
        this.D = ((android.widget.GridView) this.findViewById(2131363255));
        retrofit2.Call v0_56 = new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$PublishTopicAdapter(this, this, 0);
        this.F = v0_56;
        this.D.setAdapter(v0_56);
        this.H = new java.util.ArrayList();
        this.G = new java.util.ArrayList();
        this.B = ((android.widget.RelativeLayout) this.findViewById(2131364715));
        this.C = ((android.widget.TextView) this.findViewById(2131365855));
        this.J = ((android.widget.TextView) this.findViewById(2131362947));
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.J.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.i.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.q.setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.y.setOnClickListener(this);
        this.z.setOnClickListener(this);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.l0();
        this.k0(this);
        this.j0(this);
        retrofit2.Call v0_100 = com.yunke.common.utils.b0.e("key_wework_mass_group_start_count", 0);
        if (v0_100 > null) {
            retrofit2.Call v0_101 = (v0_100 + 1);
            this.j = v0_101;
            this.b.setText(String.format("从第%s个人开始群发", new Object[] {Integer.valueOf(v0_101)})));
            this.b.setSelected(1);
        }
        this.r.setOnClickListener(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$1(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(81).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$2(this));
        }
        return;
    }

    protected void onActivityResult(int p3, int p4, android.content.Intent p5)
    {
        super.onActivityResult(p3, p4, p5);
        if (p3 != com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S) {
            if ((p3 == com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.R) && (p4 == -1)) {
                this.G.clear();
                java.util.ArrayList v3_1 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p5);
                if (v3_1 != null) {
                    java.util.ArrayList v3_2 = v3_1.iterator();
                    while (v3_2.hasNext()) {
                        this.G.add(com.yunke.common.utils.z.b(this, ((com.luck.picture.lib.entity.LocalMedia) v3_2.next()).getPath()));
                    }
                }
                com.yunke.common.utils.f.c(this);
                this.r0(this.G);
            }
        } else {
            if (p4 == -1) {
                java.util.ArrayList v3_5 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p5).iterator();
                while (v3_5.hasNext()) {
                    this.H.add(((com.luck.picture.lib.entity.LocalMedia) v3_5.next()).getRealPath());
                }
                com.yunke.common.utils.f.c(this);
                this.F.d(this.H, 1);
                com.yunke.common.utils.f.a();
                return;
            }
        }
        return;
    }

    public void onClick(android.view.View p10)
    {
        switch (p10.getId()) {
            case 2131361890:
            case 2131363353:
            case 2131363928:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(com.yunke.common.utils.b0.e("key_wework_mass_group_start_count", 1))}))).f(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$6(this)).show();
                return;
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        java.util.ArrayList v10_24 = this.I;
                        if (v10_24 != 1) {
                            if (v10_24 != 2) {
                                if (v10_24 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 0, 81).show();
                                return;
                            }
                        }
                    }
                    java.util.ArrayList v10_25 = this.v0();
                    if ((!"text".equals(v10_25)) || (!android.text.TextUtils.isEmpty(this.u.getText().toString()))) {
                        if ((!"all".equals(v10_25)) || ((!android.text.TextUtils.isEmpty(this.u.getText().toString())) || ((this.P.size() != 0) || (this.H.size() != 0)))) {
                            if ((!"photo".equals(v10_25)) || ((this.P.size() != 0) || (this.H.size() != 0))) {
                                if (!"text".equals(v10_25)) {
                                    com.yunke.common.utils.f.c(this);
                                    if (!"图片".equals(this.q0())) {
                                        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.p0(this, this.H, System.currentTimeMillis());
                                    } else {
                                        if (this.P.size() > 0) {
                                            this.t0(this.P);
                                        }
                                    }
                                }
                                this.n0();
                            } else {
                                com.yunke.helper.util.f.a("请选择要发送的图片或视频");
                                return;
                            }
                        } else {
                            com.yunke.helper.util.f.a("请输入发送内容或者选择图片");
                            return;
                        }
                    } else {
                        com.yunke.helper.util.f.a("请输入发送内容");
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity$5(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                long v0_29 = this.k.iterator();
                while (v0_29.hasNext()) {
                    int v2_0;
                    android.widget.TextView v1_3 = ((android.widget.LinearLayout) v0_29.next());
                    if (v1_3 != p10) {
                        v2_0 = 0;
                    } else {
                        v2_0 = 1;
                    }
                    v1_3.setSelected(v2_0);
                }
                if (p10 != this.o) {
                    if (p10 != this.p) {
                        if (p10 != this.q) {
                        } else {
                            this.r.setVisibility(0);
                            this.f.setVisibility(0);
                            this.g.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.f.getText().toString())) {
                                this.h.setVisibility(8);
                                return;
                            } else {
                                this.u0();
                                return;
                            }
                        }
                    } else {
                        this.r.setVisibility(0);
                        this.g.setVisibility(0);
                        this.f.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.g.getText().toString().trim())) {
                            this.h.setVisibility(8);
                            return;
                        } else {
                            this.u0();
                            return;
                        }
                    }
                } else {
                    this.r.setVisibility(8);
                    return;
                }
            case 2131365610:
            case 2131365922:
            case 2131366215:
                long v0_26 = this.l.iterator();
                while (v0_26.hasNext()) {
                    int v2_23;
                    android.widget.TextView v1_12 = ((android.widget.TextView) v0_26.next());
                    if (v1_12 != p10) {
                        v2_23 = 0;
                    } else {
                        v2_23 = 1;
                    }
                    v1_12.setSelected(v2_23);
                }
                break;
            case 2131365653:
            case 2131365654:
            case 2131365695:
                long v0_24 = this.m.iterator();
                while (v0_24.hasNext()) {
                    android.widget.RelativeLayout v8_0;
                    android.widget.LinearLayout v7_2 = ((android.widget.RelativeLayout) v0_24.next());
                    if (v7_2 != p10) {
                        v8_0 = 0;
                    } else {
                        v8_0 = 1;
                    }
                    v7_2.setSelected(v8_0);
                    android.widget.LinearLayout v7_3 = this.q0();
                    if (p10 != this.x) {
                        if (p10 != this.y) {
                            if (p10 == this.z) {
                                if (!"图片".equals(v7_3)) {
                                    this.C.setText("先发送视频");
                                } else {
                                    this.C.setText("先发送图片");
                                }
                                this.B.setVisibility(0);
                                this.t.setVisibility(0);
                                this.s.setVisibility(0);
                            }
                        } else {
                            this.B.setVisibility(8);
                            this.t.setVisibility(0);
                            this.s.setVisibility(8);
                        }
                    } else {
                        this.s.setVisibility(0);
                        this.t.setVisibility(8);
                    }
                }
                break;
            case 2131365694:
            case 2131366117:
                long v0_4 = this.n.iterator();
                while (v0_4.hasNext()) {
                    int v5_0;
                    android.widget.TextView v1_9 = ((android.widget.TextView) v0_4.next());
                    if (v1_9 != p10) {
                        v5_0 = 0;
                    } else {
                        v5_0 = 1;
                    }
                    v1_9.setSelected(v5_0);
                }
                if (p10 != this.v) {
                    if (p10 != this.w) {
                    } else {
                        this.C.setText("先发送视频");
                        this.F.d(this.H, 1);
                        return;
                    }
                } else {
                    this.C.setText("先发送图片");
                    com.yunke.common.utils.f.c(this);
                    this.F.d(this.P, 0);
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
        return 2131558707;
    }
}
