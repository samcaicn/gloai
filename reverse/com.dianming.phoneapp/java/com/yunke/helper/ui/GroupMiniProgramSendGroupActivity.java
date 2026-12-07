package com.yunke.helper.ui;
public class GroupMiniProgramSendGroupActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private int a;
    private java.util.ArrayList b;
    private int c;
    private int d;
    private int e;
    private com.yunke.helper.ui.databinding.ActivitySendGroupMiniprogramBinding f;

    public GroupMiniProgramSendGroupActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "小程序到群组", String.valueOf(61));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, android.view.View p1)
    {
        p0.Z();
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, android.view.View p1)
    {
        p0.onClick(p0.f.btn);
        return;
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivitySendGroupMiniprogramBinding M(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0)
    {
        return p0.f;
    }

    static bridge synthetic int N(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void O(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, int p1)
    {
        p0.d = p1;
        return;
    }

    static bridge synthetic void P(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, int p1)
    {
        p0.c = p1;
        return;
    }

    static bridge synthetic String R(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0)
    {
        return p0.X();
    }

    static bridge synthetic void S(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p0, java.util.List p1)
    {
        p0.a0(p1);
        return;
    }

    private void T(com.yunke.common.net.entity.OperationCacheEntity p7)
    {
        if (p7 != null) {
            if (!android.text.TextUtils.isEmpty(p7.getMessage())) {
                this.f.etVerify.setText(p7.getMessage());
            }
            android.widget.TextView v0_4 = p7.getLabelType();
            if (!android.text.TextUtils.isEmpty(v0_4)) {
                String v1_5 = this.b.iterator();
                while (v1_5.hasNext()) {
                    int v3_1 = ((android.widget.LinearLayout) v1_5.next());
                    v3_1.setSelected(v3_1.getContentDescription().equals(v0_4));
                }
                int v3_4;
                if (!"0".equals(v0_4)) {
                    v3_4 = 0;
                } else {
                    v3_4 = 8;
                }
                this.f.settingLabel.setVisibility(v3_4);
                this.f.textView33.setVisibility(8);
                if (!"1".equals(v0_4)) {
                    if ("2".equals(v0_4)) {
                        this.f.textView32.setVisibility(8);
                        this.f.textView31.setVisibility(0);
                        this.f.textView31.setText(p7.getSplit());
                    }
                } else {
                    this.f.textView32.setVisibility(0);
                    this.f.textView31.setVisibility(8);
                    this.f.textView32.setText(p7.getSplit());
                }
            }
            android.widget.TextView v0_21 = p7.getAddStartIndex();
            if (!"0".equals(v0_21)) {
                android.widget.TextView v0_24 = (Integer.parseInt(v0_21) + 1);
                this.a = v0_24;
                this.f.textView26.setText(String.format("从第%s个微信群组开始群发", new Object[] {Integer.valueOf(v0_24)})));
            }
            android.widget.TextView v0_28 = p7.getIntervalTime();
            if ((!android.text.TextUtils.isEmpty(v0_28)) && (!"0".equals(v0_28))) {
                this.f.editText.setText(v0_28);
                this.f.editText.setSelected(1);
            }
            com.lxj.xpopup.core.BasePopupView v7_1 = p7.getmSendList();
            if ((v7_1 != null) && (v7_1.size() > 0)) {
                new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$9(this, v7_1))).P();
            }
        }
        return;
    }

    private void U(android.app.Activity p4, String p5)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(61)).enqueue(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$5(this, p5, p4));
        return;
    }

    private void V(android.app.Activity p3)
    {
        this.f.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$6(this, p3));
        return;
    }

    private void W()
    {
        this.f.titlebar.d();
        this.f.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.f.titlebar.setLeftIvResId(2131232111);
        this.f.titlebar.setRightText("视频教程");
        this.f.titlebar.setTitleClickListener(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$4(this));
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
        String v2_5;
        String v0_0 = this.X();
        String v1_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_1.setMessage(this.f.etVerify.getText().toString());
        if ("从第1个微信群组开始群发".equals(this.f.textView26.getText().toString())) {
            v2_5 = 0;
        } else {
            v2_5 = (this.a - 1);
        }
        String v0_2;
        v1_1.setAddStartIndex(String.valueOf(v2_5));
        v1_1.setIntervalTime(this.f.editText.getText().toString());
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
        com.yunke.common.utils.b0.s("key_mini_send_group_cache_setting", new com.google.gson.Gson().toJson(v1_1));
        com.yunke.util.j.c("wxz", new com.google.gson.Gson().toJson(v1_1));
        return;
    }

    private void Z()
    {
        com.lxj.xpopup.core.BasePopupView v0_1;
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
        com.lxj.xpopup.core.BasePopupView v0_9 = com.yunke.common.utils.b0.h("key_wechat_group_name", "");
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$7(this).getType())));
        }
        com.yunke.helper.ui.GroupMiniProgramSendGroupActivity v1_7 = Boolean.FALSE;
        new com.lxj.xpopup.XPopup$Builder(this).N(v1_7).O(0).j0(v1_7).r(new com.yunke.helper.dialog.GroupLabelDialog(this, "选择微信群组", "更新微信群组列表", v4_1, v5_1).c0(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$8(this))).P();
        return;
    }

    private void a0(java.util.List p9)
    {
        String v4 = this.X();
        String v0_1 = 0;
        if ((p9 == 0) && (!"从第1微信群组开始群发".equals(this.f.textView26.getText().toString()))) {
            v0_1 = (this.a - 1);
        }
        String v0_14;
        String v2_1 = v0_1;
        int v1_2 = this.f.etVerify.getText().toString().trim();
        if (!"0".equals(v4)) {
            String v0_11;
            if (!"1".equals(v4)) {
                v0_11 = this.f.textView31;
            } else {
                v0_11 = this.f.textView32;
            }
            v0_14 = v0_11.getText().toString();
        } else {
            v0_14 = "";
        }
        if (com.yunke.helper.task.m4.u4(this, v1_2, v2_1, v0_14, v4, Integer.parseInt(this.f.editText.getText().toString()), p9)) {
            if ((!com.yunke.common.utils.b0.n()) && (this.c == 1)) {
                com.yunke.helper.task.data.b0.b(61, this.d);
            }
            this.finish();
        }
        return;
    }

    protected void initView()
    {
        int v0_32;
        this.f.titlebar.a(this, "小程序到群组");
        int v0_23 = new java.util.ArrayList();
        this.b = v0_23;
        v0_23.add(this.f.tvFriendAll);
        this.f.tvFriendAll.setSelected(1);
        this.b.add(this.f.tvFriendLabel);
        this.b.add(this.f.tvNoFriendLabel);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363931).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.f.editText.setOnClickListener(this);
        this.f.textView26.setOnClickListener(this);
        this.f.tvFriendAll.setOnClickListener(this);
        this.f.tvFriendLabel.setOnClickListener(this);
        this.f.tvNoFriendLabel.setOnClickListener(this);
        this.f.settingLabel.setVisibility(8);
        this.f.btn.setOnClickListener(this);
        int v0_31 = com.yunke.common.utils.b0.h("key_mini_send_group_cache_setting", "");
        if (android.text.TextUtils.isEmpty(v0_31)) {
            v0_32 = 0;
        } else {
            v0_32 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_31, com.yunke.common.net.entity.OperationCacheEntity));
        }
        com.yunke.helper.ui.h4 v2_20;
        if (v0_32 == 0) {
            v2_20 = 0;
        } else {
            v2_20 = Integer.parseInt(v0_32.getAddStartIndex());
        }
        this.e = v2_20;
        if (v2_20 > null) {
            com.yunke.helper.ui.h4 v2_22 = (v2_20 + 1);
            this.a = v2_22;
            this.f.textView26.setText(String.format("从第%s个群组开始群发", new Object[] {Integer.valueOf(v2_22)})));
            this.f.textView26.setSelected(1);
        }
        this.f.settingLabel.setOnClickListener(new com.yunke.helper.ui.g4(this));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.W();
        this.V(this);
        this.U(this, "无限制");
        if (!com.yunke.common.utils.b0.n()) {
            com.yunke.common.net.d.with().A0(new com.yunke.common.net.request.NonVipFunctionStatus().setFunction(61).setTime(new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date()).toString()).setQuery("1")).enqueue(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$3(this));
        }
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.h4(this));
        this.T(v0_32);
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
                                    new com.yunke.helper.s0(this, 0, 61).show();
                                    return;
                                }
                            }
                        }
                        this.Y();
                        this.a0(0);
                    } else {
                        com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                        new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.f4(this)).show();
                        return;
                    }
                }
            case 2131362947:
            case 2131363354:
            case 2131363931:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "群发间隔时间", "群发间隔时间设置").f(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$2(this)).show();
                return;
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", String.format("上次群发到第%s个群组", new Object[] {Integer.valueOf(this.e)}))).f(new com.yunke.helper.ui.GroupMiniProgramSendGroupActivity$1(this)).show();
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivitySendGroupMiniprogramBinding.inflate(android.view.LayoutInflater.from(this));
        this.f = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
