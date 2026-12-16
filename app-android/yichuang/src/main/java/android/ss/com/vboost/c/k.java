package android.ss.com.vboost.c;

import android.ss.com.vboost.CapabilityType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RegulationManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private static final String f113a = "k";

    /* renamed from: b, reason: collision with root package name */
    private Map<CapabilityType, Object> f114b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private Map<CapabilityType, Object> f115c = new HashMap();

    public static k a() {
        return a.f116a;
    }

    /* compiled from: RegulationManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final k f116a = new k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T extends Map> void a(g gVar, CapabilityType capabilityType, T t) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(t, Map.class, "com.byted.broadcast.lite");
        if (g.VENDOR == gVar) {
            this.f114b.put(capabilityType, map);
        } else {
            this.f115c.put(capabilityType, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T extends Map> T a(g gVar, CapabilityType capabilityType) {
        if (g.VENDOR == gVar) {
            return (T) ZeusTransformUtils.preCheckCast(this.f114b.get(capabilityType), Map.class, "com.byted.broadcast.lite");
        }
        return (T) ZeusTransformUtils.preCheckCast(this.f115c.get(capabilityType), Map.class, "com.byted.broadcast.lite");
    }
}
