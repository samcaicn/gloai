package com.yunke.helper.ui.databinding;
public final class ActivityPhotoForwardingBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.ui.navigation.AppBarUi appbarUi;
    public final android.widget.Button btn;
    public final android.widget.EditText etRemark;
    public final android.widget.RelativeLayout llAdd;
    public final android.widget.RelativeLayout rlRemark;
    public final android.widget.RelativeLayout rlSend;
    private final android.widget.LinearLayout rootView;
    public final com.kyleduo.switchbutton.SwitchButton switch1;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvAddNote;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvVideo;
    public final android.widget.TextView viewLine2;

    private ActivityPhotoForwardingBinding(android.widget.LinearLayout p1, com.yunke.helper.ui.navigation.AppBarUi p2, android.widget.Button p3, android.widget.EditText p4, android.widget.RelativeLayout p5, android.widget.RelativeLayout p6, android.widget.RelativeLayout p7, com.kyleduo.switchbutton.SwitchButton p8, com.yunke.view.TitlebarUI p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.appbarUi = p2;
        this.btn = p3;
        this.etRemark = p4;
        this.llAdd = p5;
        this.rlRemark = p6;
        this.rlSend = p7;
        this.switch1 = p8;
        this.titlebar = p9;
        this.tvAddNote = p10;
        this.tvRemark = p11;
        this.tvText = p12;
        this.tvVideo = p13;
        this.viewLine2 = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding bind(android.view.View p18)
    {
        int v1_0 = 2131361917;
        com.yunke.helper.ui.navigation.AppBarUi v5_1 = ((com.yunke.helper.ui.navigation.AppBarUi) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131361917));
        if (v5_1 != null) {
            v1_0 = 2131361952;
            android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131361952));
            if (v6_1 != null) {
                v1_0 = 2131363102;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363102));
                if (v7_1 != null) {
                    v1_0 = 2131363927;
                    android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363927));
                    if (v8_1 != null) {
                        v1_0 = 2131364367;
                        android.widget.RelativeLayout v9_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364367));
                        if (v9_1 != null) {
                            v1_0 = 2131364371;
                            android.widget.RelativeLayout v10_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364371));
                            if (v10_1 != null) {
                                v1_0 = 2131364738;
                                com.kyleduo.switchbutton.SwitchButton v11_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364738));
                                if (v11_1 != null) {
                                    v1_0 = 2131364893;
                                    com.yunke.view.TitlebarUI v12_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364893));
                                    if (v12_1 != null) {
                                        v1_0 = 2131364991;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364991));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365770;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365770));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365996;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365996));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131366117;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131366117));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131366324;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131366324));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding(((android.widget.LinearLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding v2_1 = p2.inflate(2131558627, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityPhotoForwardingBinding.bind(v2_1);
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
