package com.lynx.tasm;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: EventEmitter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private TemplateAssembler a;
    private ArrayList<b> b = new ArrayList<>();
    private Handler c = new Handler(Looper.getMainLooper());
    private a d;

    /* compiled from: EventEmitter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();
    }

    /* compiled from: EventEmitter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface b {
        void a(EnumC0165c enumC0165c, com.lynx.tasm.b_.d dVar);
    }

    /* compiled from: EventEmitter.java */
    /* renamed from: com.lynx.tasm.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum EnumC0165c {
        kLynxEventTypeTouchEvent,
        kLynxEventTypeCustomEvent,
        kLynxEventTypeLayoutEvent;

        public static EnumC0165c valueOf(String str) {
            return (EnumC0165c) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0165c.class, str), EnumC0165c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public c(TemplateAssembler templateAssembler) {
        this.a = templateAssembler;
    }

    public void a(com.lynx.tasm.b_.i iVar) {
        if (this.a != null) {
            if (this.d != null && "tap".equals(iVar.d())) {
                this.d.a();
            }
            this.a.a(iVar);
            return;
        }
        LLog.e("EventEmitter", "sendTouchEvent event: " + iVar.d() + " failed since mTemplateAssembler is null");
    }

    public void a(com.lynx.tasm.b_.b bVar) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.a(bVar);
        } else {
            LLog.e("EventEmitter", "sendTouchEvent event: " + bVar.d() + " failed since mTemplateAssembler is null");
        }
        a(EnumC0165c.kLynxEventTypeCustomEvent, bVar);
    }

    public void b(com.lynx.tasm.b_.b bVar) {
        a(bVar);
    }

    public void a(com.lynx.tasm.b_.f fVar) {
        TemplateAssembler templateAssembler = this.a;
        if (templateAssembler != null) {
            templateAssembler.a(fVar);
        }
    }

    public void a() {
        a(EnumC0165c.kLynxEventTypeLayoutEvent, null);
    }

    public void a(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b.contains(bVar2)) {
            return;
        }
        this.b.add(bVar2);
    }

    private void a(final EnumC0165c enumC0165c, final com.lynx.tasm.b_.d dVar) {
        Runnable runnable = new Runnable() { // from class: com.lynx.tasm.c_.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = c.this.b.iterator();
                while (it.hasNext()) {
                    ((b) ZeusTransformUtils.preCheckCast(it.next(), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(enumC0165c, dVar);
                }
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.c.post(runnable);
        }
    }
}
