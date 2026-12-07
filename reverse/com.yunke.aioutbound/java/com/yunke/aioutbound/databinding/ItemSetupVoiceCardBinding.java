package com.yunke.aioutbound.databinding;
public final class ItemSetupVoiceCardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnPreview;
    public final androidx.cardview.widget.CardView cardView;
    private final androidx.cardview.widget.CardView rootView;
    public final android.widget.TextView tvVoiceName;

    private ItemSetupVoiceCardBinding(androidx.cardview.widget.CardView p1, android.widget.TextView p2, androidx.cardview.widget.CardView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.btnPreview = p2;
        this.cardView = p3;
        this.tvVoiceName = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.btnPreview;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tvVoiceName;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding(((androidx.cardview.widget.CardView) p4), v1_1, ((androidx.cardview.widget.CardView) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding v2_1 = p2.inflate(ap3.item_setup_voice_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSetupVoiceCardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.cardview.widget.CardView getRoot()
    {
        return this.rootView;
    }
}
