package com.yunke.helper.ui.databinding;
public final class ViewTaskDetailsAddFriendBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout group;
    private final android.view.View rootView;
    public final android.widget.TextView tvAddFriendDesc;
    public final android.widget.TextView tvAddFriendStatistics;

    private ViewTaskDetailsAddFriendBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.group = p2;
        this.tvAddFriendDesc = p3;
        this.tvAddFriendStatistics = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsAddFriendBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ViewTaskDetailsAddFriendBinding v0_0 = 2131363257;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363257));
        if (v1_2 != null) {
            v0_0 = 2131364978;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364978));
            if (v2_1 != null) {
                v0_0 = 2131364979;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364979));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ViewTaskDetailsAddFriendBinding(p4, v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewTaskDetailsAddFriendBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            throw new NullPointerException("parent");
        } else {
            p1.inflate(2131560473, p2);
            return com.yunke.helper.ui.databinding.ViewTaskDetailsAddFriendBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
