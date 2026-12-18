package com.ss.bytertc.engine;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RTCEngine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class e {
    protected static com.ss.bytertc.engine.f_.b a = new com.ss.bytertc.engine.f_.c();
    private static com.ss.bytertc.engine.d_.a b;

    public abstract void a(com.ss.bytertc.engine.live.b bVar);

    public abstract void a(com.ss.bytertc.engine.live.b bVar, com.ss.bytertc.engine.live.a aVar);

    public abstract void b();

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum f {
        RTC_SUBSCRIBE_MEDIA_TYPE_NONE,
        RTC_SUBSCRIBE_MEDIA_TYPE_AUDIO_ONLY,
        RTC_SUBSCRIBE_MEDIA_TYPE_VIDEO_ONLY,
        RTC_SUBSCRIBE_MEDIA_TYPE_AUDIO_AND_VIDEO;

        public static f valueOf(String str) {
            return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(f.class, str), f.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RTCEngine.java */
    /* renamed from: com.ss.bytertc.engine.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum EnumC0044e {
        RTC_PAUSE_RESUME_CONTROL_AUDIO,
        RTC_PAUSE_RESUME_CONTROL_VIDEO,
        RTC_PAUSE_RESUME_CONTROL_AUDIO_AND_VIDEO;

        public static EnumC0044e valueOf(String str) {
            return (EnumC0044e) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0044e.class, str), EnumC0044e.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum d {
        ENV_PRODUCT,
        ENV_BOE,
        ENV_TEST;

        public static d valueOf(String str) {
            return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum g {
        AUTO_SUBSCRIBE_MODE(0),
        MANUAL_SUBSCRIBE_MODE(1);

        private int c;

        public static g valueOf(String str) {
            return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, "com.byted.broadcast.lite");
        }

        g(int i) {
            this.c = 0;
            this.c = i;
        }

        public int a() {
            return this.c;
        }
    }

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum c {
        CLIENT_ROLE_BROADCASTER,
        CLIENT_ROLE_SILENT_AUDIENCE;

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        CHANNEL_PROFILE_COMMUNICATION,
        CHANNEL_PROFILE_LIVE_BROADCASTING,
        CHANNEL_PROFILE_GAME,
        CHANNEL_PROFILE_CLOUD_GAME,
        CHANNEL_PROFILE_LOW_LATENCY;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RTCEngine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        AUDIO_SCENARIO_MUSIC,
        AUDIO_SCENARIO_HIGHQUALITY_COMMUNICATION,
        AUDIO_SCENARIO_COMMUNICATION,
        AUDIO_SCENARIO_MEDIA,
        AUDIO_SCENARIO_GAME_STREAMING;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public static void a(com.ss.bytertc.engine.f_.b bVar) {
        com.ss.bytertc.engine.f_.b bVar2 = (com.ss.bytertc.engine.f_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.bytertc.engine.f_.b.class, "com.byted.broadcast.lite");
        com.ss.bytertc.engine.utils.c.b("RtcEngine", "set rtc native library loader" + bVar2);
        a = bVar2;
    }

    public static String a() {
        return com.ss.bytertc.engine.d_.a.h();
    }
}
