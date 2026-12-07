package com.yunke.home.databinding;
public final class ActivityQrScanBinding implements androidx.viewbinding.ViewBinding {
    public final com.journeyapps.barcodescanner.DecoratedBarcodeView barcodeScanner;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.Toolbar toolbar;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvTitle;

    private ActivityQrScanBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.journeyapps.barcodescanner.DecoratedBarcodeView p2, androidx.appcompat.widget.Toolbar p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.barcodeScanner = p2;
        this.toolbar = p3;
        this.tvHint = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.home.databinding.ActivityQrScanBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.barcodeScanner;
        com.journeyapps.barcodescanner.DecoratedBarcodeView v4_1 = ((com.journeyapps.barcodescanner.DecoratedBarcodeView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.toolbar;
            androidx.appcompat.widget.Toolbar v5_0 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_hint;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.ActivityQrScanBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityQrScanBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityQrScanBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityQrScanBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityQrScanBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_qr_scan, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityQrScanBinding.bind(v2_1);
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
