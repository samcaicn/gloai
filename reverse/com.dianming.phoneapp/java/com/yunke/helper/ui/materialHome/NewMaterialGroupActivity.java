package com.yunke.helper.ui.materialHome;
public final class NewMaterialGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding a;
    private com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter b;
    private final int c;
    private String d;
    private int e;
    private com.lxj.xpopup.core.BasePopupView f;
    private com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity g;
    private java.util.ArrayList h;

    static NewMaterialGroupActivity()
    {
        return;
    }

    public NewMaterialGroupActivity()
    {
        this.c = 1;
        this.d = "";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity.a0(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0, String p1, String p2, String p3)
    {
        p0.U(p1, p2, p3);
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0, com.yunke.common.net.request.AddMaterialBody p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding M(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList N(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.h;
    }

    public static final synthetic String O(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter P(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView Q(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.f;
    }

    public static final synthetic int R(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void S(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0, com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p0, int p1, int p2)
    {
        p0.swapItem(p1, p2);
        return;
    }

    private final void U(String p5, String p6, String p7)
    {
        com.yunke.common.net.entity.MaterialMsgsEntity v0_0 = this.a;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.rv.setVisibility(0);
        com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_1.setType(p5);
        v0_1.setContent(p6);
        v0_1.setFileName(p7);
        String v6_2 = new StringBuilder();
        v6_2.append("添加的entity：");
        v6_2.append(v0_1);
        com.yunke.util.LogUtils.a.c(v6_2.toString());
        android.widget.TextView v5_2 = this.b;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v5_2 = 0;
        }
        v5_2.addData(v0_1);
        android.widget.TextView v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v5_3 = 0;
        }
        v5_3.notifyDataSetChanged();
        if (this.e <= 0) {
            android.widget.TextView v5_5 = this.a;
            if (v5_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_5 = 0;
            }
            android.widget.TextView v5_6 = v5_5.tvAddCount;
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v7_2 = this.b;
            if (v7_2 != null) {
                v2 = v7_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            }
            v5_6.setText(String.valueOf((3 - v2.getData().size())));
        }
        return;
    }

    private final void V(com.yunke.common.net.request.AddMaterialBody p2)
    {
        com.yunke.common.net.d.witchNewWxz().D(p2).enqueue(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$addMaterial$1(this));
        return;
    }

    private final void Y()
    {
        this.h = new java.util.ArrayList();
        com.yunke.common.net.d.witchNewWxz().a(new com.yunke.common.net.request.material.NameBody().setName("")).enqueue(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$initLabel$1(this));
        return;
    }

    private final void Z()
    {
        this.b = new com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$initNewsRv$1(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.a;
        String v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.rv;
        String v1_2 = this.b;
        if (v1_2 != null) {
            v2 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v0_4.setAdapter(v2);
        return;
    }

    private static final void a0(com.yunke.helper.ui.materialHome.NewMaterialGroupActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent();
        v3_2.putExtra("type", "2");
        v3_2.setClass(p2, com.yunke.helper.ui.web.PayVipWebView);
        p2.startActivity(v3_2);
        return;
    }

    private final void swapItem(int p6, int p7)
    {
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_0 = this.b;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_0.getItem(p6));
        int v7_1 = (p7 + p6);
        if (v7_1 >= 0) {
            int v3_0 = this.b;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v3_0 = 0;
            }
            if (v7_1 < v3_0.getData().size()) {
                int v3_3 = this.b;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_3 = 0;
                }
                int v3_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.getItem(v7_1));
                int v4 = this.b;
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v4 = 0;
                }
                v4.setData(p6, v3_5);
                int v3_6 = this.b;
                if (v3_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_6 = 0;
                }
                v3_6.setData(v7_1, v0_3);
                com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_1 = this.b;
                if (v0_1 != null) {
                    v1 = v0_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                }
                v1.notifyItemMoved(p6, v7_1);
            }
        }
        return;
    }

    public final void W(int p5)
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$choosePhoto$1(this, p5));
        return;
    }

    public final void X()
    {
        com.yunke.common.net.entity.VipInfoEntity v0_5 = com.yunke.common.utils.b0.h("key_vip_info", "");
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            com.yunke.common.net.entity.VipInfoEntity v0_2 = ((com.yunke.common.net.entity.VipInfoEntity) com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.common.net.entity.VipInfoEntity));
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            this.putVipType(v0_2);
            return;
        } else {
            com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$getVipInfo$1(this));
            return;
        }
    }

    public final boolean b0()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        int v0_5 = v0_0.getData().iterator();
        while (v0_5.hasNext()) {
            boolean v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_5.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_2.getType(), "3"))) {
                return 0;
            }
        }
        return 1;
    }

    public final void c0(com.yunke.common.net.request.AddMaterialBody p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "addMaterialBody");
        retrofit2.Call v0_5 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$upDateFile$1 v1_5 = p8.getMsgs().iterator();
        while (v1_5.hasNext()) {
            String v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_5.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "2")) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "3"))) {
                okhttp3.RequestBody v3_5 = new java.io.File(v2_2.getContent());
                if (!v3_5.exists()) {
                    v0_5.addFormDataPart("", "");
                } else {
                    com.yunke.util.LogUtils.a.c(com.blankj.utilcode.util.h0.a0(v3_5));
                    v0_5.addFormDataPart("files", v3_5.getName(), okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v3_5));
                }
            }
        }
        com.yunke.common.net.d.witchNewWxz().e0(v0_5.build().parts()).enqueue(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$upDateFile$1(p8, this));
        return;
    }

    protected void initView()
    {
        androidx.recyclerview.widget.RecyclerView v0_5;
        androidx.recyclerview.widget.RecyclerView v0_0 = this.getIntent();
        com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding v1 = 0;
        if (v0_0 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_0.getStringExtra("groupName");
        }
        androidx.recyclerview.widget.RecyclerView v0_2;
        this.d = String.valueOf(v0_5);
        androidx.recyclerview.widget.RecyclerView v0_1 = this.getIntent();
        if (v0_1 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_1.getStringExtra("id");
        }
        androidx.recyclerview.widget.RecyclerView v0_3 = String.valueOf(v0_2);
        if (!android.text.TextUtils.isEmpty(v0_3)) {
            int v2_2 = this.a;
            if (v2_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_2 = 0;
            }
            v2_2.tvLabel.setText(this.d);
            this.g = new com.yunke.helper.ui.materialHome.entity.MaterialSelectEntity(v0_3, this.d, 0);
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvVipAdd.setVisibility(8);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clNotVipAdd.setVisibility(0);
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.slVip.setVisibility(8);
        androidx.recyclerview.widget.RecyclerView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.clAdd.setOnClickListener(this);
        androidx.recyclerview.widget.RecyclerView v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvBtn.setOnClickListener(this);
        androidx.recyclerview.widget.RecyclerView v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvLabel.setOnClickListener(this);
        androidx.recyclerview.widget.RecyclerView v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.titleBar.D(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$initView$1(this));
        androidx.recyclerview.widget.RecyclerView v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.slVip.setOnClickListener(new com.yunke.helper.ui.materialHome.a0(this));
        androidx.recyclerview.widget.RecyclerView v0_21 = this.a;
        if (v0_21 != null) {
            v1 = v0_21;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.rv.setVisibility(8);
        this.Y();
        this.Z();
        return;
    }

    protected void onActivityResult(int p4, int p5, android.content.Intent p6)
    {
        super.onActivityResult(p4, p5, p6);
        if ((p4 == this.c) && (p5 == -1)) {
            String v4_5 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5, "null cannot be cast to non-null type java.util.ArrayList<com.luck.picture.lib.entity.LocalMedia?>");
            String v4_6 = ((java.util.ArrayList) v4_5);
            if (v4_6.size() > 0) {
                String v4_2 = ((com.luck.picture.lib.entity.LocalMedia) v4_6.get(0));
                if (v4_2 != null) {
                    String v5_4;
                    String v6_1 = com.yunke.util.LogUtils.a;
                    String v0_1 = v4_2.getFileName();
                    int v1_1 = new StringBuilder();
                    v1_1.append("fileLocalMedia: ");
                    v1_1.append(v0_1);
                    v6_1.c(v1_1.toString());
                    String v0_3 = v4_2.getMimeType();
                    int v1_3 = new StringBuilder();
                    v1_3.append("fileLocalMedia.mimeType: ");
                    v1_3.append(v0_3);
                    v6_1.c(v1_3.toString());
                    String v6_2 = v4_2.getMimeType();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_2);
                    if (!kotlin.text.StringsKt.startsWith$default(v6_2, "video", 0, 2, 0)) {
                        v5_4 = "2";
                    } else {
                        v5_4 = "3";
                    }
                    String v6_3 = v4_2.getRealPath();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "fileLocalMedia.realPath");
                    String v4_4 = v4_2.getFileName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "fileLocalMedia.fileName");
                    this.U(v5_4, v6_3, v4_4);
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p6)
    {
        com.lihang.ShadowLayout v6_17;
        java.util.List v0_0 = 0;
        if (p6 == null) {
            v6_17 = 0;
        } else {
            v6_17 = Integer.valueOf(p6.getId());
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_3 = v1_1.clAdd.getId();
        if ((v6_17 == null) || (v6_17.intValue() != v1_3)) {
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_18 = this.a;
            if (v1_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_18 = 0;
            }
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_20 = v1_18.tvBtn.getId();
            if ((v6_17 == null) || (v6_17.intValue() != v1_20)) {
                com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_9 = this.a;
                if (v1_9 != null) {
                    v0_0 = v1_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                java.util.List v0_4 = v0_0.tvLabel.getId();
                if ((v6_17 != null) && (v6_17.intValue() == v0_4)) {
                    java.util.List v0_5 = Boolean.FALSE;
                    com.lihang.ShadowLayout v6_20 = new com.lxj.xpopup.XPopup$Builder(this).M(v0_5).N(v0_5);
                    com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_10 = this.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                    v6_20.r(new com.yunke.helper.dialog.MaterialLabelWheelDialog(this, v1_10).d0(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$onClick$2(this))).P();
                }
                return;
            } else {
                com.lihang.ShadowLayout v6_1 = this.b;
                if (v6_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v6_1 = 0;
                }
                if (v6_1.getData().size() > 0) {
                    com.yunke.util.LogUtils v2_0 = Boolean.FALSE;
                    com.lihang.ShadowLayout v6_10 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v2_0).Z(1).S(v2_0).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                    this.f = v6_10;
                    if (v6_10 != null) {
                        v6_10.P();
                    }
                    com.lihang.ShadowLayout v6_12 = new com.yunke.common.net.request.AddMaterialBody();
                    com.yunke.util.LogUtils v2_4 = com.yunke.login.m1.a().name;
                    if (v2_4 == null) {
                        v2_4 = "微小助";
                    }
                    v6_12.setName(v2_4);
                    com.yunke.util.LogUtils v2_5 = this.g;
                    if (v2_5 == null) {
                        v6_12.setGroupId("");
                    } else {
                        com.yunke.util.LogUtils v2_6;
                        if (v2_5 == null) {
                            v2_6 = 0;
                        } else {
                            v2_6 = v2_5.a();
                        }
                        if (android.text.TextUtils.isEmpty(v2_6)) {
                        } else {
                            com.yunke.util.LogUtils v2_10;
                            com.yunke.util.LogUtils v2_9 = this.g;
                            if (v2_9 == null) {
                                v2_10 = 0;
                            } else {
                                v2_10 = v2_9.a();
                            }
                            v6_12.setGroupId(v2_10);
                            com.yunke.util.LogUtils.a.c("---111");
                        }
                    }
                    v6_12.setType(1);
                    if (!this.b0()) {
                        com.yunke.util.LogUtils.a.c("当前有图片，去上传图片");
                        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_6 = this.b;
                        if (v1_6 != null) {
                            v0_0 = v1_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                        }
                        v6_12.setMsgs(v0_0.getData());
                        this.c0(v6_12);
                        return;
                    } else {
                        com.yunke.util.LogUtils.a.c("当前纯文本");
                        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1_8 = this.b;
                        if (v1_8 != null) {
                            v0_0 = v1_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                        }
                        v6_12.setMsgs(v0_0.getData());
                        this.V(v6_12);
                        return;
                    }
                } else {
                    com.yunke.helper.util.f.a("请选择素材内容!");
                    return;
                }
            }
        } else {
            if (this.e > 0) {
                com.lihang.ShadowLayout v6_22 = this.b;
                if (v6_22 != null) {
                    v0_0 = v6_22;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                }
                if (v0_0.getData().size() >= 10) {
                    com.yunke.common.util.a.b(this, "建议不超过十条消息，否则可能会导致封号!");
                }
            } else {
                com.lihang.ShadowLayout v6_26 = this.b;
                if (v6_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v6_26 = 0;
                }
                if (v6_26.getData().size() >= 3) {
                    com.lihang.ShadowLayout v6_35 = this.a;
                    if (v6_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_35 = 0;
                    }
                    com.lihang.ShadowLayout v6_37 = v6_35.clAdd.getLayoutParams();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_37, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    com.lihang.ShadowLayout v6_38 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v6_37);
                    v6_38.setMargins(0, 0, 0, 0);
                    androidx.constraintlayout.widget.ConstraintLayout v3_1 = this.a;
                    if (v3_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_1 = 0;
                    }
                    v3_1.clAdd.setLayoutParams(v6_38);
                    com.lihang.ShadowLayout v6_39 = this.a;
                    if (v6_39 != null) {
                        v0_0 = v6_39;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v0_0.slVip.setVisibility(0);
                    return;
                }
            }
            java.util.List v0_10 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).M(v0_10).N(v0_10).r(new com.yunke.helper.dialog.AddTaskTypeDialog(this).V(new com.yunke.helper.ui.materialHome.NewMaterialGroupActivity$onClick$1(this))).P();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0 = this.f;
        if (v0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
            v0.t();
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.X();
        return;
    }

    public final void putVipType(com.yunke.common.net.entity.VipInfoEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "vipInfoEntity");
        androidx.constraintlayout.widget.ConstraintLayout v3 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p6.getIsVip(), "1")) {
            this.e = -1;
            androidx.constraintlayout.widget.ConstraintLayout v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            v6_2.tvVipAdd.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v6_4 = this.a;
            if (v6_4 != null) {
                v3 = v6_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.clNotVipAdd.setVisibility(0);
            return;
        } else {
            if (!android.text.TextUtils.isEmpty(p6.getVipType())) {
                androidx.constraintlayout.widget.ConstraintLayout v6_6 = p6.getMemberType();
                if ((v6_6 == null) || (v6_6.getType() != 2)) {
                    return;
                }
            }
            this.e = 1;
            androidx.constraintlayout.widget.ConstraintLayout v6_9 = this.a;
            if (v6_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_9 = 0;
            }
            v6_9.slVip.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v6_11 = this.a;
            if (v6_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_11 = 0;
            }
            v6_11.tvVipAdd.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v6_13 = this.a;
            if (v6_13 != null) {
                v3 = v6_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3.clNotVipAdd.setVisibility(4);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityNewMaterialGroupBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
