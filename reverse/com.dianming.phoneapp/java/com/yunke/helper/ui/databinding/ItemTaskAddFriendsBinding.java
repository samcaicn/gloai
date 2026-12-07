package com.yunke.helper.ui.databinding;
public final class ItemTaskAddFriendsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAddFriendDesc;
    public final android.widget.TextView tvAddFriendStatistics;

    private ItemTaskAddFriendsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.tvAddFriendDesc = p3;
        this.tvAddFriendStatistics = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding v0_0 = 2131362703;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362703));
        if (v1_2 != null) {
            v0_0 = 2131364978;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364978));
            if (v2_1 != null) {
                v0_0 = 2131364979;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364979));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding v2_1 = p2.inflate(2131559703, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskAddFriendsBinding.bind(v2_1);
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
