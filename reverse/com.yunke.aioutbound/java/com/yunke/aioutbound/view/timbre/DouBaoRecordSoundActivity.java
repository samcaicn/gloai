package com.yunke.aioutbound.view.timbre;
public final class DouBaoRecordSoundActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    private com.yunke.aioutbound.view.window.UploadDialog mUploadDialog;
    private String voicePath;

    public DouBaoRecordSoundActivity()
    {
        u7 v0_5 = this.registerForActivityResult(new t7(2), new t61(this, 0));
        v0_5.getClass();
        this.fileChooserLauncher = v0_5;
        u7 v0_3 = this.registerForActivityResult(new t7(2), new t61(this, 1));
        v0_3.getClass();
        this.audioClipLauncher = v0_3;
        return;
    }

    public static final synthetic String access$getVoicePath$p(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return p0.voicePath;
    }

    public static final synthetic void access$setVoicePath$p(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, String p1)
    {
        p0.voicePath = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel access$viewModel(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) p0.viewModel());
    }

    private final void addRecord()
    {
        com.yunke.aioutbound.view.record.dialog.RecordDialog v0_1 = new com.yunke.aioutbound.view.record.dialog.RecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        v0_1.a = new cs1(this, 16);
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p3, androidx.activity.result.ActivityResult p4)
    {
        if (p4.a == -1) {
            androidx.lifecycle.MutableLiveData v4_4 = p4.b;
            if (v4_4 != null) {
                androidx.lifecycle.MutableLiveData v4_5 = v4_4.getStringExtra("audioFilePath");
                if ((v4_5 != null) && (v4_5.length() != 0)) {
                    int v0_2 = p3.getTAG();
                    v0_2.getClass();
                    String v1_2 = new StringBuilder("裁剪后的音频: path=");
                    v1_2.append(v4_5);
                    com.yunke.lib_common.util.LogUtil.w(v0_2, v1_2.toString());
                    p3.voicePath = v4_5;
                    androidx.lifecycle.MutableLiveData v4_2 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) p3.viewModel());
                    if (v4_2 != null) {
                        androidx.lifecycle.MutableLiveData v4_3 = v4_2.getToastLd();
                        if (v4_3 != null) {
                            v4_3.postValue(p3.getString(com.yunke.lib_common.R$string.call_record_imported));
                        }
                    }
                }
            }
        }
        return;
    }

    private final void checkPermissions()
    {
        if (af2.m(this, "android.permission.RECORD_AUDIO") == 0) {
            this.addRecord();
            return;
        } else {
            af2.e0(this, new String[] {"android.permission.RECORD_AUDIO"}), 0);
            return;
        }
    }

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.net.Uri v7_1 = p7.b;
            if (v7_1 != null) {
                android.net.Uri v7_2 = v7_1.getData();
                if (v7_2 != null) {
                    com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel v6_1 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) p6.viewModel());
                    if (v6_1 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new a71(v6_1, v7_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setListener$lambda$3(p0);
    }

    public static synthetic void m(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void openCallRecordList()
    {
        this.audioClipLauncher.a(new android.content.Intent(this, com.yunke.aioutbound.view.timbre.CallRecordListActivity));
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setListener$lambda$1(p0);
    }

    private final void playRecord()
    {
        android.widget.TextView v2 = 0;
        if (oz4.g != nc3.d) {
            if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
                if (oz4.g == nc3.b) {
                    int v1_2 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
                    if (v1_2 != 0) {
                        v2 = v1_2.tvListener;
                    }
                    com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_stop);
                    oz4.i();
                }
                return;
            } else {
                int v1_6 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
                if (v1_6 != 0) {
                    v2 = v1_6.tvListener;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_start);
                oz4.c();
                return;
            }
        } else {
            int v1_9 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
            if (v1_9 != 0) {
                v2 = v1_9.tvListener;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_stop);
            this.startPlay();
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.startPlay$lambda$0(p0);
    }

    public static synthetic void s(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        p0.checkPermissions();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p2)
    {
        androidx.lifecycle.MutableLiveData v0_0 = p2.voicePath;
        if ((v0_0 == null) || (v0_0.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) p2.viewModel());
            if (v0_4 != null) {
                androidx.lifecycle.MutableLiveData v0_1 = v0_4.getToastLd();
                if (v0_1 != null) {
                    v0_1.postValue(p2.getString(com.yunke.lib_common.R$string.please_record_your_voice));
                }
            }
        } else {
            p2.playRecord();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p3, com.yunke.module_api.bean.TimbreBean p4)
    {
        if (p4 != null) {
            Boolean v0_2 = p3.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putSerializable("timbreBean", p4);
            ee.z(v0_2, "/App/TrialListeningActivity", v1_1, v0_2);
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_doudou_clone_success").postLiveData(Boolean.TRUE);
        p3.onBackPressed();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, Boolean p1)
    {
        if (!p1.booleanValue()) {
            kotlin.Unit v0_1 = p0.mUploadDialog;
            if (v0_1 != null) {
                v0_1.dismiss();
            }
        } else {
            kotlin.Unit v0_2 = p0.mUploadDialog;
            if (v0_2 != null) {
                v0_2.show();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, String p1)
    {
        p0.voicePath = p1;
        return kotlin.Unit.INSTANCE;
    }

    private final void startPlay()
    {
        oz4.f(this.voicePath, new u61(this, 4));
        return;
    }

    private static final kotlin.Unit startPlay$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p3)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) p3.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvListener;
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(p3, v1_2, ep3.ic_record_listening_start);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoRecordSoundActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.window.UploadDialog v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            android.content.Context v1_2 = this.getString(com.yunke.lib_common.R$string.record_the_sound);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2 = this.getToolBarView();
        if (v2 != null) {
            String v3 = this.getString(com.yunke.lib_common.R$string.submit);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, v3, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_4 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.loadData(this);
        }
        this.mUploadDialog = new com.yunke.aioutbound.view.window.UploadDialog(this.getContext());
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        w61 v1_14;
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        w61 v1_7 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_7 == null) {
            v1_14 = 0;
        } else {
            v1_14 = v1_7.tvRecord;
        }
        w61 v1_2;
        v0_0.setOnTouchListener(v1_14, new u61(this, 0));
        w61 v1_1 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvUploadFile;
        }
        w61 v1_6;
        v0_0.setOnTouchListener(v1_2, new u61(this, 1));
        w61 v1_5 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.tvCallRecord;
        }
        v0_0.setOnTouchListener(v1_6, new u61(this, 2));
        w61 v1_9 = ((com.yunke.aioutbound.databinding.ActivityDoubaoRecordSoundBinding) this.viewBinding());
        if (v1_9 != null) {
            v2 = v1_9.tvListener;
        }
        v0_0.setOnTouchListener(v2, new u61(this, 3));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new w61(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_8 = v0_6.a;
            if (v0_8 != null) {
                v0_8.observe(this, new z(21, new v61(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(21, new v61(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new z(21, new v61(this, 2)));
            }
        }
        return;
    }
}
