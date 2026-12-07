package com.yunke.rpa.business.scripts.kuaishou;
public final class c extends java.lang.Thread {
    public volatile boolean a;

    public c()
    {
        return;
    }

    public final void run()
    {
        super.run();
        java.util.Iterator v1_0 = this.a;
        int v2_2 = new StringBuilder();
        v2_2.append("checkPopup---------run ");
        v2_2.append(v1_0);
        String v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        int v6 = "忽略";
        String v8 = "使用时允许";
        String v10 = "取消下载";
        java.util.List v0_2 = kotlin.collections.o.o(new String[] {"一键开启", "以后再说"}));
        while (!this.a) {
            java.util.Iterator v1_2 = v0_2.iterator();
            while (v1_2.hasNext()) {
                String v3_3 = ((String) v1_2.next());
                try {
                    int v4_1 = com.yunke.rpa.util.By.a;
                    Object[] v5_1 = v4_1.x(v3_3).s(100);
                } catch (Exception) {
                    v5_1 = 0;
                    if (v5_1 != null) {
                        v5_1.click();
                        Object[] v5_5 = new StringBuilder();
                        v5_5.append("checkPopup---------关闭弹窗");
                        v5_5.append(v3_3);
                        int v6_3 = new Object[0];
                        timber.log.Timber.a.a(v5_5.toString(), v6_3);
                        com.yunke.rpa.util.By.a.v(50);
                    }
                    Object[] v5_9 = new StringBuilder();
                    v5_9.append("checkPopup---------查询弹窗");
                    v5_9.append(v3_3);
                    Object[] v5_10 = new Object[0];
                    timber.log.Timber.a.a(v5_9.toString(), v5_10);
                }
                if (v5_1 != null) {
                } else {
                    v5_1 = v4_1.f(v3_3).s(100);
                    if (v5_1 != null) {
                    } else {
                        v5_1 = v4_1.c("ImageView").i(v3_3).s(100);
                        if ((v5_1 == null) || ((v5_1.bounds().left <= 100) || (v5_1.bounds().top <= 100))) {
                        }
                    }
                }
            }
        }
        return;
    }
}
