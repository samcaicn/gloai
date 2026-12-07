package com.yunke.rpa.business.scripts.mt;
public final class c extends java.lang.Thread {
    public volatile boolean a;

    public c()
    {
        return;
    }

    public final void run()
    {
        super.run();
        java.util.List v1_0 = this.a;
        int v2_2 = new StringBuilder();
        v2_2.append("checkPopup---------run ");
        v2_2.append(v1_0);
        java.util.Iterator v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        timber.log.Timber$a v6 = "忽略";
        com.yunke.rpa.util.By v8 = "使用时允许";
        java.util.List v0_2 = kotlin.collections.o.o(new String[] {"一键开启", "我知道了"}));
        java.util.List v1_3 = kotlin.collections.o.o(new String[] {"一键开启", "立即升级", "体验新鲜"}));
        while (!this.a) {
            java.util.Iterator v3_3 = v0_2.iterator();
            while (v3_3.hasNext()) {
                String v4_8 = ((String) v3_3.next());
                timber.log.Timber$a v9_3 = com.yunke.rpa.business.scripts.mt.d.a(v4_8);
                if (v9_3 != null) {
                    v9_3.click();
                    Object[] v10_6 = new StringBuilder();
                    v10_6.append("checkPopup---------关闭弹窗");
                    v10_6.append(v4_8);
                    Object[] v10_7 = new Object[0];
                    timber.log.Timber.a.a(v10_6.toString(), v10_7);
                    com.yunke.rpa.util.By.a.v(50);
                }
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("checkPopup---------查询弹窗");
                v7_1.append(v4_8);
                Object[] v5_1 = new Object[0];
                timber.log.Timber.a.a(v7_1.toString(), v5_1);
            }
            java.util.Iterator v3_4 = v1_3.iterator();
            while (v3_4.hasNext()) {
                String v4_5 = ((String) v3_4.next());
                timber.log.Timber$a v9_0 = com.yunke.rpa.business.scripts.mt.d.a(v4_5);
                if (v9_0 != null) {
                    Object[] v10_1 = com.yunke.rpa.util.By.a;
                    v10_1.b();
                    Object[] v12_1 = new StringBuilder();
                    v12_1.append("checkPopup---------关闭弹窗");
                    v12_1.append(v9_0);
                    Object[] v12_2 = new Object[0];
                    timber.log.Timber.a.a(v12_1.toString(), v12_2);
                    v10_1.v(50);
                }
                Object[] v10_3 = new StringBuilder();
                v10_3.append("checkPopup---------查询弹窗");
                v10_3.append(v4_5);
                Object[] v10_4 = new Object[0];
                timber.log.Timber.a.a(v10_3.toString(), v10_4);
            }
        }
        return;
    }
}
