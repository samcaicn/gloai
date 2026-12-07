package com.yunke.aioutbound.databinding;
public final class DialogCallTagSelectBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTags;
    public final android.widget.TextView tvTitle;

    private DialogCallTagSelectBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.rvTags = p2;
        this.tvTitle = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogCallTagSelectBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.DialogCallTagSelectBinding v0_0 = jo3.rvTags;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvTitle;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.DialogCallTagSelectBinding(((android.widget.LinearLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogCallTagSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogCallTagSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogCallTagSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogCallTagSelectBinding v2_1 = p2.inflate(ap3.dialog_call_tag_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogCallTagSelectBinding.bind(v2_1);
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
