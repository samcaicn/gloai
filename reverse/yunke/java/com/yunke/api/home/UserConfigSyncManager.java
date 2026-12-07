package com.yunke.api.home;
public final class UserConfigSyncManager {
    public static final com.yunke.api.home.UserConfigSyncManager a;
    public static final java.util.List b;
    public static final kotlin.c c;
    public static volatile kotlinx.coroutines.u1 d;
    public static volatile long e;

    static UserConfigSyncManager()
    {
        com.yunke.api.home.UserConfigSyncManager.a = new com.yunke.api.home.UserConfigSyncManager();
        com.yunke.api.home.UserConfigSyncManager$a v10_2 = com.yunke.api.home.UserConfigSyncManager$Type.BOOL;
        com.yunke.api.home.UserConfigSyncManager$a v3_14 = com.yunke.api.home.UserConfigSyncManager$Owner.LIVE;
        com.yunke.api.home.UserConfigSyncManager$a v4_0 = com.yunke.api.home.UserConfigSyncManager$Store.USER;
        com.yunke.api.home.UserConfigSyncManager$a v1_0 = new com.yunke.api.home.UserConfigSyncManager$a("app_dy_test_live", v3_14, v4_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v5_2 = v4_0;
        com.yunke.api.home.UserConfigSyncManager$a v4_1 = v3_14;
        com.yunke.api.home.UserConfigSyncManager$a v8_0 = com.yunke.api.home.UserConfigSyncManager$Owner.MAIN;
        com.yunke.api.home.UserConfigSyncManager$a v9_0 = com.yunke.api.home.UserConfigSyncManager$Store.COMMON;
        new com.yunke.api.home.UserConfigSyncManager$a("app_use_dy_live_pro", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v6_13 = com.yunke.api.home.UserConfigSyncManager$Type.INT;
        com.yunke.api.home.UserConfigSyncManager$a v17 = new com.yunke.api.home.UserConfigSyncManager$a("app_dy_verify_timeout", v4_1, v5_2, v6_13, "110");
        com.yunke.api.home.UserConfigSyncManager$a v15_1 = v6_13;
        com.yunke.api.home.UserConfigSyncManager$a v18 = new com.yunke.api.home.UserConfigSyncManager$a("app_dy_speaker_output", v8_0, v9_0, v10_2, "true");
        new com.yunke.api.home.UserConfigSyncManager$a("home_wx_auto_start", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v20 = new com.yunke.api.home.UserConfigSyncManager$a("home_wx_landscape_start", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v21 = new com.yunke.api.home.UserConfigSyncManager$a("app_wx_video_digital_human_scheduled_broadcast", v8_0, v9_0, v10_2, "true");
        new com.yunke.api.home.UserConfigSyncManager$a("app_wx_video_auto_human_verify", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v14 = v9_0;
        com.yunke.api.home.UserConfigSyncManager$a v23 = new com.yunke.api.home.UserConfigSyncManager$a("app_shop_car_changed_delay", v8_0, v14, v15_1, "90");
        com.yunke.api.home.UserConfigSyncManager$a v24 = new com.yunke.api.home.UserConfigSyncManager$a("app_use_new_interaction", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v25 = new com.yunke.api.home.UserConfigSyncManager$a("home_script_live_enabled", v8_0, v9_0, v10_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v9_1 = v10_2;
        com.yunke.api.home.UserConfigSyncManager$a v7_26 = v8_0;
        com.yunke.api.home.UserConfigSyncManager$a v8_2 = v5_2;
        new com.yunke.api.home.UserConfigSyncManager$a("home_use_old_version_quick_broadcast", v7_26, v8_2, v9_1, "false");
        com.yunke.api.home.UserConfigSyncManager$a v5_7 = v8_2;
        com.yunke.api.home.UserConfigSyncManager$a v10_4 = v9_1;
        com.yunke.api.home.UserConfigSyncManager$a v8_3 = v7_26;
        com.yunke.api.home.UserConfigSyncManager$a v13_2 = v8_3;
        com.yunke.api.home.UserConfigSyncManager$a v27 = new com.yunke.api.home.UserConfigSyncManager$a("app_bitrate_level", v13_2, v14, v15_1, "0");
        com.yunke.api.home.UserConfigSyncManager$a v9_2 = v14;
        com.yunke.api.home.UserConfigSyncManager$a v6_30 = v10_4;
        com.yunke.api.home.UserConfigSyncManager$a v28 = new com.yunke.api.home.UserConfigSyncManager$a("app_use_portraitor_first", v4_1, v5_7, v6_30, "true");
        com.yunke.api.home.UserConfigSyncManager$a v29 = new com.yunke.api.home.UserConfigSyncManager$a("app_allow_direct_play_mode", v4_1, v5_7, v6_30, "false");
        new com.yunke.api.home.UserConfigSyncManager$a("app_auto_close_live_stream", v8_3, v9_2, v10_4, "true");
        com.yunke.api.home.UserConfigSyncManager$a v6_2 = v10_4;
        new com.yunke.api.home.UserConfigSyncManager$a("app_use_record_transverter", v4_1, v5_7, v6_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v31 = v17;
        new com.yunke.api.home.UserConfigSyncManager$a("app_use_lsorender", v4_1, v5_7, v6_2, "true");
        com.yunke.api.home.UserConfigSyncManager$a v10_0 = v5_7;
        com.yunke.api.home.UserConfigSyncManager$a v32 = v18;
        new com.yunke.api.home.UserConfigSyncManager$a("app_allow_use_remote_url", v4_1, v9_2, v6_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v5_3 = v10_0;
        new com.yunke.api.home.UserConfigSyncManager$a("app_enable_resolution_hook", v4_1, v5_3, v6_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v10_1 = v6_2;
        com.yunke.api.home.UserConfigSyncManager$a v34_0 = v20;
        new com.yunke.api.home.UserConfigSyncManager$a("app_enable_enhance", v4_1, v5_3, v6_2, "false");
        com.yunke.api.home.UserConfigSyncManager$a v35 = v21;
        com.yunke.api.home.UserConfigSyncManager$a v6_3 = v15_1;
        new com.yunke.api.home.UserConfigSyncManager$a("app_contrast_factor", v4_1, v5_3, v6_3, "10");
        new com.yunke.api.home.UserConfigSyncManager$a("app_mic_volume", v4_1, v5_3, v6_3, "100");
        com.yunke.api.home.UserConfigSyncManager$a v37 = v23;
        new com.yunke.api.home.UserConfigSyncManager$a("app_bg_music_volume", v4_1, v5_3, v6_3, "20");
        com.yunke.api.home.UserConfigSyncManager$a v38 = v24;
        new com.yunke.api.home.UserConfigSyncManager$a("app_main_channel_volume_when_interaction", v4_1, v5_3, v6_3, "60");
        com.yunke.api.home.UserConfigSyncManager$a v39 = v25;
        new com.yunke.api.home.UserConfigSyncManager$a("app_green_min", v4_1, v5_3, v6_3, "30");
        new com.yunke.api.home.UserConfigSyncManager$a("app_green_max", v4_1, v5_3, v6_3, "250");
        com.yunke.api.home.UserConfigSyncManager$a v41 = v27;
        new com.yunke.api.home.UserConfigSyncManager$a("app_green_level", v4_1, v5_3, v6_3, "40");
        com.yunke.api.home.UserConfigSyncManager$a v42 = v28;
        com.yunke.api.home.UserConfigSyncManager$a v15_0 = com.yunke.api.home.UserConfigSyncManager$Type.STRING;
        new com.yunke.api.home.UserConfigSyncManager$a("home_ignore_barrage_nicknames", v13_2, v14, v15_0, "");
        com.yunke.api.home.UserConfigSyncManager$a v43 = v29;
        com.yunke.api.home.UserConfigSyncManager$a v30 = new com.yunke.api.home.UserConfigSyncManager$a("home_ignore_barrage_words", v13_2, v14, v15_0, "");
        new com.yunke.api.home.UserConfigSyncManager$a("home_violation_auto_stop", v8_3, v9_2, v10_1, "true");
        com.yunke.api.home.UserConfigSyncManager$a v12_2 = v31;
        new com.yunke.api.home.UserConfigSyncManager$a("home_hide_digital_person_pause", v8_3, v9_2, v10_1, "true");
        com.yunke.api.home.UserConfigSyncManager$a v13_0 = v32;
        new com.yunke.api.home.UserConfigSyncManager$a("home_enable_voice_pause", v8_3, v9_2, v10_1, "false");
        com.yunke.api.home.UserConfigSyncManager$a v3 = v12_2;
        com.yunke.api.home.UserConfigSyncManager$a v4 = v13_0;
        com.yunke.api.home.UserConfigSyncManager$a v6 = v34_0;
        com.yunke.api.home.UserConfigSyncManager$a v7 = v35;
        com.yunke.api.home.UserConfigSyncManager$a v9 = v37;
        com.yunke.api.home.UserConfigSyncManager$a v10 = v38;
        com.yunke.api.home.UserConfigSyncManager$a v11 = v39;
        com.yunke.api.home.UserConfigSyncManager$a v13 = v41;
        v14 = v42;
        com.yunke.api.home.UserConfigSyncManager$a v15 = v43;
        com.yunke.api.home.UserConfigSyncManager.b = kotlin.collections.o.m(new com.yunke.api.home.UserConfigSyncManager$a[] {v1_0, new com.yunke.api.home.UserConfigSyncManager$a("app_show_float_window", v4_1, v5_3, v10_1, "true")}));
        com.yunke.api.home.UserConfigSyncManager.c = kotlin.d.a(com.yunke.api.home.UserConfigSyncManager$api$2.INSTANCE);
        return;
    }

    private UserConfigSyncManager()
    {
        return;
    }

    public static final synthetic void a(com.yunke.api.home.UserConfigSyncManager p0, y.d p1, com.yunke.api.home.UserConfigSyncManager$a p2, String p3)
    {
        p0.h(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.base.data.c b(com.yunke.api.home.UserConfigSyncManager p0)
    {
        return p0.j();
    }

    public static final synthetic java.util.List c()
    {
        return com.yunke.api.home.UserConfigSyncManager.b;
    }

    public static final synthetic boolean d(com.yunke.api.home.UserConfigSyncManager p0)
    {
        return p0.k();
    }

    public static final synthetic Object e(com.yunke.api.home.UserConfigSyncManager p0, kotlin.coroutines.c p1)
    {
        return p0.m(p1);
    }

    public static final synthetic String f(com.yunke.api.home.UserConfigSyncManager p0, y.d p1, com.yunke.api.home.UserConfigSyncManager$a p2)
    {
        return p0.n(p1, p2);
    }

    public static final synthetic Object g(com.yunke.api.home.UserConfigSyncManager p0, com.yunke.api.home.UserConfigSyncManager$Owner p1, kotlin.coroutines.c p2)
    {
        return p0.t(p1, p2);
    }

    public final void h(y.d p3, com.yunke.api.home.UserConfigSyncManager$a p4, String p5)
    {
        String v0_3 = com.yunke.api.home.UserConfigSyncManager$b.a[p4.e().ordinal()];
        if (v0_3 == 1) {
            String v2_8 = kotlin.text.StringsKt__StringsKt.S0(p5);
            if (v2_8 != null) {
                p3.putBoolean(p4.b(), v2_8.booleanValue());
            }
        } else {
            if (v0_3 == 2) {
                String v5_1 = kotlin.text.s.l(p5);
                if (v5_1 != null) {
                    String v5_2 = v5_1.intValue();
                    if (this.l(p4, v5_2)) {
                        p3.putInt(p4.b(), v5_2);
                        return;
                    } else {
                        String v2_5 = timber.log.Timber.a.v("UserConfigSync");
                        String v3_2 = p4.b();
                        Object[] v4_3 = new StringBuilder();
                        v4_3.append("跳过云端值 ");
                        v4_3.append(v5_2);
                        v4_3.append("（key=");
                        v4_3.append(v3_2);
                        v4_3.append("），不在本地合法区间");
                        Object[] v4_5 = new Object[0];
                        v2_5.r(v4_3.toString(), v4_5);
                        return;
                    }
                }
            } else {
                if (v0_3 == 3) {
                    p3.putString(p4.b(), p5);
                    return;
                }
            }
        }
        return;
    }

    public final com.yunke.api.home.UserConfigSyncManager$Owner i()
    {
        if (!com.yunke.base.YKAppContext.Companion.getContext().isMainProcess()) {
            return com.yunke.api.home.UserConfigSyncManager$Owner.LIVE;
        } else {
            return com.yunke.api.home.UserConfigSyncManager$Owner.MAIN;
        }
    }

    public final com.yunke.base.data.c j()
    {
        return ((com.yunke.base.data.c) com.yunke.api.home.UserConfigSyncManager.c.getValue());
    }

    public final boolean k()
    {
        int v1_4;
        int v1_2 = com.yunke.base.data.d.a.i();
        if ((v1_2 != 0) && (v1_2.length() != 0)) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        return (v1_4 ^ 1);
    }

    public final boolean l(com.yunke.api.home.UserConfigSyncManager$a p2, int p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.b(), "app_contrast_factor")) {
            return 1;
        } else {
            if ((5 > p3) || (p3 >= 16)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final Object m(kotlin.coroutines.c p5)
    {
        Object[] v0_2;
        if (!(p5 instanceof com.yunke.api.home.UserConfigSyncManager$pullAndApply$1)) {
            v0_2 = new com.yunke.api.home.UserConfigSyncManager$pullAndApply$1(this, p5);
        } else {
            v0_2 = ((com.yunke.api.home.UserConfigSyncManager$pullAndApply$1) p5);
            String v1_4 = ((com.yunke.api.home.UserConfigSyncManager$pullAndApply$1) p5).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.api.home.UserConfigSyncManager$pullAndApply$1) p5).label = (v1_4 - -2147483648);
            }
        }
        kotlin.l v4_1 = v0_2.result;
        timber.log.Timber$b v5_1 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v4_1);
                kotlin.l v4_2 = kotlinx.coroutines.x0.b();
                String v1_3 = new com.yunke.api.home.UserConfigSyncManager$pullAndApply$2(0);
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v4_2, v1_3, v0_2) == v5_1) {
                    return v5_1;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_4 = new IllegalStateException;
                    v4_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_4;
                } else {
                    kotlin.e.b(v4_1);
                }
            }
        } catch (kotlin.l v4_5) {
            Object[] v0_5 = new Object[0];
            timber.log.Timber.a.v("UserConfigSync").t(v4_5, "拉取用户配置失败，使用本地配置", v0_5);
        }
        return kotlin.l.a;
    }

    public final String n(y.d p2, com.yunke.api.home.UserConfigSyncManager$a p3)
    {
        kotlin.NoWhenBranchMatchedException v1_10 = com.yunke.api.home.UserConfigSyncManager$b.a[p3.e().ordinal()];
        if (v1_10 == 1) {
            return String.valueOf(p2.getBoolean(p3.b(), kotlin.text.StringsKt__StringsKt.R0(p3.a())));
        } else {
            if (v1_10 == 2) {
                return String.valueOf(p2.getInt(p3.b(), Integer.parseInt(p3.a())));
            } else {
                if (v1_10 != 3) {
                    kotlin.NoWhenBranchMatchedException v1_6 = new kotlin.NoWhenBranchMatchedException;
                    v1_6();
                    throw v1_6;
                } else {
                    kotlin.NoWhenBranchMatchedException v1_9 = p2.getString(p3.b(), p3.a());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "getString(...)");
                    return v1_9;
                }
            }
        }
    }

    public final void o()
    {
        kotlinx.coroutines.u1 v9_1 = this.i();
        kotlinx.coroutines.u1 v0 = com.yunke.api.home.UserConfigSyncManager.d;
        if (v0 != null) {
            kotlinx.coroutines.u1$a.b(v0, 0, 1, 0);
        }
        com.yunke.api.home.UserConfigSyncManager.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.home.UserConfigSyncManager$scheduleUpload$1(v9_1, 0), 3, 0);
        return;
    }

    public final void p()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.home.UserConfigSyncManager$syncLiveOnStartup$1(0), 3, 0);
        return;
    }

