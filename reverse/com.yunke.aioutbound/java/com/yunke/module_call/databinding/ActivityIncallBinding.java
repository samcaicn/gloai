package com.yunke.module_call.databinding;
public final class ActivityIncallBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView aiAutoAnswerCountdown;
    public final android.widget.LinearLayout answerHintArea;
    public final android.widget.LinearLayout bottomButtons;
    public final com.yunke.lib_call.dialer.widget.CheckableLabeledButton btnBluetooth;
    public final com.yunke.lib_call.dialer.widget.CheckableLabeledButton btnDialpad;
    public final android.widget.ImageButton btnEndCall;
    public final com.yunke.lib_call.dialer.widget.CheckableLabeledButton btnHold;
    public final com.yunke.lib_call.dialer.widget.CheckableLabeledButton btnMute;
    public final com.yunke.lib_call.dialer.widget.CheckableLabeledButton btnSpeaker;
    public final android.widget.Chronometer callDuration;
    public final android.widget.TextView callStateLabel;
    public final android.widget.ImageView contactgridAvatar;
    public final android.widget.TextView contactgridAvatarText;
    public final android.widget.TextView contactgridContactName;
    public final android.widget.TextView contactgridPhoneLocation;
    public final android.widget.LinearLayout contactgridStatusRow;
    public final android.widget.LinearLayout incallButtonGrid;
    public final android.widget.LinearLayout incallContactGrid;
    public final com.yunke.lib_call.dialer.widget.FitScaleFrameLayout incallDialpadContainer;
    public final android.widget.RelativeLayout incallUiContainer;
    public final android.widget.RelativeLayout incomingCallContainer;
    public final android.widget.ImageView incomingSwipeToAnswer;
    public final android.widget.ImageView incomingSwipeToReject;
    public final com.airbnb.lottie.LottieAnimationView lottieSwipeCircle;
    public final com.airbnb.lottie.LottieAnimationView lottieSwipeHint;
    public final android.widget.LinearLayout rejectHintArea;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView sipCallBadge;
    public final android.widget.ImageView statusIcon;
    public final android.widget.FrameLayout swipeAreaContainer;
    public final com.yunke.lib_call.dialer.widget.SwipeToAnswerView swipeToAnswer;

    private ActivityIncallBinding(android.widget.FrameLayout p1, android.widget.TextView p2, android.widget.LinearLayout p3, android.widget.LinearLayout p4, com.yunke.lib_call.dialer.widget.CheckableLabeledButton p5, com.yunke.lib_call.dialer.widget.CheckableLabeledButton p6, android.widget.ImageButton p7, com.yunke.lib_call.dialer.widget.CheckableLabeledButton p8, com.yunke.lib_call.dialer.widget.CheckableLabeledButton p9, com.yunke.lib_call.dialer.widget.CheckableLabeledButton p10, android.widget.Chronometer p11, android.widget.TextView p12, android.widget.ImageView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.LinearLayout p17, android.widget.LinearLayout p18, android.widget.LinearLayout p19, com.yunke.lib_call.dialer.widget.FitScaleFrameLayout p20, android.widget.RelativeLayout p21, android.widget.RelativeLayout p22, android.widget.ImageView p23, android.widget.ImageView p24, com.airbnb.lottie.LottieAnimationView p25, com.airbnb.lottie.LottieAnimationView p26, android.widget.LinearLayout p27, android.widget.TextView p28, android.widget.ImageView p29, android.widget.FrameLayout p30, com.yunke.lib_call.dialer.widget.SwipeToAnswerView p31)
    {
        this.rootView = p1;
        this.aiAutoAnswerCountdown = p2;
        this.answerHintArea = p3;
        this.bottomButtons = p4;
        this.btnBluetooth = p5;
        this.btnDialpad = p6;
        this.btnEndCall = p7;
        this.btnHold = p8;
        this.btnMute = p9;
        this.btnSpeaker = p10;
        this.callDuration = p11;
        this.callStateLabel = p12;
        this.contactgridAvatar = p13;
        this.contactgridAvatarText = p14;
        this.contactgridContactName = p15;
        this.contactgridPhoneLocation = p16;
        this.contactgridStatusRow = p17;
        this.incallButtonGrid = p18;
        this.incallContactGrid = p19;
        this.incallDialpadContainer = p20;
        this.incallUiContainer = p21;
        this.incomingCallContainer = p22;
        this.incomingSwipeToAnswer = p23;
        this.incomingSwipeToReject = p24;
        this.lottieSwipeCircle = p25;
        this.lottieSwipeHint = p26;
        this.rejectHintArea = p27;
        this.sipCallBadge = p28;
        this.statusIcon = p29;
        this.swipeAreaContainer = p30;
        this.swipeToAnswer = p31;
        return;
    }

    public static com.yunke.module_call.databinding.ActivityIncallBinding bind(android.view.View p35)
    {
        int v1_0 = com.yunke.module_call.R$id.ai_auto_answer_countdown;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
        if (v5_1 != null) {
            v1_0 = com.yunke.module_call.R$id.answer_hint_area;
            android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
            if (v6_1 != null) {
                v1_0 = com.yunke.module_call.R$id.bottom_buttons;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
                if (v7_1 != null) {
                    v1_0 = com.yunke.module_call.R$id.btn_bluetooth;
                    com.yunke.lib_call.dialer.widget.CheckableLabeledButton v8_1 = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) ww4.a(v1_0, p35));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.module_call.R$id.btn_dialpad;
                        com.yunke.lib_call.dialer.widget.CheckableLabeledButton v9_1 = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) ww4.a(v1_0, p35));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.module_call.R$id.btn_end_call;
                            android.widget.ImageButton v10_1 = ((android.widget.ImageButton) ww4.a(v1_0, p35));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.module_call.R$id.btn_hold;
                                com.yunke.lib_call.dialer.widget.CheckableLabeledButton v11_1 = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) ww4.a(v1_0, p35));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.module_call.R$id.btn_mute;
                                    com.yunke.lib_call.dialer.widget.CheckableLabeledButton v12_1 = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) ww4.a(v1_0, p35));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.module_call.R$id.btn_speaker;
                                        com.yunke.lib_call.dialer.widget.CheckableLabeledButton v13_1 = ((com.yunke.lib_call.dialer.widget.CheckableLabeledButton) ww4.a(v1_0, p35));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.module_call.R$id.call_duration;
                                            android.widget.Chronometer v14_1 = ((android.widget.Chronometer) ww4.a(v1_0, p35));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.module_call.R$id.call_state_label;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.module_call.R$id.contactgrid_avatar;
                                                    android.widget.ImageView v16_1 = ((android.widget.ImageView) ww4.a(v1_0, p35));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.module_call.R$id.contactgrid_avatar_text;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.module_call.R$id.contactgrid_contact_name;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.module_call.R$id.contactgrid_phone_location;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.module_call.R$id.contactgrid_status_row;
                                                                    android.widget.LinearLayout v20_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.module_call.R$id.incall_button_grid;
                                                                        android.widget.LinearLayout v21_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.module_call.R$id.incall_contact_grid;
                                                                            android.widget.LinearLayout v22_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.module_call.R$id.incall_dialpad_container;
                                                                                com.yunke.lib_call.dialer.widget.FitScaleFrameLayout v23_1 = ((com.yunke.lib_call.dialer.widget.FitScaleFrameLayout) ww4.a(v1_0, p35));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.module_call.R$id.incall_ui_container;
                                                                                    android.widget.RelativeLayout v24_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p35));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.module_call.R$id.incoming_call_container;
                                                                                        android.widget.RelativeLayout v25_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p35));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.module_call.R$id.incoming_swipe_to_answer;
                                                                                            android.widget.ImageView v26_1 = ((android.widget.ImageView) ww4.a(v1_0, p35));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.module_call.R$id.incoming_swipe_to_reject;
                                                                                                android.widget.ImageView v27_1 = ((android.widget.ImageView) ww4.a(v1_0, p35));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.module_call.R$id.lottie_swipe_circle;
                                                                                                    com.airbnb.lottie.LottieAnimationView v28_1 = ((com.airbnb.lottie.LottieAnimationView) ww4.a(v1_0, p35));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.module_call.R$id.lottie_swipe_hint;
                                                                                                        com.airbnb.lottie.LottieAnimationView v29_1 = ((com.airbnb.lottie.LottieAnimationView) ww4.a(v1_0, p35));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.module_call.R$id.reject_hint_area;
                                                                                                            android.widget.LinearLayout v30_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p35));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.module_call.R$id.sip_call_badge;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) ww4.a(v1_0, p35));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.module_call.R$id.status_icon;
                                                                                                                    android.widget.ImageView v32_1 = ((android.widget.ImageView) ww4.a(v1_0, p35));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.module_call.R$id.swipe_area_container;
                                                                                                                        android.widget.FrameLayout v33_1 = ((android.widget.FrameLayout) ww4.a(v1_0, p35));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.module_call.R$id.swipe_to_answer;
                                                                                                                            com.yunke.lib_call.dialer.widget.SwipeToAnswerView v34_1 = ((com.yunke.lib_call.dialer.widget.SwipeToAnswerView) ww4.a(v1_0, p35));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                return new com.yunke.module_call.databinding.ActivityIncallBinding(((android.widget.FrameLayout) p35), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1);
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
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p35.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.module_call.databinding.ActivityIncallBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.module_call.databinding.ActivityIncallBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.module_call.databinding.ActivityIncallBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.module_call.databinding.ActivityIncallBinding v2_1 = p2.inflate(com.yunke.module_call.R$layout.activity_incall, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.module_call.databinding.ActivityIncallBinding.bind(v2_1);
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
