package com.yunke.aioutbound.databinding;
public final class FragmentStepNameVoiceBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.ScrollView rootView;
    public final androidx.recyclerview.widget.RecyclerView rvNames;
    public final androidx.recyclerview.widget.RecyclerView rvVoices;

    private FragmentStepNameVoiceBinding(android.widget.ScrollView p1, androidx.recyclerview.widget.RecyclerView p2, androidx.recyclerview.widget.RecyclerView p3)
    {
        this.rootView = p1;
        this.rvNames = p2;
        this.rvVoices = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding v0_0 = jo3.rvNames;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.rvVoices;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding(((android.widget.ScrollView) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding v2_1 = p2.inflate(ap3.fragment_step_name_voice, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentStepNameVoiceBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.ScrollView getRoot()
    {
        return this.rootView;
    }
}
