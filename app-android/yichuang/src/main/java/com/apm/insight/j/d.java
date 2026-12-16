package com.apm.insight.j;

import android.content.Context;
import android.os.Handler;
import com.apm.insight.l.q;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private List<a> f659a;

    private d(Handler handler, Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f659a = new ArrayList(3);
        if (com.apm.insight.l.a.b(context2)) {
            this.f659a.add(new c(handler, 0L, 15000L));
        }
    }

    public static d a(Handler handler, Context context) {
        return new d(handler, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public void a() {
        q.a((Object) ("[ScheduleTaskManager] execute, task size=" + this.f659a.size()));
        Iterator<a> it = this.f659a.iterator();
        while (it.hasNext()) {
            try {
                ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a();
            } catch (Throwable unused) {
            }
        }
    }
}
