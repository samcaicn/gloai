package com.yunke.helper.ui.materialHome.adapter;
public final class HomeYxzToolAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static HomeYxzToolAdapter()
    {
        return;
    }

    public HomeYxzToolAdapter()
    {
        super(2131559604, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.YxzHomeToolEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        p4.setText(2131365595, p5.getName());
        android.widget.ImageView v4_2 = ((android.widget.ImageView) p4.getView(2131363392));
        if (p5.getIcon() != null) {
            String v1_0 = this.getContext();
            boolean v5_1 = p5.getIcon();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "item.icon");
            com.yunke.common.util.GlideUtils.a.m(v1_0, v5_1, v4_2);
            return;
        } else {
            boolean v5_2 = p5.getName();
            int v0_4 = 2131231537;
            if (v5_2) {
                switch (v5_2.hashCode()) {
                    case -747113591:
                        if (v5_2.equals("朋友圈创作")) {
                            v0_4 = 2131231523;
                        }
                    case 1045288540:
                        if (v5_2.equals("营销文案")) {
                            v0_4 = 2131231513;
                        }
                        break;
                    case 1158439840:
                        v5_2.equals("销售话术");
                        break;
                    case 1275515989:
                        if (v5_2.equals("小红书助手")) {
                            v0_4 = 2131231536;
                        }
                        break;
                    default:
                }
            }
            v4_2.setImageResource(v0_4);
            return;
        }
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.YxzHomeToolEntity) p2));
        return;
    }
}
