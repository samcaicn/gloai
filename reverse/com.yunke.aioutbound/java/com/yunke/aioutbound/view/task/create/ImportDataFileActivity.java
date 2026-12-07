package com.yunke.aioutbound.view.task.create;
public final class ImportDataFileActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private final u7 fileChooserLauncher;
    private final com.yunke.aioutbound.dialog.FilterDialog[] filterDialogHolder;
    private final java.util.List filterList;
    private com.yunke.module_api.bean.PhotoListBean pendingResult;
    private android.net.Uri selectedUri;

    public ImportDataFileActivity()
    {
        this.filterList = new java.util.ArrayList();
        u7 v0_4 = new com.yunke.aioutbound.dialog.FilterDialog[1];
        this.filterDialogHolder = v0_4;
        u7 v0_1 = this.registerForActivityResult(new t7(2), new de(this, 10));
        v0_1.getClass();
        this.fileChooserLauncher = v0_1;
        return;
    }

    public static final synthetic com.yunke.module_api.bean.PhotoListBean access$getPendingResult$p(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return p0.pendingResult;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.ImportDataFileViewModel access$viewModel(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return ((com.yunke.aioutbound.view.task.create.ImportDataFileViewModel) p0.viewModel());
    }

    private static final void fileChooserLauncher$lambda$0(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p2, androidx.activity.result.ActivityResult p3)
    {
        if (p3.a == -1) {
            android.widget.TextView v3_6 = p3.b;
            if (v3_6 != null) {
                android.widget.TextView v3_7 = v3_6.getData();
                if (v3_7 != null) {
                    p2.selectedUri = v3_7;
                    android.widget.TextView v3_1 = v3_7.getLastPathSegment();
                    if (v3_1 == null) {
                        v3_1 = p2.getString(com.yunke.lib_common.R$string.select_file);
                        v3_1.getClass();
                    }
                    int v0_2 = ((com.yunke.aioutbound.databinding.ActivityImportDataFileBinding) p2.viewBinding());
                    if (v0_2 != 0) {
                        int v0_3 = v0_2.tvSelectFile;
                        if (v0_3 != 0) {
                            v0_3.setText(v3_1);
                        }
                    }
                    android.widget.TextView v3_4 = ((com.yunke.aioutbound.databinding.ActivityImportDataFileBinding) p2.viewBinding());
                    if (v3_4 != null) {
                        android.widget.TextView v3_5 = v3_4.tvFileHint;
                        if (v3_5 != null) {
                            v3_5.setText(p2.getString(com.yunke.lib_common.R$string.support_file_formats));
                        }
                    }
                }
            }
        }
        return;
    }

    private final com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding filterEntryBinding()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityImportDataFileBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.filterEntry;
        }
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.ImportDataFileActivity.setListener$lambda$1$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.ImportDataFileActivity.setListener$lambda$2(p0);
    }

    public static synthetic void n(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.task.create.ImportDataFileActivity.fileChooserLauncher$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0, com.yunke.module_api.bean.PhotoListBean p1)
    {
        return com.yunke.aioutbound.view.task.create.ImportDataFileActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.ImportDataFileActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.ImportDataFileActivity.setListener$lambda$0(p0);
    }

    private final void refreshFilterEntry()
    {
        ob3.c(this.filterEntryBinding(), this.filterList);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p1)
    {
        p1.fileChooserLauncher.a(com.yunke.lib_common.manage.FileManage.INSTANCE.openFile());
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p4)
    {
        ob3.d(p4, p4.filterList, p4.filterDialogHolder, new ws1(p4, 3));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1$0(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p0)
    {
        p0.refreshFilterEntry();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p7)
    {
        androidx.lifecycle.MutableLiveData v0_0 = p7.selectedUri;
        if (v0_0 != null) {
            String v7_4 = ((com.yunke.aioutbound.view.task.create.ImportDataFileViewModel) p7.viewModel());
            if (v7_4 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_4), kotlinx.coroutines.Dispatchers.getIO(), 0, new ys1(v7_4, v0_0, 0), 2, 0);
            }
        } else {
            androidx.lifecycle.MutableLiveData v0_2 = ((com.yunke.aioutbound.view.task.create.ImportDataFileViewModel) p7.viewModel());
            if (v0_2 != null) {
                androidx.lifecycle.MutableLiveData v0_3 = v0_2.getToastLd();
                if (v0_3 != null) {
                    v0_3.postValue(p7.getString(com.yunke.lib_common.R$string.please_select_import_file));
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.create.ImportDataFileActivity p2, com.yunke.module_api.bean.PhotoListBean p3)
    {
        if (p3 != null) {
            p2.pendingResult = p3;
            com.yunke.aioutbound.dialog.PhoneTotalDialog v0_1 = new com.yunke.aioutbound.dialog.PhoneTotalDialog(p2);
            v0_1.a = new xs1(p2);
            v0_1.setWindow();
            v0_1.d(p3);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public void initData()
    {
        java.util.List v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            java.util.ArrayList v1_3 = this.getString(com.yunke.lib_common.R$string.import_data_files);
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        java.util.List v0_4 = this.getToolBarView();
        if (v0_4 != null) {
            v0_4.setAddResource(0);
        }
        java.util.List v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(0);
        }
        this.filterList.clear();
        this.filterList.addAll(ob3.b(this));
        this.refreshFilterEntry();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        ws1 v1_8;
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        ws1 v1_7 = ((com.yunke.aioutbound.databinding.ActivityImportDataFileBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.fileSelectLayout;
        }
        ws1 v1_1;
        v0.setOnClickListener(v1_8, new ws1(this, 0));
        ws1 v1_0 = this.filterEntryBinding();
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getRoot();
        }
        v0.setOnClickListener(v1_1, new ws1(this, 1));
        ws1 v1_4 = ((com.yunke.aioutbound.databinding.ActivityImportDataFileBinding) this.viewBinding());
        if (v1_4 != null) {
            v2 = v1_4.tvConfirm;
        }
        v0.setOnTouchListener(v2, new ws1(this, 2));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.ImportDataFileViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(10, new bv0(this, 16)));
            }
        }
        return;
    }
}
