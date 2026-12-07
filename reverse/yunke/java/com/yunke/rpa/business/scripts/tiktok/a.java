package com.yunke.rpa.business.scripts.tiktok;
public final class a extends java.lang.Thread {
    public final String a;
    public volatile boolean b;

    public a(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "targetPackage");
        this.a = p2;
        return;
    }

    public final void run()
    {
        super.run();
        com.yunke.rpa.util.By v1_0 = this.b;
        int v2_2 = new StringBuilder();
        v2_2.append("checkPopup---------run ");
        v2_2.append(v1_0);
        String v3_0 = new Object[0];
        timber.log.Timber.a.a(v2_2.toString(), v3_0);
        String v6 = "Don\'t allow";
        java.util.List v0_2 = kotlin.collections.o.o(new String[] {"Agree", "Allow"}));
        while ((!this.b) && ((!this.isInterrupted()) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()))) {
            com.yunke.rpa.util.By v1_6 = v0_2.iterator();
            while (v1_6.hasNext()) {
                String v3_5 = ((String) v1_6.next());
                com.yunke.rpa.model.UiObject v4_3 = 0;
                try {
                    com.yunke.rpa.model.UiObject v7_1 = com.yunke.rpa.util.By.a;
                    int v8_5 = v7_1.s(this.a).F(v3_5).s(100);
                } catch (Exception) {
                    if (v4_3 != null) {
                        v4_3.click();
                        com.yunke.rpa.model.UiObject v7_7 = new StringBuilder();
                        v7_7.append("checkPopup---------关闭弹窗");
                        v7_7.append(v3_5);
                        int v8_1 = new Object[0];
                        timber.log.Timber.a.a(v7_7.toString(), v8_1);
                        com.yunke.rpa.util.By.a.v(100);
                    }
                    Object[] v5_1 = new StringBuilder();
                    v5_1.append("checkPopup---------查询弹窗");
                    v5_1.append(v3_5);
                    Object[] v5_2 = new Object[0];
                    timber.log.Timber.a.p(v5_1.toString(), v5_2);
                }
                if (v8_5 == 0) {
                    v8_5 = v7_1.s(this.a).i(v3_5).s(100);
                    if ((v8_5 == 0) || (v8_5.bounds().top <= 500)) {
                        v8_5 = 0;
                    } else {
                    }
                    if (v8_5 == 0) {
                        com.yunke.rpa.model.UiObject v7_5 = v7_1.s(this.a).g("ImageView").i(v3_5).s(100);
                        if ((v7_5 == null) || (v7_5.bounds().top <= 500)) {
                        } else {
                            v4_3 = v7_5;
                        }
                    }
                } else {
                    if (v8_5.bounds().top <= 500) {
                        v8_5 = 0;
                    } else {
                    }
                    if (v8_5 == 0) {
                    }
                }
                v4_3 = v8_5;
            }
            com.yunke.rpa.util.By.a.v(300);
        }
        return;
    }
}
