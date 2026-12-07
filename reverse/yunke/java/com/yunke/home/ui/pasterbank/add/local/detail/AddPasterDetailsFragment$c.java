package com.yunke.home.ui.pasterbank.add.local.detail;
public final class AddPasterDetailsFragment$c implements p1.l {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment a;

    public AddPasterDetailsFragment$c(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p4)
    {
        if ((p4 != 0) && (!p4.isEmpty())) {
            if (kotlin.collections.CollectionsKt___CollectionsKt.c0(p4) != null) {
                String v0_5 = this.a;
                int v1_4 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                int v1_1 = ((com.luck.picture.lib.entity.LocalMedia) v1_4).getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRealPath(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.P(v0_5, v1_1);
                String v0_0 = this.a;
                int v4_1 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                int v4_3 = ((com.luck.picture.lib.entity.LocalMedia) v4_1).getFileName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getFileName(...)");
                com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.Q(v0_0, v4_3);
                ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.a.getVb()).ivContent.m(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsFragment.L(this.a), 1119092736, 1126170624);
                ((com.yunke.home.databinding.FragmentAddPasterOtherDetailsBinding) this.a.getVb()).ivContent.setZoomEnabled(1);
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
