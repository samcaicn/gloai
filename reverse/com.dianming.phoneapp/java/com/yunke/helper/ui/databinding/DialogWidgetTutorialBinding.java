package com.yunke.helper.ui.databinding;
public final class DialogWidgetTutorialBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout btnTutorialAction;
    public final android.widget.ImageView ivTutorialClose;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTutorialDesc;
    public final android.widget.TextView tvTutorialTitle;
    public final androidx.viewpager2.widget.ViewPager2 vpTutorialSteps;

    private DialogWidgetTutorialBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, androidx.viewpager2.widget.ViewPager2 p6)
    {
        this.rootView = p1;
        this.btnTutorialAction = p2;
        this.ivTutorialClose = p3;
        this.tvTutorialDesc = p4;
        this.tvTutorialTitle = p5;
        this.vpTutorialSteps = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362015;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362015));
        if (v4_1 != null) {
            v0_0 = 2131363814;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363814));
            if (v5_0 != null) {
                v0_0 = 2131366091;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366091));
                if (v6_1 != null) {
                    v0_0 = 2131366092;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366092));
                    if (v7_1 != null) {
                        v0_0 = 2131366370;
                        androidx.viewpager2.widget.ViewPager2 v8_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366370));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding v2_1 = p2.inflate(2131559149, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogWidgetTutorialBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
