package com.yunke.helper.ui;
public class MassSendFriendSettingActivity extends com.yunke.view.YunkeBaseAppBarActivity implements android.view.View$OnClickListener {
    private static final int f = 10000;
    private int a;
    private int b;
    private java.util.ArrayList c;
    private com.yunke.helper.ui.databinding.ActivityMassSendFriendSettingBinding d;
    private com.luck.picture.lib.entity.LocalMedia e;

    public MassSendFriendSettingActivity()
    {
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.MassSendFriendSettingActivity p1, android.view.View p2)
    {
        p1.getClass();
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(p1, "分组发消息", String.valueOf(4));
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.MassSendFriendSettingActivity p0, android.view.View p1)
    {
        p0.onClick(p0.d.btn);
        return;
    }

    public static synthetic Boolean L(com.yunke.helper.ui.MassSendFriendSettingActivity p3, String p4)
    {
        p3.getClass();
        boolean v4_1 = com.yunke.helper.script.MassTextingScript.a.Q0(p4, 1, 0);
        if (v4_1) {
            com.yunke.helper.task.m4.O1();
            p3.finish();
        }
        return Boolean.valueOf(v4_1);
    }

    static bridge synthetic com.yunke.helper.ui.databinding.ActivityMassSendFriendSettingBinding M(com.yunke.helper.ui.MassSendFriendSettingActivity p0)
    {
        return p0.d;
    }

    static bridge synthetic int N(com.yunke.helper.ui.MassSendFriendSettingActivity p0)
    {
        return p0.b;
    }

    static bridge synthetic int O(com.yunke.helper.ui.MassSendFriendSettingActivity p0)
    {
        return p0.a;
    }

    static bridge synthetic void P(com.yunke.helper.ui.MassSendFriendSettingActivity p0, int p1)
    {
        p0.b = p1;
        return;
    }

    static bridge synthetic void Q(com.yunke.helper.ui.MassSendFriendSettingActivity p0, int p1)
    {
        p0.a = p1;
        return;
    }

    static bridge synthetic String R(com.yunke.helper.ui.MassSendFriendSettingActivity p0)
    {
        return p0.b0();
    }

    static bridge synthetic void S(com.yunke.helper.ui.MassSendFriendSettingActivity p0)
    {
        p0.e0();
        return;
    }

    static bridge synthetic void T(com.yunke.helper.ui.MassSendFriendSettingActivity p0, java.util.List p1)
    {
        p0.g0(p1);
        return;
    }

    private com.yunke.common.net.entity.TaskMassTextingLocalityEntity V(int p2, String p3, int p4, String p5, int p6, String p7, boolean p8, boolean p9, int p10, int p11, int p12, boolean p13, int p14, boolean p15, int p16)
    {
        com.yunke.common.net.entity.TaskMassTextingLocalityEntity v0_1 = new com.yunke.common.net.entity.TaskMassTextingLocalityEntity();
        v0_1.setType(p2);
        v0_1.setTaskKey(p4);
        v0_1.setCondition(p3);
        v0_1.setIsCondition(p5);
        v0_1.setSearchType(p6);
        v0_1.setContent(p7);
        v0_1.setShield(p8);
        v0_1.setFirstImgAndVideo(p9);
        v0_1.setNumberOfPeoplePerBatch(p10);
        v0_1.setDivideIntoSeveralBatches(p11);
        v0_1.setFirstStart(p12);
        v0_1.setBatch(p13);
        v0_1.setAllNumber(p14);
        v0_1.setHasImgOrVideo(p15);
        v0_1.setEndIndex(p16);
        v0_1.setRefreshTitle(1);
        return v0_1;
    }

