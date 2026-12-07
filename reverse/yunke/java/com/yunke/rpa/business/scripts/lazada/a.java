package com.yunke.rpa.business.scripts.lazada;
public final class a extends java.lang.Thread {
    public final String a;
    public volatile boolean b;

    public a()
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("com.lazada.android", "targetPackage");
        this.a = "com.lazada.android";
        return;
    }

    public final void run()
    {
        super.run();
        java.util.List v0_4 = timber.log.Timber.a.v("DYCheckPopupThread");
        com.yunke.rpa.util.By v2_9 = this.b;
        int v3_2 = new StringBuilder();
        v3_2.append("checkPopup---------run ");
        v3_2.append(v2_9);
        String v4_0 = new Object[0];
        v0_4.a(v3_2.toString(), v4_0);
        java.util.List v0_3 = kotlin.collections.o.o(new String[] {"Skip"}));
        while ((!this.b) && ((!this.isInterrupted()) && (com.yunke.live.YKLiveService.Companion.getInstance().isLiving()))) {
            com.yunke.rpa.util.By v2_6 = v0_3.iterator();
            while (v2_6.hasNext()) {
                String v4_5 = ((String) v2_6.next());
                if (!this.b) {
                    try {
                        com.yunke.rpa.model.UiObject v7_9 = com.yunke.rpa.util.By.a.s(this.a).g("android.widget.ImageView").A("close-icon").s(100);
                    } catch (Exception) {
                        com.yunke.rpa.model.UiObject v7_0 = 0;
                        try {
                            com.yunke.rpa.model.UiObject v8_13 = com.yunke.rpa.util.By.a;
                            int v9_0 = v8_13.s(this.a).F(v4_5).s(100);
                        } catch (Exception) {
                            if (v7_0 != null) {
                                v7_0.click();
                                com.yunke.rpa.model.UiObject v7_2 = timber.log.Timber.a.v("DYCheckPopupThread");
                                com.yunke.rpa.model.UiObject v8_5 = new StringBuilder();
                                v8_5.append("checkPopup---------关闭弹窗");
                                v8_5.append(v4_5);
                                int v9_6 = new Object[0];
                                v7_2.a(v8_5.toString(), v9_6);
                                com.yunke.rpa.util.By.a.v(100);
                            }
                            timber.log.Timber$b v5_1 = timber.log.Timber.a.v("DYCheckPopupThread");
                            Object[] v6_1 = new StringBuilder();
                            v6_1.append("checkPopup---------查询弹窗");
                            v6_1.append(v4_5);
                            Object[] v6_2 = new Object[0];
                            v5_1.p(v6_1.toString(), v6_2);
                        }
                        if (v9_0 == 0) {
                            v9_0 = v8_13.s(this.a).i(v4_5).s(100);
                            if (v9_0 == 0) {
                                v9_0 = 0;
                            } else {
                                if (v9_0.bounds().top <= 200) {
                                } else {
                                }
                            }
                            if (v9_0 == 0) {
                                com.yunke.rpa.model.UiObject v8_3 = v8_13.s(this.a).g("ImageView").i(v4_5).s(100);
                                if (v8_3 == null) {
                                } else {
                                    if (v8_3.bounds().top <= 200) {
                                    } else {
                                        v7_0 = v8_3;
                                    }
                                }
                            }
                        } else {
                            if (v9_0.bounds().top <= 200) {
                                v9_0 = 0;
                            } else {
                            }
                            if (v9_0 == 0) {
                            }
                        }
                        v7_0 = v9_0;
                    }
                    if ((v7_9 == null) || (v7_9.bounds().top <= 300)) {
                    } else {
                        v7_9.click();
                        int v9_8 = new Object[0];
                        timber.log.Timber.a.v("DYCheckPopupThread").a("checkPopup---------close-icon", v9_8);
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
