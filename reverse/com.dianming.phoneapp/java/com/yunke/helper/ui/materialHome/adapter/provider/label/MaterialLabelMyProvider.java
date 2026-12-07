package com.yunke.helper.ui.materialHome.adapter.provider.label;
public final class MaterialLabelMyProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static MaterialLabelMyProvider()
    {
        return;
    }

    public MaterialLabelMyProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p2, com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity p3)
    {
        int v3_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        int v3_2 = p3.b();
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getName();
        }
        p2.setText(2131365592, v3_3);
        p2.setGone(2131365296, 0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.helper.ui.materialHome.entity.ChannelLabelEntity) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559655;
    }
}
