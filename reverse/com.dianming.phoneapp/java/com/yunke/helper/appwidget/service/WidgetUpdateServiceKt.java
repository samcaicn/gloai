package com.yunke.helper.appwidget.service;
public final class WidgetUpdateServiceKt {

    public static final Object loadWidgetData(android.content.Context p2, String p3, int[] p4, kotlin.coroutines.Continuation p5)
    {
        try {
            java.util.ArrayList v2_5 = com.yunke.common.utils.b0.h("KEY_WIDGET_MODEL_LIST", "");
        } catch (Exception) {
            return new java.util.ArrayList();
        }
        if (!android.text.TextUtils.isEmpty(v2_5)) {
            java.util.ArrayList v2_3 = new com.google.gson.Gson().fromJson(v2_5, new com.yunke.helper.appwidget.service.WidgetUpdateServiceKt$loadWidgetData$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "Gson().fromJson(jsonStr, type)");
            java.util.ArrayList v2_4 = ((java.util.Map) v2_3);
            if (!v2_4.isEmpty()) {
                int v5_3 = com.yunke.util.GsonUtils.a.d(v2_4);
                StringBuilder v0_1 = new StringBuilder();
                v0_1.append("--");
                v0_1.append(v5_3);
                com.yunke.util.j.a("widget-----all", v0_1.toString());
                String v4_5 = p3.hashCode();
                if (v4_5 == -1763849853) {
                    if (!p3.equals("GroupWidget")) {
                        return new java.util.ArrayList();
                    } else {
                        java.util.ArrayList v2_7 = ((java.util.List) v2_4.get(kotlin.coroutines.jvm.internal.Boxing.boxInt(1)));
                        if (v2_7 != null) {
                            if (!v2_7.isEmpty()) {
                                return v2_7;
                            } else {
                            }
                        }
                        return new java.util.ArrayList();
                    }
                } else {
                    if (v4_5 == 229860827) {
                        if (p3.equals("GroupWidgetThree")) {
                            java.util.ArrayList v2_11 = ((java.util.List) v2_4.get(kotlin.coroutines.jvm.internal.Boxing.boxInt(3)));
                            if (v2_11 != null) {
                                if (!v2_11.isEmpty()) {
                                    return v2_11;
                                } else {
                                }
                            }
                            return new java.util.ArrayList();
                        } else {
                            return new java.util.ArrayList();
                        }
                    } else {
                        if (v4_5 == 2073980361) {
                            if (p3.equals("GroupWidgetTwo")) {
                                java.util.ArrayList v2_15 = ((java.util.List) v2_4.get(kotlin.coroutines.jvm.internal.Boxing.boxInt(2)));
                                if (v2_15 != null) {
                                    if (!v2_15.isEmpty()) {
                                        return v2_15;
                                    } else {
                                    }
                                }
                                return new java.util.ArrayList();
                            } else {
                                return new java.util.ArrayList();
                            }
                        } else {
                            return new java.util.ArrayList();
                        }
                    }
                }
            } else {
                return new java.util.ArrayList();
            }
        } else {
            return new java.util.ArrayList();
        }
    }

    public static final java.util.Map paginateGroups(java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "sourceList");
        java.util.LinkedHashMap v0_2 = new java.util.LinkedHashMap();
        int v2_2 = new java.util.ArrayList();
        java.util.Iterator v1_2 = p20.iterator();
        while (v1_2.hasNext()) {
            int v3_2 = v1_2.next();
            if (((com.yunke.common.module.AppConfigItem) v3_2).isShow()) {
                v2_2.add(v3_2);
            }
        }
        java.util.Iterator v1_1 = v2_2.iterator();
        int v2_0 = 1;
        int v4_0 = 4;
        while (v1_1.hasNext()) {
            com.yunke.common.module.AppConfigItem v6_1 = ((com.yunke.common.module.AppConfigItem) v1_1.next());
            java.util.List v5_2 = v6_1.getWidgets();
            int v7_0 = v5_2.size();
            int v8_1 = ((v7_0 + 3) / 4);
            int v9_0 = 0;
            while (v9_0 < v8_1) {
                int v16 = Math.min(v4_0, (v8_1 - v9_0));
                int v17 = (v9_0 + v16);
                int v18 = v7_0;
                int v19 = v8_1;
                int v7_2 = com.yunke.common.module.AppConfigItem.copy$default(v6_1, 0, 0, 0, kotlin.collections.CollectionsKt.toMutableList(v5_2.subList((v9_0 * 4), Math.min((v17 * 4), v7_0))), 0, 0, 0, 119, 0);
                int v8_3 = Integer.valueOf(v2_0);
                int v9_6 = v0_2.get(v8_3);
                if (v9_6 == 0) {
                    v9_6 = new java.util.ArrayList();
                    v0_2.put(v8_3, v9_6);
                }
                ((java.util.List) v9_6).add(v7_2);
                v4_0 -= v16;
                if (v4_0 == 0) {
                    v2_0++;
                    v4_0 = 4;
                }
                v9_0 = v17;
                v7_0 = v18;
                v8_1 = v19;
            }
        }
        return v0_2;
    }
}
