package ca.da.ca.ja;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: DataObserverHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b implements com.apm.applog.b {

    /* renamed from: b, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, b> f374b = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<com.apm.applog.b> f375a = new CopyOnWriteArraySet<>();

    public static b a(String str) {
        b bVar = (b) ZeusTransformUtils.preCheckCast(f374b.get(str), b.class, "com.byted.broadcast.lite");
        if (bVar == null) {
            synchronized (b.class) {
                bVar = new b();
                f374b.put(str, bVar);
            }
        }
        return bVar;
    }

    public void b(com.apm.applog.b bVar) {
        com.apm.applog.b bVar2 = (com.apm.applog.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.apm.applog.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.f375a.remove(bVar2);
        }
    }

    @Override // com.apm.applog.b
    public void onAbVidsChange(String str, String str2) {
        Iterator<com.apm.applog.b> it = this.f375a.iterator();
        while (it.hasNext()) {
            ((com.apm.applog.b) ZeusTransformUtils.preCheckCast(it.next(), com.apm.applog.b.class, "com.byted.broadcast.lite")).onAbVidsChange(str, str2);
        }
    }

    @Override // com.apm.applog.b
    public void onIdLoaded(String str, String str2, String str3) {
        Iterator<com.apm.applog.b> it = this.f375a.iterator();
        while (it.hasNext()) {
            ((com.apm.applog.b) ZeusTransformUtils.preCheckCast(it.next(), com.apm.applog.b.class, "com.byted.broadcast.lite")).onIdLoaded(str, str2, str3);
        }
    }

    @Override // com.apm.applog.b
    public void onRemoteAbConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<com.apm.applog.b> it = this.f375a.iterator();
        while (it.hasNext()) {
            ((com.apm.applog.b) ZeusTransformUtils.preCheckCast(it.next(), com.apm.applog.b.class, "com.byted.broadcast.lite")).onRemoteAbConfigGet(z, jSONObject);
        }
    }

    @Override // com.apm.applog.b
    public void onRemoteConfigGet(boolean z, JSONObject jSONObject) {
        Iterator<com.apm.applog.b> it = this.f375a.iterator();
        while (it.hasNext()) {
            ((com.apm.applog.b) ZeusTransformUtils.preCheckCast(it.next(), com.apm.applog.b.class, "com.byted.broadcast.lite")).onRemoteConfigGet(z, jSONObject);
        }
    }

    @Override // com.apm.applog.b
    public void onRemoteIdGet(boolean z, String str, String str2, String str3, String str4, String str5, String str6) {
        Iterator<com.apm.applog.b> it = this.f375a.iterator();
        while (it.hasNext()) {
            ((com.apm.applog.b) ZeusTransformUtils.preCheckCast(it.next(), com.apm.applog.b.class, "com.byted.broadcast.lite")).onRemoteIdGet(z, str, str2, str3, str4, str5, str6);
        }
    }

    public void a(com.apm.applog.b bVar) {
        com.apm.applog.b bVar2 = (com.apm.applog.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.apm.applog.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.f375a.add(bVar2);
        }
    }
}
