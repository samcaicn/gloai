package com.yunke.rpa.business.scripts.shopee;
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
        com.yunke.rpa.util.By v3_8 = this.b;
        int v4_2 = new StringBuilder();
        v4_2.append("checkPopup---------run ");
        v4_2.append(v3_8);
        String v5_0 = new Object[0];
        v1_3.a(v4_2.toString(), v5_0);
        com.yunke.rpa.model.UiObject v8 = "取消";
        int v10 = "取消";
        int v12 = "使用时允许";
        String v14 = "拒绝";
        String v16 = "不感兴趣";
        String v18 = "暂不公开";
        String v20 = "允许";
        String v22 = "去开启";
        String v24 = "仅在使用该应用时允许";
        java.util.List v1_2 = kotlin.collections.o.o(new String[] {"不再提醒", "我已阅读并同意协议"}));
        while ((!this.b) && ((!this.isInterrupted()) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()))) {
            com.yunke.rpa.util.By v3_6 = v1_2.iterator();
            while (v3_6.hasNext()) {
                String v5_5 = ((String) v3_6.next());
                if (!this.b) {
                    try {
                        com.yunke.rpa.model.UiObject v8_9 = com.yunke.rpa.util.By.a.s(this.a).g("android.widget.ImageView").A("close-icon").s(100);
                    } catch (Exception) {
                        com.yunke.rpa.model.UiObject v8_0 = 0;
                        try {
                            com.yunke.rpa.model.UiObject v9_13 = com.yunke.rpa.util.By.a;
                            int v10_1 = v9_13.s(this.a).F(v5_5).s(100);
                        } catch (Exception) {
                            if (v8_0 != null) {
                                v8_0.click();
                                com.yunke.rpa.model.UiObject v8_2 = timber.log.Timber.a.v("DYCheckPopupThread");
                                com.yunke.rpa.model.UiObject v9_5 = new StringBuilder();
                                v9_5.append("checkPopup---------关闭弹窗");
                                v9_5.append(v5_5);
                                int v10_10 = new Object[0];
                                v8_2.a(v9_5.toString(), v10_10);
                                com.yunke.rpa.util.By.a.v(100);
                            }
                            timber.log.Timber$b v6_1 = timber.log.Timber.a.v("DYCheckPopupThread");
                            Object[] v7_1 = new StringBuilder();
                            v7_1.append("checkPopup---------查询弹窗");
                            v7_1.append(v5_5);
                            Object[] v7_2 = new Object[0];
                            v6_1.p(v7_1.toString(), v7_2);
                        }
                        if (v10_1 == 0) {
                            v10_1 = v9_13.s(this.a).i(v5_5).s(100);
                            if (v10_1 == 0) {
                                v10_1 = 0;
                            } else {
                                if (v10_1.bounds().top <= 200) {
                                } else {
                                }
                            }
                            if (v10_1 == 0) {
                                com.yunke.rpa.model.UiObject v9_3 = v9_13.s(this.a).g("ImageView").i(v5_5).s(100);
                                if (v9_3 == null) {
                                } else {
                                    if (v9_3.bounds().top <= 200) {
                                    } else {
                                        v8_0 = v9_3;
                                    }
                                }
                            }
                        } else {
                            if (v10_1.bounds().top <= 200) {
                                v10_1 = 0;
                            } else {
                            }
                            if (v10_1 == 0) {
                            }
                        }
                        v8_0 = v10_1;
                    }
                    if ((v8_9 == null) || (v8_9.bounds().top <= 300)) {
                    } else {
                        v8_9.click();
                        int v10_12 = new Object[0];
                        timber.log.Timber.a.v("DYCheckPopupThread").a("checkPopup---------close-icon", v10_12);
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
