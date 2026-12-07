package com.yunke.module_call.databinding;
public final class ItemBleDeviceBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivSignal;
    private final androidx.cardview.widget.CardView rootView;
    public final android.widget.TextView tvDeviceAddress;
    public final android.widget.TextView tvDeviceName;
    public final android.widget.TextView tvRssi;

    private ItemBleDeviceBinding(androidx.cardview.widget.CardView p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivSignal = p2;
        this.tvDeviceAddress = p3;
        this.tvDeviceName = p4;
        this.tvRssi = p5;
        return;
    }

    public static com.yunke.module_call.databinding.ItemBleDeviceBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.module_call.R$id.iv_signal;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = com.yunke.module_call.R$id.tv_device_address;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = com.yunke.module_call.R$id.tv_device_name;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = com.yunke.module_call.R$id.tv_rssi;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.module_call.databinding.ItemBleDeviceBinding(((androidx.cardview.widget.CardView) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ItemBleDeviceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ItemBleDeviceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ItemBleDeviceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ItemBleDeviceBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.item_ble_device, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ItemBleDeviceBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.cardview.widget.CardView getRoot()
    {
        return this.rootView;
    }
}
