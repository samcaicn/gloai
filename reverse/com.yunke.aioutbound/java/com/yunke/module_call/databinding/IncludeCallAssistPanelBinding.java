package com.yunke.module_call.databinding;
public final class IncludeCallAssistPanelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView callAssistAiText;
    public final android.widget.LinearLayout callAssistPanel;
    public final android.widget.TextView callAssistUserText;
    private final android.widget.LinearLayout rootView;

    private IncludeCallAssistPanelBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.LinearLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.callAssistAiText = p2;
        this.callAssistPanel = p3;
        this.callAssistUserText = p4;
        return;
    }

    public static com.yunke.module_call.databinding.IncludeCallAssistPanelBinding bind(android.view.View p4)
    {
        int v0_0 = com.yunke.module_call.R$id.call_assist_ai_text;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = com.yunke.module_call.R$id.call_assist_user_text;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.module_call.databinding.IncludeCallAssistPanelBinding(((android.widget.LinearLayout) p4), v1_1, ((android.widget.LinearLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.IncludeCallAssistPanelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.IncludeCallAssistPanelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.IncludeCallAssistPanelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.IncludeCallAssistPanelBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.include_call_assist_panel, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.IncludeCallAssistPanelBinding.bind(v2_1);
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
