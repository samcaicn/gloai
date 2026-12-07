package com.yunke.home.ui.alai.document;
public final class ALCreateDocumentFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.home.model.response.Dataset b;
    public String c;
    public String d;
    public boolean e;
    public final androidx.activity.result.ActivityResultLauncher f;

    public ALCreateDocumentFragment()
    {
        androidx.activity.result.ActivityResultLauncher v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.alai.document.ALCreateDocumentViewModel), new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$special$$inlined$viewModels$default$5(this, v0_6));
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$GetContent(), new com.yunke.home.ui.alai.document.c(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.f = v0_5;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.document.ALCreateDocumentFragment.M(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.document.ALCreateDocumentFragment.N(p0, p1);
        return;
    }

    public static final synthetic Object C(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.net.Uri p1, kotlin.coroutines.c p2)
    {
        return p0.I(p1, p2);
    }

    public static final synthetic String D(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.net.Uri p1)
    {
        return p0.J(p1);
    }

    public static final synthetic com.yunke.home.ui.alai.document.ALCreateDocumentViewModel E(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0)
    {
        return p0.K();
    }

    public static final synthetic void F(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final void M(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.f.launch("*/*");
        return;
    }

    public static final void N(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.P();
        return;
    }

    public static final void O(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p1, android.net.Uri p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p2 != null) {
            p1.L(p2);
        }
        return;
    }

    private final void P()
    {
        if (!this.e) {
            String v4 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).etTitle.getText().toString()).toString();
            if (!android.text.TextUtils.isEmpty(v4)) {
                com.yunke.home.model.response.Dataset v3 = this.b;
                if (v3 != null) {
                    String v6 = this.c;
                    if ((v6 != null) && (!kotlin.text.StringsKt__StringsKt.W(v6))) {
                        androidx.lifecycle.LifecycleCoroutineScope v0_7;
                        androidx.lifecycle.LifecycleCoroutineScope v0_4 = this.d;
                        if (v0_4 == null) {
                            v0_7 = 0;
                        } else {
                            androidx.lifecycle.LifecycleCoroutineScope v0_6 = kotlin.text.StringsKt__StringsKt.L0(v0_4, 46, "");
                            if (v0_6 == null) {
                            } else {
                                v0_7 = v0_6.toLowerCase(java.util.Locale.ROOT);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "toLowerCase(...)");
                            }
                        }
                        String v5_1 = v0_7;
                        if ((v5_1 != null) && ((!kotlin.text.StringsKt__StringsKt.W(v5_1)) && (com.yunke.home.ui.alai.document.d.a().contains(v5_1)))) {
                            this.e = 1;
                            ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).slBtn.setEnabled(0);
                            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$submit$1(this, v3, v4, v5_1, v6, 0), 3, 0);
                            return;
                        } else {
                            androidx.lifecycle.LifecycleCoroutineScope v0_19 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v0_19, "文件类型不支持，仅支持：.xlsx、.pdf、.xls、.txt、.csv、.docx、.md");
                            return;
                        }
                    } else {
                        androidx.lifecycle.LifecycleCoroutineScope v0_20 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v0_20, "请选择要上传的文件");
                        return;
                    }
                }
            } else {
                com.android.lib.base.utils.l v13_3 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v13_3, "请输入文档标题");
                return;
            }
        }
        return;
    }

    private final void Q()
    {
        androidx.lifecycle.LiveData v0_1 = this.K().d();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.alai.document.d$a v3_1 = new com.yunke.home.ui.alai.document.d$a;
        v3_1(new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$a(this));
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).tvFileTemp.setVisibility(8);
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).etTags.setVisibility(8);
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).cbToVector.setVisibility(8);
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).btnSelectFile.setOnClickListener(new com.yunke.home.ui.alai.document.a(this));
        ((com.yunke.home.databinding.FragmentCreateDocumentAlBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.alai.document.b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.alai.document.ALCreateDocumentFragment p0, android.net.Uri p1)
    {
        com.yunke.home.ui.alai.document.ALCreateDocumentFragment.O(p0, p1);
        return;
    }

    public final Object I(android.net.Uri p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$copyUriToCacheFile$2(this, p4, 0), p5);
    }

    public final String J(android.net.Uri p7)
    {
        android.database.Cursor v6_2 = this.requireContext().getContentResolver().query(p7, 0, 0, 0, 0);
        if (v6_2 == null) {
            return 0;
        } else {
            try {
                Throwable v0_5;
                if (!v6_2.moveToFirst()) {
                    v0_5 = 0;
                } else {
                    Throwable v0_2 = v6_2.getColumnIndex("_display_name");
                    if (v0_2 < null) {
                    } else {
                        v0_5 = v6_2.getString(v0_2);
                    }
                }
            } catch (Throwable v0_3) {
                Throwable v7_2 = v0_3;
                try {
                    throw v7_2;
                } catch (Throwable v0_4) {
                    kotlin.io.b.a(v6_2, v7_2);
                    throw v0_4;
                }
            }
            kotlin.io.b.a(v6_2, 0);
            return v0_5;
        }
    }

    public final com.yunke.home.ui.alai.document.ALCreateDocumentViewModel K()
    {
        return ((com.yunke.home.ui.alai.document.ALCreateDocumentViewModel) this.a.getValue());
    }

    public final void L(android.net.Uri p7)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.alai.document.ALCreateDocumentFragment$handleFileSelected$1(this, p7, 0), 3, 0);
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
        this.Q();
        return;
    }
}
