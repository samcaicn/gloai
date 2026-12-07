package com.yunke.helper.ui;
public class WxCustomerBaseInfo extends android.widget.FrameLayout {
    private android.widget.TextView a;
    private android.widget.LinearLayout b;
    private android.widget.LinearLayout c;

    public WxCustomerBaseInfo(android.content.Context p1)
    {
        super(p1);
        super.b(p1);
        return;
    }

    public int a(com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity p1)
    {
        try {
            return Integer.valueOf(p1.getFieldType()).intValue();
        } catch (Exception) {
            return 0;
        }
    }

    void b(android.content.Context p2)
    {
        android.view.LayoutInflater.from(p2).inflate(2131560525, this);
        this.a = ((android.widget.TextView) this.findViewById(2131366198));
        this.b = ((android.widget.LinearLayout) this.findViewById(2131364031));
        this.c = ((android.widget.LinearLayout) this.findViewById(2131364000));
        return;
    }

    protected com.yunke.helper.card.CustomeFiledCard c(android.view.ViewGroup p2, int p3)
    {
        if (p3 == null) {
            return new com.yunke.helper.card.CustomeFiledTextCard(p2, this.getContext());
        } else {
            if (p3 == 1) {
                return new com.yunke.helper.card.CustomeFiledNumberCard(p2, this.getContext());
            } else {
                if (p3 == 2) {
                    return new com.yunke.helper.card.CustomeFiledSingleChoiceCard(p2, this.getContext());
                } else {
                    if (p3 == 3) {
                        return new com.yunke.helper.card.CustomeFiledMultiChoiceCard(p2, this.getContext());
                    } else {
                        if (p3 == 4) {
                            return new com.yunke.helper.card.CustomeFiledTimeCard(p2, this.getContext());
                        } else {
                            return new com.yunke.helper.card.CustomeFiledTextCard(p2, this.getContext());
                        }
                    }
                }
            }
        }
    }

    public void d()
    {
        this.b.removeAllViews();
        this.c.removeAllViews();
        return;
    }

    public void e(java.util.List p8, java.util.List p9)
    {
        this.d();
        com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity v0_2 = new java.util.ArrayList(p8);
        java.util.ArrayList v8_2 = new java.util.ArrayList(p9);
        int v1 = 0;
        if (v0_2.size() <= 0) {
            this.a.setVisibility(8);
        } else {
            this.a.setVisibility(0);
            com.yunke.helper.card.CustomeFiledCard v9_3 = com.yunke.common.utils.b0.e("key_hide_phone_setting", 0);
            android.view.View v2_1 = com.yunke.common.utils.b0.e("key_service_phone_setting", 0);
            int v3 = 0;
            while (v3 < v0_2.size()) {
                ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v0_2.get(v3)).setEditValue("1");
                if ((!android.text.TextUtils.equals("customerWechatRemark", ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v0_2.get(v3)).getFieldCode())) && (((v9_3 != 1) && (v2_1 != 1)) || (!android.text.TextUtils.equals("cellPhoneWxz", ((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v0_2.get(v3)).getFieldCode())))) {
                    com.yunke.helper.card.CustomeFiledCard v4_13 = this.c(this.b, this.a(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v0_2.get(v3))));
                    this.b.addView(v4_13.itemView);
                    v4_13.a(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v0_2.get(v3)));
                }
                v3++;
            }
        }
        while (v1 < v8_2.size()) {
            com.yunke.helper.card.CustomeFiledCard v9_6 = this.c(this.c, this.a(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v8_2.get(v1))));
            this.c.addView(v9_6.itemView);
            v9_6.a(((com.yunke.common.net.entity.YunkeContactInfoEntity$CustomeFiledEntity) v8_2.get(v1)));
            v1++;
        }
        return;
    }
}
