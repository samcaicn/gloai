package com.lynx.tasm.behavior.b_;

import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.Nullable;

/* compiled from: HeroTransitionManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private ConcurrentHashMap<String, WeakReference<View>> a = new ConcurrentHashMap<>();
    private WeakHashMap<LynxUI, com.lynx.tasm.animation.a> b = new WeakHashMap<>();
    private WeakHashMap<LynxUI, com.lynx.tasm.animation.a> c = new WeakHashMap<>();
    private WeakHashMap<LynxUI, com.lynx.tasm.animation.a> d = new WeakHashMap<>();
    private WeakHashMap<LynxUI, com.lynx.tasm.animation.a> e = new WeakHashMap<>();
    private WeakHashMap<LynxUI, String> f = new WeakHashMap<>();
    private volatile boolean g = true;

    /* compiled from: HeroTransitionManager.java */
    /* renamed from: com.lynx.tasm.behavior.b_.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0154b {
        void a();
    }

    /* compiled from: HeroTransitionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface c {
        void a();
    }

    public boolean a() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeroTransitionManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private static b a = new b();
    }

    public static b b() {
        return a.a;
    }

    public synchronized void a(LynxUI lynxUI, String str) {
        this.f.put(lynxUI, str);
    }

    @Nullable
    private View a(String str) {
        WeakReference weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(this.a.get(str), WeakReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (weakReference != null) {
            return (View) ZeusTransformUtils.preCheckCast(weakReference.get(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public synchronized View a(String str, LynxUI lynxUI) {
        View a2 = a(str);
        if (a2 == null) {
            Iterator<Map.Entry<LynxUI, String>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                LynxUI lynxUI2 = (LynxUI) ZeusTransformUtils.preCheckCast(entry.getKey(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (lynxUI != lynxUI2 && ((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).equals(str)) {
                    return lynxUI2.getView();
                }
            }
        }
        return a2;
    }

    public synchronized void a(LynxUI lynxUI, com.lynx.tasm.animation.a aVar) {
        this.c.put(lynxUI, aVar);
        lynxUI.setEnterAnim(aVar);
    }

    public synchronized void b(LynxUI lynxUI, com.lynx.tasm.animation.a aVar) {
        this.b.put(lynxUI, aVar);
        lynxUI.setExitAnim(aVar);
    }

    public synchronized void c(LynxUI lynxUI, com.lynx.tasm.animation.a aVar) {
        this.d.put(lynxUI, aVar);
        lynxUI.setResumeAnim(aVar);
    }

    public synchronized void d(LynxUI lynxUI, com.lynx.tasm.animation.a aVar) {
        this.e.put(lynxUI, aVar);
        lynxUI.setPauseAnim(aVar);
    }

    public void a(LynxView lynxView, InterfaceC0154b interfaceC0154b) {
        InterfaceC0154b interfaceC0154b2 = (InterfaceC0154b) ZeusTransformUtils.wrapperContextForParams(interfaceC0154b, InterfaceC0154b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<LynxUI> it = this.c.keySet().iterator();
        while (it.hasNext()) {
            LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(it.next(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a() == lynxView) {
                atomicInteger.incrementAndGet();
                lynxUI.execEnterAnim(new InterfaceC0154b(this, atomicInteger, interfaceC0154b2) { // from class: com.lynx.tasm.behavior.b_.b.1
                    final /* synthetic */ AtomicInteger a;
                    final /* synthetic */ InterfaceC0154b b;
                    final /* synthetic */ b c;

                    {
                        InterfaceC0154b interfaceC0154b3 = (InterfaceC0154b) ZeusTransformUtils.wrapperContextForParams(interfaceC0154b2, InterfaceC0154b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.b = interfaceC0154b3;
                    }

                    @Override // com.lynx.tasm.behavior.b_.b.InterfaceC0154b
                    public void a() {
                        InterfaceC0154b interfaceC0154b3;
                        if (this.a.decrementAndGet() != 0 || (interfaceC0154b3 = this.b) == null) {
                            return;
                        }
                        interfaceC0154b3.a();
                    }
                });
            }
        }
        if (atomicInteger.get() != 0 || interfaceC0154b2 == null) {
            return;
        }
        interfaceC0154b2.a();
    }

    public void a(LynxView lynxView, c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        AtomicInteger atomicInteger = new AtomicInteger(0);
        Iterator<LynxUI> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(it.next(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a() == lynxView) {
                atomicInteger.incrementAndGet();
                lynxUI.execExitAnim(new c(this, atomicInteger, cVar2) { // from class: com.lynx.tasm.behavior.b_.b.2
                    final /* synthetic */ AtomicInteger a;
                    final /* synthetic */ c b;
                    final /* synthetic */ b c;

                    {
                        c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar2, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        this.c = this;
                        this.b = cVar3;
                    }

                    @Override // com.lynx.tasm.behavior.b_.b.c
                    public void a() {
                        c cVar3;
                        if (this.a.decrementAndGet() != 0 || (cVar3 = this.b) == null) {
                            return;
                        }
                        cVar3.a();
                    }
                });
            }
        }
        if (atomicInteger.get() != 0 || cVar2 == null) {
            return;
        }
        cVar2.a();
    }

    public void a(LynxView lynxView) {
        Iterator<LynxUI> it = this.d.keySet().iterator();
        while (it.hasNext()) {
            LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(it.next(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lynxUI.getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a() == lynxView) {
                lynxUI.execResumeAnim();
            }
        }
    }

    public void b(LynxView lynxView) {
        a(this.f, lynxView);
        a(this.c, lynxView);
        a(this.b, lynxView);
        a(this.e, lynxView);
        a(this.d, lynxView);
    }

    private <T> void a(Map<LynxUI, T> map, LynxView lynxView) {
        Iterator it = ((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).entrySet().iterator();
        while (it.hasNext()) {
            if (((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((LynxUI) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getKey(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getLynxContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p().a() == lynxView) {
                it.remove();
            }
        }
    }
}
