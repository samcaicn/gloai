package com.yunke.aioutbound.databinding;
public final class ActivityTwoWayCallSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout layoutTopCard;
    public final android.widget.LinearLayout llNoWaihu;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.Switch switchEnable;
    public final android.widget.TextView tvBindTitle;
    public final android.widget.TextView tvCallerLabel;
    public final android.widget.TextView tvModify;
    public final android.widget.TextView tvPhoneNumber;

    private ActivityTwoWayCallSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.Switch p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.layoutTopCard = p2;
        this.llNoWaihu = p3;
        this.switchEnable = p4;
        this.tvBindTitle = p5;
        this.tvCallerLabel = p6;
        this.tvModify = p7;
        this.tvPhoneNumber = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.layoutTopCard;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.ll_no_waihu;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.switchEnable;
                android.widget.Switch v6_1 = ((android.widget.Switch) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvBindTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCallerLabel;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvModify;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvPhoneNumber;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding v2_1 = p2.inflate(ap3.activity_two_way_call_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityTwoWayCallSettingBinding.bind(v2_1);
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
