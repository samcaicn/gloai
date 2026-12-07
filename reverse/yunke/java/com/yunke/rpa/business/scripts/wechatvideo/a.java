package com.yunke.rpa.business.scripts.wechatvideo;
public final class a extends java.lang.Thread {
    public volatile boolean a;

    public a()
    {
        return;
    }

    public static com.yunke.rpa.model.UiObjectByAuto a(String p5)
    {
        try {
            int v1_0 = com.yunke.rpa.util.ByAuto.a;
            int v2_5 = v1_0.i(p5).s(100);
        } catch (Exception) {
            return 0;
        }
        if (v2_5 != 0) {
            int v2_6 = v2_5.toAuto();
            if (v2_6 != 0) {
                return v2_6;
            } else {
            }
        }
        int v2_1 = v1_0.e(p5).s(100);
        if (v2_1 == 0) {
            com.yunke.rpa.model.UiObjectByAuto v5_2 = v1_0.b("ImageView").i(p5).s(100);
            if (v5_2 == null) {
                return 0;
            } else {
                com.yunke.rpa.model.UiObjectByAuto v5_3 = v5_2.toAuto();
                if ((v5_3 == null) || ((v5_3.bounds().left <= 100) || (v5_3.bounds().top <= 100))) {
                    return 0;
                } else {
                    return v5_3;
                }
            }
        } else {
            return v2_1.toAuto();
        }
    }

    public final void run()
    {
        super.run();
        java.util.List v1_2 = this.a;
        int v2_2 = new StringBuilder();
        v2_2.append("checkPopup---------run ");
        v2_2.append(v1_2);
        java.util.Iterator v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        java.util.List v0_3 = kotlin.collections.o.o(new String[] {"设置青少年模式", "在个人名片上展示视频号"}));
        java.util.List v1_4 = kotlin.collections.o.o(new String[] {"使用时允许", "允许", "不再提醒", "我知道了"}));
        while (!this.a) {
            java.util.Iterator v3_3 = v0_3.iterator();
            while (v3_3.hasNext()) {
                String v4_8 = ((String) v3_3.next());
                timber.log.Timber$a v10_5 = com.yunke.rpa.business.scripts.wechatvideo.a.a(v4_8);
                if (v10_5 != null) {
                    Object[] v11_6 = com.yunke.rpa.business.scripts.wechatvideo.a.a("我知道了");
                    if (v11_6 != null) {
                        v11_6.click();
                        Object[] v12_2 = new StringBuilder();
                        v12_2.append("checkPopup---------关闭弹窗");
                        v12_2.append(v10_5);
                        Object[] v13 = new Object[0];
                        timber.log.Timber.a.a(v12_2.toString(), v13);
                        com.yunke.rpa.util.ByAuto.a.h(50);
                    }
                    Object[] v11_10 = com.yunke.rpa.business.scripts.wechatvideo.a.a("展示");
                    if (v11_10 != null) {
                        v11_10.click();
                        Object[] v12_5 = new StringBuilder();
                        v12_5.append("checkPopup---------关闭弹窗");
                        v12_5.append(v10_5);
                        timber.log.Timber$a v10_0 = new Object[0];
                        timber.log.Timber.a.a(v12_5.toString(), v10_0);
                        com.yunke.rpa.util.ByAuto.a.h(50);
                    }
                }
                StringBuilder v8_1 = new StringBuilder();
                v8_1.append("checkPopup---------查询弹窗");
                v8_1.append(v4_8);
                Object[] v6_0 = new Object[0];
                timber.log.Timber.a.a(v8_1.toString(), v6_0);
            }
            java.util.Iterator v3_4 = v1_4.iterator();
            while (v3_4.hasNext()) {
                String v4_5 = ((String) v3_4.next());
                timber.log.Timber$a v10_1 = com.yunke.rpa.business.scripts.wechatvideo.a.a(v4_5);
                if (v10_1 != null) {
                    v10_1.click();
                    Object[] v11_1 = new StringBuilder();
                    v11_1.append("checkPopup---------关闭弹窗");
                    v11_1.append(v4_5);
                    Object[] v12_0 = new Object[0];
                    timber.log.Timber.a.a(v11_1.toString(), v12_0);
                    com.yunke.rpa.util.ByAuto.a.h(50);
                }
                Object[] v11_4 = new StringBuilder();
                v11_4.append("checkPopup---------查询弹窗");
                v11_4.append(v4_5);
                Object[] v11_5 = new Object[0];
                timber.log.Timber.a.a(v11_4.toString(), v11_5);
            }
        }
        return;
    }
}
