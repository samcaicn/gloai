package com.ss.avframework.livestreamv2.c_;

import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Client.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface b {

    /* compiled from: Client.java */
    /* renamed from: com.ss.avframework.livestreamv2.c_.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0028b {
    }

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c {
    }

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface d {
        void a(b bVar);

        void a(b bVar, boolean z, int i, int i2);

        void b(b bVar);
    }

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface e {
        void a(b bVar, int i, long j, Exception exc);

        void a(b bVar, int i, long j, Object... objArr);
    }

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface g {
        String a(int i, int i2, List<com.ss.avframework.livestreamv2.c_.b_.e_.c> list);
    }

    void a();

    void a(d dVar);

    void a(e eVar);

    void a(a.e eVar);

    void a(String str);

    void a(String str, boolean z);

    void a(JSONObject jSONObject, a aVar);

    @Deprecated
    void a(boolean z);

    void b();

    void b(String str);

    void b(String str, boolean z);

    void b(boolean z);

    void c();

    void c(String str);

    void c(boolean z);

    void d();

    void d(boolean z);

    void e();

    void f();

    void g();

    void h();

    void i();

    com.ss.avframework.livestreamv2.c_.b_.e_.a j();

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        DEFAULT_OCCUPY,
        METADATA,
        SEI,
        METADATA_SEI;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: Client.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum f {
        PERFORMANCE_PROFILE_LOW,
        PERFORMANCE_PROFILE_MID,
        PERFORMANCE_PROFILE_HIGH;

        public static f valueOf(String str) {
            return (f) ZeusTransformUtils.preCheckCast(Enum.valueOf(f.class, str), f.class, "com.byted.broadcast.lite");
        }
    }
}
