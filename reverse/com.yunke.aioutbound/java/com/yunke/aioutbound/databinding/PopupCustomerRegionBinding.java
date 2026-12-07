package com.yunke.aioutbound.databinding;
public final class PopupCustomerRegionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView lvDibukuang;
    public final androidx.recyclerview.widget.RecyclerView lvXuanzediqu;
    public final android.widget.TextView popupClear;
    public final android.widget.TextView popupTitle;
    private final android.widget.LinearLayout rootView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout swipeRefreshHeader;

    private PopupCustomerRegionBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5, com.scwang.smart.refresh.layout.SmartRefreshLayout p6)
    {
        this.rootView = p1;
        this.lvDibukuang = p2;
        this.lvXuanzediqu = p3;
        this.popupClear = p4;
        this.popupTitle = p5;
        this.swipeRefreshHeader = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRegionBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.lv_dibukuang;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.lv_xuanzediqu;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.popup_clear;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.popup_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.swipe_refresh_header;
                        com.scwang.smart.refresh.layout.SmartRefreshLayout v8_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.PopupCustomerRegionBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRegionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerRegionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRegionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerRegionBinding v2_1 = p2.inflate(ap3.popup_customer_region, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerRegionBinding.bind(v2_1);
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
