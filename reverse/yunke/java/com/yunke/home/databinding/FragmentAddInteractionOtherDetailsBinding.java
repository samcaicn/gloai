package com.yunke.home.databinding;
public final class FragmentAddInteractionOtherDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.lihang.ShadowLayout clEdit;
    public final com.lihang.ShadowLayout clReplyVoice;
    public final com.lihang.ShadowLayout clSoundRecording;
    public final com.lihang.ShadowLayout clUpVoice;
    public final android.widget.EditText etVoiceName;
    public final android.widget.ImageView ivChooseFileDel;
    public final android.widget.ImageView ivReplyUpImg;
    public final android.widget.ImageView ivSoundRecordingImg;
    public final android.widget.ImageView ivUpFileImg;
    public final com.yunke.home.view.RecordButton rbSoundRecordingFileBtn;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvChooseFileBtn;
    public final android.widget.TextView tvChooseFilePlay;
    public final android.widget.TextView tvInitName;
    public final android.widget.TextView tvReplyMsg;
    public final android.widget.TextView tvReplyName;
    public final android.widget.TextView tvSoundRecordingMsg;
    public final android.widget.TextView tvSoundRecordingName;
    public final android.widget.TextView tvUpFileMsg;
    public final android.widget.TextView tvUpFileName;
    public final android.widget.TextView tvUpName;

    private FragmentAddInteractionOtherDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, android.widget.EditText p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, com.yunke.home.view.RecordButton p12, com.hjq.bar.TitleBar p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clEdit = p3;
        this.clReplyVoice = p4;
        this.clSoundRecording = p5;
        this.clUpVoice = p6;
        this.etVoiceName = p7;
        this.ivChooseFileDel = p8;
        this.ivReplyUpImg = p9;
        this.ivSoundRecordingImg = p10;
        this.ivUpFileImg = p11;
        this.rbSoundRecordingFileBtn = p12;
        this.titleBar = p13;
        this.tvAdd = p14;
        this.tvChooseFileBtn = p15;
        this.tvChooseFilePlay = p16;
        this.tvInitName = p17;
        this.tvReplyMsg = p18;
        this.tvReplyName = p19;
        this.tvSoundRecordingMsg = p20;
        this.tvSoundRecordingName = p21;
        this.tvUpFileMsg = p22;
        this.tvUpFileName = p23;
        this.tvUpName = p24;
        return;
    }

    public static com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding bind(android.view.View p28)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_edit;
            com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_reply_voice;
                com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_sound_recording;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.cl_up_voice;
                        com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.et_voice_name;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_choose_file_del;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_reply_up_img;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.iv_sound_recording_img;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.iv_up_file_img;
                                            android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.rb_sound_recording_file_btn;
                                                com.yunke.home.view.RecordButton v15_1 = ((com.yunke.home.view.RecordButton) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.title_bar;
                                                    com.hjq.bar.TitleBar v16_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_add;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_choose_file_btn;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_choose_file_play;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_init_name;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_reply_msg;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_reply_name;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_sound_recording_msg;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_sound_recording_name;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tv_up_file_msg;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_up_file_name;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_up_name;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p28, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    return new com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p28), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p28.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_add_interaction_other_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAddInteractionOtherDetailsBinding.bind(v2_1);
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
