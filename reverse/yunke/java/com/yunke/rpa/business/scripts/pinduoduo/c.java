package com.yunke.rpa.business.scripts.pinduoduo;
public final class c extends java.lang.Thread {
    public volatile boolean a;

    public c()
    {
        return;
    }

    public final void run()
    {
        super.run();
        java.util.List v1_1 = this.a;
        int v2_2 = new StringBuilder();
        v2_2.append("checkPopup---------run ");
        v2_2.append(v1_1);
        java.util.Iterator v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        java.util.List v0_3 = kotlin.collections.o.o(new String[] {"同意", "允许", "全部照片和视频", "使用时允许", "确认"}));
        java.util.List v1_4 = kotlin.collections.o.o(new String[] {"领取今日现金"}));
        while (!this.a) {
            java.util.Iterator v3_3 = v0_3.iterator();
            while (v3_3.hasNext()) {
                String v4_7 = ((String) v3_3.next());
                timber.log.Timber$a v9_3 = com.yunke.rpa.business.scripts.pinduoduo.d.a(v4_7);
                if (v9_3 != null) {
                    v9_3.click();
                    Object[] v10_5 = new StringBuilder();
                    v10_5.append("checkPopup---------关闭弹窗");
                    v10_5.append(v4_7);
                    Object[] v10_6 = new Object[0];
                    timber.log.Timber.a.a(v10_5.toString(), v10_6);
                    com.yunke.rpa.util.By.a.v(50);
                }
                StringBuilder v7_1 = new StringBuilder();
                v7_1.append("checkPopup---------查询弹窗");
                v7_1.append(v4_7);
                Object[] v5_2 = new Object[0];
                timber.log.Timber.a.a(v7_1.toString(), v5_2);
            }
            java.util.Iterator v3_4 = v1_4.iterator();
            while (v3_4.hasNext()) {
                String v4_4 = ((String) v3_4.next());
                timber.log.Timber$a v9_0 = com.yunke.rpa.business.scripts.pinduoduo.d.a(v4_4);
                if (v9_0 != null) {
                    Object[] v10_0 = com.yunke.rpa.util.By.a;
                    v10_0.b();
                    Object[] v12_1 = new StringBuilder();
                    v12_1.append("checkPopup---------关闭弹窗");
                    v12_1.append(v9_0);
                    Object[] v12_2 = new Object[0];
                    timber.log.Timber.a.a(v12_1.toString(), v12_2);
                    v10_0.v(50);
                }
                Object[] v10_2 = new StringBuilder();
                v10_2.append("checkPopup---------查询弹窗");
                v10_2.append(v4_4);
                Object[] v10_3 = new Object[0];
                timber.log.Timber.a.a(v10_2.toString(), v10_3);
            }
        }
        return;
    }
}
