package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsNewFragment$c$a extends com.bumptech.glide.request.target.SimpleTarget {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment a;

    public AddPasterDetailsNewFragment$c$a(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(android.graphics.Bitmap p3, com.bumptech.glide.request.transition.Transition p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "resource");
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.a.getVb()).sticker.a(new com.yunke.home.view.stickerlibrary.Sticker(this.a.requireContext(), p3, com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.I(this.a)));
        return;
    }

    public bridge synthetic void onResourceReady(Object p1, com.bumptech.glide.request.transition.Transition p2)
    {
        this.a(((android.graphics.Bitmap) p1), p2);
        return;
    }
}
