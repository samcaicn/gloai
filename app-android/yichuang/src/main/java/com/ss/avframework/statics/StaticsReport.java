package com.ss.avframework.statics;

import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class StaticsReport extends TEBundle {
    public double c() {
        return c("estream_venc_real_fps");
    }

    public double d() {
        return c("estream_venc_real_bps");
    }

    public double e() {
        return c("estream_transport_real_fps");
    }

    public double f() {
        return c("estream_transport_real_bps");
    }

    public double g() {
        return c("estream_aenc_real_bps");
    }

    public double h() {
        return c("vsourc_deliver_fps");
    }

    public double i() {
        return c("vsourc_drop_fps");
    }

    public double j() {
        return c("estream_transport_package_delay");
    }

    public double k() {
        return c("estream_transport_duration");
    }

    public double l() {
        return c("estream_video_drop_count");
    }

    public double m() {
        return c("estream_transport_video_drop_count");
    }

    public int n() {
        return a("estream_audio_stream_db");
    }

    public int o() {
        return a("estream_video_enc_psnr_key_frame");
    }

    public int p() {
        return a("estream_video_enc_psnr_no_key_frame");
    }

    public int q() {
        return a("cost_capture_to_effect");
    }

    public int r() {
        return a("cost_capture_pure_effect");
    }

    public int s() {
        return a("cost_effect_to_encode");
    }

    public int t() {
        return a("cost_capture_pure_encode");
    }

    public int u() {
        return a("cost_capture_encode_to_send");
    }

    public String v() {
        return String.format("[%d, %d, %d, %d, %d]", Integer.valueOf(q()), Integer.valueOf(r()), Integer.valueOf(s()), Integer.valueOf(t()), Integer.valueOf(u()));
    }
}
