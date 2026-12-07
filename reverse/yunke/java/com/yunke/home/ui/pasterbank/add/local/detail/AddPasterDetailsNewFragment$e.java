package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsNewFragment$e extends com.bumptech.glide.request.target.SimpleTarget {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment a;
    public final synthetic java.util.List b;
    public final synthetic int c;

    public AddPasterDetailsNewFragment$e(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1, java.util.List p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(android.graphics.Bitmap p4, com.bumptech.glide.request.transition.Transition p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "resource");
        ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.a.getVb()).sticker.a(new com.yunke.home.view.stickerlibrary.Sticker(this.a.requireContext(), p4, ((com.yunke.home.model.SaveStickerBean) this.b.get(this.c)).getUrl(), this.c));
        String v3_3 = com.blankj.utilcode.util.i.g(Integer.valueOf(this.c));
        Object[] v5_4 = new StringBuilder();
        v5_4.append("paster_get2--json");
        v5_4.append(v3_3);
        v5_4.append(" ");
        Object[] v5_6 = new Object[0];
        timber.log.Timber.a.a(v5_4.toString(), v5_6);
        return;
    }

    public bridge synthetic void onResourceReady(Object p1, com.bumptech.glide.request.transition.Transition p2)
    {
        this.a(((android.graphics.Bitmap) p1), p2);
        return;
    }
}
