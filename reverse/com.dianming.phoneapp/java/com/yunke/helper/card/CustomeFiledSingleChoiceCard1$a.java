package com.yunke.helper.card;
 class CustomeFiledSingleChoiceCard1$a extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.card.CustomeFiledSingleChoiceCard1 d;

    CustomeFiledSingleChoiceCard1$a(com.yunke.helper.card.CustomeFiledSingleChoiceCard1 p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public android.view.View d(com.zhy.view.flowlayout.FlowLayout p2, int p3, Object p4)
    {
        android.widget.TextView v2_4 = ((android.widget.TextView) android.view.LayoutInflater.from(this.d.b).inflate(2131559757, 0));
        v2_4.setText(((com.yunke.common.net.entity.YunkeContactInfoEntity$OptinBean) p4).getOptionName());
        return v2_4;
    }
}
