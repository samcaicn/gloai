package com.yunke.home.ui.newai.dataset;
public final class DocumentOptionBottomSheetFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment$Companion Companion;

    static DocumentOptionBottomSheetFragment()
    {
        com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment.Companion = new com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment$Companion(0);
        return;
    }

    public DocumentOptionBottomSheetFragment()
    {
        return;
    }

    public static synthetic void w(com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment p0, com.yunke.home.model.response.Document p1, android.view.View p2)
    {
        com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.newai.dataset.DocumentOptionBottomSheetFragment p2, com.yunke.home.model.response.Document p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$doc");
        androidx.fragment.app.FragmentManager v4_2 = p2.getParentFragment();
        if (v4_2 != null) {
            androidx.fragment.app.FragmentManager v4_3 = v4_2.getChildFragmentManager();
            if (v4_3 != null) {
                android.os.Bundle v0_1 = new android.os.Bundle();
                v0_1.putParcelable("document", p3);
                v4_3.setFragmentResult("document_option_request_delete", v0_1);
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

    public android.view.View onCreateView(android.view.LayoutInflater p3, android.view.ViewGroup p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "inflater");
        com.yunke.home.databinding.BottomSheetDocumentOptionBinding v3_1 = com.yunke.home.databinding.BottomSheetDocumentOptionBinding.inflate(p3, p4, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "inflate(...)");
        com.yunke.home.model.response.Document v4_4 = this.getArguments();
        if (v4_4 != null) {
            com.yunke.home.model.response.Document v4_2 = ((com.yunke.home.model.response.Document) v4_4.getParcelable("document"));
            if (v4_2 != null) {
                v3_1.tvDeleteDocument.setOnClickListener(new com.yunke.home.ui.newai.dataset.e(this, v4_2));
                androidx.constraintlayout.widget.ConstraintLayout v2_1 = v3_1.getRoot();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getRoot(...)");
                return v2_1;
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_2 = v3_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getRoot(...)");
        return v2_2;
    }
}
