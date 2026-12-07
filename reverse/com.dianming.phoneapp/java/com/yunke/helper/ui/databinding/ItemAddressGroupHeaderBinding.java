package com.yunke.helper.ui.databinding;
public final class ItemAddressGroupHeaderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clContacts;
    public final androidx.constraintlayout.widget.ConstraintLayout clContactsCount;
    public final androidx.constraintlayout.widget.ConstraintLayout clNotCommunicatedCount;
    public final androidx.constraintlayout.widget.ConstraintLayout clSeven;
    public final androidx.constraintlayout.widget.ConstraintLayout clSevenDaysCommunicated;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slContactsCount;
    public final com.lihang.ShadowLayout slNotCommunicatedCount;
    public final com.lihang.ShadowLayout slSevenDaysCommunicated;
    public final android.widget.TextView tvContactsCount;
    public final android.widget.TextView tvSevenDaysCommunicated;
    public final android.widget.TextView tvSopCount;

    private ItemAddressGroupHeaderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, com.lihang.ShadowLayout p7, com.lihang.ShadowLayout p8, com.lihang.ShadowLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clContacts = p2;
        this.clContactsCount = p3;
        this.clNotCommunicatedCount = p4;
        this.clSeven = p5;
        this.clSevenDaysCommunicated = p6;
        this.slContactsCount = p7;
        this.slNotCommunicatedCount = p8;
        this.slSevenDaysCommunicated = p9;
        this.tvContactsCount = p10;
        this.tvSevenDaysCommunicated = p11;
        this.tvSopCount = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362323;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362323));
        if (v4_1 != null) {
            v0_0 = 2131362324;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362324));
            if (v5_0 != null) {
                v0_0 = 2131362515;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362515));
                if (v6_1 != null) {
                    v0_0 = 2131362618;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362618));
                    if (v7_1 != null) {
                        v0_0 = 2131362619;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362619));
                        if (v8_1 != null) {
                            v0_0 = 2131364588;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364588));
                            if (v9_1 != null) {
                                v0_0 = 2131364619;
                                com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364619));
                                if (v10_1 != null) {
                                    v0_0 = 2131364643;
                                    com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364643));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365205;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365205));
                                        if (v12_1 != null) {
                                            v0_0 = 2131365891;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365891));
                                            if (v13_1 != null) {
                                                v0_0 = 2131365921;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131365921));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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

    public static com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding v2_1 = p2.inflate(2131559515, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAddressGroupHeaderBinding.bind(v2_1);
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
