package com.yunke.aioutbound.view.timbre;
public final class TimbreActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    public int mCallType;
    private String voicePath;

    public TimbreActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        u7 v0_1 = this.registerForActivityResult(new t7(2), new xk4(this, 0));
        v0_1.getClass();
        this.audioClipLauncher = v0_1;
        u7 v0_4 = this.registerForActivityResult(new t7(2), new xk4(this, 1));
        v0_4.getClass();
        this.fileChooserLauncher = v0_4;
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$openCloneMethodDialog(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.openCloneMethodDialog();
        return;
    }

    public static final synthetic void access$setListening(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.setListening();
        return;
    }

    public static final synthetic void access$setVoicePath$p(com.yunke.aioutbound.view.timbre.TimbreActivity p0, String p1)
    {
        p0.voicePath = p1;
        return;
    }

    public static final synthetic void access$showSpeakingStyleDialog(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.showSpeakingStyleDialog();
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p3, androidx.activity.result.ActivityResult p4)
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

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.net.Uri v7_1 = p7.b;
            if (v7_1 != null) {
                android.net.Uri v7_2 = v7_1.getData();
                if (v7_2 != null) {
                    com.yunke.aioutbound.view.timbre.TimbreViewModel v6_1 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) p6.viewModel());
                    if (v6_1 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new hl4(v6_1, v7_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.openCloneMethodDialog$lambda$0(p0);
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
        v0_1.a = new zk4(this, 2);
        v0_1.b = new zk4(this, 3);
        v0_1.c = new zk4(this, 4);
        return;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.showCloneRecordDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$1(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$2(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.openCloneMethodDialog$lambda$1(p0);
    }

    private final void playRecord(com.yunke.module_api.bean.TimbreBean p4, int p5)
    {
        if (!p4.isPlaying()) {
            com.yunke.aioutbound.view.timbre.TimbreActivity.stopPlay$default(this, 0, p5, 1, 0);
            String v0_2 = p4.getUrl();
            ls0 v1_0 = new ls0(p5, 7, p4, this);
            m63 v3_1 = new m63;
            v3_1(16);
            oz4.e(v0_2, v1_0, v3_1);
            return;
        } else {
            this.stopPlay(p4, p5);
            return;
        }
    }

    private static final kotlin.Unit playRecord$lambda$0(com.yunke.module_api.bean.TimbreBean p2, com.yunke.aioutbound.view.timbre.TimbreActivity p3, int p4)
    {
        qc3.a.b(p2.getEndTime());
        qc3.c = new lj0(p2, p3, p4, 6);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit playRecord$lambda$1(boolean p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void q(com.yunke.aioutbound.view.timbre.TimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.TimbreActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.openCloneMethodDialog$lambda$2(p0);
    }

    public static synthetic void s(com.yunke.aioutbound.view.timbre.TimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.TimbreActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        p0.showCloneMethodDialog();
        return kotlin.Unit.INSTANCE;
    }

    private final void setListening()
    {
        String v0_0 = this.getTAG();
        v0_0.getClass();
        ec4.w("试听setListening  path=", this.voicePath, v0_0);
        String v0_4 = this.voicePath;
        if ((v0_4 == null) || (v0_4.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v3_2 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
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
            v0_3.f = new zk4(this, 0);
            return;
        }
    }

    private static final kotlin.Unit setListening$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p10)
    {
        com.yunke.aioutbound.view.timbre.TimbreViewModel v0_1 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) p10.viewModel());
        if (v0_1 != null) {
            int v2_1;
            kotlin.Unit v10_2 = p10.voicePath;
            v10_2.getClass();
            v10_2.getClass();
            androidx.lifecycle.MutableLiveData v1 = v0_1.getShowLoading();
            int v2_0 = v0_1.getContext();
            if (v2_0 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = v2_0.getString(com.yunke.lib_common.R$string.voice_clone_saving);
            }
            v1.postValue(v2_1);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new ll4(v0_1, v10_2, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.TimbreActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().setList(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.TimbreActivity p1, String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            p1.voicePath = p2;
            p1.setListening();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showCloneMethodDialog()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_3 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
        if ((v0_3 == null) || (v0_3.c != 1)) {
            this.openCloneMethodDialog();
            return;
        } else {
            com.yunke.module_base.view.dialog.MessageDialog v0_2 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
            al4 v1_2 = this.getString(com.yunke.lib_common.R$string.tip_title);
            v1_2.getClass();
            v0_2.setTitle(v1_2).setContent(this.getString(com.yunke.lib_common.R$string.clone_override_warning)).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setOnClickListener(new al4(this));
            return;
        }
    }

    private final void showCloneRecordDialog()
    {
        o34 v1_0;
        com.yunke.aioutbound.view.dialog.CloneRecordDialog v0_1 = new com.yunke.aioutbound.view.dialog.CloneRecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        o34 v1_6 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
        if (v1_6 == null) {
            v1_0 = 0;
        } else {
            o34 v1_1 = v1_6.getContext();
            if (v1_1 != null) {
                v1_0 = v1_1.getString(com.yunke.lib_common.R$string.clone_content_tip);
                if (v1_0 != null) {
                    v0_1.c(v1_0);
                    v0_1.k = new o34(this, 5);
                    return;
                }
            }
            v1_0 = "";
        }
        v0_1.c(v1_0);
        v0_1.k = new o34(this, 5);
        return;
    }

    private final void showSpeakingStyleDialog()
    {
        bl4 v0_3 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_speaking_style", "你的说话风格简洁明了，语速适中，语调自然。");
        com.yunke.module_base.view.dialog.EditDialog v1_1 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
        int v2_1 = this.getString(com.yunke.lib_common.R$string.speaking_style);
        v2_1.getClass();
        v1_1.setTitle(v2_1).setHide(this.getString(com.yunke.lib_common.R$string.please_input_speaking_style)).setContent(v0_3).setOnClickListener(new bl4());
        return;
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

    public static synthetic void stopPlay$default(com.yunke.aioutbound.view.timbre.TimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.stopPlay(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.TimbreActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public static synthetic kotlin.Unit v(boolean p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.playRecord$lambda$1(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.timbre.TimbreActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.timbre.TimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.setListening$lambda$0(p0);
    }

    public static synthetic kotlin.Unit y(com.yunke.module_api.bean.TimbreBean p0, com.yunke.aioutbound.view.timbre.TimbreActivity p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.TimbreActivity.playRecord$lambda$0(p0, p1, p2);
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
        com.yunke.aioutbound.view.timbre.TimbreViewModel v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.timbre.TimbreViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            android.content.Context v1_0 = this.getString(com.yunke.lib_common.R$string.timbre_library);
            v1_0.getClass();
            v0_6.setTitleText(v1_0);
        }
        int v2_0 = this.getToolBarView();
        if (v2_0 != 0) {
            String v3 = this.getString(com.yunke.lib_common.R$string.speaking_style);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_0, v3, 0, 0, 6, 0);
        }
        com.yunke.aioutbound.view.timbre.TimbreViewModel v0_3 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v1_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_3 != null) {
            android.content.Context v1_4 = v1_3.recyclerView;
            if (v1_4 != null) {
                ee.x(v0_3, 0, v0_3, 0, v1_4);
            }
        }
        com.yunke.aioutbound.view.timbre.TimbreViewModel v0_5 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
        if (v0_5 != null) {
            android.content.Context v1_6 = this.getContext();
            int v8_1 = this.mCallType;
            v1_6.getClass();
            v0_5.e = v8_1;
            v0_5.loadData(v1_6);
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
        String v12_7 = p12.getId();
        if (v12_7 != jo3.ibPlay) {
            if (v12_7 != jo3.tvDownload) {
                com.yunke.aioutbound.view.timbre.TimbreActivity.stopPlay$default(this, 0, p13, 1, 0);
                String v12_5 = ((Iterable) this.getMAdapter().getList());
                fl4 v0_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v12_5));
                String v12_6 = v12_5.iterator();
                int v2_0 = 0;
                while (v12_6.hasNext()) {
                    com.yunke.module_api.bean.TimbreBean v3_1 = v12_6.next();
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
                        int v2_4 = com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_local_voice");
                        v3_2.setCallType(this.mCallType);
                        v2_4.postLiveData(v3_2);
                    }
                    v0_3.add(kotlin.Unit.INSTANCE);
                    v2_0 = v4_0;
                }
                this.getMAdapter().notifyDataSetChanged();
                return;
            } else {
                if (p14.getUrl().length() > 0) {
                    int v2_7 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
                    if (v2_7 != 0) {
                        String v1_2 = p14.getUrl();
                        v1_2.getClass();
                        v2_7.getShowLoading().postValue("Download...");
                        com.yunke.module_api.bean.TimbreBean v3_3 = a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getDownloadPath(), "/克隆音色");
                        com.yunke.module_base.view.adapter.BaseAdapter v11_7 = System.currentTimeMillis();
                        String v13_5 = kotlin.text.StringsKt.d0(v1_2, "").toLowerCase(java.util.Locale.ROOT);
                        v13_5.getClass();
                        StringBuilder v14_3 = new StringBuilder("声音_");
                        v14_3.append(v11_7);
                        v14_3.append(".");
                        v14_3.append(v13_5);
                        int v4_1 = v14_3.toString();
                        com.yunke.module_base.view.adapter.BaseAdapter v11_9 = v2_7.getTAG();
                        v11_9.getClass();
                        String v12_1 = new StringBuilder("下载音色文件url=");
                        v12_1.append(v1_2);
                        v12_1.append(" sdPath=");
                        v12_1.append(v3_3);
                        v12_1.append("  fileName=");
                        v12_1.append(v4_1);
                        com.yunke.lib_common.util.LogUtil.w(v11_9, v12_1.toString());
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_7), kotlinx.coroutines.Dispatchers.getIO(), 0, new fl4(v1_2, v2_7, v3_3, v4_1, 0), 2, 0);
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

    public void onStop()
    {
        super.onStop();
        oz4.j();
        return;
    }

    public void setListener()
    {
        b0 v1_4;
        super.setListener();
        b0 v1_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_3 == null) {
            v1_4 = 0;
        } else {
            v1_4 = v1_3.btGenerate;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_4, new zk4(this, 1));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new b0(this, 26));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(16, new yk4(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.TimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(16, new yk4(this, 0)));
            }
        }
        return;
    }
}
