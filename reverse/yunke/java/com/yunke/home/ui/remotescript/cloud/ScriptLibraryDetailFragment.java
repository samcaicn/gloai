package com.yunke.home.ui.remotescript.cloud;
public final class ScriptLibraryDetailFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public com.yunke.home.model.response.ScriptLibrary c;
    public String d;
    public String e;
    public boolean f;

    static ScriptLibraryDetailFragment()
    {
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.Companion = new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$Companion(0);
        return;
    }

    public ScriptLibraryDetailFragment()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$scriptId$2(this));
        this.b = kotlin.d.a(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$viewModel$2(this));
        this.d = "";
        this.e = "";
        return;
    }

    public static synthetic void A(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.O(p0, p1, p2);
        return;
    }

    public static final synthetic void B(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, com.yunke.home.model.response.ScriptLibrary p1)
    {
        p0.K(p1);
        return;
    }

    public static final synthetic boolean C(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0)
    {
        return p0.f;
    }

    public static final synthetic long D(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p2)
    {
        return p2.L();
    }

    public static final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel E(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0)
    {
        return p0.M();
    }

    public static final synthetic void F(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0)
    {
        p0.N();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, String p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, String p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0)
    {
        p0.W();
        return;
    }

    private final void N()
    {
        if (!this.R()) {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            new android.app.AlertDialog$Builder(this.requireContext()).setTitle("提示").setMessage("内容已修改，是否保存？").setPositiveButton("保存", new com.yunke.home.ui.remotescript.cloud.i(this)).setNegativeButton("不保存", new com.yunke.home.ui.remotescript.cloud.j(this)).setNeutralButton("取消", 0).show();
            return;
        }
    }

    public static final void O(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.T(1);
        return;
    }

    public static final void P(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.android.lib.base.fragment.tools.b.c(p1, 0, 1, 0);
        return;
    }

    private final void Q()
    {
        ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$a(this));
        androidx.activity.OnBackPressedDispatcher v0_1 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getViewLifecycleOwner(...)");
        v0_1.addCallback(v1_0, new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$initTitleBar$2(this));
        return;
    }

    private final boolean R()
    {
        boolean v0_1;
        boolean v0_6 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etTitle.getText();
        String v1_1 = 0;
        if (!v0_6) {
            v0_1 = 0;
        } else {
            boolean v0_7 = v0_6.toString();
            if (!v0_7) {
            } else {
                v0_1 = kotlin.text.StringsKt__StringsKt.T0(v0_7).toString();
            }
        }
        String v2 = "";
        if (!v0_1) {
            v0_1 = "";
        }
        String v3_3 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etContent.getText();
        if (v3_3 != null) {
            String v3_4 = v3_3.toString();
            if (v3_4 != null) {
                v1_1 = kotlin.text.StringsKt__StringsKt.T0(v3_4).toString();
            }
        }
        if (v1_1 != null) {
            v2 = v1_1;
        }
        if ((kotlin.jvm.internal.Intrinsics.areEqual(v0_1, this.d)) && (kotlin.jvm.internal.Intrinsics.areEqual(v2, this.e))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void S()
    {
        this.M().j().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$b(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$observeData$1(this)));
        this.M().i().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$b(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$observeData$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.M().h();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$b v4_1 = new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$b;
        v4_1(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$observeData$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static synthetic void U(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.T(p1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.P(p0, p1, p2);
        return;
    }

    public final void K(com.yunke.home.model.response.ScriptLibrary p3)
    {
        this.c = p3;
        String v0_1 = p3.getTitle();
        String v1 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        this.d = v0_1;
        android.widget.EditText v3_10 = p3.getContent();
        if (v3_10 != null) {
            v1 = v3_10;
        }
        this.e = v1;
        ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etTitle.setText(this.d);
        ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etContent.setText(this.e);
        ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etContent.setSelection(this.e.length());
        return;
    }

    public final long L()
    {
        return ((Number) this.a.getValue()).longValue();
    }

    public final com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel M()
    {
        return ((com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel) this.b.getValue());
    }

    public final void T(boolean p7)
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            String v1_1;
            String v1_6 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etTitle.getText();
            if (v1_6 == null) {
                v1_1 = 0;
            } else {
                String v1_0 = v1_6.toString();
                if (v1_0 == null) {
                } else {
                    v1_1 = kotlin.text.StringsKt__StringsKt.T0(v1_0).toString();
                }
            }
            String v3 = "";
            if (v1_1 == null) {
                v1_1 = "";
            }
            boolean v4_5;
            boolean v4_3 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).etContent.getText();
            if (!v4_3) {
                v4_5 = 0;
            } else {
                boolean v4_4 = v4_3.toString();
                if (!v4_4) {
                } else {
                    v4_5 = kotlin.text.StringsKt__StringsKt.T0(v4_4).toString();
                }
            }
            if (v4_5) {
                v3 = v4_5;
            }
            if (v1_1.length() != 0) {
                if (v3.length() != 0) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_1, this.d)) || (!kotlin.jvm.internal.Intrinsics.areEqual(v3, this.e))) {
                        this.f = p7;
                        this.M().l(v0_0, v1_1, v3);
                        return;
                    } else {
                        if (p7 != 0) {
                            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
                        }
                    }
                } else {
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel v6_2 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v6_2, "剧本内容不能为空");
                    return;
                }
            } else {
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailViewModel v6_3 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v6_3, "请输入剧本标题");
                return;
            }
        }
        return;
    }

    public final void V()
    {
        android.widget.TextView v1 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) this.getVb()).btnDelete;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "btnDelete");
        x.c.n(v1, 0, new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$setupDeleteButton$1(this), 1, 0);
        return;
    }

    public final void W()
    {
        String v0_6;
        String v0_0 = this.c;
        if (v0_0 == null) {
            v0_6 = "该剧本";
        } else {
            v0_6 = v0_0.getTitle();
            if (v0_6 == null) {
            } else {
                if (kotlin.text.StringsKt__StringsKt.W(v0_6)) {
                    v0_6 = "未命名剧本";
                }
            }
        }
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        String v3_2 = new StringBuilder();
        v3_2.append("确定删除「");
        v3_2.append(v0_6);
        v3_2.append("」吗？");
        com.yunke.home.ui.dialog.DelDialog v1_1 = new com.yunke.home.ui.dialog.DelDialog(v2, "删除剧本", v3_2.toString());
        v1_1.S(new com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment$c(this));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_1).J();
        return;
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        this.f = 0;
        return;
    }

    public void onViewPrepared(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        this.Q();
        this.V();
        this.S();
        if (this.L() <= 0) {
            int v4_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v4_1, "剧本不存在");
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            this.M().k(this.L());
            return;
        }
    }
}
