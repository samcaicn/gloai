package com.yunke.aioutbound.view.timbre;
public final class RecordSoundActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    private com.yunke.aioutbound.view.window.UploadDialog mUploadDialog;
    private String voicePath;

    public RecordSoundActivity()
    {
        u7 v0_5 = this.registerForActivityResult(new t7(2), new ct3(this, 0));
        v0_5.getClass();
        this.fileChooserLauncher = v0_5;
        u7 v0_3 = this.registerForActivityResult(new t7(2), new ct3(this, 1));
        v0_3.getClass();
        this.audioClipLauncher = v0_3;
        return;
    }

    public static final synthetic String access$getVoicePath$p(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return p0.voicePath;
    }

    public static final synthetic void access$setVoicePath$p(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, String p1)
    {
        p0.voicePath = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.timbre.RecordSoundViewModel access$viewModel(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) p0.viewModel());
    }

    private final void addRecord()
    {
        com.yunke.aioutbound.view.record.dialog.RecordDialog v0_1 = new com.yunke.aioutbound.view.record.dialog.RecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        v0_1.a = new cs2(this, 26);
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.RecordSoundActivity p3, androidx.activity.result.ActivityResult p4)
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
                    androidx.lifecycle.MutableLiveData v4_2 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) p3.viewModel());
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

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.RecordSoundActivity p7, androidx.activity.result.ActivityResult p8)
    {
        if (p8.a == -1) {
            android.net.Uri v8_1 = p8.b;
            if (v8_1 != null) {
                android.net.Uri v8_2 = v8_1.getData();
                if (v8_2 != null) {
                    com.yunke.aioutbound.view.timbre.RecordSoundViewModel v0_1 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) p7.viewModel());
                    if (v0_1 != null) {
                        CharSequence v7_2 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) p7.viewBinding());
                        if (v7_2 != null) {
                            CharSequence v7_3 = v7_2.tvContent;
                            if (v7_3 != null) {
                                CharSequence v7_4 = v7_3.getText();
                                if (v7_4 != null) {
                                    v7_4.toString();
                                }
                            }
                        }
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new gt3(v0_1, v8_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.startPlay$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setListener$lambda$3(p0);
    }

    private final void openCallRecordList()
    {
        this.audioClipLauncher.a(new android.content.Intent(this, com.yunke.aioutbound.view.timbre.CallRecordListActivity));
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.RecordSoundActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    private final void playRecord()
    {
        android.widget.TextView v2 = 0;
        if (oz4.g != nc3.d) {
            if ((oz4.g != nc3.a) && (oz4.g != nc3.c)) {
                if (oz4.g == nc3.b) {
                    int v1_2 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
                    if (v1_2 != 0) {
                        v2 = v1_2.tvListener;
                    }
                    com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_stop);
                    oz4.i();
                }
                return;
            } else {
                int v1_6 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
                if (v1_6 != 0) {
                    v2 = v1_6.tvListener;
                }
                com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_start);
                oz4.c();
                return;
            }
        } else {
            int v1_9 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
            if (v1_9 != 0) {
                v2 = v1_9.tvListener;
            }
            com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(this, v2, ep3.ic_record_listening_stop);
            this.startPlay();
            return;
        }
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setListener$lambda$1(p0);
    }

    public static synthetic void s(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.RecordSoundActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        p0.checkPermissions();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.timbre.RecordSoundActivity p2)
    {
        androidx.lifecycle.MutableLiveData v0_0 = p2.voicePath;
        if ((v0_0 == null) || (v0_0.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) p2.viewModel());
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

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.RecordSoundActivity p3, com.yunke.module_api.bean.TimbreBean p4)
    {
        if (p4 != null) {
            android.content.Context v0 = p3.getContext();
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putSerializable("timbreBean", p4);
            ee.z(v0, "/App/TrialListeningActivity", v1_1, v0);
        }
        p3.finish();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, Boolean p1)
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

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, String p1)
    {
        p0.voicePath = p1;
        return kotlin.Unit.INSTANCE;
    }

    private final void startPlay()
    {
        oz4.f(this.voicePath, new bt3(this, 0));
        return;
    }

    private static final kotlin.Unit startPlay$lambda$0(com.yunke.aioutbound.view.timbre.RecordSoundActivity p3)
    {
        int v1_2;
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) p3.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvListener;
        }
        com.yunke.lib_common.text.TextViewUtil.INSTANCE.setTextTopImage(p3, v1_2, ep3.ic_record_listening_start);
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setListener$lambda$2(p0);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.timbre.RecordSoundActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.RecordSoundActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public void initData()
    {
        com.yunke.aioutbound.view.window.UploadDialog v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            android.content.Context v1_4 = this.getString(com.yunke.lib_common.R$string.record_the_sound);
            v1_4.getClass();
            v0_0.setTitleText(v1_4);
        }
        it3 v2_2 = this.getToolBarView();
        if (v2_2 != null) {
            eb3 v3_0 = this.getString(com.yunke.lib_common.R$string.submit);
            v3_0.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2_2, v3_0, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
        }
        com.yunke.aioutbound.view.window.UploadDialog v0_4 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v0_4 != null) {
            v0_4.loadData(this);
        }
        android.content.Context v1_2 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v1_2 != null) {
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new it3(2, 0), new eb3(v1_2, 4), 0, 0, 0, 0, 0, 124, 0);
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
        dt3 v1_14;
        com.yunke.module_base.view.activity.view.AppToolBarView v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        dt3 v1_7 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_7 == null) {
            v1_14 = 0;
        } else {
            v1_14 = v1_7.tvRecord;
        }
        dt3 v1_2;
        v0_0.setOnTouchListener(v1_14, new bt3(this, 1));
        dt3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvUploadFile;
        }
        dt3 v1_6;
        v0_0.setOnTouchListener(v1_2, new bt3(this, 2));
        dt3 v1_5 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.tvCallRecord;
        }
        v0_0.setOnTouchListener(v1_6, new bt3(this, 3));
        dt3 v1_9 = ((com.yunke.aioutbound.databinding.ActivityRecordSoundBinding) this.viewBinding());
        if (v1_9 != null) {
            v2 = v1_9.tvListener;
        }
        v0_0.setOnTouchListener(v2, new bt3(this, 4));
        com.yunke.module_base.view.activity.view.AppToolBarView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuListener(new dt3(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.a;
            if (v0_11 != null) {
                v0_11.observe(this, new l32(26, new at3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(26, new at3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.c;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(26, new at3(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.timbre.RecordSoundViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(26, new at3(this, 3)));
            }
        }
        return;
    }
}
