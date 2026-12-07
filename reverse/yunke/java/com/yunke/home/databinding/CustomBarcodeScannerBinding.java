package com.yunke.home.databinding;
public final class CustomBarcodeScannerBinding implements androidx.viewbinding.ViewBinding {
    private final android.view.View rootView;
    public final com.journeyapps.barcodescanner.BarcodeView zxingBarcodeSurface;
    public final android.widget.TextView zxingStatusView;
    public final com.journeyapps.barcodescanner.ViewfinderView zxingViewfinderView;

    private CustomBarcodeScannerBinding(android.view.View p1, com.journeyapps.barcodescanner.BarcodeView p2, android.widget.TextView p3, com.journeyapps.barcodescanner.ViewfinderView p4)
    {
        this.rootView = p1;
        this.zxingBarcodeSurface = p2;
        this.zxingStatusView = p3;
        this.zxingViewfinderView = p4;
        return;
    }

    public static com.yunke.home.databinding.CustomBarcodeScannerBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.CustomBarcodeScannerBinding v0_0 = com.yunke.home.R$id.zxing_barcode_surface;
        String v1_2 = ((com.journeyapps.barcodescanner.BarcodeView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.zxing_status_view;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.zxing_viewfinder_view;
                com.journeyapps.barcodescanner.ViewfinderView v3_1 = ((com.journeyapps.barcodescanner.ViewfinderView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.CustomBarcodeScannerBinding(p4, v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.CustomBarcodeScannerBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(com.yunke.home.R$layout.custom_barcode_scanner, p2);
            return com.yunke.home.databinding.CustomBarcodeScannerBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
