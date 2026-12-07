package com.yunke.helper.ui.materialHome.aiWork;
public abstract class BaseAutomaticFriendVerificationActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int $stable = 8;
    private final int REQUEST_CODE_BUSINESS_CARD;
    private final int REQUEST_CODE_PICK_FILE;
    private final int REQUEST_IMAGE;
    protected com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter mNewsAdapter;
    private com.yunke.common.net.AutoMaticFriendVerificationModel settingContentModel;
    private java.util.List updatedWecoms;
    private final kotlin.Lazy viewModel$delegate;
    private int vipType;

    static BaseAutomaticFriendVerificationActivity()
    {
        return;
    }

    public BaseAutomaticFriendVerificationActivity()
    {
        this.viewModel$delegate = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$special$$inlined$viewModels$default$3(0, this));
        this.REQUEST_IMAGE = 1;
        this.REQUEST_CODE_PICK_FILE = 2;
        this.REQUEST_CODE_BUSINESS_CARD = 3;
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.initSendWorkAdSwitch$lambda$5(p0, p1, p2);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.initCommonView$lambda$0(p0, p1);
        return;
    }

    public static synthetic void addAdapter$default(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if (p6 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addAdapter");
        } else {
            if ((p5 & 8) != 0) {
                p4 = "";
            }
            p0.addAdapter(p1, p2, p3, p4);
            return;
        }
    }

    public static synthetic void executeScript$default(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, com.yunke.common.net.AutoMaticFriendVerificationModel p1, java.util.ArrayList p2, int p3, Object p4)
    {
        if (p4 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeScript");
        } else {
            if ((p3 & 2) != 0) {
                p2 = new java.util.ArrayList();
            }
            p0.executeScript(p1, p2);
            return;
        }
    }

    private static final void initCommonView$lambda$0(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.gotoNotificationAccessSetting();
        return;
    }

    private static final void initSendWorkAdSwitch$lambda$5(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.handleSendWorkAdSwitchChange(p2);
        return;
    }

    protected final void addAdapter(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "type");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "length");
        com.yunke.common.net.entity.MaterialMsgsEntity v0_5 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_5.setType(p2);
        v0_5.setContent(p3);
        v0_5.setDesc(p4);
        v0_5.setFileName(p4);
        v0_5.setLocalFilePath(p3);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "5")) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(p2, "6")) {
                v0_5.setDesc(p5);
            }
        } else {
            v0_5.setDesc(p4);
        }
        String v3_5 = new StringBuilder();
        v3_5.append("添加的entity：");
        v3_5.append(v0_5);
        com.yunke.util.LogUtils.a.c(v3_5.toString());
        this.getMNewsAdapter().addData(v0_5);
        this.getMNewsAdapter().notifyDataSetChanged();
        this.updateAddCountText();
        this.updateRecyclerViewVisibility();
        return;
    }

    protected final void addMaterialResult(java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "result");
        if (!p9.isEmpty()) {
            String v0_3;
            String v9_3 = ((com.luck.picture.lib.entity.LocalMedia) p9.get(0));
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v1_2 = com.yunke.util.LogUtils.a;
            String v2_0 = v9_3.getFileName();
            String v3_1 = new StringBuilder();
            v3_1.append("fileLocalMedia: ");
            v3_1.append(v2_0);
            v1_2.c(v3_1.toString());
            String v2_2 = v9_3.getMimeType();
            String v3_3 = new StringBuilder();
            v3_3.append("fileLocalMedia.mimeType: ");
            v3_3.append(v2_2);
            v1_2.c(v3_3.toString());
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v1_0 = v9_3.getMimeType();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            if (!kotlin.text.StringsKt.startsWith$default(v1_0, "video", 0, 2, 0)) {
                v0_3 = "2";
            } else {
                v0_3 = "3";
            }
            String v2_5 = v0_3;
            String v3_5 = v9_3.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "fileLocalMedia.realPath");
            String v4_3 = v9_3.getFileName();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "fileLocalMedia.fileName");
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.addAdapter$default(this, v2_5, v3_5, v4_3, 0, 8, 0);
        }
        return;
    }

    public final void addVoiceItem(String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "length");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "fileName");
        this.addAdapter("6", p2, p4, p3);
        return;
    }

    protected void controlSendWorkBaseAllVisibility()
    {
        String v0_0 = this.getSendWorkBaseAll();
        if (v0_0 != null) {
            String v2_3;
            String v1_2 = com.yunke.helper.utils.FunctionConfigHelper.a;
            if (!v1_2.m()) {
                v2_3 = 8;
            } else {
                v2_3 = 0;
            }
            String v1_1;
            v0_0.setVisibility(v2_3);
            String v0_2 = this.getClass().getSimpleName();
            String v2_0 = v1_2.m();
            if (!v1_2.m()) {
                v1_1 = "GONE";
            } else {
                v1_1 = "VISIBLE";
            }
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("企业微信推送区域显示状态: isShowYL=");
            v3_1.append(v2_0);
            v3_1.append(", visibility=");
            v3_1.append(v1_1);
            com.yunke.util.j.a(v0_2, v3_1.toString());
        }
        return;
    }

    protected final com.yunke.common.net.entity.MaterialMsgsEntity convertContentModelToMaterialMsgsEntity(com.yunke.common.net.entity.ContentModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "contentModel");
        com.yunke.common.net.entity.MaterialMsgsEntity v0_2 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_2.setType(p3.getType());
        v0_2.setContent(p3.getContent());
        v0_2.setDesc(p3.getDesc());
        v0_2.setFileName(p3.getDesc());
        return v0_2;
    }

    protected final com.yunke.common.net.entity.ContentModel convertMaterialMsgsEntityToContentModel(com.yunke.common.net.entity.MaterialMsgsEntity p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "materialMsgsEntity");
        com.yunke.common.net.entity.ContentModel v1_1 = new com.yunke.common.net.entity.ContentModel(0, 0, 0, 0, 15, 0);
        String v0_1 = p9.getType();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "materialMsgsEntity.type");
        v1_1.setType(v0_1);
        String v0_2 = p9.getContent();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "materialMsgsEntity.content");
        v1_1.setContent(v0_2);
        String v0_3 = p9.getDesc();
        if (v0_3 == null) {
            v0_3 = p9.getFileName();
        }
        if (v0_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "materialMsgsEntity.desc …MsgsEntity.fileName ?: \"\"");
        } else {
            v0_3 = "";
        }
        v1_1.setDesc(v0_3);
        return v1_1;
    }

    protected abstract com.yunke.common.net.AutoMaticFriendVerificationModel createAutoMaticFriendVerificationModel();

    protected com.yunke.helper.dialog.NewsGroupDeleteDialog$OnClickListener createNewsGroupDeleteDialogListener(int p2)
    {
        return new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$createNewsGroupDeleteDialogListener$1(this, p2);
    }

    protected abstract void executeScript(com.yunke.common.net.AutoMaticFriendVerificationModel p0, java.util.ArrayList p1);

    protected android.view.View getActiveVerificationCheckBox()
    {
        return 0;
    }

    protected abstract android.view.View getAddButton();

    protected abstract android.view.View getAddCountText();

    protected abstract androidx.viewbinding.ViewBinding getBinding();

    protected abstract android.app.Activity getCurrentActivity();

    protected int getCurrentSendCardToWecomState()
    {
        int v0_0 = this.getSwitchSendWorkAd();
        if ((!(v0_0 instanceof com.kyleduo.switchbutton.SwitchButton)) || (!((com.kyleduo.switchbutton.SwitchButton) v0_0).isChecked())) {
            return 0;
        } else {
            return 1;
        }
    }

    protected final java.util.ArrayList getDownloadModel(com.yunke.common.net.AutoMaticFriendVerificationModel p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "model");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        StringBuilder v1_6 = p13.getContents();
        if ((v1_6 != null) && (!v1_6.isEmpty())) {
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("----");
            v1_2.append(p13);
            v1_2.append("--");
            com.yunke.util.j.c("AutoTaskQueueService", v1_2.toString());
            try {
                StringBuilder v1_5 = p13.getContents().iterator();
            } catch (Exception) {
                String v13_3 = p13.getContents();
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append("----");
                v1_1.append(v13_3);
                v1_1.append("--");
                com.yunke.util.j.c("AutoTaskQueueService", v1_1.toString());
                return v0_2;
            }
            while (v1_5.hasNext()) {
                String v5_3 = ((com.yunke.common.net.entity.ContentModel) v1_5.next());
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "4")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "6")))))) {
                    String v6_10 = "image";
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "3")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "4")) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "5")) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_3.getType(), "6")) {
                                    boolean v7_5;
                                    if (!android.text.TextUtils.isEmpty(v5_3.getDesc())) {
                                        v7_5 = v5_3.getDesc();
                                    } else {
                                        v7_5 = com.yunke.helper.utils.DateTimeFormatterUtil.a.b(v5_3.getContent());
                                    }
                                    v0_2.add(new com.yunke.common.net.entity.DownloadModel(v5_3.getContent(), v6_10, v7_5, "money_material"));
                                } else {
                                    v6_10 = "voice";
                                }
                            } else {
                            }
                        }
                        v6_10 = "file";
                    } else {
                        v6_10 = "video";
                    }
                }
            }
            return v0_2;
        } else {
            return 0;
        }
    }

    protected final com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter getMNewsAdapter()
    {
        int v0_0 = this.mNewsAdapter;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected android.view.View getNotificationOpenButton()
    {
        return 0;
    }

    protected android.view.View getPassiveVerificationCheckBox()
    {
        return 0;
    }

    protected final int getREQUEST_CODE_BUSINESS_CARD()
    {
        return this.REQUEST_CODE_BUSINESS_CARD;
    }

    protected final int getREQUEST_CODE_PICK_FILE()
    {
        return this.REQUEST_CODE_PICK_FILE;
    }

    protected final int getREQUEST_IMAGE()
    {
        return this.REQUEST_IMAGE;
    }

    protected abstract androidx.recyclerview.widget.RecyclerView getRecyclerView();

    protected android.view.View getSendWorkBaseAll()
    {
        return 0;
    }

    protected android.view.View getSendWorkContent()
    {
        return 0;
    }

    protected final com.yunke.common.net.AutoMaticFriendVerificationModel getSettingContentModel()
    {
        return this.settingContentModel;
    }

    protected android.view.View getShortcutsLayout()
    {
        return 0;
    }

    protected abstract android.view.View getStartButton();

    protected abstract String getStartButtonText();

    protected android.view.View getSwitchAd()
    {
        return 0;
    }

    protected android.view.View getSwitchSendWorkAd()
    {
        return 0;
    }

    protected abstract com.hjq.bar.TitleBar getTitleBar();

    protected final java.util.List getUpdatedWecoms()
    {
        return this.updatedWecoms;
    }

    protected final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel getViewModel()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel) this.viewModel$delegate.getValue());
    }

    protected final int getVipType()
    {
        return this.vipType;
    }

    protected final boolean gotoNotificationAccessSetting()
    {
        android.content.Intent v2_1 = new android.content.Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        v2_1.addFlags(268435456);
        this.startActivity(v2_1);
        return 1;
    }

    protected void handleAddXcx()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
        v0_1.putExtra("title", "新建小程序");
        v0_1.putExtra("hint", "请输入小程序的分享链接");
        com.demon.core.DeMonActivityResult v1_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_1 != null) {
            v1_1.c(v0_1, 0, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$handleAddXcx$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    protected void handleBackClick()
    {
        if (!this.isImmediateExecution()) {
            this.showBackDialog();
            return;
        } else {
            this.finish();
            return;
        }
    }

    protected void handleEmptyContentScript(com.yunke.common.net.AutoMaticFriendVerificationModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.executeScript$default(this, p3, 0, 2, 0);
        return;
    }

    protected void handleFileSelection(android.net.Uri p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "uri");
        com.yunke.helper.utils.TaskPushFileUtils v0_3 = this.getContentResolver().getType(p11);
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v1_1 = com.yunke.util.LogUtils.a;
        java.io.File v2_4 = new StringBuilder();
        v2_4.append("---mimeType--");
        v2_4.append(v0_3);
        v1_1.c(v2_4.toString());
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            java.io.File v2_2 = com.blankj.utilcode.util.s1.g(p11);
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v3_0 = v0_3;
            com.yunke.helper.utils.TaskPushFileUtils v0_1 = com.yunke.helper.utils.TaskPushFileUtils.a;
            String v11_1 = v0_1.e(this, p11);
            if (v11_1 == null) {
                String v11_2 = v2_2.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "file.name");
                if (v3_0 == null) {
                    v3_0 = "";
                }
                v11_1 = v0_1.d(v11_2, v3_0);
            }
            com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v3_1 = v11_1;
            String v11_4 = new StringBuilder();
            v11_4.append("fileNameFromUri: ");
            v11_4.append(v3_1);
            v1_1.c(v11_4.toString());
            String v11_6 = v2_2.getAbsolutePath();
            String v4_3 = new StringBuilder();
            v4_3.append("Selected file: ");
            v4_3.append(v11_6);
            v1_1.c(v4_3.toString());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "file");
            if (v0_1.g(this, v2_2, v3_1, 52428800)) {
                String v5_1 = v2_2.getAbsolutePath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "file.absolutePath");
                com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.addAdapter$default(this, "5", v5_1, v3_1, 0, 8, 0);
            }
            return;
        } else {
            com.yunke.common.util.a.b(this, "无法识别文件，请重新获取");
            return;
        }
    }

    protected void handleItemClick(android.view.View p6, int p7)
    {
        boolean v0_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        boolean v0_3 = this.settingContentModel;
        if (!v0_3) {
            v0_5 = 1;
        } else {
            v0_5 = v0_3.isModify();
        }
        if (v0_5) {
            new com.lxj.xpopup.XPopup$Builder(this).F(p6).S(Boolean.FALSE).n0(5).i0(((int) (((double) this.getResources().getDisplayMetrics().widthPixels) * 4606732058837280358))).V(0).r(new com.yunke.helper.dialog.NewsGroupDeleteDialog(this, kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) this.getMNewsAdapter().getItem(p7)).getType(), "1")).j0(this.createNewsGroupDeleteDialogListener(p7))).P();
            return;
        } else {
            com.yunke.common.util.a.b(this, "当前模板不可编辑");
            return;
        }
    }

    protected void handleItemEdit(int p5)
    {
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$handleItemEdit$$inlined$forActivityResult$default$1 v0_6 = ((com.yunke.common.net.entity.MaterialMsgsEntity) this.getMNewsAdapter().getItem(p5));
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_6.getType(), "1")) {
            com.yunke.common.util.a.b(this, "只有文本消息支持编辑");
            return;
        } else {
            android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
            v1_1.putExtra("title", "编辑文本消息");
            v1_1.putExtra("message", v0_6.getContent());
            v1_1.putExtra("editPosition", p5);
            String v5_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
            if (v5_2 != null) {
                v5_2.c(v1_1, 0, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$handleItemEdit$$inlined$forActivityResult$default$1(this));
                return;
            } else {
                return;
            }
        }
    }

    protected void handleSendWorkAdSwitchChange(boolean p4)
    {
        String v0_0 = this.getSendWorkContent();
        if (v0_0 != null) {
            int v1_2;
            if (p4 == null) {
                v1_2 = 8;
            } else {
                v1_2 = 0;
            }
            v0_0.setVisibility(v1_2);
        }
        String v0_1 = this.getClass().getSimpleName();
        int v1_1 = new StringBuilder();
        v1_1.append("企业微信推送开关状态: ");
        v1_1.append(p4);
        com.yunke.util.j.a(v0_1, v1_1.toString());
        return;
    }

    protected void handleSettingData(com.yunke.common.net.AutoMaticFriendVerificationModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "model");
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_8 = this.getClass().getSimpleName();
        java.util.ArrayList v1_4 = com.yunke.util.GsonUtils.a.d(p5);
        com.yunke.common.net.entity.MaterialMsgsEntity v2_0 = new StringBuilder();
        v2_0.append("getSettingLiveData==");
        v2_0.append(v1_4);
        com.yunke.util.j.a(v0_8, v2_0.toString());
        this.settingContentModel = p5;
        if (!p5.getContents().isEmpty()) {
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = p5.getContents();
            java.util.ArrayList v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_5 = v0_3.iterator();
            while (v0_5.hasNext()) {
                v1_2.add(this.convertContentModelToMaterialMsgsEntity(((com.yunke.common.net.entity.ContentModel) v0_5.next())));
            }
            this.getMNewsAdapter().addData(v1_2);
        }
        this.updateAddCountText();
        this.updateUIEditableState(p5.isModify());
        this.updateSendWorkAdSwitchState(p5.getSendCardToWecom());
        this.updateRecyclerViewVisibility();
        return;
    }

    protected void handleUpdateSuccess(com.yunke.common.net.AutoMaticFriendVerificationModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "model");
        if (this.isImmediateExecution()) {
            Thread.sleep(500);
            this.runScript(p3);
        }
        this.finish();
        return;
    }

    protected void initCommonView()
    {
        this.getTitleBar().D(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$initCommonView$1(this));
        this.getStartButton().setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_4 = this.getAddButton();
        if (v0_4 != null) {
            v0_4.setOnClickListener(this);
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutomaticFriendVerificationViewModel v0_1 = this.getNotificationOpenButton();
        if (v0_1 != null) {
            v0_1.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.l5(this));
        }
        this.controlSendWorkBaseAllVisibility();
        this.initSendWorkAdSwitch();
        this.getViewModel().getFineTuneWelcomeSetting();
        return;
    }

    protected void initLiveData()
    {
        this.getViewModel().getVipInfo().observe(this, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$initLiveData$1(this)));
        this.getViewModel().getUpdateLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$initLiveData$2(this)));
        this.getViewModel().getGetSettingLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$initLiveData$3(this)));
        return;
    }

    protected final void initRv()
    {
        this.setMNewsAdapter(new com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$initRv$1(this)));
        this.getRecyclerView().setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        this.getRecyclerView().setAdapter(this.getMNewsAdapter());
        return;
    }

    protected void initSendWorkAdSwitch()
    {
        com.kyleduo.switchbutton.SwitchButton v0_0 = this.getSwitchSendWorkAd();
        if ((v0_0 instanceof com.kyleduo.switchbutton.SwitchButton)) {
            ((com.kyleduo.switchbutton.SwitchButton) v0_0).setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.m5(this));
        }
        return;
    }

    protected abstract void initSpecificView();

    protected void initView()
    {
        this.initSpecificView();
        this.initCommonView();
        this.initRv();
        this.initLiveData();
        this.loadCachedData();
        return;
    }

    protected final boolean isContentListEqual(java.util.List p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "list1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "list2");
        if (p8.size() == p9.size()) {
            int v0_1 = p8.size();
            int v1_0 = 0;
            while (v1_0 < v0_1) {
                boolean v3_1 = ((com.yunke.common.net.entity.ContentModel) p8.get(v1_0));
                String v4_1 = ((com.yunke.common.net.entity.ContentModel) p9.get(v1_0));
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getType(), v4_1.getType())) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getContent(), v4_1.getContent()))) {
                    v1_0++;
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    protected boolean isImmediateExecution()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.getStartButtonText(), "立即执行")) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.getStartButtonText(), "发送"))) {
            return 0;
        } else {
            return 1;
        }
    }

    protected final boolean isNotificationListenersEnabled()
    {
        String v1_9 = this.getPackageName();
        String v1_10;
        int v3_5;
        int v3_9 = android.provider.Settings$Secure.getString(this.getContentResolver(), "enabled_notification_listeners");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "getString(\n             …_listeners\"\n            )");
        StringBuilder v4_3 = new StringBuilder();
        v4_3.append("enabled_notification_listeners: ");
        v4_3.append(v3_9);
        com.yunke.util.j.a("通知权限检查", v4_3.toString());
        if (android.text.TextUtils.isEmpty(v3_9)) {
            v1_10 = 0;
            v3_5 = 0;
        } else {
            StringBuilder v4_9 = new String[0];
            int v3_4 = ((String[]) new kotlin.text.Regex(":").split(v3_9, 0).toArray(v4_9));
            StringBuilder v4_10 = v3_4.length;
            String v5_3 = 0;
            while (v5_3 < v4_10) {
                String v6_1 = android.content.ComponentName.unflattenFromString(v3_4[v5_3]);
                if ((v6_1 == null) || (!android.text.TextUtils.equals(v1_9, v6_1.getPackageName()))) {
                    v5_3++;
                } else {
                    v1_10 = v6_1.getClassName();
                    int v3_6 = v6_1.getClassName();
                    StringBuilder v4_12 = new StringBuilder();
                    v4_12.append("找到已授权的服务: ");
                    v4_12.append(v3_6);
                    com.yunke.util.j.a("通知权限检查", v4_12.toString());
                    v3_5 = 1;
                }
            }
        }
        if (v3_5 != 0) {
            try {
                StringBuilder v4_15 = com.yunke.helper.service.NotificationService.Companion.a();
                String v5_6 = new StringBuilder();
                v5_6.append("服务连接状态: ");
                v5_6.append(v4_15);
                com.yunke.util.j.a("通知权限检查", v5_6.toString());
            } catch (StringBuilder v4_16) {
                StringBuilder v4_17 = v4_16.getMessage();
                String v5_9 = new StringBuilder();
                v5_9.append("检查服务连接状态失败: ");
                v5_9.append(v4_17);
                com.yunke.util.j.a("通知权限检查", v5_9.toString());
            }
            if (v4_15 != null) {
                if ((v1_10 != null) && (v1_10.length() != 0)) {
                    try {
                        StringBuilder v4_22 = com.yunke.helper.t0.a(this, v1_10);
                        String v5_11 = new StringBuilder();
                        v5_11.append("服务运行状态: ");
                        v5_11.append(v4_22);
                        v5_11.append(" (className: ");
                        v5_11.append(v1_10);
                        v5_11.append(")");
                        com.yunke.util.j.a("通知权限检查", v5_11.toString());
                    } catch (String v1_1) {
                        String v1_2 = v1_1.getMessage();
                        StringBuilder v4_1 = new StringBuilder();
                        v4_1.append("检查服务运行状态失败: ");
                        v4_1.append(v1_2);
                        com.yunke.util.j.a("通知权限检查", v4_1.toString());
                    }
                    if (v4_22 == null) {
                        com.yunke.util.j.a("通知权限检查", "权限已授予但服务未运行，可能需要重启应用或重新授权");
                    }
                }
                return v3_5;
            } else {
                com.yunke.util.j.a("通知权限检查", "权限已授予但服务未连接，可能需要重启服务");
            }
        } else {
            com.yunke.util.j.a("通知权限检查", "权限未授予");
            return 0;
        }
    }

    protected final boolean isWecomsListEqual(java.util.List p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "list1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "list2");
        if (p8.size() == p9.size()) {
            int v0_1 = p8.size();
            int v1_0 = 0;
            while (v1_0 < v0_1) {
                boolean v3_1 = ((com.yunke.common.net.WecomModel) p8.get(v1_0));
                String v4_1 = ((com.yunke.common.net.WecomModel) p9.get(v1_0));
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getNickname(), v4_1.getNickname())) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_1.getCompanyName(), v4_1.getCompanyName()))) {
                    v1_0++;
                } else {
                    return 0;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    protected void loadCachedData()
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0_3 = com.yunke.common.utils.b0.h("key_auto_friend_verification_setting_new", "");
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            com.yunke.common.net.AutoMaticFriendVerificationModel v0_2 = ((com.yunke.common.net.AutoMaticFriendVerificationModel) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.AutoMaticFriendVerificationModel));
            if (v0_2 != null) {
                this.loadSpecificCachedData(v0_2);
                return;
            }
        }
        return;
    }

    protected void loadSpecificCachedData(com.yunke.common.net.AutoMaticFriendVerificationModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        return;
    }

    protected void onActivityResult(int p9, int p10, android.content.Intent p11)
    {
        super.onActivityResult(p9, p10, p11);
        Integer v1_1 = 0;
        if (p9 != this.REQUEST_IMAGE) {
            if (p9 != this.REQUEST_CODE_PICK_FILE) {
                if ((p9 == this.REQUEST_CODE_BUSINESS_CARD) && ((p10 == -1) && (p11 != null))) {
                    String v9_3 = p11.getStringExtra("result_wecoms_data");
                    if ((v9_3 != null) && (v9_3.length() != 0)) {
                        this.updatedWecoms = ((java.util.List) new com.google.gson.Gson().fromJson(v9_3, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$onActivityResult$type$1().getType()));
                        String v9_7 = this.getClass().getSimpleName();
                        String v10_8 = this.updatedWecoms;
                        if (v10_8 != null) {
                            v1_1 = Integer.valueOf(v10_8.size());
                        }
                        String v10_13 = new StringBuilder();
                        v10_13.append("接收到BusinessCardSettingActivity返回的wecoms数据: ");
                        v10_13.append(v1_1);
                        v10_13.append("个项目");
                        com.yunke.util.j.a(v9_7, v10_13.toString());
                        return;
                    }
                }
            } else {
                if ((p10 == -1) && (p11 != null)) {
                    String v9_11 = p11.getData();
                    if (v9_11 != null) {
                        this.handleFileSelection(v9_11);
                        return;
                    }
                }
            }
        } else {
            if (p10 == -1) {
                String v9_12 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p11);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v9_12, "null cannot be cast to non-null type java.util.ArrayList<com.luck.picture.lib.entity.LocalMedia?>{ kotlin.collections.TypeAliasesKt.ArrayList<com.luck.picture.lib.entity.LocalMedia?> }");
                String v9_13 = ((java.util.ArrayList) v9_12);
                if (v9_13.size() > 0) {
                    String v9_15 = ((com.luck.picture.lib.entity.LocalMedia) v9_13.get(0));
                    if (v9_15 != null) {
                        String v10_2;
                        StringBuilder v11_8 = com.yunke.util.LogUtils.a;
                        String v0_8 = v9_15.getFileName();
                        String v2_6 = new StringBuilder();
                        v2_6.append("fileLocalMedia: ");
                        v2_6.append(v0_8);
                        v11_8.c(v2_6.toString());
                        String v0_1 = v9_15.getMimeType();
                        String v2_1 = new StringBuilder();
                        v2_1.append("fileLocalMedia.mimeType: ");
                        v2_1.append(v0_1);
                        v11_8.c(v2_1.toString());
                        StringBuilder v11_1 = v9_15.getMimeType();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v11_1);
                        if (!kotlin.text.StringsKt.startsWith$default(v11_1, "video", 0, 2, 0)) {
                            v10_2 = "2";
                        } else {
                            v10_2 = "3";
                        }
                        String v2_3 = v10_2;
                        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v3_1 = v9_15.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "fileLocalMedia.realPath");
                        String v4 = v9_15.getFileName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "fileLocalMedia.fileName");
                        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.addAdapter$default(this, v2_3, v3_1, v4, 0, 8, 0);
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onBackPressed()
    {
        this.handleBackClick();
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.getViewModel().getVipInfo();
        return;
    }

    protected void openFilePicker()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        int v1_1 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "buildRootUri(\"com.androi…ge.documents\", \"primary\")");
        v0_1.putExtra("android.provider.extra.INITIAL_URI", v1_1);
        this.startActivityForResult(v0_1, this.REQUEST_CODE_PICK_FILE);
        return;
    }

    protected void postSettingModel()
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0 = this.settingContentModel;
        if (v0 != null) {
            boolean v1_8;
            int v2 = 0;
            if (this.getMNewsAdapter().getData().size() <= 0) {
                if (v0.getContents().isEmpty()) {
                    v1_8 = 0;
                } else {
                    v1_8 = 1;
                }
            } else {
                boolean v1_3 = this.getMNewsAdapter().getData();
                boolean v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_3, 10));
                boolean v1_4 = v1_3.iterator();
                while (v1_4.hasNext()) {
                    v4_1.add(this.convertMaterialMsgsEntityToContentModel(((com.yunke.common.net.entity.MaterialMsgsEntity) v1_4.next())));
                }
                if (this.isContentListEqual(v4_1, v0.getContents())) {
                }
            }
            boolean v4_2 = this.updatedWecoms;
            if (!v4_2) {
                v4_2 = v0.getWecoms();
            }
            int v5_5;
            boolean v4_3 = this.isWecomsListEqual(v4_2, v0.getWecoms());
            if (this.getCurrentSendCardToWecomState() == v0.getSendCardToWecom()) {
                v5_5 = 0;
            } else {
                v5_5 = 1;
            }
            if ((v1_8) || ((!v4_3) || (v5_5 != 0))) {
                v2 = 1;
            }
            boolean v1_10 = v0.isModify();
            if ((v2 == 0) || (!v1_10)) {
                this.saveLocally();
                return;
            } else {
                this.uploadLocalFilesAndSubmit(v0);
                return;
            }
        } else {
            this.saveLocally();
            return;
        }
    }

    protected final void putVipType(com.yunke.common.net.entity.VipInfoEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "vipInfoEntity");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getIsVip(), "1")) {
            this.vipType = -1;
            return;
        } else {
            if (!android.text.TextUtils.isEmpty(p3.getVipType())) {
                int v3_1 = p3.getMemberType();
                if ((v3_1 == 0) || (v3_1.getType() != 2)) {
                    return;
                }
            }
            this.vipType = 1;
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected void runScript(com.yunke.common.net.AutoMaticFriendVerificationModel p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "model");
        if (!p8.getContents().isEmpty()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.getStartButtonText(), "发送")) {
                String v0_2 = this.getDownloadModel(p8);
                com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$runScript$1 v3_0 = com.yunke.util.LogUtils.a;
                boolean v4_1 = com.yunke.util.GsonUtils.a.d(v0_2);
                StringBuilder v5_1 = new StringBuilder();
                v5_1.append("-0-----");
                v5_1.append(v4_1);
                v3_0.c(v5_1.toString());
                if ((v0_2 != null) && (!v0_2.isEmpty())) {
                    android.app.Application v2_1 = com.yunke.helper.UiApp.mContext;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "mContext");
                    com.yunke.service.DownloadResourcesService.e.e(v2_1, v0_2, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$runScript$1(this, p8));
                    return;
                } else {
                    v3_0.c("---copyList.isEmpty()");
                    com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.executeScript$default(this, p8, 0, 2, 0);
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity.executeScript$default(this, p8, 0, 2, 0);
                return;
            }
        } else {
            this.handleEmptyContentScript(p8);
            return;
        }
    }

    protected void saveLocally()
    {
        com.yunke.common.net.AutoMaticFriendVerificationModel v0 = this.createAutoMaticFriendVerificationModel();
        java.util.List v1_5 = this.settingContentModel;
        if (v1_5 == null) {
            java.util.List v1_13 = this.updatedWecoms;
            if (v1_13 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_13);
                v0.setWecoms(v1_13);
            }
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_5);
            v0.setId(v1_5.getId());
            java.util.List v1_1 = this.settingContentModel;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (!v1_1.getVariables().isEmpty()) {
                java.util.List v1_4 = this.settingContentModel;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                v0.setVariables(v1_4.getVariables());
            }
            java.util.List v1_7 = this.updatedWecoms;
            if (v1_7 == null) {
                java.util.List v1_8 = this.settingContentModel;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                v1_7 = v1_8.getWecoms();
            }
            v0.setWecoms(v1_7);
        }
        v0.setSendCardToWecom(this.getCurrentSendCardToWecomState());
        com.yunke.common.utils.b0.s("key_auto_friend_verification_setting_new", new com.google.gson.Gson().toJson(v0));
        if (this.isImmediateExecution()) {
            this.runScript(v0);
        }
        this.finish();
        return;
    }

    protected abstract void setAddCountText(String p0);

    protected final void setMNewsAdapter(com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.mNewsAdapter = p2;
        return;
    }

    protected final void setSettingContentModel(com.yunke.common.net.AutoMaticFriendVerificationModel p1)
    {
        this.settingContentModel = p1;
        return;
    }

    protected abstract void setStartButtonText(String p0);

    protected final void setUpdatedWecoms(java.util.List p1)
    {
        this.updatedWecoms = p1;
        return;
    }

    protected final void setVipType(int p1)
    {
        this.vipType = p1;
        return;
    }

    protected boolean shouldShowXcxOption()
    {
        return 1;
    }

    protected void showAddMaterialDialog()
    {
        if (this.getMNewsAdapter().getData().size() < 5) {
            com.yunke.helper.utils.AddMaterialNewsUtil.a.f(this.getCurrentActivity(), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$1(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$2(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$3(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$4(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$5(this), new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showAddMaterialDialog$6(this), this.shouldShowXcxOption());
            return;
        } else {
            com.yunke.common.util.a.b(this, "最多添加五条消息！");
            return;
        }
    }

    protected final void showBackDialog()
    {
        new com.lxj.xpopup.XPopup$Builder(this).r(new com.yunke.helper.dialog.BackToastDialog(this, "").a0(new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$showBackDialog$1(this))).P();
        return;
    }

    protected final void startBusinessCardSettingActivity()
    {
        int v2_2;
        android.content.Intent v1_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity);
        if (this.updatedWecoms == null) {
            v2_2 = this.settingContentModel;
        } else {
            String v3_5 = this.settingContentModel;
            if (v3_5 == null) {
            } else {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_5);
                int v2_0 = this.updatedWecoms;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                v2_2 = com.yunke.common.net.AutoMaticFriendVerificationModel.copy$default(v3_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v2_0, 0, 98303, 0);
            }
        }
        if (v2_2 != 0) {
            v1_1.putExtra("extra_setting_model", new com.google.gson.Gson().toJson(v2_2));
            String v3_4 = this.getClass().getSimpleName();
            String v4_3 = v2_2.getWecoms().size();
            int v2_4 = v2_2.isModify();
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("传递settingContentModel到BusinessCardSettingActivity: wecoms=");
            v5_2.append(v4_3);
            v5_2.append("个项目, isModify=");
            v5_2.append(v2_4);
            com.yunke.util.j.a(v3_4, v5_2.toString());
        }
        this.startActivityForResult(v1_1, this.REQUEST_CODE_BUSINESS_CARD);
        return;
    }

    protected boolean supportsFileSelection()
    {
        return 0;
    }

    protected final void swapItem(int p4, int p5)
    {
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) this.getMNewsAdapter().getItem(p4));
        int v5_1 = (p5 + p4);
        if ((v5_1 >= 0) && (v5_1 < this.getMNewsAdapter().getData().size())) {
            this.getMNewsAdapter().setData(p4, ((com.yunke.common.net.entity.MaterialMsgsEntity) this.getMNewsAdapter().getItem(v5_1)));
            this.getMNewsAdapter().setData(v5_1, v0_3);
            this.getMNewsAdapter().notifyItemMoved(p4, v5_1);
        }
        return;
    }

    protected final void updateAddCountText()
    {
        if (this.getAddCountText() != null) {
            this.setAddCountText(String.valueOf(this.getMNewsAdapter().getData().size()));
        }
        return;
    }

    protected void updateRecyclerViewVisibility()
    {
        String v0_1;
        String v0_5 = this.getMNewsAdapter().getData().isEmpty();
        String v1_1 = (v0_5 ^ 1);
        StringBuilder v2_2 = this.getRecyclerView();
        if (v0_5 != null) {
            v0_1 = 8;
        } else {
            v0_1 = 0;
        }
        v2_2.setVisibility(v0_1);
        String v0_3 = this.getClass().getSimpleName();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("更新RecyclerView显示状态: hasData=");
        v2_1.append(v1_1);
        com.yunke.util.j.a(v0_3, v2_1.toString());
        return;
    }

    protected void updateSendWorkAdSwitchState(int p5)
    {
        String v0_0 = this.getSwitchSendWorkAd();
        if ((v0_0 instanceof com.kyleduo.switchbutton.SwitchButton)) {
            int v1_0 = 0;
            int v2 = 1;
            if (p5 != 1) {
                v2 = 0;
            }
            ((com.kyleduo.switchbutton.SwitchButton) v0_0).setCheckedNoEvent(v2);
            String v0_1 = this.getSendWorkContent();
            if (v0_1 != null) {
                if (v2 == 0) {
                    v1_0 = 8;
                }
                v0_1.setVisibility(v1_0);
            }
            String v0_3 = this.getClass().getSimpleName();
            int v1_3 = new StringBuilder();
            v1_3.append("回显企业微信推送开关状态: sendCardToWecom=");
            v1_3.append(p5);
            v1_3.append(", isChecked=");
            v1_3.append(v2);
            com.yunke.util.j.a(v0_3, v1_3.toString());
        }
        return;
    }

    protected void updateUIEditableState(boolean p4)
    {
        String v0_1 = this.getClass().getSimpleName();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("更新UI编辑状态: isModify=");
        v1_1.append(p4);
        com.yunke.util.j.a(v0_1, v1_1.toString());
        return;
    }

    protected void uploadLocalFilesAndSubmit(com.yunke.common.net.AutoMaticFriendVerificationModel p8)
    {
        int v2_2 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v0_3 = new com.lxj.xpopup.XPopup$Builder(this.getCurrentActivity()).V(1).N(v2_2).Z(1).S(v2_2).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this.getCurrentActivity(), "正在上传"));
        v0_3.P();
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity$uploadLocalFilesAndSubmit$1(this, v0_3, p8, 0), 3, 0);
        return;
    }
}
