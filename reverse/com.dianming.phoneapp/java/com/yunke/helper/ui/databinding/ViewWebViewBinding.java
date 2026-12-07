package com.yunke.helper.ui.databinding;
public final class ViewWebViewBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.just.agentweb.AgentWebView webview;

    private ViewWebViewBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.just.agentweb.AgentWebView p2)
    {
        this.rootView = p1;
        this.webview = p2;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewWebViewBinding bind(android.view.View p2)
    {
        String v1_2 = ((com.just.agentweb.AgentWebView) androidx.viewbinding.ViewBindings.findChildViewById(p2, 2131366376));
        if (v1_2 == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(p2.getResources().getResourceName(2131366376)));
        } else {
            return new com.yunke.helper.ui.databinding.ViewWebViewBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_2);
        }
    }

    public static com.yunke.helper.ui.databinding.ViewWebViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewWebViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewWebViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewWebViewBinding v2_1 = p2.inflate(2131560491, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewWebViewBinding.bind(v2_1);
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
