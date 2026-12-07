package com.yunke.home.ui.ttsbank.choose;
public final class TTSChooseFragment$b implements android.text.TextWatcher {
    public final synthetic com.yunke.home.ui.ttsbank.choose.TTSChooseFragment a;

    public TTSChooseFragment$b(com.yunke.home.ui.ttsbank.choose.TTSChooseFragment p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        int v2_5;
        if (p2 == 0) {
            v2_5 = 0;
        } else {
            int v2_2 = p2.toString();
            if (v2_2 == 0) {
            } else {
                v2_5 = kotlin.text.StringsKt__StringsKt.T0(v2_2).toString();
            }
        }
        int v2_3;
        androidx.appcompat.widget.AppCompatImageView v1_3 = ((com.yunke.home.databinding.FragmentTtsChooseBinding) this.a.getVb()).ivClear;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "ivClear");
        if ((v2_5 != 0) && (v2_5.length() != 0)) {
            v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        x.c.s(v1_3, (v2_3 ^ 1));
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
