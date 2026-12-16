package com.lynx.tasm.behavior.ui.list;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: AppearEventCourierImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b implements d {
    private final com.lynx.tasm.c a;
    private final Handler b;
    private RunnableC0157b c;
    private LinkedList<a> d;
    private LinkedList<a> e;

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a() {
    }

    public b(com.lynx.tasm.c cVar) {
        this.a = cVar;
        Handler handler = new Handler(Looper.getMainLooper());
        this.b = handler;
        this.e = new LinkedList<>();
        this.d = new LinkedList<>();
        RunnableC0157b runnableC0157b = new RunnableC0157b(this);
        this.c = runnableC0157b;
        handler.postDelayed(runnableC0157b, 500);
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a(h hVar) {
        if (UIList.f) {
            LLog.c("UIList", "onNodeAppear " + hVar.getLayoutPosition());
        }
        this.e.push(new a(hVar, "nodeappear"));
        c();
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void b(h hVar) {
        if (UIList.f) {
            LLog.c("UIList", "onNodeDisappear " + hVar.getLayoutPosition());
        }
        this.e.push(new a(hVar, "nodedisappear"));
        c();
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void c(h hVar) {
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.a == hVar) {
                aVar.d = hVar.b().a();
            }
        }
        Iterator<a> it2 = this.e.iterator();
        while (it2.hasNext()) {
            a aVar2 = (a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar2.a == hVar) {
                aVar2.d = hVar.b().a();
            }
        }
    }

    private boolean a(a aVar, a aVar2) {
        if (aVar.d == null && aVar2.d == null) {
            return aVar.c == aVar2.c;
        }
        return TextUtils.equals(aVar.d, aVar2.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        boolean z;
        this.c = null;
        if (UIList.f) {
            LLog.c("UIList", "Courier flush pending " + this.e.size() + " " + Arrays.toString(this.e.toArray()) + " flushing " + this.d.size() + " " + Arrays.toString(this.d.toArray()));
        }
        while (this.d.size() > 0) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(this.d.removeFirst(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (aVar.a()) {
                boolean z2 = false;
                Iterator<a> it = this.d.iterator();
                while (true) {
                    z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    a aVar2 = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (a(aVar, aVar2)) {
                        this.d.remove(aVar2);
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    Iterator<a> it2 = this.e.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = z2;
                            break;
                        }
                        a aVar3 = (a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (a(aVar, aVar3)) {
                            this.e.remove(aVar3);
                            break;
                        }
                    }
                    if (!z && aVar.b()) {
                        a(aVar);
                    }
                }
            }
        }
        this.d = this.e;
        this.e = new LinkedList<>();
        if (this.d.size() > 0) {
            c();
        }
    }

    private void c() {
        if (this.c != null) {
            return;
        }
        RunnableC0157b runnableC0157b = new RunnableC0157b(this);
        this.c = runnableC0157b;
        this.b.postDelayed(runnableC0157b, 50);
    }

    private void a(a aVar) {
        UIComponent b = aVar.a.b();
        if (b == null) {
            return;
        }
        if (UIList.f) {
            LLog.c("UIList", "sendNodeEvent " + aVar.b + "  " + aVar.c + " " + aVar.d);
        }
        com.lynx.tasm.b.g a2 = com.lynx.tasm.b.g.a(b.getSign(), aVar.b);
        a2.a("position", Integer.valueOf(aVar.c));
        a2.a(Api.KEY_ENCRYPT_RESP_KEY, aVar.d);
        this.a.a(a2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppearEventCourierImpl.java */
    /* renamed from: com.lynx.tasm.behavior.ui.list.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class RunnableC0157b implements Runnable {
        WeakReference<b> a;

        public RunnableC0157b(b bVar) {
            this.a = new WeakReference<>(bVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = (b) ZeusTransformUtils.preCheckCast(this.a.get(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar == null) {
                return;
            }
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppearEventCourierImpl.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        h a;
        String b;
        int c;
        String d;

        public a(h hVar, String str) {
            this.a = hVar;
            this.b = str;
            this.c = hVar.getLayoutPosition();
            if (hVar.b() != null) {
                this.d = hVar.b().a();
            }
        }

        boolean a() {
            return (this.a.b() == null || this.b == null) ? false : true;
        }

        boolean b() {
            UIComponent b;
            if (!a() || (b = this.a.b()) == null || b.getEvents() == null) {
                return false;
            }
            return b.getEvents().containsKey(this.b);
        }

        public String toString() {
            return "{type='" + this.b + "', position=" + this.c + ", key='" + this.d + "'}";
        }
    }
}
