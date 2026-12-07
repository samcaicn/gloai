package com.yunke.helper.ui;
public class VoiceSendGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private android.widget.EditText a;
    private android.widget.EditText b;
    private android.widget.EditText c;
    private com.yunke.view.TitlebarUI d;
    private android.widget.Button e;
    private android.widget.RelativeLayout f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.LinearLayout j;
    private android.widget.LinearLayout k;
    private android.widget.LinearLayout l;
    private java.util.ArrayList m;
    private android.widget.ImageView n;
    private android.widget.TextView o;
    private String p;
    private String q;
    private int r;
    private String s;
    private com.kyleduo.switchbutton.SwitchButton t;
    private boolean u;
    private int v;
    private com.google.android.material.appbar.AppBarLayout w;
    private android.widget.RelativeLayout x;
    private com.yunke.helper.ui.navigation.AppBarUi y;
    private int z;

    public VoiceSendGroupActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi J(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.y;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.o;
    }

    static bridge synthetic android.widget.RelativeLayout L(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView O(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic com.yunke.view.TitlebarUI P(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.LinearLayout Q(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic android.widget.LinearLayout R(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.LinearLayout S(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic int T(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.v;
    }

    static bridge synthetic void U(com.yunke.helper.ui.VoiceSendGroupActivity p0, int p1)
    {
        p0.z = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.helper.ui.VoiceSendGroupActivity p0, int p1)
    {
        p0.r = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.VoiceSendGroupActivity p0, String p1)
    {
        p0.s = p1;
        return;
    }

    static bridge synthetic String X(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        return p0.e0();
    }

    static bridge synthetic void Y(com.yunke.helper.ui.VoiceSendGroupActivity p0)
    {
        p0.f0();
        return;
    }

    static bridge synthetic void Z(com.yunke.helper.ui.VoiceSendGroupActivity p0, String p1, int p2)
    {
        p0.g0(p1, p2);
        return;
    }

    private void a0(String p4, int p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.add(new com.yunke.common.net.entity.DownloadModel(p4, "audio"));
            com.yunke.service.DownloadResourcesService.n(this, v0_2, new com.yunke.helper.ui.VoiceSendGroupActivity$9(this, p5));
            return;
        } else {
            return;
        }
    }

    private void b0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(66)).enqueue(new com.yunke.helper.ui.VoiceSendGroupActivity$5(this, p5, p4));
        return;
    }

    private void c0(android.app.Activity p3)
    {
        this.w.addOnOffsetChangedListener(new com.yunke.helper.ui.VoiceSendGroupActivity$6(this, p3));
        return;
    }

    private void d0()
    {
        this.d.d();
        this.d.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.d.setLeftIvResId(2131232111);
        return;
    }

    private String e0()
    {
        String v0_3 = this.m.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void f0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.e0())) {
            v0_1 = this.g.getText().toString();
        } else {
            v0_1 = this.h.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.VoiceSendGroupActivity$7(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.VoiceSendGroupActivity$8(this)).show();
        return;
    }

    private void g0(String p11, int p12)
    {
        int v3 = 0;
        String v7 = "";
        if (p12 > 55) {
            String v8_6;
            com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
            String v0_6 = new StringBuilder();
            v0_6.append("http://wxz.et-b.cn/share/audio.html?audio=");
            v0_6.append(p11);
            String v0_14 = v0_6.toString();
            if (android.text.TextUtils.isEmpty(this.b.getText().toString().trim())) {
                v8_6 = "语音转发";
            } else {
                v8_6 = this.b.getText().toString().trim();
            }
            String v9_5;
            if (android.text.TextUtils.isEmpty(this.c.getText().toString().trim())) {
                v9_5 = "语音转发服务";
            } else {
                v9_5 = this.c.getText().toString().trim();
            }
            if (com.yunke.helper.task.m4.l4(this, p11, v8_6, v9_5, v0_14)) {
                String v0_20;
                int v11_15 = this.e0();
                if (android.text.TextUtils.isEmpty(this.a.getText().toString().trim())) {
                    v0_20 = "";
                } else {
                    v0_20 = this.a.getText().toString().trim();
                }
                com.yunke.helper.task.data.h0.q0(v0_20, "1", p12);
                if (!"无".equals(this.o.getText().toString())) {
                    v3 = Integer.valueOf(this.s).intValue();
                }
                if (!"0".equals(v11_15)) {
                    CharSequence v12_20;
                    if (!"1".equals(v11_15)) {
                        v12_20 = this.g;
                    } else {
                        v12_20 = this.h;
                    }
                    v7 = v12_20.getText().toString();
                }
                com.yunke.helper.task.data.w.P(v3, v7, v11_15);
                com.yunke.helper.task.data.o0.E(this.t.isChecked());
                if ((!com.yunke.common.utils.b0.n()) && (this.r == 1)) {
                    com.yunke.helper.task.data.b0.b(66, this.z);
                }
                this.finish();
                com.yunke.common.utils.f.a();
            }
        } else {
            com.yunke.common.utils.b0.s("group_voice_file_path", p11);
            if (com.yunke.helper.task.m4.U4(this, this.v)) {
                String v0_10;
                int v11_8 = this.e0();
                if (android.text.TextUtils.isEmpty(this.a.getText().toString().trim())) {
                    v0_10 = "";
                } else {
                    v0_10 = this.a.getText().toString().trim();
                }
                com.yunke.helper.task.data.h0.q0(v0_10, "1", p12);
                if (!"无".equals(this.o.getText().toString())) {
                    v3 = Integer.valueOf(this.s).intValue();
                }
                if (!"0".equals(v11_8)) {
                    CharSequence v12_10;
                    if (!"1".equals(v11_8)) {
                        v12_10 = this.g;
                    } else {
                        v12_10 = this.h;
                    }
                    v7 = v12_10.getText().toString();
                }
                com.yunke.helper.task.data.w.P(v3, v7, v11_8);
                com.yunke.helper.task.data.o0.E(this.t.isChecked());
                if ((!com.yunke.common.utils.b0.n()) && (this.r == 1)) {
                    com.yunke.helper.task.data.b0.b(66, this.z);
                }
                this.finish();
                com.yunke.common.utils.f.a();
                return;
            }
        }
        return;
    }

    private void h0(String p3)
    {
        if (!com.yunke.helper.ui.VoiceUtils.e(p3)) {
            String v3_2 = this.p;
            String v0_2 = new StringBuilder();
            v0_2.append(this.p);
            v0_2.append(".mp3");
            com.fulongbin.decoder.Silk.c(v3_2, v0_2.toString());
        }
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_26;
        android.widget.RelativeLayout v0_0 = this.getIntent();
        this.p = v0_0.getStringExtra("path");
        this.q = v0_0.getStringExtra("voiceFlag");
        this.u = v0_0.getBooleanExtra("collect", 1);
        this.v = v0_0.getIntExtra("voiceLength", 0);
        this.w = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.x = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.y = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        android.widget.RelativeLayout v0_43 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.d = v0_43;
        v0_43.a(this, "语音转发微信群");
        this.a = ((android.widget.EditText) this.findViewById(2131363089));
        this.b = ((android.widget.EditText) this.findViewById(2131363117));
        this.c = ((android.widget.EditText) this.findViewById(2131363058));
        this.e = ((android.widget.Button) this.findViewById(2131361952));
        this.n = ((android.widget.ImageView) this.findViewById(2131363351));
        this.o = ((android.widget.TextView) this.findViewById(2131362947));
        this.t = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364743));
        this.f = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.g = ((android.widget.TextView) this.findViewById(2131364836));
        this.h = ((android.widget.TextView) this.findViewById(2131364837));
        this.i = ((android.widget.TextView) this.findViewById(2131364838));
        this.m = new java.util.ArrayList();
        android.widget.RelativeLayout v0_3 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.j = v0_3;
        this.m.add(v0_3);
        this.j.setSelected(1);
        android.widget.RelativeLayout v0_7 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.k = v0_7;
        this.m.add(v0_7);
        android.widget.RelativeLayout v0_10 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.l = v0_10;
        this.m.add(v0_10);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.f.setVisibility(8);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.d0();
        this.c0(this);
        if (!com.yunke.helper.o0.e()) {
            v0_26 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_26 = "无限制";
        }
        this.b0(this, v0_26);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(66).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.VoiceSendGroupActivity$3(this));
        }
        this.f.setOnClickListener(new com.yunke.helper.ui.VoiceSendGroupActivity$4(this));
        return;
    }

    public void onClick(android.view.View p5)
    {
        switch (p5.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        retrofit2.Call v5_40 = this.r;
                        if (v5_40 != 1) {
                            if (v5_40 != 2) {
                                if (v5_40 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 1, 66).show();
                                return;
                            }
                        }
                    }
                    com.yunke.common.utils.f.c(this);
                    retrofit2.Call v5_41 = this.p;
                    if (!this.u) {
                        com.yunke.helper.ui.VoiceSendGroupActivity$1 v0_30 = this.v;
                        if (v0_30 <= 55) {
                            this.a0(v5_41, v0_30);
                            return;
                        }
                    }
                    if (!"2".equals(this.q)) {
                        com.yunke.helper.ui.VoiceSendGroupActivity$1 v0_33 = this.v;
                        if (v0_33 > 55) {
                            this.g0(this.p, v0_33);
                        } else {
                            this.a0(v5_41, v0_33);
                            return;
                        }
                    } else {
                        if (this.v > 55) {
                            com.yunke.helper.ui.VoiceSendGroupActivity$1 v0_3 = new StringBuilder();
                            v0_3.append(com.yunke.material.f.x);
                            v0_3.append(i3.b.a(this.p));
                            v0_3.append(".mp3");
                            if ((!new java.io.File(v0_3.toString()).exists()) && (this.u)) {
                                this.h0(v5_41);
                                retrofit2.Call v5_2 = new StringBuilder();
                                v5_2.append(this.p);
                                v5_2.append(".mp3");
                                com.yunke.helper.ui.VoiceSendGroupActivity$1 v0_10 = new java.io.File(v5_2.toString());
                                ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v0_10.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v0_10))).enqueue(new com.yunke.helper.ui.VoiceSendGroupActivity$1(this));
                                return;
                            } else {
                                this.g0(this.p, this.v);
                                return;
                            }
                        } else {
                            this.h0(v5_41);
                            retrofit2.Call v5_11 = new StringBuilder();
                            v5_11.append(this.p);
                            v5_11.append(".mp3");
                            this.g0(v5_11.toString(), this.v);
                            return;
                        }
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.VoiceSendGroupActivity$2(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                com.yunke.helper.ui.VoiceSendGroupActivity$1 v0_25 = this.m.iterator();
                while(true) {
                    int v3 = 0;
                    if (!v0_25.hasNext()) {
                        break;
                    }
                    String v2_4 = ((android.widget.LinearLayout) v0_25.next());
                    if (v2_4 == p5) {
                        v3 = 1;
                    }
                    v2_4.setSelected(v3);
                }
                if (p5 != this.j) {
                    if (p5 != this.k) {
                        if (p5 != this.l) {
                        } else {
                            this.f.setVisibility(0);
                            this.g.setVisibility(0);
                            this.h.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.g.getText().toString())) {
                                this.i.setVisibility(8);
                                return;
                            } else {
                                this.f0();
                                return;
                            }
                        }
                    } else {
                        this.f.setVisibility(0);
                        this.h.setVisibility(0);
                        this.g.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.h.getText().toString().trim())) {
                            this.i.setVisibility(8);
                            return;
                        } else {
                            this.f0();
                            return;
                        }
                    }
                } else {
                    this.f.setVisibility(8);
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
        return 2131560496;
    }
}
