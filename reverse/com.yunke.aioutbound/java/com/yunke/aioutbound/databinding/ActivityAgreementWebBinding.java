package com.yunke.aioutbound.databinding;
public final class ActivityAgreementWebBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.FrameLayout rootView;
    public final android.webkit.WebView webView;

    private ActivityAgreementWebBinding(android.widget.FrameLayout p1, android.webkit.WebView p2)
    {
        this.rootView = p1;
        this.webView = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityAgreementWebBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.webView;
        android.webkit.WebView v1_1 = ((android.webkit.WebView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ActivityAgreementWebBinding(((android.widget.FrameLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ActivityAgreementWebBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityAgreementWebBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityAgreementWebBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityAgreementWebBinding v2_1 = p2.inflate(ap3.activity_agreement_web, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityAgreementWebBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
