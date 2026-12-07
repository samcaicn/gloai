package com.yunke.rpa.business.scripts.douyin;
public abstract class j {

    public static String a(String p11)
    {
        com.yunke.rpa.model.UiObject v0_5 = com.yunke.rpa.business.scripts.douyin.i.a(com.yunke.rpa.util.By.a, "TextView", p11, 1000);
        if (v0_5 != null) {
            boolean v2_7 = v0_5.parent();
            if (v2_7) {
                int v7 = v2_7.childCount();
                int v8 = 0;
                while (v8 < v7) {
                    int v9_0 = v2_7.child(v8);
                    if ((v9_0 != 0) && ((kotlin.jvm.internal.Intrinsics.areEqual(v9_0.text(), p11)) && (v8 > 0))) {
                        int v9_5;
                        int v9_4 = v2_7.child((v8 - 1));
                        if (v9_4 == 0) {
                            v9_5 = 0;
                        } else {
                            v9_5 = v9_4.text();
                        }
                        if ((v9_5 == 0) || ((v9_5.length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(v9_5, "·")))) {
                            if (v8 > 1) {
                                int v9_8;
                                int v9_7 = v2_7.child((v8 - 2));
                                if (v9_7 == 0) {
                                    v9_8 = 0;
                                } else {
                                    v9_8 = v9_7.text();
                                }
                                if ((v9_8 != 0) && ((v9_8.length() != 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v9_8, "·")))) {
                                    return v9_8;
                                }
                            }
                        } else {
                            return v9_5;
                        }
                    }
                    v8++;
                }
            }
            String v11_1 = v0_5.bounds();
            String v11_5 = com.yunke.rpa.util.BySelector.o(com.yunke.rpa.util.By.a.c("TextView").c(0, (v11_1.top - 30), v11_1.left, (v11_1.bottom + 30)), 0, 1, 0);
            if (v11_5 != null) {
                String v11_6 = v11_5.iterator();
                while (v11_6.hasNext()) {
                    com.yunke.rpa.model.UiObject v0_4 = v11_6.next();
                    boolean v2_4 = ((com.yunke.rpa.model.UiObject) v0_4).text();
                    if ((v2_4.length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_4, "·")) && (Character.isDigit(kotlin.text.v.Z0(v2_4))))) {
                    }
                    com.yunke.rpa.model.UiObject v0_6 = ((com.yunke.rpa.model.UiObject) v0_4);
                    if (v0_6 == null) {
                        return 0;
                    } else {
                        return v0_6.text();
                    }
                }
                v0_4 = 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean b()
    {
        timber.log.Timber$b v0_0 = com.yunke.rpa.util.By.a;
        int v2_0 = 1;
        Object[] v1_10 = v0_0.x("不再提醒").L(1).s(200);
        if (v1_10 != null) {
            v1_10.clicks();
            v0_0.v(500);
        }
        Object[] v1_3 = v0_0.f("开直播，按钮").s(3000);
        if (v1_3 == null) {
            String v6_2 = v0_0.x("开直播").j("开直播").s(2000);
            if (v6_2 != null) {
                v1_3 = v6_2;
            } else {
                v1_3 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "TextView", "开直播", 2000);
            }
        }
        if (v1_3 != null) {
            v1_3.clicks();
            Object[] v1_6 = timber.log.Timber.a;
            Object[] v9 = new Object[0];
            v1_6.v("DY").a("点击【开直播】", v9);
            v0_0.v(3000);
            if (v0_0.c("TextView").I(kotlin.collections.o.m(new String[] {"开始视频直播", "开启聊天室直播", "更换封面", "添加封面"}))).s(5000) == null) {
                v2_0 = 0;
            }
            if (v2_0 == 0) {
                Object[] v1_8 = new Object[0];
                v1_6.v("DY").r("进入开播预览页失败", v1_8);
            }
            return v2_0;
        } else {
            Object[] v1_9 = new Object[0];
            timber.log.Timber.a.v("DY").a("未找到【开直播】", v1_9);
            return 0;
        }
    }

    public static boolean c()
    {
        String v2_6 = com.yunke.rpa.util.By.a;
        String v3_2 = v2_6.x("不再提醒").L(1).s(200);
        if (v3_2 != null) {
            v3_2.clicks();
            v2_6.v(500);
        }
        String v3_6 = v2_6.f("我，按钮").s(2000);
        if (v3_6 == null) {
            v3_6 = v2_6.x("我").i("我，按钮").s(2000);
        }
        if (v3_6 != null) {
            v3_6.clicks();
            v2_6.v(2000);
            com.yunke.api.live.model.LiveLoginInfo v5_3 = new com.yunke.api.live.model.LiveLoginInfo(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            v5_3.setFollowOtherCount(com.yunke.rpa.business.scripts.douyin.j.a("关注"));
            v5_3.setBeFollowCount(com.yunke.rpa.business.scripts.douyin.j.a("粉丝"));
            v5_3.setName(com.yunke.rpa.business.scripts.douyin.j.d());
            v5_3.setId("");
            String v2_13 = v5_3.getName();
            if (v2_13 != null) {
                if (v2_13.length() != 0) {
                    y.d v0_6 = timber.log.Timber.a.v("DY");
                    String v2_16 = v5_3.getName();
                    String v3_11 = v5_3.getFollowOtherCount();
                    String v6_2 = v5_3.getBeFollowCount();
                    StringBuilder v7_2 = new StringBuilder();
                    v7_2.append("直播伴侣登录信息 name=");
                    v7_2.append(v2_16);
                    v7_2.append(" 关注=");
                    v7_2.append(v3_11);
                    v7_2.append(" 粉丝=");
                    v7_2.append(v6_2);
                    String v3_13 = new Object[0];
                    v0_6.a(v7_2.toString(), v3_13);
                    y.d v0_10 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
                    String v2_21 = com.yunke.api.live.model.LivePlatform.DY.getValue();
                    String v3_15 = new StringBuilder();
                    v3_15.append("home_platform_login_info");
                    v3_15.append(v2_21);
                    v0_10.putString(v3_15.toString(), com.yunke.base.utils.JsonUtils.a.d(v5_3));
                    return 1;
                } else {
                }
            }
            String v3_3 = new Object[0];
            timber.log.Timber.a.v("DY").k("获取昵称失败", v3_3);
            return 0;
        } else {
            String v3_4 = new Object[0];
            timber.log.Timber.a.v("DY").k("获取昵称失败，未找到【我】按钮", v3_4);
            return 0;
        }
    }

    public static String d()
    {
        String v0_0 = com.yunke.rpa.util.By.a;
        com.yunke.rpa.model.UiObject v1_5 = com.yunke.rpa.business.scripts.douyin.i.a(v0_0, "TextView", "关注", 2000);
        if (v1_5 != null) {
            String v0_3 = com.yunke.rpa.util.BySelector.o(v0_0.c("TextView").c(0, 400, (((Number) com.yunke.rpa.business.scripts.c.c.getValue()).intValue() / 2), v1_5.bounds().top), 0, 1, 0);
            if (v0_3 != null) {
                String v0_4 = v0_3.iterator();
                while (v0_4.hasNext()) {
                    com.yunke.rpa.model.UiObject v1_4 = v0_4.next();
                    boolean v3_6 = ((com.yunke.rpa.model.UiObject) v1_4);
                    String v5_1 = v3_6.text();
                    if ((v3_6.clickable()) && ((v5_1.length() > 0) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, "我的权益")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_1, "我的主页")) && (!kotlin.text.t.t(v5_1, "钻", 0, 2, 0)))))) {
                    }
                    com.yunke.rpa.model.UiObject v1_6 = ((com.yunke.rpa.model.UiObject) v1_4);
                    if (v1_6 == null) {
                        return 0;
                    } else {
                        return v1_6.text();
                    }
                }
                v1_4 = 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
