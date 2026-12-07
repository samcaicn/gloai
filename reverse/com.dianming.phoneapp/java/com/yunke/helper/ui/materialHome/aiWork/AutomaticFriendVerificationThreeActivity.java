package com.yunke.helper.ui.materialHome.aiWork;
public final class AutomaticFriendVerificationThreeActivity extends com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity {
    public static final int $stable = 8;
    public com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding binding;

    static AutomaticFriendVerificationThreeActivity()
    {
        return;
    }

    public AutomaticFriendVerificationThreeActivity()
    {
        return;
    }

    protected com.yunke.common.net.AutoMaticFriendVerificationModel createAutoMaticFriendVerificationModel()
    {
        String v1_0 = "";
        com.yunke.common.net.AutoMaticFriendVerificationModel v0_5 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            v1_0 = v0_5;
        }
        if (!android.text.TextUtils.isEmpty(v1_0)) {
            com.yunke.common.net.AutoMaticFriendVerificationModel v0_3 = new com.google.gson.Gson().fromJson(v1_0, com.yunke.common.net.AutoMaticFriendVerificationModel);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "{\n            Gson().fro…el::class.java)\n        }");
            return ((com.yunke.common.net.AutoMaticFriendVerificationModel) v0_3);
        } else {
            return new com.yunke.common.net.AutoMaticFriendVerificationModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131071, 0);
        }
    }

    protected void executeScript(com.yunke.common.net.AutoMaticFriendVerificationModel p7, java.util.ArrayList p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "downloadedResources");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationThreeActivity$executeScript$1(0), 3, 0);
        return;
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

    protected com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding getBinding()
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

    protected com.yunke.helper.ui.materialHome.aiWork.AutomaticFriendVerificationThreeActivity getCurrentActivity()
    {
        return this;
    }

    protected androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getBinding().rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.rv");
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

    protected com.hjq.bar.TitleBar getTitleBar()
    {
        com.hjq.bar.TitleBar v0_1 = this.getBinding().titleBar;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.titleBar");
        return v0_1;
    }

    protected void handleEmptyContentScript(com.yunke.common.net.AutoMaticFriendVerificationModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        com.yunke.common.util.a.b(this, "请添加需要发送的内容");
        return;
    }

    protected void handleSettingData(com.yunke.common.net.AutoMaticFriendVerificationModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        super.handleSettingData(p2);
        if (!p2.getContents().isEmpty()) {
            this.getBinding().rv.setVisibility(0);
        }
        return;
    }

    protected void initSpecificView()
    {
        this.getBinding().tvStart.setText("发送");
        this.getBinding().tvBtn.setOnClickListener(this);
        this.getBinding().rv.setVisibility(8);
        return;
    }

    public void onClick(android.view.View p3)
    {
        boolean v3_1;
        if (!p3) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(p3.getId());
        }
        int v0_0 = this.getBinding().tvBtn.getId();
        if ((!v3_1) || (v3_1.intValue() != v0_0)) {
            int vtmp7 = this.getBinding().tvStart.getId();
            if ((!v3_1) || (v3_1.intValue() != vtmp7)) {
                int vtmp10 = this.getBinding().clAdd.getId();
                if ((v3_1) && (v3_1.intValue() == vtmp10)) {
                    this.showAddMaterialDialog();
                }
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.getBinding().tvStart.getText(), "发送")) {
                    this.postSettingModel();
                    return;
                } else {
                    com.yunke.util.LogUtils.a.c("发送");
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

    protected void saveLocally()
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0 = this.createAutoMaticFriendVerificationModel();
        if (this.getSettingContentModel() != null) {
            java.util.Map v1_11 = this.getSettingContentModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_11);
            v0.setId(v1_11.getId());
            java.util.Map v1_0 = this.getSettingContentModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            v0.setContents(v1_0.getContents());
            java.util.Map v1_2 = this.getSettingContentModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            v0.setName(v1_2.getName());
            java.util.Map v1_4 = this.getSettingContentModel();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
            if (!v1_4.getVariables().isEmpty()) {
                java.util.Map v1_8 = this.getSettingContentModel();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                v0.setVariables(v1_8.getVariables());
            }
        }
        if (this.isImmediateExecution()) {
            this.runScript(v0);
        }
        this.finish();
        return;
    }

    protected void setAddCountText(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        this.getBinding().tvAddCount.setText(p2);
        return;
    }

    public void setBinding(com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding p2)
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAutomativFriendVerificationThreeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…rificationThreeActivity))");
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
        return 0;
    }

    protected void updateUIEditableState(boolean p2)
    {
        int v2_1;
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.getBinding();
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v0_0.clAdd.setVisibility(v2_1);
        return;
    }
}
