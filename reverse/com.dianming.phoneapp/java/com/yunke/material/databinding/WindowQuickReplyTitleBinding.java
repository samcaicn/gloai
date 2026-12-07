package com.yunke.material.databinding;
public final class WindowQuickReplyTitleBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.view.View viewLine;

    private WindowQuickReplyTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.view.View p3)
    {
        this.rootView = p1;
        this.tvTitle = p2;
        this.viewLine = p3;
        return;
    }

    public static com.yunke.material.databinding.WindowQuickReplyTitleBinding bind(android.view.View p3)
    {
        com.yunke.material.databinding.WindowQuickReplyTitleBinding v0_0 = com.yunke.material.R$id.tv_title;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.view_line;
            android.view.View v2 = androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0);
            if (v2 != null) {
                return new com.yunke.material.databinding.WindowQuickReplyTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.WindowQuickReplyTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.WindowQuickReplyTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.WindowQuickReplyTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.WindowQuickReplyTitleBinding v2_1 = p2.inflate(com.yunke.material.R$layout.window_quick_reply_title, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.WindowQuickReplyTitleBinding.bind(v2_1);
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
