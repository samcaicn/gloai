package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.g;
import com.apm.insight.l.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f591a;

    /* renamed from: b, reason: collision with root package name */
    private com.apm.insight.e.b.b f592b;

    /* renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f593c;

    private a() {
    }

    public static a a() {
        if (f591a == null) {
            synchronized (a.class) {
                if (f591a == null) {
                    f591a = new a();
                }
            }
        }
        return f591a;
    }

    private void b() {
        if (this.f592b == null) {
            a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        }
    }

    public synchronized void a(Context context) {
        try {
            this.f593c = new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getWritableDatabase();
        } catch (Throwable th) {
            q.b(th);
        }
        this.f592b = new com.apm.insight.e.b.b();
    }

    public synchronized void a(com.apm.insight.e.a.a aVar) {
        b();
        com.apm.insight.e.b.b bVar = this.f592b;
        if (bVar != null) {
            bVar.a2(this.f593c, aVar);
        }
    }

    public synchronized boolean a(String str) {
        b();
        com.apm.insight.e.b.b bVar = this.f592b;
        if (bVar == null) {
            return false;
        }
        return bVar.a(this.f593c, str);
    }
}
