package com.yunke.helper.ui;
public class CollectionMassSendGroupSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private int a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private com.yunke.helper.ui.databinding.ActivityCollectionMassSendGroupSettingBinding e;

    public CollectionMassSendGroupSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.Z();
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.e.btn);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "发收藏到群组", String.valueOf(63));
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivityCollectionMassSendGroupSettingBinding M(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0)
    {
        return p0.e;
    }

    static bridge synthetic int N(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void O(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void P(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic String R(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0)
    {
        return p0.X();
    }

    static bridge synthetic void S(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p0, java.util.List p1)
    {
        p0.b0(p1);
        return;
    }

    private void T(com.yunke.common.net.entity.OperationCacheEntity p7)
    {
        if (p7 != null) {
            if (!android.text.TextUtils.isEmpty(p7.getMessage())) {
                this.e.etVerify2.setText(p7.getMessage());
            }
            if (!android.text.TextUtils.isEmpty(p7.getKey())) {
                this.e.etVerify.setText(p7.getKey());
            }
            this.e.switch5.setChecked(p7.isFirstPhoto());
            this.e.switchError.setChecked(p7.isOnError());
            android.widget.TextView v0_16 = p7.getLabelType();
            if (!android.text.TextUtils.isEmpty(v0_16)) {
                String v1_15 = this.b.iterator();
                while (v1_15.hasNext()) {
                    String v3_1 = ((android.widget.LinearLayout) v1_15.next());
                    v3_1.setSelected(v3_1.getContentDescription().equals(v0_16));
                }
                String v3_4;
                if (!"0".equals(v0_16)) {
                    v3_4 = 0;
                } else {
                    v3_4 = 8;
                }
                this.e.settingLabel.setVisibility(v3_4);
                this.e.textView33.setVisibility(8);
                if (!"1".equals(v0_16)) {
                    if ("2".equals(v0_16)) {
                        this.e.textView32.setVisibility(8);
                        this.e.textView31.setVisibility(0);
                        this.e.textView31.setText(p7.getSplit());
                    }
                } else {
                    this.e.textView32.setVisibility(0);
                    this.e.textView31.setVisibility(8);
                    this.e.textView32.setText(p7.getSplit());
                }
            }
            android.widget.TextView v0_33 = p7.getAddStartIndex();
            if ("0".equals(v0_33)) {
                this.a = 1;
            } else {
                this.a = (Integer.parseInt(v0_33) + 1);
            }
            this.e.textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(this.a)})));
            android.widget.TextView v0_0 = p7.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v0_0)) && (!"0".equals(v0_0))) {
                this.e.editText.setText(v0_0);
                this.e.editText.setSelected(1);
            }
            com.lxj.xpopup.core.BasePopupView v7_1 = p7.getmSendList();
            if ((v7_1 != null) && (v7_1.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$9(this, v7_1))).P();
            }
        }
        return;
    }

    private void U(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(63)).enqueue(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$3(this, p5, p4));
        return;
    }

    private void V(android.app.Activity p3)
    {
        this.e.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$4(this, p3));
        return;
    }

    private void W()
    {
        this.e.titlebar.d();
        this.e.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.e.titlebar.setLeftIvResId(2131232111);
        this.e.titlebar.setRightText("视频教程");
        this.e.titlebar.setTitleClickListener(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$2(this));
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
        String v2_15;
        String v0_0 = this.X();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setMessage(this.e.etVerify2.getText().toString());
        v1_1.setFirstPhoto(this.e.switch5.isChecked());
        v1_1.setOnError(this.e.switchError.isChecked());
        v1_1.setKey(this.e.etVerify.getText().toString());
        if ("从第1个微信群组开始群发".equals(this.e.textView26.getText().toString())) {
            v2_15 = 0;
        } else {
            v2_15 = (this.a - 1);
        }
        String v0_2;
        v1_1.setAddStartIndex(String.valueOf(v2_15));
        v1_1.setIntervalTime(this.e.editText.getText().toString());
        v1_1.setLabelType(v0_0);
        if (!"1".equals(v0_0)) {
            if (!"2".equals(v0_0)) {
                v0_2 = "";
            } else {
                v0_2 = this.e.textView31.getText().toString();
            }
        } else {
            v0_2 = this.e.textView32.getText().toString();
        }
        v1_1.setSplit(v0_2);
        com.yunke.common.utils.b0.s("key_collection_send_group_cache_setting", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private void Z()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.X())) {
            v0_1 = this.e.textView31.getText().toString();
        } else {
            v0_1 = this.e.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        com.yunke.helper.ui.SelectLabel2Dialog v0_9 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$7(this).getType())));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信群组", "更新微信群组列表", this, v4_1, v5_1).g(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$8(this)).show();
        return;
    }

    public static void a0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.CollectionMassSendGroupSettingActivity));
        return;
    }

    private void b0(java.util.List p12)
    {
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity v0_8;
        String v3 = this.X();
        int v1_0 = this.e.etVerify.getText().toString();
        if (!"0".equals(v3)) {
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity v0_4;
            if (!"1".equals(v3)) {
                v0_4 = this.e.textView31;
            } else {
                v0_4 = this.e.textView32;
            }
            v0_8 = v0_4.getText().toString();
        } else {
            v0_8 = "";
        }
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity v0_24;
        boolean v2 = v0_8;
        int v4 = Integer.parseInt(this.e.editText.getText().toString());
        String v5 = this.e.etVerify2.getText().toString().trim();
        if ("从第1微信群组开始群发".equals(this.e.textView26.getText().toString())) {
            v0_24 = 0;
        } else {
            v0_24 = (this.a - 1);
        }
        if (com.yunke.helper.task.m4.X2(this, v1_0, v2, v3, v4, v5, v0_24, this.e.switch5.isChecked(), this.e.switchError.isChecked(), p12)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.c == 1)) {
                com.yunke.helper.task.data.b0.b(63, this.d);
            }
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        int v0_34;
        this.e.titlebar.a(this, "发收藏到群组");
        int v0_23 = new java.util.ArrayList();
        this.b = v0_23;
        v0_23.add(this.e.tvFriendAll);
        this.e.tvFriendAll.setSelected(1);
        this.b.add(this.e.tvFriendLabel);
        this.b.add(this.e.tvNoFriendLabel);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.e.editText.setOnClickListener(this);
        this.e.textView26.setOnClickListener(this);
        this.e.tvFriendAll.setOnClickListener(this);
        this.e.tvFriendLabel.setOnClickListener(this);
        this.e.tvNoFriendLabel.setOnClickListener(this);
        this.e.settingLabel.setVisibility(8);
        this.e.tvVideo.setOnClickListener(new com.yunke.helper.ui.h1(this));
        this.e.btn.setOnClickListener(this);
        int v0_33 = com.yunke.common.utils.b0.h("key_collection_send_group_cache_setting", "");
        if (android.text.TextUtils.isEmpty(v0_33)) {
            v0_34 = 0;
        } else {
            v0_34 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_33, com.yunke.common.net.entity.OperationCacheEntity));
        }
        retrofit2.Call v1_0;
        this.e.settingLabel.setOnClickListener(new com.yunke.helper.ui.i1(this));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.W();
        this.V(this);
        if (!com.yunke.helper.o0.e()) {
            v1_0 = String.valueOf(com.yunke.util.FunctionalFrequencyUtil.a.p(this, com.yunke.common.utils.b0.d()));
        } else {
            v1_0 = "无限制";
        }
        this.U(this, v1_0);
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(63).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date())).setQuery("1")).enqueue(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$1(this));
        }
        this.T(v0_34);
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
                                    new com.yunke.helper.s0(this, 0, 63).show();
                                    return;
                                }
                            }
                        }
                        this.Y();
                        this.b0(0);
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.g1(this)).show();
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$6(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个群组", new Object[] {Integer.valueOf(this.a)}))).f(new com.yunke.helper.ui.CollectionMassSendGroupSettingActivity$5(this)).show();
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
                int v0_2 = this.e;
                if (p6 != v0_2.tvFriendAll) {
                    if (p6 != v0_2.tvFriendLabel) {
                        if (p6 != v0_2.tvNoFriendLabel) {
                        } else {
                            v0_2.settingLabel.setVisibility(0);
                            this.e.textView31.setVisibility(0);
                            this.e.textView32.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.e.textView31.getText().toString())) {
                                this.e.textView33.setVisibility(8);
                                return;
                            } else {
                                this.Z();
                                return;
                            }
                        }
                    } else {
                        v0_2.settingLabel.setVisibility(0);
                        this.e.textView32.setVisibility(0);
                        this.e.textView31.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.e.textView32.getText().toString().trim())) {
                            this.e.textView33.setVisibility(8);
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityCollectionMassSendGroupSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.e = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
