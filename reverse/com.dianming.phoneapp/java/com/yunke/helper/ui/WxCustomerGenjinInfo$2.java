package com.yunke.helper.ui;
 class WxCustomerGenjinInfo$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WxCustomerGenjinInfo a;

    WxCustomerGenjinInfo$2(com.yunke.helper.ui.WxCustomerGenjinInfo p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p10)
    {
        android.widget.TextView v1_9;
        com.yunke.helper.ui.WxCustomerGenjinInfo.t(this.a, ((com.yunke.common.net.entity.GenjinEntity) p10.getData()));
        android.widget.LinearLayout v0_52 = com.yunke.helper.ui.WxCustomerGenjinInfo.o(this.a);
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getProgressName())) {
            v1_9 = 0;
        } else {
            v1_9 = 8;
        }
        android.widget.TextView v1_25;
        v0_52.setVisibility(v1_9);
        android.widget.LinearLayout v0_38 = com.yunke.helper.ui.WxCustomerGenjinInfo.m(this.a);
        if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getLastAction())) {
            v1_25 = 0;
        } else {
            v1_25 = 8;
        }
        v0_38.setVisibility(v1_25);
        com.yunke.helper.ui.WxCustomerGenjinInfo.o(this.a).setText(((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getProgressName());
        com.yunke.helper.ui.WxCustomerGenjinInfo.m(this.a).setText(((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getLastAction());
        android.widget.LinearLayout v0_49 = ((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getFollowUpInfo();
        if (v0_49 == null) {
            com.yunke.helper.ui.WxCustomerGenjinInfo.b(this.a).setVisibility(8);
        } else {
            android.widget.TextView v1_32 = v0_49.getFollowUp();
            boolean v4_1 = v0_49.getCreatePerson();
            android.widget.TextView v5_6 = v0_49.getEditorNameList();
            StringBuilder v6_1 = new StringBuilder();
            int v7_5 = 0;
            while ((v5_6 != null) && (v7_5 < v5_6.size())) {
                v6_1.append(((String) v5_6.get(v7_5)));
                v6_1.append("，");
                v7_5++;
            }
            if (v6_1.length() > 0) {
                v6_1 = new StringBuilder(v6_1.substring(0, (v6_1.length() - 1)));
            }
            int v8_9;
            int v7_10 = com.yunke.helper.ui.WxCustomerGenjinInfo.g(this.a);
            if (!android.text.TextUtils.isEmpty(v1_32)) {
                v8_9 = 0;
            } else {
                v8_9 = 8;
            }
            int v8_1;
            v7_10.setVisibility(v8_9);
            int v7_12 = com.yunke.helper.ui.WxCustomerGenjinInfo.f(this.a);
            if (!android.text.TextUtils.isEmpty(v4_1)) {
                v8_1 = 0;
            } else {
                v8_1 = 8;
            }
            android.widget.TextView v5_1;
            v7_12.setVisibility(v8_1);
            int v7_1 = com.yunke.helper.ui.WxCustomerGenjinInfo.j(this.a);
            if ((v5_6 != null) && (!v5_6.isEmpty())) {
                v5_1 = 0;
            } else {
                v5_1 = 8;
            }
            int v7_4;
            v7_1.setVisibility(v5_1);
            android.widget.TextView v5_3 = com.yunke.helper.ui.WxCustomerGenjinInfo.i(this.a);
            if (!android.text.TextUtils.isEmpty(v0_49.getDataFrom())) {
                v7_4 = 0;
            } else {
                v7_4 = 8;
            }
            v5_3.setVisibility(v7_4);
            com.yunke.helper.ui.WxCustomerGenjinInfo.l(this.a).setText(v1_32);
            com.yunke.helper.ui.WxCustomerGenjinInfo.k(this.a).setText(v4_1);
            com.yunke.helper.ui.WxCustomerGenjinInfo.p(this.a).setText(v6_1);
            com.yunke.helper.ui.WxCustomerGenjinInfo.n(this.a).setText(v0_49.getDataFrom());
            if ((com.yunke.helper.ui.WxCustomerGenjinInfo.g(this.a).getVisibility() != 0) && ((com.yunke.helper.ui.WxCustomerGenjinInfo.f(this.a).getVisibility() != 0) && ((com.yunke.helper.ui.WxCustomerGenjinInfo.j(this.a).getVisibility() != 0) && ((com.yunke.helper.ui.WxCustomerGenjinInfo.i(this.a).getVisibility() != 0) && (com.yunke.helper.ui.WxCustomerGenjinInfo.h(this.a).getVisibility() != 0))))) {
                com.yunke.helper.ui.WxCustomerGenjinInfo.b(this.a).setVisibility(8);
            } else {
                com.yunke.helper.ui.WxCustomerGenjinInfo.b(this.a).setVisibility(0);
            }
        }
        if (((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getCutomerTags() == null) {
            ((com.yunke.common.net.entity.GenjinEntity) p10.getData()).setCutomerTags(java.util.Collections.EMPTY_LIST);
        }
        if (((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getCutomerTags().size() <= 0) {
            com.yunke.helper.ui.WxCustomerGenjinInfo.q(this.a).setVisibility(0);
        } else {
            com.yunke.helper.ui.WxCustomerGenjinInfo.q(this.a).setVisibility(4);
        }
        com.yunke.helper.ui.WxCustomerGenjinInfo.s(this.a, new com.yunke.helper.ui.WxCustomerGenjinInfo$2$1(this, ((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getCutomerTags()));
        com.yunke.helper.ui.WxCustomerGenjinInfo.a(this.a).setAdapter(com.yunke.helper.ui.WxCustomerGenjinInfo.e(this.a));
        android.widget.TextView v10_3 = ((com.yunke.common.net.entity.GenjinEntity) p10.getData()).getSaleList();
        android.widget.LinearLayout v0_40 = new StringBuilder();
        android.widget.TextView v1_17 = 0;
        while ((v10_3 != null) && (v1_17 < v10_3.size())) {
            String v2_7 = ((com.yunke.common.net.entity.MultiGenjinEntity) v10_3.get(v1_17)).getUserName();
            if (!android.text.TextUtils.isEmpty(v2_7)) {
                v0_40.append(v2_7);
                v0_40.append("、");
            }
            v1_17++;
        }
        if (v0_40.length() > 0) {
            v0_40 = new StringBuilder(v0_40.substring(0, (v0_40.length() - 1)));
        }
        com.yunke.helper.ui.WxCustomerGenjinInfo.r(this.a).setText(v0_40);
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
