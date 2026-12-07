package com.yunke.helper.ui.databinding;
public final class ActivityAiKnowledgeBaseChooseBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.hjq.bar.TitleBar titleBar;
    public final com.lihang.ShadowLayout tvBtn;

    private ActivityAiKnowledgeBaseChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.hjq.bar.TitleBar p3, com.lihang.ShadowLayout p4)
    {
        this.rootView = p1;
        this.rv = p2;
        this.titleBar = p3;
        this.tvBtn = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding v0_0 = 2131364389;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364389));
        if (v1_2 != null) {
            v0_0 = 2131364887;
            com.hjq.bar.TitleBar v2_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364887));
            if (v2_1 != null) {
                v0_0 = 2131365102;
                com.lihang.ShadowLayout v3_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365102));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding v2_1 = p2.inflate(2131558472, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiKnowledgeBaseChooseBinding.bind(v2_1);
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
