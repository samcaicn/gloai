package com.yunke.aioutbound.view.main.customer.create;
public final class CreateCustomerAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public static final synthetic int f;
    public final com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding a;
    public final uo0 b;
    public final qh c;
    public com.yunke.aioutbound.view.main.customer.create.e d;
    public com.yunke.aioutbound.view.main.customer.create.d e;

    public CreateCustomerAdapter$ViewHolder(com.yunke.aioutbound.databinding.ItemCreateCustomerFieldBinding p1, uo0 p2, qh p3)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p12, int p13)
    {
        StringBuilder v1_3;
        ((wo0) p12).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v13_3 = this.a;
        android.widget.TextView v2_1 = ((wo0) p12).g;
        String v3_0 = ((wo0) p12).e;
        v13_3.tvName.setText(((wo0) p12).d);
        int v4 = 0;
        if (((wo0) p12).f != 1) {
            v1_3 = 4;
        } else {
            v1_3 = 0;
        }
        v13_3.tvRequired.setVisibility(v1_3);
        com.yunke.aioutbound.view.main.customer.create.e v0_13 = this.d;
        if (v0_13 != null) {
            v13_3.etInput.removeTextChangedListener(v0_13);
        }
        com.yunke.aioutbound.view.main.customer.create.e v0_21 = this.e;
        if (v0_21 != null) {
            v13_3.actvCompany.removeTextChangedListener(v0_21);
        }
        StringBuilder v1_20;
        this.d = 0;
        this.e = 0;
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "company")) || (v2_1 == 1)) {
            if (!((wo0) p12).d()) {
                v1_20 = 0;
            } else {
                v1_20 = 1;
            }
        } else {
            v1_20 = 2;
        }
        android.widget.AutoCompleteTextView v9_0;
        if (v1_20 != null) {
            v9_0 = 8;
        } else {
            v9_0 = 0;
        }
        android.widget.AutoCompleteTextView v9_1;
        v13_3.etInput.setVisibility(v9_0);
        if (v1_20 != 2) {
            v9_1 = 8;
        } else {
            v9_1 = 0;
        }
        android.widget.AutoCompleteTextView v9_2;
        v13_3.actvCompany.setVisibility(v9_1);
        if (v1_20 != 1) {
            v9_2 = 8;
        } else {
            v9_2 = 0;
        }
        android.widget.AutoCompleteTextView v9_3;
        v13_3.tvChoose.setVisibility(v9_2);
        if (v1_20 != 1) {
            v9_3 = 8;
        } else {
            v9_3 = 0;
        }
        v13_3.ivArrow.setVisibility(v9_3);
        v13_3.getRoot().setOnClickListener(0);
        v13_3.getRoot().setClickable(0);
        int v7_7 = this.c;
        if (v1_20 != 2) {
            android.widget.AutoCompleteTextView v9_4 = v13_3.actvCompany;
            v9_4.getClass();
            v7_7.invoke(v9_4, Boolean.FALSE);
        }
        if (v1_20 == 1) {
            StringBuilder v1_22 = ((wo0) p12).b();
            if ((v2_1 != 1) || ((((wo0) p12).n.length() <= 0) || (v1_22.length() <= 0))) {
                v13_3.tvChoose.setText(v1_22);
            } else {
                android.widget.TextView v2_6 = v13_3.tvChoose;
                String v3_1 = ((wo0) p12).n;
                StringBuilder v5_2 = new StringBuilder();
                v5_2.append(v1_22);
                v5_2.append("\n");
                v5_2.append(v3_1);
                v2_6.setText(v5_2.toString());
            }
            v13_3.tvChoose.setHint(((wo0) p12).c());
            if (!((wo0) p12).e()) {
                com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v13_3.getRoot(), new l2(8, this, ((wo0) p12)));
                return;
            } else {
                v13_3.getRoot().setOnClickListener(0);
                v13_3.getRoot().setClickable(0);
                return;
            }
        } else {
            if (v1_20 == 2) {
                androidx.constraintlayout.widget.ConstraintLayout v13_1 = v13_3.actvCompany;
                v13_1.getClass();
                v7_7.invoke(v13_1, Boolean.TRUE);
                v13_1.setHint(((wo0) p12).c());
                v13_1.setText(((wo0) p12).l);
                com.yunke.aioutbound.view.main.customer.create.e v0_4 = v13_1.getText();
                if (v0_4 != null) {
                    v4 = v0_4.length();
                }
                v13_1.setSelection(v4);
                v13_1.setEnabled((((wo0) p12).e() ^ 1));
                v13_1.setOnItemClickListener(new vo0(((wo0) p12), v13_1, this));
                com.yunke.aioutbound.view.main.customer.create.e v0_10 = new com.yunke.aioutbound.view.main.customer.create.d(((wo0) p12), this);
                v13_1.addTextChangedListener(v0_10);
                this.e = v0_10;
                return;
            } else {
                StringBuilder v1_10;
                androidx.constraintlayout.widget.ConstraintLayout v13_2 = v13_3.etInput;
                v13_2.getClass();
                v13_2.setHint(((wo0) p12).c());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "cellPhone")) {
                    v1_10 = 3;
                } else {
                    StringBuilder v1_5 = ((wo0) p12).c;
                    if (v1_5 != 1) {
                        if ((v1_5 != 5) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "email"))) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "scope")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "comInfo"))) {
                                v1_10 = 1;
                            } else {
                                v1_10 = 131073;
                            }
                        } else {
                            v1_10 = 33;
                        }
                    }
                }
                StringBuilder v1_14;
                v13_2.setInputType(v1_10);
                if ((kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "scope")) || (kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "comInfo"))) {
                    v1_14 = 0;
                } else {
                    v1_14 = 1;
                }
                v13_2.setSingleLine(v1_14);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, "cellPhone")) {
                    com.yunke.aioutbound.view.main.customer.create.e v0_15 = new android.text.InputFilter[0];
                    v13_2.setFilters(v0_15);
                } else {
                    v13_2.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(20)})));
                }
                v13_2.setText(((wo0) p12).b());
                com.yunke.aioutbound.view.main.customer.create.e v0_22 = v13_2.getText();
                if (v0_22 != null) {
                    v4 = v0_22.length();
                }
                v13_2.setSelection(v4);
                v13_2.setEnabled((((wo0) p12).e() ^ 1));
                com.yunke.aioutbound.view.main.customer.create.e v0_26 = new com.yunke.aioutbound.view.main.customer.create.e(((wo0) p12), this);
                v13_2.addTextChangedListener(v0_26);
                this.d = v0_26;
                return;
            }
        }
    }
}
