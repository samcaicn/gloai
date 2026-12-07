package com.yunke.helper.card;
 class CustomeFiledMultiChoiceCard1$b implements android.text.TextWatcher {
    final synthetic com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity a;
    final synthetic com.yunke.helper.card.CustomeFiledMultiChoiceCard1 b;

    CustomeFiledMultiChoiceCard1$b(com.yunke.helper.card.CustomeFiledMultiChoiceCard1 p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p6)
    {
        this.a.setValues(java.util.Arrays.asList(p6.toString().split(",")));
        com.yunke.helper.card.CustomeFiledMultiChoiceCard1$b$a v0_1 = new java.util.HashMap();
        v0_1.put("wechatAlias", this.a.getWechatAlias());
        v0_1.put("wechatNickname", this.a.getCustomerWechatNickname());
        v0_1.put("customerWechatAlias", this.a.getCustomerWechatAlias());
        v0_1.put("customerWechatArea", this.a.getCustomerWechatArea());
        java.util.ArrayList v1_10 = new java.util.ArrayList();
        if (!"0".equals(this.a.getDefine())) {
            if ("1".equals(this.a.getDefine())) {
                v1_10.add(new com.yunke.common.net.request.WxCustomerEditBody$CustomeFileValue().id(this.a.getId()).values(java.util.Arrays.asList(p6.toString().split(","))));
            }
        } else {
            v0_1.put(this.a.getFieldCode(), p6.toString().trim());
        }
        com.yunke.common.net.d.with().e0(new com.yunke.common.net.request.WxCustomerEditBody().info(v0_1).customFieldValues(v1_10)).enqueue(new com.yunke.helper.card.CustomeFiledMultiChoiceCard1$b$a(this));
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
