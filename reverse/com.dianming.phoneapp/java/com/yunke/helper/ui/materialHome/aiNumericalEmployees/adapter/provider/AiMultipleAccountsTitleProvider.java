package com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.provider;
public final class AiMultipleAccountsTitleProvider extends com.chad.library.adapter.base.provider.BaseItemProvider {
    public static final int a;

    static AiMultipleAccountsTitleProvider()
    {
        return;
    }

    public AiMultipleAccountsTitleProvider()
    {
        return;
    }

    public void a(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.repository.db.table.AppInstanceModel p4)
    {
        int v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "helper");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        int v0_11 = p4.getCategoryName();
        switch (v0_11.hashCode()) {
            case 779763:
                if (v0_11.equals("微信")) {
                    v0_2 = 2131232177;
                } else {
                    v0_2 = 2131232176;
                }
                break;
            case 786368:
                if (v0_11.equals("快手")) {
                    v0_2 = 2131232174;
                } else {
                }
                break;
            case 821277:
                if (v0_11.equals("抖音")) {
                    v0_2 = 2131232173;
                } else {
                }
                break;
            case 23672915:
                if (v0_11.equals("小红书")) {
                    v0_2 = 2131232181;
                } else {
                }
                break;
            case 622516972:
                if (v0_11.equals("企业微信")) {
                    v0_2 = 2131232175;
                } else {
                }
                break;
            default:
        }
        int v0_10;
        p3.setImageResource(2131363584, v0_2);
        p3.setText(2131366050, p4.getCategoryName());
        if (p4.getErrorType() > 0) {
            v0_10 = 0;
        } else {
            v0_10 = 1;
        }
        p3.setGone(2131365050, v0_10);
        p3.setText(2131365050, String.valueOf(p4.getErrorType()));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.a(p1, ((com.yunke.repository.db.table.AppInstanceModel) p2));
        return;
    }

    public int getItemViewType()
    {
        return 1;
    }

    public int getLayoutId()
    {
        return 2131559536;
    }
}
