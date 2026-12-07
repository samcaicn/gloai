package com.yunke.aioutbound.view.timbre;
public final class XiaoouTimbreActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    public int mCallType;
    private com.yunke.module_api.bean.XiaoouVoiceCloneLanguage pendingCloneLanguage;
    private com.yunke.module_api.bean.XiaoouVoiceCloneMode pendingCloneMode;
    private String voicePath;

    public XiaoouTimbreActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        u7 v0_8 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL;
        this.pendingCloneMode = v0_8;
        this.pendingCloneLanguage = com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.defaultFor(v0_8);
        u7 v0_3 = this.registerForActivityResult(new t7(2), new y55(this, 0));
        v0_3.getClass();
        this.audioClipLauncher = v0_3;
        u7 v0_6 = this.registerForActivityResult(new t7(2), new y55(this, 1));
        v0_6.getClass();
        this.fileChooserLauncher = v0_6;
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setListening$lambda$0(p0);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, java.util.List p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.showCloneLanguageDialog$lambda$1(p0, p1, p2);
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$setListening(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.setListening();
        return;
    }

    public static final synthetic void access$setVoicePath$p(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, String p1)
    {
        p0.voicePath = p1;
        return;
    }

    public static final synthetic void access$startCloneFlow(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.startCloneFlow();
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p3, androidx.activity.result.ActivityResult p4)
    {
        if (p4.a == -1) {
            String v4_1 = p4.b;
            if (v4_1 != null) {
                String v4_2 = v4_1.getStringExtra("audioFilePath");
                if ((v4_2 != null) && (v4_2.length() != 0)) {
                    String v0_2 = p3.getTAG();
                    v0_2.getClass();
                    String v1_2 = new StringBuilder("裁剪后的音频: path=");
                    v1_2.append(v4_2);
                    com.yunke.lib_common.util.LogUtil.w(v0_2, v1_2.toString());
                    p3.voicePath = v4_2;
                    p3.setListening();
                }
            }
        }
        return;
    }

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.net.Uri v7_1 = p7.b;
            if (v7_1 != null) {
                android.net.Uri v7_2 = v7_1.getData();
                if (v7_2 != null) {
                    com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v6_1 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) p6.viewModel());
                    if (v6_1 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new e65(v6_1, v7_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void openCallRecordList()
    {
        this.audioClipLauncher.a(new android.content.Intent(this, com.yunke.aioutbound.view.timbre.CallRecordListActivity));
        return;
    }

    private final void openCloneMethodDialog()
    {
        com.yunke.aioutbound.view.dialog.CloneMethodDialog v0_1 = new com.yunke.aioutbound.view.dialog.CloneMethodDialog(this.getContext());
        v0_1.show();
        v0_1.a = new w55(this, 1);
        v0_1.b = new w55(this, 2);
        v0_1.c = new w55(this, 3);
        return;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.showCloneRecordDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$1(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$2(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setListener$lambda$0(p0);
    }

    private final void playRecord(com.yunke.module_api.bean.TimbreBean p4, int p5)
    {
        if (!p4.isPlaying()) {
            com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.stopPlay$default(this, 0, p5, 1, 0);
            String v0_2 = p4.getUrl();
            ls0 v1_0 = new ls0(p5, 9, p4, this);
            m63 v3_1 = new m63;
            v3_1(28);
            oz4.e(v0_2, v1_0, v3_1);
            return;
        } else {
            this.stopPlay(p4, p5);
            return;
        }
    }

    private static final kotlin.Unit playRecord$lambda$0(com.yunke.module_api.bean.TimbreBean p2, com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p3, int p4)
    {
        qc3.a.b(p2.getEndTime());
        qc3.c = new lj0(p2, p3, p4, 8);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit playRecord$lambda$1(boolean p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, kotlin.enums.EnumEntries p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.showCloneModeDialog$lambda$0(p0, p1, p2);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        p0.showCloneMethodDialog();
        return kotlin.Unit.INSTANCE;
    }

    private final void setListening()
    {
        String v0_0 = this.getTAG();
        v0_0.getClass();
        ec4.w("试听 setListening path=", this.voicePath, v0_0);
        String v0_4 = this.voicePath;
        if ((v0_4 == null) || (v0_4.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v3_2 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
            if (v3_2 != null) {
                androidx.lifecycle.MutableLiveData v3_3 = v3_2.getToastLd();
                if (v3_3 != null) {
                    v3_3.postValue("The audio file is empty");
                }
            }
            return;
        } else {
            String v0_3 = new com.yunke.aioutbound.view.dialog.TrialListeningDialog(this.getContext());
            v0_3.show();
            v0_3.setupFullScreenWindow();
            v0_3.e = this.voicePath;
            v0_3.f = new w55(this, 4);
            return;
        }
    }

    private static final kotlin.Unit setListening$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p13)
    {
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v3_1 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) p13.viewModel());
        if (v3_1 != null) {
            int v0_2;
            String v2 = p13.voicePath;
            v2.getClass();
            int v4 = p13.mCallType;
            com.yunke.module_api.bean.XiaoouVoiceCloneMode v5 = p13.pendingCloneMode;
            String v6 = p13.pendingCloneLanguage.getApiValue();
            v2.getClass();
            v5.getClass();
            kotlinx.coroutines.CoroutineScope v13_1 = v3_1.getShowLoading();
            int v0_1 = v3_1.getContext();
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.getString(com.yunke.lib_common.R$string.voice_clone_saving);
            }
            v13_1.postValue(v0_2);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new f65(v2, v3_1, v4, v5, v6, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().setList(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p1, String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            p1.voicePath = p2;
            p1.setListening();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p3, String p4)
    {
        if ((p4 != null) && (p4.length() != 0)) {
            String v0_1 = p3.getTAG();
            v0_1.getClass();
            StringBuilder v1_1 = new StringBuilder("收到小欧克隆成功广播 voiceId=");
            v1_1.append(p4);
            v1_1.append("，刷新列表");
            com.yunke.lib_common.util.LogUtil.w(v0_1, v1_1.toString());
            com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v4_4 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) p3.viewModel());
            if (v4_4 != null) {
                v4_4.d(p3.mCallType);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.btGenerate;
            if (v0_4 != null) {
                int v1_1;
                if (!p1.booleanValue()) {
                    v1_1 = 8;
                } else {
                    v1_1 = 0;
                }
                v0_4.setVisibility(v1_1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showCloneLanguageDialog()
    {
        int v0_1 = com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.optionsFor(this.pendingCloneMode);
        com.yunke.aioutbound.dialog.DataSelectWindow v1_6 = java.util.Locale.getDefault().getLanguage();
        v1_6.getClass();
        android.content.Context v2_5 = java.util.Locale.ROOT;
        v2_5.getClass();
        com.yunke.aioutbound.dialog.DataSelectWindow v1_1 = v1_6.toLowerCase(v2_5);
        v1_1.getClass();
        com.yunke.aioutbound.dialog.DataSelectWindow v1_2 = kotlin.text.StringsKt.Y(v1_1, "zh");
        android.content.Context v2_2 = ((Iterable) v0_1);
        java.util.ArrayList v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_2));
        android.content.Context v2_3 = v2_2.iterator();
        while (v2_3.hasNext()) {
            v3_1.add(((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) v2_3.next()).displayName(v1_2));
        }
        com.yunke.aioutbound.dialog.DataSelectWindow v1_4 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new u(28, this, v0_1));
        v1_4.d();
        int v6_1 = this.getString(com.yunke.lib_common.R$string.choose_xiaoou_clone_language);
        v6_1.getClass();
        v1_4.f(v6_1);
        v1_4.e(v3_1, -1);
        return;
    }

    private static final kotlin.Unit showCloneLanguageDialog$lambda$1(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p3, java.util.List p4, int p5)
    {
        if ((p5 < null) || (p5 >= p4.size())) {
            String v4_4 = com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.defaultFor(p3.pendingCloneMode);
        } else {
            v4_4 = p4.get(p5);
        }
        p3.pendingCloneLanguage = ((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) v4_4);
        String v4_2 = p3.getTAG();
        v4_2.getClass();
        qq0.s("选择小欧复刻语种 mode=", p3.pendingCloneMode.getApiValue(), " language=", p3.pendingCloneLanguage.getApiValue(), v4_2);
        p3.openCloneMethodDialog();
        return kotlin.Unit.INSTANCE;
    }

    private final void showCloneMethodDialog()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_3 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if ((v0_3 == null) || (v0_3.d != 1)) {
            this.startCloneFlow();
            return;
        } else {
            com.yunke.module_base.view.dialog.MessageDialog v0_2 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
            z55 v1_2 = this.getString(com.yunke.lib_common.R$string.tip_title);
            v1_2.getClass();
            v0_2.setTitle(v1_2).setContent(this.getString(com.yunke.lib_common.R$string.clone_override_warning)).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setOnClickListener(new z55(this));
            return;
        }
    }

    private final void showCloneModeDialog()
    {
        int v0_0 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.getEntries();
        java.util.ArrayList v1_1 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {this.getString(com.yunke.lib_common.R$string.xiaoou_clone_mode_normal), this.getString(com.yunke.lib_common.R$string.xiaoou_clone_mode_dialect), this.getString(com.yunke.lib_common.R$string.xiaoou_clone_mode_crosslingual)}));
        com.yunke.aioutbound.dialog.DataSelectWindow v2_1 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new u(27, this, v0_0));
        v2_1.d();
        int v6_1 = this.getString(com.yunke.lib_common.R$string.choose_xiaoou_clone_mode);
        v6_1.getClass();
        v2_1.f(v6_1);
        v2_1.e(v1_1, -1);
        return;
    }

    private static final kotlin.Unit showCloneModeDialog$lambda$0(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p1, kotlin.enums.EnumEntries p2, int p3)
    {
        if ((p3 < null) || (p3 >= p2.size())) {
            String v2_6 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL;
        } else {
            v2_6 = p2.get(p3);
        }
        String v2_8 = ((com.yunke.module_api.bean.XiaoouVoiceCloneMode) v2_6);
        p1.pendingCloneMode = v2_8;
        String v2_2 = ((Iterable) com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.optionsFor(v2_8));
        if ((!(v2_2 instanceof java.util.Collection)) || (!((java.util.Collection) v2_2).isEmpty())) {
            String v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.XiaoouVoiceCloneLanguage) v2_3.next()).getApiValue(), p1.pendingCloneLanguage.getApiValue())) {
                }
            }
            p1.pendingCloneLanguage = com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.defaultFor(p1.pendingCloneMode);
        }
        String v2_7 = p1.getTAG();
        v2_7.getClass();
        ec4.w("选择小欧复刻模式 mode=", p1.pendingCloneMode.getApiValue(), v2_7);
        p1.showCloneLanguageDialog();
        return kotlin.Unit.INSTANCE;
    }

    private final void showCloneRecordDialog()
    {
        int v0_1;
        int v0_3 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_3 == 0) {
            v0_1 = this.getString(com.yunke.lib_common.R$string.clone_content_tip);
            v0_1.getClass();
        } else {
            int v0_6 = v0_3.getContext();
            if (v0_6 == 0) {
                v0_6 = com.yunke.lib_common.BaseApplication.getContext();
            }
            v0_1 = v0_6.getString(com.yunke.lib_common.R$string.clone_content_tip);
            v0_1.getClass();
            if (v0_1.length() <= 0) {
                v0_1 = 0;
            }
            if (v0_1 == 0) {
            }
        }
        com.yunke.aioutbound.view.dialog.CloneRecordDialog v1_2 = new com.yunke.aioutbound.view.dialog.CloneRecordDialog(this.getContext());
        v1_2.show();
        v1_2.setupFullScreenWindow();
        v1_2.c(v0_1);
        v1_2.k = new au3(this, 11);
        return;
    }

    private final void startCloneFlow()
    {
        if (!com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(this.mCallType))) {
            this.showCloneModeDialog();
            return;
        } else {
            com.yunke.module_api.bean.XiaoouVoiceCloneLanguage v0_1 = com.yunke.module_api.bean.XiaoouVoiceCloneMode.NORMAL;
            this.pendingCloneMode = v0_1;
            this.pendingCloneLanguage = com.yunke.module_api.bean.XiaoouVoiceCloneLanguages.INSTANCE.defaultFor(v0_1);
            this.openCloneMethodDialog();
            return;
        }
    }

    private final void stopPlay(com.yunke.module_api.bean.TimbreBean p7, int p8)
    {
        oz4.j();
        qc3.a();
        if (p7 != null) {
            p7.setPlaying(0);
        } else {
            java.util.Iterator v7_2 = ((Iterable) this.getMAdapter().getList());
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_2));
            java.util.Iterator v7_3 = v7_2.iterator();
            int v2_1 = 0;
            while (v7_3.hasNext()) {
                com.yunke.module_api.bean.TimbreBean v3_1 = v7_3.next();
                int v4 = (v2_1 + 1);
                if (v2_1 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                com.yunke.module_api.bean.TimbreBean v3_2 = ((com.yunke.module_api.bean.TimbreBean) v3_1);
                if (v3_2.isPlaying()) {
                    v3_2.setPlaying(0);
                    p8 = v2_1;
                }
                v1_1.add(kotlin.Unit.INSTANCE);
                v2_1 = v4;
            }
        }
        this.getMAdapter().notifyItemChanged(p8);
        return;
    }

    public static synthetic void stopPlay$default(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.stopPlay(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.openCloneMethodDialog$lambda$1(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.openCloneMethodDialog$lambda$2(p0);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.module_api.bean.TimbreBean p0, com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.playRecord$lambda$0(p0, p1, p2);
    }

    public static synthetic kotlin.Unit w(boolean p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.playRecord$lambda$1(p0);
    }

    public static synthetic void x(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.openCloneMethodDialog$lambda$0(p0);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.timbre.TimbreAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_7 = this.getToolBarView();
        if (v0_7 != null) {
            int v1_0 = this.getString(com.yunke.lib_common.R$string.xiaoou_ai_voice);
            v1_0.getClass();
            v0_7.setTitleText(v1_0);
        }
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        int v1_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_3 != 0) {
            int v1_4 = v1_3.recyclerView;
            if (v1_4 != 0) {
                ee.x(v0_1, 0, v0_1, 0, v1_4);
            }
        }
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_4 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.d(this.mCallType);
        }
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_6 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_6 != null) {
            v0_6.loadData(this.getContext());
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onDestroy()
    {
        oz4.h();
        super.onDestroy();
        return;
    }

    public void onItemClick(android.view.View p12, int p13, com.yunke.module_api.bean.TimbreBean p14)
    {
        p12.getClass();
        p14.getClass();
        String v12_6 = p12.getId();
        if (v12_6 != jo3.ibPlay) {
            if (v12_6 != jo3.tvDownload) {
                if (v12_6 != jo3.tvClone) {
                    com.yunke.aioutbound.view.timbre.XiaoouTimbreActivity.stopPlay$default(this, 0, p13, 1, 0);
                    String v12_4 = ((Iterable) this.getMAdapter().getList());
                    c65 v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v12_4));
                    String v12_5 = v12_4.iterator();
                    int v2_0 = 0;
                    while (v12_5.hasNext()) {
                        com.yunke.module_api.bean.TimbreBean v3_1 = v12_5.next();
                        int v4_0 = (v2_0 + 1);
                        if (v2_0 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        int v2_1;
                        com.yunke.module_api.bean.TimbreBean v3_2 = ((com.yunke.module_api.bean.TimbreBean) v3_1);
                        if (v2_0 != p13) {
                            v2_1 = 0;
                        } else {
                            v2_1 = 1;
                        }
                        v3_2.setSelected(v2_1);
                        if (v3_2.isSelected()) {
                            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("glm_text_voice_type", v3_2.getVoiceId());
                            g55.k(this.mCallType, v3_2.getVoiceId(), v3_2.getName());
                            v3_2.setCallType(this.mCallType);
                            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_xiaoou_voice").postLiveData(v3_2);
                        }
                        v0_3.add(kotlin.Unit.INSTANCE);
                        v2_0 = v4_0;
                    }
                    this.getMAdapter().notifyDataSetChanged();
                    return;
                } else {
                    this.showCloneMethodDialog();
                    return;
                }
            } else {
                if (p14.getUrl().length() > 0) {
                    int v4_2 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
                    if (v4_2 != 0) {
                        String v1_2 = p14.getUrl();
                        v1_2.getClass();
                        v4_2.getShowLoading().postValue("Download...");
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v4_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new c65(v1_2, a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getDownloadPath(), "/克隆音色"), com.yunke.lib_http.download.DownloadUtil.INSTANCE.extractPureFileName(v1_2), v4_2, 0), 2, 0);
                    }
                }
                return;
            }
        } else {
            this.playRecord(p14, p13);
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.TimbreBean) p3));
        return;
    }

    public void onRestart()
    {
        super.onRestart();
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_1 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.d(this.mCallType);
        }
        return;
    }

    public void onStop()
    {
        super.onStop();
        oz4.j();
        return;
    }

    public void setListener()
    {
        int v1_2;
        super.setListener();
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.btGenerate;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_2, new w55(this, 0));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.a;
            if (v0_11 != null) {
                v0_11.observe(this, new k04(22, new x55(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(22, new x55(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.e;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(22, new x55(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.c;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(22, new x55(this, 3)));
            }
        }
        return;
    }
}
