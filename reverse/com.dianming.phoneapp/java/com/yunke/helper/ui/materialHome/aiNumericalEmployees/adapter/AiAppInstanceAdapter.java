package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter;
public final class AiAppInstanceAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static AiAppInstanceAdapter()
    {
        return;
    }

    public AiAppInstanceAdapter()
    {
        super(2131559517, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.helper.entity.AiAppInstanceEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        String v0_11 = p5.getSize();
        int v1_3 = new StringBuilder();
        v1_3.append("当前已选择");
        v1_3.append(v0_11);
        v1_3.append("个账号");
        p4.setText(2131365908, v1_3.toString());
        int v5_1 = p5.getCategoryName();
        int v1_1 = 2131231993;
        switch (v5_1.hashCode()) {
            case -1789876998:
                if (v5_1.equals("TikTok")) {
                    v1_1 = 2131231446;
                } else {
                }
                break;
            case 779763:
                v5_1.equals("微信");
                break;
            case 786368:
                if (v5_1.equals("快手")) {
                    v1_1 = 2131231569;
                } else {
                }
                break;
            case 821277:
                if (v5_1.equals("抖音")) {
                    v1_1 = 2131231418;
                } else {
                }
                break;
            case 23672915:
                if (v5_1.equals("小红书")) {
                    v1_1 = 2131231997;
                } else {
                }
                break;
            case 622516972:
                if (v5_1.equals("企业微信")) {
                    v1_1 = 2131232175;
                } else {
                }
                break;
            default:
        }
        p4.setImageResource(2131363449, v1_1);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.entity.AiAppInstanceEntity) p2));
        return;
    }
}