    public final void q()
    {
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.home.UserConfigSyncManager$syncMainOnStartup$1(0), 3, 0);
        return;
    }

    public final void r()
    {
        long v0 = System.currentTimeMillis();
        if ((v0 - com.yunke.api.home.UserConfigSyncManager.e) >= 20000) {
            com.yunke.api.home.UserConfigSyncManager.e = v0;
            kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.home.UserConfigSyncManager$syncPullDebounced$1(0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void s()
    {
        com.yunke.api.home.UserConfigSyncManager.e = System.currentTimeMillis();
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.b(), 0, 0, new com.yunke.api.home.UserConfigSyncManager$syncPullOnPush$1(0), 3, 0);
        return;
    }

    public final Object t(com.yunke.api.home.UserConfigSyncManager$Owner p5, kotlin.coroutines.c p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.api.home.UserConfigSyncManager$uploadOwned$1)) {
            v0_2 = new com.yunke.api.home.UserConfigSyncManager$uploadOwned$1(this, p6);
        } else {
            v0_2 = ((com.yunke.api.home.UserConfigSyncManager$uploadOwned$1) p6);
            com.yunke.api.home.UserConfigSyncManager$uploadOwned$2 v1_4 = ((com.yunke.api.home.UserConfigSyncManager$uploadOwned$1) p6).label;
            if ((v1_4 & -2147483648) == 0) {
            } else {
                ((com.yunke.api.home.UserConfigSyncManager$uploadOwned$1) p6).label = (v1_4 - -2147483648);
            }
        }
        kotlin.l v4_1 = v0_2.result;
        timber.log.Timber$b v6_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.home.UserConfigSyncManager$uploadOwned$2 v1_1 = v0_2.label;
        try {
            if (v1_1 == null) {
                kotlin.e.b(v4_1);
                kotlin.l v4_2 = kotlinx.coroutines.x0.b();
                com.yunke.api.home.UserConfigSyncManager$uploadOwned$2 v1_3 = new com.yunke.api.home.UserConfigSyncManager$uploadOwned$2(p5, 0);
                v0_2.L$0 = p5;
                v0_2.label = 1;
                if (kotlinx.coroutines.g.e(v4_2, v1_3, v0_2) == v6_1) {
                    return v6_1;
                }
            } else {
                if (v1_1 != 1) {
                    kotlin.l v4_4 = new IllegalStateException;
                    v4_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_4;
                } else {
                    p5 = ((com.yunke.api.home.UserConfigSyncManager$Owner) v0_2.L$0);
                    kotlin.e.b(v4_1);
                }
            }
        } catch (kotlin.l v4_5) {
            timber.log.Timber.a.v("UserConfigSync").t(v4_5, "上报用户配置异常（owner=%s），下次启动重试", new Object[] {p5.name()}));
        }
        return kotlin.l.a;
    }
}
