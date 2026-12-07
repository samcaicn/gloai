package com.yunke.home.ui.interactionbank.comment;
public final class ShowCommentFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public int e;
    public String f;
    public androidx.activity.result.ActivityResultLauncher g;
    public final kotlin.c h;

    public ShowCommentFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel), new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.c0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.a0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment.d0(p0, p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, int p1)
    {
        p0.W(p1);
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, int p1)
    {
        p0.X(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter O(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0)
    {
        return p0.Y();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher P(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int Q(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String R(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel S(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0)
    {
        return p0.Z();
    }

    public static final synthetic void T(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void U(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p0, int p1)
    {
        p0.e0(p1);
        return;
    }

    private final void W(int p8)
    {
        com.yunke.home.model.db.table.CommentMaterialEntity v0_2 = ((com.yunke.home.model.db.table.CommentMaterialEntity) this.Y().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    private final void X(int p7)
    {
        com.yunke.home.model.db.table.CommentMaterialEntity v0_2 = ((com.yunke.home.model.db.table.CommentMaterialEntity) this.Y().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$b v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_reply_voice_title);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_del_voice_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$b(this, p7, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public static final void a0(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4.getResultCode() == -1) {
            com.yunke.home.model.db.table.CommentMaterialEntity v4_3 = p4.getData();
            if (v4_3 != null) {
                com.yunke.home.model.db.table.CommentMaterialEntity v4_2 = ((com.yunke.home.model.db.table.CommentMaterialEntity) v4_3.getParcelableExtra("RETURN_DATA"));
                if (v4_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                    Object[] v2_1 = new Object[0];
                    timber.log.Timber.a.a(v4_2.toString(), v2_1);
                    p3.Y().add(v4_2);
                    p3.r();
                }
            }
        }
        return;
    }

    private final void b0()
    {
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.comment_interaction));
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$e(this));
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).tvAdd.setOnClickListener(new com.yunke.home.ui.interactionbank.comment.c(this));
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).tvAdd.setText(this.getString(com.yunke.home.R$string.add_interaction_comment));
        ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).tvSearchBtn.setOnClickListener(new com.yunke.home.ui.interactionbank.comment.d(this));
        android.widget.EditText v0_16 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).etSearch;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "etSearch");
        v0_16.addTextChangedListener(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$d(this));
        return;
    }

    public static final void c0(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        int v4_1 = p3.g;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v4_1 = 0;
        }
        android.content.Intent v3_1 = p3.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v4_1.launch(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion.build2$default(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity.Companion, v3_1, 0, 2, 0));
        return;
    }

    public static final void d0(com.yunke.home.ui.interactionbank.comment.ShowCommentFragment p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v2_10 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) p1.getVb()).etSearch.getText();
        if (v2_10 == null) {
            v2_2 = 0;
        } else {
            com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v2_1 = v2_10.toString();
            if (v2_1 == null) {
            } else {
                v2_2 = kotlin.text.StringsKt__StringsKt.T0(v2_1).toString();
            }
        }
        p1.f = v2_2;
        p1.e = 0;
        if ((v2_2 != null) && (v2_2.length() != 0)) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v2_5 = p1.Z();
            String v0_1 = p1.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_5.h(v0_1, p1.e);
            return;
        } else {
            p1.Z().f(p1.e);
            return;
        }
    }

    private final void e0(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$f(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    private final void f0()
    {
        androidx.lifecycle.LiveData v0_1 = this.Z().e();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$c v3_1 = new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$c;
        v3_1(new com.yunke.home.ui.interactionbank.comment.ShowCommentFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v0_0 = this.f;
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v0_3 = this.Z();
            String v1 = this.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1);
            v0_3.h(v1, this.e);
            return;
        } else {
            this.Z().f(this.e);
            return;
        }
    }

    public void C()
    {
        super.C();
        this.e = 0;
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v0_2 = this.f;
        if ((v0_2 != null) && (v0_2.length() != 0)) {
            com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel v0_4 = this.Z();
            String v1 = this.f;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1);
            v0_4.h(v1, this.e);
            return;
        } else {
            this.Z().f(this.e);
            return;
        }
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter v1 = this.Y();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowInteractionListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter Y()
    {
        return ((com.yunke.home.ui.interactionbank.comment.ShowCommentAdapter) this.h.getValue());
    }

    public final com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel Z()
    {
        return ((com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v2_2 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.interactionbank.comment.e(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "registerForActivityResult(...)");
        this.g = v2_2;
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.b0();
        this.f0();
        this.c();
        return;
    }
}
