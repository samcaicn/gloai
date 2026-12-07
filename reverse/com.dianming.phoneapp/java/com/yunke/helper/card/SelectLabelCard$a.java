package com.yunke.helper.card;
 class SelectLabelCard$a implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.task.data.LabelEntity a;
    final synthetic com.yunke.helper.card.SelectLabelCard b;

    SelectLabelCard$a(com.yunke.helper.card.SelectLabelCard p1, com.yunke.helper.task.data.LabelEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p6)
    {
        org.greenrobot.eventbus.EventBus v6_0 = this.a;
        int v1 = 1;
        v6_0.setFlag(Boolean.valueOf((v6_0.getFlag().booleanValue() ^ 1)));
        com.yunke.helper.card.SelectLabelCard.e(this.b).setChecked(this.a.getFlag().booleanValue());
        org.greenrobot.eventbus.EventBus v6_5 = com.yunke.helper.card.SelectLabelCard.f(this.b).iterator();
        int v2 = 0;
        while (v6_5.hasNext()) {
            boolean v3_4 = ((com.yunke.helper.task.data.LabelEntity) v6_5.next());
            if ((v3_4.getFlag().booleanValue()) && (!android.text.TextUtils.isEmpty(v3_4.getLabelName()))) {
                v2++;
            }
        }
        org.greenrobot.eventbus.EventBus v6_6 = org.greenrobot.eventbus.EventBus.getDefault();
        boolean v3_2 = new com.yunke.material.LabelSelectEvent();
        if (v2 != com.yunke.helper.card.SelectLabelCard.f(this.b).size()) {
            v1 = 0;
        }
        v6_6.post(v3_2.setFlag(v1));
        return;
    }
}
