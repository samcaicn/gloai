package com.yunke.helper.dialog;
public final class AddTaskDialog extends com.lxj.xpopup.core.BottomPopupView implements android.view.View$OnClickListener {
    public static final int y = 8;
    private com.yunke.helper.dialog.AddTaskDialog$OnClickListener w;
    private boolean x;

    static AddTaskDialog()
    {
        return;
    }

    public AddTaskDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected void J()
    {
        super.J();
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362636)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362494)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362210)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362791)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362775)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362771)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362765)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362777)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362697)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362450)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362448)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362690)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362785)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362447)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362446)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362637)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362755)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362693)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362786)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362696)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362788)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362784)).setOnClickListener(this);
        if (this.x) {
            ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362755)).setVisibility(0);
        }
        return;
    }

    public final boolean V()
    {
        return this.x;
    }

    public final com.yunke.helper.dialog.AddTaskDialog W(com.yunke.helper.dialog.AddTaskDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final com.yunke.helper.dialog.AddTaskDialog X(boolean p1)
    {
        this.x = p1;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559138;
    }

    public void onClick(android.view.View p4)
    {
        int v4_1;
        if (p4 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = Integer.valueOf(p4.getId());
        }
        if ((v4_1 == 0) || (v4_1.intValue() != 2131362294)) {
            if ((v4_1 == 0) || (v4_1.intValue() != 2131362636)) {
                if ((v4_1 == 0) || (v4_1.intValue() != 2131362494)) {
                    if ((v4_1 == 0) || (v4_1.intValue() != 2131362210)) {
                        if ((v4_1 == 0) || (v4_1.intValue() != 2131362755)) {
                            if ((v4_1 == 0) || (v4_1.intValue() != 2131362693)) {
                                if ((v4_1 == 0) || (v4_1.intValue() != 2131362786)) {
                                    if ((v4_1 == 0) || (v4_1.intValue() != 2131362690)) {
                                        if ((v4_1 == 0) || (v4_1.intValue() != 2131362785)) {
                                            if ((v4_1 == 0) || (v4_1.intValue() != 2131362637)) {
                                                if ((v4_1 == 0) || (v4_1.intValue() != 2131362696)) {
                                                    if ((v4_1 == 0) || (v4_1.intValue() != 2131362788)) {
                                                        if ((v4_1 == 0) || (v4_1.intValue() != 2131362784)) {
                                                            if (((v4_1 == 0) || (v4_1.intValue() != 2131362697)) && (((v4_1 == 0) || (v4_1.intValue() != 2131362777)) && (((v4_1 == 0) || (v4_1.intValue() != 2131362765)) && (((v4_1 == 0) || (v4_1.intValue() != 2131362771)) && (((v4_1 == 0) || (v4_1.intValue() != 2131362775)) && ((v4_1 == 0) || (v4_1.intValue() != 2131362791))))))) {
                                                                if (((v4_1 != 0) && (v4_1.intValue() == 2131362450)) || (((v4_1 != 0) && (v4_1.intValue() == 2131362448)) || (((v4_1 != 0) && (v4_1.intValue() == 2131362447)) || ((v4_1 != 0) && (v4_1.intValue() == 2131362446))))) {
                                                                    com.yunke.common.util.a.b(this.getContext(), "陆续开放，敬请期待");
                                                                    this.t();
                                                                }
                                                                return;
                                                            } else {
                                                                com.yunke.common.util.a.b(this.getContext(), "陆续开放，敬请期待");
                                                                this.t();
                                                                return;
                                                            }
                                                        } else {
                                                            com.yunke.common.util.a.b(this.getContext(), "陆续开放，敬请期待");
                                                            this.t();
                                                            return;
                                                        }
                                                    } else {
                                                        int v4_4 = this.w;
                                                        if (v4_4 != 0) {
                                                            v4_4.d("locality_xhs_video_interaction_type");
                                                        }
                                                        this.t();
                                                        return;
                                                    }
                                                } else {
                                                    int v4_3 = this.w;
                                                    if (v4_3 != 0) {
                                                        v4_3.d("locality_tiktok_video_interaction_type");
                                                    }
                                                    this.t();
                                                    return;
                                                }
                                            } else {
                                                int v4_2 = this.w;
                                                if (v4_2 != 0) {
                                                    v4_2.d("locality_wechat_video_interaction_type");
                                                }
                                                this.t();
                                                return;
                                            }
                                        } else {
                                            int v4_17 = this.w;
                                            if (v4_17 != 0) {
                                                v4_17.d("locality_xhs_extension_guest_type");
                                            }
                                            this.t();
                                            return;
                                        }
                                    } else {
                                        int v4_16 = this.w;
                                        if (v4_16 != 0) {
                                            v4_16.d("locality_tiktok_extension_guest_type");
                                        }
                                        this.t();
                                        return;
                                    }
                                } else {
                                    int v4_15 = this.w;
                                    if (v4_15 != 0) {
                                        v4_15.d("locality_xhs_send_video_type");
                                    }
                                    this.t();
                                    return;
                                }
                            } else {
                                int v4_14 = this.w;
                                if (v4_14 != 0) {
                                    v4_14.d("locality_tiktok_send_video_type");
                                }
                                this.t();
                                return;
                            }
                        } else {
                            int v4_13 = this.w;
                            if (v4_13 != 0) {
                                v4_13.d("locality_wechat_send_video_type");
                            }
                            this.t();
                            return;
                        }
                    } else {
                        int v4_12 = this.w;
                        if (v4_12 != 0) {
                            v4_12.b();
                        }
                        this.t();
                        return;
                    }
                } else {
                    int v4_10 = this.w;
                    if (v4_10 != 0) {
                        v4_10.c();
                    }
                    this.t();
                    return;
                }
            } else {
                int v4_7 = this.w;
                if (v4_7 != 0) {
                    v4_7.a();
                }
                this.t();
                return;
            }
        } else {
            this.t();
            return;
        }
    }

    public final void setShowWechatSendVideo(boolean p1)
    {
        this.x = p1;
        return;
    }
}
