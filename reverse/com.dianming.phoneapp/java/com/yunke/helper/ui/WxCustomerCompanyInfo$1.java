package com.yunke.helper.ui;
 class WxCustomerCompanyInfo$1 extends com.yunke.helper.ui.CustomeBaseRecyclerAdapter {
    final synthetic android.content.Context c;
    final synthetic com.yunke.helper.ui.WxCustomerCompanyInfo d;

    WxCustomerCompanyInfo$1(com.yunke.helper.ui.WxCustomerCompanyInfo p1, android.content.Context p2, android.content.Context p3)
    {
        this.d = p1;
        this.c = p3;
        super(p2);
        return;
    }

    protected com.yunke.helper.card.CustomeFiledCard e(android.view.ViewGroup p2, int p3)
    {
        if (p3 == 1) {
            return new com.yunke.helper.card.CustomeFiledNumberCard1(p2, this.c);
        } else {
            if (p3 == 2) {
                return new com.yunke.helper.card.CustomeFiledSingleChoiceCard1(p2, this.c);
            } else {
                if (p3 == 3) {
                    return new com.yunke.helper.card.CustomeFiledMultiChoiceCard1(p2, this.c);
                } else {
                    if (p3 == 4) {
                        return new com.yunke.helper.card.CustomeFiledTimeCard1(p2, this.c);
                    } else {
                        return new com.yunke.helper.card.CustomeFiledTextCard1(p2, this.c);
                    }
                }
            }
        }
    }

    public int getItemViewType(int p2)
    {
        try {
            return Integer.valueOf(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) this.b.get(p2)).getFieldType()).intValue();
        } catch (Exception) {
            return 0;
        }
    }
}
