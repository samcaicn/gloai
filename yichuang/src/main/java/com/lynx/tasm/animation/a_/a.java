package com.lynx.tasm.animation.a_;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: KeyframeManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private WeakReference<LynxUI> a;
    private com.lynx.tasm.animation.a[] b;
    private HashMap<String, b> c = new HashMap<>();

    public static boolean a(q qVar) {
        return qVar.a("animation");
    }

    public a(LynxUI lynxUI) {
        this.a = new WeakReference<>(lynxUI);
    }

    LynxUI a() {
        return (LynxUI) ZeusTransformUtils.preCheckCast(this.a.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    View b() {
        return a().getView();
    }

    public void a(com.lynx.tasm.animation.a[] aVarArr) {
        this.b = aVarArr;
    }

    public void a(com.lynx.tasm.animation.a aVar) {
        this.b = new com.lynx.tasm.animation.a[]{aVar};
    }

    public void c() {
        if (this.b != null) {
            if (a().getHeight() == 0 && a().getWidth() == 0) {
                return;
            }
            HashMap<String, b> hashMap = new HashMap<>();
            for (com.lynx.tasm.animation.a aVar : this.b) {
                if (aVar != null && !TextUtils.isEmpty(aVar.a())) {
                    HashMap<String, b> hashMap2 = this.c;
                    b bVar = hashMap2 != null ? (b) ZeusTransformUtils.preCheckCast(hashMap2.get(aVar.a()), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
                    if (bVar == null) {
                        bVar = new b(b(), a());
                    } else {
                        this.c.remove(aVar.a());
                    }
                    hashMap.put(aVar.a(), bVar);
                }
            }
            HashMap<String, b> hashMap3 = this.c;
            if (hashMap3 != null) {
                Iterator<b> it = hashMap3.values().iterator();
                while (it.hasNext()) {
                    ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
                }
            }
            for (com.lynx.tasm.animation.a aVar2 : this.b) {
                if (aVar2 != null && !TextUtils.isEmpty(aVar2.a())) {
                    ((b) ZeusTransformUtils.preCheckCast(hashMap.get(aVar2.a()), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(aVar2);
                }
            }
            this.c = hashMap;
        }
    }

    public void d() {
        HashMap<String, b> hashMap = this.c;
        if (hashMap == null) {
            return;
        }
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        this.c = null;
        this.b = null;
    }

    public void a(String str, Object obj) {
        HashMap<String, b> hashMap = this.c;
        if (hashMap == null) {
            return;
        }
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, obj);
        }
    }

    public boolean e() {
        HashMap<String, b> hashMap = this.c;
        if (hashMap == null) {
            return false;
        }
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            if (((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d()) {
                return true;
            }
        }
        return false;
    }

    public void f() {
        HashMap<String, b> hashMap = this.c;
        if (hashMap == null) {
            return;
        }
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        }
    }

    public void g() {
        HashMap<String, b> hashMap = this.c;
        if (hashMap == null) {
            return;
        }
        Iterator<b> it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        }
    }
}
