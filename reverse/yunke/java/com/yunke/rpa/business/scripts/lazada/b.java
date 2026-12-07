package com.yunke.rpa.business.scripts.lazada;
public abstract class b {

    public static java.util.List a()
    {
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v2_0 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("TextView").z("chat_item_"), 0, 1, 0);
        if (v2_0 != null) {
            java.util.Iterator v2_1 = v2_0.iterator();
            while (v2_1.hasNext()) {
                String v4_3 = ((com.yunke.rpa.model.UiObject) v2_1.next());
                if (v1_1.size() < 10) {
                    String v4_5;
                    if (v4_3.getChildCount() <= 0) {
                        String v4_4 = v4_3.getText();
                        if (v4_4 == null) {
                            v4_5 = 0;
                        } else {
                            v4_5 = v4_4.toString();
                        }
                    } else {
                        String v4_6 = v4_3.getChild(0);
                        if (v4_6 != null) {
                            if (v4_6.getChildCount() <= 0) {
                                String v4_7 = v4_6.getText();
                                if (v4_7 == null) {
                                } else {
                                    v4_5 = v4_7.toString();
                                }
                            } else {
                                String v4_8 = v4_6.getChild(0);
                                if (v4_8 == null) {
                                } else {
                                    String v4_9 = v4_8.getText();
                                    if (v4_9 == null) {
                                    } else {
                                        v4_5 = v4_9.toString();
                                    }
                                }
                            }
                        } else {
                        }
                    }
                    int v6_6 = timber.log.Timber.a.v("");
                    String v7_3 = new StringBuilder();
                    v7_3.append("提取到评论：");
                    v7_3.append(v4_5);
                    Object[] v8_2 = new Object[0];
                    v6_6.a(v7_3.toString(), v8_2);
                    if ((v4_5 != null) && ((v4_5.length() != 0) && (kotlin.text.StringsKt__StringsKt.T0(v4_5).toString().length() != 0))) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
                        v1_1.add(v4_5);
                    }
                }
            }
        }
        return kotlin.collections.CollectionsKt___CollectionsKt.u0(v1_1);
    }

    public static void b(String p3)
    {
        com.yunke.rpa.business.interaction.dataengine.r0 v0_5 = timber.log.Timber.a.v("");
        String v1_4 = new StringBuilder();
        v1_4.append("收到新评论：");
        v1_4.append(p3);
        Object[] v2_1 = new Object[0];
        v0_5.k(v1_4.toString(), v2_1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.business.scripts.lazada.d.b, p3)) {
            com.yunke.rpa.business.scripts.lazada.d.b = p3;
            com.yunke.rpa.business.interaction.dataengine.r0 v0_4 = com.yunke.rpa.business.scripts.lazada.d.a;
            if (v0_4 != null) {
                com.android.lib.base.utils.g v3_1 = com.android.lib.base.utils.g.c(p3);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "of(...)");
                v0_4.c(v3_1);
            }
        }
        return;
    }

    public static void c()
    {
        String v0_4 = com.yunke.rpa.util.By.a.c("TextView").A("id/tv_user_name").s(1500);
        if (v0_4 != null) {
            String v0_1 = v0_4.text();
            timber.log.Timber$b v1_2 = timber.log.Timber.a.v("");
            String v2_2 = new StringBuilder();
            v2_2.append("昵称：");
            v2_2.append(v0_1);
            Object[] v3_2 = new Object[0];
            v1_2.a(v2_2.toString(), v3_2);
            com.yunke.rpa.business.scripts.lazada.b.d(v0_1);
        }
        return;
    }

    public static void d(String p11)
    {
        try {
            timber.log.Timber$a v0_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setName(p11);
            Exception v11_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            Object[] v1_1 = com.yunke.api.live.model.LivePlatform.LAZADA.getValue();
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
