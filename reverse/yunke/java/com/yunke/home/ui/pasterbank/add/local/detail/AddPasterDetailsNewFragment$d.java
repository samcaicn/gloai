package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsNewFragment$d implements p1.l {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment a;

    public AddPasterDetailsNewFragment$d(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p4)
    {
        if ((p4 != null) && (!p4.isEmpty())) {
            if (kotlin.collections.CollectionsKt___CollectionsKt.c0(p4) != null) {
                int v3_4;
                android.widget.ImageView v0_11 = this.a;
                String v1_3 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                String v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v1_3).getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRealPath(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.K(v0_11, v1_1);
                android.widget.ImageView v0_0 = this.a;
                android.widget.ImageView v4_1 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                android.widget.ImageView v4_3 = ((com.luck.picture.lib.entity.LocalMedia) v4_1).getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getFileName(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.L(v0_0, v4_3);
                com.bumptech.glide.Glide.with(this.a.requireContext()).asBitmap().load(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.H(this.a)).apply(com.bumptech.glide.request.RequestOptions.diskCacheStrategyOf(com.bumptech.glide.load.engine.DiskCacheStrategy.ALL)).into(((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.a.getVb()).ivAllBg);
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.G(this.a);
                if (!android.text.TextUtils.isEmpty(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsNewFragment.H(this.a))) {
                    v3_4 = 0;
                } else {
                    v3_4 = 8;
                }
                ((com.yunke.home.databinding.FragmentAddPasterOtherNewDetailsBinding) this.a.getVb()).ivDelBg.setVisibility(v3_4);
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
