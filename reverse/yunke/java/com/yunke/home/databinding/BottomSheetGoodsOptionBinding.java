package com.yunke.home.databinding;
public final class BottomSheetGoodsOptionBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View divider;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvEdit;

    private BottomSheetGoodsOptionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.divider = p2;
        this.tvDelete = p3;
        this.tvEdit = p4;
        return;
    }

    public static com.yunke.home.databinding.BottomSheetGoodsOptionBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.BottomSheetGoodsOptionBinding v0_0 = com.yunke.home.R$id.divider;
        String v1_1 = androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0);
        if (v1_1 != null) {
            v0_0 = com.yunke.home.R$id.tv_delete;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_edit;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.BottomSheetGoodsOptionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.BottomSheetGoodsOptionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.BottomSheetGoodsOptionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.BottomSheetGoodsOptionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.BottomSheetGoodsOptionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.bottom_sheet_goods_option, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.BottomSheetGoodsOptionBinding.bind(v2_1);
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
