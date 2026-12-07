package com.yunke.helper.ui.databinding;
public final class WindowBackupFriendBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button againCopy;
    public final android.widget.RelativeLayout cancel;
    public final android.widget.Button continueCopy;
    public final android.widget.TextView message;
    private final android.widget.RelativeLayout rootView;

    private WindowBackupFriendBinding(android.widget.RelativeLayout p1, android.widget.Button p2, android.widget.RelativeLayout p3, android.widget.Button p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.againCopy = p2;
        this.cancel = p3;
        this.continueCopy = p4;
        this.message = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowBackupFriendBinding bind(android.view.View p8)
    {
        int v0_0 = 2131361892;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131361892));
        if (v4_1 != null) {
            v0_0 = 2131362037;
            android.widget.RelativeLayout v5_0 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362037));
            if (v5_0 != null) {
                v0_0 = 2131362838;
                android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362838));
                if (v6_1 != null) {
                    v0_0 = 2131364097;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364097));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.WindowBackupFriendBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowBackupFriendBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowBackupFriendBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowBackupFriendBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowBackupFriendBinding v2_1 = p2.inflate(2131560520, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowBackupFriendBinding.bind(v2_1);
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
