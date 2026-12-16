package com.ss.avframework.livestreamv2;

import com.ss.avframework.statics.StaticsReport;

/* compiled from: LiveStreamReport.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class j extends StaticsReport {
    public void b(long j) {
        a("trans_adjust_bps", j);
    }

    public void a(double d2) {
        a("video_mixer_cost_time_per_frame_ms", d2);
    }

    public void b(double d2) {
        a("audio_mixer_cost_time_per_frame_ms", d2);
    }

    public double b() {
        return c("mini_game_render_fps");
    }

    public void c(double d2) {
        a("mini_game_render_fps", d2);
    }

    public void a(int i) {
        a("adm_mic_rec_db", i);
    }
}
