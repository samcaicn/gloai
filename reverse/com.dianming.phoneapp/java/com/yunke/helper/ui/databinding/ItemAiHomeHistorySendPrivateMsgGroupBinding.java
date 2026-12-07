package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistorySendPrivateMsgGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final android.widget.ImageView ivLeftLineBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slSendMsgContent;
    public final android.widget.TextView tvSendContentTitle;
    public final android.widget.TextView tvSendTitle;
    public final com.yunke.view.YunkeNumberTextView tvTimeLeftHour;

    private ItemAiHomeHistorySendPrivateMsgGroupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, com.lihang.ShadowLayout p4, android.widget.TextView p5, android.widget.TextView p6, com.yunke.view.YunkeNumberTextView p7)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        this.ivLeftLineBg = p3;
        this.slSendMsgContent = p4;
        this.tvSendContentTitle = p5;
        this.tvSendTitle = p6;
        this.tvTimeLeftHour = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362718;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362718));
        if (v4_1 != null) {
            v0_0 = 2131363614;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363614));
            if (v5_0 != null) {
                v0_0 = 2131364641;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131364641));
                if (v6_1 != null) {
                    v0_0 = 2131365849;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365849));
                    if (v7_1 != null) {
                        v0_0 = 2131365856;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365856));
                        if (v8_1 != null) {
                            v0_0 = 2131366038;
                            com.yunke.view.YunkeNumberTextView v9_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366038));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding v2_1 = p2.inflate(2131559532, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySendPrivateMsgGroupBinding.bind(v2_1);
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
