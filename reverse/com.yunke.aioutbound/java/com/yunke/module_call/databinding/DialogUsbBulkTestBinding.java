package com.yunke.module_call.databinding;
public final class DialogUsbBulkTestBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollLog;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvLog;
    public final android.widget.TextView tvTitle;

    private DialogUsbBulkTestBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ScrollView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.scrollLog = p2;
        this.tvCancel = p3;
        this.tvConfirm = p4;
        this.tvContent = p5;
        this.tvLog = p6;
        this.tvTitle = p7;
        return;
    }

    public static com.yunke.module_call.databinding.DialogUsbBulkTestBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.module_call.R$id.scrollLog;
        android.widget.ScrollView v4_1 = ((android.widget.ScrollView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tvCancel;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tvConfirm;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tvContent;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.module_call.R$id.tvLog;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.module_call.R$id.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.module_call.databinding.DialogUsbBulkTestBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.DialogUsbBulkTestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.DialogUsbBulkTestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.DialogUsbBulkTestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.DialogUsbBulkTestBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.dialog_usb_bulk_test, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.DialogUsbBulkTestBinding.bind(v2_1);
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
