package com.yunke.api.home;
public final class e {
    public static final com.yunke.api.home.e a;

    static e()
    {
        com.yunke.api.home.e.a = new com.yunke.api.home.e();
        return;
    }

    private e()
    {
        return;
    }

    public final void A(int p3)
    {
        if (p3 > null) {
            this.i().putInt("app_last_uplink_kbps", p3);
            this.i().putLong("app_last_uplink_ts", System.currentTimeMillis());
        }
        return;
    }

    public final void B(boolean p2)
    {
        this.i().putBoolean("app_use_dy_live_pro", p2);
        return;
    }

    public final void C(boolean p2)
    {
        this.i().putBoolean("app_use_new_interaction", p2);
        return;
    }

    public final void D(boolean p2)
    {
        this.i().putBoolean("app_wx_video_auto_human_verify", p2);
        return;
    }

    public final void E(boolean p2)
    {
        this.i().putBoolean("app_wx_video_digital_human_scheduled_broadcast", p2);
        return;
    }

    public final boolean F(String p2)
    {
        return com.yunke.api.home.d.a.e(p2, this.f());
    }

    public final boolean G(String p2)
    {
        return com.yunke.api.home.c.a.d(p2, this.e());
    }

    public final String a()
    {
        String v2_4 = this.i().getString("app_device_tier_hint", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getString(...)");
        String v2_3 = kotlin.text.StringsKt__StringsKt.T0(v2_4).toString().toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "toUpperCase(...)");
        return v2_3;
    }

    public final int b()
    {
        return this.i().getInt("app_bitrate_level", 0);
    }

    public final double c()
    {
        int v4_2 = this.i().getInt("app_max_bitrate_multiplier", 150);
        if ((100 > v4_2) || (v4_2 >= 401)) {
            return 4609434218613702656;
        } else {
            return (((double) v4_2) / 4636737291354636288);
        }
    }

    public final int d()
    {
        int v2_2 = this.i().getInt("app_dy_target_fps", 0);
        if ((20 > v2_2) || (v2_2 >= 31)) {
            return 0;
        } else {
            return v2_2;
        }
    }

    public final java.util.List e()
    {
        java.util.List v2_3 = this.i().getString("home_ignore_barrage_nicknames", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getString(...)");
        return com.yunke.api.home.c.a.b(v2_3);
    }

    public final java.util.List f()
    {
        java.util.List v2_3 = this.i().getString("home_ignore_barrage_words", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getString(...)");
        return com.yunke.api.home.d.a.c(v2_3);
    }

    public final int g()
    {
        int v0_1 = this.i().getInt("app_last_uplink_kbps", 0);
        if (v0_1 > 0) {
            long v5_0 = this.i().getLong("app_last_uplink_ts", 0);
            if ((v5_0 <= 0) || ((System.currentTimeMillis() - v5_0) > 600000)) {
                return 0;
            } else {
                return v0_1;
            }
        } else {
            return 0;
        }
    }

    public final int h()
    {
        return kotlin.ranges.a.d(this.i().getInt("app_shop_car_changed_delay", 90), 40);
    }

    public final y.d i()
    {
        return com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().c();
    }

    public final String j()
    {
        String v2_2 = this.i().getString("app_uplink_probe_url", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
        return v2_2;
    }

    public final boolean k()
    {
        return this.i().getBoolean("app_auto_close_live_stream", 1);
    }

    public final boolean l()
    {
        return this.i().getBoolean("app_dy_speaker_output", 1);
    }

    public final boolean m()
    {
        return this.i().getBoolean("app_enable_quality_gate", 1);
    }

    public final boolean n()
    {
        return this.i().getBoolean("home_script_live_enabled", 0);
    }

    public final boolean o()
    {
        return this.i().getBoolean("app_use_dy_live_pro", 0);
    }

    public final boolean p()
    {
        return this.i().getBoolean("app_use_new_interaction", 0);
    }

    public final boolean q()
    {
        return this.i().getBoolean("app_enable_vbr_patch", 0);
    }

    public final boolean r()
    {
        return this.i().getBoolean("app_wx_video_auto_human_verify", 0);
    }

    public final boolean s()
    {
        return this.i().getBoolean("app_wx_video_digital_human_scheduled_broadcast", 1);
    }

    public final void t(boolean p2)
    {
        this.i().putBoolean("app_auto_close_live_stream", p2);
        return;
    }

    public final void u(int p3)
    {
        this.i().putInt("app_bitrate_level", kotlin.ranges.a.l(p3, -1, 4));
        return;
    }

    public final void v(boolean p2)
    {
        this.i().putBoolean("app_dy_speaker_output", p2);
        return;
    }

    public final void w(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "nicknames");
        this.i().putString("home_ignore_barrage_nicknames", com.yunke.api.home.c.a.c(p2));
        return;
    }

    public final void x(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "words");
        this.i().putString("home_ignore_barrage_words", com.yunke.api.home.d.a.d(p2));
        return;
    }

    public final void y(boolean p2)
    {
        this.i().putBoolean("home_script_live_enabled", p2);
        return;
    }

    public final void z(int p2)
    {
        this.i().putInt("app_shop_car_changed_delay", kotlin.ranges.a.d(p2, 40));
        return;
    }
}
