package com.yunke.helper.script.followers;
public final class TiktokCompetitorsLivingFollowersScript {
    public static final com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript a;
    private static com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel b;
    private static final java.util.List c;
    public static final int d;

    static TiktokCompetitorsLivingFollowersScript()
    {
        com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.a = new com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript();
        com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.c = new java.util.ArrayList();
        com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.d = 8;
        return;
    }

    private TiktokCompetitorsLivingFollowersScript()
    {
        return;
    }

    private final boolean a(com.yunke.repository.model.TiktokFollowersTaskModel p17, com.yunke.repository.db.table.AppInstanceModel p18, com.yunke.repository.model.CompetitorsModel p19)
    {
        while(true) {
            String v0_0 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
            if (!v0_0.k()) {
                if (!v0_0.F()) {
                    if (!v0_0.O()) {
                        if (!this.f()) {
                            String v0_4 = this.c();
                            if (v0_4 != null) {
                                String v1_14 = v0_4.p();
                                com.yunke.helper.script.followers.TiktokFollowersScript v4_1 = com.yunke.helper.script.Script.a.n();
                                String v5_2 = new StringBuilder();
                                v5_2.append("直播评论rvView====");
                                v5_2.append(v0_4);
                                com.yunke.util.j.a(v4_1, v5_2.toString());
                                String v1_16 = (v1_14 - 1);
                                while (-1 < v1_16) {
                                    com.yunke.helper.script.followers.TiktokFollowersScript v4_3 = com.yunke.helper.script.followers.TiktokFollowersScript.a;
                                    if (!v4_3.k()) {
                                        if (!v4_3.F()) {
                                            if (!v4_3.O()) {
                                                if (!this.f()) {
                                                    String v5_8 = v0_4.o(v1_16);
                                                    if (v5_8 != null) {
                                                        if (v5_8.isVisibleToUser()) {
                                                            String v11_7;
                                                            com.yunke.rpa.api.By v8_1 = com.yunke.rpa.api.By.a;
                                                            long v9_6 = v5_8.N(v8_1.X("com.ss.android.ugc.aweme:id/text").w0(1));
                                                            com.yunke.helper.script.Script v14 = com.yunke.helper.script.Script.a;
                                                            int v10_1 = v14.n();
                                                            if (v9_6 == 0) {
                                                                v11_7 = 0;
                                                            } else {
                                                                v11_7 = v9_6.Q0();
                                                            }
                                                            StringBuilder v12_5 = new StringBuilder();
                                                            v12_5.append("index---");
                                                            v12_5.append(v11_7);
                                                            com.yunke.util.j.a(v10_1, v12_5.toString());
                                                            if (v9_6 != 0) {
                                                                long v9_7 = v9_6.Q0();
                                                                if (!this.e(v9_7)) {
                                                                    if ((!kotlin.text.StringsKt.contains$default(v9_7, p19.getName(), 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(v9_7, "送", 0, 2, 0))) {
                                                                        String v11_14 = com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.b;
                                                                        if (v11_14 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mineModel");
                                                                            v11_14 = 0;
                                                                        }
                                                                        if (!kotlin.text.StringsKt.contains$default(v9_7, v11_14.getNickName(), 0, 2, 0)) {
                                                                            if ((kotlin.text.StringsKt.contains$default(v9_7, "：", 0, 2, 0)) || (kotlin.text.StringsKt.endsWith$default(v9_7, "来了", 0, 2, 0))) {
                                                                                String v1_3;
                                                                                com.yunke.rpa.api.By.x(v8_1, v5_8.unwrap(), 0, 0, 4, 0);
                                                                                v8_1.P0(1000);
                                                                                String v1_0 = this.m();
                                                                                if (v1_0 == null) {
                                                                                    v1_3 = 0;
                                                                                } else {
                                                                                    com.yunke.rpa.uni.UiObject.s0(v1_0, 0, 0, 2, 0);
                                                                                    String v1_2 = com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.a.l();
                                                                                    if (v1_2 == null) {
                                                                                    } else {
                                                                                        v4_3.g(v1_2);
                                                                                        v8_1.P0(2000);
                                                                                        String v11_6 = v14.n();
                                                                                        String v1_4 = com.yunke.util.GsonUtils.a.d(v1_2);
                                                                                        StringBuilder v12_3 = new StringBuilder();
                                                                                        v12_3.append("个人信息内容---");
                                                                                        v12_3.append(v1_4);
                                                                                        com.yunke.util.j.a(v11_6, v12_3.toString());
                                                                                        v1_3 = kotlin.Unit.INSTANCE;
                                                                                    }
                                                                                }
                                                                                if (v1_3 == null) {
                                                                                    if (!this.g()) {
                                                                                        if (this.d()) {
                                                                                            String v1_8 = this.m();
                                                                                            if (v1_8 != null) {
                                                                                                com.yunke.rpa.uni.UiObject.s0(v1_8, 0, 0, 2, 0);
                                                                                                String v1_9 = this.l();
                                                                                                if (v1_9 != null) {
                                                                                                    v4_3.g(v1_9);
                                                                                                    v8_1.P0(2000);
                                                                                                    String v6_0 = v14.n();
                                                                                                    String v1_10 = com.yunke.util.GsonUtils.a.d(v1_9);
                                                                                                    StringBuilder v7_2 = new StringBuilder();
                                                                                                    v7_2.append("个人信息内容---");
                                                                                                    v7_2.append(v1_10);
                                                                                                    com.yunke.util.j.a(v6_0, v7_2.toString());
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        return 1;
                                                                                    }
                                                                                }
                                                                                if (!v4_3.N()) {
                                                                                    break;
                                                                                }
                                                                                com.yunke.rpa.api.By.h(v8_1, 0, 0, 2, 0);
                                                                                v8_1.P0(1000);
                                                                                com.yunke.util.j.a(v14.n(), "不是个人信息内容---返回");
                                                                                break;
                                                                            } else {
                                                                            }
                                                                        }
                                                                    }
                                                                    if (v1_16 == null) {
                                                                        if (v4_3.R(v0_4)) {
                                                                            break;
                                                                        }
                                                                        v8_1.P0(2000);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    if (v1_16 == null) {
                                                                        if (v4_3.R(v0_4)) {
                                                                            break;
                                                                        }
                                                                        v8_1.P0(2000);
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                if (v1_16 == null) {
                                                                    if (v4_3.R(v0_4)) {
                                                                        break;
                                                                    }
                                                                    v8_1.P0(2000);
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            if (v1_16 == null) {
                                                                if (v4_3.R(v0_4)) {
                                                                    break;
                                                                }
                                                                com.yunke.rpa.api.By.a.P0(2000);
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        if (v1_16 == null) {
                                                            if (v4_3.R(v0_4)) {
                                                                break;
                                                            }
                                                            com.yunke.rpa.api.By.a.P0(2000);
                                                            break;
                                                        }
                                                    }
                                                    v1_16--;
                                                } else {
                                                    return 1;
                                                }
                                            } else {
                                                return 1;
                                            }
                                        } else {
                                            return 1;
                                        }
                                    } else {
                                        return 0;
                                    }
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            } else {
                return 0;
            }
            String v1_18 = com.yunke.helper.script.Script.a.n();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("报错-----");
            v2_1.append(String v0_14);
            com.yunke.util.j.a(v1_18, v2_1.toString());
        }
        if (!this.f()) {
        } else {
            return 1;
        }
    }

    static synthetic boolean b(com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.a(p1, p2, p3);
    }

    private final com.yunke.rpa.uni.UiObject c()
    {
        com.yunke.rpa.uni.UiObject v0_4 = com.yunke.rpa.uni.BySelector.G(com.yunke.rpa.api.By.a.n(0, (com.blankj.utilcode.util.g1.d() / 2), com.blankj.utilcode.util.g1.d(), com.blankj.utilcode.util.g1.c()).m("androidx.recyclerview.widget.RecyclerView").w0(1), 0, 1, 0);
        if (v0_4 == null) {
            return 0;
        } else {
            return ((com.yunke.rpa.uni.UiObject) v0_4.get(0));
        }
    }

    private final boolean e(String p3)
    {
        java.util.List v0_0 = com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.c;
        if ((v0_0 == null) || (!v0_0.isEmpty())) {
            java.util.List v0_2 = v0_0.iterator();
            while (v0_2.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v0_2.next()), p3)) {
                }
            }
            com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.c.add(p3);
        }
        return 0;
    }

    private final boolean f()
    {
        if (com.yunke.rpa.api.By.a.R0("直播已结束").w0(1).P(1000) == null) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean h(com.yunke.repository.model.TiktokFollowersTaskModel p11, com.yunke.repository.db.table.AppInstanceModel p12, com.yunke.repository.model.CompetitorsModel p13)
    {
        com.yunke.helper.script.followers.TiktokFollowersScript v0_0 = com.yunke.rpa.api.By.a;
        String v1_1 = v0_0.q("android.widget.ImageView").w("用户头像").w0(1).P(2000);
        if (v1_1 != null) {
            long v6_0 = v1_1.F();
            if ((v6_0 != 0) && (kotlin.text.StringsKt.contains$default(v6_0, "直播中", 0, 2, 0) == 1)) {
                com.yunke.rpa.uni.UiObject.s0(v1_1, 0, 0, 2, 0);
                v0_0.P0(1000);
            }
        }
        String v1_3 = com.yunke.helper.script.Script.a.n();
        long v6_3 = p13.getName();
        String v7_2 = new StringBuilder();
        v7_2.append("name===");
        v7_2.append(v6_3);
        com.yunke.util.j.a(v1_3, v7_2.toString());
        if (!android.text.TextUtils.isEmpty(p13.getName())) {
            if (v0_0.q("android.widget.Button").w0(1).w(p13.getName()).P(2000) != null) {
                com.yunke.helper.script.followers.TiktokFollowersScript.a.S();
                return this.a(p11, p12, p13);
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    static synthetic boolean i(com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    public static synthetic boolean k(com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript p0, com.yunke.repository.model.TiktokFollowersTaskModel p1, com.yunke.repository.db.table.AppInstanceModel p2, com.yunke.repository.model.CompetitorsModel p3, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p4, int p5, Object p6)
    {
        if ((p5 & 2) != 0) {
            p2 = 0;
        }
        return p0.j(p1, p2, p3, p4);
    }

    private final com.yunke.repository.model.TiktokFollowersPushTaskModel l()
    {
        com.yunke.repository.model.TiktokFollowersPushTaskModel v1_1 = new com.yunke.repository.model.TiktokFollowersPushTaskModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32767, 0);
        v1_1.setPlatform("tiktok");
        v1_1.setFollowSource(1);
        return com.yunke.helper.script.followers.TiktokFollowersScript.a.j(v1_1, "");
    }

    private final com.yunke.rpa.uni.UiObject m()
    {
        int v0_1 = com.yunke.rpa.api.By.a.q("android.widget.Button").x("的头像").w0(1).P(1000);
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1;
        }
    }

    public final boolean d()
    {
        com.yunke.rpa.api.By v0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = v0.q("android.widget.TextView").n0("资料卡").w0(1).P(1000);
        if ((v2_0 == null) || ((v0.q("android.widget.TextView").n0("喜欢").w0(1).P(1000) == null) || (v0.q("android.widget.TextView").n0("不喜欢").w0(1).P(1000) == null))) {
            return 0;
        } else {
            com.yunke.rpa.uni.UiObject.s0(v2_0, 0, 0, 2, 0);
            com.yunke.rpa.api.By.Q0(v0, 0, 1, 0);
            return 1;
        }
    }

    public final boolean g()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        if (v0_0.S0("不支持查看他人资料").w0(1).P(1000) == null) {
            if (v0_0.S0("暂不支持查看个人信息").w0(1).P(1000) == null) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 1;
        }
    }

    public final boolean j(com.yunke.repository.model.TiktokFollowersTaskModel p2, com.yunke.repository.db.table.AppInstanceModel p3, com.yunke.repository.model.CompetitorsModel p4, com.yunke.repository.model.TiktokFollowersPushExecutorTaskModel p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "mine");
        if (p2) {
            com.yunke.helper.script.followers.TiktokCompetitorsLivingFollowersScript.b = p5;
            boolean v2_2 = this.h(p2, p3, p4);
            com.yunke.helper.script.followers.TiktokFollowersScript.a.e0(p4, p3, 1);
            return v2_2;
        } else {
            return 0;
        }
    }
}
