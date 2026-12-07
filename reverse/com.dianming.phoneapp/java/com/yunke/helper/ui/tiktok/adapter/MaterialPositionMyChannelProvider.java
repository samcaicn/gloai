package com.yunke.helper.ui.tiktok.adapter;
public final class MaterialPositionMyChannelProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static MaterialPositionMyChannelProvider()
    {
        return;
    }

    public MaterialPositionMyChannelProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p6, com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity p7)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        int v0_11 = p7.b();
        String v1 = 0;
        if (v0_11 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_11.getName();
        }
        int v0_6;
        int v3 = 1;
        p6.setGone(2131362946, (kotlin.jvm.internal.Intrinsics.areEqual(v0_1, "添加View¥¥##") ^ 1));
        int v0_4 = p7.b();
        if (v0_4 == 0) {
            v0_6 = 0;
        } else {
            v0_6 = v0_4.getName();
        }
        p6.setGone(2131363389, kotlin.jvm.internal.Intrinsics.areEqual(v0_6, "添加View¥¥##"));
        android.widget.TextView v6_2 = ((android.widget.TextView) p6.getView(2131365207));
        int v0_9 = p7.b();
        if (v0_9 != 0) {
            v1 = v0_9.getName();
        }
        v6_2.setText(v1);
        int v7_1 = p7.b();
        if ((v7_1 == 0) || (v7_1.isSort() != 1)) {
            v3 = 0;
        }
        v6_2.setSelected(v3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.tiktok.entity.TiktokChannelLabelEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 3;
    }

    public int getLayoutId()
    {
        return 2131559685;
    }
}
