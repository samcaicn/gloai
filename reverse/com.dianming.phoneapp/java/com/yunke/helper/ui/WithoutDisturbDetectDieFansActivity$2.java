package com.yunke.helper.ui;
 class WithoutDisturbDetectDieFansActivity$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity a;

    WithoutDisturbDetectDieFansActivity$2(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        boolean v2_8 = com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.L(this.a).getText().toString();
        if ((!android.text.TextUtils.isEmpty(v2_8)) && ((v2_8.contains("{备注}")) || (v2_8.contains("{特殊备注}")))) {
            return;
        } else {
            com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.T(this.a).setSelected(0);
            com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.S(this.a).setSelected(0);
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
