package com.yunke.rpa.business.scripts.taobao;
public abstract class b {

    public static void a(String p11)
    {
        try {
            timber.log.Timber$a v0_1 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v0_1.setName(p11);
            Exception v11_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
            Object[] v1_1 = com.yunke.api.live.model.LivePlatform.TB.getValue();
            String v2_1 = new StringBuilder();
            v2_1.append("home_platform_login_info");
            v2_1.append(v1_1);
            v11_4.putString(v2_1.toString(), com.yunke.base.utils.JsonUtils.a.d(v0_1));
            return;
        } catch (timber.log.Timber$a v0_3) {
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.f(v0_3, "保存用户信息失败", v1_5);
            return;
        }
    }

    public static boolean b()
    {
        String v2_1;
        timber.log.Timber$b v0_0 = com.yunke.rpa.util.By.a;
        String v2_16 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "快速带货", 2000);
        kotlin.l v6 = 0;
        if (v2_16 == null) {
            v2_1 = 0;
        } else {
            long v9_1;
            long v9_0 = v2_16.parent();
            if (v9_0 == 0) {
                v9_1 = 0;
            } else {
                v9_1 = v9_0.childCount();
            }
            if (v9_1 <= 2) {
                Object[] v10_1 = new Object[0];
                timber.log.Timber.a.v("TB").a("点击 快速带货", v10_1);
                v2_16.clicks();
                v0_0.v(2000);
                v2_1 = kotlin.l.a;
            } else {
                return 1;
            }
        }
        if (v2_1 != null) {
            String v2_12 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "导入上场商品", 4000);
            if (v2_12 == null) {
                String v2_15;
                String v2_14 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "添加商品", 2000);
                if (v2_14 == null) {
                    v2_15 = 0;
                } else {
                    String v13_1 = new Object[0];
                    timber.log.Timber.a.v("TB").a("点击 添加商品", v13_1);
                    v2_14.clicks();
                    v0_0.v(4000);
                    v2_15 = kotlin.l.a;
                }
                if (v2_15 != null) {
                    String v2_19;
                    String v2_18 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "带货车", 2000);
                    if (v2_18 == null) {
                        v2_19 = 0;
                    } else {
                        Object[] v12_3 = new Object[0];
                        timber.log.Timber.a.v("TB").a("点击 带货车", v12_3);
                        v2_18.clicks();
                        v0_0.v(1000);
                        v2_19 = kotlin.l.a;
                    }
                    if (v2_19 != null) {
                        String v2_22;
                        String v2_21 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "全选", 2000);
                        if (v2_21 == null) {
                            v2_22 = 0;
                        } else {
                            Object[] v12_4 = new Object[0];
                            timber.log.Timber.a.v("TB").a("点击 全选", v12_4);
                            v2_21.clicks();
                            v0_0.v(2000);
                            v2_22 = kotlin.l.a;
                        }
                        if (v2_22 != null) {
                            timber.log.Timber$b v11_8;
                            timber.log.Timber$b v11_7 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "确认", 2000);
                            if (v11_7 == null) {
                                v11_8 = 0;
                            } else {
                                String v13_4 = new Object[0];
                                timber.log.Timber.a.v("TB").a("点击 确认", v13_4);
                                v11_7.clicks();
                                v0_0.v(2000);
                                v11_8 = kotlin.l.a;
                            }
                            if (v11_8 != null) {
                                String v2_0;
                                String v2_24 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "确认", 2000);
                                if (v2_24 == null) {
                                    v2_0 = 0;
                                } else {
                                    Object[] v12_0 = new Object[0];
                                    timber.log.Timber.a.v("TB").a("点击 确认2", v12_0);
                                    v2_24.clicks();
                                    v0_0.v(1000);
                                    v2_0 = kotlin.l.a;
                                }
                                if (v2_0 != null) {
                                    if (com.yunke.rpa.business.scripts.douyin.l.a(v0_0, "android.widget.TextView", "口袋宝贝", 2000) != null) {
                                        String v2_3 = new Object[0];
                                        timber.log.Timber.a.v("TB").a("退出 口袋宝贝", v2_3);
                                        v0_0.b();
                                        v0_0.v(1000);
                                        v6 = kotlin.l.a;
                                    }
                                    if (v6 != null) {
                                        return 1;
                                    } else {
                                        Object[] v1_4 = new Object[0];
                                        timber.log.Timber.a.v("TB").a("未找到 口袋宝贝", v1_4);
                                        return 0;
                                    }
                                } else {
                                    Object[] v1_5 = new Object[0];
                                    timber.log.Timber.a.v("TB").a("未找到 确认2", v1_5);
                                    return 0;
                                }
                            } else {
                                Object[] v1_6 = new Object[0];
                                timber.log.Timber.a.v("TB").a("未找到 确认", v1_6);
                                return 0;
                            }
                        } else {
                            Object[] v1_7 = new Object[0];
                            timber.log.Timber.a.v("TB").a("未找到 全选", v1_7);
                            return 0;
                        }
                    } else {
                        Object[] v1_8 = new Object[0];
                        timber.log.Timber.a.v("TB").a("未找到 带货车", v1_8);
                        return 0;
                    }
                } else {
                    String v2_9 = new Object[0];
                    timber.log.Timber.a.v("TB").a("未找到 快速带货", v2_9);
                    v0_0.b();
                    v0_0.v(2000);
                    return 1;
                }
            } else {
                v2_12.clicks();
                v0_0.v(2500);
                return 1;
            }
        } else {
            Object[] v1_12 = new Object[0];
            timber.log.Timber.a.v("TB").a("未找到 快速带货", v1_12);
            return 0;
        }
    }

    public static boolean c()
    {
        Object[] v1_3;
        int v0_0 = com.yunke.rpa.util.By.a;
        Object[] v1_35 = v0_0.o("com.taobao.live4anchor:id/iv_choose_photo").s(2000);
        if (v1_35 == null) {
            v1_3 = 0;
        } else {
            long v10_0 = new Object[0];
            timber.log.Timber.a.v("TB").a("点击 上传封面", v10_0);
            v1_35.clicks();
            v0_0.v(2500);
            v1_3 = kotlin.l.a;
        }
        if (v1_3 == null) {
            Object[] v1_27;
            Object[] v1_26 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "设置", 1500);
            if (v1_26 == null) {
                v1_27 = 0;
            } else {
                Object[] v13_0 = new Object[0];
                timber.log.Timber.a.v("TB").a("点击 设置", v13_0);
                v1_26.clicks();
                v0_0.v(2000);
                v1_27 = kotlin.l.a;
            }
            if (v1_27 != null) {
                Object[] v1_31;
                Object[] v1_30 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "更换封面", 1500);
                if (v1_30 == null) {
                    v1_31 = 0;
                } else {
                    Object[] v13_1 = new Object[0];
                    timber.log.Timber.a.v("TB").a("点击 更换封面", v13_1);
                    v1_30.clicks();
                    v0_0.v(2000);
                    v1_31 = kotlin.l.a;
                }
                if (v1_31 == null) {
                    Object[] v1_23 = new Object[0];
                    timber.log.Timber.a.v("TB").a("未找到 更换封面", v1_23);
                    return 0;
                }
            } else {
                Object[] v1_24 = new Object[0];
                timber.log.Timber.a.v("TB").a("未找到 设置", v1_24);
                return 0;
            }
        }
        Object[] v1_34;
        Object[] v1_33 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "上传封面", 1000);
        if (v1_33 == null) {
            v1_34 = 0;
        } else {
            Object[] v15 = new Object[0];
            timber.log.Timber.a.v("TB").a("点击 上传封面2", v15);
            v1_33.clicks();
            v0_0.v(2500);
            v1_34 = kotlin.l.a;
        }
        if (v1_34 != null) {
            Object[] v1_37 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.Button", "允许", 1000);
            if (v1_37 != null) {
                v1_37.clicks();
                v0_0.v(2500);
            }
            Object[] v1_38 = com.yunke.base.utils.DeviceBrandUtil.a;
            if (!v1_38.f()) {
                if (v1_38.h()) {
                    Object[] v1_42 = v0_0.o("com.motorola.cn.gallery:id/left_icon").s(1500);
                    if (v1_42 != null) {
                        Object[] v1_43 = v1_42.bounds();
                        v0_0.e(((float) v1_43.centerX()), (((float) v1_43.bottom) + ((float) 50)));
                        v0_0.v(2000);
                    } else {
                        Object[] v1_1 = new Object[0];
                        timber.log.Timber.a.v("TB").a("未找到 left_icon", v1_1);
                        return 0;
                    }
                }
            } else {
                Object[] v1_6;
                Object[] v1_5 = v0_0.A(",第 1 项,图片,").s(1000);
                if (v1_5 == null) {
                    v1_6 = 0;
                } else {
                    Object[] v5_0 = new Object[0];
                    timber.log.Timber.a.v("TB").a("点击 图片", v5_0);
                    v1_5.clicks();
                    v0_0.v(2000);
                    v1_6 = kotlin.l.a;
                }
                if (v1_6 != null) {
                    Object[] v1_10;
                    Object[] v1_9 = v0_0.c("android.widget.Button").i("选择").s(1000);
                    if (v1_9 == null) {
                        v1_10 = 0;
                    } else {
                        Object[] v5_1 = new Object[0];
                        timber.log.Timber.a.v("TB").a("点击 选择", v5_1);
                        v1_9.clicks();
                        v0_0.v(2000);
                        v1_10 = kotlin.l.a;
                    }
                    if (v1_10 == null) {
                        Object[] v1_20 = new Object[0];
                        timber.log.Timber.a.v("TB").a("未找到 选择", v1_20);
                        return 0;
                    }
                } else {
                    Object[] v1_21 = new Object[0];
                    timber.log.Timber.a.v("TB").a("未找到 图片", v1_21);
                    return 0;
                }
            }
            Object[] v1_14;
            Object[] v1_13 = v0_0.o("com.taobao.live4anchor:id/confirm").s(1500);
            if (v1_13 == null) {
                v1_14 = 0;
            } else {
                Object[] v5_2 = new Object[0];
                timber.log.Timber.a.v("TB").a("点击 confirm", v5_2);
                v1_13.clicks();
                v0_0.v(2000);
                v1_14 = kotlin.l.a;
            }
            if (v1_14 != null) {
                int v6_2;
                Object[] v1_16 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "android.widget.TextView", "完成", 1500);
                if (v1_16 == null) {
                    v6_2 = 0;
                } else {
                    Object[] v3 = new Object[0];
                    timber.log.Timber.a.v("TB").a("点击 完成", v3);
                    v1_16.clicks();
                    v0_0.v(4000);
                    v6_2 = kotlin.l.a;
                }
                if (v6_2 != 0) {
                    return 1;
                } else {
                    Object[] v1_18 = new Object[0];
                    timber.log.Timber.a.v("TB").a("未找到 完成", v1_18);
                    return 0;
                }
            } else {
                Object[] v1_19 = new Object[0];
                timber.log.Timber.a.v("TB").a("未找到 confirm", v1_19);
                return 0;
            }
        } else {
            Object[] v1_22 = new Object[0];
            timber.log.Timber.a.v("TB").a("未找到 上传封面2", v1_22);
            return 0;
        }
    }

    public static void d()
    {
        timber.log.Timber$a v1_1 = com.yunke.rpa.business.scripts.taobao.b.e();
        if (v1_1 != null) {
            if (v1_1.length() != 0) {
                String v3_4 = new StringBuilder();
                v3_4.append("成功获取用户昵称: ");
                v3_4.append(v1_1);
                Object[] v4_1 = new Object[0];
                timber.log.Timber.a.a(v3_4.toString(), v4_1);
                com.yunke.rpa.business.scripts.taobao.b.a(v1_1);
                return;
            } else {
            }
        }
        String v3_2 = new Object[0];
        timber.log.Timber.a.r("未能获取到用户昵称", v3_2);
        return;
    }

    public static String e()
    {
        java.util.Iterator v0_0 = com.yunke.rpa.util.By.a;
        int v2_10 = v0_0.x("粉丝").s(1000);
        if (v2_10 != 0) {
            int v2_3 = v2_10.parent();
            if (v2_3 != 0) {
                java.util.Iterator v0_2 = v2_3.find(v0_0.c("android.widget.TextView"));
                if (v0_2 != null) {
                    java.util.Iterator v0_3 = v0_2.iterator();
                    while (v0_3.hasNext()) {
                        int v2_2 = ((com.yunke.rpa.model.UiObject) v0_3.next()).text();
                        if ((v2_2 != 0) && ((v2_2.length() != 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "粉丝")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "内容质量")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "无评分")) && ((!new kotlin.text.Regex("\\d+").matches(v2_2)) && (v2_2.length() > 2))))))) {
                            return v2_2;
                        }
                    }
                }
            }
        }
        java.util.Iterator v0_6 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("android.widget.TextView"), 0, 1, 0);
        if (v0_6 != null) {
            java.util.Iterator v0_7 = v0_6.iterator();
            while (v0_7.hasNext()) {
                String v10_2 = ((com.yunke.rpa.model.UiObject) v0_7.next());
                int v11_8 = v10_2.bounds();
                String v10_3 = v10_2.text();
                if ((v10_3 != null) && (v10_3.length() != 0)) {
                    int v12_3 = v11_8.top;
                    if ((200 <= v12_3) && (v12_3 < 351)) {
                        int v11_0 = v11_8.left;
                        if ((250 <= v11_0) && ((v11_0 < 701) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_3, "粉丝")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_3, "内容质量")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_3, "无评分")) && ((!new kotlin.text.Regex("\\d+").matches(v10_3)) && (v10_3.length() > 2))))))) {
                            return v10_3;
                        }
                    }
                }
            }
        }
        java.util.Iterator v0_10 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("android.widget.TextView"), 0, 1, 0);
        if (v0_10 != null) {
            java.util.Iterator v0_11 = v0_10.iterator();
            while (v0_11.hasNext()) {
                int v2_9 = ((com.yunke.rpa.model.UiObject) v0_11.next());
                String v7_1 = v2_9.text();
                if ((v7_1 != null) && ((v7_1.length() != 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_1, "粉丝")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_1, "内容质量")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v7_1, "无评分")) && ((!new kotlin.text.Regex("\\d+").matches(v7_1)) && ((v7_1.length() > 2) && (v2_9.bounds().top < 400)))))))) {
                    return v7_1;
                }
            }
        }
        return 0;
    }
}
