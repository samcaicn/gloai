package com.yunke.helper.ui.databinding;
public final class WidgetVoicePlayBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDelete;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvVoice;

    private WidgetVoicePlayBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.tvVoice = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.WidgetVoicePlayBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.WidgetVoicePlayBinding v0_0 = 2131363534;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363534));
        if (v1_2 != null) {
            v0_0 = 2131366130;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131366130));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.WidgetVoicePlayBinding(((android.widget.RelativeLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WidgetVoicePlayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WidgetVoicePlayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WidgetVoicePlayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WidgetVoicePlayBinding v2_1 = p2.inflate(2131560515, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WidgetVoicePlayBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
