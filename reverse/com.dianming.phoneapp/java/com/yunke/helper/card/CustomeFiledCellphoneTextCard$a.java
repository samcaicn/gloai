package com.yunke.helper.card;
 class CustomeFiledCellphoneTextCard$a implements android.text.TextWatcher {
    final synthetic com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity a;
    final synthetic com.yunke.helper.card.CustomeFiledCellphoneTextCard b;

    CustomeFiledCellphoneTextCard$a(com.yunke.helper.card.CustomeFiledCellphoneTextCard p1, com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void afterTextChanged(android.text.Editable p5)
    {
        this.a.setValues(java.util.Arrays.asList(new String[] {p5.toString().trim()})));
        com.yunke.helper.card.CustomeFiledCellphoneTextCard$a$a v0_2 = new java.util.HashMap();
        v0_2.put("wechatAlias", this.a.getWechatAlias());
        v0_2.put("wechatNickname", this.a.getCustomerWechatNickname());
        v0_2.put("customerWechatAlias", this.a.getCustomerWechatAlias());
        v0_2.put("customerWechatArea", this.a.getCustomerWechatArea());
        java.util.ArrayList v1_10 = new java.util.ArrayList();
        if (!"0".equals(this.a.getDefine())) {
            if ("1".equals(this.a.getDefine())) {
                v1_10.add(new com.yunke.common.net.request.WxCustomerEditBody$CustomeFileValue().id(this.a.getId()).values(java.util.Arrays.asList(new String[] {p5.toString().trim()}))));
            }
        } else {
            v0_2.put(this.a.getFieldCode(), p5.toString().trim());
        }
        com.yunke.common.net.d.with().e0(new com.yunke.common.net.request.WxCustomerEditBody().info(v0_2).customFieldValues(v1_10)).enqueue(new com.yunke.helper.card.CustomeFiledCellphoneTextCard$a$a(this));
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