    private void W()
    {
        android.widget.TextView v0_25 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
        if (!android.text.TextUtils.isEmpty(v0_25)) {
            android.widget.TextView v0_2 = ((java.util.Map) new com.google.gson.Gson().fromJson(v0_25, new com.yunke.helper.ui.MassSendFriendSettingActivity$13(this).getType()));
            if (v0_2 != null) {
                android.widget.TextView v0_10 = ((String) v0_2.get("wxz"));
                if (!android.text.TextUtils.isEmpty(v0_10)) {
                    android.widget.TextView v0_24 = ((com.yunke.common.net.entity.OperationCacheEntity) new com.google.gson.Gson().fromJson(v0_10, com.yunke.common.net.entity.OperationCacheEntity));
                    String v1_46 = v0_24.getFilePath();
                    if ((v1_46 != null) && (v1_46.size() > 0)) {
                        String v1_47 = v1_46.iterator();
                        while (v1_47.hasNext()) {
                            String v3_4 = new java.io.File(((String) v1_47.next()));
                            if ((!v3_4.isFile()) || (!v3_4.exists())) {
                                break;
                            }
                            if (this.e == null) {
                                this.e = new com.luck.picture.lib.entity.LocalMedia();
                            }
                            this.e.setPath(v3_4.getPath());
                            this.e.setRealPath(v3_4.getPath());
                            this.e.getPath();
                            this.d0();
                        }
                    }
                    if (!android.text.TextUtils.isEmpty(v0_24.getMessage())) {
                        this.d.etVerify.setText(v0_24.getMessage());
                    }
                    this.d.switch5.setChecked(v0_24.isFirstPhoto());
                    String v1_55 = v0_24.getLabelType();
                    int v4_0 = 0;
                    if (!android.text.TextUtils.isEmpty(v1_55)) {
                        String v2_38 = this.c.iterator();
                        while (v2_38.hasNext()) {
                            int v6_1 = ((android.widget.LinearLayout) v2_38.next());
                            v6_1.setSelected(v6_1.getContentDescription().equals(v1_55));
                        }
                        int v6_4;
                        if (!"0".equals(v1_55)) {
                            v6_4 = 0;
                        } else {
                            v6_4 = 8;
                        }
                        this.d.settingLabel.setVisibility(v6_4);
                        this.d.textView33.setVisibility(8);
                        if (!"1".equals(v1_55)) {
                            if ("2".equals(v1_55)) {
                                this.d.textView32.setVisibility(8);
                                this.d.textView31.setVisibility(0);
                                this.d.textView31.setText(v0_24.getSplit());
                            }
                        } else {
                            this.d.textView32.setVisibility(0);
                            this.d.textView31.setVisibility(8);
                            this.d.textView32.setText(v0_24.getSplit());
                        }
                    }
                    String v1_13 = v0_24.getAddStartIndex();
                    if (!android.text.TextUtils.isEmpty(v1_13)) {
                        if ("0".equals(v1_13)) {
                            this.a = 1;
                        } else {
                            this.a = (Integer.parseInt(v1_13) + 1);
                        }
                        this.d.textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(this.a)})));
                    }
                    if (!android.text.TextUtils.isEmpty(v0_24.getAddCount())) {
                        this.d.tvGroup.setText(v0_24.getAddCount());
                    }
                    String v2_13;
                    this.d.switch6.setChecked(v0_24.ismFlag());
                    if (!v0_24.ismFlag()) {
                        v2_13 = 8;
                    } else {
                        v2_13 = 0;
                    }
                    this.d.llBatch.setVisibility(v2_13);
                    if (v0_24.ismFlag()) {
                        v4_0 = 8;
                    }
                    this.d.llCount.setVisibility(v4_0);
                    if ((v0_24.getmBatch() > 0) && (v0_24.getmBatchChange() > 0)) {
                        this.b = v0_24.getmBatch();
                        this.d.tvBatch.setText(String.valueOf(v0_24.getmBatchChange()));
                        android.widget.TextView v0_6 = this.d;
                        v0_6.tvBatchText.setText(String.format("设置发送批数,目前共发送 %s 人", new Object[] {Integer.valueOf((Integer.parseInt(v0_6.tvBatch.getText().toString()) * this.b))})));
                        this.d.tvChangeText.setText(String.format("自动发送：系统会自动每次按%s人进行分批发送，发完一批自动执行下一批！", new Object[] {Integer.valueOf(this.b)})));
                    }
                }
            }
        }
        if (this.a0()) {
            new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.OperationCacheDialog(this, "检测到您有未完成的数据，是否继续？").e0(new com.yunke.helper.ui.MassSendFriendSettingActivity$14(this))).P();
        }
        return;
    }

    private void X(android.app.Activity p4)
    {
        com.yunke.common.net.d.witchNewWxz().k1(new com.yunke.common.net.request.TypeBody().setType(4)).enqueue(new com.yunke.helper.ui.MassSendFriendSettingActivity$4(this, p4));
        return;
    }

    private void Y(android.app.Activity p3)
    {
        this.d.appbarPoster.addOnOffsetChangedListener(new com.yunke.helper.ui.MassSendFriendSettingActivity$5(this, p3));
        return;
    }

    private void Z()
    {
        this.d.titlebar.d();
        this.d.titlebar.setTitleColor(androidx.core.content.ContextCompat.getColor(this, 2131100721));
        this.d.titlebar.setLeftIvResId(2131232111);
        this.d.titlebar.setRightText("视频教程");
        this.d.titlebar.setTitleClickListener(new com.yunke.helper.ui.MassSendFriendSettingActivity$3(this));
        return;
    }

    private boolean a0()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_mass_texting_friend_name", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            int v0_2 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_3, new com.yunke.helper.ui.MassSendFriendSettingActivity$15(this).getType()));
            if ((v0_2 != 0) && (v0_2.size() != 0)) {
                int v1_2 = 0;
                while (v1_2 < v0_2.size()) {
                    com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity v3_5 = ((com.yunke.common.net.entity.TaskMassTextingFriendSuspendSaveEntity) v0_2.get(v1_2));
                    if ((v3_5 == null) || (!"4".equals(v3_5.getTaskId()))) {
                        v1_2++;
                    } else {
                        if ((v3_5.getLastFriendMap() == null) || (v3_5.getLastFriendMap().size() <= 0)) {
                            break;
                        }
                        return 1;
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private String b0()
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

    private void c0(String p5)
    {
        String v0_0 = this.b0();
        String v1_2 = new com.yunke.common.net.entity.OperationCacheEntity();
        v1_2.setMessage(this.d.etVerify.getText().toString());
        if (!android.text.TextUtils.isEmpty(p5)) {
            java.util.Map v2_4 = new java.util.ArrayList();
            v2_4.add(p5);
            v1_2.setFilePath(v2_4);
        }
        java.util.HashMap v5_9;
        v1_2.setFirstPhoto(this.d.switch5.isChecked());
        if ("从第1个微信好友开始群发".equals(this.d.textView26.getText().toString())) {
            v5_9 = 0;
        } else {
            v5_9 = (this.a - 1);
        }
        java.util.HashMap v5_20;
        v1_2.setAddStartIndex(String.valueOf(v5_9));
        v1_2.setLabelType(v0_0);
        v1_2.setAddCount(this.d.tvGroup.getText().toString());
        if (!"1".equals(v0_0)) {
            if (!"2".equals(v0_0)) {
                v5_20 = "";
            } else {
                v5_20 = this.d.textView31.getText().toString();
            }
        } else {
            v5_20 = this.d.textView32.getText().toString();
        }
        v1_2.setmFlag(this.d.switch6.isChecked());
        v1_2.setmBatch(this.b);
        v1_2.setmBatchChange(Integer.parseInt(this.d.tvBatch.getText().toString()));
        v1_2.setSplit(v5_20);
        String v0_17 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
        java.util.Map v2_1 = new java.util.HashMap();
        if (!android.text.TextUtils.isEmpty(v0_17)) {
            v2_1 = ((java.util.Map) new com.google.gson.Gson().fromJson(v0_17, new com.yunke.helper.ui.MassSendFriendSettingActivity$16(this).getType()));
        }
        v2_1.put("wxz", new com.google.gson.Gson().toJson(v1_2));
        com.yunke.common.utils.b0.s("key_group_send_massage_cache", new com.google.gson.Gson().toJson(v2_1));
        return;
    }

    private void d0()
    {
        if (this.e != null) {
            this.findViewById(2131363957).setVisibility(0);
            com.bumptech.glide.b.I(this).O(this.e.getPath()).V0(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().i()).x0(2131099811)).r(com.bumptech.glide.load.engine.j.a))).p1(((android.widget.ImageView) this.findViewById(2131363426)));
            return;
        } else {
            ((android.widget.ImageView) this.findViewById(2131363426)).setImageResource(2131232270);
            this.findViewById(2131363957).setVisibility(8);
            return;
        }
    }

    private void e0()
    {
        com.yunke.helper.ui.SelectLabel2Dialog v0_1;
        java.util.HashSet v4_1 = new java.util.HashSet();
        if (!"1".equals(this.b0())) {
            v0_1 = this.d.textView31.getText().toString();
        } else {
            v0_1 = this.d.textView32.getText().toString();
        }
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            v4_1.addAll(java.util.Arrays.asList(v0_1.split(",")));
        }
        com.yunke.helper.ui.SelectLabel2Dialog v0_9 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        com.yunke.helper.ui.MassSendFriendSettingActivity$12 v1_4 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v1_4 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.MassSendFriendSettingActivity$11(this).getType()));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v1_4).g(new com.yunke.helper.ui.MassSendFriendSettingActivity$12(this)).show();
        return;
    }

    public static void f0(android.app.Activity p2)
    {
        p2.startActivity(new android.content.Intent(p2, com.yunke.helper.ui.MassSendFriendSettingActivity));
        return;
    }

    private void g0(java.util.List p20)
    {
        void v1 = this;
        com.yunke.helper.script.Script v0_0 = com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a;
        if (v0_0.i(this)) {
            String v2_11 = this.e;
            if (v2_11 != null) {
                this.U(v2_11.getRealPath());
            }
            String v2_0 = "";
            if (p20 == null) {
                com.yunke.helper.ui.v4 v3_5;
                com.yunke.helper.ui.v4 v3_1 = this.e;
                if (v3_1 == null) {
                    v3_5 = "";
                } else {
                    v3_5 = v3_1.getRealPath();
                }
                v1 = this.c0(v3_5);
            }
            com.yunke.helper.ui.v4 v3_10 = v1.b0();
            String v4_10 = v1.d.tvGroup.getText().toString();
            boolean v5 = "1";
            if (!"1".equals(v3_10)) {
                if ("2".equals(v3_10)) {
                    v2_0 = v1.d.textView31.getText().toString();
                }
            } else {
                v2_0 = v1.d.textView32.getText().toString();
            }
            int v10_7;
            String v4_11;
            int v6_6 = v1.d.textView26.getText().toString();
            int v6_8 = Integer.parseInt(v6_6.substring((v6_6.indexOf("第") + 1), v6_6.indexOf("个")));
            int v11_5 = -1;
            if (!v4_10.contains("-")) {
                v4_11 = -1;
                v10_7 = 0;
            } else {
                v10_7 = (Integer.parseInt(v4_10.substring(0, v4_10.lastIndexOf("-"))) - 1);
                v4_11 = (Integer.parseInt(v4_10.substring((v4_10.lastIndexOf("-") + 1))) - 1);
            }
            if (!v1.d.switch6.isChecked()) {
                v6_8 = Math.max(v6_8, v10_7);
            }
            int v16;
            int v6_10 = Math.max((v6_8 - 1), 0);
            if (!v1.d.switch6.isChecked()) {
                v16 = v4_11;
            } else {
                v16 = -1;
            }
            int v8_3;
            String v4_3 = v1.d.etVerify.getText().toString();
            if ((v3_10 == null) || (!v3_10.equals("0"))) {
                if ((v3_10 == null) || (!v3_10.equals("1"))) {
                    v8_3 = 1;
                } else {
                    v5 = "2";
                    v8_3 = 0;
                }
            }
            String v7_1;
            com.yunke.helper.ui.v4 v3_4 = v1.d.switch5.isChecked();
            if (android.text.TextUtils.isEmpty(v4_3)) {
                v7_1 = 2;
            } else {
                v7_1 = 1;
            }
            int v10_3;
            if (!v1.d.switch6.isChecked()) {
                v10_3 = 200;
            } else {
                v10_3 = v1.b;
            }
            boolean v13_4 = Integer.parseInt(v1.d.tvBatch.getText().toString());
            int v14_2 = v1.d.switch6.isChecked();
            if (v1.d.switch6.isChecked()) {
                v11_5 = (Integer.parseInt(v1.d.tvBatch.getText().toString()) * v1.b);
            }
            int v15_5;
            if (v1.e == null) {
                v15_5 = 0;
            } else {
                v15_5 = 1;
            }
            String v2_3 = new com.google.gson.Gson().toJson(v1.V(v7_1, v2_0, 4, v5, 1, v4_3, v8_3, v3_4, v10_3, v13_4, v6_10, v14_2, v11_5, v15_5, v16));
            com.yunke.helper.ui.v4 v3_11 = new StringBuilder();
            v3_11.append("json");
            v3_11.append(v2_3);
            com.yunke.util.j.a("群发助手", v3_11.toString());
            if (v0_0.j(v1, 1)) {
                com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.v4(v1, v2_3), "群发助手");
                return;
            }
        }
        return;
    }

    public String U(String p8)
    {
        try {
            java.io.FileInputStream v1_1 = new java.io.File(p8);
            String v2_4 = new java.io.File(android.os.Environment.getExternalStoragePublicDirectory(android.os.Environment.DIRECTORY_PICTURES), com.yunke.common.b.b());
        } catch (Exception) {
            return "";
        }
        if (!v2_4.exists()) {
            v2_4.mkdirs();
        }
        byte[] v3_3 = p8.substring(p8.lastIndexOf("."));
        int v4_1 = new StringBuilder();
        v4_1.append(v2_4.getPath());
        v4_1.append(java.io.File.separator);
        v4_1.append(System.currentTimeMillis());
        v4_1.append(v3_3);
        String v2_3 = v4_1.toString();
        if ((!v1_1.exists()) || (!v1_1.isFile())) {
            return "";
        } else {
            if (v1_1.canRead()) {
                java.io.FileInputStream v1_4 = new java.io.FileInputStream(p8);
                java.io.FileOutputStream v8_2 = new java.io.FileOutputStream(v2_3);
                byte[] v3_8 = new byte[1024];
                while(true) {
                    int v4_2 = v1_4.read(v3_8);
                    if (v4_2 == -1) {
                        break;
                    }
                    v8_2.write(v3_8, 0, v4_2);
                }
                v1_4.close();
                v8_2.flush();
                v8_2.close();
                com.yunke.common.utils.m.D(this, v2_3);
                return v2_3;
            } else {
                return "";
            }
        }
    }

    protected void initView()
    {
        ((com.yunke.view.TitlebarUI) this.findViewById(2131364893)).a(this, "群发助手");
        android.widget.TextView v0_36 = new java.util.ArrayList();
        this.c = v0_36;
        v0_36.add(this.d.tvFriendAll);
        this.d.tvFriendAll.setSelected(1);
        this.c.add(this.d.tvFriendLabel);
        this.c.add(this.d.tvNoFriendLabel);
        this.findViewById(2131363928).setOnClickListener(this);
        this.findViewById(2131363353).setOnClickListener(this);
        this.findViewById(2131363967).setOnClickListener(this);
        this.findViewById(2131363354).setOnClickListener(this);
        this.d.tvGroup.setOnClickListener(this);
        this.d.textView26.setOnClickListener(this);
        this.d.btn.setOnClickListener(this);
        this.d.tvFriendAll.setOnClickListener(this);
        this.d.tvFriendLabel.setOnClickListener(this);
        this.d.tvNoFriendLabel.setOnClickListener(this);
        this.findViewById(2131363426).setOnClickListener(this);
        this.findViewById(2131363957).setOnClickListener(this);
        this.d.settingLabel.setVisibility(8);
        this.findViewById(2131366117).setOnClickListener(new com.yunke.helper.ui.w4(this));
        this.d.settingLabel.setOnClickListener(new com.yunke.helper.ui.MassSendFriendSettingActivity$1(this));
        com.yunke.login.m1.f(this, this.getResources().getColor(2131099737), 1);
        this.Z();
        this.Y(this);
        this.b = 200;
        this.X(this);
        this.W();
        this.d.switch6.setOnCheckedChangeListener(new com.yunke.helper.ui.MassSendFriendSettingActivity$2(this));
        this.d.tvChangeCount.setOnClickListener(this);
        this.d.tvBatch.setOnClickListener(this);
        return;
    }

    protected void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p3 == -1) && (p2 == 188)) {
            com.luck.picture.lib.entity.LocalMedia v2_3 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p4);
            if ((v2_3 != null) && (v2_3.size() > 0)) {
                this.e = ((com.luck.picture.lib.entity.LocalMedia) v2_3.get(0));
            }
            this.d0();
        }
        return;
    }

    public void onClick(android.view.View p6)
    {
        switch (p6.getId()) {
            case 2131361952:
                if (!com.yunke.helper.f0.a()) {
                } else {
                    if ((this.e == null) && (android.text.TextUtils.isEmpty(this.d.etVerify.getText()))) {
                        com.yunke.helper.util.f.a("请输入消息内容");
                        return;
                    } else {
                        if (com.yunke.common.utils.b0.b("key_wehcat_send_message_remind", 0)) {
                            this.g0(0);
                        } else {
                            com.yunke.common.utils.b0.p("key_wehcat_send_message_remind", 1);
                            new com.yunke.helper.ui.WechatSendMessageRemindDialog(this, new com.yunke.helper.ui.x4(this)).show();
                            return;
                        }
                    }
                }
            case 2131363353:
            case 2131363928:
            case 2131364832:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "起点设置", "群发起点设置").f(new com.yunke.helper.ui.MassSendFriendSettingActivity$7(this)).show();
                return;
            case 2131363354:
            case 2131363967:
            case 2131365376:
                new com.yunke.helper.ui.SelectMassRangePeopleCount(this).e(new com.yunke.helper.ui.MassSendFriendSettingActivity$10(this)).show();
                return;
            case 2131363426:
                com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.MassSendFriendSettingActivity$6(this));
                return;
            case 2131363957:
                this.e = 0;
                this.d0();
                return;
            case 2131365080:
                com.yunke.helper.ui.x4 v0_23 = new StringBuilder();
                v0_23.append("目前共发送");
                v0_23.append((Integer.parseInt(this.d.tvBatch.getText().toString()) * this.b));
                v0_23.append("人");
                new com.yunke.helper.ui.SelectAddCountDialog(this, "设置发送批数", v0_23.toString()).f(new com.yunke.helper.ui.MassSendFriendSettingActivity$9(this)).show();
                return;
            case 2131365124:
                new com.yunke.helper.ui.SelectAddCountDialog(this, "更改每批数量", "更改每批数量设置").f(new com.yunke.helper.ui.MassSendFriendSettingActivity$8(this)).show();
                return;
            case 2131365354:
            case 2131365356:
            case 2131365613:
                com.yunke.helper.ui.x4 v0_19 = this.c.iterator();
                while (v0_19.hasNext()) {
                    int v4;
                    android.widget.LinearLayout v1_12 = ((android.widget.LinearLayout) v0_19.next());
                    if (v1_12 != p6) {
                        v4 = 0;
                    } else {
                        v4 = 1;
                    }
                    v1_12.setSelected(v4);
                }
                com.yunke.helper.ui.x4 v0_4 = this.d;
                if (p6 != v0_4.tvFriendAll) {
                    if (p6 != v0_4.tvFriendLabel) {
                        if (p6 != v0_4.tvNoFriendLabel) {
                        } else {
                            v0_4.settingLabel.setVisibility(0);
                            this.d.textView31.setVisibility(0);
                            this.d.textView32.setVisibility(8);
                            if (!android.text.TextUtils.isEmpty(this.d.textView31.getText().toString())) {
                                this.d.textView33.setVisibility(8);
                                return;
                            } else {
                                this.e0();
                                return;
                            }
                        }
                    } else {
                        v0_4.settingLabel.setVisibility(0);
                        this.d.textView32.setVisibility(0);
                        this.d.textView31.setVisibility(8);
                        if (!android.text.TextUtils.isEmpty(this.d.textView32.getText().toString().trim())) {
                            this.d.textView33.setVisibility(8);
                            return;
                        } else {
                            this.e0();
                            return;
                        }
                    }
                } else {
                    v0_4.settingLabel.setVisibility(8);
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMassSendFriendSettingBinding.inflate(android.view.LayoutInflater.from(this));
        this.d = v0_1;
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
