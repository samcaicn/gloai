package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class AddIndividualScriptActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 8;
    private final int a;
    private com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding b;
    private com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter c;
    private com.lxj.xpopup.core.BasePopupView d;
    private String e;
    private int f;
    private java.util.ArrayList g;
    private boolean h;
    private int i;

    static AddIndividualScriptActivity()
    {
        return;
    }

    public AddIndividualScriptActivity()
    {
        this.a = 1;
        this.i = -4;
        return;
    }

    public static final synthetic void J(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0, String p1, String p2, String p3)
    {
        p0.S(p1, p2, p3);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0, java.util.List p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding L(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.ArrayList M(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter N(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void P(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0)
    {
        p0.openFilePicker();
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity p0, int p1, int p2)
    {
        p0.swapItem(p1, p2);
        return;
    }

    private final void S(String p6, String p7, String p8)
    {
        com.yunke.common.net.entity.MaterialMsgsEntity v0_0 = this.c;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        com.yunke.common.net.entity.MaterialMsgsEntity v0_6 = v0_0.getData();
        if ((v0_6 == null) || (!v0_6.isEmpty())) {
            com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = v0_6.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.MaterialMsgsEntity) v0_1.next()).getContent(), p7)) {
                    com.yunke.common.util.a.b(this, "内容重复");
                    return;
                }
            }
        }
        com.yunke.common.net.entity.MaterialMsgsEntity v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rv.setVisibility(0);
        com.yunke.common.net.entity.MaterialMsgsEntity v0_5 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_5.setType(p6);
        v0_5.setContent(p7);
        v0_5.setFileName(p8);
        v0_5.setLocalFilePath(p7);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p6, "5")) {
            v0_5.setDesc(p8);
        }
        String v7_3 = new StringBuilder();
        v7_3.append("添加的entity：");
        v7_3.append(v0_5);
        com.yunke.util.LogUtils.a.c(v7_3.toString());
        android.widget.TextView v6_4 = this.c;
        if (v6_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v6_4 = 0;
        }
        v6_4.addData(v0_5);
        android.widget.TextView v6_5 = this.c;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v6_5 = 0;
        }
        v6_5.notifyDataSetChanged();
        android.widget.TextView v6_6 = this.b;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        android.widget.TextView v6_7 = v6_6.tvAddCount;
        String v7_5 = this.c;
        if (v7_5 != null) {
            v2 = v7_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v6_7.setText(String.valueOf((5 - v2.getData().size())));
        return;
    }

    private final void T(java.util.List p10)
    {
        retrofit2.Call v1_3 = com.yunke.util.GsonUtils.a.d(p10);
        Integer v2_2 = new StringBuilder();
        v2_2.append("--msgs---");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        if (this.h) {
            com.yunke.helper.ui.task.TaskDataUtils.a.G(this, p10);
        }
        java.util.ArrayList v0_3 = this.b;
        Integer v2_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        java.util.ArrayList v0_13;
        if (!android.text.TextUtils.isEmpty(v0_3.tvKey.getText())) {
            java.util.ArrayList v0_7 = this.b;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_7 = 0;
            }
            CharSequence v3_0 = v0_7.tvKey.getText();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "binding.tvKey.text");
            v0_13 = ((java.util.ArrayList) kotlin.collections.CollectionsKt.toCollection(kotlin.text.StringsKt.split$default(v3_0, new String[] {","}), 0, 0, 6, 0), new java.util.ArrayList()));
        } else {
            v0_13 = new java.util.ArrayList();
        }
        retrofit2.Call v1_6 = com.yunke.common.net.d.witchNewWxz();
        CharSequence v3_6 = new com.yunke.common.net.request.AddScriptBody().setKeywords(v0_13).setMsgs(p10).setId(this.e);
        if (!this.h) {
            int v4_3 = this.f;
            if (v4_3 != 0) {
                v2_0 = Integer.valueOf(v4_3);
            }
        } else {
            v2_0 = Integer.valueOf(this.i);
        }
        v1_6.c1(v3_6.setGroupId(v2_0)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$addScript$1(this, v0_13, p10));
        return;
    }

    private final void W(com.yunke.common.net.entity.ScriptLibraryEntity p13)
    {
        if (p13 != null) {
            this.e = p13.getId();
            this.f = p13.getGroupId();
            String v0_17 = p13.getKeywords();
            com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
            if ((v0_17 != null) && (!v0_17.isEmpty())) {
                String v0_1 = this.b;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_1 = 0;
                }
                String v0_2 = v0_1.tvKey;
                String v3_0 = p13.getKeywords();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "entity.keywords");
                v0_2.setText(kotlin.collections.CollectionsKt.joinToString$default(v3_0, ",", 0, 0, 0, 0, com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$initEdit$1.a, 30, 0));
            }
            String v0_4 = p13.getMsgs();
            if ((v0_4 != null) && (!v0_4.isEmpty())) {
                String v0_6 = this.b;
                if (v0_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_6 = 0;
                }
                v0_6.rv.setVisibility(0);
                String v0_8 = this.c;
                if (v0_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v0_8 = 0;
                }
                v0_8.setNewInstance(p13.getMsgs());
                android.widget.TextView v13_2 = this.b;
                if (v13_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v13_2 = 0;
                }
                android.widget.TextView v13_3 = v13_2.tvAddCount;
                String v0_10 = this.c;
                if (v0_10 != null) {
                    v2 = v0_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                }
                v13_3.setText(String.valueOf((5 - v2.getData().size())));
            }
            android.widget.TextView v13_4 = this.f;
            if ((v13_4 == -4) || (v13_4 == -5)) {
                this.h = 1;
                return;
            }
        }
        return;
    }

    private final void X()
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$initNewsRv$1(this));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.b;
        String v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.rv;
        String v1_2 = this.c;
        if (v1_2 != null) {
            v2 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v0_4.setAdapter(v2);
        return;
    }

    private final void openFilePicker()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("*/*");
        int v1_1 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "buildRootUri(\"com.androi…ge.documents\", \"primary\")");
        v0_1.putExtra("android.provider.extra.INITIAL_URI", v1_1);
        this.startActivityForResult(v0_1, this.a);
        return;
    }

    private final void swapItem(int p6, int p7)
    {
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_0 = this.c;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_0.getItem(p6));
        int v7_1 = (p7 + p6);
        if (v7_1 >= 0) {
            int v3_0 = this.c;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v3_0 = 0;
            }
            if (v7_1 < v3_0.getData().size()) {
                int v3_3 = this.c;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_3 = 0;
                }
                int v3_5 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v3_3.getItem(v7_1));
                int v4 = this.c;
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v4 = 0;
                }
                v4.setData(p6, v3_5);
                int v3_6 = this.c;
                if (v3_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                    v3_6 = 0;
                }
                v3_6.setData(v7_1, v0_3);
                com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v0_1 = this.c;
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

    public final void U(int p5)
    {
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$choosePhoto$1(this, p5));
        return;
    }

    public final void V(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupName");
        if (!android.text.TextUtils.isEmpty(p4)) {
            android.widget.TextView v0_5 = this.b;
            if (v0_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_5 = 0;
            }
            v0_5.tvLabel.setText(p4);
        }
        com.yunke.common.net.d.witchNewWxz().E(new com.yunke.common.net.request.IsPagingBody().isPage(Boolean.FALSE)).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$getGroup$1(this, p4));
        return;
    }

    public final boolean Y()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        int v0_4 = v0_0.getData().iterator();
        while (v0_4.hasNext()) {
            boolean v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_4.next());
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "2")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "3")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "5")))) {
                boolean v2_3 = v2_2.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "datum.content");
                if (kotlin.text.StringsKt.contains$default(v2_3, "http", 0, 2, 0)) {
                }
            }
            return 1;
        }
        return 0;
    }

    public final boolean Z()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v0_0 = 0;
        }
        int v0_4 = v0_0.getData().iterator();
        while (v0_4.hasNext()) {
            boolean v2_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v0_4.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getType(), "6"))))) {
                boolean v2_3 = v2_2.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "datum.content");
                if (!kotlin.text.StringsKt.contains$default(v2_3, "http", 0, 2, 0)) {
                    return 0;
                }
            }
        }
        return 1;
    }

    public final void a0()
    {
        retrofit2.Call v0_4 = new okhttp3.MultipartBody$Builder(0, 1, 0);
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$upDateFile$1 v1_6 = this.c;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v1_6 = 0;
        }
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$upDateFile$1 v1_2 = v1_6.getData().iterator();
        while (v1_2.hasNext()) {
            String v3_3 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v1_2.next());
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getType(), "2")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getType(), "3")) || ((kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getType(), "5")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getType(), "6"))))) {
                okhttp3.RequestBody v4_9 = v3_3.getContent();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "item.content");
                if (!kotlin.text.StringsKt.contains$default(v4_9, "http", 0, 2, 0)) {
                    okhttp3.RequestBody v4_12 = new java.io.File(v3_3.getContent());
                    if (!v4_12.exists()) {
                        String v3_4 = v3_3.getContent();
                        String v5_5 = new StringBuilder();
                        v5_5.append("----文件不存在---");
                        v5_5.append(v3_4);
                        com.yunke.util.LogUtils.a.c(v5_5.toString());
                    } else {
                        String v3_0;
                        String v7_2 = v4_12.getName();
                        StringBuilder v8_2 = new StringBuilder();
                        v8_2.append("----file.name--");
                        v8_2.append(v7_2);
                        com.yunke.util.LogUtils.a.c(v8_2.toString());
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_3.getType(), "5")) {
                            v3_0 = v4_12.getName();
                        } else {
                            v3_0 = v3_3.getFileName();
                        }
                        v0_4.addFormDataPart("files", v3_0, okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("multipart/form-data"), v4_12));
                    }
                }
            }
        }
        com.yunke.common.net.d.witchNewWxz().e0(v0_4.build().parts()).enqueue(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$upDateFile$1(this));
        return;
    }

    public final void addVoiceItem(String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "path");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "length");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "fileName");
        com.yunke.common.net.entity.MaterialMsgsEntity v0_1 = this.b;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setVisibility(0);
        com.yunke.common.net.entity.MaterialMsgsEntity v0_4 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v0_4.setType("6");
        v0_4.setContent(p5);
        v0_4.setDesc(p6);
        v0_4.setFileName(p7);
        v0_4.setLocalFilePath(p5);
        String v6_2 = new StringBuilder();
        v6_2.append("添加的entity：");
        v6_2.append(v0_4);
        com.yunke.util.LogUtils.a.c(v6_2.toString());
        android.widget.TextView v5_2 = this.c;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v5_2 = 0;
        }
        v5_2.addData(v0_4);
        android.widget.TextView v5_3 = this.c;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
            v5_3 = 0;
        }
        v5_3.notifyDataSetChanged();
        android.widget.TextView v5_4 = this.b;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        android.widget.TextView v5_5 = v5_4.tvAddCount;
        com.yunke.helper.ui.materialHome.adapter.NewMaterialGroupAdapter v7_2 = this.c;
        if (v7_2 != null) {
            v2 = v7_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
        }
        v5_5.setText(String.valueOf((5 - v2.getData().size())));
        return;
    }

    protected void initView()
    {
        String v0_0 = this.b;
        String v2_1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        String v0_8;
        v0_0.titleBar.D(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$initView$1(this));
        String v0_1 = this.getIntent();
        String v3_5 = 1;
        if ((v0_1 == null) || (v0_1.getBooleanExtra("money", 0) != 1)) {
            v0_8 = 0;
        } else {
            v0_8 = 1;
        }
        String v0_10;
        this.h = v0_8;
        String v0_9 = this.getIntent();
        if (v0_9 == null) {
            v0_10 = 0;
        } else {
            v0_10 = v0_9.getIntExtra("moneyGroupId", 0);
        }
        this.i = v0_10;
        if (!this.h) {
            if ((v0_10 != -4) && (v0_10 != -5)) {
                v3_5 = 0;
            }
            this.h = v3_5;
            com.yunke.util.LogUtils.a.c("---可能是编辑来的，判断下groupId");
        }
        String v0_12 = this.b;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        String v3_9;
        if (!this.h) {
            v3_9 = "新建话术组";
        } else {
            v3_9 = "新建内容";
        }
        v0_12.titleBar.Y(v3_9);
        String v0_14 = com.yunke.util.LogUtils.a;
        String v3_10 = this.h;
        int v4_2 = new StringBuilder();
        v4_2.append("---isMoney---");
        v4_2.append(v3_10);
        v0_14.c(v4_2.toString());
        if (this.h) {
            String v3_13 = this.b;
            if (v3_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_13 = 0;
            }
            v3_13.viewLine.setVisibility(8);
            String v3_16 = this.b;
            if (v3_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_16 = 0;
            }
            v3_16.groupKey.setVisibility(8);
            String v3_18 = this.b;
            if (v3_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_18 = 0;
            }
            v3_18.groupLabel.setVisibility(8);
        }
        this.g = new java.util.ArrayList();
        String v3_23 = this.b;
        if (v3_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_23 = 0;
        }
        v3_23.rv.setVisibility(8);
        String v3_25 = this.b;
        if (v3_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_25 = 0;
        }
        v3_25.clAdd.setOnClickListener(this);
        String v3_0 = this.b;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        v3_0.tvKey.setOnClickListener(this);
        String v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        v3_2.tvBtn.setOnClickListener(this);
        String v3_4 = this.b;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.tvLabel.setOnClickListener(this);
        this.X();
        String v1_2 = this.getIntent();
        if (v1_2 != null) {
            v2_1 = v1_2.getStringExtra("entity");
        }
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            String v1_5 = new StringBuilder();
            v1_5.append("entitiy: ");
            v1_5.append(v2_1);
            v0_14.c(v1_5.toString());
            this.W(((com.yunke.common.net.entity.ScriptLibraryEntity) com.yunke.util.GsonUtils.a.a(v2_1, com.yunke.common.net.entity.ScriptLibraryEntity)));
        }
        String v0_6;
        String v0_5 = this.getIntent();
        if (v0_5 == null) {
            v0_6 = "";
        } else {
            v0_6 = v0_5.getStringExtra("groupName");
            if (v0_6 == null) {
            }
        }
        this.V(v0_6);
        return;
    }

    protected void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        if ((p7 == this.a) && ((p8 == -1) && (p9 != null))) {
            String v7_12 = p9.getData();
            if (v7_12 != null) {
                String v8_2 = this.getContentResolver().getType(v7_12);
                com.yunke.util.LogUtils v9_1 = com.yunke.util.LogUtils.a;
                com.yunke.helper.utils.TaskPushFileUtils v0_2 = new StringBuilder();
                v0_2.append("---mimeType--");
                v0_2.append(v8_2);
                v9_1.c(v0_2.toString());
                if (!android.text.TextUtils.isEmpty(v8_2)) {
                    java.io.File v2 = com.blankj.utilcode.util.s1.g(v7_12);
                    com.yunke.helper.utils.TaskPushFileUtils v0_5 = com.yunke.helper.utils.TaskPushFileUtils.a;
                    String v7_2 = v0_5.e(this, v7_12);
                    if (v7_2 == null) {
                        String v7_3 = v2.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "file.name");
                        if (v8_2 == null) {
                            v8_2 = "";
                        }
                        v7_2 = v0_5.d(v7_3, v8_2);
                    }
                    String v3 = v7_2;
                    String v7_5 = new StringBuilder();
                    v7_5.append("fileNameFromUri: ");
                    v7_5.append(v3);
                    v9_1.c(v7_5.toString());
                    String v7_7 = v2.getAbsolutePath();
                    String v8_5 = new StringBuilder();
                    v8_5.append("Selected file: ");
                    v8_5.append(v7_7);
                    v9_1.c(v8_5.toString());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "file");
                    if (v0_5.g(this, v2, v3, 52428800)) {
                        String v7_11 = v2.getAbsolutePath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_11, "file.absolutePath");
                        this.S("5", v7_11, v3);
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this, "无法识别文件，请重新获取");
                    return;
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p11)
    {
        java.util.List v11_28;
        String v0_0 = 0;
        if (p11 == null) {
            v11_28 = 0;
        } else {
            v11_28 = Integer.valueOf(p11.getId());
        }
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_4 = v1_1.clAdd.getId();
        if ((v11_28 == null) || (v11_28.intValue() != v1_4)) {
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_15 = this.b;
            if (v1_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_15 = 0;
            }
            com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_17 = v1_15.tvKey.getId();
            if ((v11_28 == null) || (v11_28.intValue() != v1_17)) {
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_25 = this.b;
                if (v1_25 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_25 = 0;
                }
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_0 = v1_25.tvBtn.getId();
                if ((v11_28 == null) || (v11_28.intValue() != v1_0)) {
                    com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_7 = this.b;
                    if (v1_7 != null) {
                        v0_0 = v1_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    String v0_2 = v0_0.tvLabel.getId();
                    if ((v11_28 != null) && (v11_28.intValue() == v0_2)) {
                        String v0_3 = Boolean.FALSE;
                        java.util.List v11_26 = new com.lxj.xpopup.XPopup$Builder(this).M(v0_3).N(v0_3);
                        com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_8 = this.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_8);
                        v11_26.r(new com.yunke.helper.dialog.MaterialLabelWheelDialog(this, v1_8).d0(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3(this))).P();
                    }
                } else {
                    java.util.List v11_1 = this.c;
                    if (v11_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                        v11_1 = 0;
                    }
                    if (v11_1.getData().size() > 0) {
                        if ((!this.h) && (this.Y())) {
                            java.util.List v11_6 = this.b;
                            if (v11_6 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v11_6 = 0;
                            }
                            if (android.text.TextUtils.isEmpty(v11_6.tvKey.getText())) {
                                com.yunke.common.util.a.b(this, "请设置关键词");
                                return;
                            }
                        }
                        String v2_0 = Boolean.FALSE;
                        java.util.List v11_16 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v2_0).Z(1).S(v2_0).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                        this.d = v11_16;
                        if (v11_16 != null) {
                            v11_16.P();
                        }
                        if (!this.Z()) {
                            this.a0();
                            return;
                        } else {
                            java.util.List v11_18 = this.c;
                            if (v11_18 != null) {
                                v0_0 = v11_18;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                            }
                            this.T(v0_0.getData());
                            return;
                        }
                    } else {
                        com.yunke.common.util.a.b(this, "请设置话术");
                        return;
                    }
                }
            } else {
                java.util.List v11_39 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.newTask.AddTaskTextTypeActivity);
                v11_39.putExtra("title", "新建关键词");
                v11_39.putExtra("hint", "多个关键词请换行输入");
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_21 = this.b;
                if (v1_21 != null) {
                    v0_0 = v1_21;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v11_39.putExtra("message", kotlin.text.StringsKt.replace$default(v0_0.tvKey.getText().toString(), ",", "\n", 0, 4, 0));
                String v0_13 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                if (v0_13 != null) {
                    v0_13.c(v11_39, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$$inlined$forActivityResult$default$1(this));
                    return;
                }
            }
        } else {
            java.util.List v11_29 = this.c;
            if (v11_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mNewsAdapter");
                v11_29 = 0;
            }
            if (v11_29.getData().size() < 5) {
                com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$3 v1_12 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).M(v1_12).N(v1_12).r(new com.yunke.helper.dialog.AddScriptLibraryTypeDialog(this, 0, 2, 0).j0(new com.yunke.helper.ui.wxWindows.scriptLibrary.AddIndividualScriptActivity$onClick$1(this))).P();
                return;
            }
        }
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0 = this.d;
        if (v0 != null) {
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAddIndividualScriptBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ndividualScriptActivity))");
        this.b = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
