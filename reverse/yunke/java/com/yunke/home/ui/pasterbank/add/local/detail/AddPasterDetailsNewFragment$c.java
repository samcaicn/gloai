package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsNewFragment$c implements p1.l {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment a;

    public AddPasterDetailsNewFragment$c(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p4)
    {
        if ((p4 != null) && (!p4.isEmpty())) {
            if (kotlin.collections.CollectionsKt___CollectionsKt.c0(p4) != null) {
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$c$a v0_9 = this.a;
                String v1_3 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                String v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v1_3).getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRealPath(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.M(v0_9, v1_1);
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$c$a v0_0 = this.a;
                com.bumptech.glide.RequestBuilder v4_1 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                com.bumptech.glide.RequestBuilder v4_3 = ((com.luck.picture.lib.entity.LocalMedia) v4_1).getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getFileName(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.N(v0_0, v4_3);
                com.bumptech.glide.Glide.with(this.a.requireContext()).asBitmap().load(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.I(this.a)).apply(com.bumptech.glide.request.RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL)).into(new com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment$c$a(this.a));
            } else {
                return;
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
