package com.yunke.helper.ui.materialHome;
public final class NewSnsMaterialActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityNewMaterialBinding a;
    private com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter b;
    private final int c;
    private String d;
    private com.lxj.xpopup.core.BasePopupView e;
    private com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity f;
    private java.util.ArrayList g;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener h;

    static NewSnsMaterialActivity()
    {
        return;
    }

    public NewSnsMaterialActivity()
    {
        this.c = 1;
        this.d = "";
        this.h = new com.yunke.helper.ui.materialHome.b0(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.NewSnsMaterialActivity.Y(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0, com.yunke.common.net.request.AddMaterialBody p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityNewMaterialBinding L(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList M(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.g;
    }

    public static final synthetic String N(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity O(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView P(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int Q(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p0, com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity p1)
    {
        p0.f = p1;
        return;
    }

    private final void S(com.yunke.common.net.request.AddMaterialBody p2)
    {
        com.yunke.common.net.d.witchNewWxz().D(p2).enqueue(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$addMaterial$1(this));
        return;
    }

    private final boolean V(String p4)
    {
        java.util.Iterator v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData().iterator();
        while (v0_3.hasNext()) {
            boolean v1_2 = ((com.luck.picture.lib.entity.LocalMedia) v0_3.next());
            if ((!android.text.TextUtils.isEmpty(v1_2.getPath())) && (v1_2.getPath().equals(p4))) {
                return 1;
            }
        }
        return 0;
    }

    private final void W()
    {
        this.g = new java.util.ArrayList();
        com.yunke.common.net.d.witchNewWxz().a(new com.yunke.common.net.request.material.NameBody().setName("")).enqueue(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$initLabel$1(this));
        return;
    }

    private final void X()
    {
        java.util.ArrayList v0_1 = new com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter();
        this.b = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131363534, 2131363392}));
        java.util.ArrayList v0_2 = this.b;
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.h);
        java.util.ArrayList v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rvGrid.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 3));
        java.util.ArrayList v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        java.util.ArrayList v0_6 = v0_5.rvGrid;
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v3_2 = 0;
        }
        v0_6.setAdapter(v3_2);
        java.util.ArrayList v0_8 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_4 = new com.luck.picture.lib.entity.LocalMedia();
        v3_4.setRealPath("");
        v0_8.add(v3_4);
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_5 = this.b;
        if (v3_5 != null) {
            v2_0 = v3_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
        }
        v2_0.setNewInstance(v0_8);
        return;
    }

    private static final void Y(com.yunke.helper.ui.materialHome.NewSnsMaterialActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v1 = 0;
        if (p6.getId() != 2131363534) {
            if (p6.getId() == 2131363392) {
                int v5_2 = p4.b;
                if (v5_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    v5_2 = 0;
                }
                int v5_6 = ((com.luck.picture.lib.entity.LocalMedia) v5_2.getData().get(p7)).getRealPath();
                int v0_4 = new StringBuilder();
                v0_4.append("path: ");
                v0_4.append(v5_6);
                com.yunke.util.LogUtils.a.c(v0_4.toString());
                if (!android.text.TextUtils.isEmpty(v5_6)) {
                    new com.lxj.xpopup.XPopup$Builder(p4).e0(1).u(((android.widget.ImageView) p6), v5_6, new com.lxj.xpopup.util.e(2131231034)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
                } else {
                    int v5_12 = new java.util.ArrayList();
                    int v6_2 = p4.b;
                    if (v6_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v6_2 = 0;
                    }
                    if (v6_2.getData().size() > 1) {
                        int v6_5 = p4.b;
                        if (v6_5 != 0) {
                            v1 = v6_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        }
                        v5_12.addAll(v1.getData());
                        v5_12.remove((v5_12.size() - 1));
                    }
                    p4.T(v5_12);
                    return;
                }
            }
            return;
        } else {
            com.lxj.xpopup.core.ImageViewerPopupView v4_5 = p4.b;
            if (v4_5 != null) {
                v1 = v4_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            }
            v1.removeAt(p7);
            return;
        }
    }

    private final void Z(java.util.List p7, com.yunke.common.net.request.AddMaterialBody p8)
    {
        com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$uploadFiles$1 v0_5 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        retrofit2.Call v7_3 = p7.iterator();
        while (v7_3.hasNext()) {
            String v1_2 = ((com.luck.picture.lib.entity.LocalMedia) v7_3.next());
            okhttp3.RequestBody v2_2 = new java.io.File(v1_2.getRealPath());
            if (v2_2.exists()) {
                v0_5.addFormDataPart("files", v1_2.getFileName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v2_2));
            }
        }
        com.yunke.common.net.d.witchNewWxz().e0(v0_5.build().parts()).enqueue(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$uploadFiles$1(p8, this));
        return;
    }

    public final void T(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$choosePhoto$1(this, p5));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener U()
    {
        return this.h;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_4;
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_0 = this.getIntent();
        android.widget.EditText v1_0 = 0;
        if (v0_0 == null) {
            v0_4 = 0;
        } else {
            v0_4 = v0_0.getStringExtra("groupName");
        }
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_2;
        this.d = String.valueOf(v0_4);
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_1 = this.getIntent();
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.getStringExtra("id");
        }
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_3 = String.valueOf(v0_2);
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            int v4_1 = new StringBuilder();
            v4_1.append("--od--");
            v4_1.append(v0_3);
            com.yunke.util.LogUtils.a.c(v4_1.toString());
            com.yunke.helper.ui.databinding.ActivityNewMaterialBinding v2_3 = this.a;
            if (v2_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_3 = 0;
            }
            v2_3.tvLabel.setText(this.d);
            this.f = new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v0_3, this.d, 0);
        }
        this.W();
        this.X();
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.slClear.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.slTalk.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvLabel.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.titleBar.D(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$initView$1(this));
        com.yunke.helper.ui.databinding.ActivityNewMaterialBinding v2_10 = this.a;
        if (v2_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_10 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityNewMaterialBinding v2_11 = v2_10.edit;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "binding.edit");
        com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher v0_17 = new com.yunke.helper.ui.materialHome.view.HashtagEditTextWatcher(v2_11, androidx.core.content.ContextCompat.getColor(this, 2131099735));
        com.yunke.helper.ui.databinding.ActivityNewMaterialBinding v2_12 = this.a;
        if (v2_12 != null) {
            v1_0 = v2_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.edit.addTextChangedListener(v0_17);
        return;
    }

    protected void onActivityResult(int p4, int p5, android.content.Intent p6)
    {
        super.onActivityResult(p4, p5, p6);
        if ((p4 == this.c) && (p5 == -1)) {
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_9 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_9, "null cannot be cast to non-null type java.util.ArrayList<com.luck.picture.lib.entity.LocalMedia?>");
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_10 = ((java.util.ArrayList) v4_9);
            java.util.ArrayList v5_2 = new java.util.ArrayList();
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_1 = v4_10.iterator();
            do {
                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_1 = 0;
                if (!v4_1.hasNext()) {
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_2 = this.b;
                    if (v4_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v4_2 = 0;
                    }
                    if (v4_2.getData().size() > 1) {
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_5 = this.b;
                        if (v4_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v4_5 = 0;
                        }
                        int v2_0 = this.b;
                        if (v2_0 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v2_0 = 0;
                        }
                        v4_5.addData((v2_0.getData().size() - 1), v5_2);
                    } else {
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_7 = this.b;
                        if (v4_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v4_7 = 0;
                        }
                        v4_7.addData(0, v5_2);
                    }
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_8 = this.b;
                    if (v4_8 != null) {
                        v0_1 = v4_8;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    }
                    v0_1.notifyDataSetChanged();
                } else {
                    String v6_4 = ((com.luck.picture.lib.entity.LocalMedia) v4_1.next());
                    if (v6_4 != null) {
                        v0_1 = v6_4.getRealPath();
                    }
                    if (!android.text.TextUtils.isEmpty(v0_1)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_4);
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_3 = v6_4.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "it!!.realPath");
                    }
                }
            } while(this.V(v0_3));
            v5_2.add(v6_4);
        }
        return;
    }

    public void onClick(android.view.View p10)
    {
        java.util.List v10_5;
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_0 = 0;
        if (p10 == null) {
            v10_5 = 0;
        } else {
            v10_5 = Integer.valueOf(p10.getId());
        }
        com.yunke.common.net.request.AddMaterialBody v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.common.net.request.AddMaterialBody v1_12 = v1_3.slTalk.getId();
        if ((v10_5 == null) || (v10_5.intValue() != v1_12)) {
            com.yunke.common.net.request.AddMaterialBody v1_32 = this.a;
            if (v1_32 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_32 = 0;
            }
            com.yunke.common.net.request.AddMaterialBody v1_34 = v1_32.slClear.getId();
            if ((v10_5 == null) || (v10_5.intValue() != v1_34)) {
                com.yunke.common.net.request.AddMaterialBody v1_35 = this.a;
                if (v1_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_35 = 0;
                }
                com.yunke.common.net.request.AddMaterialBody v1_37 = v1_35.tvLabel.getId();
                if ((v10_5 == null) || (v10_5.intValue() != v1_37)) {
                    com.yunke.common.net.request.AddMaterialBody v1_4 = this.a;
                    if (v1_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_4 = 0;
                    }
                    com.yunke.common.net.request.AddMaterialBody v1_6 = v1_4.tvBtn.getId();
                    if ((v10_5 != null) && (v10_5.intValue() == v1_6)) {
                        java.util.List v10_3 = com.yunke.util.LogUtils.a;
                        com.yunke.common.net.request.AddMaterialBody v1_9 = com.yunke.util.GsonUtils.a.d(this.f);
                        String v3_2 = new StringBuilder();
                        v3_2.append("mItem---");
                        v3_2.append(v1_9);
                        v10_3.c(v3_2.toString());
                        com.yunke.common.net.request.AddMaterialBody v1_11 = this.b;
                        if (v1_11 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v1_11 = 0;
                        }
                        if (v1_11.getData().size() == 0) {
                            com.yunke.common.net.request.AddMaterialBody v1_15 = this.a;
                            if (v1_15 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_15 = 0;
                            }
                            if (android.text.TextUtils.isEmpty(v1_15.edit.getText().toString())) {
                                com.yunke.helper.util.f.a("请设置正确内容");
                                return;
                            }
                        }
                        int v6_0 = Boolean.FALSE;
                        com.yunke.common.net.request.AddMaterialBody v1_26 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v6_0).Z(1).S(v6_0).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                        this.e = v1_26;
                        if (v1_26 != null) {
                            v1_26.P();
                        }
                        com.yunke.common.net.request.AddMaterialBody v1_28 = new com.yunke.common.net.request.AddMaterialBody();
                        int v6_3 = this.f;
                        if (v6_3 != 0) {
                            int v6_4;
                            if (v6_3 == 0) {
                                v6_4 = 0;
                            } else {
                                v6_4 = v6_3.a();
                            }
                            if (!android.text.TextUtils.isEmpty(v6_4)) {
                                int v6_7;
                                int v6_6 = this.f;
                                if (v6_6 == 0) {
                                    v6_7 = 0;
                                } else {
                                    v6_7 = v6_6.a();
                                }
                                v1_28.setGroupId(v6_7);
                            }
                        }
                        int v6_9 = new java.util.ArrayList();
                        com.yunke.common.net.entity.MaterialMsgsEntity v7_2 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                        String v8_0 = this.a;
                        if (v8_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_0 = 0;
                        }
                        if (!android.text.TextUtils.isEmpty(v8_0.edit.getText().toString())) {
                            String v8_5 = this.a;
                            if (v8_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_5 = 0;
                            }
                            v1_28.setDesc(v8_5.edit.getText().toString());
                        }
                        String v8_9 = this.b;
                        if (v8_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v8_9 = 0;
                        }
                        if (v8_9.getData().size() == 0) {
                            String v8_12 = this.a;
                            if (v8_12 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_12 = 0;
                            }
                            if (android.text.TextUtils.isEmpty(v8_12.edit.getText().toString())) {
                                com.yunke.helper.util.f.a("请设置正确内容");
                                return;
                            }
                        }
                        v1_28.setType(2);
                        String v8_18 = com.yunke.login.m1.a().name;
                        if (v8_18 == null) {
                            v8_18 = "微小助";
                        }
                        v1_28.setName(v8_18);
                        String v8_19 = this.b;
                        if (v8_19 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v8_19 = 0;
                        }
                        if (v8_19.getData().size() <= 1) {
                            v7_2.setType("1");
                            java.util.List v10_9 = this.a;
                            if (v10_9 != null) {
                                v0_0 = v10_9;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v7_2.setContent(v0_0.edit.getText().toString());
                            v6_9.add(v7_2);
                            v1_28.setMsgs(v6_9);
                            this.S(v1_28);
                        } else {
                            String v2_0 = this.b;
                            if (v2_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                v2_0 = 0;
                            }
                            String v2_6;
                            String v2_4 = ((com.luck.picture.lib.entity.LocalMedia) v2_0.getData().get(0)).getMimeType();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "localMedia.mimeType");
                            if (!kotlin.text.StringsKt.startsWith$default(v2_4, "video", 0, 2, 0)) {
                                v2_6 = "2";
                            } else {
                                v2_6 = "3";
                            }
                            v7_2.setType(v2_6);
                            String v2_7 = v7_2.getType();
                            StringBuilder v4_4 = new StringBuilder();
                            v4_4.append("textEntity.type: ");
                            v4_4.append(v2_7);
                            v10_3.c(v4_4.toString());
                            v6_9.add(v7_2);
                            v1_28.setMsgs(v6_9);
                            java.util.List v10_13 = this.b;
                            if (v10_13 != null) {
                                v0_0 = v10_13;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            }
                            this.Z(v0_0.getData(), v1_28);
                            return;
                        }
                    }
                } else {
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_8 = Boolean.FALSE;
                    java.util.List v10_23 = new com.lxj.xpopup.XPopup$Builder(this).M(v0_8).N(v0_8);
                    com.yunke.common.net.request.AddMaterialBody v1_0 = this.g;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                    v10_23.r(new com.yunke.helper.dialog.MaterialLabelWheelDialog(this, v1_0).d0(new com.yunke.helper.ui.materialHome.NewSnsMaterialActivity$onClick$1(this))).P();
                    return;
                }
            } else {
                java.util.List v10_18 = this.a;
                if (v10_18 != null) {
                    v0_0 = v10_18;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.edit.setText("");
                return;
            }
        } else {
            java.util.List v10_4 = this.a;
            if (v10_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            java.util.List v10_7 = v10_4.edit.getSelectionStart();
            com.yunke.common.net.request.AddMaterialBody v1_29 = this.a;
            if (v1_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_29 = 0;
            }
            com.yunke.common.net.request.AddMaterialBody v1_30 = v1_29.edit;
            String v3_5 = this.a;
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_5 = 0;
            }
            String v3_7 = v3_5.edit.getText();
            StringBuilder v4_6 = new StringBuilder();
            v4_6.append(v3_7);
            v4_6.append("#");
            v1_30.setText(v4_6.toString());
            if (v10_7 >= null) {
                java.util.List v10_16 = this.a;
                if (v10_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v10_16 = 0;
                }
                java.util.List v10_17 = v10_16.edit;
                com.yunke.common.net.request.AddMaterialBody v1_31 = this.a;
                if (v1_31 != null) {
                    v0_0 = v1_31;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v10_17.setSelection(v0_0.edit.getText().length());
                return;
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0 = this.e;
        if (v0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
            v0.t();
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityNewMaterialBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@NewSnsMaterialActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
