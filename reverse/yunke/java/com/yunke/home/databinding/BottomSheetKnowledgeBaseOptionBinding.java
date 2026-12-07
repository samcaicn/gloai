package com.yunke.home.databinding;
public final class BottomSheetKnowledgeBaseOptionBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDeleteKnowledgeBase;

    private BottomSheetKnowledgeBaseOptionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.tvDeleteKnowledgeBase = p2;
        return;
    }

    public static com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding bind(android.view.View p2)
    {
        NullPointerException v0_0 = com.yunke.home.R$id.tv_delete_knowledge_base;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p2, v0_0));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
        } else {
            return new com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.bottom_sheet_knowledge_base_option, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.BottomSheetKnowledgeBaseOptionBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
