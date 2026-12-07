package com.yunke.aioutbound.databinding;
public final class ItemAiRecoredTagBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout scriptLayout;
    public final android.widget.TextView tvTag;

    private ItemAiRecoredTagBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.scriptLayout = p2;
        this.tvTag = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding bind(android.view.View p3)
    {
        int v1 = jo3.tvTag;
        android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v1, p3));
        if (v2_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v1)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), ((androidx.constraintlayout.widget.ConstraintLayout) p3), v2_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding v2_1 = p2.inflate(ap3.item_ai_recored_tag, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemAiRecoredTagBinding.bind(v2_1);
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
