package com.lynx.tasm.behavior.c_.a_;

import android.os.ConditionVariable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.c_.c;
import com.lynx.tasm.behavior.c_.d;
import com.lynx.tasm.behavior.c_.m;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.n;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: UIOperationQueueAsyncRender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends com.lynx.tasm.behavior.c_.a_.a {
    private final List<m> b;
    private final Map<m.a, m> c;
    private final ConditionVariable d;
    private final ConditionVariable e;
    private int f;

    /* compiled from: UIOperationQueueAsyncRender.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    protected static class a extends LinkedHashMap<m.a, m> {
        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public /* synthetic */ Object put(Object obj, Object obj2) {
            return a((m.a) ZeusTransformUtils.preCheckCast(obj, m.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (m) ZeusTransformUtils.preCheckCast(obj2, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public m a(m.a aVar, m mVar) {
            m mVar2 = (m) ZeusTransformUtils.preCheckCast(super.put(aVar, mVar), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (mVar2 != null) {
                mVar.a(mVar2);
            }
            return mVar2;
        }
    }

    public b(com.lynx.tasm.behavior.m mVar) {
        super(mVar, true);
        this.b = new ArrayList();
        this.c = new a();
        this.d = new ConditionVariable();
        this.e = new ConditionVariable();
        this.f = 0;
    }

    @Override // com.lynx.tasm.behavior.c_.a_.a
    public void a(m mVar) {
        this.b.add(mVar);
        if (ZeusTransformUtils.instanceOf(mVar, d.class)) {
            this.f = 1;
        } else if (ZeusTransformUtils.instanceOf(mVar, c.class)) {
            this.f = 2;
        }
    }

    @Override // com.lynx.tasm.behavior.c_.a_.a
    public void c() {
        if (k.a()) {
            f();
        } else {
            e();
        }
    }

    private void e() {
        synchronized (this.c) {
            Iterator<m> it = this.b.iterator();
            while (it.hasNext()) {
                m mVar = (m) ZeusTransformUtils.preCheckCast(it.next(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c.put(mVar.a(), mVar);
            }
            this.b.clear();
        }
        int i = this.f;
        if (i == 1) {
            this.e.open();
        } else if (i == 2) {
            this.d.open();
        }
        k.a(new Runnable() { // from class: com.lynx.tasm.behavior.c_.a_.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.b()) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                b.this.g();
                b.this.a(new n.a(false, currentTimeMillis, System.currentTimeMillis()));
            }
        });
    }

    private void f() {
        if (b() || this.f == 3) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        TraceEvent.a("UIOperationQueueAsyncRender.flush.waitTASM");
        if (!this.e.block(100L)) {
            LLog.e("lynx_UIOperationQueueAsyncRender", "flush on ui thread failed, wait tasm finish timeout");
        }
        TraceEvent.b("UIOperationQueueAsyncRender.flush.waitTASM");
        g();
        TraceEvent.a("UIOperationQueueAsyncRender.flush.waitLayout");
        if (!this.d.block(100L)) {
            LLog.e("lynx_UIOperationQueueAsyncRender", "flush on ui thread failed, wait layout finish timeout");
        }
        TraceEvent.b("UIOperationQueueAsyncRender.flush.waitLayout");
        g();
        a(new n.a(true, currentTimeMillis, System.currentTimeMillis()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        TraceEvent.a("UIOperationQueueAsyncRender.flush");
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            Iterator<m> it = this.c.values().iterator();
            while (it.hasNext()) {
                arrayList.add((m) ZeusTransformUtils.preCheckCast(it.next(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.c.clear();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m mVar = (m) ZeusTransformUtils.preCheckCast(it2.next(), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            mVar.b(this.a);
            if (ZeusTransformUtils.instanceOf(mVar, c.class)) {
                this.f = 3;
            }
        }
        TraceEvent.b("UIOperationQueueAsyncRender.flush");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(n.a aVar) {
        ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f().a(aVar);
    }

    @Override // com.lynx.tasm.behavior.c_.a_.a
    public void d() {
        this.f = 0;
        this.e.close();
        this.d.close();
    }
}
