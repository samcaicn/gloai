package com.yunke.versioncontrol.databinding;
public final class ActivityFackQuestionBinding {
    public final android.widget.EditText etQuestioon;
    private final android.widget.RelativeLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvImage;
    public final android.widget.TextView tvSubmit;

    private ActivityFackQuestionBinding(android.widget.RelativeLayout p1, android.widget.EditText p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.etQuestioon = p2;
        this.rvImage = p3;
        this.tvSubmit = p4;
        return;
    }

    public static com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding bind(android.view.View p4)
    {
        com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding v0_0 = 2131230933;
        String v1_2 = ((android.widget.EditText) o2.i.e(p4, 2131230933));
        if (v1_2 != null) {
            v0_0 = 2131231163;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) o2.i.e(p4, 2131231163));
            if (v2_1 != null) {
                v0_0 = 2131231329;
                android.widget.TextView v3_1 = ((android.widget.TextView) o2.i.e(p4, 2131231329));
                if (v3_1 != null) {
                    return new com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding v2_1 = p2.inflate(2131427358, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.versioncontrol.databinding.ActivityFackQuestionBinding.bind(v2_1);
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
