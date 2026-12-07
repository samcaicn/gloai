package com.yunke.aioutbound.databinding;
public final class ViewAiScriptRadioRowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivRadio;
    private final android.view.View rootView;
    public final android.widget.TextView tvLabel;

    private ViewAiScriptRadioRowBinding(android.view.View p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivRadio = p2;
        this.tvLabel = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptRadioRowBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ViewAiScriptRadioRowBinding v0_0 = jo3.ivRadio;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvLabel;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ViewAiScriptRadioRowBinding(p3, v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptRadioRowBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_radio_row, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptRadioRowBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
