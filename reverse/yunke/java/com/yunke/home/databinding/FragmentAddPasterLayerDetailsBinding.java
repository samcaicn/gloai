package com.yunke.home.databinding;
public final class FragmentAddPasterLayerDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.LinearLayoutCompat clAddBackground;
    public final androidx.appcompat.widget.LinearLayoutCompat clAddPaster;
    public final com.lansosdk.box.LSOLayerDisplayView displayView;
    public final android.widget.TextView ivBgAdd;
    public final android.widget.ImageView ivClose;
    public final androidx.appcompat.widget.AppCompatImageView ivLayerIndicator;
    public final android.widget.TextView ivPhotoChange;
    public final androidx.appcompat.widget.LinearLayoutCompat llChangeCamera;
    public final androidx.appcompat.widget.LinearLayoutCompat llMenu;
    public final androidx.appcompat.widget.LinearLayoutCompat llTips;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvLayerList;
    public final androidx.appcompat.widget.AppCompatTextView showTips;
    public final android.view.View spaceView;
    public final com.yunke.home.view.layer.PasterLayerTouchView touchView;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTips;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveActionTipsContent;
    public final android.widget.TextView tvSave;
    public final androidx.appcompat.widget.AppCompatTextView tvSure;

    private FragmentAddPasterLayerDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.LinearLayoutCompat p2, androidx.appcompat.widget.LinearLayoutCompat p3, com.lansosdk.box.LSOLayerDisplayView p4, android.widget.TextView p5, android.widget.ImageView p6, androidx.appcompat.widget.AppCompatImageView p7, android.widget.TextView p8, androidx.appcompat.widget.LinearLayoutCompat p9, androidx.appcompat.widget.LinearLayoutCompat p10, androidx.appcompat.widget.LinearLayoutCompat p11, androidx.constraintlayout.widget.ConstraintLayout p12, androidx.recyclerview.widget.RecyclerView p13, androidx.appcompat.widget.AppCompatTextView p14, android.view.View p15, com.yunke.home.view.layer.PasterLayerTouchView p16, androidx.appcompat.widget.AppCompatTextView p17, androidx.appcompat.widget.AppCompatTextView p18, android.widget.TextView p19, androidx.appcompat.widget.AppCompatTextView p20)
    {
        this.rootView = p1;
        this.clAddBackground = p2;
        this.clAddPaster = p3;
        this.displayView = p4;
        this.ivBgAdd = p5;
        this.ivClose = p6;
        this.ivLayerIndicator = p7;
        this.ivPhotoChange = p8;
        this.llChangeCamera = p9;
        this.llMenu = p10;
        this.llTips = p11;
        this.root = p12;
        this.rvLayerList = p13;
        this.showTips = p14;
        this.spaceView = p15;
        this.touchView = p16;
        this.tvLiveActionTips = p17;
        this.tvLiveActionTipsContent = p18;
        this.tvSave = p19;
        this.tvSure = p20;
        return;
    }

    public static com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding bind(android.view.View p24)
    {
        int v1_0 = com.yunke.home.R$id.clAddBackground;
        androidx.appcompat.widget.LinearLayoutCompat v5_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.clAddPaster;
            androidx.appcompat.widget.LinearLayoutCompat v6_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.displayView;
                com.lansosdk.box.LSOLayerDisplayView v7_1 = ((com.lansosdk.box.LSOLayerDisplayView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_bg_add;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_close;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.ivLayerIndicator;
                            androidx.appcompat.widget.AppCompatImageView v10_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_photo_change;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.llChangeCamera;
                                    androidx.appcompat.widget.LinearLayoutCompat v12_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.llMenu;
                                        androidx.appcompat.widget.LinearLayoutCompat v13_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.llTips;
                                            androidx.appcompat.widget.LinearLayoutCompat v14_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.rv_layer_list;
                                                androidx.recyclerview.widget.RecyclerView v16_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.showTips;
                                                    androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.spaceView;
                                                        android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0);
                                                        if (v18 != null) {
                                                            v1_0 = com.yunke.home.R$id.touchView;
                                                            com.yunke.home.view.layer.PasterLayerTouchView v19_1 = ((com.yunke.home.view.layer.PasterLayerTouchView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvLiveActionTips;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvLiveActionTipsContent;
                                                                    androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvSave;
                                                                        android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvSure;
                                                                            androidx.appcompat.widget.AppCompatTextView v23_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                            if (v23_1 != null) {
                                                                                return new com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p24), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, ((androidx.constraintlayout.widget.ConstraintLayout) p24), v16_1, v17_1, v18, v19_1, v20_1, v21_1, v22_1, v23_1);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p24.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_add_paster_layer_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding.bind(v2_1);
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
