package com.ss.avframework.livestreamv2.c_;

import android.os.Handler;
import android.view.View;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.e;
import com.ss.avframework.livestreamv2.tinyjson.NumberInitializer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import org.json.JSONObject;

/* compiled from: LiveCore.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class j implements com.ss.avframework.livestreamv2.e {
    protected d a;

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface c extends e.f {
    }

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface d {
    }

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface e {
        void a(int i, int i2, int i3);

        void a(String str, Object obj);

        void a(JSONObject jSONObject, b bVar);
    }

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface f {
    }

    public abstract void a(int i, int i2, Object... objArr);

    public abstract void a(View view);

    public void a(e eVar) {
    }

    public void a(f fVar) {
    }

    public abstract void a(e.b bVar);

    public abstract void a(e.f fVar);

    public void b(boolean z) {
    }

    public abstract List<String> o();

    public abstract a p();

    public abstract AudioDeviceModule r();

    public abstract int s();

    public abstract com.ss.avframework.livestreamv2.c_.f t();

    public abstract com.ss.avframework.livestreamv2.c_.c u();

    public abstract com.ss.avframework.player.a v();

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends com.ss.avframework.livestreamv2.i {

        /* renamed from: g, reason: collision with root package name */
        private String f703g;
        private com.ss.avframework.effect.b h;

        /* renamed from: e, reason: collision with root package name */
        private boolean f701e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f702f = false;
        private InterfaceC0031a i = new InterfaceC0031a() { // from class: com.ss.avframework.livestreamv2.c_.j.a.1
            @Override // com.ss.avframework.livestreamv2.c_.j.a.InterfaceC0031a
            public void a(String str, JSONObject jSONObject) {
            }
        };
        private String j = "opensles";
        private String k = "opensles";
        private boolean l = false;

        /* compiled from: LiveCore.java */
        /* renamed from: com.ss.avframework.livestreamv2.c_.j$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public interface InterfaceC0031a {
            void a(String str, JSONObject jSONObject);
        }

        @Deprecated
        public a h(boolean z) {
            return this;
        }

        public com.ss.avframework.effect.b bR() {
            return this.h;
        }

        public a a(InterfaceC0031a interfaceC0031a) {
            this.i = (InterfaceC0031a) ZeusTransformUtils.wrapperContextForParams(interfaceC0031a, InterfaceC0031a.class, "com.byted.broadcast.lite");
            this.c = new com.ss.avframework.livestreamv2.f_.a() { // from class: com.ss.avframework.livestreamv2.c_.j.a.2
                @Override // com.ss.avframework.livestreamv2.f_.a
                public void a(JSONObject jSONObject) {
                    a.this.i.a("live_client_monitor_log", jSONObject);
                }
            };
            return this;
        }

        public InterfaceC0031a bS() {
            return this.i;
        }

        public boolean bT() {
            return A().aV;
        }

        public boolean bU() {
            return z().w;
        }

        public int bV() {
            return z().x;
        }

        public boolean bW() {
            return z().y;
        }

        public String i(boolean z) {
            com.ss.avframework.livestreamv2.sdkparams.e z2 = z();
            String str = z ? z2.z : z2.A;
            return AudioDeviceModule.a(str) ? str : z ? this.j : this.k;
        }

        public void a(int i, JSONObject jSONObject) {
            if (i == 0 || i == 1) {
                A().aR = i;
                A().aS = jSONObject;
            }
        }

        public int bX() {
            int i = A().aR;
            if (O() != 5) {
                return 0;
            }
            return A().aR;
        }

        public JSONObject bY() {
            return A().aS;
        }

        public boolean bZ() {
            return z().B;
        }

        @Override // com.ss.avframework.livestreamv2.i
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public a f(String str) {
            this.f703g = str;
            super.f(str);
            if (str != null && !str.isEmpty()) {
                if (B().f850e == null) {
                    try {
                        B().f850e = this.b.getJSONObject("PushBase").getJSONObject("mixOnClient");
                    } catch (Exception unused) {
                        AVLog.h("LiveCore", "Don't have a mixOnClient params");
                    }
                }
                GLThreadManager.b(z().q);
                com.ss.avframework.opengl.c.a(z().r);
                if (NumberInitializer.a(Integer.valueOf(A().bc))) {
                    GLThreadManager.a(A().bc);
                }
                if (NumberInitializer.a(Integer.valueOf(z().t))) {
                    AVLog.a(z().t);
                }
            }
            return this;
        }

        public j ca() {
            AVLog.b(5, "SDK_PARAMS", "sdkParams Params:" + aY(), null);
            AVLog.g("SDK_PARAMS", "sdkParams Params:" + aY());
            return new k(this);
        }

        public com.ss.avframework.livestreamv2.e b(Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, com.ss.avframework.effect.b bVar) {
            return super.a(handler, handler2, audioDeviceModule, (com.ss.avframework.effect.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.avframework.effect.b.class, "com.byted.broadcast.lite"));
        }
    }

    public final a q() {
        return p();
    }

    /* compiled from: LiveCore.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum b {
        DEFAULT_OCCUPY,
        METADATA,
        SEI,
        METADATA_SEI;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }
}
