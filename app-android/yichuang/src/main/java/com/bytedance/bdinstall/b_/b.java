package com.bytedance.bdinstall.b_;

import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.bdinstall.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: CallbackCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private final Object b = new Object();
    private final Object c = new Object();
    private final ConcurrentHashMap<Type, a> d = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<c, Object> a = new ConcurrentHashMap<>();
    private String e = null;

    public void a(String str) {
        this.e = str;
    }

    public <EVENT> void a(boolean z, com.bytedance.bdinstall.b_.a<EVENT> aVar) {
        com.bytedance.bdinstall.b_.a<EVENT> aVar2 = (com.bytedance.bdinstall.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.b_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null) {
            return;
        }
        Type type = ((ParameterizedType) ZeusTransformUtils.preCheckCast(aVar2.getClass().getGenericInterfaces()[0], ParameterizedType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getActualTypeArguments()[0];
        synchronized (this.b) {
            a aVar3 = (a) ZeusTransformUtils.preCheckCast(this.d.get(type), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar3 == null) {
                aVar3 = new a();
                this.d.put(type, aVar3);
            }
            aVar3.a(aVar2, this.c);
            if (ZeusTransformUtils.instanceOf(aVar2, c.class)) {
                this.a.put((c) ZeusTransformUtils.preCheckCast(aVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c);
            }
            if (z && aVar3.a != null) {
                a(aVar2, aVar3, aVar3.a);
            }
        }
    }

    private <EVENT> void a(com.bytedance.bdinstall.b_.a<EVENT> aVar, a aVar2, Object obj) {
        t.c(this.e, new Runnable(this, aVar2, (com.bytedance.bdinstall.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.b_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj) { // from class: com.bytedance.bdinstall.b_.b.1
            final /* synthetic */ a a;
            final /* synthetic */ com.bytedance.bdinstall.b_.a b;
            final /* synthetic */ Object c;
            final /* synthetic */ b d;

            {
                com.bytedance.bdinstall.b_.a aVar3 = (com.bytedance.bdinstall.b_.a) ZeusTransformUtils.wrapperContextForParams(r5, com.bytedance.bdinstall.b_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.d = this;
                this.b = aVar3;
                this.c = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<com.bytedance.bdinstall.b_.a> it = this.a.a().iterator();
                while (it.hasNext()) {
                    if (this.b == it.next()) {
                        this.b.a(this.c);
                        return;
                    }
                }
            }
        });
    }

    public void a(Object obj) {
        if (obj == null) {
            return;
        }
        synchronized (this.b) {
            c cVar = null;
            Iterator<c> it = this.a.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                c cVar2 = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (cVar2.a() == obj) {
                    cVar = cVar2;
                    break;
                }
            }
            if (cVar != null) {
                a(cVar);
                this.a.remove(cVar);
            }
        }
    }

    public <Event> void b(final Event event) {
        a aVar;
        if (Looper.myLooper() != t.a(this.e)) {
            t.c(this.e, new Runnable() { // from class: com.bytedance.bdinstall.b_.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.b(event);
                }
            });
            return;
        }
        synchronized (this.b) {
            aVar = (a) ZeusTransformUtils.preCheckCast(this.d.get(event.getClass()), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar == null) {
                aVar = new a();
                this.d.put(event.getClass(), aVar);
            }
        }
        aVar.a = event;
        Iterator<com.bytedance.bdinstall.b_.a> it = aVar.a().iterator();
        while (it.hasNext()) {
            com.bytedance.bdinstall.b_.a aVar2 = (com.bytedance.bdinstall.b_.a) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.bdinstall.b_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar2 != null) {
                aVar2.a(event);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CallbackCenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        Object a;
        ConcurrentHashMap<com.bytedance.bdinstall.b_.a, Object> b;

        private a() {
            this.b = new ConcurrentHashMap<>();
        }

        Set<com.bytedance.bdinstall.b_.a> a() {
            return this.b.keySet();
        }

        public void a(com.bytedance.bdinstall.b_.a aVar, Object obj) {
            this.b.put((com.bytedance.bdinstall.b_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.bdinstall.b_.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), obj);
        }
    }
}
