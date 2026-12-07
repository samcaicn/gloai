package com.yunke.rpa.business.scripts.mt;
public final class d {

    static d()
    {
        return;
    }

    public d()
    {
        return;
    }

    public static final com.yunke.rpa.model.UiObject a(String p5)
    {
        try {
            int v1_0 = com.yunke.rpa.util.By.a;
            int v2_0 = v1_0.x(p5).s(100);
        } catch (Exception) {
            return 0;
        }
        if (v2_0 == 0) {
            v2_0 = v1_0.f(p5).s(100);
            if (v2_0 == 0) {
                com.yunke.rpa.model.UiObject v5_2 = v1_0.c("ImageView").i(p5).s(100);
                if ((v5_2 == null) || ((v5_2.bounds().left <= 100) || (v5_2.bounds().top <= 100))) {
                    return 0;
                } else {
                    return v5_2;
                }
            }
        }
        return v2_0;
    }

    public static void b()
    {
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("获取账号信息");
        timber.log.Timber$a v0_11 = com.yunke.rpa.util.By.a;
        Object[] v1_0 = com.yunke.rpa.business.scripts.douyin.l.a(v0_11, "android.widget.TextView", "主播ID", 2000);
        if (v1_0 != null) {
            Object[] v1_1 = v1_0.bounds();
            timber.log.Timber$a v0_5 = v0_11.c("android.widget.TextView").c((v1_1.left - 1), (v1_1.top + -230), ((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue(), v1_1.top).s(1000);
            if (v0_5 == null) {
                Object[] v1_3 = new Object[0];
                timber.log.Timber.a.a("获取不到昵称", v1_3);
                return;
            } else {
                com.yunke.api.live.model.LiveLoginInfo v3_4 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
                v3_4.setName(v0_5.text());
                Object[] v1_4 = v3_4.getName();
                String v4_5 = new StringBuilder();
                v4_5.append("用户昵称：");
                v4_5.append(v1_4);
                String v2_2 = new Object[0];
                timber.log.Timber.a.a(v4_5.toString(), v2_2);
                timber.log.Timber$a v0_14 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                Object[] v1_7 = com.yunke.api.live.model.LivePlatform.MT.getValue();
                String v2_4 = new StringBuilder();
                v2_4.append("home_platform_login_info");
                v2_4.append(v1_7);
                v0_14.putString(v2_4.toString(), com.yunke.base.utils.JsonUtils.a.d(v3_4));
                return;
            }
        } else {
            Object[] v1_10 = new Object[0];
            timber.log.Timber.a.a("获取不到主播ID", v1_10);
            return;
        }
    }

    public static boolean c(String p9)
    {
        kotlin.l v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "title");
        ((com.yunke.rpa.windows.a1) com.yunke.rpa.windows.a1.a.getValue()).getClass();
        com.yunke.rpa.windows.a1.a("编辑标题");
        Object[] v0_8 = com.yunke.rpa.util.By.a;
        kotlin.l v1_1 = com.yunke.rpa.business.scripts.douyin.i.a(v0_8, "TextView", "编辑封面", 1500);
        kotlin.l v5 = 0;
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            kotlin.l v1_5;
            kotlin.l v1_3 = v1_1.parent();
            if (v1_3 == null) {
                v1_5 = 0;
            } else {
                kotlin.l v1_4 = v1_3.parent();
                if (v1_4 == null) {
                } else {
                    v1_5 = v1_4.parent();
                }
            }
            if ((v1_5 != null) && (v1_5.childCount() >= 2)) {
                kotlin.l v1_6 = v1_5.child(1);
                if (v1_6 != null) {
                    v1_6.click();
                }
                Object[] v7_1 = new Object[0];
                timber.log.Timber.a.a("点击编辑标题", v7_1);
                v0_8.v(1000);
                v1_2 = kotlin.l.a;
            } else {
                Object[] v0_7 = new Object[0];
                timber.log.Timber.a.a("未找到标题编辑按钮", v0_7);
                return 0;
            }
        }
        if (v1_2 != null) {
            kotlin.l v1_10 = v0_8.c("EditText").s(3000);
            if (v1_10 != null) {
                v1_10.setText(p9);
                Object[] v7_4 = new StringBuilder();
                v7_4.append("输入标题:");
                v7_4.append(p9);
                Object[] v7_5 = new Object[0];
                timber.log.Timber.a.a(v7_4.toString(), v7_5);
                v0_8.v(1000);
                v0_8.b();
                com.yunke.rpa.util.By.w(v0_8, 0, 1, 0);
                v5 = kotlin.l.a;
            }
            if (v5 != null) {
                return 1;
            } else {
                Object[] v0_5 = new Object[0];
                timber.log.Timber.a.a("未找到标题输入框", v0_5);
                return 0;
            }
        } else {
            Object[] v0_6 = new Object[0];
            timber.log.Timber.a.a("未找到编辑封面", v0_6);
            return 0;
        }
    }
}
