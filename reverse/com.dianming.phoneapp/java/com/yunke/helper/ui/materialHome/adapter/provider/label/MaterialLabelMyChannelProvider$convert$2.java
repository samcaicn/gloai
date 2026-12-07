package com.yunke.helper.ui.materialHome.adapter.provider.label;
public final class MaterialLabelMyChannelProvider$convert$2 implements android.text.TextWatcher {
    final synthetic com.chad.library.adapter.base.viewholder.BaseViewHolder a;

    MaterialLabelMyChannelProvider$convert$2(com.chad.library.adapter.base.viewholder.BaseViewHolder p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        this.a.setGone(2131363425, android.text.TextUtils.isEmpty(String.valueOf(p3)));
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
