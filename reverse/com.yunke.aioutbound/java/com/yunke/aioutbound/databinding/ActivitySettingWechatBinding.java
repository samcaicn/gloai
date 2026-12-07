package com.yunke.aioutbound.databinding;
public final class ActivitySettingWechatBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding assistantCheckCard;
    public final androidx.recyclerview.widget.RecyclerView cateRecyclerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.core.widget.NestedScrollView rootView;

    private ActivitySettingWechatBinding(androidx.core.widget.NestedScrollView p1, com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding p2, androidx.recyclerview.widget.RecyclerView p3, androidx.recyclerview.widget.RecyclerView p4)
    {
        this.rootView = p1;
        this.assistantCheckCard = p2;
        this.cateRecyclerView = p3;
        this.recyclerView = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingWechatBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.assistantCheckCard;
        com.yunke.aioutbound.databinding.ActivitySettingWechatBinding v1_1 = ww4.a(v0_0, p4);
        if (v1_1 != null) {
            int v0_2 = com.yunke.aioutbound.databinding.ViewAssistantCheckCardBinding.bind(v1_1);
            com.yunke.aioutbound.databinding.ActivitySettingWechatBinding v1_0 = jo3.cateRecyclerView;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p4));
            if (v2_1 != null) {
                v1_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v3_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v1_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivitySettingWechatBinding(((androidx.core.widget.NestedScrollView) p4), v0_2, v2_1, v3_1);
                }
            }
            v0_0 = v1_0;
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingWechatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySettingWechatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySettingWechatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySettingWechatBinding v2_1 = p2.inflate(ap3.activity_setting_wechat, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySettingWechatBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.core.widget.NestedScrollView getRoot()
    {
        return this.rootView;
    }
}
