package com.yunke.aioutbound.databinding;
public final class FragmentStepPersonalityBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final android.widget.ScrollView rootView;

    private FragmentStepPersonalityBinding(android.widget.ScrollView p1, androidx.recyclerview.widget.RecyclerView p2)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding bind(android.view.View p2)
    {
        String v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(v0_0)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding(((android.widget.ScrollView) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding v2_1 = p2.inflate(ap3.fragment_step_personality, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentStepPersonalityBinding.bind(v2_1);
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
