package com.yunke.rpa.business.scripts.xhs;
public final class e extends java.lang.Thread {
    public volatile boolean a;

    public e()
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
        com.yunke.rpa.util.By v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        int v6 = "全部照片和视频";
        java.util.List v0_2 = kotlin.collections.o.o(new String[] {"同意", "确认"}));
        while (!this.a) {
            java.util.Iterator v1_2 = v0_2.iterator();
            while (v1_2.hasNext()) {
                com.yunke.rpa.util.By v3_3 = ((String) v1_2.next());
                try {
                    int v6_0 = com.yunke.rpa.util.By.a;
                    Object[] v7_1 = v6_0.x(v3_3).s(100);
                } catch (Exception) {
                    v7_1 = 0;
                    if (v7_1 != null) {
                        v7_1.click();
                        Object[] v7_5 = new StringBuilder();
                        v7_5.append("checkPopup---------关闭弹窗");
                        v7_5.append(v3_3);
                        Object[] v7_6 = new Object[0];
                        timber.log.Timber.a.a(v7_5.toString(), v7_6);
                        com.yunke.rpa.util.By.a.v(100);
                    }
                }
                if (v7_1 != null) {
                } else {
                    v7_1 = v6_0.f(v3_3).s(100);
                    if (v7_1 != null) {
                    } else {
                        v7_1 = v6_0.c("ImageView").i(v3_3).s(100);
                        if ((v7_1 == null) || ((v7_1.bounds().left <= 100) || (v7_1.bounds().top <= 100))) {
                        }
                    }
                }
            }
        }
        return;
    }
}
