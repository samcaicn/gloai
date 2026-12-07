package com.yunke.home.ui.newai.document;
public final class CreateDocumentFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.home.model.response.Dataset b;
    public String c;
    public String d;
    public String e;
    public boolean f;
    public String g;
    public String h;
    public final androidx.activity.result.ActivityResultLauncher i;

    public CreateDocumentFragment()
    {
        androidx.activity.result.ActivityResultLauncher v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.newai.document.CreateDocumentFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.newai.document.CreateDocumentFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.document.CreateDocumentViewModel), new com.yunke.home.ui.newai.document.CreateDocumentFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.newai.document.CreateDocumentFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.newai.document.CreateDocumentFragment$special$$inlined$viewModels$default$5(this, v0_6));
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$GetContent(), new com.yunke.home.ui.newai.document.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.i = v0_5;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment.V(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.net.Uri p1)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment.X(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment.U(p0, p1);
        return;
    }

    public static final synthetic Object D(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.net.Uri p1, kotlin.coroutines.c p2)
    {
        return p0.N(p1, p2);
    }

    public static final synthetic String E(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.net.Uri p1)
    {
        return p0.R(p1);
    }

    public static final synthetic String F(com.yunke.home.ui.newai.document.CreateDocumentFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.newai.document.CreateDocumentViewModel G(com.yunke.home.ui.newai.document.CreateDocumentFragment p0)
    {
        return p0.S();
    }

    public static final synthetic void H(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    private final Object N(android.net.Uri p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.newai.document.CreateDocumentFragment$copyUriToCacheFile$2(this, p4, 0), p5);
    }

    public static final String Q(String p3)
    {
        if ((p3 != null) && (!kotlin.text.StringsKt__StringsKt.W(p3))) {
            String v3_1 = kotlin.text.StringsKt__StringsKt.L0(p3, 46, "").toLowerCase(java.util.Locale.ROOT);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "toLowerCase(...)");
            if ((v3_1.length() > 1) && (com.yunke.home.ui.newai.document.e.a().contains(v3_1))) {
                return v3_1;
            }
        }
        return 0;
    }

    private final String R(android.net.Uri p9)
    {
        String v1 = 0;
        try {
            android.net.Uri v3 = p9;
        } catch (Exception) {
            v3 = p9;
            if (v1 == null) {
                v1 = v3.getLastPathSegment();
            }
            return v1;
        } catch (Exception) {
        }
        android.database.Cursor v8_1 = this.requireContext().getContentResolver().query(p9, 0, 0, 0, 0);
        if (v8_1 == null) {
        } else {
            try {
                String v9_5;
                if (!v8_1.moveToFirst()) {
                    v9_5 = 0;
                } else {
                    String v9_3 = v8_1.getColumnIndex("_display_name");
                    if (v9_3 < null) {
                    } else {
                        v9_5 = v8_1.getString(v9_3);
                    }
                }
            } catch (Throwable v0_0) {
                String v9_4 = v0_0;
                try {
                    throw v9_4;
                } catch (Throwable v0_1) {
                    kotlin.io.b.a(v8_1, v9_4);
                    throw v0_1;
                }
            }
            kotlin.io.b.a(v8_1, 0);
            v1 = v9_5;
        }
    }

    private final void T(android.net.Uri p8)
    {
        this.d = 0;
        this.g = 0;
        this.h = 0;
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.newai.document.CreateDocumentFragment$handleFileSelected$1(this, p8, 0), 3, 0);
        return;
    }

    public static final void U(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.i.launch("*/*");
        return;
    }

    public static final void V(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.O();
        return;
    }

    public static final void W(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Y();
        return;
    }

    public static final void X(com.yunke.home.ui.newai.document.CreateDocumentFragment p1, android.net.Uri p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p2 != null) {
            p1.T(p2);
        }
        return;
    }

    private final void Z()
    {
        androidx.lifecycle.LiveData v0_1 = this.S().d();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.document.e$a v3_1 = new com.yunke.home.ui.newai.document.e$a;
        v3_1(new com.yunke.home.ui.newai.document.CreateDocumentFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.document.CreateDocumentFragment$a(this));
        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).btnSelectFile.setOnClickListener(new com.yunke.home.ui.newai.document.b(this));
        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).tvFileTemp.setOnClickListener(new com.yunke.home.ui.newai.document.c(this));
        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.newai.document.d(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.newai.document.CreateDocumentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.document.CreateDocumentFragment.W(p0, p1);
        return;
    }

    public final void O()
    {
        String v1_3;
        com.android.lib.base.utils.l v0_2 = new android.app.DownloadManager$Request(android.net.Uri.parse("https://yk-livem-cdn.yunkecn.com/livepatch/20260228/273B0143CE5045FDB0039E1282A8A121/5aedb27fdd68aaa64ba502f440ec847d.xlsx"));
        v0_2.setNotificationVisibility(1);
        v0_2.setTitle("Q&A问答对示例.faq.xlsx");
        v0_2.setDescription("模板文件下载");
        v0_2.setDestinationInExternalPublicDir(android.os.Environment.DIRECTORY_DOWNLOADS, "Q&A问答对示例.faq.xlsx");
        String v1_2 = this.requireContext().getSystemService("download");
        if (!(v1_2 instanceof android.app.DownloadManager)) {
            v1_3 = 0;
        } else {
            v1_3 = ((android.app.DownloadManager) v1_2);
        }
        if (v1_3 != null) {
            v1_3.enqueue(v0_2);
        }
        android.content.Context v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v3_1, "模板已加入下载，请到下载目录查看");
        return;
    }

    public final String P(String p1, String p2)
    {
        String v0_0;
        if (p1 == null) {
            v0_0 = 0;
        } else {
            String v0_2 = new java.io.File;
            v0_2(p1);
            v0_0 = v0_2.getName();
        }
        String v0_1 = com.yunke.home.ui.newai.document.CreateDocumentFragment.Q(v0_0);
        if (v0_1 == null) {
            v0_1 = com.yunke.home.ui.newai.document.CreateDocumentFragment.Q(p2);
        }
        return v0_1;
    }

    public final com.yunke.home.ui.newai.document.CreateDocumentViewModel S()
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentViewModel) this.a.getValue());
    }

    public final void Y()
    {
        if (!this.f) {
            String v3_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).etTitle.getText().toString()).toString();
            if (!android.text.TextUtils.isEmpty(v3_1)) {
                com.android.lib.base.utils.l v0_20;
                java.util.ArrayList v4_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).etTags.getText().toString()).toString();
                if (v4_1.length() != 0) {
                    com.android.lib.base.utils.l v0_16 = kotlin.text.StringsKt__StringsKt.z0(v4_1, new String[] {","}), 0, 0, 6, 0);
                    java.util.ArrayList v4_3 = new java.util.ArrayList(kotlin.collections.p.t(v0_16, 10));
                    com.android.lib.base.utils.l v0_17 = v0_16.iterator();
                    while (v0_17.hasNext()) {
                        v4_3.add(kotlin.text.StringsKt__StringsKt.T0(((String) v0_17.next())).toString());
                    }
                    v0_20 = new java.util.ArrayList();
                    String v5_5 = v4_3.size();
                    com.android.lib.base.utils.l v6_2 = 0;
                    while (v6_2 < v5_5) {
                        int v7_3 = v4_3.get(v6_2);
                        v6_2++;
                        if (((String) v7_3).length() > 0) {
                            v0_20.add(v7_3);
                        }
                    }
                } else {
                    v0_20 = kotlin.collections.o.j();
                }
                java.util.ArrayList v4_4 = v0_20;
                com.android.lib.base.utils.l v6_3 = ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).cbToVector.isChecked();
                com.android.lib.base.utils.l v0_25 = v4_4;
                java.util.ArrayList v4_5 = this.b;
                if (v4_5 != null) {
                    String v5_10 = this.g;
                    int v7_4 = this.h;
                    if ((v5_10 == null) || (v7_4 == 0)) {
                        int v8_5 = this.c;
                        if ((v8_5 != 0) && (!kotlin.text.StringsKt__StringsKt.W(v8_5))) {
                            int v7_0 = this.P(v8_5, this.e);
                            if (v7_0 != 0) {
                                this.f = 1;
                                ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).slBtn.setEnabled(0);
                                kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1(this, v7_0, v4_5, v3_1, v0_25, v6_3, v8_5, 0), 3, 0);
                                return;
                            } else {
                                android.content.Context v15_1 = this.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "requireContext(...)");
                                com.android.lib.base.utils.l.a.d(v15_1, "文件类型不支持，仅支持：.xlsx、.pdf、.xls、.txt、.csv、.doc、.docx、.md、.html、.jsonl");
                                return;
                            }
                        } else {
                            com.android.lib.base.utils.l v0_3 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v0_3, "请选择要上传的文件（仅支持一个文件）");
                            return;
                        }
                    } else {
                        this.f = 1;
                        ((com.yunke.home.databinding.FragmentCreateDocumentBinding) this.getVb()).slBtn.setEnabled(0);
                        this.S().c(v4_5.getId(), v3_1, v0_25, v5_10, v6_3, v7_4);
                        return;
                    }
                }
            } else {
                android.content.Context v15_3 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v15_3, "请输入文档标题");
                return;
            }
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        int v2_2 = this.getArguments();
        if (v2_2 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.home.model.response.Dataset) v2_2.getParcelable("key_dataset"));
        }
        this.b = v2_1;
        this.initView();
        this.Z();
        return;
    }
}
