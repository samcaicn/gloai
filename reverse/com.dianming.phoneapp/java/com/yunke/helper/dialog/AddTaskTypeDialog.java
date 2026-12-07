package com.yunke.helper.dialog;
public final class AddTaskTypeDialog extends com.lxj.xpopup.core.BottomPopupView implements android.view.View$OnClickListener {
    public static final int x = 8;
    private com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener w;

    static AddTaskTypeDialog()
    {
        return;
    }

    public AddTaskTypeDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        return;
    }

    protected void J()
    {
        super.J();
        ((android.widget.TextView) this.findViewById(2131365114)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362679)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362794)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362542)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362731)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362601)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362498)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362639)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362558)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362280)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362468)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362276)).setOnClickListener(this);
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362227)).setOnClickListener(this);
        return;
    }

    public final com.yunke.helper.dialog.AddTaskTypeDialog V(com.yunke.helper.dialog.dialogInterface.AddTypeDialogListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    protected int getImplLayoutId()
    {
        return 2131559140;
    }

    public void onClick(android.view.View p3)
    {
        int v3_1;
        if (p3 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = Integer.valueOf(p3.getId());
        }
        if ((v3_1 == 0) || (v3_1.intValue() != 2131362679)) {
            if ((v3_1 == 0) || (v3_1.intValue() != 2131362794)) {
                if ((v3_1 == 0) || (v3_1.intValue() != 2131362542)) {
                    if ((v3_1 == 0) || (v3_1.intValue() != 2131362731)) {
                        if ((v3_1 == 0) || (v3_1.intValue() != 2131362601)) {
                            if ((v3_1 == 0) || (v3_1.intValue() != 2131362498)) {
                                if ((v3_1 == 0) || (v3_1.intValue() != 2131362639)) {
                                    if ((v3_1 == 0) || (v3_1.intValue() != 2131362558)) {
                                        if ((v3_1 == 0) || (v3_1.intValue() != 2131362280)) {
                                            if ((v3_1 == 0) || (v3_1.intValue() != 2131362468)) {
                                                if ((v3_1 == 0) || (v3_1.intValue() != 2131362276)) {
                                                    if ((v3_1 == 0) || (v3_1.intValue() != 2131362227)) {
                                                        if ((v3_1 != 0) && (v3_1.intValue() == 2131365114)) {
                                                            this.t();
                                                        }
                                                    } else {
                                                        this.t();
                                                        return;
                                                    }
                                                } else {
                                                    this.t();
                                                    return;
                                                }
                                            } else {
                                                this.t();
                                                return;
                                            }
                                        } else {
                                            this.t();
                                            return;
                                        }
                                    } else {
                                        this.t();
                                        return;
                                    }
                                } else {
                                    this.t();
                                    return;
                                }
                            } else {
                                this.t();
                                return;
                            }
                        } else {
                            this.t();
                            return;
                        }
                    } else {
                        this.t();
                        int v3_6 = this.w;
                        if (v3_6 != 0) {
                            v3_6.b();
                            return;
                        }
                    }
                } else {
                    this.t();
                    int v3_4 = this.w;
                    if (v3_4 != 0) {
                        v3_4.d();
                        return;
                    }
                }
            } else {
                this.t();
                return;
            }
        } else {
            this.t();
            int v3_3 = this.w;
            if (v3_3 != 0) {
                v3_3.f();
                return;
            }
        }
        return;
    }
}
