package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsFragment$d implements p1.l {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment a;

    public AddPasterDetailsFragment$d(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p4)
    {
        if ((p4 != null) && (!p4.isEmpty())) {
            if (kotlin.collections.CollectionsKt___CollectionsKt.c0(p4) != null) {
                String v0_5 = this.a;
                String v1_3 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_3);
                String v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v1_3).getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRealPath(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.N(v0_5, v1_1);
                String v0_0 = this.a;
                com.bumptech.glide.RequestBuilder v4_1 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                com.bumptech.glide.RequestBuilder v4_3 = ((com.luck.picture.lib.entity.LocalMedia) v4_1).getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getFileName(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.O(v0_0, v4_3);
                com.bumptech.glide.Glide.with(this.a.requireContext()).load(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.K(this.a)).into(((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.a.getVb()).ivBgBg);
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
