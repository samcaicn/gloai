package ca.da.ca.ja;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: EventObserverHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h implements ca.da.ca.b {

    /* renamed from: b, reason: collision with root package name */
    public static volatile h f382b;

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<ca.da.ca.b> f383a = new CopyOnWriteArraySet<>();

    public static h a() {
        if (f382b == null) {
            synchronized (h.class) {
                if (f382b == null) {
                    f382b = new h();
                }
            }
        }
        return f382b;
    }

    public void b(ca.da.ca.b bVar) {
        ca.da.ca.b bVar2 = (ca.da.ca.b) ZeusTransformUtils.wrapperContextForParams(bVar, ca.da.ca.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.f383a.remove(bVar2);
        }
    }

    public void a(String str, String str2, String str3, long j, long j2, String str4) {
        Iterator<ca.da.ca.b> it = this.f383a.iterator();
        while (it.hasNext()) {
            ((h) ZeusTransformUtils.preCheckCast(it.next(), h.class, "com.byted.broadcast.lite")).a(str, str2, str3, j, j2, str4);
        }
    }

    public void a(String str, JSONObject jSONObject) {
        Iterator<ca.da.ca.b> it = this.f383a.iterator();
        while (it.hasNext()) {
            ((h) ZeusTransformUtils.preCheckCast(it.next(), h.class, "com.byted.broadcast.lite")).a(str, jSONObject);
        }
    }

    public void a(ca.da.ca.b bVar) {
        ca.da.ca.b bVar2 = (ca.da.ca.b) ZeusTransformUtils.wrapperContextForParams(bVar, ca.da.ca.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null) {
            this.f383a.add(bVar2);
        }
    }
}
