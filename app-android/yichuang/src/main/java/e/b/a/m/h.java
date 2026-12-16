package e.b.a.m;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: EventObserverHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class h {
    public static volatile h b;
    public final CopyOnWriteArraySet<Object> a = new CopyOnWriteArraySet<>();

    public static h a() {
        if (b == null) {
            synchronized (h.class) {
                if (b == null) {
                    b = new h();
                }
            }
        }
        return b;
    }

    public void b(@NonNull String str, @NonNull String str2, String str3, long j, long j2, String str4) {
        Iterator<Object> it = this.a.iterator();
        while (it.hasNext()) {
            ((h) it.next()).b(str, str2, str3, j, j2, str4);
        }
    }

    public void c(@NonNull String str, @Nullable JSONObject jSONObject) {
        Iterator<Object> it = this.a.iterator();
        while (it.hasNext()) {
            ((h) it.next()).c(str, jSONObject);
        }
    }
}
