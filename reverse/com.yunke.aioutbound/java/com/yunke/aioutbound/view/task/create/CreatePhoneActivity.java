package com.yunke.aioutbound.view.task.create;
public final class CreatePhoneActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private static final int CAMERA_AND_STORAGE_PERMISSION_REQUEST_CODE = 101;
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 100;
    public static final op0 Companion;
    private static final String[] REQUIRED_PERMISSIONS;
    private final java.util.List dataList;
    private final com.yunke.aioutbound.dialog.FilterDialog[] filterDialogHolder;
    private final java.util.List filterList;
    private rc0 mCameraUtils;
    private com.yunke.aioutbound.view.task.create.CreatePhoneAdapter mCreatePhoneAdapter;
    private com.yunke.aioutbound.dialog.DataListDialog mDialog;
    private java.util.ArrayList phoneList;
    public String title;

    static CreatePhoneActivity()
    {
        String[] v0_2;
        com.yunke.aioutbound.view.task.create.CreatePhoneActivity.Companion = new op0();
        if (android.os.Build$VERSION.SDK_INT < 33) {
            v0_2 = new String[2];
            v0_2[0] = "android.permission.CAMERA";
            v0_2[1] = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            v0_2 = new String[1];
            v0_2[0] = "android.permission.CAMERA";
        }
        com.yunke.aioutbound.view.task.create.CreatePhoneActivity.REQUIRED_PERMISSIONS = v0_2;
        return;
    }

    public CreatePhoneActivity()
    {
        String v0_4 = new com.yunke.aioutbound.dialog.FilterDialog[1];
        this.filterDialogHolder = v0_4;
        this.dataList = new java.util.ArrayList();
        this.filterList = new java.util.ArrayList();
        this.phoneList = new java.util.ArrayList();
        this.title = "";
        return;
    }

    public static final synthetic com.yunke.aioutbound.dialog.DataListDialog access$getMDialog$p(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        return p0.mDialog;
    }

    public static final synthetic void access$importPhone(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        p0.importPhone();
        return;
    }

    public static final synthetic void access$showSwitch(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        p0.showSwitch();
        return;
    }

    public static final synthetic void access$uploadFile(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0, jz0 p1)
    {
        p0.uploadFile(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding access$viewBinding(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) p0.viewBinding());
    }

    private final void checkCameraPermission()
    {
        String[] v0_0 = com.yunke.aioutbound.view.task.create.CreatePhoneActivity.REQUIRED_PERMISSIONS;
        np0 v1_2 = new java.util.ArrayList();
        String v2_1 = v0_0.length;
        int v4 = 0;
        while (v4 < v2_1) {
            String v5 = v0_0[v4];
            if (af2.m(this, v5) != 0) {
                v1_2.add(v5);
            }
            v4++;
        }
        if (!v1_2.isEmpty()) {
            String[] v0_1 = this.getTAG();
            v0_1.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_1, "checkCameraPermission   没有拍照权限");
            String[] v0_2 = new String[0];
            af2.e0(this, ((String[]) v1_2.toArray(v0_2)), 100);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.i("checkCameraPermission", "有权限");
            String[] v0_6 = this.mCameraUtils;
            if (v0_6 != null) {
                v0_6.f(new np0(this, 0));
            }
            return;
        }
    }

    private static final kotlin.Unit checkCameraPermission$lambda$1(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p2, java.io.File p3)
    {
        p3.getClass();
        String v0 = p2.getTAG();
        v0.getClass();
        ec4.w("拍照返回 availablePath=", p3.getAbsolutePath(), v0);
        p2.startCrop();
        return kotlin.Unit.INSTANCE;
    }

    private final com.yunke.aioutbound.databinding.LayoutPhoneFilterEntryBinding filterEntryBinding()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.filterEntry;
        }
    }

    private final void importPhone()
    {
        this.onBackPressed();
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_phone_list").postLiveData(this.phoneList);
        return;
    }

    private final boolean isPhoto()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(this.title, this.getString(com.yunke.lib_common.R$string.photo_identification_number));
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.setListener$lambda$0$0(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0, java.io.File p1)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.checkCameraPermission$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.setListener$lambda$1(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0, com.yunke.module_api.bean.PhotoListBean p1)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.CreatePhoneActivity.setListener$lambda$0(p0);
    }

    private final void refreshFilterEntry()
    {
        ob3.c(this.filterEntryBinding(), this.filterList);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p4)
    {
        ob3.d(p4, p4.filterList, p4.filterDialogHolder, new mp0(p4, 2));
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$0$0(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p0)
    {
        p0.refreshFilterEntry();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p10)
    {
        if (!p10.isPhoto()) {
            com.yunke.aioutbound.view.task.create.CreatePhoneViewModel v0_2 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) p10.viewModel());
            if (v0_2 != null) {
                String v10_3;
                String v10_6 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) p10.viewBinding());
                if (v10_6 == null) {
                    v10_3 = 0;
                } else {
                    String v10_1 = v10_6.etInput;
                    if (v10_1 == null) {
                    } else {
                        String v10_2 = v10_1.getText();
                        if (v10_2 == null) {
                        } else {
                            v10_3 = v10_2.toString();
                        }
                    }
                }
                int v3_1;
                androidx.lifecycle.MutableLiveData v2 = v0_2.getShowLoading();
                int v3_0 = v0_2.getContext();
                if (v3_0 == 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = v3_0.getString(com.yunke.lib_common.R$string.importing);
                }
                v2.postValue(v3_1);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new rp0(v0_2, v10_3, 0), 2, 0);
            }
        } else {
            p10.importPhone();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p6, com.yunke.module_api.bean.PhotoListBean p7)
    {
        p6.phoneList.clear();
        if (p7 != null) {
            String v0_6 = p7.getCustomerList();
            if (v0_6 != null) {
                String v0_8 = ((Iterable) v0_6);
                android.widget.EditText v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_8));
                String v0_1 = v0_8.iterator();
                while (v0_1.hasNext()) {
                    String v2_4 = ((com.yunke.module_api.bean.PhoneBean) v0_1.next());
                    java.util.ArrayList v3_2 = v2_4.getCellphone();
                    if ((v3_2 != null) && (v3_2.length() > 0)) {
                        java.util.ArrayList v3_4 = p6.phoneList;
                        String v2_5 = v2_4.getCellphone();
                        if (v2_5 == null) {
                            v2_5 = "";
                        }
                        v3_4.add(v2_5);
                    }
                    v1_0.add(kotlin.Unit.INSTANCE);
                }
            }
        }
        if (!p6.isPhoto()) {
            String v0_4 = new StringBuilder();
            android.widget.EditText v1_1 = p6.phoneList;
            String v2_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_1));
            java.util.ArrayList v3_1 = v1_1.size();
            int v4 = 0;
            while (v4 < v3_1) {
                String v5_0 = v1_1.get(v4);
                v4++;
                v0_4.append(((String) v5_0));
                v0_4.append("\n");
                v2_2.add(v0_4);
            }
            android.widget.EditText v1_3 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) p6.viewBinding());
            if (v1_3 != null) {
                android.widget.EditText v1_4 = v1_3.etInput;
                if (v1_4 != null) {
                    v1_4.setText(v0_4.toString());
                }
            }
        } else {
            String v0_7 = p6.mCreatePhoneAdapter;
            if (v0_7 != null) {
                v0_7.setList(p6.phoneList);
            }
        }
        p6.showTotal(p7);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.create.CreatePhoneActivity p1, java.util.List p2)
    {
        p2.getClass();
        if (!((java.util.Collection) p2).isEmpty()) {
            p1.filterList.clear();
            p1.filterList.addAll(((java.util.Collection) p2));
            p1.refreshFilterEntry();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showPhotoView()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.dataList;
        String v2_3 = this.getString(com.yunke.lib_common.R$string.select_photos_in_the_album);
        v2_3.getClass();
        v0_0.add(new jz0(v2_3, 0, 0));
        androidx.recyclerview.widget.RecyclerView v0_13 = this.dataList;
        String v2_1 = this.getString(com.yunke.lib_common.R$string.take_a_photo_of_the_number);
        v2_1.getClass();
        v0_13.add(new jz0(v2_1, 0, 0));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setSettingResource(Integer.valueOf(ep3.ic_photo_icon));
        }
        this.showSwitch();
        androidx.recyclerview.widget.RecyclerView v0_3 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v0_3 != null) {
            androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.etInput;
            if (v0_4 != null) {
                v0_4.setVisibility(8);
            }
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v0_6 != null) {
            androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.phoneRecycler;
            if (v0_7 != null) {
                v0_7.setVisibility(0);
            }
        }
        this.mCreatePhoneAdapter = new com.yunke.aioutbound.view.task.create.CreatePhoneAdapter();
        androidx.recyclerview.widget.RecyclerView v0_11 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v0_11 != null) {
            androidx.recyclerview.widget.RecyclerView v0_12 = v0_11.phoneRecycler;
            if (v0_12 != null) {
                v0_12.setAdapter(this.mCreatePhoneAdapter);
            }
        }
        return;
    }

    private final void showSwitch()
    {
        if (this.mDialog == null) {
            com.yunke.aioutbound.dialog.DataListDialog v0_2 = new com.yunke.aioutbound.dialog.DataListDialog(this.getContext());
            v0_2.g(this.dataList);
            v0_2.c().setOnItemClickListener(new fs2(this, 10));
            this.mDialog = v0_2;
        }
        com.yunke.aioutbound.dialog.DataListDialog v3_1 = this.mDialog;
        if (v3_1 != null) {
            v3_1.f();
        }
        return;
    }

    private final void showTotal(com.yunke.module_api.bean.PhotoListBean p4)
    {
        if (p4 != null) {
            com.yunke.aioutbound.dialog.PhoneTotalDialog v0_1 = new com.yunke.aioutbound.dialog.PhoneTotalDialog(this);
            v0_1.a = new xs3(this, 10);
            v0_1.setWindow();
            v0_1.d(p4);
        }
        return;
    }

    private final void startCrop()
    {
        int v0_1 = new com.theartofdev.edmodo.cropper.CropImageOptions();
        v0_1.d = gr0.b;
        v0_1.a = fr0.a;
        v0_1.a();
        v0_1.a();
        android.content.Intent v1_3 = new android.content.Intent();
        v1_3.setClass(this, com.theartofdev.edmodo.cropper.CropImageActivity);
        android.os.Bundle v2_2 = new android.os.Bundle();
        v2_2.putParcelable("CROP_IMAGE_EXTRA_SOURCE", 0);
        v2_2.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", v0_1);
        v1_3.putExtra("CROP_IMAGE_EXTRA_BUNDLE", v2_2);
        this.startActivityForResult(v1_3, 203);
        return;
    }

    private final void uploadFile(jz0 p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.c(), this.getString(com.yunke.lib_common.R$string.select_photos_in_the_album))) {
            this.checkCameraPermission();
            return;
        } else {
            this.startCrop();
            return;
        }
    }

    public void initData()
    {
        rc0 v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText(this.title);
        }
        rc0 v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            v0_9.setAddResource(0);
        }
        if (!this.isPhoto()) {
            rc0 v0_2 = this.getToolBarView();
            if (v0_2 != null) {
                v0_2.setSettingResource(0);
            }
        } else {
            this.showPhotoView();
        }
        this.filterList.clear();
        this.filterList.addAll(ob3.b(this));
        this.refreshFilterEntry();
        rc0 v0_6 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) this.viewModel());
        if (v0_6 != null) {
            v0_6.loadData(this);
        }
        this.mCameraUtils = new rc0(this);
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        kotlinx.coroutines.CoroutineScope v0_2 = this.getTAG();
        v0_2.getClass();
        kotlinx.coroutines.CoroutineDispatcher v1_3 = new StringBuilder("resultCode=");
        v1_3.append(p8);
        v1_3.append("        requestCode=");
        v1_3.append(p7);
        com.yunke.lib_common.util.LogUtil.i(v0_2, v1_3.toString());
        if (p7 == 203) {
            int v9_1;
            if (p9 == 0) {
                v9_1 = 0;
            } else {
                v9_1 = ((com.theartofdev.edmodo.cropper.CropImage$ActivityResult) p9.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT"));
            }
            if (p8 == -1) {
                String v6_2 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) this.viewModel());
                if (v6_2 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new tp0(v6_2, String.valueOf(v9_1.b.getPath()), 0), 2, 0);
                }
            } else {
                if (p8 == 204) {
                    com.yunke.lib_common.util.LogUtil.w("PhotoActivity", "moto 手机裁剪返回错误 onActivityResult: Error");
                    androidx.lifecycle.MutableLiveData v7_5 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) this.viewModel());
                    if (v7_5 != null) {
                        androidx.lifecycle.MutableLiveData v7_6 = v7_5.getToastLd();
                        if (v7_6 != null) {
                            v7_6.postValue(this.getString(com.yunke.lib_common.R$string.crop_image_invalid_reselect));
                            return;
                        }
                    }
                }
            }
        } else {
            if (p7 == 1001) {
                String v6_4 = this.mCameraUtils;
                if (v6_4 != null) {
                    v6_4.b(p7, p8);
                    return;
                }
            }
        }
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        android.widget.EditText v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setSettingListener(new b0(this, 4));
        }
        pp0 v1_0;
        android.widget.EditText v0_4 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        pp0 v1_9 = this.filterEntryBinding();
        android.widget.TextView v2_0 = 0;
        if (v1_9 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_9.getRoot();
        }
        v0_4.setOnClickListener(v1_0, new mp0(this, 0));
        pp0 v1_2 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v1_2 != null) {
            v2_0 = v1_2.tvInput;
        }
        v0_4.setOnTouchListener(v2_0, new mp0(this, 1));
        android.widget.EditText v0_2 = ((com.yunke.aioutbound.databinding.ActivitiyCreatePhoneBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.EditText v0_3 = v0_2.etInput;
            if (v0_3 != null) {
                v0_3.addTextChangedListener(new pp0(this));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(12, new np0(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.CreatePhoneViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(12, new np0(this, 2)));
            }
        }
        return;
    }
}
