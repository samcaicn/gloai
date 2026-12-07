package com.yunke.helper.ui;
 class WxCustomerGenjinInfo$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WxCustomerGenjinInfo a;

    WxCustomerGenjinInfo$3(com.yunke.helper.ui.WxCustomerGenjinInfo p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataListEntity p21)
    {
        if ((p21.getData() == null) || (!p21.getData().isEmpty())) {
            com.yunke.helper.ui.WxCustomerGenjinInfo.c(this.a).setVisibility(8);
            return;
        } else {
            int v2_1 = 0;
            com.yunke.helper.ui.WxCustomerGenjinInfo.c(this.a).setVisibility(0);
            java.util.Collections.sort(p21.getData(), new com.yunke.helper.ui.WxCustomerGenjinInfo$TimeAxisComparator(0));
            java.util.Calendar v3_2 = java.util.Calendar.getInstance();
            int v4_0 = 1;
            int v5 = v3_2.get(1);
            int v6_14 = 2;
            int v7_4 = v3_2.get(2);
            int v9 = v3_2.get(5);
            Exception v0_6 = p21.getData();
            java.util.ArrayList v10_1 = new java.util.ArrayList();
            java.util.Iterator v11 = v0_6.iterator();
            int v12 = 0;
            int v13 = 0;
            while (v11.hasNext()) {
                Exception v0_14 = ((com.yunke.common.net.entity.TimeLineEntity) v11.next());
                try {
                    try {
                        int v6_0;
                        int v17_1;
                        int v18_0;
                        v3_2.setTime(new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(v0_14.getCreatedTime()));
                        try {
                            if ((v3_2.get(v4_0) != v5) || ((v3_2.get(v6_14) != v7_4) || (v3_2.get(5) != v9))) {
                                int v8_24 = v3_2.get(v4_0);
                                int v16 = v4_0;
                                v4_0 = " ";
                                v17_1 = v7_4;
                                v7_4 = "%2d";
                                if (v8_24 != v2_1) {
                                    v6_0 = 1;
                                    if ((v3_2.get(v6_0) == v2_1) || (v3_2.get(v6_0) == v5)) {
                                        v18_0 = v2_1;
                                        v4_0 = 2;
                                        v2_1 = v18_0;
                                        v10_1.add(v0_14);
                                        v6_14 = v4_0;
                                        v4_0 = v6_0;
                                        v7_4 = v17_1;
                                    } else {
                                        int v18_1 = v2_1;
                                        v2_1 = "%s年";
                                        v6_0 = new Object[] {Integer.valueOf(v3_2.get(v6_0))});
                                        v10_1.add(new com.yunke.common.net.entity.TimeLineEntity().year(String.format("%s年", v6_0)));
                                        v2_1 = new com.yunke.common.net.entity.TimeLineEntity();
                                        v2_1 = v2_1.day(String.format("%2d", new Object[] {Integer.valueOf(v3_2.get(5))})).replace(" ", "0"));
                                        v6_0 = 2;
                                        v6_0 = 1;
                                        v10_1.add(v2_1.month(String.format("%s月", new Object[] {Integer.valueOf((v3_2.get(2) + 1))}))));
                                        v2_1 = v3_2.get(1);
                                        v4_0 = 2;
                                        v12 = v3_2.get(2);
                                        v13 = v3_2.get(5);
                                    }
                                } else {
                                    try {
                                        if ((v3_2.get(v6_14) == v12) && (v3_2.get(5) == v13)) {
                                            v6_0 = v16;
                                        } else {
                                            v10_1.add(new com.yunke.common.net.entity.TimeLineEntity().day(String.format("%2d", new Object[] {Integer.valueOf(v3_2.get(5))})).replace(" ", "0")).month(String.format("%s月", new Object[] {Integer.valueOf((v3_2.get(2) + 1))}))));
                                            v2_1 = v3_2.get(v16);
                                            v12 = v3_2.get(2);
                                            v13 = v3_2.get(5);
                                            v4_0 = 2;
                                            v6_0 = 1;
                                        }
                                    } catch (Exception v0_0) {
                                        v4_0 = 2;
                                        v6_0 = 1;
                                        android.util.Log.getStackTraceString(v0_0);
                                    } catch (Exception v0_0) {
                                        v6_0 = v16;
                                    }
                                }
                                v4_0 = 2;
                            } else {
                                if (v3_2.get(v6_14) == v12) {
                                    v6_0 = v4_0;
                                    v4_0 = v6_14;
                                    v18_0 = v2_1;
                                    v17_1 = v7_4;
                                } else {
                                    if (v3_2.get(5) == v13) {
                                        v6_0 = v4_0;
                                        v4_0 = v6_14;
                                        v18_0 = v2_1;
                                        v17_1 = v7_4;
                                    } else {
                                        v10_1.add(new com.yunke.common.net.entity.TimeLineEntity().day("今天"));
                                        v6_0 = v4_0;
                                        v4_0 = v6_14;
                                        v2_1 = v5;
                                        v12 = v7_4;
                                        v17_1 = v12;
                                        v13 = v9;
                                    }
                                }
                            }
                        } catch (Exception v0_0) {
                            v6_0 = v4_0;
                            v4_0 = v6_14;
                            v17_1 = v7_4;
                        }
                    } catch (Exception v0_0) {
                        v6_0 = v4_0;
                        v4_0 = v6_14;
                    }
                } catch (Exception v0_0) {
                    v6_0 = v4_0;
                    v4_0 = v6_14;
                    v17_1 = v7_4;
                }
            }
            com.yunke.helper.ui.WxCustomerGenjinInfo.d(this.a).f(v10_1);
            com.yunke.helper.ui.WxCustomerGenjinInfo.d(this.a).notifyDataSetChanged();
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataListEntity) p1));
        return;
    }
}
