package com.yunke.rpa.business.scripts.shopee;
public abstract class c {

    public static void a()
    {
        String v2_3;
        timber.log.Timber$a v0_0 = com.yunke.rpa.util.By.a;
        String v2_2 = v0_0.c("TextView").I(kotlin.collections.o.m(new String[] {"Edit Cover", "Add Cover"}))).s(1500);
        if (v2_2 == null) {
            v2_3 = 0;
        } else {
            String v8_0 = v2_2.getText();
            timber.log.Timber$a v9_1 = new StringBuilder();
            v9_1.append("点击 ");
            v9_1.append(v8_0);
            timber.log.Timber$a v9_2 = new Object[0];
            timber.log.Timber.a.a(v9_1.toString(), v9_2);
            v2_2.clicks();
            v0_0.v(1500);
            v2_3 = kotlin.l.a;
        }
        if (v2_3 != null) {
            String v2_7 = v0_0.y("All photos and videos").s(1500);
            if (v2_7 == null) {
                String v2_10 = v0_0.y("All all").s(1500);
                if (v2_10 != null) {
                    Object[] v10_0 = v2_10.getText();
                    StringBuilder v11_1 = new StringBuilder();
                    v11_1.append("点击 ");
                    v11_1.append(v10_0);
                    Object[] v10_1 = new Object[0];
                    timber.log.Timber.a.a(v11_1.toString(), v10_1);
                    v2_10.clicks();
                    v0_0.v(1000);
                }
            } else {
                Object[] v10_2 = v2_7.getText();
                StringBuilder v11_3 = new StringBuilder();
                v11_3.append("点击 ");
                v11_3.append(v10_2);
                Object[] v10_3 = new Object[0];
                timber.log.Timber.a.a(v11_3.toString(), v10_3);
                v2_7.clicks();
                v0_0.v(1000);
            }
            String v2_13 = v0_0.c("androidx.recyclerview.widget.RecyclerView").s(2000);
            if (v2_13 == null) {
                long v1_3 = new Object[0];
                timber.log.Timber.a.r("未找到 相册", v1_3);
                return;
            } else {
                if (v2_13.childCount() != 0) {
                    String v2_15 = v2_13.child(0);
                    if (v2_15 != null) {
                        v2_15.clicks();
                        v0_0.v(1500);
                        long v1_6 = v0_0.c("TextView").F("Save").s(2000);
                        if (v1_6 != 0) {
                            v1_6.clicks();
                            v0_0.v(3000);
                            return;
                        }
                    }
                    v0_0.b();
                    long v1_1 = new Object[0];
                    timber.log.Timber.a.r("图片选择错误", v1_1);
                    return;
                }
            }
        }
        return;
    }

    public static void b(android.view.accessibility.AccessibilityNodeInfo p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "node");
        int v2 = 0;
        if (p9.getChildCount() > 0) {
            java.util.ArrayList v0_8 = new java.util.ArrayList();
            kotlin.collections.ArrayDeque v3_1 = (p9.getChildCount() - 1);
            while ((-1 < v3_1) && (v0_8.size() < 10)) {
                String v4_11 = p9.getChild(v3_1);
                if (v4_11 != null) {
                    int v5_4 = v4_11.getViewIdResourceName();
                    CharSequence v6 = 0;
                    if ((v5_4 == 0) || (kotlin.text.t.t(v5_4, ":id/ll_danmaku_msg", 0, 2, 0))) {
                        String v4_1;
                        if (v4_11.getChildCount() <= 0) {
                            String v4_12 = v4_11.getText();
                            if (v4_12 != null) {
                                v4_1 = v4_12.toString();
                                v6 = v4_1;
                            }
                        } else {
                            String v4_13 = v4_11.getChild(0);
                            if (v4_13 != null) {
                                if (v4_13.getChildCount() <= 0) {
                                    String v4_14 = v4_13.getText();
                                    if (v4_14 != null) {
                                        v4_1 = v4_14.toString();
                                    }
                                } else {
                                    String v4_15 = v4_13.getChild(0);
                                    if (v4_15 != null) {
                                        String v4_0 = v4_15.getText();
                                        if (v4_0 != null) {
                                            v4_1 = v4_0.toString();
                                        }
                                    }
                                }
                            } else {
                            }
                        }
                        if ((v6 != null) && ((v6.length() != 0) && (kotlin.text.StringsKt__StringsKt.T0(v6).toString().length() != 0))) {
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v6);
                            v0_8.add(v6);
                        }
                    }
                }
                v3_1--;
            }
            int v9_3 = kotlin.collections.CollectionsKt___CollectionsKt.u0(v0_8);
            if (!v9_3.isEmpty()) {
                java.util.ArrayList v0_4 = new java.util.ArrayList();
                int v9_4 = v9_3.iterator();
                while (v9_4.hasNext()) {
                    String v1_5 = v9_4.next();
                    if (!com.yunke.rpa.business.scripts.shopee.f.j.contains(((String) v1_5))) {
                        v0_4.add(v1_5);
                    }
                }
                if (!v0_4.isEmpty()) {
                    int v9_6 = v0_4.size();
                    while (v2 < v9_6) {
                        String v1_2 = v0_4.get(v2);
                        v2++;
                        String v1_4 = ((String) v1_2);
                        kotlin.collections.ArrayDeque v3_2 = com.yunke.rpa.business.scripts.shopee.f.j;
                        if (v3_2.size() >= 50) {
                            v3_2.removeFirst();
                        }
                        v3_2.addLast(v1_4);
                        com.yunke.rpa.business.scripts.shopee.c.c(v1_4);
                    }
                }
                return;
            } else {
                java.util.ArrayList v0_6 = new Object[0];
                timber.log.Timber.a.v("shopee").p("未提取到有效评论", v0_6);
                return;
            }
        } else {
            java.util.ArrayList v0_1 = new Object[0];
            timber.log.Timber.a.v("shopee").p("评论节点为空，跳过处理", v0_1);
            return;
        }
    }

    public static void c(String p3)
    {
        com.yunke.rpa.business.interaction.dataengine.d v0_5 = timber.log.Timber.a.v("shopee");
        String v1_4 = new StringBuilder();
        v1_4.append("收到新评论：");
        v1_4.append(p3);
        Object[] v2_1 = new Object[0];
        v0_5.k(v1_4.toString(), v2_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.shopee.e.b, p3)) {
            com.yunke.rpa.business.scripts.shopee.e.b = p3;
            com.yunke.rpa.business.interaction.dataengine.d v0_4 = com.yunke.rpa.business.scripts.shopee.e.a;
            if (v0_4 != null) {
                com.android.lib.base.utils.g v3_1 = com.android.lib.base.utils.g.c(p3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "of(...)");
                v0_4.c(v3_1);
            }
        }
        return;
    }

    public static void d()
    {
        String v0_4 = com.yunke.rpa.util.By.a.c("TextView").y("labelUserName").s(1500);
        if (v0_4 != null) {
            String v0_1 = v0_4.text();
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v("Shopee");
            String v2_2 = new StringBuilder();
            v2_2.append("昵称：");
            v2_2.append(v0_1);
            Object[] v3_2 = new Object[0];
            v1_2.a(v2_2.toString(), v3_2);
            com.yunke.rpa.business.scripts.shopee.c.e(v0_1);
        }
        return;
    }

    public static void e(String p11)
    {
        try {
            timber.log.Timber$a v0_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setName(p11);
            Exception v11_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            Object[] v1_1 = com.yunke.api.live.model.LivePlatform.SHOPEE.getValue();
            String v2_1 = new StringBuilder();
            v2_1.append("home_platform_login_info");
            v2_1.append(v1_1);
            v11_4.putString(v2_1.toString(), com.yunke.base.utils.JsonUtils.a.d(v0_1));
            return;
        } catch (timber.log.Timber$a v0_3) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.f(v0_3, "保存用户信息失败", v1_5);
            return;
        }
    }
}
