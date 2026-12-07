package com.yunke.rpa.business.scripts.facebook;
public abstract class b {
    public static final kotlin.collections.ArrayDeque a;

    static b()
    {
        com.yunke.rpa.business.scripts.facebook.b.a = new kotlin.collections.ArrayDeque();
        return;
    }

    public static com.yunke.rpa.business.scripts.facebook.a a(androidx.core.view.accessibility.AccessibilityNodeInfoCompat p5)
    {
        if (p5.getChildCount() >= 2) {
            com.yunke.rpa.business.scripts.facebook.a v5_7 = p5.getChild(1);
            if (v5_7 != null) {
                if (v5_7.getChildCount() >= 2) {
                    String v4_2;
                    String v2_0 = v5_7.getChild(0);
                    if (v2_0 == null) {
                        if (v2_0 != null) {
                            String v2_1 = v2_0.getContentDescription();
                            if (v2_1 != null) {
                                v4_2 = v2_1.toString();
                                String v2_4;
                                com.yunke.rpa.business.scripts.facebook.a v5_1 = v5_7.getChild(1);
                                if (v5_1 == null) {
                                    if (v5_1 != null) {
                                        com.yunke.rpa.business.scripts.facebook.a v5_2 = v5_1.getContentDescription();
                                        if (v5_2 != null) {
                                            v2_4 = v5_2.toString();
                                            if (v2_4.length() != 0) {
                                                int v3_0;
                                                if (v4_2 == null) {
                                                    v3_0 = 0;
                                                } else {
                                                    v3_0 = kotlin.text.StringsKt__StringsKt.T0(v4_2).toString();
                                                }
                                                return new com.yunke.rpa.business.scripts.facebook.a(v3_0, kotlin.text.StringsKt__StringsKt.T0(v2_4).toString());
                                            } else {
                                                return 0;
                                            }
                                        }
                                    }
                                    return 0;
                                } else {
                                    String v2_3 = v5_1.getText();
                                    if (v2_3 == null) {
                                    } else {
                                        v2_4 = v2_3.toString();
                                        if (v2_4 == null) {
                                        }
                                    }
                                }
                            }
                        }
                        v4_2 = 0;
                    } else {
                        String v4_1 = v2_0.getText();
                        if (v4_1 == null) {
                        } else {
                            v4_2 = v4_1.toString();
                            if (v4_2 == null) {
                            }
                        }
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static void b()
    {
        String v2_0 = com.yunke.rpa.util.By.a.c("android.widget.ImageView").j("Exit the Live composer").s(1500);
        if (v2_0 != null) {
            String v2_1 = v2_0.parent();
            if (v2_1 != null) {
                if (v2_1.childCount() >= 2) {
                    String v2_3 = v2_1.child(1);
                    if (v2_3 != null) {
                        if (v2_3.childCount() >= 2) {
                            String v2_5 = v2_3.getChild(1).getText();
                            if (v2_5 != null) {
                                String v2_6 = v2_5.toString();
                                if (v2_6 != null) {
                                    timber.log.Timber$b v3_4 = timber.log.Timber.a.v("FacebookHelper");
                                    String v4_2 = new StringBuilder();
                                    v4_2.append("昵称：");
                                    v4_2.append(v2_6);
                                    Object[] v5_2 = new Object[0];
                                    v3_4.a(v4_2.toString(), v5_2);
                                    com.yunke.rpa.business.scripts.facebook.b.d(v2_6);
                                } else {
                                }
                            }
                        } else {
                        }
                    } else {
                    }
                } else {
                }
            } else {
            }
            return;
        } else {
            String v4_4 = new Object[0];
            timber.log.Timber.a.v("FacebookHelper").a("未找到昵称", v4_4);
            return;
        }
    }

    public static void c(com.yunke.rpa.business.scripts.facebook.a p3)
    {
        kotlin.collections.ArrayDeque v0_0 = com.yunke.rpa.business.scripts.facebook.b.a;
        if (v0_0.size() >= 50) {
            v0_0.removeFirst();
        }
        v0_0.addLast(p3.a());
        kotlin.collections.ArrayDeque v0_3 = p3.a;
        String v3_1 = p3.b;
        int v1_1 = new StringBuilder();
        v1_1.append(v0_3);
        v1_1.append(": ");
        v1_1.append(v3_1);
        String v3_2 = v1_1.toString();
        kotlin.collections.ArrayDeque v0_2 = com.yunke.rpa.business.scripts.facebook.e.j;
        if (v0_2.size() >= 50) {
            v0_2.removeFirst();
        }
        v0_2.addLast(v3_2);
        return;
    }

    public static void d(String p11)
    {
        try {
            timber.log.Timber$b v0_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setName(p11);
            Exception v11_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            Object[] v1_1 = com.yunke.api.live.model.LivePlatform.FACEBOOK.getValue();
            String v2_1 = new StringBuilder();
            v2_1.append("home_platform_login_info");
            v2_1.append(v1_1);
            v11_4.putString(v2_1.toString(), com.yunke.base.utils.JsonUtils.a.d(v0_1));
            return;
        } catch (timber.log.Timber$b v0_3) {
            Object[] v1_6 = new Object[0];
            timber.log.Timber.a.v("FacebookHelper").f(v0_3, "保存用户信息失败", v1_6);
            return;
        }
    }

    public static void e(com.yunke.rpa.business.scripts.facebook.a p5)
    {
        String v0_2 = timber.log.Timber.a.v("FacebookHelper");
        String v1_3 = p5.a;
        Object[] v2_2 = p5.b;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("收到新弹幕：昵称=");
        v3_1.append(v1_3);
        v3_1.append(", 内容=");
        v3_1.append(v2_2);
        Object[] v2_1 = new Object[0];
        v0_2.k(v3_1.toString(), v2_1);
        String v0_1 = p5.a;
        if (v0_1 == null) {
            v0_1 = "";
        }
        com.yunke.rpa.business.scripts.facebook.d.a(v0_1, p5.b);
        return;
    }
}
