package com.yunke.helper.card;
public abstract class CustomeFiledCard extends com.yunke.helper.card.CustomeYunkeCard {

    public CustomeFiledCard(int p1, android.view.ViewGroup p2, android.content.Context p3)
    {
        super(p1, p2, p3);
        return;
    }

    protected void e(android.view.View p3)
    {
        if ((((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) this.a).getEditValue() != null) && (!"0".equals(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) this.a).getEditValue()))) {
            int v0_3 = 0;
        } else {
            v0_3 = 1;
        }
        p3.setEnabled(v0_3);
        return;
    }
}
