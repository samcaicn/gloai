package ca.da.ca.ja;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: SessionObserverHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class q implements ca.da.ca.h {

    /* renamed from: b, reason: collision with root package name */
    public static volatile q f392b;

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet<ca.da.ca.h> f393a = new CopyOnWriteArraySet<>();

    public static q a() {
        if (f392b == null) {
            synchronized (q.class) {
                f392b = new q();
            }
        }
        return f392b;
    }

    public void b(ca.da.ca.h hVar) {
        ca.da.ca.h hVar2 = (ca.da.ca.h) ZeusTransformUtils.wrapperContextForParams(hVar, ca.da.ca.h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            this.f393a.remove(hVar2);
        }
    }

    public void a(long j, String str) {
        Iterator<ca.da.ca.h> it = this.f393a.iterator();
        while (it.hasNext()) {
            ((q) ZeusTransformUtils.preCheckCast(it.next(), q.class, "com.byted.broadcast.lite")).a(j, str);
        }
    }

    public void a(long j, String str, JSONObject jSONObject) {
        Iterator<ca.da.ca.h> it = this.f393a.iterator();
        while (it.hasNext()) {
            ((q) ZeusTransformUtils.preCheckCast(it.next(), q.class, "com.byted.broadcast.lite")).a(j, str, jSONObject);
        }
    }

    public void a(ca.da.ca.h hVar) {
        ca.da.ca.h hVar2 = (ca.da.ca.h) ZeusTransformUtils.wrapperContextForParams(hVar, ca.da.ca.h.class, "com.byted.broadcast.lite");
        if (hVar2 != null) {
            this.f393a.add(hVar2);
        }
    }
}
