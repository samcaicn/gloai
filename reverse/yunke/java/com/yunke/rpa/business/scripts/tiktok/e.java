package com.yunke.rpa.business.scripts.tiktok;
public abstract class e {

    public static void a()
    {
        com.yunke.rpa.util.By v0 = com.yunke.rpa.util.By.a;
        timber.log.Timber$b v1_1 = v0.c("android.view.View").i("Close").h(1).s(200);
        if (v1_1 == null) {
            if (v0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").m("Products").s(500) != null) {
                Object[] v4_1 = new Object[0];
                timber.log.Timber.a.v("TK").a("点击返回 关闭商品弹框", v4_1);
                v0.b();
                v0.v(1000);
            }
            return;
        } else {
            v1_1.click();
            Object[] v4_2 = new Object[0];
            timber.log.Timber.a.v("TK").a("点击 关闭商品弹框", v4_2);
            v0.v(1000);
            return;
        }
    }

    public static boolean b(int p20, int p21)
    {
        Object[] v1_0 = com.yunke.rpa.util.By.a;
        String v3_0 = v1_0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i("Unpin").s(2000);
        if (v3_0 != null) {
            v1_0.d(v3_0.unwrap());
            long v8_6 = new Object[0];
            timber.log.Timber.a.v("TK").a("点击 【Unpin】", v8_6);
            v1_0.v(2000);
        }
        Object[] v1_10 = ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue();
        String v3_13 = ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue();
        Object[] v4_7 = 0;
        String v5_5 = 0;
        while (v5_5 < (p20 + 9)) {
            int v13_1 = com.yunke.rpa.util.By.a;
            v4_7 = v13_1.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i(String.valueOf(p20)).c(0, p21, 160, v3_13).s(100);
            if (v4_7 == null) {
                Object[] v9_4 = timber.log.Timber.a;
                Object[] v10_0 = v9_4.v("TK");
                int v15_2 = new StringBuilder();
                v15_2.append("还未找到第");
                v15_2.append(p20);
                v15_2.append(" 个商品");
                com.yunke.rpa.util.By v11_2 = new Object[0];
                v10_0.a(v15_2.toString(), v11_2);
                int v14_2 = (v1_10 / 2);
                long v8_13 = v13_1.u(v14_2, (v3_13 - 100), v14_2, (v3_13 + -1135), 300);
                v5_5 += 3;
                Object[] v9_5 = v9_4.v("TK");
                Object[] v10_2 = new StringBuilder();
                v10_2.append("scrollState:");
                v10_2.append(v8_13);
                Object[] v10_3 = new Object[0];
                v9_5.a(v10_2.toString(), v10_3);
                v13_1.v(200);
            } else {
                String v5_7 = timber.log.Timber.a.v("TK");
                int v13_3 = new StringBuilder();
                v13_3.append("找到第");
                v13_3.append(p20);
                v13_3.append(" 个商品");
                long v8_0 = new Object[0];
                v5_7.a(v13_3.toString(), v8_0);
                break;
            }
        }
        if (v4_7 != null) {
            com.yunke.rpa.util.By v11_0 = com.yunke.rpa.util.By.a;
            timber.log.Timber$b v0_5 = v11_0.c("com.lynx.tasm.behavior.ui.view.UIComponent").b(v4_7.bounds()).s(100);
            if (v0_5 != null) {
                timber.log.Timber$b v0_6;
                Object[] v4_1 = v0_5.bounds();
                if (v4_1.bottom <= v3_13) {
                    v0_6 = 0;
                } else {
                    v0_6 = Math.abs((v0_5.bounds().bottom - v3_13));
                    String v5_2 = timber.log.Timber.a.v("TK");
                    long v8_2 = new StringBuilder();
                    v8_2.append("goodsExplain goodsParenNode swipe=");
                    v8_2.append(v0_6);
                    Object[] v9_1 = new Object[0];
                    v5_2.k(v8_2.toString(), v9_1);
                    int v12 = (v1_10 / 2);
                    v11_0.u(v12, (v3_13 - 100), v12, ((v3_13 - v0_6) + -200), 300);
                    v11_0.v(200);
                }
                timber.log.Timber$b v0_11 = v11_0.c("com.lynx.tasm.behavior.ui.LynxFlattenUI").i("Pin").c(v4_1.left, (v4_1.top - v0_6), v4_1.right, (v4_1.bottom + v0_6)).s(200);
                if (v0_11 == null) {
                    Object[] v1_3 = new Object[0];
                    timber.log.Timber.a.v("TK").r("未找到 【Pin】", v1_3);
                } else {
                    Object[] v1_4 = timber.log.Timber.a;
                    String v2_3 = v1_4.v("TK");
                    String v3_6 = v0_11.indexInParent();
                    Object[] v4_5 = new StringBuilder();
                    v4_5.append("indexInParent:");
                    v4_5.append(v3_6);
                    Object[] v4_6 = new Object[0];
                    v2_3.a(v4_5.toString(), v4_6);
                    String v2_4 = new Object[0];
                    v1_4.v("TK").a("点击 【Pin】", v2_4);
                    v11_0.d(v0_11.unwrap());
                    v11_0.v(1500);
                    return 1;
                }
            } else {
                Object[] v1_6 = new Object[0];
                timber.log.Timber.a.v("TK").r("未找到 UIView", v1_6);
                return 0;
            }
        }
        return 0;
    }
}
