package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistoryExtensionEmptyBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemAiHomeHistoryExtensionEmptyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding bind(android.view.View p2)
    {
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131362718));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131362718)));
        } else {
            return new com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding v2_1 = p2.inflate(2131559524, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistoryExtensionEmptyBinding.bind(v2_1);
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
