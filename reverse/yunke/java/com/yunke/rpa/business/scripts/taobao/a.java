package com.yunke.rpa.business.scripts.taobao;
public final class a extends java.lang.Thread {
    public volatile boolean a;

    public a()
    {
        return;
    }

    public final void run()
    {
        super.run();
        java.util.Iterator v2_1 = this.a;
        int v3_2 = new StringBuilder();
        v3_2.append("checkPopup---------run ");
        v3_2.append(v2_1);
        String v4_1 = new Object[0];
        timber.log.Timber.a.a(v3_2.toString(), v4_1);
        int v7 = "我已知晓";
        String v9 = "关闭";
        String v11 = "允许";
        String v13 = "暂不切换";
        String v15 = "不感兴趣";
        String v17 = "我已阅读并同意协议";
        java.util.List v1_2 = kotlin.collections.o.o(new String[] {"我知道了", "取消"}));
        while ((!this.a) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving())) {
            java.util.Iterator v2_6 = v1_2.iterator();
            while (v2_6.hasNext()) {
                String v4_4 = ((String) v2_6.next());
                try {
                    int v5_1 = com.yunke.rpa.util.By.a;
                    Object[] v6_2 = v5_1.x(v4_4).s(100);
                } catch (Exception) {
                    v6_2 = 0;
                    if (v6_2 != null) {
                        v6_2.click();
                        Object[] v6_6 = new StringBuilder();
                        v6_6.append("checkPopup---------关闭弹窗");
                        v6_6.append(v4_4);
                        int v7_3 = new Object[0];
                        timber.log.Timber.a.a(v6_6.toString(), v7_3);
                        com.yunke.rpa.util.By.a.v(50);
                    }
                    Object[] v6_10 = new StringBuilder();
                    v6_10.append("checkPopup---------查询弹窗");
                    v6_10.append(v4_4);
                    Object[] v6_0 = new Object[0];
                    timber.log.Timber.a.a(v6_10.toString(), v6_0);
                }
                if (v6_2 != null) {
                } else {
                    v6_2 = v5_1.f(v4_4).s(100);
                    if (v6_2 != null) {
                    } else {
                        v6_2 = v5_1.c("ImageView").i(v4_4).s(100);
                        if ((v6_2 == null) || ((v6_2.bounds().left <= 100) || (v6_2.bounds().top <= 100))) {
                        }
                    }
                }
            }
        }
        return;
    }
}
