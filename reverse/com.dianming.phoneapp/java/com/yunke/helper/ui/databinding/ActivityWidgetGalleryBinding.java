package com.yunke.helper.ui.databinding;
public final class ActivityWidgetGalleryBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAddHosting;
    public final android.widget.TextView btnAddMaterial;
    public final android.widget.TextView btnAddOverview;
    public final android.widget.TextView btnAddTodo;
    public final android.widget.TextView btnAddTools;
    private final android.widget.LinearLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvTaglineHosting;
    public final android.widget.TextView tvTaglineMaterial;
    public final android.widget.TextView tvTaglineOverview;
    public final android.widget.TextView tvTaglineTodo;
    public final android.widget.TextView tvTaglineTools;

    private ActivityWidgetGalleryBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, com.hjq.bar.TitleBar p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.btnAddHosting = p2;
        this.btnAddMaterial = p3;
        this.btnAddOverview = p4;
        this.btnAddTodo = p5;
        this.btnAddTools = p6;
        this.titleBar = p7;
        this.tvTaglineHosting = p8;
        this.tvTaglineMaterial = p9;
        this.tvTaglineOverview = p10;
        this.tvTaglineTodo = p11;
        this.tvTaglineTools = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding bind(android.view.View p15)
    {
        int v0_0 = 2131361965;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361965));
        if (v4_1 != null) {
            v0_0 = 2131361966;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361966));
            if (v5_0 != null) {
                v0_0 = 2131361968;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361968));
                if (v6_1 != null) {
                    v0_0 = 2131361969;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361969));
                    if (v7_1 != null) {
                        v0_0 = 2131361970;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131361970));
                        if (v8_1 != null) {
                            v0_0 = 2131364887;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364887));
                            if (v9_1 != null) {
                                v0_0 = 2131365965;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365965));
                                if (v10_1 != null) {
                                    v0_0 = 2131365966;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365966));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365967;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365967));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365968;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365968));
                                            if (v13_1 != null) {
                                                v0_0 = 2131365969;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365969));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding(((android.widget.LinearLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding v2_1 = p2.inflate(2131558708, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityWidgetGalleryBinding.bind(v2_1);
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
