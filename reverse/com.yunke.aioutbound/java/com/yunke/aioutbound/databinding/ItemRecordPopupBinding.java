package com.yunke.aioutbound.databinding;
public final class ItemRecordPopupBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View lineView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;

    private ItemRecordPopupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.lineView = p2;
        this.tvContent = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRecordPopupBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemRecordPopupBinding v0_0 = jo3.lineView;
        android.view.View v1 = ww4.a(v0_0, p3);
        if (v1 != null) {
            v0_0 = jo3.tvContent;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemRecordPopupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemRecordPopupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRecordPopupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRecordPopupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRecordPopupBinding v2_1 = p2.inflate(ap3.item_record_popup, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRecordPopupBinding.bind(v2_1);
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
