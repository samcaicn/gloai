package com.yunke.helper.ui;
public class VoiceSendFriendActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private int A;
    private com.google.android.material.appbar.AppBarLayout B;
    private android.widget.RelativeLayout C;
    private com.yunke.helper.ui.navigation.AppBarUi D;
    private int E;
    private android.widget.EditText a;
    private android.widget.EditText b;
    private android.widget.EditText c;
    private com.yunke.view.TitlebarUI d;
    private android.widget.Button e;
    private android.widget.RelativeLayout f;
    private android.widget.TextView g;
    private android.widget.TextView h;
    private android.widget.TextView i;
    private android.widget.TextView j;
    private android.widget.LinearLayout k;
    private android.widget.LinearLayout l;
    private android.widget.LinearLayout m;
    private java.util.ArrayList n;
    private android.widget.ImageView o;
    private android.widget.TextView p;
    private java.util.ArrayList q;
    private android.widget.TextView r;
    private android.widget.TextView s;
    private android.widget.TextView t;
    private String u;
    private String v;
    private int w;
    private String x;
    private com.kyleduo.switchbutton.SwitchButton y;
    private boolean z;

    public VoiceSendFriendActivity()
    {
        return;
    }

    static bridge synthetic com.yunke.helper.ui.navigation.AppBarUi J(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.D;
    }

    static bridge synthetic android.widget.TextView K(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic android.widget.RelativeLayout L(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic android.widget.TextView M(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic android.widget.TextView N(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic android.widget.TextView O(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic com.yunke.view.TitlebarUI P(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic android.widget.LinearLayout Q(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic android.widget.LinearLayout R(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic android.widget.LinearLayout S(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic int T(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.A;
    }

    static bridge synthetic void U(com.yunke.helper.ui.VoiceSendFriendActivity p0, int p1)
    {
        p0.E = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.helper.ui.VoiceSendFriendActivity p0, int p1)
    {
        p0.w = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.VoiceSendFriendActivity p0, String p1)
    {
        p0.x = p1;
        return;
    }

    static bridge synthetic String X(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        return p0.e0();
    }

    static bridge synthetic void Y(com.yunke.helper.ui.VoiceSendFriendActivity p0)
    {
        p0.g0();
        return;
    }

    static bridge synthetic void Z(com.yunke.helper.ui.VoiceSendFriendActivity p0, String p1, int p2)
    {
        p0.h0(p1, p2);
        return;
    }

    private void a0(String p4, int p5)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.add(new com.yunke.common.net.entity.DownloadModel(p4, "audio"));
            com.yunke.service.DownloadResourcesService.n(this, v0_2, new com.yunke.helper.ui.VoiceSendFriendActivity$9(this, p5));
            return;
        } else {
            return;
        }
    }

    private void b0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(67)).enqueue(new com.yunke.helper.ui.VoiceSendFriendActivity$5(this, p5, p4));
        return;
    }

    private void c0(android.app.Activity p3)
    {
        this.B.addOnOffsetChangedListener(new com.yunke.helper.ui.VoiceSendFriendActivity$6(this, p3));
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
        String v0_3 = this.n.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private String f0()
    {
        String v0_3 = this.q.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void g0()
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
        com.yunke.helper.ui.SelectLabel2Dialog v0_8 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_8)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_8, new com.yunke.helper.ui.VoiceSendFriendActivity$7(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.VoiceSendFriendActivity$8(this)).show();
        return;
    }

    private void h0(String p12, int p13)
    {
        String v2_2 = 0;
        String v9 = "";
        if (p13 > 55) {
            int v5_8;
            com.yunke.helper.task.TaskId.get().mStartFromWindow = 1;
            int v1_4 = new StringBuilder();
            v1_4.append("http://wxz.et-b.cn/share/audio.html?audio=");
            v1_4.append(p12);
            int v1_20 = v1_4.toString();
            if (android.text.TextUtils.isEmpty(this.b.getText().toString().trim())) {
                v5_8 = "语音转发";
            } else {
                v5_8 = this.b.getText().toString().trim();
            }
            String v10_8;
            if (android.text.TextUtils.isEmpty(this.c.getText().toString().trim())) {
                v10_8 = "语音转发服务";
            } else {
                v10_8 = this.c.getText().toString().trim();
            }
            if (com.yunke.helper.task.m4.l4(this, p12, v5_8, v10_8, v1_20)) {
                int v1_26;
                int v0_15 = this.e0();
                if (!"0".equals(v0_15)) {
                    int v1_24;
                    if (!"1".equals(v0_15)) {
                        v1_24 = this.g;
                    } else {
                        v1_24 = this.h;
                    }
                    v1_26 = v1_24.getText().toString();
                } else {
                    v1_26 = "";
                }
                int v1_32;
                com.yunke.helper.action.LabelSettingMem.u(v1_26);
                if (android.text.TextUtils.isEmpty(this.a.getText().toString().trim())) {
                    v1_32 = "";
                } else {
                    v1_32 = this.a.getText().toString().trim();
                }
                if (!"无".equals(this.p.getText().toString())) {
                    v2_2 = Integer.valueOf(this.x).intValue();
                }
                if (!"0".equals(v0_15)) {
                    CharSequence v3_2;
                    if (!"1".equals(v0_15)) {
                        v3_2 = this.g;
                    } else {
                        v3_2 = this.h;
                    }
                    v9 = v3_2.getText().toString();
                }
                com.yunke.helper.task.data.h0.t0(v1_32, v2_2, v9, v0_15, "0", p13);
                com.yunke.helper.task.data.o0.E(this.y.isChecked());
                com.yunke.helper.task.data.s.c();
                if ((!com.yunke.common.utils.b0.n()) && (this.w == 1)) {
                    com.yunke.helper.task.data.b0.b(67, this.E);
                }
                com.yunke.common.utils.f.a();
                this.finish();
            }
        } else {
            com.yunke.common.utils.b0.h("group_voice_file_path", "");
            com.yunke.common.utils.b0.s("group_voice_file_path", p12);
            if (com.yunke.helper.task.m4.T4(this, p13)) {
                int v1_10;
                int v0_7 = this.e0();
                if (!"0".equals(v0_7)) {
                    int v1_8;
                    if (!"1".equals(v0_7)) {
                        v1_8 = this.g;
                    } else {
                        v1_8 = this.h;
                    }
                    v1_10 = v1_8.getText().toString();
                } else {
                    v1_10 = "";
                }
                int v1_16;
                com.yunke.helper.action.LabelSettingMem.u(v1_10);
                if (android.text.TextUtils.isEmpty(this.a.getText().toString().trim())) {
                    v1_16 = "";
                } else {
                    v1_16 = this.a.getText().toString().trim();
                }
                if (!"无".equals(this.p.getText().toString())) {
                    v2_2 = Integer.parseInt(this.x);
                }
                if (!"0".equals(v0_7)) {
                    CharSequence v3_8;
                    if (!"1".equals(v0_7)) {
                        v3_8 = this.g;
                    } else {
                        v3_8 = this.h;
                    }
                    v9 = v3_8.getText().toString();
                }
                com.yunke.helper.task.data.h0.t0(v1_16, v2_2, v9, v0_7, "0", p13);
                com.yunke.helper.task.data.o0.E(this.y.isChecked());
                com.yunke.helper.task.data.s.c();
                if ((!com.yunke.common.utils.b0.n()) && (this.w == 1)) {
                    com.yunke.helper.task.data.b0.b(67, this.E);
                }
                com.yunke.common.utils.f.a();
                this.finish();
                return;
            }
        }
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_49;
        android.widget.RelativeLayout v0_0 = this.getIntent();
        this.u = v0_0.getStringExtra("path");
        this.v = v0_0.getStringExtra("voiceFlag");
        this.z = v0_0.getBooleanExtra("collect", 1);
        this.A = v0_0.getIntExtra("voiceLength", 0);
        this.B = ((com.google.android.material.appbar.AppBarLayout) this.findViewById(2131361916));
        this.C = ((android.widget.RelativeLayout) this.findViewById(2131362703));
        this.D = ((com.yunke.helper.ui.navigation.AppBarUi) this.findViewById(2131361917));
        android.widget.RelativeLayout v0_64 = ((com.yunke.view.TitlebarUI) this.findViewById(2131364893));
        this.d = v0_64;
        v0_64.a(this, "语音转发好友");
        this.a = ((android.widget.EditText) this.findViewById(2131363089));
        this.b = ((android.widget.EditText) this.findViewById(2131363117));
        this.c = ((android.widget.EditText) this.findViewById(2131363058));
        this.e = ((android.widget.Button) this.findViewById(2131361952));
        this.o = ((android.widget.ImageView) this.findViewById(2131363351));
        this.p = ((android.widget.TextView) this.findViewById(2131362947));
        this.y = ((com.kyleduo.switchbutton.SwitchButton) this.findViewById(2131364743));
        this.f = ((android.widget.RelativeLayout) this.findViewById(2131364540));
        this.j = ((android.widget.TextView) this.findViewById(2131364830));
        this.g = ((android.widget.TextView) this.findViewById(2131364836));
        this.h = ((android.widget.TextView) this.findViewById(2131364837));
        this.i = ((android.widget.TextView) this.findViewById(2131364838));
        this.n = new java.util.ArrayList();
        android.widget.RelativeLayout v0_6 = ((android.widget.LinearLayout) this.findViewById(2131365354));
        this.k = v0_6;
        this.n.add(v0_6);
        this.k.setSelected(1);
        android.widget.RelativeLayout v0_10 = ((android.widget.LinearLayout) this.findViewById(2131365356));
        this.l = v0_10;
        this.n.add(v0_10);
        android.widget.RelativeLayout v0_13 = ((android.widget.LinearLayout) this.findViewById(2131365613));
        this.m = v0_13;
        this.n.add(v0_13);
        this.e.setOnClickListener(this);
        this.k.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.q = new java.util.ArrayList();
        this.r = ((android.widget.TextView) this.findViewById(2131366215));
        this.s = ((android.widget.TextView) this.findViewById(2131365610));
        this.t = ((android.widget.TextView) this.findViewById(2131365922));
        this.s.setSelected(1);
        this.q.add(this.r);
        this.q.add(this.s);
        this.q.add(this.t);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.f.setVisibility(8);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.d0();
        this.c0(this);
        if (!com.yunke.helper.o0.e()) {
            v0_49 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_49 = "无限制";
        }
        this.b0(this, v0_49);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(67).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.VoiceSendFriendActivity$3(this));
        }
        this.f.setOnClickListener(new com.yunke.helper.ui.VoiceSendFriendActivity$4(this));
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (!com.yunke.common.utils.b0.n()) {
                        retrofit2.Call v6_46 = this.w;
                        if (v6_46 != 1) {
                            if (v6_46 != 2) {
                                if (v6_46 != null) {
                                } else {
                                    new com.yunke.helper.r0(this).show();
                                    return;
                                }
                            } else {
                                new com.yunke.helper.s0(this, 1, 67).show();
                                return;
                            }
                        }
                    }
                    com.yunke.common.utils.f.c(this);
                    retrofit2.Call v6_1 = this.u;
                    if (!this.z) {
                        com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_2 = this.A;
                        if (v0_2 <= 55) {
                            this.a0(v6_1, v0_2);
                            return;
                        }
                    }
                    if (!"2".equals(this.v)) {
                        com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_5 = this.A;
                        if (v0_5 > 55) {
                            this.h0(this.u, v0_5);
                        } else {
                            this.a0(v6_1, v0_5);
                            return;
                        }
                    } else {
                        if (this.A > 55) {
                            com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_8 = new StringBuilder();
                            v0_8.append(com.yunke.material.f.x);
                            v0_8.append(i3.b.a(this.u));
                            v0_8.append(".mp3");
                            if ((!new java.io.File(v0_8.toString()).exists()) && (this.z)) {
                                if (!com.yunke.helper.ui.VoiceUtils.e(v6_1)) {
                                    retrofit2.Call v6_4 = this.u;
                                    com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_13 = new StringBuilder();
                                    v0_13.append(this.u);
                                    v0_13.append(".mp3");
                                    com.fulongbin.decoder.Silk.c(v6_4, v0_13.toString());
                                }
                                retrofit2.Call v6_6 = new StringBuilder();
                                v6_6.append(this.u);
                                v6_6.append(".mp3");
                                com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_17 = new java.io.File(v6_6.toString());
                                ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).t1(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v0_17.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v0_17))).enqueue(new com.yunke.helper.ui.VoiceSendFriendActivity$1(this));
                                return;
                            } else {
                                this.h0(this.u, this.A);
                                return;
                            }
                        } else {
                            if (!com.yunke.helper.ui.VoiceUtils.e(v6_1)) {
                                retrofit2.Call v6_15 = this.u;
                                com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_27 = new StringBuilder();
                                v0_27.append(this.u);
                                v0_27.append(".mp3");
                                com.fulongbin.decoder.Silk.c(v6_15, v0_27.toString());
                            }
                            retrofit2.Call v6_17 = new StringBuilder();
                            v6_17.append(this.u);
                            v6_17.append(".mp3");
                            this.h0(v6_17.toString(), this.A);
                            return;
                        }
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.VoiceSendFriendActivity$2(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_28 = this.n.iterator();
                while (v0_28.hasNext()) {
                    String v4_1;
                    android.widget.TextView v3_4 = ((android.widget.LinearLayout) v0_28.next());
                    if (v3_4 != p6) {
                        v4_1 = 0;
                    } else {
                        v4_1 = 1;
                    }
                    v3_4.setSelected(v4_1);
                }
                if (p6 != this.k) {
                    if (p6 != this.l) {
                        if (p6 != this.m) {
                        } else {
                            this.f.setVisibility(0);
                            this.g.setVisibility(0);
                            this.h.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.g.getText().toString())) {
                                this.i.setVisibility(8);
                                return;
                            } else {
                                this.g0();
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
                            this.g0();
                            return;
                        }
                    }
                } else {
                    this.f.setVisibility(8);
                    return;
                }
            case 2131365610:
            case 2131365922:
            case 2131366215:
                com.yunke.helper.ui.VoiceSendFriendActivity$1 v0_38 = this.q.iterator();
                while (v0_38.hasNext()) {
                    String v4_0;
                    android.widget.TextView v3_1 = ((android.widget.TextView) v0_38.next());
                    if (v3_1 != p6) {
                        v4_0 = 0;
                    } else {
                        v4_0 = 1;
                    }
                    v3_1.setSelected(v4_0);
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
        return 2131560495;
    }
}
