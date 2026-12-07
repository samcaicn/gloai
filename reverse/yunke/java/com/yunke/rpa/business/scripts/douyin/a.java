package com.yunke.rpa.business.scripts.douyin;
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
        java.util.List v1_3 = timber.log.Timber.a.v("DYCheckPopupThread");
        java.util.List v3_4 = this.b;
        int v4_2 = new StringBuilder();
        v4_2.append("checkPopup---------run ");
        v4_2.append(v3_4);
        com.yunke.rpa.util.By v5_0 = new Object[0];
        v1_3.a(v4_2.toString(), v5_0);
        Object[] v8 = "取消";
        com.yunke.rpa.model.UiObject v10 = "取消";
        String v12 = "使用时允许";
        String v14 = "拒绝";
        String v16 = "不感兴趣";
        String v18 = "暂不公开";
        String v20 = "允许";
        String v22 = "去开启";
        String v24 = "仅在使用该应用时允许";
        java.util.List v1_2 = kotlin.collections.o.o(new String[] {"不再提醒", "我已阅读并同意协议"}));
        java.util.List v3_3 = kotlin.collections.o.o(new String[] {"打开看看", "看看TA的主页"}));
        while ((!this.b) && ((!this.isInterrupted()) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()))) {
            com.yunke.rpa.util.By v5_7 = v1_2.iterator();
            while (v5_7.hasNext()) {
                String v6_1 = ((String) v5_7.next());
                if (!this.b) {
                    com.yunke.rpa.model.UiObject v9_1 = 0;
                    try {
                        com.yunke.rpa.model.UiObject v10_0 = com.yunke.rpa.util.By.a;
                        int v11_4 = v10_0.s(this.a).F(v6_1).s(100);
                    } catch (Exception) {
                        if (v9_1 != null) {
                            v9_1.click();
                            com.yunke.rpa.model.UiObject v9_3 = timber.log.Timber.a.v("DYCheckPopupThread");
                            com.yunke.rpa.model.UiObject v10_6 = new StringBuilder();
                            v10_6.append("checkPopup---------关闭弹窗");
                            v10_6.append(v6_1);
                            int v11_13 = new Object[0];
                            v9_3.a(v10_6.toString(), v11_13);
                            com.yunke.rpa.util.By.a.v(100);
                        }
                        timber.log.Timber$b v7_1 = timber.log.Timber.a.v("DYCheckPopupThread");
                        Object[] v8_1 = new StringBuilder();
                        v8_1.append("checkPopup---------查询弹窗");
                        v8_1.append(v6_1);
                        Object[] v8_2 = new Object[0];
                        v7_1.p(v8_1.toString(), v8_2);
                    }
                    if (v11_4 == 0) {
                        v11_4 = v10_0.s(this.a).i(v6_1).s(100);
                        if ((v11_4 == 0) || (v11_4.bounds().top <= 200)) {
                            v11_4 = 0;
                        } else {
                        }
                        if (v11_4 == 0) {
                            com.yunke.rpa.model.UiObject v10_4 = v10_0.s(this.a).g("ImageView").i(v6_1).s(100);
                            if ((v10_4 == null) || (v10_4.bounds().top <= 200)) {
                            } else {
                                v9_1 = v10_4;
                            }
                        }
                    } else {
                        if (v11_4.bounds().top <= 200) {
                            v11_4 = 0;
                        } else {
                        }
                        if (v11_4 == 0) {
                        }
                    }
                    v9_1 = v11_4;
                }
                return;
            }
            com.yunke.rpa.util.By v5_8 = v3_3.iterator();
            while (v5_8.hasNext()) {
                if (!this.b) {
                    com.yunke.rpa.model.UiObject v9_7 = com.yunke.rpa.util.By.a;
                    String v6_10 = v9_7.s(this.a).F(((String) v5_8.next())).s(100);
                    if (v6_10 != null) {
                        v9_7.b();
                        com.yunke.rpa.model.UiObject v10_11 = timber.log.Timber.a.v("DYCheckPopupThread");
                        int v11_15 = new StringBuilder();
                        v11_15.append("checkPopup---------");
                        v11_15.append(v6_10);
                        int v11_0 = new Object[0];
                        v10_11.a(v11_15.toString(), v11_0);
                        v9_7.v(100);
                    }
                }
                return;
            }
            if (this.b) {
                break;
            }
            com.yunke.rpa.util.By.a.v(300);
        }
        return;
    }
}
