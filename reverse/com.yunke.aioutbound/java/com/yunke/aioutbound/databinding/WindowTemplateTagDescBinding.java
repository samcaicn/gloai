package com.yunke.aioutbound.databinding;
public final class WindowTemplateTagDescBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivArrow;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollDesc;
    public final android.widget.TextView tvDesc;

    private WindowTemplateTagDescBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.core.widget.NestedScrollView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivArrow = p2;
        this.scrollDesc = p3;
        this.tvDesc = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding v0_0 = jo3.ivArrow;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.scrollDesc;
            androidx.core.widget.NestedScrollView v2_1 = ((androidx.core.widget.NestedScrollView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvDesc;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding v2_1 = p2.inflate(ap3.window_template_tag_desc, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.WindowTemplateTagDescBinding.bind(v2_1);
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
