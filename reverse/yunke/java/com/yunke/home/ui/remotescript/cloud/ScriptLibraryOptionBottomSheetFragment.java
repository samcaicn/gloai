package com.yunke.home.ui.remotescript.cloud;
public final class ScriptLibraryOptionBottomSheetFragment extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    public static final com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment$Companion Companion;

    static ScriptLibraryOptionBottomSheetFragment()
    {
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment.Companion = new com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment$Companion(0);
        return;
    }

    public ScriptLibraryOptionBottomSheetFragment()
    {
        return;
    }

    public static synthetic void w(com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment p0, com.yunke.home.model.response.ScriptLibrary p1, android.view.View p2)
    {
        com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.remotescript.cloud.ScriptLibraryOptionBottomSheetFragment p2, com.yunke.home.model.response.ScriptLibrary p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$script");
        androidx.fragment.app.FragmentManager v4_2 = p2.getParentFragmentManager();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putParcelable("script", p3);
        v4_2.setFragmentResult("script_library_option_request_delete", v0_1);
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
        com.yunke.home.databinding.BottomSheetScriptLibraryOptionBinding v3_1 = com.yunke.home.databinding.BottomSheetScriptLibraryOptionBinding.inflate(p3, p4, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "inflate(...)");
        com.yunke.home.model.response.ScriptLibrary v4_4 = this.getArguments();
        if (v4_4 != null) {
            com.yunke.home.model.response.ScriptLibrary v4_2 = ((com.yunke.home.model.response.ScriptLibrary) v4_4.getParcelable("script"));
            if (v4_2 != null) {
                v3_1.tvDelete.setOnClickListener(new com.yunke.home.ui.remotescript.cloud.k(this, v4_2));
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
