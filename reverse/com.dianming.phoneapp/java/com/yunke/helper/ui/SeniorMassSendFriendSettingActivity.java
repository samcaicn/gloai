package com.yunke.helper.ui;
public class SeniorMassSendFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private static final int r = 1;
    private static final int s = 3;
    private int a;
    private java.util.List b;
    private java.util.ArrayList c;
    private java.util.List d;
    private int e;
    private java.util.ArrayList f;
    private com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter g;
    private java.util.ArrayList h;
    private java.util.ArrayList i;
    private String j;
    private java.util.LinkedHashMap k;
    private String l;
    private int m;
    private String n;
    private int o;
    private com.yunke.helper.ui.databinding.ActivitySeniorMassSendFriendSettingBinding p;
    private final java.util.ArrayList q;

    public SeniorMassSendFriendSettingActivity()
    {
        this.q = new java.util.ArrayList();
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "发图文到好友", String.valueOf(6));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, android.view.View p1)
    {
        p0.q0();
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.p.btn);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivitySeniorMassSendFriendSettingBinding M(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.p;
    }

    static bridge synthetic String N(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.n;
    }

    static bridge synthetic java.util.ArrayList O(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.h;
    }

    static bridge synthetic int P(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic java.util.LinkedHashMap Q(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.k;
    }

    static bridge synthetic java.util.ArrayList R(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.i;
    }

    static bridge synthetic String S(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.l;
    }

    static bridge synthetic int T(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.m;
    }

    static bridge synthetic void U(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, int p1)
    {
        p0.o = p1;
        return;
    }

    static bridge synthetic void V(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, String p1)
    {
        p0.n = p1;
        return;
    }

    static bridge synthetic void W(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    static bridge synthetic void X(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    static bridge synthetic String Y(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, String p1)
    {
        return p0.e0(p1);
    }

    static bridge synthetic String Z(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.f0();
    }

    static bridge synthetic String a0(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, String p1)
    {
        return p0.g0(p1);
    }

    static bridge synthetic int b0(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.h0();
    }

    static bridge synthetic String c0(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0)
    {
        return p0.m0();
    }

    static bridge synthetic void d0(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p0, java.util.List p1)
    {
        p0.s0(p1);
        return;
    }

    private String e0(String p2)
    {
        if (!"1".equals(p2)) {
            return "";
        } else {
            return this.p.textView32.getText().toString();
        }
    }

    private String f0()
    {
        return this.p.etVerify.getText().toString();
    }

    private String g0(String p2)
    {
        if (!"0".equals(p2)) {
            String v2_2;
            if (!"1".equals(p2)) {
                v2_2 = this.p.textView31;
            } else {
                v2_2 = this.p.textView32;
            }
            return v2_2.getText().toString();
        } else {
            return "";
        }
    }

    private int h0()
    {
        if ("从第1个微信好友开始群发".equals(this.p.textView26.getText().toString())) {
            return 0;
        } else {
            return (this.a - 1);
        }
    }

    private void i0()
    {
        com.lxj.xpopup.core.BasePopupView v0_0 = this.k;
        if ((v0_0 == null) || (v0_0.size() == 0)) {
            com.lxj.xpopup.core.BasePopupView v0_8 = com.yunke.common.utils.b0.h("key_message_send_friend_cache_setting", "");
            if (!android.text.TextUtils.isEmpty(v0_8)) {
                com.lxj.xpopup.XPopup$Builder v1_8;
                com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_8, com.yunke.common.net.entity.OperationCacheEntity));
                com.lxj.xpopup.XPopup$Builder v1_3 = v0_2.getFilePath();
                if ((v1_3 == null) || (v1_3.size() <= 0)) {
                    v1_8 = 1;
                } else {
                    if (!"图片".equals(v0_2.getMessageType())) {
                        this.i.clear();
                    } else {
                        this.h.clear();
                    }
                    com.lxj.xpopup.XPopup$Builder v1_9 = v1_3.iterator();
                    while (v1_9.hasNext()) {
                        java.util.ArrayList v6_9 = new java.io.File(((String) v1_9.next()));
                        if ((!v6_9.exists()) || (!v6_9.isFile())) {
                            v1_8 = 0;
                        } else {
                            String v4_30 = new com.luck.picture.lib.entity.LocalMedia();
                            v4_30.setRealPath(v6_9.getPath());
                            v4_30.setPath(v6_9.getPath());
                            if (!"图片".equals(v0_2.getMessageType())) {
                                this.i.add(v4_30);
                            } else {
                                this.h.add(v4_30);
                            }
                        }
                        if (v1_8 != null) {
                            java.util.ArrayList v6_12;
                            if (!"图片".equals(v0_2.getMessageType())) {
                                v6_12 = this.i;
                            } else {
                                v6_12 = this.h;
                            }
                            this.g.d(v6_12, ("图片".equals(v0_2.getMessageType()) ^ 1));
                        }
                    }
                    v1_8 = 1;
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                    this.p.etVerify.setText(v0_2.getMessage());
                    if (!v0_2.getMessage().contains("{备注}")) {
                        if (v0_2.getMessage().contains("{特殊备注}")) {
                            this.p.tvLoveNot.setSelected(1);
                        }
                    } else {
                        this.p.tvNot.setSelected(1);
                    }
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getMessageType())) {
                    String v4_2 = this.f.iterator();
                    while (v4_2.hasNext()) {
                        String v5_14 = ((android.widget.TextView) v4_2.next());
                        v5_14.setSelected(v5_14.getContentDescription().equals(v0_2.getMessageType()));
                    }
                }
                this.p.switch5.setChecked(v0_2.isFirstPhoto());
                String v4_5 = v0_2.getLabelType();
                if (!android.text.TextUtils.isEmpty(v4_5)) {
                    String v5_4 = this.c.iterator();
                    while (v5_4.hasNext()) {
                        String v7_4 = ((android.widget.LinearLayout) v5_4.next());
                        v7_4.setSelected(v7_4.getContentDescription().equals(v4_5));
                    }
                    String v7_2;
                    if (!"0".equals(v4_5)) {
                        v7_2 = 0;
                    } else {
                        v7_2 = 8;
                    }
                    this.p.settingLabel.setVisibility(v7_2);
                    this.p.textView33.setVisibility(8);
                    if (!"1".equals(v4_5)) {
                        if ("2".equals(v4_5)) {
                            this.p.textView32.setVisibility(8);
                            this.p.textView31.setVisibility(0);
                            this.p.textView31.setText(v0_2.getSplit());
                        }
                    } else {
                        this.p.textView32.setVisibility(0);
                        this.p.textView31.setVisibility(8);
                        this.p.textView32.setText(v0_2.getSplit());
                    }
                }
                com.yunke.helper.dialog.OperationCacheDialog v2_7 = v0_2.getAddStartIndex();
                if (!android.text.TextUtils.isEmpty(v2_7)) {
                    if ("0".equals(v2_7)) {
                        this.a = 1;
                    } else {
                        this.a = (Integer.parseInt(v2_7) + 1);
                    }
                    this.p.textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(this.a)})));
                }
                com.yunke.helper.dialog.OperationCacheDialog v2_12 = v0_2.getRemark();
                if (!android.text.TextUtils.isEmpty(v2_12)) {
                    this.n = v2_12;
                    this.p.tvNote.setText(v2_12);
                    this.p.tvNote.setSelected(1);
                }
                com.yunke.helper.dialog.OperationCacheDialog v2_16 = v0_2.getIntervalTime();
                if ((!android.text.TextUtils.isEmpty(v2_16)) && (!"0".equals(v2_16))) {
                    this.p.editText.setText(v2_16);
                    this.p.editText.setSelected(1);
                }
                com.lxj.xpopup.core.BasePopupView v0_3 = v0_2.getmSendList();
                if ((v1_8 != null) && ((v0_3 != null) && (v0_3.size() > 0))) {
                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$12(this, v0_3))).P();
                }
            }
        }
        return;
    }

    private void j0(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(6)).enqueue(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$4(this, p5, p4));
        return;
    }

    private void k0(android.app.Activity p3)
    {
        this.p.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$5(this, p3));
        return;
    }

    private void l0()
    {
        this.p.titlebar.d();
        this.p.titlebar.a(this, "发图文到好友");
        this.p.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.p.titlebar.setLeftIvResId(2131232111);
        this.p.titlebar.setRightText("视频教程");
        this.p.titlebar.setTitleClickListener(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$3(this));
        return;
    }

    private String m0()
    {
        String v0_3 = this.c.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private String n0()
    {
        String v0_3 = this.f.iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_0 = ((android.widget.TextView) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void o0(java.util.List p4, String p5)
    {
        String v4_11;
        String v0 = this.m0();
        com.yunke.common.net.entity.OperationCacheEntity v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setMessage(this.p.etVerify.getText().toString());
        v1_1.setMessageType(p5);
        v1_1.setFilePath(p4);
        v1_1.setFirstPhoto(this.p.switch5.isChecked());
        v1_1.setRemark(this.n.trim());
        if ("从第1个微信好友开始群发".equals(this.p.textView26.getText().toString())) {
            v4_11 = 0;
        } else {
            v4_11 = (this.a - 1);
        }
        String v4_22;
        v1_1.setAddStartIndex(String.valueOf(v4_11));
        v1_1.setIntervalTime(this.p.editText.getText().toString());
        v1_1.setLabelType(v0);
        if (!"1".equals(v0)) {
            if (!"2".equals(v0)) {
                v4_22 = "";
            } else {
                v4_22 = this.p.textView31.getText().toString();
            }
        } else {
            v4_22 = this.p.textView32.getText().toString();
        }
        v1_1.setSplit(v4_22);
        com.yunke.common.utils.b0.s("key_message_send_friend_cache_setting", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private static void p0(android.widget.EditText p2, String p3)
    {
        android.text.Editable v0 = p2.getText();
        int v1_0 = p2.getSelectionStart();
        if (v0 != null) {
            v0.insert(v1_0, p3);
        }
        p2.setSelection((v1_0 + p3.length()));
        return;
    }

    private void q0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.m0())) {
            v0_1 = this.p.textView31.getText().toString();
        } else {
            v0_1 = this.p.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_9 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$13(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$14(this)).show();
        return;
    }

    public static void r0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity));
        return;
    }

    private void s0(java.util.List p6)
    {
        com.yunke.helper.ui.g6 v0_0 = this.m0();
        if (!com.yunke.common.utils.b0.n()) {
            String v1_11 = this.e;
            if (v1_11 != 1) {
                if (v1_11 != 2) {
                    if (v1_11 == null) {
                        new com.yunke.helper.r0(this).show();
                    }
                    return;
                } else {
                    new com.yunke.helper.s0(this, 0, 6).show();
                    return;
                }
            }
        }
        if ((this.h.size() <= 0) && ((this.i.size() <= 0) && (android.text.TextUtils.isEmpty(this.p.etVerify.getText())))) {
            com.yunke.helper.util.f.a("请输入消息内容");
            return;
        } else {
            if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                String v1_10 = this.n0();
                if ((!com.yunke.common.utils.b0.n()) && (this.e == 1)) {
                    com.yunke.helper.task.data.b0.b(6, this.o);
                }
                if ((this.m == 4) && (!android.text.TextUtils.isEmpty(this.l))) {
                    com.yunke.helper.OperationInfoService.b(this, "4", this.l);
                }
                String v2_6 = new java.util.ArrayList();
                if (!"图片".equals(v1_10)) {
                    if (this.i.size() > 0) {
                        v2_6.clear();
                        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$15 v3_12 = this.i.iterator();
                        while (v3_12.hasNext()) {
                            v2_6.add(((com.luck.picture.lib.entity.LocalMedia) v3_12.next()).getRealPath());
                        }
                        com.yunke.common.utils.f.a();
                    }
                } else {
                    if (this.h.size() > 0) {
                        v2_6.clear();
                        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$15 v3_16 = this.h.iterator();
                        while (v3_16.hasNext()) {
                            v2_6.add(((com.luck.picture.lib.entity.LocalMedia) v3_16.next()).getRealPath());
                        }
                    }
                }
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$15 v3_17 = v2_6.iterator();
                while (v3_17.hasNext()) {
                    v3_17.next();
                }
                if (p6 == null) {
                    this.o0(v2_6, v1_10);
                }
                com.yunke.service.FilesCopyService.f(this, v2_6, new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$15(this, v0_0, v1_10, p6));
                return;
            } else {
                com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.g6(this)).show();
                return;
            }
        }
    }

    protected void initView()
    {
        android.widget.EditText v0_11;
        this.j = this.getExternalCacheDir().getAbsolutePath();
        this.c = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        this.c.add(this.p.tvFriendAll);
        this.p.tvFriendAll.setSelected(1);
        this.c.add(this.p.tvFriendLabel);
        this.c.add(this.p.tvNoFriendLabel);
        android.widget.EditText v0_26 = new java.util.ArrayList();
        this.f = v0_26;
        v0_26.add(this.p.tvPhoto);
        this.f.add(this.p.tvVideo);
        this.p.tvPhoto.setSelected(1);
        this.i = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        this.p.tvPhoto.setOnClickListener(this);
        this.p.tvVideo.setOnClickListener(this);
        this.p.slNoteHint.setOnClickListener(this);
        this.p.slNot.setOnClickListener(this);
        this.p.slLoveNot.setOnClickListener(this);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.p.editText.setOnClickListener(this);
        this.p.textView26.setOnClickListener(this);
        this.p.tvNote.setOnClickListener(this);
        this.p.tvFriendAll.setOnClickListener(this);
        this.p.tvFriendLabel.setOnClickListener(this);
        this.p.tvNoFriendLabel.setOnClickListener(this);
        this.p.settingLabel.setVisibility(8);
        this.p.btn.setOnClickListener(this);
        android.widget.EditText v0_3 = new java.util.ArrayList();
        this.b = v0_3;
        v0_3.clear();
        this.n = "";
        android.widget.EditText v0_7 = new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter(this, this, 0);
        this.g = v0_7;
        this.p.gridView.setAdapter(v0_7);
        this.l0();
        this.k0(this);
        if (!com.yunke.helper.o0.e()) {
            v0_11 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_11 = "无限制";
        }
        this.j0(this, v0_11);
        this.p.tvVideo2.setOnClickListener(new com.yunke.helper.ui.e6(this));
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(6).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$1(this));
        }
        this.p.settingLabel.setOnClickListener(new com.yunke.helper.ui.f6(this));
        this.i0();
        this.p.etVerify.addTextChangedListener(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$2(this));
        return;
    }

    protected void onActivityResult(int p5, int p6, android.content.Intent p7)
    {
        super.onActivityResult(p5, p6, p7);
        if (p5 != 3) {
            if ((p5 == 1) && (p6 == -1)) {
                this.h = ((java.util.ArrayList) com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7));
                java.util.ArrayList v6_2 = new StringBuilder();
                v6_2.append("--mPhotoPaths.get(0).getRealPath()--");
                v6_2.append(((com.luck.picture.lib.entity.LocalMedia) this.h.get(0)).getRealPath());
                com.yunke.util.LogUtils.a.c(v6_2.toString());
                this.g.d(this.h, 0);
            }
        } else {
            if (p6 == -1) {
                this.i = ((java.util.ArrayList) com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7));
                java.util.ArrayList v6_6 = new StringBuilder();
                v6_6.append("--mVideoPaths.get(0).getRealPath()--");
                v6_6.append(((com.luck.picture.lib.entity.LocalMedia) this.i.get(0)).getRealPath());
                com.yunke.util.LogUtils.a.c(v6_6.toString());
                this.g.d(this.i, 1);
                return;
            }
        }
        return;
    }

    public void onClick(android.view.View p13)
    {
        switch (p13.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    android.widget.LinearLayout v3_10 = this.m0();
                    if (this.m < 5) {
                        String v1_33 = this.k;
                        if ((v1_33 == null) || (v1_33.size() <= 0)) {
                            this.s0(0);
                        } else {
                            if (!android.text.TextUtils.isEmpty(this.l)) {
                                String v1_39 = this.m;
                                if (v1_39 < 3) {
                                    String v1_40;
                                    if (v1_39 != null) {
                                        v1_40 = "2";
                                    } else {
                                        v1_40 = "1";
                                    }
                                    com.yunke.helper.OperationInfoService.b(this, v1_40, this.l);
                                }
                            }
                            com.yunke.service.DownloadResourcesService.o(this, 0, this.q, new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$8(this, v3_10));
                            return;
                        }
                    } else {
                        com.yunke.helper.task.m4.v4(this, this.g0(v3_10), this.h0(), v3_10, Integer.parseInt(this.p.editText.getText().toString()), this.e0(v3_10), "", 1, this.n, 0, this.d, 1);
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$10(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个好友", new Object[] {Integer.valueOf(this.a)}))).f(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$9(this)).show();
                return;
            case 2131364616:
                if (!this.p.tvNot.isSelected()) {
                    com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.p0(this.p.etVerify, "{特殊备注}");
                    this.p.tvLoveNot.setSelected(1);
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364618:
                if (!this.p.tvLoveNot.isSelected()) {
                    com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.p0(this.p.etVerify, "{备注}");
                    this.p.tvNot.setSelected(1);
                    return;
                } else {
                    com.yunke.helper.util.f.a("备注类型只允许单个插入，可多次插入同一个类型");
                    return;
                }
            case 2131364621:
                String v2_1 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).S(v2_1).F(this.p.slNoteHint).e0(1).Z(1).S(v2_1).Y(0).r(new com.yunke.helper.dialog.BubbleAttachDialog(this, "", 1)).P();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                String v2_29 = this.c.iterator();
                while (v2_29.hasNext()) {
                    String v6_0;
                    android.widget.LinearLayout v3_2 = ((android.widget.LinearLayout) v2_29.next());
                    if (v3_2 != p13) {
                        v6_0 = 0;
                    } else {
                        v6_0 = 1;
                    }
                    v3_2.setSelected(v6_0);
                }
                String v2_30 = this.p;
                if (p13 != v2_30.tvFriendAll) {
                    if (p13 != v2_30.tvFriendLabel) {
                        if (p13 != v2_30.tvNoFriendLabel) {
                        } else {
                            v2_30.settingLabel.setVisibility(0);
                            this.p.textView31.setVisibility(0);
                            this.p.textView32.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.p.textView31.getText().toString())) {
                                this.p.textView33.setVisibility(8);
                                return;
                            } else {
                                this.q0();
                                return;
                            }
                        }
                    } else {
                        v2_30.settingLabel.setVisibility(0);
                        this.p.textView32.setVisibility(0);
                        this.p.textView31.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.p.textView32.getText().toString().trim())) {
                            this.p.textView33.setVisibility(8);
                            return;
                        } else {
                            this.q0();
                            return;
                        }
                    }
                } else {
                    v2_30.settingLabel.setVisibility(8);
                    return;
                }
            case 2131365624:
                new com.yunke.helper.ui.SelectStringEditDialog(this, "请填写备注", "备注设置").f(new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$11(this)).show();
                return;
            case 2131365694:
            case 2131366117:
                String v2_32 = this.f.iterator();
                while (v2_32.hasNext()) {
                    String v6_2;
                    android.widget.LinearLayout v3_13 = ((android.widget.TextView) v2_32.next());
                    if (v3_13 != p13) {
                        v6_2 = 0;
                    } else {
                        v6_2 = 1;
                    }
                    v3_13.setSelected(v6_2);
                }
                String v2_2 = this.p;
                if (p13 != v2_2.tvPhoto) {
                    if (p13 != v2_2.tvVideo) {
                    } else {
                        this.g.d(this.i, 1);
                        return;
                    }
                } else {
                    this.g.d(this.h, 0);
                    return;
                }
            default:
        }
        return;
    }

    protected void onCreate(android.os.Bundle p4)
    {
        super.onCreate(p4);
        android.view.View v4_2 = this.getWindow();
        v4_2.addFlags(-2147483648);
        v4_2.clearFlags(67108864);
        v4_2.setStatusBarColor(this.getResources().getColor(2131099981, 0));
        v4_2.getDecorView().setSystemUiVisibility(8192);
        return;
    }

    protected void refresh()
    {
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter v0_0 = this.getIntent();
        if (v0_0 != null) {
            this.l = v0_0.getStringExtra("id");
            com.yunke.view.TitlebarUI v1_0 = v0_0.getIntExtra("type", 3);
            this.m = v1_0;
            if (v1_0 < 5) {
                com.yunke.view.TitlebarUI v1_11 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_0.getStringExtra("extra_mass_send_material_list"), new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$7(this).getType()));
                if (v1_11 != null) {
                    this.q.clear();
                    java.util.Iterator v8_4 = v1_11.iterator();
                    while (v8_4.hasNext()) {
                        String v9_6 = ((com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean) v8_4.next());
                        if (v9_6.getType() != 2) {
                            if (v9_6.getType() != 3) {
                                if (v9_6.getType() != 4) {
                                    if ((v9_6.getType() == 5) && (!android.text.TextUtils.isEmpty(v9_6.getContent()))) {
                                        this.q.add(new com.yunke.common.net.entity.DownloadModel(v9_6.getContent(), "file", v9_6.getRemark()));
                                    }
                                } else {
                                    if (!android.text.TextUtils.isEmpty(v9_6.getImagePath())) {
                                        this.q.add(new com.yunke.common.net.entity.DownloadModel(v9_6.getImagePath(), "thumbnails"));
                                    }
                                }
                            } else {
                                this.q.add(new com.yunke.common.net.entity.DownloadModel(v9_6.getContent(), "video"));
                            }
                        } else {
                            this.q.add(new com.yunke.common.net.entity.DownloadModel(v9_6.getContent(), "image"));
                        }
                        return;
                    }
                    com.yunke.view.TitlebarUI v1_13 = com.yunke.helper.task.data.z.a(v1_11);
                    this.k = v1_13;
                    if ((v1_13 != null) && (v1_13.size() > 0)) {
                        this.p.llMaterialGroupHint.setVisibility(0);
                        this.p.llTextPicContainer.setVisibility(8);
                        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "群发素材到好友");
                    }
                }
                if (this.m == 4) {
                    com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter v0_12 = v0_0.getStringExtra("poster_path");
                    if (!android.text.TextUtils.isEmpty(v0_12)) {
                        this.h.clear();
                        com.yunke.view.TitlebarUI v1_27 = new com.luck.picture.lib.entity.LocalMedia();
                        v1_27.setRealPath(v0_12);
                        this.h.add(v1_27);
                        this.g.d(this.h, 0);
                    }
                }
            } else {
                com.yunke.view.TitlebarUI v1_6;
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_0.getStringExtra("msgs"), new com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$6(this).getType()));
                com.yunke.util.LogUtils.a.c(v0_3.toString());
                this.d = v0_3;
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity$PublishTopicAdapter v0_4 = this.findViewById(2131364893);
                if (this.m != 5) {
                    v1_6 = "对话消息到群组";
                } else {
                    v1_6 = "对话消息到好友";
                }
                ((com.yunke.view.TitlebarUI) v0_4).a(this, v1_6);
                this.p.llMaterialGroupHint.setVisibility(0);
                this.p.llTextPicContainer.setVisibility(8);
                this.p.tvMaText.setText("已选对话消息");
                return;
            }
        }
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivitySeniorMassSendFriendSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.p = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
