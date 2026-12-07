package com.yunke.helper.ui;
public class MassSendGroupSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private static final int p = 1;
    private static final int q = 3;
    private java.util.ArrayList a;
    private int b;
    private int c;
    private java.util.ArrayList d;
    private com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter e;
    private java.util.ArrayList f;
    private java.util.ArrayList g;
    private String h;
    private java.util.LinkedHashMap i;
    private String j;
    private int k;
    private int l;
    private com.yunke.helper.ui.databinding.ActivityMassSendGroupSettingBinding m;
    private int n;
    private final java.util.ArrayList o;

    public MassSendGroupSettingActivity()
    {
        this.o = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.MassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.h0();
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.MassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.m.btn);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.MassSendGroupSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "发图文到群", String.valueOf(5));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivityMassSendGroupSettingBinding M(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic int N(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic java.util.ArrayList O(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic int P(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic java.util.LinkedHashMap Q(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic int R(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.c;
    }

    static bridge synthetic java.util.ArrayList S(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.g;
    }

    static bridge synthetic String T(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.j;
    }

    static bridge synthetic int U(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic void V(com.yunke.helper.ui.MassSendGroupSettingActivity p0, int p1)
    {
        p0.l = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.MassSendGroupSettingActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    static bridge synthetic void X(com.yunke.helper.ui.MassSendGroupSettingActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic String Y(com.yunke.helper.ui.MassSendGroupSettingActivity p0)
    {
        return p0.e0();
    }

    static bridge synthetic void Z(com.yunke.helper.ui.MassSendGroupSettingActivity p0, java.util.List p1)
    {
        p0.j0(p1);
        return;
    }

    private void a0(com.yunke.common.net.entity.OperationCacheEntity p9)
    {
        com.lxj.xpopup.XPopup$Builder v0_0 = this.i;
        if (((v0_0 == null) || (v0_0.size() == 0)) && (p9 != null)) {
            com.lxj.xpopup.XPopup$Builder v0_1;
            com.lxj.xpopup.XPopup$Builder v0_8 = p9.getFilePath();
            if ((v0_8 == null) || (v0_8.size() <= 0)) {
                v0_1 = 1;
            } else {
                if (!"图片".equals(p9.getMessageType())) {
                    this.g.clear();
                } else {
                    this.f.clear();
                }
                com.lxj.xpopup.XPopup$Builder v0_6 = v0_8.iterator();
                while (v0_6.hasNext()) {
                    java.util.ArrayList v5_8 = new java.io.File(((String) v0_6.next()));
                    if ((!v5_8.isFile()) || (!v5_8.exists())) {
                        v0_1 = 0;
                    } else {
                        String v3_23 = new com.luck.picture.lib.entity.LocalMedia();
                        v3_23.setRealPath(v5_8.getPath());
                        v3_23.setPath(v5_8.getPath());
                        if (!"图片".equals(p9.getMessageType())) {
                            this.g.add(v3_23);
                        } else {
                            this.f.add(v3_23);
                        }
                    }
                    if (v0_1 != null) {
                        java.util.ArrayList v5_11;
                        if (!"图片".equals(p9.getMessageType())) {
                            v5_11 = this.g;
                        } else {
                            v5_11 = this.f;
                        }
                        this.e.c(v5_11, ("图片".equals(p9.getMessageType()) ^ 1));
                    }
                }
                v0_1 = 1;
            }
            if (!android.text.TextUtils.isEmpty(p9.getMessage())) {
                this.m.etVerify.setText(p9.getMessage());
            }
            if (!android.text.TextUtils.isEmpty(p9.getMessageType())) {
                String v3_38 = this.d.iterator();
                while (v3_38.hasNext()) {
                    String v4_8 = ((android.widget.TextView) v3_38.next());
                    v4_8.setSelected(v4_8.getContentDescription().equals(p9.getMessageType()));
                }
            }
            this.m.switch5.setChecked(p9.isFirstPhoto());
            String v3_41 = p9.getLabelType();
            if (!android.text.TextUtils.isEmpty(v3_41)) {
                String v4_16 = this.a.iterator();
                while (v4_16.hasNext()) {
                    String v6_2 = ((android.widget.LinearLayout) v4_16.next());
                    v6_2.setSelected(v6_2.getContentDescription().equals(v3_41));
                }
                String v6_0;
                if (!"0".equals(v3_41)) {
                    v6_0 = 0;
                } else {
                    v6_0 = 8;
                }
                this.m.settingLabel.setVisibility(v6_0);
                this.m.textView33.setVisibility(8);
                if (!"1".equals(v3_41)) {
                    if ("2".equals(v3_41)) {
                        this.m.textView32.setVisibility(8);
                        this.m.textView31.setVisibility(0);
                        this.m.textView31.setText(p9.getSplit());
                    }
                } else {
                    this.m.textView32.setVisibility(0);
                    this.m.textView31.setVisibility(8);
                    this.m.textView32.setText(p9.getSplit());
                }
            }
            com.yunke.helper.dialog.OperationCacheDialog v1_6 = p9.getAddStartIndex();
            if ("0".equals(v1_6)) {
                this.b = 1;
            } else {
                this.b = (Integer.parseInt(v1_6) + 1);
            }
            this.m.textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(this.b)})));
            com.yunke.helper.dialog.OperationCacheDialog v1_11 = p9.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v1_11)) && (!"0".equals(v1_11))) {
                this.m.editText.setText(v1_11);
                this.m.editText.setSelected(1);
            }
            com.yunke.helper.dialog.OperationCacheDialog v1_14 = p9.getmSendList();
            if ((v0_1 != null) && ((v1_14 != null) && (v1_14.size() > 0))) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.MassSendGroupSettingActivity$12(this, p9))).P();
            }
        }
        return;
    }

    private void b0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(5)).enqueue(new com.yunke.helper.ui.MassSendGroupSettingActivity$3(this, p5, p4));
        return;
    }

    private void c0(android.app.Activity p3)
    {
        this.m.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.MassSendGroupSettingActivity$4(this, p3));
        return;
    }

    private void d0()
    {
        this.m.titlebar.d();
        this.m.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.m.titlebar.setLeftIvResId(2131232111);
        this.m.titlebar.setRightText("视频教程");
        this.m.titlebar.setTitleClickListener(new com.yunke.helper.ui.MassSendGroupSettingActivity$2(this));
        return;
    }

    private String e0()
    {
        String v0_3 = this.a.iterator();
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
        String v0_3 = this.d.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void g0(java.util.List p3, String p4)
    {
        String v3_10;
        String v0 = this.e0();
        com.yunke.common.net.entity.OperationCacheEntity v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setFilePath(p3);
        v1_1.setMessageType(p4);
        v1_1.setMessage(this.m.etVerify.getText().toString());
        v1_1.setFirstPhoto(this.m.switch5.isChecked());
        if ("从第1个微信群组开始群发".equals(this.m.textView26.getText().toString())) {
            v3_10 = 0;
        } else {
            v3_10 = (this.b - 1);
        }
        String v3_21;
        v1_1.setAddStartIndex(String.valueOf(v3_10));
        v1_1.setIntervalTime(this.m.editText.getText().toString());
        v1_1.setLabelType(v0);
        if (!"1".equals(v0)) {
            if (!"2".equals(v0)) {
                v3_21 = "";
            } else {
                v3_21 = this.m.textView31.getText().toString();
            }
        } else {
            v3_21 = this.m.textView32.getText().toString();
        }
        v1_1.setSplit(v3_21);
        com.yunke.common.utils.b0.s("key_message_send_group_cache_setting", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private void h0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.e0())) {
            v0_1 = this.m.textView31.getText().toString();
        } else {
            v0_1 = this.m.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_9 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.MassSendGroupSettingActivity$10(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.MassSendGroupSettingActivity$11(this)).show();
        return;
    }

    public static void i0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.MassSendGroupSettingActivity));
        return;
    }

    private void j0(java.util.List p6)
    {
        com.yunke.helper.ui.y4 v0_0 = this.e0();
        if (!com.yunke.common.utils.b0.n()) {
            String v1_10 = this.c;
            if (v1_10 != 1) {
                if (v1_10 != 2) {
                    if (v1_10 == null) {
                        new com.yunke.helper.r0(this).show();
                    }
                    return;
                } else {
                    new com.yunke.helper.s0(this, 0, 5).show();
                    return;
                }
            }
        }
        if ((this.f.size() <= 0) && ((this.g.size() <= 0) && (android.text.TextUtils.isEmpty(this.m.etVerify.getText())))) {
            com.yunke.helper.util.f.a("请输入消息内容");
            return;
        } else {
            if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                String v1_9 = this.f0();
                java.util.ArrayList v2_2 = new java.util.ArrayList();
                if (!"图片".equals(v1_9)) {
                    if (this.g.size() > 0) {
                        v2_2.clear();
                        com.yunke.helper.ui.MassSendGroupSettingActivity$9 v3_5 = this.g.iterator();
                        while (v3_5.hasNext()) {
                            v2_2.add(((com.luck.picture.lib.entity.LocalMedia) v3_5.next()).getRealPath());
                        }
                        com.yunke.common.utils.f.a();
                    }
                } else {
                    if (this.f.size() > 0) {
                        v2_2.clear();
                        com.yunke.helper.ui.MassSendGroupSettingActivity$9 v3_10 = this.f.iterator();
                        while (v3_10.hasNext()) {
                            v2_2.add(((com.luck.picture.lib.entity.LocalMedia) v3_10.next()).getRealPath());
                        }
                    }
                }
                if ((this.k == 4) && (!android.text.TextUtils.isEmpty(this.j))) {
                    com.yunke.helper.OperationInfoService.b(this, "4", this.j);
                }
                if (p6 == null) {
                    this.g0(v2_2, v1_9);
                }
                com.yunke.service.FilesCopyService.f(this, v2_2, new com.yunke.helper.ui.MassSendGroupSettingActivity$9(this, v0_0, v1_9, p6));
                return;
            } else {
                com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.y4(this)).show();
                return;
            }
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_2;
        this.h = this.getExternalCacheDir().getAbsolutePath();
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "发图文到群");
        android.widget.TextView v0_5 = new java.util.ArrayList();
        this.a = v0_5;
        v0_5.add(this.m.tvFriendAll);
        this.m.tvFriendAll.setSelected(1);
        this.a.add(this.m.tvFriendLabel);
        this.a.add(this.m.tvNoFriendLabel);
        android.widget.TextView v0_14 = new java.util.ArrayList();
        this.d = v0_14;
        v0_14.add(this.m.tvPhoto);
        this.d.add(this.m.tvVideo);
        this.m.tvPhoto.setSelected(1);
        this.g = new java.util.ArrayList();
        this.f = new java.util.ArrayList();
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.m.tvPhoto.setOnClickListener(this);
        this.m.tvVideo.setOnClickListener(this);
        this.m.editText.setOnClickListener(this);
        this.m.textView26.setOnClickListener(this);
        this.m.btn.setOnClickListener(this);
        this.m.tvFriendAll.setOnClickListener(this);
        this.m.tvFriendLabel.setOnClickListener(this);
        this.m.tvNoFriendLabel.setOnClickListener(this);
        android.widget.TextView v0_50 = new com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter(this, this, 0);
        this.e = v0_50;
        this.m.gridView.setAdapter(v0_50);
        this.m.settingLabel.setVisibility(8);
        android.widget.TextView v0_1 = com.yunke.common.utils.b0.h("key_message_send_group_cache_setting", "");
        if (android.text.TextUtils.isEmpty(v0_1)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_1, com.yunke.common.net.entity.OperationCacheEntity));
        }
        com.yunke.helper.ui.a5 v1_3;
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.d0();
        this.c0(this);
        if (!com.yunke.helper.o0.e()) {
            v1_3 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v1_3 = "无限制";
        }
        this.b0(this, v1_3);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(5).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.MassSendGroupSettingActivity$1(this));
        }
        this.m.btn.setOnClickListener(this);
        this.m.settingLabel.setOnClickListener(new com.yunke.helper.ui.z4(this));
        this.a0(v0_2);
        this.m.tvVideo2.setOnClickListener(new com.yunke.helper.ui.a5(this));
        return;
    }

    protected void onActivityResult(int p4, int p5, android.content.Intent p6)
    {
        super.onActivityResult(p4, p5, p6);
        if (p4 != 3) {
            if ((p4 == 1) && (p5 == -1)) {
                java.util.ArrayList v4_4 = ((java.util.ArrayList) com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6));
                this.f = v4_4;
                this.e.c(v4_4, 0);
            }
        } else {
            if (p5 == -1) {
                java.util.ArrayList v4_2 = ((java.util.ArrayList) com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6));
                this.g = v4_2;
                this.e.c(v4_2, 1);
                return;
            }
        }
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    android.widget.TextView v6_8 = this.e0();
                    String v0_11 = this.i;
                    if ((v0_11 == null) || (v0_11.size() <= 0)) {
                        this.j0(0);
                    } else {
                        if (!android.text.TextUtils.isEmpty(this.j)) {
                            String v0_16 = this.k;
                            if (v0_16 < 3) {
                                String v0_17;
                                if (v0_16 != null) {
                                    v0_17 = "2";
                                } else {
                                    v0_17 = "1";
                                }
                                com.yunke.helper.OperationInfoService.b(this, v0_17, this.j);
                            }
                        }
                        com.yunke.service.DownloadResourcesService.o(this, 0, this.o, new com.yunke.helper.ui.MassSendGroupSettingActivity$6(this, v6_8));
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.MassSendGroupSettingActivity$8(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个群组", new Object[] {Integer.valueOf(this.b)}))).f(new com.yunke.helper.ui.MassSendGroupSettingActivity$7(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                String v0_22 = this.a.iterator();
                while (v0_22.hasNext()) {
                    int v4_0;
                    android.widget.TextView v3_7 = ((android.widget.LinearLayout) v0_22.next());
                    if (v3_7 != p6) {
                        v4_0 = 0;
                    } else {
                        v4_0 = 1;
                    }
                    v3_7.setSelected(v4_0);
                }
                String v0_23 = this.m;
                if (p6 != v0_23.tvFriendAll) {
                    if (p6 != v0_23.tvFriendLabel) {
                        if (p6 != v0_23.tvNoFriendLabel) {
                        } else {
                            v0_23.settingLabel.setVisibility(0);
                            this.m.textView31.setVisibility(0);
                            this.m.textView32.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.m.textView31.getText().toString())) {
                                this.m.textView33.setVisibility(8);
                                return;
                            } else {
                                this.h0();
                                return;
                            }
                        }
                    } else {
                        v0_23.settingLabel.setVisibility(0);
                        this.m.textView32.setVisibility(0);
                        this.m.textView31.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.m.textView32.getText().toString().trim())) {
                            this.m.textView33.setVisibility(8);
                            return;
                        } else {
                            this.h0();
                            return;
                        }
                    }
                } else {
                    v0_23.settingLabel.setVisibility(8);
                    return;
                }
            case 2131365694:
            case 2131366117:
                String v0_25 = this.d.iterator();
                while (v0_25.hasNext()) {
                    int v4_1;
                    android.widget.TextView v3_2 = ((android.widget.TextView) v0_25.next());
                    if (v3_2 != p6) {
                        v4_1 = 0;
                    } else {
                        v4_1 = 1;
                    }
                    v3_2.setSelected(v4_1);
                }
                String v0_4 = this.m;
                if (p6 != v0_4.tvPhoto) {
                    if (p6 != v0_4.tvVideo) {
                    } else {
                        this.e.c(this.g, 1);
                        return;
                    }
                } else {
                    this.e.c(this.f, 0);
                    return;
                }
            default:
        }
        return;
    }

    protected void refresh()
    {
        com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter v0_0 = this.getIntent();
        if (v0_0 != null) {
            this.j = v0_0.getStringExtra("id");
            this.k = v0_0.getIntExtra("type", 3);
            com.yunke.view.TitlebarUI v1_4 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_0.getStringExtra("extra_mass_send_material_list"), new com.yunke.helper.ui.MassSendGroupSettingActivity$5(this).getType()));
            if (v1_4 != null) {
                this.o.clear();
                java.util.Iterator v5_1 = v1_4.iterator();
                while (v5_1.hasNext()) {
                    String v6_6 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v5_1.next());
                    if (v6_6.getType() != 2) {
                        if (v6_6.getType() != 3) {
                            if (v6_6.getType() != 4) {
                                if ((v6_6.getType() == 5) && (!android.text.TextUtils.isEmpty(v6_6.getContent()))) {
                                    this.o.add(new com.yunke.common.net.entity.DownloadModel(v6_6.getContent(), "file", v6_6.getRemark()));
                                }
                            } else {
                                if (!android.text.TextUtils.isEmpty(v6_6.getImagePath())) {
                                    this.o.add(new com.yunke.common.net.entity.DownloadModel(v6_6.getImagePath(), "thumbnails"));
                                }
                            }
                        } else {
                            this.o.add(new com.yunke.common.net.entity.DownloadModel(v6_6.getContent(), "video"));
                        }
                    } else {
                        this.o.add(new com.yunke.common.net.entity.DownloadModel(v6_6.getContent(), "image"));
                    }
                    return;
                }
                com.yunke.view.TitlebarUI v1_6 = com.yunke.helper.task.data.z.a(v1_4);
                this.i = v1_6;
                if ((v1_6 != null) && (v1_6.size() > 0)) {
                    this.m.llMaterialGroupHint.setVisibility(0);
                    this.m.llTextPicContainer.setVisibility(8);
                    ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "群发素材到群组");
                }
            }
            if (this.k == 4) {
                com.yunke.helper.ui.MassSendGroupSettingActivity$PublishTopicAdapter v0_1 = v0_0.getStringExtra("poster_path");
                if (!android.text.TextUtils.isEmpty(v0_1)) {
                    this.f.clear();
                    com.yunke.view.TitlebarUI v1_21 = new com.luck.picture.lib.entity.LocalMedia();
                    v1_21.setRealPath(v0_1);
                    this.f.add(v1_21);
                    this.e.c(this.f, 0);
                }
            }
        }
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMassSendGroupSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.m = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
