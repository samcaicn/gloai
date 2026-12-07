package com.yunke.helper.script.followers;
public final class TiktokFanListFollowersScript {
    public static final com.yunke.helper.script.followers.TiktokFanListFollowersScript a;
    private static com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel b;
    public static final int c;

    static TiktokFanListFollowersScript()
    {
        com.yunke.helper.script.followers.TiktokFanListFollowersScript.a = new com.yunke.helper.script.followers.TiktokFanListFollowersScript();
        com.yunke.helper.script.followers.TiktokFanListFollowersScript.c = 8;
        return;
    }

    private TiktokFanListFollowersScript()
    {
        return;
    }

    private final boolean a(com.yunke.repository.model.TiktokFollowersTaskModel p17, com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.CompetitorsModel p19)
    {
        boolean v0_6;
        boolean v0_0 = com.yunke.rpa.api.By.a;
        int v2_8 = 1;
        int v1_7 = v0_0.q("android.widget.HorizontalScrollView").w0(1).P(2000);
        int v3_0 = 2;
        int v6_0 = 0;
        String v8 = "0";
        if (v1_7 == 0) {
            v0_6 = 0;
        } else {
            int v1_1 = v1_7.N(v0_0.S0("粉丝").w0(1));
            if (v1_1 == 0) {
            } else {
                com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                v8 = kotlin.text.StringsKt.replace$default(v1_1.Q0(), "粉丝 ", "", 0, 4, 0);
                int v1_4 = com.yunke.helper.script.Script.a.n();
                int v9_6 = new StringBuilder();
                v9_6.append("粉丝数");
                v9_6.append(v8);
                com.yunke.util.j.a(v1_4, v9_6.toString());
                v0_0.P0(1000);
                v0_6 = kotlin.Unit.INSTANCE;
            }
        }
        if (!v0_6) {
            return 0;
        }
        while(true) {
            com.yunke.rpa.api.By.a.P0(1000);
            boolean v0_8 = this.c();
            if (v0_8) {
                int v1_5 = v0_8.p();
                int v9_9 = com.yunke.helper.script.Script.a.n();
                com.yunke.helper.script.followers.TiktokFollowersScript v10_3 = new StringBuilder();
                v10_3.append("粉丝列表个数");
                v10_3.append(v1_5);
                com.yunke.util.j.a(v9_9, v10_3.toString());
                if (v1_5 != 0) {
                    int v9_2 = 0;
                    while (v9_2 < v1_5) {
                        com.yunke.helper.script.followers.TiktokFollowersScript v10_5 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                        if (!v10_5.F()) {
                            int v2_7;
                            int v3_5;
                            String v11_9 = v0_8.o(v9_2);
                            if (v11_9 != null) {
                                if (v11_9.isVisibleToUser()) {
                                    if (this.d(v8)) {
                                        com.yunke.rpa.api.By v13_2 = com.yunke.rpa.api.By.a;
                                        if (v11_9.N(v13_2.q("android.widget.FrameLayout").v("关注").w0(v2_8)) != null) {
                                            if ((!v11_9.isEnabled()) || (!v11_9.isClickable())) {
                                                com.yunke.rpa.uni.UiObject.s0(v11_9, 0, 0, v3_0, v6_0);
                                            } else {
                                                com.yunke.rpa.uni.UiObject.u(v11_9, 0, 0, v3_0, v6_0);
                                            }
                                            int v2_4;
                                            String v11_0 = com.yunke.helper.script.Script.a;
                                            String v14_1 = v11_0.n();
                                            String v15_1 = new StringBuilder();
                                            p17 = v2_8;
                                            v15_1.append("index");
                                            v15_1.append(v9_2);
                                            v15_1.append("---");
                                            v15_1.append(v1_5);
                                            com.yunke.util.j.a(v14_1, v15_1.toString());
                                            v13_2.P0(1000);
                                            int v2_3 = this.i();
                                            if (v2_3 == 0) {
                                                v2_4 = 0;
                                            } else {
                                                String v14_2 = v11_0.n();
                                                String v15_3 = com.yunke.util.GsonUtils.a.d(v2_3);
                                                int v3_2 = new StringBuilder();
                                                v3_2.append("个人信息内容---");
                                                v3_2.append(v15_3);
                                                com.yunke.util.j.a(v14_2, v3_2.toString());
                                                v10_5.g(v2_3);
                                                v2_4 = kotlin.Unit.INSTANCE;
                                            }
                                            if (v2_4 == 0) {
                                                com.yunke.util.j.a(v11_0.n(), "个人信息内容---失败");
                                            }
                                            v13_2.P0(1000);
                                            if (!v10_5.N()) {
                                                v2_7 = 2;
                                                v3_5 = 0;
                                            } else {
                                                v2_7 = 2;
                                                v3_5 = 0;
                                                com.yunke.rpa.api.By.h(v13_2, 0, 0, 2, 0);
                                                v13_2.P0(1000);
                                                com.yunke.util.j.a(v11_0.n(), "不是个人信息内容---返回");
                                            }
                                            if (v9_2 == (v1_5 - 1)) {
                                                if (v10_5.R(v0_8)) {
                                                    v6_0 = v3_5;
                                                    v3_0 = v2_7;
                                                    v2_8 = p17;
                                                } else {
                                                    return p17;
                                                }
                                            }
                                        } else {
                                            if (v9_2 != (v1_5 - 1)) {
                                                p17 = v2_8;
                                                v2_7 = v3_0;
                                                v3_5 = v6_0;
                                            } else {
                                                if (v10_5.R(v0_8)) {
                                                    break;
                                                }
                                                return v2_8;
                                            }
                                        }
                                    } else {
                                        if (v9_2 != (v1_5 - 1)) {
                                        } else {
                                            if (v10_5.R(v0_8)) {
                                                break;
                                            }
                                            return v2_8;
                                        }
                                    }
                                } else {
                                    if (v9_2 != (v1_5 - 1)) {
                                    } else {
                                        if (v10_5.R(v0_8)) {
                                            break;
                                        }
                                        return v2_8;
                                    }
                                }
                            } else {
                                if (v9_2 != (v1_5 - 1)) {
                                } else {
                                    if (v10_5.R(v0_8)) {
                                        break;
                                    }
                                    return v2_8;
                                }
                            }
                            v9_2++;
                            v6_0 = v3_5;
                            v3_0 = v2_7;
                            v2_8 = p17;
                        } else {
                            return v2_8;
                        }
                    }
                    p17 = v2_8;
                    v2_7 = v3_0;
                    v3_5 = v6_0;
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return p17;
    }

    static synthetic boolean b(com.yunke.helper.script.followers.TiktokFanListFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.a(p1, p2, p3);
    }

    private final com.yunke.rpa.uni.UiObject c()
    {
        try {
            com.yunke.rpa.uni.UiObject v1_1 = com.yunke.rpa.api.By.a.q("androidx.recyclerview.widget.RecyclerView").w0(1).F(2000);
        } catch (Exception) {
            com.yunke.util.j.a(com.yunke.helper.script.Script.a.n(), "找不到粉丝列表");
            return 0;
        }
        if (v1_1 == null) {
            return 0;
        } else {
            if (!v1_1.isEmpty()) {
                return ((com.yunke.rpa.uni.UiObject) v1_1.get((v1_1.size() - 1)));
            } else {
                return 0;
            }
        }
    }

    private final boolean d(String p2)
    {
        boolean v2_3;
        boolean v2_1 = kotlin.text.StringsKt.toIntOrNull(p2);
        if (!v2_1) {
            v2_3 = 0;
        } else {
            v2_3 = v2_1.intValue();
        }
        if (v2_3 <= 1) {
            return 1;
        } else {
            return com.yunke.helper.script.followers.TiktokFollowersScript.a.B(2);
        }
    }

    private final boolean e(com.yunke.repository.model.TiktokFollowersTaskModel p6, com.yunke.repository.db.table.AppInstanceModel p7, com.yunke.repository.model.CompetitorsModel p8)
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        long v1_1 = v0.q("android.widget.TextView").n0("粉丝").w0(1).P(2000);
        kotlin.Unit v2_1 = 0;
        if (v1_1 != 0) {
            com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
            v0.P0(1000);
            v2_1 = kotlin.Unit.INSTANCE;
        }
        if (v2_1 != null) {
            return this.a(p6, p7, p8);
        } else {
            return 0;
        }
    }

    static synthetic boolean f(com.yunke.helper.script.followers.TiktokFanListFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.e(p1, p2, p3);
    }

    public static synthetic boolean h(com.yunke.helper.script.followers.TiktokFanListFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.g(p1, p2, p3, p4);
    }

    private final com.yunke.repository.model.TiktokFollowersPushTaskModel i()
    {
        com.yunke.repository.model.TiktokFollowersPushTaskModel v1_1 = new com.yunke.repository.model.TiktokFollowersPushTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v1_1.setPlatform("tiktok");
        v1_1.setFollowSource(2);
        return com.yunke.helper.script.followers.TiktokFollowersScript.a.j(v1_1, "");
    }

    public final boolean g(com.yunke.repository.model.TiktokFollowersTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.CompetitorsModel p4, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mine");
        if (p2) {
            com.yunke.helper.script.followers.TiktokFanListFollowersScript.b = p5;
            boolean v2_2 = this.e(p2, p3, p4);
            com.yunke.helper.script.followers.TiktokFollowersScript.a.e0(p4, p3, 1);
            return v2_2;
        } else {
            return 0;
        }
    }
}
