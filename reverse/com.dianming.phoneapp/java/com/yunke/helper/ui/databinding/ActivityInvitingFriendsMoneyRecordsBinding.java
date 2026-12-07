package com.yunke.helper.ui.databinding;
public final class ActivityInvitingFriendsMoneyRecordsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.PTRefresh srlRefresh;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvLeft;

    private ActivityInvitingFriendsMoneyRecordsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.view.PTRefresh p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.rv = p3;
        this.srlRefresh = p4;
        this.titleBar = p5;
        this.tvLeft = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362703;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362703));
        if (v4_1 != null) {
            v0_0 = 2131364389;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364389));
            if (v5_0 != null) {
                v0_0 = 2131364703;
                com.yunke.view.PTRefresh v6_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364703));
                if (v6_1 != null) {
                    v0_0 = 2131364887;
                    com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364887));
                    if (v7_1 != null) {
                        v0_0 = 2131365468;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365468));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding v2_1 = p2.inflate(2131558584, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityInvitingFriendsMoneyRecordsBinding.bind(v2_1);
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
