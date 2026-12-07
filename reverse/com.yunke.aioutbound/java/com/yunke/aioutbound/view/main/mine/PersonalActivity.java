package com.yunke.aioutbound.view.main.mine;
public final class PersonalActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private static final int CAMERA_AND_STORAGE_PERMISSION_REQUEST_CODE = 101;
    private static final int CAMERA_PERMISSION_REQUEST_CODE = 100;
    public static final fa3 Companion;
    private static final String[] REQUIRED_PERMISSIONS;
    private rc0 mCameraUtils;
    private com.yunke.aioutbound.dialog.DataListDialog mDialog;
    private final java.util.List photoList;

    static PersonalActivity()
    {
        String[] v0_2;
        com.yunke.aioutbound.view.main.mine.PersonalActivity.Companion = new fa3();
        if (android.os.Build$VERSION.SDK_INT < 33) {
            v0_2 = new String[2];
            v0_2[0] = "android.permission.CAMERA";
            v0_2[1] = "android.permission.WRITE_EXTERNAL_STORAGE";
        } else {
            v0_2 = new String[1];
            v0_2[0] = "android.permission.CAMERA";
        }
        com.yunke.aioutbound.view.main.mine.PersonalActivity.REQUIRED_PERMISSIONS = v0_2;
        return;
    }

    public PersonalActivity()
    {
        this.photoList = new java.util.ArrayList();
        return;
    }

    public static final synthetic com.yunke.aioutbound.dialog.DataListDialog access$getMDialog$p(com.yunke.aioutbound.view.main.mine.PersonalActivity p0)
    {
        return p0.mDialog;
    }

    public static final synthetic void access$uploadFile(com.yunke.aioutbound.view.main.mine.PersonalActivity p0, jz0 p1)
    {
        p0.uploadFile(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.mine.PersonalViewModel access$viewModel(com.yunke.aioutbound.view.main.mine.PersonalActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) p0.viewModel());
    }

    private final void checkCameraPermission()
    {
        String[] v0_0 = com.yunke.aioutbound.view.main.mine.PersonalActivity.REQUIRED_PERMISSIONS;
        ea3 v1_2 = new java.util.ArrayList();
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
                v0_6.f(new ea3(this, 0));
            }
            return;
        }
    }

    private static final kotlin.Unit checkCameraPermission$lambda$1(com.yunke.aioutbound.view.main.mine.PersonalActivity p2, java.io.File p3)
    {
        p3.getClass();
        String v0 = p2.getTAG();
        v0.getClass();
        ec4.w("拍照返回 availablePath=", p3.getAbsolutePath(), v0);
        p2.startCrop();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.mine.PersonalActivity p0, java.io.File p1)
    {
        return com.yunke.aioutbound.view.main.mine.PersonalActivity.checkCameraPermission$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.PersonalActivity p0, java.util.ArrayList p1)
    {
        return com.yunke.aioutbound.view.main.mine.PersonalActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.mine.PersonalActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.mine.PersonalActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.mine.PersonalActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.PersonalActivity.setListener$lambda$0(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.mine.PersonalActivity p0)
    {
        p0.showSwitch();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.PersonalActivity p0, java.util.ArrayList p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.mine.PersonalActivity p2, String p3)
    {
        if ((p3 != 0) && (p3.length() != 0)) {
            int v2_1;
            android.content.Context v1 = p2.getContext();
            int v2_7 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) p2.viewBinding());
            if (v2_7 == 0) {
                v2_1 = 0;
            } else {
                v2_1 = v2_7.ivAvatar;
            }
            com.yunke.lib_common.util.GlideUtil.INSTANCE.loadCircleImage(v1, p3, v2_1);
        } else {
            int v2_3 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) p2.viewBinding());
            if (v2_3 != 0) {
                int v2_4 = v2_3.ivAvatar;
                if (v2_4 != 0) {
                    v2_4.setImageResource(ep3.ic_mine_avatar);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showEditDialog(u34 p5)
    {
        com.yunke.module_base.view.dialog.EditDialog v0_4 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
        ga3 v1_6 = this.getString(com.yunke.lib_common.R$string.update);
        String v2 = p5.h();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(v1_6);
        v3_1.append(v2);
        v0_4.setTitle(v3_1.toString()).setCountText(p5.i()).setOnClickListener(new ga3(this, p5));
        return;
    }

    private final void showSwitch()
    {
        if (this.mDialog == null) {
            com.yunke.aioutbound.dialog.DataListDialog v0_2 = new com.yunke.aioutbound.dialog.DataListDialog(this.getContext());
            v0_2.g(this.photoList);
            v0_2.c().setOnItemClickListener(new cs2(this, 23));
            this.mDialog = v0_2;
        }
        com.yunke.aioutbound.dialog.DataListDialog v3_1 = this.mDialog;
        if (v3_1 != null) {
            v3_1.f();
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
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.c(), this.getString(com.yunke.lib_common.R$string.select_from_your_phone_album))) {
            this.checkCameraPermission();
            return;
        } else {
            this.startCrop();
            return;
        }
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.setting.adapter.SettingAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        rc0 v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            jz0 v1_8 = this.getString(com.yunke.lib_common.R$string.personal_information);
            v1_8.getClass();
            v0_3.setTitleText(v1_8);
        }
        rc0 v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        rc0 v0_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1084227584);
        jz0 v1_1 = this.getRecyclerView();
        if (v1_1 != null) {
            ee.x(v0_2, 0, v0_2, 0, v1_1);
        }
        rc0 v0_5 = com.yunke.lib_http.account.AccountManage.INSTANCE.getAvatarUrl();
        if ((v0_5 != null) && (v0_5.length() != 0)) {
            int v4_2;
            String v3_0 = this.getContext();
            int v4_1 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) this.viewBinding());
            if (v4_1 == 0) {
                v4_2 = 0;
            } else {
                v4_2 = v4_1.ivAvatar;
            }
            com.yunke.lib_common.util.GlideUtil.INSTANCE.loadCircleImage(v3_0, v0_5, v4_2);
        } else {
            rc0 v0_7 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) this.viewBinding());
            if (v0_7 != null) {
                rc0 v0_8 = v0_7.ivAvatar;
                if (v0_8 != null) {
                    v0_8.setImageResource(ep3.ic_mine_avatar);
                }
            }
        }
        rc0 v0_10 = ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) this.viewModel());
        if (v0_10 != null) {
            v0_10.loadData(this);
        }
        rc0 v0_11 = this.photoList;
        String v3_2 = this.getString(com.yunke.lib_common.R$string.shoot);
        v3_2.getClass();
        v0_11.add(new jz0(v3_2, 0, 0));
        rc0 v0_12 = this.photoList;
        String v3_4 = this.getString(com.yunke.lib_common.R$string.select_from_your_phone_album);
        v3_4.getClass();
        v0_12.add(new jz0(v3_4, 0, 0));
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
                String v6_2 = ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) this.viewModel());
                if (v6_2 != null) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new db3(v6_2, String.valueOf(v9_1.b.getPath()), 0), 2, 0);
                }
            } else {
                if (p8 == 204) {
                    com.yunke.lib_common.util.LogUtil.w("PhotoActivity", "moto 手机裁剪返回错误 onActivityResult: Error");
                    androidx.lifecycle.MutableLiveData v7_5 = ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) this.viewModel());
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

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p1, int p2, u34 p3)
    {
        p1.getClass();
        p3.getClass();
        if (p3.k()) {
            this.showEditDialog(p3);
        }
        return;
    }

    public void setListener()
    {
        int v1_0;
        super.setListener();
        this.getMAdapter().setOnItemAnimListener(this);
        int v1_2 = ((com.yunke.aioutbound.databinding.ActivityPersonalBinding) this.viewBinding());
        if (v1_2 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = v1_2.avatarLayout;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnTouchListener(v1_0, new ef2(this, 8));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new l32(15, new ea3(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.PersonalViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(15, new ea3(this, 2)));
            }
        }
        return;
    }
}
