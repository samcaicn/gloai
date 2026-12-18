package com.lynx.tasm;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TemplateData {
    private long a;
    private Map<String, Object> b;
    private Map<String, Object> c;
    private String d;
    private volatile boolean e;
    private boolean f;

    private static native long nativeClone(long j);

    private static native ByteBuffer nativeGetData(long j);

    private static native void nativeMergeTemplateData(long j, long j2);

    private static native long nativeParseData(ByteBuffer byteBuffer, int i);

    private static native long nativeParseStringData(String str);

    private static native void nativeReleaseData(long j);

    private static native void nativeUpdateData(long j, ByteBuffer byteBuffer, int i);

    @Deprecated
    public static TemplateData a(Map<String, Object> map) {
        ByteBuffer a;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TraceEvent.a("TemplateRender.FromMap");
        if (i() && map2 != null && (a = com.lynx.tasm.a_.a.a.a(map2)) != null && a.position() > 0) {
            long nativeParseData = nativeParseData(a, a.position());
            TraceEvent.b("TemplateRender.FromMap");
            return new TemplateData(nativeParseData, map2);
        }
        TraceEvent.b("TemplateRender.FromMap");
        return new TemplateData(0L, null);
    }

    public static TemplateData a(String str) {
        TemplateData templateData;
        TraceEvent.a("TemplateRender.FromString");
        if (i() && !TextUtils.isEmpty(str)) {
            templateData = new TemplateData(nativeParseStringData(str), null);
        } else {
            templateData = new TemplateData(0L, null);
        }
        TraceEvent.b("TemplateRender.FromString");
        return templateData;
    }

    public long a() {
        return this.a;
    }

    public void a(TemplateData templateData) {
        if (templateData == null) {
            return;
        }
        if (this.f) {
            LLog.d("Lynx", "can not update readOnly TemplateData");
            return;
        }
        h();
        templateData.b();
        if (templateData.a() != 0) {
            nativeMergeTemplateData(a(), templateData.a());
        }
    }

    private void h() {
        if (this.b == null) {
            this.b = this.e ? new com.lynx.tasm.a_.b<>() : new HashMap<>();
        }
        if (this.c == null) {
            this.c = this.e ? new com.lynx.tasm.a_.b<>() : new HashMap<>();
        }
    }

    public void b() {
        if (this.a == 0) {
            ByteBuffer a = com.lynx.tasm.a_.a.a.a(this.b);
            if (a == null || a.position() <= 0) {
                return;
            }
            this.a = nativeParseData(a, a.position());
            return;
        }
        Map<String, Object> map = this.c;
        if (map == null || map.size() == 0 || this.b == null) {
            return;
        }
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a(this.c);
        this.b.putAll(this.c);
        this.c.clear();
        long j = this.a;
        if (j == 0) {
            LLog.e("TemplateData", "mNative Data is null");
        } else {
            if (a2 == null || j == 0) {
                return;
            }
            nativeUpdateData(j, a2, a2.position());
        }
    }

    public void finalize() {
        c();
    }

    public void c() {
        if (i()) {
            long j = this.a;
            if (j != 0) {
                a(j);
            }
        }
    }

    private TemplateData(long j, Map<String, Object> map) {
        Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = false;
        LynxEnv.e();
        this.a = j;
        this.d = null;
        if (j != 0) {
            this.b = map2;
        }
    }

    private static boolean i() {
        return LynxEnv.e().u();
    }

    private void a(long j) {
        nativeReleaseData(j);
    }

    public void b(String str) {
        this.d = str;
    }

    public String d() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TemplateData e() {
        b();
        TemplateData templateData = new TemplateData(nativeClone(this.a), null);
        templateData.d = this.d;
        templateData.f = this.f;
        templateData.e = this.e;
        return templateData;
    }

    public void f() {
        this.f = true;
    }

    public boolean g() {
        return this.f;
    }
}
