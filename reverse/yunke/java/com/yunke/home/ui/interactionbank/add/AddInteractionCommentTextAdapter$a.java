package com.yunke.home.ui.interactionbank.add;
public final class AddInteractionCommentTextAdapter$a implements android.text.TextWatcher {
    public final synthetic com.yunke.home.databinding.LayoutAddInteractionTextItemBinding a;
    public final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter b;
    public final synthetic com.android.lib.base.adapter.recycler.BindingViewHolder c;

    public AddInteractionCommentTextAdapter$a(com.yunke.home.databinding.LayoutAddInteractionTextItemBinding p1, com.yunke.home.ui.interactionbank.add.AddInteractionCommentTextAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void afterTextChanged(android.text.Editable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.a.tvReplyInputNum.setText(String.valueOf(p3.length()));
        com.yunke.home.ui.interactionbank.add.m v2_4 = ((com.yunke.home.ui.interactionbank.add.m) this.b.getItem(this.c.getBindingAdapterPosition()));
        if (v2_4 != null) {
            v2_4.b(p3.toString());
            return;
        } else {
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
