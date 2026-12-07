package com.yunke.api.live;
final class LiveConfig$initLiveConfig$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public LiveConfig$initLiveConfig$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.api.live.LiveConfig$initLiveConfig$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.LiveConfig$initLiveConfig$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v8_10 = new IllegalStateException;
            v8_10("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_10;
        } else {
            kotlin.e.b(p9);
            kotlin.l v8_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager();
            String v9_1 = v8_3.h();
            kotlin.l v8_4 = v8_3.c();
            com.yunke.api.live.LiveConfig v0 = com.yunke.api.live.LiveConfig.a;
            v0.y0(v9_1.getBoolean("app_use_record_transverter", 0));
            v0.v0(v8_4.getBoolean("app_allow_use_remote_url", v9_1.getBoolean("app_allow_use_remote_url", 0)));
            v8_4.putBoolean("app_allow_use_remote_url", v0.y());
            String v3_6 = 10;
            int v1_35 = v9_1.getInt("app_contrast_factor", 10);
            if ((5 <= v1_35) && (v1_35 < 16)) {
                v3_6 = v1_35;
            }
            String v4_7;
            v0.e0((((float) v3_6) / 1092616192));
            v0.f0(v9_1.getBoolean("app_dy_test_live", 0));
            v0.X(kotlin.ranges.a.d(v8_4.getInt("app_shop_car_changed_delay", v9_1.getInt("app_shop_car_changed_delay", v0.z())), 40));
            v0.d0((((float) v9_1.getInt("app_bg_music_volume", ((int) (v0.i() * ((float) 100))))) / 1120403456));
            v0.s0((((float) v9_1.getInt("app_main_channel_volume_when_interaction", ((int) (v0.w() * ((float) 100))))) / 1120403456));
            v8_4.putBoolean("app_use_dy_live_pro", v8_4.getBoolean("app_use_dy_live_pro", v9_1.getBoolean("app_use_dy_live_pro", 0)));
            v0.g0(v9_1.getInt("app_dy_verify_timeout", v0.l()));
            v0.u0((((float) v9_1.getInt("app_mic_volume", ((int) (v0.x() * ((float) 100))))) / 1120403456));
            v0.n0(v9_1.getInt("app_green_min", v0.t()));
            v0.m0(v9_1.getInt("app_green_max", v0.s()));
            v0.l0(v9_1.getInt("app_green_level", v0.r()));
            v0.j0(v9_1.getBoolean("app_enable_resolution_hook", v0.o()));
            v0.o0(v8_4.getInt("app_bitrate_level", v9_1.getInt("app_bitrate_level", v0.u())));
            v8_4.putInt("app_bitrate_level", v0.u());
            int v1_16 = v8_4.getInt("app_max_bitrate_multiplier", 150);
            if ((100 > v1_16) || (v1_16 >= 401)) {
                v4_7 = 4609434218613702656;
            } else {
                v4_7 = (((double) v1_16) / 4636737291354636288);
            }
            v0.t0(v4_7);
            v0.A0(v9_1.getBoolean("app_use_portraitor_first", v0.E()));
            v0.Y(v9_1.getBoolean("app_allow_direct_play_mode", v0.H()));
            v0.Z(v8_4.getBoolean("app_auto_close_live_stream", v9_1.getBoolean("app_auto_close_live_stream", v0.I())));
            v8_4.putBoolean("app_auto_close_live_stream", v0.I());
            v0.z0(v8_4.getBoolean("app_use_new_interaction", v9_1.getBoolean("app_use_new_interaction", v0.D())));
            v8_4.putBoolean("app_use_new_interaction", v0.D());
            v0.B0(v8_4.getBoolean("app_wx_video_digital_human_scheduled_broadcast", v9_1.getBoolean("app_wx_video_digital_human_scheduled_broadcast", v0.F())));
            v8_4.putBoolean("app_wx_video_digital_human_scheduled_broadcast", v0.F());
            v0.k0(v8_4.getBoolean("app_enable_live_probe", 0));
            v0.h0(v8_4.getBoolean("app_enable_av_sync_auto", 1));
            String v9_9 = android.os.Build.MODEL;
            String v4_15 = new StringBuilder();
            v4_15.append("app_avsync_baseline_");
            v4_15.append(v9_9);
            v0.b0(v8_4.getInt(v4_15.toString(), 100));
            v0.c0(v8_4.getInt("app_avsync_load_inject", 0));
            v0.i0(v8_4.getBoolean("app_avsync_enable_autocal", 1));
            int v2_5 = new StringBuilder();
            v2_5.append("app_avsync_anchor_");
            v2_5.append(v9_9);
            v0.a0(v8_4.getInt(v2_5.toString(), -2147483648));
            v0.q0(((long) v8_4.getInt("app_live_probe_pixel_interval", 5000)));
            v0.r0(((long) v8_4.getInt("app_live_probe_shot_interval", 60000)));
            com.yunke.base.probe.k.a.d(1);
            com.yunke.api.home.UserConfigSyncManager.a.p();
            return kotlin.l.a;
        }
    }
}
