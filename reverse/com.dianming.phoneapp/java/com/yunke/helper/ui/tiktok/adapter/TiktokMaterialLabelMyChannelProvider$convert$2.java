package com.yunke.helper.ui.tiktok.adapter;
public final class TiktokMaterialLabelMyChannelProvider$convert$2 implements android.text.TextWatcher {
    final synthetic com.chad.library.adapter.base.viewholder.BaseViewHolder a;
    final synthetic com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider b;
    final synthetic android.widget.EditText c;

    TiktokMaterialLabelMyChannelProvider$convert$2(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider p2, android.widget.EditText p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void afterTextChanged(android.text.Editable p4)
    {
        String v4_1 = String.valueOf(p4);
        this.a.setGone(2131363425, android.text.TextUtils.isEmpty(v4_1));
        com.yunke.helper.ui.tiktok.adapter.TiktokMaterialLabelMyChannelProvider.b(this.b, this.c, v4_1);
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
