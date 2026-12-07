package com.yunke.aioutbound.databinding;
public final class ActivityPromptWordBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etContent;
    public final com.yunke.aioutbound.databinding.ViewNullBinding nullLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvCount;

    private ActivityPromptWordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, com.yunke.aioutbound.databinding.ViewNullBinding p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.etContent = p2;
        this.nullLayout = p3;
        this.tvAdd = p4;
        this.tvCount = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptWordBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.etContent;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.nullLayout;
            android.view.View v1_3 = ww4.a(v0_0, p8);
            if (v1_3 != null) {
                com.yunke.aioutbound.databinding.ViewNullBinding v5 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_3);
                v0_0 = jo3.tvAdd;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvCount;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ActivityPromptWordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptWordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityPromptWordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptWordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityPromptWordBinding v2_1 = p2.inflate(ap3.activity_prompt_word, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityPromptWordBinding.bind(v2_1);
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
