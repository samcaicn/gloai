package com.yunke.aioutbound.view.reproduction;
public final class ReproductionActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private com.yunke.module_base.view.dialog.MessageDialog cloneMsg;
    private java.util.ArrayList mModeList;
    private java.util.ArrayList mStringList;
    private int modePosition;
    private String recordPath;

    public ReproductionActivity()
    {
        this.mModeList = new java.util.ArrayList();
        this.mStringList = new java.util.ArrayList();
        this.recordPath = "";
        return;
    }

    public static final synthetic void access$setConfirm(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        p0.setConfirm();
        return;
    }

    public static final synthetic void access$setModePosition$p(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0, int p1)
    {
        p0.modePosition = p1;
        return;
    }

    public static final synthetic void access$setRecordPath$p(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0, String p1)
    {
        p0.recordPath = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityReproductionBinding access$viewBinding(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.reproduction.ReproductionViewModel access$viewModel(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return ((com.yunke.aioutbound.view.reproduction.ReproductionViewModel) p0.viewModel());
    }

    private final void addRecord()
    {
        com.yunke.aioutbound.view.record.dialog.RecordDialog v0_1 = new com.yunke.aioutbound.view.record.dialog.RecordDialog(this.getContext());
        v0_1.show();
        v0_1.setupFullScreenWindow();
        v0_1.a = new mq3(this, 2);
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

    private final void clone()
    {
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setListener$lambda$1(p0);
    }

    private final void play()
    {
        oz4.d(this.recordPath);
        return;
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.reproduction.ReproductionActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void setConfirm()
    {
        int v0_1 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v0_1 != 0) {
            int v0_5 = v0_1.btSelect;
            if (v0_5 != 0) {
                String v1_7 = this.mStringList.get(this.modePosition);
                StringBuilder v2_1 = new StringBuilder("已选择 <");
                v2_1.append(v1_7);
                v2_1.append("> 声音 换一个");
                v0_5.setText(v2_1.toString());
            }
        }
        int v0_3 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v0_3 != 0) {
            int v0_4 = v0_3.btConfirm;
            if (v0_4 != 0) {
                String v1_3 = this.mStringList.get(this.modePosition);
                StringBuilder v2_4 = new StringBuilder("开始克隆 <");
                v2_4.append(v1_3);
                v2_4.append("> 声音 ");
                v0_4.setText(v2_4.toString());
            }
        }
        android.widget.Button v4_2 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v4_2 != null) {
            android.widget.Button v4_3 = v4_2.btConfirm;
            if (v4_3 != null) {
                v4_3.setVisibility(0);
            }
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        p0.checkPermissions();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        p0.play();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        p0.show();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.reproduction.ReproductionActivity p0)
    {
        p0.clone();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.reproduction.ReproductionActivity p8, java.util.List p9)
    {
        p9.getClass();
        if (!((java.util.Collection) p9).isEmpty()) {
            p8.mModeList.addAll(((java.util.Collection) p9));
            java.util.ArrayList v9_2 = p8.mModeList;
            java.util.ArrayList v0_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v9_2));
            int v1_1 = v9_2.size();
            int v2_0 = 0;
            int v3 = 0;
            while (v3 < v1_1) {
                boolean v4_0 = v9_2.get(v3);
                v3++;
                int v5 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                boolean v4_1 = ((com.yunke.module_api.bean.ModelBean) v4_0);
                p8.mStringList.add(v4_1.getSubject());
                if (kotlin.jvm.internal.Intrinsics.areEqual("李豹", v4_1.getSubject())) {
                    p8.modePosition = v2_0;
                    p8 = p8.setConfirm();
                }
                v0_0.add(kotlin.Unit.INSTANCE);
                v2_0 = v5;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.reproduction.ReproductionActivity p2, String p3)
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_0 = p2.cloneMsg;
        if ((v0_0 == null) || (v0_0.isShowing() != 1)) {
            com.yunke.module_base.view.dialog.MessageDialog v0_2 = p2.cloneMsg;
            if (v0_2 != null) {
                com.yunke.module_base.view.dialog.MessageDialog v0_3 = v0_2.onShow();
                if (v0_3 != null) {
                    String v1_1 = p2.getString(com.yunke.lib_common.R$string.sound_cloning);
                    v1_1.getClass();
                    v0_3.setTitle(v1_1);
                }
            }
        }
        kotlin.Unit v2_1 = p2.cloneMsg;
        if (v2_1 != null) {
            v2_1.setContent(p3);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void show()
    {
        String v0_0 = this.mStringList;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            String v0_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v0_4.show();
            v0_4.c(this.mStringList, this.modePosition);
            v0_4.b = new au3(this, 1);
            return;
        } else {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this, "没有克隆数据", 0, 4, 0);
            android.widget.Button v9_2 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
            if (v9_2 != null) {
                android.widget.Button v9_3 = v9_2.btConfirm;
                if (v9_3 != null) {
                    v9_3.setText("没有克隆数据");
                }
            }
            return;
        }
    }

    public void initData()
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.module_base.view.dialog.MessageDialog v0_11 = this.getToolBarView();
        if (v0_11 != null) {
            kotlinx.coroutines.CoroutineDispatcher v2_0 = this.getString(com.yunke.lib_common.R$string.sound_library);
            v2_0.getClass();
            v0_11.setTitleText(v2_0);
        }
        com.yunke.module_base.view.dialog.MessageDialog v0_2 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.module_base.view.dialog.MessageDialog v0_3 = v0_2.btPlay;
            if (v0_3 != null) {
                v0_3.setVisibility(8);
            }
        }
        com.yunke.module_base.view.dialog.MessageDialog v0_5 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v0_5 != null) {
            com.yunke.module_base.view.dialog.MessageDialog v0_6 = v0_5.btSubmit;
            if (v0_6 != null) {
                v0_6.setVisibility(8);
            }
        }
        com.yunke.module_base.view.dialog.MessageDialog v0_8 = ((com.yunke.aioutbound.view.reproduction.ReproductionViewModel) this.viewModel());
        if (v0_8 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_8), kotlinx.coroutines.Dispatchers.getIO(), 0, new nv3(v0_8, 0), 2, 0);
        }
        this.cloneMsg = new com.yunke.module_base.view.dialog.MessageDialog(this.getContext());
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        mv3 v1_14;
        com.yunke.module_base.view.dialog.MessageDialog v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        mv3 v1_7 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        android.widget.Button v2 = 0;
        if (v1_7 == null) {
            v1_14 = 0;
        } else {
            v1_14 = v1_7.tvRecord;
        }
        mv3 v1_2;
        v0_0.setOnTouchListener(v1_14, new kv3(this, 0));
        mv3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.btPlay;
        }
        mv3 v1_6;
        v0_0.setOnTouchListener(v1_2, new kv3(this, 1));
        mv3 v1_5 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.btSelect;
        }
        v0_0.setOnTouchListener(v1_6, new kv3(this, 2));
        mv3 v1_9 = ((com.yunke.aioutbound.databinding.ActivityReproductionBinding) this.viewBinding());
        if (v1_9 != null) {
            v2 = v1_9.btConfirm;
        }
        v0_0.setOnTouchListener(v2, new kv3(this, 3));
        com.yunke.module_base.view.dialog.MessageDialog v0_1 = this.cloneMsg;
        if (v0_1 != null) {
            v0_1.setOnClickListener(new mv3(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.reproduction.ReproductionViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.b;
            if (v0_5 != null) {
                v0_5.observe(this, new l32(27, new lv3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.reproduction.ReproductionViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(27, new lv3(this, 1)));
            }
        }
        return;
    }
}
