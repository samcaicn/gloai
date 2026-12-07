package com.yunke.helper.ui;
public class CardMassSendGroupSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private int a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private int e;
    private com.yunke.helper.ui.databinding.ActivityCardMassSendGroupSettingBinding f;

    public CardMassSendGroupSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.f.btn);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.CardMassSendGroupSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "发名片到群组", String.valueOf(62));
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.Z();
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivityCardMassSendGroupSettingBinding M(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic int N(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void O(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, int p1)
    {
        p0.e = p1;
        return;
    }

    static bridge synthetic void P(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic String R(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0)
    {
        return p0.X();
    }

    static bridge synthetic void S(com.yunke.helper.ui.CardMassSendGroupSettingActivity p0, java.util.List p1)
    {
        p0.b0(p1);
        return;
    }

    private void T()
    {
        com.lxj.xpopup.core.BasePopupView v0_10 = com.yunke.common.utils.b0.h("key_card_send_group_cache_setting", "");
        if (!android.text.TextUtils.isEmpty(v0_10)) {
            com.lxj.xpopup.core.BasePopupView v0_2 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_10, com.yunke.common.net.entity.OperationCacheEntity));
            if (v0_2 != null) {
                if (!android.text.TextUtils.isEmpty(v0_2.getMessage())) {
                    this.f.etVerify.setText(v0_2.getMessage());
                }
                if (!android.text.TextUtils.isEmpty(v0_2.getKey())) {
                    this.f.editText.setText(v0_2.getKey());
                }
                this.f.switch5.setChecked(v0_2.isFirstPhoto());
                com.yunke.helper.dialog.OperationCacheDialog v1_21 = v0_2.getLabelType();
                if (!android.text.TextUtils.isEmpty(v1_21)) {
                    com.yunke.helper.dialog.OperationCacheDialog v2_14 = this.b.iterator();
                    while (v2_14.hasNext()) {
                        int v4_1 = ((android.widget.LinearLayout) v2_14.next());
                        v4_1.setSelected(v4_1.getContentDescription().equals(v1_21));
                    }
                    int v4_4;
                    if (!"0".equals(v1_21)) {
                        v4_4 = 0;
                    } else {
                        v4_4 = 8;
                    }
                    this.f.settingLabel.setVisibility(v4_4);
                    this.f.textView33.setVisibility(8);
                    if (!"1".equals(v1_21)) {
                        if ("2".equals(v1_21)) {
                            this.f.textView32.setVisibility(8);
                            this.f.textView31.setVisibility(0);
                            this.f.textView31.setText(v0_2.getSplit());
                        }
                    } else {
                        this.f.textView32.setVisibility(0);
                        this.f.textView31.setVisibility(8);
                        this.f.textView32.setText(v0_2.getSplit());
                    }
                }
                com.yunke.helper.dialog.OperationCacheDialog v1_38 = v0_2.getAddStartIndex();
                if ("0".equals(v1_38)) {
                    this.a = 1;
                } else {
                    com.yunke.helper.dialog.OperationCacheDialog v1_2 = (Integer.parseInt(v1_38) + 1);
                    this.a = v1_2;
                    this.f.textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(v1_2)})));
                }
                com.yunke.helper.dialog.OperationCacheDialog v1_6 = v0_2.getIntervalTime();
                if ((!android.text.TextUtils.isEmpty(v1_6)) && (!"0".equals(v1_6))) {
                    this.f.editText1.setText(v1_6);
                    this.f.editText1.setSelected(1);
                }
                com.yunke.helper.dialog.OperationCacheDialog v1_9 = v0_2.getmSendList();
                if ((!android.text.TextUtils.isEmpty(v0_2.getKey())) && ((v1_9 != null) && (v1_9.size() > 0))) {
                    new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$9(this, v1_9))).P();
                }
            }
        }
        return;
    }

    private void U(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(62)).enqueue(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$3(this, p5, p4));
        return;
    }

    private void V(android.app.Activity p3)
    {
        this.f.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$4(this, p3));
        return;
    }

    private void W()
    {
        this.f.titlebar.d();
        this.f.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.f.titlebar.setLeftIvResId(2131232111);
        this.f.titlebar.setRightText("视频教程");
        this.f.titlebar.setTitleClickListener(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$2(this));
        return;
    }

    private String X()
    {
        String v0_3 = this.b.iterator();
        while (v0_3.hasNext()) {
            android.widget.LinearLayout v1_0 = ((android.widget.LinearLayout) v0_3.next());
            if (v1_0.isSelected()) {
                return v1_0.getContentDescription().toString();
            }
        }
        return 0;
    }

    private void Y()
    {
        String v2_12;
        String v0_0 = this.X();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setMessage(this.f.etVerify.getText().toString());
        v1_1.setFirstPhoto(this.f.switch5.isChecked());
        v1_1.setKey(this.f.editText.getText().toString());
        if ("从第1个微信群组开始群发".equals(this.f.textView26.getText().toString())) {
            v2_12 = 0;
        } else {
            v2_12 = (this.a - 1);
        }
        String v0_2;
        v1_1.setAddStartIndex(String.valueOf(v2_12));
        v1_1.setIntervalTime(this.f.editText1.getText().toString());
        v1_1.setLabelType(v0_0);
        if (!"1".equals(v0_0)) {
            if (!"2".equals(v0_0)) {
                v0_2 = "";
            } else {
                v0_2 = this.f.textView31.getText().toString();
            }
        } else {
            v0_2 = this.f.textView32.getText().toString();
        }
        v1_1.setSplit(v0_2);
        com.yunke.common.utils.b0.s("key_card_send_group_cache_setting", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private void Z()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.X())) {
            v0_1 = this.f.textView31.getText().toString();
        } else {
            v0_1 = this.f.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_9 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.CardMassSendGroupSettingActivity$7(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$8(this)).show();
        return;
    }

    public static void a0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.CardMassSendGroupSettingActivity));
        return;
    }

    private void b0(java.util.List p11)
    {
        com.yunke.helper.ui.CardMassSendGroupSettingActivity v0_8;
        String v3 = this.X();
        int v1_0 = this.f.editText.getText().toString();
        if (!"0".equals(v3)) {
            com.yunke.helper.ui.CardMassSendGroupSettingActivity v0_4;
            if (!"1".equals(v3)) {
                v0_4 = this.f.textView31;
            } else {
                v0_4 = this.f.textView32;
            }
            v0_8 = v0_4.getText().toString();
        } else {
            v0_8 = "";
        }
        com.yunke.helper.ui.CardMassSendGroupSettingActivity v0_24;
        boolean v2 = v0_8;
        int v4 = Integer.parseInt(this.f.editText1.getText().toString());
        String v5 = this.f.etVerify.getText().toString().trim();
        if ("从第1微信群组开始群发".equals(this.f.textView26.getText().toString())) {
            v0_24 = 0;
        } else {
            v0_24 = (this.a - 1);
        }
        if (com.yunke.helper.task.m4.J2(this, v1_0, v2, v3, v4, v5, v0_24, this.f.switch5.isChecked(), p11)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.c == 1)) {
                com.yunke.helper.task.data.b0.b(62, this.e);
            }
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        android.widget.RelativeLayout v0_41;
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "发名片到群组");
        android.widget.RelativeLayout v0_36 = new java.util.ArrayList();
        this.b = v0_36;
        v0_36.add(this.f.tvFriendAll);
        this.f.tvFriendAll.setSelected(1);
        this.b.add(this.f.tvFriendLabel);
        this.b.add(this.f.tvNoFriendLabel);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.f.editText1.setOnClickListener(this);
        this.f.textView26.setOnClickListener(this);
        this.f.tvFriendAll.setOnClickListener(this);
        this.f.tvFriendLabel.setOnClickListener(this);
        this.f.tvNoFriendLabel.setOnClickListener(this);
        this.f.tvVideo.setOnClickListener(new com.yunke.helper.ui.s0(this));
        this.f.settingLabel.setVisibility(8);
        this.f.btn.setOnClickListener(this);
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.W();
        this.V(this);
        if (!com.yunke.helper.o0.e()) {
            v0_41 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v0_41 = "无限制";
        }
        this.U(this, v0_41);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(62).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$1(this));
        }
        this.f.settingLabel.setOnClickListener(new com.yunke.helper.ui.t0(this));
        this.T();
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                        if (!com.yunke.common.utils.b0.n()) {
                            android.widget.TextView v6_5 = this.c;
                            if (v6_5 != 1) {
                                if (v6_5 != 2) {
                                    if (v6_5 != null) {
                                    } else {
                                        new com.yunke.helper.r0(this).show();
                                        return;
                                    }
                                } else {
                                    new com.yunke.helper.s0(this, 0, 62).show();
                                    return;
                                }
                            }
                        }
                        if (!android.text.TextUtils.isEmpty(this.f.editText.getText())) {
                            this.Y();
                            this.b0(0);
                        } else {
                            com.yunke.helper.util.f.a("请填写名片名称");
                            return;
                        }
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.u0(this)).show();
                        return;
                    }
                }
            case 2131362948:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$6(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个群组", new Object[] {Integer.valueOf(this.d)}))).f(new com.yunke.helper.ui.CardMassSendGroupSettingActivity$5(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                int v0_8 = this.b.iterator();
                while (v0_8.hasNext()) {
                    int v4;
                    int v3_2 = ((android.widget.LinearLayout) v0_8.next());
                    if (v3_2 != p6) {
                        v4 = 0;
                    } else {
                        v4 = 1;
                    }
                    v3_2.setSelected(v4);
                }
                int v0_2 = this.f;
                if (p6 != v0_2.tvFriendAll) {
                    if (p6 != v0_2.tvFriendLabel) {
                        if (p6 != v0_2.tvNoFriendLabel) {
                        } else {
                            v0_2.settingLabel.setVisibility(0);
                            this.f.textView31.setVisibility(0);
                            this.f.textView32.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.f.textView31.getText().toString())) {
                                this.f.textView33.setVisibility(8);
                                return;
                            } else {
                                this.Z();
                                return;
                            }
                        }
                    } else {
                        v0_2.settingLabel.setVisibility(0);
                        this.f.textView32.setVisibility(0);
                        this.f.textView31.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.f.textView32.getText().toString().trim())) {
                            this.f.textView33.setVisibility(8);
                            return;
                        } else {
                            this.Z();
                            return;
                        }
                    }
                } else {
                    v0_2.settingLabel.setVisibility(8);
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityCardMassSendGroupSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.f = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
