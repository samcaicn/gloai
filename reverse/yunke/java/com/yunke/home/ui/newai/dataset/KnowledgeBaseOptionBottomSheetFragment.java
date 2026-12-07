package com.yunke.home.ui.newai.dataset;
public final class KnowledgeBaseOptionBottomSheetFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment$Companion Companion;

    static KnowledgeBaseOptionBottomSheetFragment()
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment.Companion = new com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment$Companion(0);
        return;
    }

    public KnowledgeBaseOptionBottomSheetFragment()
    {
        return;
    }

    public static synthetic void w(com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment p0, com.yunke.home.model.response.Dataset p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment.z(p0, p1, p2, p3);
        return;
    }

    public static synthetic void x(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.content.DialogInterface p1)
    {
        com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment.y(p0, p1);
        return;
    }

    private static final void y(com.google.android.material.bottomsheet.BottomSheetDialog p0, android.content.DialogInterface p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$dialog");
        android.view.View v0_1 = p0.findViewById(com.google.android.material.R$id.design_bottom_sheet);
        if (v0_1 != null) {
            v0_1.setBackgroundColor(0);
        }
        return;
    }

    public static final void z(com.yunke.home.ui.newai.dataset.KnowledgeBaseOptionBottomSheetFragment p2, com.yunke.home.model.response.Dataset p3, int p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$dataset");
        androidx.fragment.app.FragmentManager v5_2 = p2.getParentFragment();
        if (v5_2 != null) {
            androidx.fragment.app.FragmentManager v5_3 = v5_2.getChildFragmentManager();
            if (v5_3 != null) {
                android.os.Bundle v0_1 = new android.os.Bundle();
                v0_1.putParcelable("dataset", p3);
                v0_1.putInt("position", p4);
                v5_3.setFragmentResult("knowledge_base_option_request_delete", v0_1);
            }
        }
        p2.dismiss();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.BottomDialog);
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p1)
    {
        com.google.android.material.bottomsheet.BottomSheetDialog v0_0 = super.onCreateDialog(p1);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.BottomSheetDialog v0_1 = ((com.google.android.material.bottomsheet.BottomSheetDialog) v0_0);
        v0_1.setOnShowListener(new com.yunke.home.ui.newai.dataset.h(v0_1));
        return v0_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p4, android.view.ViewGroup p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "inflater");
        com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding v4_1 = com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding.inflate(p4, p5, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "inflate(...)");
        com.yunke.home.model.response.Dataset v5_4 = this.getArguments();
        if (v5_4 != null) {
            com.yunke.home.model.response.Dataset v5_2 = ((com.yunke.home.model.response.Dataset) v5_4.getParcelable("dataset"));
            if (v5_2 != null) {
                android.widget.TextView v0_1 = this.getArguments();
                int v1 = -1;
                if (v0_1 != null) {
                    v1 = v0_1.getInt("position", -1);
                }
                v4_1.tvDeleteKnowledgeBase.setOnClickListener(new com.yunke.home.ui.newai.dataset.i(this, v5_2, v1));
                androidx.constraintlayout.widget.ConstraintLayout v3_1 = v4_1.getRoot();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getRoot(...)");
                return v3_1;
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = v4_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getRoot(...)");
        return v3_2;
    }
}
