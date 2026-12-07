package com.yunke.aioutbound.databinding;
public final class DialogWheelSpeechRateBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCancel;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvUnit;
    public final com.github.gzuliyujiang.wheelview.widget.WheelView wheelView;

    private DialogWheelSpeechRateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, com.github.gzuliyujiang.wheelview.widget.WheelView p6)
    {
        this.rootView = p1;
        this.tvCancel = p2;
        this.tvConfirm = p3;
        this.tvTitle = p4;
        this.tvUnit = p5;
        this.wheelView = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.tvCancel;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.tvConfirm;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvTitle;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvUnit;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.wheelView;
                        com.github.gzuliyujiang.wheelview.widget.WheelView v8_1 = ((com.github.gzuliyujiang.wheelview.widget.WheelView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding v2_1 = p2.inflate(ap3.dialog_wheel_speech_rate, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding.bind(v2_1);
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
