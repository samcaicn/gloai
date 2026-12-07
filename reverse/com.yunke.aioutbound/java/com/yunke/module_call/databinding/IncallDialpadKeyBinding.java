package com.yunke.module_call.databinding;
public final class IncallDialpadKeyBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView dialpadKeyLetters;
    public final android.widget.TextView dialpadKeyNumber;
    private final android.widget.LinearLayout rootView;

    private IncallDialpadKeyBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.dialpadKeyLetters = p2;
        this.dialpadKeyNumber = p3;
        return;
    }

    public static com.yunke.module_call.databinding.IncallDialpadKeyBinding bind(android.view.View p3)
    {
        com.yunke.module_call.databinding.IncallDialpadKeyBinding v0_0 = com.yunke.module_call.R$id.dialpad_key_letters;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = com.yunke.module_call.R$id.dialpad_key_number;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.module_call.databinding.IncallDialpadKeyBinding(((android.widget.LinearLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.IncallDialpadKeyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.IncallDialpadKeyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.IncallDialpadKeyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.IncallDialpadKeyBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.incall_dialpad_key, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.IncallDialpadKeyBinding.bind(v2_1);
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
