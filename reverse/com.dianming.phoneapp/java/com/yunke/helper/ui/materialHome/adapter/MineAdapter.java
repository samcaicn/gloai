package com.yunke.helper.ui.materialHome.adapter;
public final class MineAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static MineAdapter()
    {
        return;
    }

    public MineAdapter()
    {
        super(2131559680, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.ui.materialHome.entity.MineFunctionEntity p5)
    {
        int v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365595, p5.b());
        p4.setImageResource(2131363584, p5.a());
        int v0_1 = p5.c();
        if ((v0_1 == 0) || (v0_1.intValue() != 0)) {
            v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        int v5_3;
        p4.setGone(2131363816, v0_3);
        int v5_1 = p5.c();
        if ((v5_1 == 0) || (v5_1.intValue() != 1)) {
            v5_3 = 2131231502;
        } else {
            v5_3 = 2131231507;
        }
        p4.setImageResource(2131363816, v5_3);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.materialHome.entity.MineFunctionEntity) p2));
        return;
    }
}
