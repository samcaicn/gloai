package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressBookSetColorDialogFragment extends androidx.fragment.app.DialogFragment implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding a;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener b;
    private String c;

    static AddressBookSetColorDialogFragment()
    {
        return;
    }

    public AddressBookSetColorDialogFragment()
    {
        this.c = "";
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment.p(p0, p1, p2);
        return;
    }

    private final int n(String p2)
    {
        if (!android.text.TextUtils.isEmpty(p2)) {
            switch (p2.hashCode()) {
                case -734239628:
                    if (p2.equals("yellow")) {
                        return 2131364319;
                    }
                case 112785:
                    if (p2.equals("red")) {
                        return 2131364311;
                    }
                case 3027034:
                    if (p2.equals("blue")) {
                        return 2131364304;
                    }
                case 98619139:
                    p2.equals("green");
                    break;
                default:
            }
        }
        return 2131364306;
    }

    private static final void p(com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment p2, android.widget.RadioGroup p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        String v3_5 = p2.a;
        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v0 = 0;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        if (p4 != v3_5.rbBlue.getId()) {
            String v3_2 = p2.a;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_2 = 0;
            }
            if (p4 != v3_2.rbGreen.getId()) {
                String v3_6 = p2.a;
                if (v3_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_6 = 0;
                }
                if (p4 != v3_6.rbRed.getId()) {
                    String v3_9 = p2.a;
                    if (v3_9 != null) {
                        v0 = v3_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (p4 == v0.rbYellow.getId()) {
                        p2.c = "yellow";
                    }
                    return;
                } else {
                    p2.c = "red";
                    return;
                }
            } else {
                p2.c = "green";
                return;
            }
        } else {
            p2.c = "blue";
            return;
        }
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment o(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "color");
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putString("color", p3);
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment v3_2 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment();
        v3_2.setArguments(v1_1);
        return v3_2;
    }

    public void onClick(android.view.View p5)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_5;
        String v0_0 = 0;
        if (p5 == null) {
            v5_5 = 0;
        } else {
            v5_5 = Integer.valueOf(p5.getId());
        }
        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_6 = v1_1.clGreen.getId();
        if ((v5_5 == null) || (v5_5.intValue() != v1_6)) {
            com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_8 = this.a;
            if (v1_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_8 = 0;
            }
            com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_10 = v1_8.clYellow.getId();
            if ((v5_5 == null) || (v5_5.intValue() != v1_10)) {
                com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_12 = this.a;
                if (v1_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_12 = 0;
                }
                com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_14 = v1_12.clRed.getId();
                if ((v5_5 == null) || (v5_5.intValue() != v1_14)) {
                    com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_16 = this.a;
                    if (v1_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_16 = 0;
                    }
                    com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_18 = v1_16.clBlue.getId();
                    if ((v5_5 == null) || (v5_5.intValue() != v1_18)) {
                        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_0 = this.a;
                        if (v1_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_3 = v1_0.tvCancel.getId();
                        if ((v5_5 == null) || (v5_5.intValue() != v1_3)) {
                            com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_5 = this.a;
                            if (v1_5 != null) {
                                v0_0 = v1_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v0_4 = v0_0.tvEnsure.getId();
                            if ((v5_5 != null) && (v5_5.intValue() == v0_4)) {
                                com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_3 = this.b;
                                if (v5_3 != null) {
                                    String v0_5 = this.c;
                                    if (v0_5 == null) {
                                        v0_5 = "green";
                                    }
                                    v5_3.a(v0_5);
                                }
                                this.dismiss();
                            }
                            return;
                        } else {
                            com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_1 = this.b;
                            if (v5_1 != null) {
                                v5_1.b();
                            }
                            this.dismiss();
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_12 = this.a;
                        if (v5_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v5_12 = 0;
                        }
                        com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_13 = v5_12.rg;
                        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_19 = this.a;
                        if (v1_19 != null) {
                            v0_0 = v1_19;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v5_13.check(v0_0.rbBlue.getId());
                        return;
                    }
                } else {
                    com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_10 = this.a;
                    if (v5_10 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_10 = 0;
                    }
                    com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_11 = v5_10.rg;
                    com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_15 = this.a;
                    if (v1_15 != null) {
                        v0_0 = v1_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v5_11.check(v0_0.rbRed.getId());
                    return;
                }
            } else {
                com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_8 = this.a;
                if (v5_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v5_8 = 0;
                }
                com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_9 = v5_8.rg;
                com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_11 = this.a;
                if (v1_11 != null) {
                    v0_0 = v1_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v5_9.check(v0_0.rbYellow.getId());
                return;
            }
        } else {
            com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_4 = this.a;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener v5_6 = v5_4.rg;
            com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1_7 = this.a;
            if (v1_7 != null) {
                v0_0 = v1_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v5_6.check(v0_0.rbGreen.getId());
            return;
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p6)
    {
        android.app.Dialog v6_1 = super.onCreateDialog(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v6_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v6_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559076, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v6_1.getWindow();
        if (v0_4 != null) {
            v2_0 = v0_4.getAttributes();
        }
        if (v2_0 != null) {
            v2_0.width = -1;
        }
        if (v2_0 != null) {
            v2_0.height = -2;
        }
        if (v0_4 != null) {
            v0_4.setAttributes(v2_0);
        }
        if (v0_4 != null) {
            v0_4.setGravity(80);
        }
        return v6_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding.inflate(android.view.LayoutInflater.from(this.getContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(context))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        return v1_2.getRoot();
    }

    public void onViewCreated(android.view.View p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        super.onViewCreated(p4, p5);
        android.widget.RadioGroup v4_5 = this.requireArguments().getString("color", "");
        com.yunke.helper.ui.wxcontacts.dialog.j v5_1 = this.a;
        com.yunke.helper.ui.databinding.DialogAddressBookSetColorBinding v1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.clGreen.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_3 = this.a;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.clYellow.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_5 = this.a;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        v5_5.clRed.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_7 = this.a;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.clBlue.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_9 = this.a;
        if (v5_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_9 = 0;
        }
        v5_9.tvCancel.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_11 = this.a;
        if (v5_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_11 = 0;
        }
        v5_11.tvEnsure.setOnClickListener(this);
        com.yunke.helper.ui.wxcontacts.dialog.j v5_13 = this.a;
        if (v5_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_13 = 0;
        }
        com.yunke.helper.ui.wxcontacts.dialog.j v5_15 = v5_13.rg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "color");
        v5_15.check(this.n(v4_5));
        android.widget.RadioGroup v4_3 = this.a;
        if (v4_3 != null) {
            v1 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.rg.setOnCheckedChangeListener(new com.yunke.helper.ui.wxcontacts.dialog.j(this));
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment q(com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment$OnSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return this;
    }
}
