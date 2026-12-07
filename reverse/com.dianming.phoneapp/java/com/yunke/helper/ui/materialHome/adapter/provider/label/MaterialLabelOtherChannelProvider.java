package com.yunke.helper.ui.materialHome.adapter.provider.label;
public final class MaterialLabelOtherChannelProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static MaterialLabelOtherChannelProvider()
    {
        return;
    }

    public MaterialLabelOtherChannelProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity p3)
    {
        int v3_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        int v3_1 = p3.b();
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = v3_1.getName();
        }
        p2.setText(2131365207, v3_2);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 4;
    }

    public int getLayoutId()
    {
        return 2131559656;
    }
}
