package glide.h_.b.a.b;

import android.content.Context;
import glide.h_.b.a.b.j.f;
import java.util.LinkedList;
import org.json.JSONObject;

/* compiled from: MonitorManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements glide.h_.b.a.b.i.b {
    public c a;

    /* renamed from: d, reason: collision with root package name */
    public String f1315d;
    public final LinkedList<glide.h_.b.a.b.g.a> b = new LinkedList<>();

    /* renamed from: c, reason: collision with root package name */
    public long f1314c = 0;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1316e = false;

    public e(Context context, String str) {
        this.a = c.d(context);
        this.f1315d = str;
    }

    public void a() {
        glide.h_.b.a.b.i.a.a().b(this);
    }

    public void b(glide.h_.b.a.b.g.a aVar) {
        if (this.b.size() >= 200) {
            e(System.currentTimeMillis(), true);
        }
        this.b.add(aVar);
    }

    public void c(String str, String str2, JSONObject jSONObject) {
        if (this.f1316e || jSONObject == null) {
            return;
        }
        b(new glide.h_.b.a.b.g.a(this.f1315d, str, str2, jSONObject.toString(), System.currentTimeMillis()));
    }

    public void d(boolean z) {
        this.f1316e = z;
    }

    public boolean e(long j, boolean z) {
        LinkedList linkedList;
        int size = this.b.size();
        if (size <= 0) {
            return false;
        }
        if (!z && size < 5 && j - this.f1314c <= 120000) {
            return false;
        }
        this.f1314c = j;
        synchronized (this.b) {
            linkedList = new LinkedList(this.b);
            this.b.clear();
        }
        if (glide.b(linkedList)) {
            return true;
        }
        try {
            this.a.i(this.f1315d, linkedList);
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public void f() {
        synchronized (this.b) {
            this.b.clear();
        }
    }

    @Override // glide.h_.b.a.b.i.b
    public void onTimeEvent(long j) {
        if (this.f1316e) {
            return;
        }
        e(j, false);
    }
}
