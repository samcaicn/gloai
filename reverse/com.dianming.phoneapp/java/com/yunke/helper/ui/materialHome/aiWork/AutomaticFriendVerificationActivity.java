package com.yunke.helper.ui.materialHome.aiWork;
public final class AutomaticFriendVerificationActivity extends com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity {
    public static final int $stable = 8;
    public com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationBinding binding;

    static AutomaticFriendVerificationActivity()
    {
        return;
    }

    public AutomaticFriendVerificationActivity()
    {
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity.initSpecificView$lambda$1(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity.initSpecificView$lambda$2(p0, p1, p2);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity.initSpecificView$lambda$3(p0, p1, p2);
        return;
    }

    private final void executeActiveVerificationScript(com.yunke.repository.db.table.NotificationMessageModel p5)
    {
        try {
            com.yunke.util.j.a("AutomaticFriendVerificationActivity", "开始执行主动加好友脚本");
            com.yunke.helper.script.CoroutineScriptExecutor.a.d(new com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity$executeActiveVerificationScript$1(p5, 0), "自动验证好友", com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity$executeActiveVerificationScript$2.a);
            return;
        } catch (String v5_1) {
            String v5_2 = v5_1.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("执行主动脚本时发生异常: ");
            v1_2.append(v5_2);
            com.yunke.util.j.c("AutomaticFriendVerificationActivity", v1_2.toString());
            return;
        }
    }

    private static final void initSpecificView$lambda$1(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p1, android.widget.CompoundButton p2, boolean p3)
    {
        int v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v2_1 = p1.getSettingContentModel();
        if (v2_1 == 0) {
            v2_2 = 1;
        } else {
            v2_2 = v2_1.isModify();
        }
        int v3_1;
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = p1.getBinding();
        if ((p3 == 0) || (v2_2 == 0)) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        v0_1.clAdd.setVisibility(v3_1);
        p1.updateRecyclerViewVisibility();
        p1.updateUIEditableState(v2_2);
        return;
    }

    private static final void initSpecificView$lambda$2(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.getBinding().tvPassiveVerification.setSelected(p2);
        p0.showOrHide();
        return;
    }

    private static final void initSpecificView$lambda$3(com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.getBinding().tvActiveVerification.setSelected(p2);
        p0.showOrHide();
        return;
    }

    private final void setRadio(int p8)
    {
        java.util.List v0_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.CheckBox[] {this.getBinding().startRadio, this.getBinding().endRadio}));
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {this.getBinding().tvStartRemark, this.getBinding().tvEndRemark}));
        int v2_2 = v1_3.size();
        int v4 = 0;
        while (v4 < v2_2) {
            int v5;
            if (v4 != p8) {
                v5 = 0;
            } else {
                v5 = 1;
            }
            ((android.widget.CheckBox) v0_3.get(v4)).setChecked(v5);
            ((android.widget.TextView) v1_3.get(v4)).setSelected(v5);
            v4++;
        }
        return;
    }

    private final void showOrHide()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.getBinding().cbActiveVerification.isChecked();
        if (v0_10 != null) {
            boolean v3 = this.isNotificationListenersEnabled();
            StringBuilder v4_1 = new StringBuilder();
            v4_1.append("权限检查: hasNotificationPermission=");
            v4_1.append(v3);
            v4_1.append(", isActiveVerificationEnabled=");
            v4_1.append(v0_10);
            com.yunke.util.j.a("AutomaticFriendVerificationActivity", v4_1.toString());
            if (v3) {
                this.getBinding().clShortcuts.setVisibility(8);
                return;
            } else {
                this.getBinding().clShortcuts.setVisibility(0);
                return;
            }
        } else {
            this.getBinding().clShortcuts.setVisibility(8);
            com.yunke.util.j.a("AutomaticFriendVerificationActivity", "主动验证未开启，隐藏权限提示");
            return;
        }
    }

    protected com.yunke.common.net.AutoMaticFriendVerificationModel createAutoMaticFriendVerificationModel()
    {
        String v0_5 = this.getBinding().etLabel.getText().toString();
        String v1_1 = this.getBinding().etRemark.getText().toString();
        java.util.Map v2_1 = this.getMNewsAdapter().getData();
        java.util.ArrayList v11_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_1, 10));
        java.util.Map v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            v11_1.add(this.convertMaterialMsgsEntityToContentModel(((com.yunke.common.net.entity.MaterialMsgsEntity) v2_2.next())));
        }
        java.util.Map v2_3 = kotlin.collections.MapsKt.emptyMap();
        com.yunke.common.net.AutoMaticFriendVerificationModel v3_5 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (v3_5 != null) {
            com.yunke.common.net.AutoMaticFriendVerificationModel v3_7 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v3_5, com.yunke.common.net.AutoMaticFriendVerificationModel));
            if (v3_7 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "fromJson(it, AutoMaticFr…icationModel::class.java)");
                v2_3 = v3_7.getVariables();
            }
        }
        String v17;
        java.util.Map v18 = v2_3;
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            v17 = v0_5;
        } else {
            v17 = "";
        }
        String v16;
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            v16 = v1_1;
        } else {
            v16 = "";
        }
        boolean v14 = this.getBinding().startRadio.isChecked();
        boolean v15 = this.getBinding().switchAd.isChecked();
        boolean v12 = this.getBinding().cbPassiveVerification.isChecked();
        boolean v13 = this.getBinding().cbActiveVerification.isChecked();
        String v9 = com.yunke.common.utils.e.g();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "getCurrentDateFormatted()");
        return new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, v9, 0, v11_1, v12, v13, v14, v15, v16, v17, v18, 0, 0, 98399, 0);
    }

    protected com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener createNewsGroupDeleteDialogListener(int p2)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity$createNewsGroupDeleteDialogListener$1(this, p2);
    }

    protected void executeScript(com.yunke.common.net.AutoMaticFriendVerificationModel p10, java.util.ArrayList p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "downloadedResources");
        com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager.a.n(p10, this, "AutomaticFriendVerificationActivity", new com.yunke.helper.ui.materialHome.aiWork.utils.FriendVerificationTaskManager$ExecutionMode(0, 1, 1, 0, 8, 0), p11);
        return;
    }

    protected android.view.View getActiveVerificationCheckBox()
    {
        android.widget.CheckBox v0_1 = this.getBinding().cbActiveVerification;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.cbActiveVerification");
        return v0_1;
    }

    protected android.view.View getAddButton()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.getBinding().clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.clAdd");
        return v0_1;
    }

    protected android.view.View getAddCountText()
    {
        android.widget.TextView v0_1 = this.getBinding().tvAddCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.tvAddCount");
        return v0_1;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding getBinding()
    {
        return this.getBinding();
    }

    protected com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationBinding getBinding()
    {
        int v0_0 = this.binding;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            return 0;
        } else {
            return v0_0;
        }
    }

    public bridge synthetic android.app.Activity getCurrentActivity()
    {
        return this.getCurrentActivity();
    }

    protected com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity getCurrentActivity()
    {
        return this;
    }

    protected android.view.View getNotificationOpenButton()
    {
        android.widget.TextView v0_1 = this.getBinding().tvAddKj;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.tvAddKj");
        return v0_1;
    }

    protected android.view.View getPassiveVerificationCheckBox()
    {
        android.widget.CheckBox v0_1 = this.getBinding().cbPassiveVerification;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.cbPassiveVerification");
        return v0_1;
    }

    protected androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getBinding().rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.rv");
        return v0_1;
    }

    protected android.view.View getSendWorkBaseAll()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.getBinding().clSendWorkBaseAll;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.clSendWorkBaseAll");
        return v0_1;
    }

    protected android.view.View getSendWorkContent()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.getBinding().clSendWorkContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.clSendWorkContent");
        return v0_1;
    }

    protected android.view.View getShortcutsLayout()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.getBinding().clShortcuts;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.clShortcuts");
        return v0_1;
    }

    protected android.view.View getStartButton()
    {
        android.widget.TextView v0_1 = this.getBinding().tvStart;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.tvStart");
        return v0_1;
    }

    protected String getStartButtonText()
    {
        return this.getBinding().tvStart.getText().toString();
    }

    protected android.view.View getSwitchAd()
    {
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.getBinding().switchAd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.switchAd");
        return v0_1;
    }

    protected android.view.View getSwitchSendWorkAd()
    {
        com.kyleduo.switchbutton.SwitchButton v0_1 = this.getBinding().switchSendWorkAd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.switchSendWorkAd");
        return v0_1;
    }

    protected com.hjq.bar.TitleBar getTitleBar()
    {
        com.hjq.bar.TitleBar v0_1 = this.getBinding().titleBar;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.titleBar");
        return v0_1;
    }

    protected void initSpecificView()
    {
        com.hjq.bar.TitleBar v0_0 = this.getIntent();
        if (v0_0 != null) {
            if (v0_0.getIntExtra("type", 0) != 1) {
                this.getBinding().titleBar.Y("自动打招呼设置");
            } else {
                this.getBinding().tvStart.setText("立即执行");
                this.getBinding().titleBar.Y("自动打招呼");
            }
        }
        this.setRadio(1);
        this.getBinding().clStartRemark.setOnClickListener(this);
        this.getBinding().clEndRemark.setOnClickListener(this);
        this.getBinding().slVip.setOnClickListener(this);
        this.getBinding().tvBtn.setOnClickListener(this);
        this.getBinding().clPassiveVerification.setOnClickListener(this);
        this.getBinding().clActiveVerification.setOnClickListener(this);
        this.getBinding().clSendWorkContent.setOnClickListener(this);
        this.getBinding().slVip.setVisibility(8);
        this.getBinding().rv.setVisibility(8);
        this.getBinding().switchAd.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.f5(this));
        this.getBinding().cbPassiveVerification.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.g5(this));
        this.getBinding().cbActiveVerification.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.h5(this));
        this.getBinding().tvPassiveVerification.setSelected(this.getBinding().cbPassiveVerification.isChecked());
        this.getBinding().tvActiveVerification.setSelected(this.getBinding().cbActiveVerification.isChecked());
        this.showOrHide();
        return;
    }

    protected void loadCachedData()
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0_5 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.yunke.common.net.AutoMaticFriendVerificationModel v0_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v0_5, com.yunke.common.net.AutoMaticFriendVerificationModel));
            if (v0_2 != null) {
                this.loadSpecificCachedData(v0_2);
                return;
            } else {
                return;
            }
        } else {
            this.getBinding().etRemark.setText(com.yunke.common.utils.e.g());
            return;
        }
    }

    protected void loadSpecificCachedData(com.yunke.common.net.AutoMaticFriendVerificationModel p4)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        this.getBinding().etLabel.setText(p4.getLabel());
        if (android.text.TextUtils.isEmpty(p4.getRemarks())) {
            v0_2 = "";
        } else {
            v0_2 = p4.getRemarks();
        }
        this.getBinding().etRemark.setText(v0_2);
        this.getBinding().switchAd.setChecked(p4.isAutoSend());
        boolean v1_3 = 1;
        this.setRadio((p4.isRemarksStart() ^ 1));
        this.getBinding().cbPassiveVerification.setChecked(p4.isPassiveVerification());
        this.getBinding().cbActiveVerification.setChecked(p4.isActiveVerification());
        this.getBinding().tvPassiveVerification.setSelected(p4.isPassiveVerification());
        this.getBinding().tvActiveVerification.setSelected(p4.isActiveVerification());
        androidx.constraintlayout.widget.ConstraintLayout v0_17 = this.getSettingContentModel();
        if (v0_17 != null) {
            v1_3 = v0_17.isModify();
        }
        if ((!p4.isAutoSend()) || (!v1_3)) {
            int v4_2 = 8;
        } else {
            v4_2 = 0;
        }
        this.getBinding().clAdd.setVisibility(v4_2);
        this.updateRecyclerViewVisibility();
        this.showOrHide();
        return;
    }

    public void onClick(android.view.View p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(p4.getId());
        }
        int vtmp4 = this.getBinding().tvBtn.getId();
        if ((v4_1 == 0) || (v4_1.intValue() != vtmp4)) {
            int v0_24 = this.getBinding().tvStart.getId();
            if ((v4_1 == 0) || (v4_1.intValue() != v0_24)) {
                int vtmp10 = this.getBinding().clStartRemark.getId();
                if ((v4_1 == 0) || (v4_1.intValue() != vtmp10)) {
                    int vtmp17 = this.getBinding().clEndRemark.getId();
                    if ((v4_1 == 0) || (v4_1.intValue() != vtmp17)) {
                        int v0_35 = this.getBinding().clPassiveVerification.getId();
                        if ((v4_1 == 0) || (v4_1.intValue() != v0_35)) {
                            int v0_3 = this.getBinding().clActiveVerification.getId();
                            if ((v4_1 == 0) || (v4_1.intValue() != v0_3)) {
                                int vtmp32 = this.getBinding().slVip.getId();
                                if ((v4_1 == 0) || (v4_1.intValue() != vtmp32)) {
                                    int vtmp41 = this.getBinding().clAdd.getId();
                                    if ((v4_1 == 0) || (v4_1.intValue() != vtmp41)) {
                                        int vtmp46 = this.getBinding().clSendWorkContent.getId();
                                        if ((v4_1 != 0) && (v4_1.intValue() == vtmp46)) {
                                            this.startBusinessCardSettingActivity();
                                        }
                                    } else {
                                        this.showAddMaterialDialog();
                                        return;
                                    }
                                } else {
                                    int v4_7 = new android.content.Intent();
                                    v4_7.putExtra("type", "2");
                                    v4_7.setClass(this, com.yunke.helper.ui.web.PayVipWebView);
                                    this.startActivity(v4_7);
                                    return;
                                }
                            } else {
                                this.getBinding().cbActiveVerification.setChecked((this.getBinding().cbActiveVerification.isChecked() ^ 1));
                                this.getBinding().tvActiveVerification.setSelected(this.getBinding().cbActiveVerification.isChecked());
                                this.showOrHide();
                                return;
                            }
                        } else {
                            this.getBinding().cbPassiveVerification.setChecked((this.getBinding().cbPassiveVerification.isChecked() ^ 1));
                            this.getBinding().tvPassiveVerification.setSelected(this.getBinding().cbPassiveVerification.isChecked());
                            this.showOrHide();
                            return;
                        }
                    } else {
                        this.setRadio(1);
                        return;
                    }
                } else {
                    this.setRadio(0);
                    return;
                }
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.getBinding().tvStart.getText(), "立即执行")) {
                    this.postSettingModel();
                    return;
                } else {
                    com.yunke.util.LogUtils.a.c("立即执行");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 1)) {
                        this.postSettingModel();
                        return;
                    }
                }
            }
            return;
        } else {
            this.postSettingModel();
            return;
        }
    }

    protected void onPause()
    {
        super.onPause();
        this.getBinding().etLabel.clearFocus();
        this.getBinding().etRemark.clearFocus();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.showOrHide();
        return;
    }

    protected void postSettingModel()
    {
        if ((this.getBinding().cbPassiveVerification.isChecked()) || (this.getBinding().cbActiveVerification.isChecked())) {
            int v1 = 1;
            if ((!this.getBinding().switchAd.isChecked()) || ((this.getMNewsAdapter().getData() != null) && (this.getMNewsAdapter().getData().size() >= 1))) {
                int v0_11 = this.getSettingContentModel();
                if (v0_11 != 0) {
                    int v2_3;
                    if (this.getUpdatedWecoms() == null) {
                        v2_3 = 0;
                    } else {
                        int v2_1 = this.getUpdatedWecoms();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                        if (this.isWecomsListEqual(v2_1, v0_11.getWecoms())) {
                        } else {
                            v2_3 = 1;
                        }
                    }
                    if (this.getCurrentSendCardToWecomState() == v0_11.getSendCardToWecom()) {
                        v1 = 0;
                    }
                    if ((v2_3 != 0) || (v1 != 0)) {
                        super.postSettingModel();
                        return;
                    }
                }
                if (this.getBinding().switchAd.isChecked()) {
                    super.postSettingModel();
                    return;
                } else {
                    this.saveLocally();
                    return;
                }
            } else {
                com.yunke.helper.util.f.a("请添加消息内容");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("请至少选择一种验证方式");
            return;
        }
    }

    protected void setAddCountText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.getBinding().tvAddCount.setText(p2);
        return;
    }

    public void setBinding(com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationBinding p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.binding = p2;
        return;
    }

    protected int setContentId()
    {
        int v0_6 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "window.decorView");
        v0_6.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…endVerificationActivity))");
        this.setBinding(v0_2);
        this.setRootView(this.getBinding().getRoot());
        return 0;
    }

    protected void setStartButtonText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.getBinding().tvStart.setText(p2);
        return;
    }

    protected boolean supportsFileSelection()
    {
        return 1;
    }

    protected void updateRecyclerViewVisibility()
    {
        String v0_1;
        String v0_5 = this.getMNewsAdapter().getData().isEmpty();
        String v1_2 = (v0_5 ^ 1);
        boolean v2_0 = this.getBinding().switchAd.isChecked();
        StringBuilder v3_0 = this.getRecyclerView();
        if ((v0_5 != null) || (!v2_0)) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        v3_0.setVisibility(v0_1);
        String v0_3 = com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationActivity.getSimpleName();
        StringBuilder v3_2 = new StringBuilder();
        v3_2.append("更新RecyclerView显示状态: hasData=");
        v3_2.append(v1_2);
        v3_2.append(", isAutoSendEnabled=");
        v3_2.append(v2_0);
        com.yunke.util.j.a(v0_3, v3_2.toString());
        return;
    }

    protected void updateUIEditableState(boolean p3)
    {
        if ((p3 == null) || (!this.getBinding().switchAd.isChecked())) {
            String v1_0 = 8;
        } else {
            v1_0 = 0;
        }
        this.getBinding().clAdd.setVisibility(v1_0);
        String v0_2 = new StringBuilder();
        v0_2.append("更新UI编辑状态: isModify=");
        v0_2.append(p3);
        com.yunke.util.j.a("AutomaticFriendVerificationActivity", v0_2.toString());
        return;
    }
}
