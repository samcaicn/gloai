package com.yunke.aioutbound.view.timbre;
public final class XiaomiTimbreActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    public int mCallType;
    private String voicePath;

    public XiaomiTimbreActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        u7 v0_1 = this.registerForActivityResult(new t7(2), new n45(this, 0));
        v0_1.getClass();
        this.audioClipLauncher = v0_1;
        u7 v0_4 = this.registerForActivityResult(new t7(2), new n45(this, 1));
        v0_4.getClass();
        this.fileChooserLauncher = v0_4;
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$setListening(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        p0.setListening();
        return;
    }

    public static final synthetic void access$setVoicePath$p(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, String p1)
    {
        p0.voicePath = p1;
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p3, androidx.activity.result.ActivityResult p4)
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

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.net.Uri v7_1 = p7.b;
            if (v7_1 != null) {
                android.net.Uri v7_2 = v7_1.getData();
                if (v7_2 != null) {
                    com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v6_1 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) p6.viewModel());
                    if (v6_1 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new t45(v6_1, v7_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.openCloneMethodDialog$lambda$1(p0);
    }

    private final void openCallRecordList()
    {
        this.audioClipLauncher.a(new android.content.Intent(this, com.yunke.aioutbound.view.timbre.CallRecordListActivity));
        return;
    }

    private final void openCloneMethodDialog(int p3)
    {
        com.yunke.aioutbound.view.dialog.CloneMethodDialog v0_1 = new com.yunke.aioutbound.view.dialog.CloneMethodDialog(this.getContext());
        v0_1.show();
        v0_1.d(p3);
        v0_1.a = new m45(this, 2);
        v0_1.b = new m45(this, 3);
        v0_1.c = new m45(this, 4);
        return;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        p0.showCloneRecordDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$1(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$2(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void p(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    private final void playRecord(com.yunke.module_api.bean.TimbreBean p4, int p5)
    {
        if (!p4.isPlaying()) {
            com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.stopPlay$default(this, 0, p5, 1, 0);
            String v0_2 = p4.getUrl();
            ls0 v1_0 = new ls0(p5, 8, p4, this);
            m63 v3_1 = new m63;
            v3_1(24);
            oz4.e(v0_2, v1_0, v3_1);
            return;
        } else {
            this.stopPlay(p4, p5);
            return;
        }
    }

    private static final kotlin.Unit playRecord$lambda$0(com.yunke.module_api.bean.TimbreBean p2, com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p3, int p4)
    {
        qc3.a.b(p2.getEndTime());
        qc3.c = new lj0(p2, p3, p4, 7);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit playRecord$lambda$1(boolean p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit q(boolean p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.playRecord$lambda$1(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.module_api.bean.TimbreBean p0, com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.playRecord$lambda$0(p0, p1, p2);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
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
            androidx.lifecycle.MutableLiveData v3_2 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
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
            v0_3.f = new m45(this, 0);
            return;
        }
    }

    private static final kotlin.Unit setListening$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p11)
    {
        String v0_1 = p11.getString(com.yunke.lib_common.R$string.clone_voice_default_name);
        v0_1.getClass();
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v1_1 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) p11.viewModel());
        if (v1_1 != null) {
            int v3_1;
            kotlin.Unit v11_2 = p11.voicePath;
            v11_2.getClass();
            v11_2.getClass();
            androidx.lifecycle.MutableLiveData v2 = v1_1.getShowLoading();
            int v3_0 = v1_1.getContext();
            if (v3_0 == 0) {
                v3_1 = 0;
            } else {
                v3_1 = v3_0.getString(com.yunke.lib_common.R$string.voice_clone_saving);
            }
            v2.postValue(v3_1);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new p45(v11_2, v1_1, v0_1, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p3, java.util.List p4)
    {
        int v0_0 = p3.getMAdapter();
        p4.getClass();
        v0_0.setList(p4);
        androidx.recyclerview.widget.RecyclerView v4_4 = p4.iterator();
        int v0_1 = 0;
        while (v4_4.hasNext()) {
            if (!((com.yunke.module_api.bean.TimbreBean) v4_4.next()).isSelected()) {
                v0_1++;
            }
            if (v0_1 >= 0) {
                androidx.recyclerview.widget.RecyclerView v4_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) p3.viewBinding());
                if (v4_2 != null) {
                    androidx.recyclerview.widget.RecyclerView v4_3 = v4_2.recyclerView;
                    if (v4_3 != null) {
                        v4_3.post(new bc(p3, v0_1, 7));
                    }
                }
            }
            return kotlin.Unit.INSTANCE;
        }
        v0_1 = -1;
    }

    private static final void setLiveDataListener$lambda$0$1(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, int p1)
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) p0.viewBinding());
        if (v0_2 != null) {
            androidx.recyclerview.widget.RecyclerView v0_3 = v0_2.recyclerView;
            if (v0_3 != null) {
                v0_3.smoothScrollToPosition(p1);
            }
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p1, String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            p1.voicePath = p2;
            p1.setListening();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showCloneMethodDialog()
    {
        this.openCloneMethodDialog(10);
        return;
    }

    private final void showCloneRecordDialog()
    {
        mq3 v1_0;
        com.yunke.aioutbound.view.dialog.CloneRecordDialog v0_1 = new com.yunke.aioutbound.view.dialog.CloneRecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        mq3 v1_5 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
        if (v1_5 == null) {
            v1_0 = 0;
        } else {
            if (v1_5.d.length() <= 0) {
                v1_5.c();
                v1_0 = "";
            } else {
                v1_0 = v1_5.d;
            }
        }
        v0_1.c(v1_0);
        v0_1.k = new mq3(this, 12);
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

    public static synthetic void stopPlay$default(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.stopPlay(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.openCloneMethodDialog$lambda$0(p0);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.openCloneMethodDialog$lambda$2(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.setListening$lambda$0(p0);
    }

    public static synthetic void y(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, int p1)
    {
        com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.setLiveDataListener$lambda$0$1(p0, p1);
        return;
    }

    public static synthetic void z(com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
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
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            android.content.Context v1_0 = this.getString(com.yunke.lib_common.R$string.xiaomi_ai_voice);
            v1_0.getClass();
            v0_6.setTitleText(v1_0);
        }
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v1_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_3 != null) {
            android.content.Context v1_4 = v1_3.recyclerView;
            if (v1_4 != null) {
                ee.x(v0_1, 0, v0_1, 0, v1_4);
            }
        }
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_3 = this.getMAdapter();
        if (v0_3 != null) {
            v0_3.setOnItemClickListener(this);
        }
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_5 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.d(this.mCallType, this.getContext());
        }
        android.widget.Button v4_2 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v4_2 != null) {
            android.widget.Button v4_3 = v4_2.btGenerate;
            if (v4_3 != null) {
                v4_3.setVisibility(0);
            }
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

    public void onItemClick(android.view.View p18, int p19, com.yunke.module_api.bean.TimbreBean p20)
    {
        p18.getClass();
        p20.getClass();
        String v2_2 = p18.getId();
        if (v2_2 != jo3.ibPlay) {
            if (v2_2 != jo3.tvDownload) {
                com.yunke.aioutbound.view.timbre.XiaomiTimbreActivity.stopPlay$default(this, 0, p19, 1, 0);
                String v4_3 = ((Iterable) this.getMAdapter().getList());
                com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v5_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v4_3));
                String v4_4 = v4_3.iterator();
                com.yunke.lib_common.livedata.KLiveData$StickyLiveData v7_1 = 0;
                while (v4_4.hasNext()) {
                    com.yunke.module_api.bean.TimbreBean v8_2 = v4_4.next();
                    int v9_1 = (v7_1 + 1);
                    if (v7_1 < null) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    com.yunke.lib_common.livedata.KLiveData$StickyLiveData v7_2;
                    com.yunke.module_api.bean.TimbreBean v8_3 = ((com.yunke.module_api.bean.TimbreBean) v8_2);
                    if (v7_1 != p19) {
                        v7_2 = 0;
                    } else {
                        v7_2 = 1;
                    }
                    v8_3.setSelected(v7_2);
                    if (v8_3.isSelected()) {
                        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v7_4 = com.yunke.lib_common.util.SharedManage.INSTANCE;
                        v7_4.putString("xiaomi_voice_type", v8_3.getVoiceId());
                        v7_4.putString("xiaomi_voice_name", v8_3.getName());
                        int v10_4 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
                        if (v10_4 != 0) {
                            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v10_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new u45(v10_4, 0), 2, 0);
                        }
                        if (kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(this.mCallType), com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                            v7_4.putString("glm_text_voice_type", v8_3.getVoiceId());
                        }
                        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v7_6 = com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_xiaomi_voice");
                        v8_3.setCallType(this.mCallType);
                        v7_6.postLiveData(v8_3);
                    }
                    v5_3.add(kotlin.Unit.INSTANCE);
                    v7_1 = v9_1;
                }
                this.getMAdapter().notifyDataSetChanged();
                return;
            } else {
                if (p20.getUrl().length() > 0) {
                    com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v5_1 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
                    if (v5_1 != null) {
                        String v2_0 = p20.getUrl();
                        v2_0.getClass();
                        v5_1.getShowLoading().postValue("Download...");
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v5_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new q45(v2_0, a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getDownloadPath(), "/克隆音色"), com.yunke.lib_http.download.DownloadUtil.INSTANCE.extractPureFileName(v2_0), v5_1, 0), 2, 0);
                    }
                }
                return;
            }
        } else {
            this.playRecord(p20, p19);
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
        com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel v0_1 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.d(this.mCallType, this.getContext());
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
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_2, new m45(this, 1));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(21, new o45(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.XiaomiTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(21, new o45(this, 1)));
            }
        }
        return;
    }
}
