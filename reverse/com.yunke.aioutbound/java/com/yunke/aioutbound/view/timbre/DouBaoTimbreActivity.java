package com.yunke.aioutbound.view.timbre;
public final class DouBaoTimbreActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final u7 audioClipLauncher;
    private final u7 fileChooserLauncher;
    public int mCallType;
    private com.yunke.module_api.bean.TimbreBean mCurrTimbreBean;
    public String mTitle;
    private String mVoicePath;
    private String savedStyle;

    public DouBaoTimbreActivity()
    {
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.mTitle = "";
        u7 v0_1 = this.registerForActivityResult(new t7(2), new s71(this, 0));
        v0_1.getClass();
        this.audioClipLauncher = v0_1;
        u7 v0_4 = this.registerForActivityResult(new t7(2), new s71(this, 1));
        v0_4.getClass();
        this.fileChooserLauncher = v0_4;
        return;
    }

    public static synthetic void A(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.audioClipLauncher$lambda$0(p0, p1);
        return;
    }

    public static final synthetic com.yunke.module_base.view.adapter.BaseAdapter access$getMAdapter(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return p0.getMAdapter();
    }

    public static final synthetic String access$getTAG(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return p0.getTAG();
    }

    public static final synthetic void access$openCloneMethodDialog(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, int p1)
    {
        p0.openCloneMethodDialog(p1);
        return;
    }

    public static final synthetic void access$setListening(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        p0.setListening();
        return;
    }

    public static final synthetic void access$setMVoicePath$p(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, String p1)
    {
        p0.mVoicePath = p1;
        return;
    }

    public static final synthetic void access$setSavedStyle$p(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, String p1)
    {
        p0.savedStyle = p1;
        return;
    }

    public static final synthetic void access$showSpeakingStyleDialog(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        p0.showSpeakingStyleDialog();
        return;
    }

    private static final void audioClipLauncher$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p3, androidx.activity.result.ActivityResult p4)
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
                    p3.mVoicePath = v4_2;
                    p3.setListening();
                }
            }
        }
        return;
    }

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p6, androidx.activity.result.ActivityResult p7)
    {
        if (p7.a == -1) {
            android.net.Uri v7_1 = p7.b;
            if (v7_1 != null) {
                android.net.Uri v7_2 = v7_1.getData();
                if (v7_2 != null) {
                    com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v6_1 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) p6.viewModel());
                    if (v6_1 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new b81(v6_1, v7_2, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    private final boolean isTantanVoicePage()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(this.mCallType), com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode());
    }

    public static synthetic void o(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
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
        v0_1.a = new r71(this, 3);
        v0_1.b = new r71(this, 0);
        v0_1.c = new r71(this, 1);
        return;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        p0.showCloneRecordDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$1(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        p0.uploadFile();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit openCloneMethodDialog$lambda$2(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        p0.openCallRecordList();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit p(com.yunke.module_api.bean.TimbreBean p0, com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p1, int p2)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.playRecord$lambda$0(p0, p1, p2);
    }

    private final void playRecord(com.yunke.module_api.bean.TimbreBean p4, int p5)
    {
        if (!p4.isPlaying()) {
            if (p4.isAudioAvailable()) {
                com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.stopPlay$default(this, 0, p5, 1, 0);
                String v0_1 = p4.getUrl();
                ls0 v2_1 = new ls0(p5, 1, p4, this);
                t70 v3_1 = new t70;
                v3_1(29);
                oz4.e(v0_1, v2_1, v3_1);
                return;
            } else {
                return;
            }
        } else {
            this.stopPlay(p4, p5);
            return;
        }
    }

    private static final kotlin.Unit playRecord$lambda$0(com.yunke.module_api.bean.TimbreBean p2, com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p3, int p4)
    {
        if (p2.getEndTime() <= 0) {
            int v0_5;
            int v0_4 = oz4.d;
            if (v0_4 == 0) {
                v0_5 = 0;
            } else {
                v0_5 = v0_4.getDuration();
            }
            p2.setEndTime((v0_5 / 1000));
        }
        qc3.a.b(p2.getEndTime());
        qc3.c = new lj0(p2, p3, p4, 2);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit playRecord$lambda$1(boolean p0)
    {
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, String p1, String p2)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setListening$lambda$0(p0, p1, p2);
    }

    public static synthetic kotlin.Unit r(boolean p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.playRecord$lambda$1(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.openCloneMethodDialog$lambda$0(p0);
    }

    private final void selectVoice(int p6, com.yunke.module_api.bean.TimbreBean p7)
    {
        if (!p7.getPendingClone()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(this.mCallType), com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = com.yunke.lib_common.util.SharedManage.INSTANCE;
                v0_2.putString("glm_text_voice_type", p7.getVoiceId());
                v0_2.putString("doubao_voice_type", p7.getVoiceId());
            } else {
                com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_4 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
                if (v0_4 != null) {
                    v0_4.e(p7.getVoiceId(), p7.getName());
                }
            }
            p7.setCallType(this.mCallType);
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_doubao_voice").postLiveData(p7);
        } else {
            java.util.Iterator v7_2 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
            if (v7_2 != null) {
                java.util.Iterator v7_3 = v7_2.getToastLd();
                if (v7_3 != null) {
                    v7_3.postValue(this.getString(com.yunke.lib_common.R$string.no_clone_tips));
                }
            }
        }
        java.util.Iterator v7_6 = ((Iterable) this.getMAdapter().getList());
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v7_6));
        java.util.Iterator v7_7 = v7_6.iterator();
        int v2_3 = 0;
        while (v7_7.hasNext()) {
            com.yunke.module_api.bean.TimbreBean v3_1 = v7_7.next();
            int v4 = (v2_3 + 1);
            if (v2_3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v2_4;
            if (p6 != v2_3) {
                v2_4 = 0;
            } else {
                v2_4 = 1;
            }
            ((com.yunke.module_api.bean.TimbreBean) v3_1).setSelected(v2_4);
            v0_12.add(kotlin.Unit.INSTANCE);
            v2_3 = v4;
        }
        this.getMAdapter().notifyDataSetChanged();
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p2)
    {
        com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.showCloneMethodDialog$default(p2, 0, 1, 0);
        return kotlin.Unit.INSTANCE;
    }

    private final void setListening()
    {
        String v0_0 = this.getTAG();
        v0_0.getClass();
        ec4.w("试听setListening  path=", this.mVoicePath, v0_0);
        String v0_4 = this.mVoicePath;
        if ((v0_4 == null) || (v0_4.length() <= 0)) {
            androidx.lifecycle.MutableLiveData v5_2 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
            if (v5_2 != null) {
                androidx.lifecycle.MutableLiveData v5_3 = v5_2.getToastLd();
                if (v5_3 != null) {
                    v5_3.postValue("The audio file is empty");
                }
            }
            return;
        } else {
            String v0_3 = new com.yunke.aioutbound.view.dialog.DouDouTrialListeningDialog(this.getContext());
            v0_3.show();
            v0_3.setupFullScreenWindow();
            String v2_0 = this.mCurrTimbreBean;
            v0_3.e = this.mVoicePath;
            qh v1_4 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) v0_3.getMViewBinding());
            String v3 = "";
            if (v1_4 != null) {
                qh v1_5 = v1_4.etName;
                if (v1_5 != null) {
                    String v4;
                    if (v2_0 == null) {
                        v4 = "";
                    } else {
                        v4 = v2_0.getName();
                        if (v4 == null) {
                        }
                    }
                    v1_5.setText(v4);
                }
            }
            qh v1_7 = ((com.yunke.aioutbound.databinding.DialogDoudouTrialListeningBinding) v0_3.getMViewBinding());
            if (v1_7 != null) {
                qh v1_8 = v1_7.etRemark;
                if (v1_8 != null) {
                    if (v2_0 != null) {
                        String v2_2 = v2_0.getRemark();
                        if (v2_2 != null) {
                            v3 = v2_2;
                        }
                    }
                    v1_8.setText(v3);
                }
            }
            v0_3.f = new qh(this, 11);
            return;
        }
    }

    private static final kotlin.Unit setListening$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p13, String p14, String p15)
    {
        p14.getClass();
        p15.getClass();
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v2_1 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) p13.viewModel());
        if (v2_1 != null) {
            int v6;
            android.content.Context v0_3 = p13.mCurrTimbreBean;
            n81 v1_1 = 0;
            if (v0_3 == null) {
                v6 = 0;
            } else {
                v6 = v0_3.getVoiceId();
            }
            String v3 = p13.mVoicePath;
            v3.getClass();
            p14.getClass();
            p15.getClass();
            v3.getClass();
            kotlinx.coroutines.CoroutineScope v13_1 = v2_1.getShowLoading();
            android.content.Context v0_1 = v2_1.getContext();
            if (v0_1 != null) {
                v1_1 = v0_1.getString(com.yunke.lib_common.R$string.voice_clone_saving);
            }
            v13_1.postValue(v1_1);
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v2_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new n81(v2_1, v3, p14, p15, v6, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.getMAdapter().setList(p2);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p1, String p2)
    {
        if ((p2 != null) && (p2.length() != 0)) {
            p1.mVoicePath = p2;
            p1.setListening();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p3, com.yunke.module_api.bean.TimbreBean p4)
    {
        p4.setCallType(p3.mCallType);
        android.content.Context v0_1 = p3.getContext();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("title", p3.getString(com.yunke.lib_common.R$string.doubao_ai_voice));
        v1_1.putSerializable("timbreBean", p4);
        ee.z(v0_1, "/App/TrialListeningActivity", v1_1, v0_1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, Boolean p1)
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

    private final void showCloneMethodDialog(com.yunke.module_api.bean.TimbreBean p5)
    {
        t71 v1_2;
        this.mCurrTimbreBean = p5;
        if (p5 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = p5.getAvailableTrainingTimes();
        }
        if (v1_2 != null) {
            t71 v1_17 = p5.getAvailableTrainingTimes();
            v1_17.getClass();
            if (v1_17.intValue() <= 0) {
                int v5_5 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
                t71 v1_19 = this.getString(com.yunke.lib_common.R$string.tip_title);
                v1_19.getClass();
                v5_5.setTitle(v1_19).setContent(this.getString(com.yunke.lib_common.R$string.clone_times_used_up)).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(0);
                return;
            }
        }
        int v5_2;
        if (p5 == 0) {
            v5_2 = 15;
        } else {
            int v5_1 = p5.getAvailableTrainingTimes();
            if (v5_1 == 0) {
            } else {
                v5_2 = v5_1.intValue();
            }
        }
        com.yunke.module_base.view.dialog.MessageDialog v0_2 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if ((v0_2 == null) || (v0_2.e != 1)) {
            this.openCloneMethodDialog(v5_2);
            return;
        } else {
            com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext()).onShow();
            t71 v1_5 = this.getString(com.yunke.lib_common.R$string.tip_title);
            v1_5.getClass();
            com.yunke.module_base.view.dialog.MessageDialog v0_7 = v0_6.setTitle(v1_5);
            t71 v1_7 = this.getString(com.yunke.lib_common.R$string.clone_override_warning);
            String v2_1 = this.getString(com.yunke.lib_common.R$string.clone_override_warning_couont, new Object[] {Integer.valueOf(v5_2)}));
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append(v1_7);
            v3_3.append("\n");
            v3_3.append(v2_1);
            v0_7.setContent(v3_3.toString()).setConfirm(this.getString(com.yunke.lib_common.R$string.confirm)).setCancel(this.getString(com.yunke.lib_common.R$string.cancel)).setOnClickListener(new t71(this, v5_2));
            return;
        }
    }

    public static synthetic void showCloneMethodDialog$default(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.showCloneMethodDialog(p1);
        return;
    }

    private final void showCloneRecordDialog()
    {
        cs2 v1_0;
        com.yunke.aioutbound.view.dialog.CloneRecordDialog v0_1 = new com.yunke.aioutbound.view.dialog.CloneRecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        cs2 v1_6 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v1_6 == null) {
            v1_0 = 0;
        } else {
            cs2 v1_1 = v1_6.getContext();
            if (v1_1 != null) {
                v1_0 = v1_1.getString(com.yunke.lib_common.R$string.clone_content_tip);
                if (v1_0 != null) {
                    v0_1.c(v1_0);
                    v0_1.k = new cs2(this, 13);
                    return;
                }
            }
            v1_0 = "";
        }
        v0_1.c(v1_0);
        v0_1.k = new cs2(this, 13);
        return;
    }

    private final void showSpeakingStyleDialog()
    {
        String v0_3;
        String v0_0 = this.savedStyle;
        if ((v0_0 == null) || (v0_0.length() <= 0)) {
            String v0_12 = tm2.t(this.mCallType);
            if (v0_12 != null) {
                u71 v1_0 = v0_12.getVoiceConfig();
                if (v1_0 == null) {
                    v0_3 = 0;
                } else {
                    String v0_2 = v1_0.getByWorkModel(v0_12.getWorkModel());
                    if (v0_2 == null) {
                    } else {
                        v0_3 = v0_2.getSpeechStyle();
                    }
                }
                if (v0_3 != null) {
                    this.savedStyle = v0_3;
                    String v0_7 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
                    u71 v1_3 = this.getString(com.yunke.lib_common.R$string.speaking_style);
                    v1_3.getClass();
                    v0_7.setTitle(v1_3).setHide(this.getString(com.yunke.lib_common.R$string.please_input_speaking_style)).setContent(this.savedStyle).setOnClickListener(new u71(this));
                    return;
                }
            }
            v0_3 = "";
        } else {
            v0_3 = this.savedStyle;
        }
        this.savedStyle = v0_3;
        v0_7 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
        v1_3 = this.getString(com.yunke.lib_common.R$string.speaking_style);
        v1_3.getClass();
        v0_7.setTitle(v1_3).setHide(this.getString(com.yunke.lib_common.R$string.please_input_speaking_style)).setContent(this.savedStyle).setOnClickListener(new u71(this));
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

    public static synthetic void stopPlay$default(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 0;
        }
        p0.stopPlay(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void uploadFile()
    {
        android.content.Intent v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "上传文件不检查权限,直接打开文件管理");
        this.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openAudio());
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.openCloneMethodDialog$lambda$1(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit z(com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity p0)
    {
        return com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.openCloneMethodDialog$lambda$2(p0);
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
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v0_7 = this.getToolBarView();
        if (v0_7 != null) {
            v0_7.setTitleText(this.mTitle);
        }
        if (!this.isTantanVoicePage()) {
            android.content.Context v1_0 = this.getToolBarView();
            if (v1_0 != null) {
                int v2_0 = this.getString(com.yunke.lib_common.R$string.speaking_style);
                v2_0.getClass();
                com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v1_0, v2_0, 0, 0, 6, 0);
            }
        }
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v0_4 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        android.content.Context v1_3 = ((com.yunke.aioutbound.databinding.ActivityTimbreBinding) this.viewBinding());
        if (v1_3 != null) {
            android.content.Context v1_4 = v1_3.recyclerView;
            if (v1_4 != null) {
                ee.x(v0_4, 0, v0_4, 0, v1_4);
            }
        }
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v0_6 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v0_6 != null) {
            android.content.Context v1_6 = this.getContext();
            int v7_1 = this.mCallType;
            v1_6.getClass();
            v0_6.i = v7_1;
            v0_6.loadData(v1_6);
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
        String v12_4 = p12.getId();
        if (v12_4 != jo3.ibPlay) {
            if (v12_4 != jo3.tvDownload) {
                if (v12_4 != jo3.tvClone) {
                    com.yunke.aioutbound.view.timbre.DouBaoTimbreActivity.stopPlay$default(this, 0, p13, 1, 0);
                    this.selectVoice(p13, p14);
                    return;
                } else {
                    this.showCloneMethodDialog(p14);
                    return;
                }
            } else {
                if (p14.getUrl().length() > 0) {
                    com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel v4_1 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
                    if (v4_1 != null) {
                        String v1 = p14.getUrl();
                        v1.getClass();
                        v4_1.getShowLoading().postValue("Download...");
                        String v2 = a65.a(com.yunke.lib_common.file.FileUtil.INSTANCE.getDownloadPath(), "/克隆音色");
                        String v3 = com.yunke.lib_http.download.DownloadUtil.INSTANCE.extractPureFileName(v1);
                        kotlinx.coroutines.CoroutineScope v11_6 = v4_1.getTAG();
                        v11_6.getClass();
                        String v12_8 = new StringBuilder("下载音色文件 sdPath=");
                        v12_8.append(v2);
                        v12_8.append("  fileName=");
                        v12_8.append(v3);
                        com.yunke.lib_common.util.LogUtil.w(v11_6, v12_8.toString());
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v4_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new y71(v1, v2, v3, v4_1, 0), 2, 0);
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
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_4, new r71(this, 2));
        if (!this.isTantanVoicePage()) {
            com.yunke.module_base.view.activity.view.AppToolBarView v0_2 = this.getToolBarView();
            if (v0_2 != null) {
                v0_2.setMenuListener(new b0(this, 11));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_6 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v0_6 != null) {
            androidx.lifecycle.MutableLiveData v0_11 = v0_6.a;
            if (v0_11 != null) {
                v0_11.observe(this, new z(22, new q71(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new z(22, new q71(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_5 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v0_5 != null) {
            androidx.lifecycle.MutableLiveData v0_7 = v0_5.b;
            if (v0_7 != null) {
                v0_7.observe(this, new z(22, new q71(this, 2)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_9 = ((com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel) this.viewModel());
        if (v0_9 != null) {
            androidx.lifecycle.MutableLiveData v0_10 = v0_9.d;
            if (v0_10 != null) {
                v0_10.observe(this, new z(22, new q71(this, 3)));
            }
        }
        return;
    }
}
