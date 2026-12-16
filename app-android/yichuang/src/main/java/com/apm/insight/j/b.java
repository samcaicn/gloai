package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.g;
import com.apm.insight.runtime.q;
import com.apm.insight.runtime.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends a {

    /* renamed from: b, reason: collision with root package name */
    private static Runnable f657b = new Runnable() { // from class: com.apm.insight.j.b.1
        @Override // java.lang.Runnable
        public void run() {
            q.b().a().removeCallbacks(this);
            q.b().a(new b(q.b().a(), 0L, 30000L, (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private Context f658a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Handler handler, long j, long j2, Context context) {
        super(handler, j, j2);
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f658a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public static void d() {
        q.b().a(f657b, 100L);
    }

    @Override // java.lang.Runnable
    public void run() {
        Map<String, Object> map;
        try {
            map = g.a().b();
        } catch (Throwable unused) {
            map = null;
        }
        try {
            t.a().a(map, com.apm.insight.entity.b.b());
        } catch (Throwable unused2) {
        }
    }
}
