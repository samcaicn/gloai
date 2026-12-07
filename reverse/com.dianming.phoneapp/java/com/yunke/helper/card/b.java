package com.yunke.helper.card;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic com.yunke.helper.card.CustomeFiledMultiChoiceCard a;
    public final synthetic com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity b;
    public final synthetic android.transition.TransitionSet c;

    public synthetic b(com.yunke.helper.card.CustomeFiledMultiChoiceCard p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2, android.transition.TransitionSet p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.helper.card.CustomeFiledMultiChoiceCard.g(this.a, this.b, this.c, p4);
        return;
    }
}
