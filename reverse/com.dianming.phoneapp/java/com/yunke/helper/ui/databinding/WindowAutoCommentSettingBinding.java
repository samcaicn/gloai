package com.yunke.helper.ui.databinding;
public final class WindowAutoCommentSettingBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.EditText etLimit;
    public final android.widget.EditText etVerify;
    public final android.widget.ImageView rlDismiss;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView textView5;
    public final android.widget.TextView tvStart;

    private WindowAutoCommentSettingBinding(android.widget.FrameLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.container = p2;
        this.etLimit = p3;
        this.etVerify = p4;
        this.rlDismiss = p5;
        this.textView5 = p6;
        this.tvStart = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362831;
        com.liuguangqiang.swipeback.SwipeBackLayout v4_1 = ((com.liuguangqiang.swipeback.SwipeBackLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362831));
        if (v4_1 != null) {
            v0_0 = 2131363079;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363079));
            if (v5_0 != null) {
                v0_0 = 2131363120;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363120));
                if (v6_1 != null) {
                    v0_0 = 2131364358;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364358));
                    if (v7_1 != null) {
                        v0_0 = 2131364840;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364840));
                        if (v8_1 != null) {
                            v0_0 = 2131365927;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365927));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding v2_1 = p2.inflate(2131560518, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowAutoCommentSettingBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
