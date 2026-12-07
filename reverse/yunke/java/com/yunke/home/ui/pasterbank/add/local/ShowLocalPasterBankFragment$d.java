package com.yunke.home.ui.pasterbank.add.local;
public final class ShowLocalPasterBankFragment$d implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment a;

    public ShowLocalPasterBankFragment$d(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v0_5 = com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.P(this.a);
        String v1 = 0;
        if ((v0_5 != null) && ((v0_5.length() != 0) && ((p6 == null) || (p6.length() == 0)))) {
            com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.R(this.a, 0);
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.l(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.Q(this.a), com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.O(this.a), 0, 2, 0);
        }
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment v5_1 = this.a;
        if (p6 != null) {
            CharSequence v6_1 = p6.toString();
            if (v6_1 != null) {
                v1 = kotlin.text.StringsKt__StringsKt.T0(v6_1).toString();
            }
        }
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.S(v5_1, v1);
        return;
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
