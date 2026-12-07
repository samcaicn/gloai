package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$onTextWatcher$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$onTextWatcher$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "s");
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }

    public void onTextChanged(CharSequence p10, int p11, int p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "s");
        p13 = 0;
        android.widget.Button v1 = 0;
        if ((kotlin.text.StringsKt.contains$default(p10.toString(), ".", 0, 2, 0)) && (((p10.length() - 1) - kotlin.text.StringsKt.indexOf$default(p10.toString(), ".", 0, 0, 6, 0)) > 2)) {
            android.widget.EditText v11_28 = p10.toString().subSequence(0, (kotlin.text.StringsKt.indexOf$default(p10.toString(), ".", 0, 0, 6, 0) + 3));
            int v3_9 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v3_9 != 0) {
                int v3_10 = v3_9.etMoney;
                if (v3_10 != 0) {
                    v3_10.setText(v11_28);
                }
            }
            int v3_12 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v3_12 != 0) {
                int v3_13 = v3_12.etMoney;
                if (v3_13 != 0) {
                    v3_13.setSelection(v11_28.length());
                }
            }
        }
        android.widget.EditText v11_30 = p10.toString();
        int v3_15 = (v11_30.length() - 1);
        int v4_2 = 0;
        int v5_1 = 0;
        while (v4_2 <= v3_15) {
            int v7_6;
            if (v5_1 != 0) {
                v7_6 = v3_15;
            } else {
                v7_6 = v4_2;
            }
            int v7_9;
            if (kotlin.jvm.internal.Intrinsics.compare(v11_30.charAt(v7_6), 32) > 0) {
                v7_9 = 0;
            } else {
                v7_9 = 1;
            }
            if (v5_1 != 0) {
                if (v7_9 == 0) {
                    break;
                }
                v3_15--;
            } else {
                if (v7_9 != 0) {
                    v4_2++;
                } else {
                    v5_1 = 1;
                }
            }
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v11_30.subSequence(v4_2, (v3_15 + 1)).toString(), ".")) {
            android.widget.EditText v11_35 = new StringBuilder();
            v11_35.append("0");
            v11_35.append(p10);
            android.widget.EditText v11_37 = v11_35.toString();
            int v4_5 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v4_5 != 0) {
                int v4_6 = v4_5.etMoney;
                if (v4_6 != 0) {
                    v4_6.setText(v11_37);
                }
            }
            android.widget.EditText v11_2 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v11_2 != null) {
                android.widget.EditText v11_3 = v11_2.etMoney;
                if (v11_3 != null) {
                    v11_3.setSelection(2);
                }
            }
        }
        if (kotlin.text.StringsKt.startsWith$default(p10.toString(), "0", 0, 2, 0)) {
            android.widget.EditText v11_6 = p10.toString();
            int v3_1 = (v11_6.length() - 1);
            int v4_0 = 0;
            int v5_0 = 0;
            while (v4_0 <= v3_1) {
                int v7_0;
                if (v5_0 != 0) {
                    v7_0 = v3_1;
                } else {
                    v7_0 = v4_0;
                }
                int v7_3;
                if (kotlin.jvm.internal.Intrinsics.compare(v11_6.charAt(v7_0), 32) > 0) {
                    v7_3 = 0;
                } else {
                    v7_3 = 1;
                }
                if (v5_0 != 0) {
                    if (v7_3 == 0) {
                        break;
                    }
                    v3_1--;
                } else {
                    if (v7_3 != 0) {
                        v4_0++;
                    } else {
                        v5_0 = 1;
                    }
                }
            }
            if (v11_6.subSequence(v4_0, (v3_1 + 1)).toString().length() > 1) {
                android.widget.EditText v11_13 = p10.toString().substring(1, 2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_13, "this as java.lang.String…ing(startIndex, endIndex)");
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v11_13, ".")) {
                    android.widget.EditText v11_16 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
                    if (v11_16 != null) {
                        android.widget.EditText v11_17 = v11_16.etMoney;
                        if (v11_17 != null) {
                            v11_17.setText(p10.subSequence(0, 1));
                        }
                    }
                    android.widget.EditText v11_19 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
                    if (v11_19 != null) {
                        android.widget.EditText v11_20 = v11_19.etMoney;
                        if (v11_20 != null) {
                            v11_20.setSelection(1);
                        }
                    }
                }
            }
        }
        if (p10.length() <= 0) {
            float v10_2 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v10_2 != 0) {
                v1 = v10_2.btnWithdrawal;
            }
            if (v1 != null) {
                v1.setEnabled(0);
                return;
            }
        } else {
            android.widget.EditText v11_23 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v11_23 != null) {
                v1 = v11_23.btnWithdrawal;
            }
            if (v1 != null) {
                if (Float.parseFloat(p10.toString()) > 0) {
                    p13 = 1;
                }
                v1.setEnabled(p13);
                return;
            }
        }
        return;
    }
}
