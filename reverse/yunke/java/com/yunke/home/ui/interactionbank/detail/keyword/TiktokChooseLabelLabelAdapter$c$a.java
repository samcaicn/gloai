package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter$c$a implements android.text.TextWatcher {
    public final synthetic com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding a;

    public TiktokChooseLabelLabelAdapter$c$a(com.yunke.home.databinding.ItemTiktokMaterialLabelMyChannelBinding p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        int v1_3;
        if (!android.text.TextUtils.isEmpty(String.valueOf(p1))) {
            v1_3 = 0;
        } else {
            v1_3 = 8;
        }
        this.a.ivAddMsg.setVisibility(v1_3);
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
