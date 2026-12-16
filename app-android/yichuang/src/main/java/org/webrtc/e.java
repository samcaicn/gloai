package org.webrtc;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.FloatBuffer;

/* compiled from: GlGenericDrawer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class e {
    private static final FloatBuffer a = i.a(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
    private static final FloatBuffer b = i.a(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private g f1814d;

    /* compiled from: GlGenericDrawer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        OES,
        RGB,
        YUV;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    public void a() {
        g gVar = this.f1814d;
        if (gVar != null) {
            gVar.a();
            this.f1814d = null;
            this.c = null;
        }
    }
}
