package com.yunke.helper.ui.materialHome.adapter.provider.label;
public final class MaterialLabelOtherProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static MaterialLabelOtherProvider()
    {
        return;
    }

    public MaterialLabelOtherProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity p3)
    {
        int v3_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        int v3_3 = p3.b();
        if (v3_3 == 0) {
            v3_4 = 0;
        } else {
            v3_4 = v3_3.getName();
        }
        p2.setText(2131365592, v3_4);
        p2.setText(2131365517, "");
        p2.setGone(2131365296, 1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 2;
    }

    public int getLayoutId()
    {
        return 2131559655;
    }
}
