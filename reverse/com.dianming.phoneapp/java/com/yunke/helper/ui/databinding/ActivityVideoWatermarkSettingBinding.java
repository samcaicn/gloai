package com.yunke.helper.ui.databinding;
public final class ActivityVideoWatermarkSettingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btn;
    public final android.widget.EditText edUrl;
    public final android.widget.TextView getVideo;
    public final com.yunke.material.InnerGridView gridView;
    public final android.widget.LinearLayout llVideo;
    private final android.widget.LinearLayout rootView;
    public final com.yunke.view.TitlebarUI titlebar;
    public final com.google.android.exoplayer2.ui.PlayerView videoView;

    private ActivityVideoWatermarkSettingBinding(android.widget.LinearLayout p1, android.widget.Button p2, android.widget.EditText p3, android.widget.TextView p4, com.yunke.material.InnerGridView p5, android.widget.LinearLayout p6, com.yunke.view.TitlebarUI p7, com.google.android.exoplayer2.ui.PlayerView p8)
    {
        this.rootView = p1;
        this.btn = p2;
        this.edUrl = p3;
        this.getVideo = p4;
        this.gridView = p5;
        this.llVideo = p6;
        this.titlebar = p7;
        this.videoView = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361952;
        android.widget.Button v4_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362945;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362945));
            if (v5_0 != null) {
                v0_0 = 2131363241;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363241));
                if (v6_1 != null) {
                    v0_0 = 2131363255;
                    com.yunke.material.InnerGridView v7_1 = ((com.yunke.material.InnerGridView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363255));
                    if (v7_1 != null) {
                        v0_0 = 2131364026;
                        android.widget.LinearLayout v8_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364026));
                        if (v8_1 != null) {
                            v0_0 = 2131364893;
                            com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364893));
                            if (v9_1 != null) {
                                v0_0 = 2131366293;
                                com.google.android.exoplayer2.ui.PlayerView v10_1 = ((com.google.android.exoplayer2.ui.PlayerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366293));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding(((android.widget.LinearLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding v2_1 = p2.inflate(2131558693, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityVideoWatermarkSettingBinding.bind(v2_1);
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
