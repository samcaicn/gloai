package com.yunke.helper.ui.redenvelopes;
public final class GiveRedEnvelopesActivity$moneyTextWatcher$1 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity a;

    GiveRedEnvelopesActivity$moneyTextWatcher$1(com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "s");
        com.yunke.helper.ui.redenvelopes.GiveRedEnvelopesActivity.N(this.a);
        int v8_1 = kotlin.text.StringsKt.indexOf$default(p8, ".", 0, 0, 6, 0);
        if ((v8_1 > 0) && (((p8.length() - v8_1) - 1) > 2)) {
            p8.delete((v8_1 + 3), (v8_1 + 4));
        }
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "s");
        return;
    }
}
