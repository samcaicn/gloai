package com.yunke.helper.card;
public final synthetic class f implements android.view.View$OnClickListener {
    public final synthetic com.yunke.helper.card.CustomeFiledSingleChoiceCard a;
    public final synthetic com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity b;
    public final synthetic android.transition.TransitionSet c;

    public synthetic f(com.yunke.helper.card.CustomeFiledSingleChoiceCard p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2, android.transition.TransitionSet p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.helper.card.CustomeFiledSingleChoiceCard.g(this.a, this.b, this.c, p4);
        return;
    }
}
