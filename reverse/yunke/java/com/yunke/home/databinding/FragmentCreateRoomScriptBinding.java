package com.yunke.home.databinding;
public final class FragmentCreateRoomScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSave;
    public final android.widget.EditText etTitle;
    public final android.widget.ImageView ivArrow;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutChooseSpeaker;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvSpeakerLabel;
    public final android.widget.TextView tvSpeakerValue;
    public final android.widget.TextView tvTitleLabel;

    private FragmentCreateRoomScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btnSave = p2;
        this.etTitle = p3;
        this.ivArrow = p4;
        this.layoutChooseSpeaker = p5;
        this.titleBar = p6;
        this.tvSpeakerLabel = p7;
        this.tvSpeakerValue = p8;
        this.tvTitleLabel = p9;
        return;
    }

    public static com.yunke.home.databinding.FragmentCreateRoomScriptBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.home.R$id.btn_save;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.et_title;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_arrow;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.layout_choose_speaker;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.title_bar;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_speaker_label;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_speaker_value;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_title_label;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.home.databinding.FragmentCreateRoomScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentCreateRoomScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentCreateRoomScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentCreateRoomScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentCreateRoomScriptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_create_room_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentCreateRoomScriptBinding.bind(v2_1);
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
