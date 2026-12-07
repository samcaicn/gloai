package com.yunke.helper.ui.databinding;
public final class SheetWidgetDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSheetAdd;
    public final android.widget.ImageView ivSheetClose;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.helper.ui.databinding.ItemWidgetGalleryPreviewBinding sheetPreview;
    public final android.widget.TextView tvSheetWidgetDesc;
    public final android.widget.TextView tvSheetWidgetName;

    private SheetWidgetDetailBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.ImageView p3, com.yunke.helper.ui.databinding.ItemWidgetGalleryPreviewBinding p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btnSheetAdd = p2;
        this.ivSheetClose = p3;
        this.sheetPreview = p4;
        this.tvSheetWidgetDesc = p5;
        this.tvSheetWidgetName = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.SheetWidgetDetailBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362007;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362007));
        if (v4_1 != null) {
            v0_0 = 2131363755;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363755));
            if (v5_0 != null) {
                v0_0 = 2131364546;
                android.view.View v1_0 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364546);
                if (v1_0 != null) {
                    com.yunke.helper.ui.databinding.ItemWidgetGalleryPreviewBinding v6 = com.yunke.helper.ui.databinding.ItemWidgetGalleryPreviewBinding.bind(v1_0);
                    v0_0 = 2131365901;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365901));
                    if (v7_1 != null) {
                        v0_0 = 2131365902;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365902));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.SheetWidgetDetailBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.SheetWidgetDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.SheetWidgetDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.SheetWidgetDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.SheetWidgetDetailBinding v2_1 = p2.inflate(2131560434, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.SheetWidgetDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
