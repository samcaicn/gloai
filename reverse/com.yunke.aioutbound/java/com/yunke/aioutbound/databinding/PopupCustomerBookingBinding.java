package com.yunke.aioutbound.databinding;
public final class PopupCustomerBookingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.NumberPicker npDay;
    public final android.widget.NumberPicker npHour;
    public final android.widget.NumberPicker npMinute;
    public final android.widget.NumberPicker npMonth;
    public final android.widget.NumberPicker npYear;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;

    private PopupCustomerBookingBinding(android.widget.LinearLayout p1, android.widget.NumberPicker p2, android.widget.NumberPicker p3, android.widget.NumberPicker p4, android.widget.NumberPicker p5, android.widget.NumberPicker p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.npDay = p2;
        this.npHour = p3;
        this.npMinute = p4;
        this.npMonth = p5;
        this.npYear = p6;
        this.tvCancel = p7;
        this.tvConfirm = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerBookingBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.npDay;
        android.widget.NumberPicker v4_1 = ((android.widget.NumberPicker) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.npHour;
            android.widget.NumberPicker v5_0 = ((android.widget.NumberPicker) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.npMinute;
                android.widget.NumberPicker v6_1 = ((android.widget.NumberPicker) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.npMonth;
                    android.widget.NumberPicker v7_1 = ((android.widget.NumberPicker) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.npYear;
                        android.widget.NumberPicker v8_1 = ((android.widget.NumberPicker) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCancel;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvConfirm;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.PopupCustomerBookingBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerBookingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerBookingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerBookingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerBookingBinding v2_1 = p2.inflate(ap3.popup_customer_booking, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerBookingBinding.bind(v2_1);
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
