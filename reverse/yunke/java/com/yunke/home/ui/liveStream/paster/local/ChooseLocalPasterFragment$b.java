package com.yunke.home.ui.liveStream.paster.local;
public final class ChooseLocalPasterFragment$b implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment a;

    public ChooseLocalPasterFragment$b(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel v0_5 = com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.P(this.a);
        String v1 = 0;
        if ((v0_5 != null) && ((v0_5.length() != 0) && ((p6 == null) || (p6.length() == 0)))) {
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.U(this.a, 0);
            com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterViewModel.e(com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.Q(this.a), com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.O(this.a), 0, 2, 0);
        }
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment v5_1 = this.a;
        if (p6 != null) {
            CharSequence v6_1 = p6.toString();
            if (v6_1 != null) {
                v1 = kotlin.text.StringsKt__StringsKt.T0(v6_1).toString();
            }
        }
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment.V(v5_1, v1);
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
