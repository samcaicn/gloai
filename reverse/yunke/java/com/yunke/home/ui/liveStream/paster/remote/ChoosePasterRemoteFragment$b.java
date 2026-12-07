package com.yunke.home.ui.liveStream.paster.remote;
public final class ChoosePasterRemoteFragment$b implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment a;

    public ChoosePasterRemoteFragment$b(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p8)
    {
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment v0_4 = com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.P(this.a);
        if ((v0_4 != null) && ((v0_4.length() != 0) && ((p8 == null) || (p8.length() == 0)))) {
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.U(this.a, 1);
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteViewModel.e(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.Q(this.a), com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.O(this.a), 0, 0, 6, 0);
        }
        String v8_2;
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment v7_1 = this.a;
        if (p8 == null) {
            v8_2 = 0;
        } else {
            String v8_1 = p8.toString();
            if (v8_1 == null) {
            } else {
                v8_2 = kotlin.text.StringsKt__StringsKt.T0(v8_1).toString();
            }
        }
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.V(v7_1, v8_2);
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
