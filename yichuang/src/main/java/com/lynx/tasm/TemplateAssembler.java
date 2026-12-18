package com.lynx.tasm;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.jsbridge.LynxModuleManager;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LayoutContext;
import com.lynx.tasm.behavior.PaintingContext;
import com.lynx.tasm.component.DynamicComponentLoader;
import com.lynx.tasm.core.ExternalSourceLoader;
import com.lynx.tasm.core.JSProxy;
import com.lynx.tasm.core.ResourceLoader;
import com.lynx.tasm.h;
import com.lynx.tasm.lepus.LepusApiActor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TemplateAssembler {
    private long a;
    private a b;
    private n c;
    private String d;
    private String e;
    private JSProxy f;
    private int g;
    private volatile boolean h;
    private l i;
    private LepusApiActor j;
    private WeakReference<com.lynx.tasm.behavior.j> k;
    private PaintingContext l;
    private LayoutContext m;
    private boolean n;
    private boolean o;
    private p p;
    private DynamicComponentLoader q;
    private r r;
    private long s;
    private boolean t;
    private LynxModuleManager u;
    private AtomicInteger v;
    private SparseArray<k> w;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        String a(String str, String str2);

        void a();

        void a(int i, String str);

        void a(LynxPerfMetric lynxPerfMetric);

        void a(com.lynx.tasm.f_.a aVar);

        void a(p pVar);

        void a(String str, String str2, int i);

        void a(HashMap<String, Object> hashMap);

        void b();

        void b(LynxPerfMetric lynxPerfMetric);

        void c();
    }

    private native long nativeCreate(Object obj, Object obj2, Object obj3, int i, boolean z, boolean z2, int i2, int i3, String str, boolean z3);

    private native long nativeCreateWithRenderkit(long j, Object obj, Object obj2, int i, boolean z, int i2, int i3);

    private native void nativeDestroy(long j);

    private native JavaOnlyMap nativeGetAllJsSource(long j);

    private native void nativeGetDataAsync(long j, int i);

    private native JavaOnlyMap nativeGetListPlatformInfo(long j, int i);

    private native void nativeHotModuleReplace(long j, byte[] bArr, String str);

    private native void nativeInitRuntime(long j, ResourceLoader resourceLoader, ExternalSourceLoader externalSourceLoader, LynxModuleManager lynxModuleManager, String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str2, boolean z7);

    private native void nativeInitRuntimeWithRenderkit(long j, long j2, ResourceLoader resourceLoader, ExternalSourceLoader externalSourceLoader, LynxModuleManager lynxModuleManager, String str, String[] strArr, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str2);

    private native void nativeLoadComponent(long j, String str, byte[] bArr, int i);

    private native void nativeLoadTemplate(long j, String str, byte[] bArr, ByteBuffer byteBuffer, int i);

    private native void nativeLoadTemplateByJson(long j, String str, byte[] bArr, String str2);

    private native void nativeLoadTemplateByPreParsedData(long j, String str, byte[] bArr, long j2, boolean z, String str2);

    private native int nativeObtainChild(long j, int i, int i2, long j2);

    private native void nativeOnEnterBackground(long j);

    private native void nativeOnEnterForeground(long j);

    private native void nativeOnFirstScreen(long j);

    private native void nativeOnPseudoStatusChanged(long j, int i, int i2, int i3);

    private native void nativeRecycleChild(long j, int i, int i2);

    private native long nativeRegisterCanvasManager(long j, long j2);

    private native void nativeReloadTemplate(long j, long j2, String str, boolean z);

    private native void nativeRemoveChild(long j, int i, int i2);

    private native void nativeRenderChild(long j, int i, int i2, long j2);

    private native void nativeResetDataByPreParsedData(long j, long j2, String str, boolean z);

    private native void nativeRunOnTasmThread(long j, Runnable runnable);

    private native void nativeSendCustomEvent(long j, String str, int i, ByteBuffer byteBuffer, int i2, String str2);

    private native void nativeSendGlobalEventToLepus(long j, String str, ByteBuffer byteBuffer, int i);

    private native void nativeSendInternalEvent(long j, int i, int i2, ByteBuffer byteBuffer, int i3);

    private native void nativeSendTouchEvent(long j, String str, int i, float f, float f2, float f3, float f4, float f5, float f6);

    private native void nativeSetEnableKrypton(long j, boolean z);

    private native void nativeSetFontScale(long j, float f);

    private native void nativeSetInitTiming(long j, long j2, long j3);

    private native void nativeStartRuntime(long j);

    private native void nativeSyncFetchLayoutResult(long j);

    private native void nativeTriggerEventBus(long j, String str, ByteBuffer byteBuffer, int i);

    private native void nativeUnRegisterCanvasManager(long j, long j2);

    private native void nativeUpdateChild(long j, int i, int i2, int i3, long j2);

    private native void nativeUpdateConfig(long j, ByteBuffer byteBuffer, int i);

    private native void nativeUpdateDataByPreParsedData(long j, long j2, String str, boolean z);

    private native void nativeUpdateFontScale(long j, float f);

    private native void nativeUpdateGlobalProps(long j, long j2);

    /* JADX INFO: Access modifiers changed from: private */
    public native void nativeUpdateI18nResource(long j, String str, String str2, int i);

    private native void nativeUpdateScreenMetrics(long j, int i, int i2, float f);

    private native void nativeUpdateViewport(long j, int i, int i2, int i3, int i4);

    public native LynxGetUIResult nativeGetLynxUIFromTasm(long j, String str, String str2, boolean z, boolean z2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public TemplateAssembler(PaintingContext paintingContext, LayoutContext layoutContext, DynamicComponentLoader dynamicComponentLoader, l lVar, r rVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str) {
        this.s = 0L;
        this.t = true;
        this.u = null;
        this.v = new AtomicInteger(0);
        this.w = new SparseArray<>();
        this.l = paintingContext;
        this.m = layoutContext;
        this.i = lVar;
        this.q = dynamicComponentLoader;
        DisplayMetrics a2 = layoutContext.a();
        this.r = rVar;
        this.t = z4;
        this.a = nativeCreate(paintingContext, layoutContext, this.q, rVar == null ? r.ALL_ON_UI.a() : rVar.a(), z, z3, a2.widthPixels, a2.heightPixels, LynxEnv.e().z(), this.t);
        this.h = false;
        this.n = z2;
        this.o = z5;
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TemplateAssembler(long j, com.lynx.tasm.behavior.j jVar, LayoutContext layoutContext, DynamicComponentLoader dynamicComponentLoader, l lVar, r rVar, boolean z, boolean z2, boolean z3, String str) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.s = 0L;
        this.t = true;
        this.u = null;
        this.v = new AtomicInteger(0);
        this.w = new SparseArray<>();
        this.m = layoutContext;
        this.i = lVar;
        this.q = dynamicComponentLoader;
        this.s = j;
        DisplayMetrics c = jVar2.c();
        LLog.e("TemplateAssembler", "TemplateAssembler renderkit renderkitContext: " + j);
        this.a = nativeCreateWithRenderkit(j, layoutContext, this.q, rVar == null ? r.ALL_ON_UI.a() : rVar.a(), z, c.widthPixels, c.heightPixels);
        this.h = false;
        this.o = z3;
        this.e = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, TemplateData templateData, String str, a aVar) {
        String str2;
        long j;
        boolean z;
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr == null) {
            LLog.e("TemplateAssembler", "Load Template with null template");
            return;
        }
        if (templateData != null) {
            templateData.b();
            long a2 = templateData.a();
            str2 = templateData.d();
            z = templateData.g();
            j = a2;
        } else {
            str2 = null;
            j = 0;
            z = false;
        }
        if (j == 0) {
            LLog.e("TemplateAssembler", "Load Template with zero templatedata");
        }
        this.d = str;
        this.b = aVar2;
        this.g = bArr.length;
        nativeLoadTemplateByPreParsedData(this.a, str, bArr, j, z, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, String str, String str2, a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr == null) {
            LLog.e("TemplateAssembler", "Load Template with null template");
            return;
        }
        this.d = str2;
        this.b = aVar2;
        this.g = bArr.length;
        nativeLoadTemplateByJson(this.a, str2, bArr, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(byte[] bArr, Map<String, Object> map, String str, a aVar) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bArr == null) {
            LLog.e("TemplateAssembler", "Load Template with null template");
            return;
        }
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a(map2);
        this.d = str;
        this.b = aVar2;
        this.g = bArr.length;
        nativeLoadTemplate(this.a, str, bArr, a2, a2 == null ? 0 : a2.position());
    }

    public void a(String str, byte[] bArr, int i) {
        nativeLoadComponent(this.a, str, bArr, i);
    }

    public void a(TemplateData templateData) {
        if (templateData == null) {
            return;
        }
        templateData.b();
        long a2 = templateData.a();
        if (a2 == 0) {
            LLog.e("TemplateAssembler", "updateGlobalProps with zero templateData");
        } else {
            nativeUpdateGlobalProps(this.a, a2);
        }
    }

    public long a() {
        return this.a;
    }

    public void a(LynxModuleManager lynxModuleManager, ExternalSourceLoader externalSourceLoader, boolean z, boolean z2, boolean z3) {
        TemplateAssembler templateAssembler;
        this.u = lynxModuleManager;
        l lVar = this.i;
        boolean z4 = (lVar == null || !lVar.g()) ? true : z;
        if (com.lynx.a.d.booleanValue()) {
            long j = this.a;
            long j2 = this.s;
            ResourceLoader resourceLoader = new ResourceLoader();
            String m = m();
            String[] n = n();
            l lVar2 = this.i;
            boolean z5 = lVar2 != null && lVar2.c();
            templateAssembler = this;
            templateAssembler.nativeInitRuntimeWithRenderkit(j, j2, resourceLoader, externalSourceLoader, lynxModuleManager, m, n, z5, o(), z2, z4, this.o, this.e);
        } else {
            long j3 = this.a;
            ResourceLoader resourceLoader2 = new ResourceLoader();
            String m2 = m();
            String[] n2 = n();
            l lVar3 = this.i;
            boolean z6 = lVar3 != null && lVar3.c();
            boolean o = o();
            boolean z7 = this.o;
            String str = this.e;
            l lVar4 = this.i;
            boolean z8 = lVar4 != null && lVar4.e();
            templateAssembler = this;
            templateAssembler.nativeInitRuntime(j3, resourceLoader2, externalSourceLoader, lynxModuleManager, m2, n2, z6, o, z2, z4, z3, z7, str, z8);
        }
        if (templateAssembler.t) {
            templateAssembler.f = new JSProxy(templateAssembler.a, templateAssembler.k, p());
        }
        templateAssembler.j = new LepusApiActor(templateAssembler.a);
    }

    public void b() {
        nativeStartRuntime(this.a);
    }

    public JSProxy c() {
        return this.f;
    }

    public String d() {
        p pVar = this.p;
        if (pVar == null) {
            LLog.e("TemplateAssembler", "PageConfig is null.GetPageVersion get default error;");
            return PlayerMonitorEvent.LEVEL_ERROR;
        }
        return pVar.d();
    }

    public p e() {
        return this.p;
    }

    public void a(com.lynx.tasm.b_.b bVar) {
        String d = bVar.d();
        if (this.j == null) {
            LLog.e("TemplateAssembler", "sendCustomEvent: " + d + " error: mlepusApiActor is null.");
            return;
        }
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a(bVar.a());
        this.j.a(d, bVar.c(), a2, a2 == null ? 0 : a2.position(), bVar.b());
    }

    public void a(com.lynx.tasm.b_.i iVar) {
        String d = iVar.d();
        LepusApiActor lepusApiActor = this.j;
        if (lepusApiActor == null) {
            LLog.e("TemplateAssembler", "SendTouchEvent: " + d + " error: mlepusApiActor is null.");
            return;
        }
        lepusApiActor.a(d, iVar.c(), iVar.a().a(), iVar.a().b(), iVar.b().a(), iVar.b().b(), iVar.e().a(), iVar.e().b());
    }

    public void a(com.lynx.tasm.b_.f fVar) {
        ByteBuffer byteBuffer;
        int i;
        if (this.h) {
            LLog.e("TemplateAssembler", "SendInternalEvent: id " + fVar.b() + " tag: " + fVar.a());
            return;
        }
        if (fVar.c() != null) {
            ByteBuffer a2 = com.lynx.tasm.a_.a.a.a(fVar.c());
            byteBuffer = a2;
            i = a2.position();
        } else {
            byteBuffer = null;
            i = 0;
        }
        nativeSendInternalEvent(this.a, fVar.a(), fVar.b(), byteBuffer, i);
    }

    public void a(String str, List<Object> list) {
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        nativeSendGlobalEventToLepus(this.a, str, a2, a2 == null ? 0 : a2.position());
    }

    public void b(String str, List<Object> list) {
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        nativeTriggerEventBus(this.a, str, a2, a2 == null ? 0 : a2.position());
    }

    public JavaOnlyMap a(int i) {
        if (this.h) {
            LLog.e("TemplateAssembler", "getListPlatformInfo while tasm is destoryed: listSign " + i);
            return null;
        }
        return nativeGetListPlatformInfo(this.a, i);
    }

    public void a(int i, int i2, long j) {
        if (this.h) {
            LLog.e("TemplateAssembler", "renderChild: listSign " + i + ", index " + i2);
            return;
        }
        nativeRenderChild(this.a, i, i2, j);
    }

    public void a(int i, int i2, int i3, long j) {
        if (this.h) {
            LLog.e("TemplateAssembler", "renderChild: listSign " + i + ", oldSign " + i2 + ", newIndex " + i3);
            return;
        }
        nativeUpdateChild(this.a, i, i2, i3, j);
    }

    public void a(int i, int i2) {
        if (this.h) {
            LLog.e("TemplateAssembler", "removeChild: listSign " + i + ", childSign " + i2);
            return;
        }
        nativeRemoveChild(this.a, i, i2);
    }

    public int b(int i, int i2, long j) {
        if (this.h) {
            LLog.e("TemplateAssembler", "obtainChild: listSign " + i + ", index " + i2);
            return -1;
        }
        return nativeObtainChild(this.a, i, i2, j);
    }

    public void b(int i, int i2) {
        if (this.h) {
            LLog.e("TemplateAssembler", "recycleChild: listSign " + i + ", childSign " + i2);
            return;
        }
        nativeRecycleChild(this.a, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(TemplateData templateData) {
        nativeUpdateDataByPreParsedData(this.a, templateData.a(), templateData.d(), templateData.g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(TemplateData templateData) {
        nativeResetDataByPreParsedData(this.a, templateData.a(), templateData.d(), templateData.g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(TemplateData templateData) {
        nativeReloadTemplate(this.a, templateData.a(), templateData.d(), templateData.g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(k kVar) {
        k kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int incrementAndGet = this.v.incrementAndGet();
        this.w.put(incrementAndGet, kVar2);
        nativeGetDataAsync(this.a, incrementAndGet);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2, int i3, int i4) {
        nativeUpdateViewport(this.a, i, i2, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f) {
        nativeSetFontScale(this.a, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(float f) {
        nativeUpdateFontScale(this.a, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int i, int i2) {
        nativeUpdateScreenMetrics(this.a, i, i2, 1.0f);
    }

    public void a(com.lynx.tasm.f_.a aVar) {
        if (aVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        aVar.a(hashMap, "theme");
        ByteBuffer a2 = com.lynx.tasm.a_.a.a.a(hashMap);
        if (a2 != null) {
            nativeUpdateConfig(this.a, a2, a2.position());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ByteBuffer byteBuffer) {
        nativeUpdateConfig(this.a, byteBuffer, byteBuffer.position());
    }

    public String translateResourceForTheme(String str, String str2) {
        a aVar = this.b;
        if (aVar != null) {
            return aVar.a(str, str2);
        }
        return null;
    }

    public void onConfigUpdatedByJS(String str, Object obj) {
        if (str == null || obj == null || !ZeusTransformUtils.instanceOf(obj, HashMap.class)) {
            return;
        }
        HashMap hashMap = (HashMap) ZeusTransformUtils.preCheckCast(obj, HashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ("theme".equals(str)) {
            com.lynx.tasm.f_.a aVar = new com.lynx.tasm.f_.a();
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                aVar.update((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            a aVar2 = this.b;
            if (aVar2 != null) {
                aVar2.a(aVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        if (!this.h) {
            this.u.b();
        }
        LayoutContext layoutContext = this.m;
        if (layoutContext != null) {
            layoutContext.b();
        }
        PaintingContext paintingContext = this.l;
        if (paintingContext != null) {
            paintingContext.a();
        }
        this.h = true;
        com.lynx.tasm.behavior.h.a().d((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.k.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        nativeDestroy(this.a);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lynx.tasm.TemplateAssembler.1
            @Override // java.lang.Runnable
            public void run() {
                if (TemplateAssembler.this.c != null) {
                    TemplateAssembler.this.c.g();
                }
            }
        });
        JSProxy jSProxy = this.f;
        if (jSProxy != null) {
            jSProxy.b();
        }
        LepusApiActor lepusApiActor = this.j;
        if (lepusApiActor != null) {
            lepusApiActor.a();
        }
        this.a = 0L;
        this.u = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h() {
        nativeSyncFetchLayoutResult(this.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(n nVar) {
        this.c = nVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(com.lynx.tasm.behavior.j jVar) {
        this.k = new WeakReference<>((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void getDataBack(ByteBuffer byteBuffer, int i) {
        k kVar = (k) ZeusTransformUtils.preCheckCast(this.w.get(i), k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Object a2 = com.lynx.tasm.a_.a.a.a(byteBuffer);
        if (ZeusTransformUtils.instanceOf(a2, Map.class)) {
            kVar.a(JavaOnlyMap.a((Map) ZeusTransformUtils.preCheckCast(a2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        } else {
            kVar.a("LynxView GetData Failed");
        }
    }

    public void onRuntimeReady() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void onDataUpdated() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.c();
        }
    }

    public void reportError(int i, String str) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(i, str);
        }
    }

    private void dispatchOnLoaded() {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void onFirstLoadPerfReady(ReadableMap readableMap, ReadableMap readableMap2) {
        LynxPerfMetric lynxPerfMetric = new LynxPerfMetric((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap2, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d, k());
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(lynxPerfMetric);
        }
    }

    public void onUpdatePerfReady(ReadableMap readableMap, ReadableMap readableMap2) {
        LynxPerfMetric lynxPerfMetric = new LynxPerfMetric((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap2, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d, k());
        a aVar = this.b;
        if (aVar != null) {
            aVar.b(lynxPerfMetric);
        }
    }

    public void onDynamicComponentPerfReady(ReadableMap readableMap) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(readableMap2.toHashMap());
        }
    }

    public void onModuleFunctionInvoked(String str, String str2, int i) {
        a aVar = this.b;
        if (aVar != null) {
            try {
                aVar.a(str, str2, i);
            } catch (Exception e) {
                reportError(904, "onModuleFunctionInvoked threw an exception: " + e.getMessage());
            }
        }
    }

    public void executeRunnable(Runnable runnable) {
        ((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        if (z || l()) {
            nativeOnEnterForeground(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z) {
        if (z || l()) {
            nativeOnEnterBackground(this.a);
        }
    }

    public void i() {
        nativeOnFirstScreen(this.a);
    }

    public LynxGetUIResult a(String str, String str2, boolean z, boolean z2) {
        return nativeGetLynxUIFromTasm(this.a, str, str2, z, z2);
    }

    public void onPageConfigDecoded(ReadableMap readableMap) {
        p pVar = new p((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.p = pVar;
        a aVar = this.b;
        if (aVar != null) {
            aVar.a(pVar);
        }
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.k.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar != null) {
            jVar.b(this.p.e());
            jVar.d(this.p.u());
            jVar.e(this.p.v());
            jVar.c(this.p.g());
            jVar.f(this.p.x());
            return;
        }
        LLog.e("TemplateAssembler", "lynx context free in used: default overflow visible may be not valid");
    }

    public void setTiming(String str, long j, String str2) {
        PaintingContext paintingContext = this.l;
        if (paintingContext != null) {
            paintingContext.a(str, j, str2);
        }
    }

    public ByteBuffer triggerLepusBridge(String str, Object obj) {
        return com.lynx.tasm.a_.a.a.a(com.lynx.c.a.a(str, obj));
    }

    public void triggerLepusBridgeAsync(String str, Object obj) {
        com.lynx.c.a.a(str, obj, this.j);
    }

    public void getI18nResourceByNative(String str, String str2) {
        com.lynx.tasm.behavior.j jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(this.k.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jVar != null) {
            com.lynx.tasm.provider.g a2 = jVar.r().a("I18N_TEXT");
            if (a2 == null) {
                jVar.a(str, "I18nResource", "no i18n provider found");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fallbackUrl", str2);
            a2.a(new com.lynx.tasm.provider.h(str.toLowerCase(), bundle), new AnonymousClass2(str));
        }
    }

    /* renamed from: com.lynx.tasm.TemplateAssembler$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class AnonymousClass2 extends com.lynx.tasm.provider.f<String> {
        final WeakReference<TemplateAssembler> a;
        final /* synthetic */ String b;

        AnonymousClass2(String str) {
            this.b = str;
            this.a = new WeakReference<>(TemplateAssembler.this);
        }

        public void a(final com.lynx.tasm.provider.i<String> iVar) {
            super.a(iVar);
            if (!com.lynx.tasm.utils.k.a()) {
                com.lynx.tasm.utils.k.a(new Runnable() { // from class: com.lynx.tasm.TemplateAssembler.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2.this.b(iVar);
                    }
                });
            } else {
                b(iVar);
            }
        }

        void b(com.lynx.tasm.provider.i<String> iVar) {
            com.lynx.tasm.behavior.j jVar;
            TemplateAssembler templateAssembler = (TemplateAssembler) ZeusTransformUtils.preCheckCast(this.a.get(), TemplateAssembler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (templateAssembler == null || templateAssembler.h) {
                return;
            }
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(iVar.b(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (jVar = (com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(templateAssembler.k.get(), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                templateAssembler.nativeUpdateI18nResource(TemplateAssembler.this.a, this.b, (String) ZeusTransformUtils.preCheckCast(iVar.b(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), iVar.d());
            } else {
                jVar.a(this.b, "I18nResource", "empty i18n resource return");
                templateAssembler.nativeUpdateI18nResource(TemplateAssembler.this.a, this.b, "", -1);
            }
        }
    }

    private boolean l() {
        if (!this.n) {
            return false;
        }
        p pVar = this.p;
        if (pVar == null) {
            LLog.e("TemplateAssembler", "PageConfig is null.GetAutoExpose get default true!");
            return true;
        }
        return pVar.b();
    }

    public boolean j() {
        p pVar = this.p;
        if (pVar == null) {
            LLog.e("TemplateAssembler", "PageConfig is null. EnableEventThrough get default false!");
            return false;
        }
        return pVar.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h k() {
        if (this.p == null) {
            return new h.a().a();
        }
        HashSet hashSet = new HashSet();
        Iterator<com.lynx.tasm.behavior.a> it = LynxEnv.e().f().iterator();
        while (it.hasNext()) {
            hashSet.add(((com.lynx.tasm.behavior.a) ZeusTransformUtils.preCheckCast(it.next(), com.lynx.tasm.behavior.a_.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getName());
        }
        h.a a2 = new h.a().a(this.p.d()).b(this.p.i()).c(this.p.j()).d(this.p.k()).e(this.d).f(this.p.l()).g(this.p.m()).a(this.r).a(this.p.n());
        l lVar = this.i;
        return a2.b(lVar != null && lVar.d()).h(this.p.o()).i(this.p.t()).a(hashSet).c(this.p.a()).d(this.p.w()).a();
    }

    public void a(Runnable runnable) {
        nativeRunOnTasmThread(this.a, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(byte[] bArr, String str) {
        nativeHotModuleReplace(this.a, bArr, str);
    }

    private String m() {
        l lVar = this.i;
        return lVar != null ? lVar.b() : l.b;
    }

    private String[] n() {
        l lVar = this.i;
        if (lVar != null) {
            return lVar.f();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j, long j2) {
        nativeSetInitTiming(this.a, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(boolean z) {
        nativeSetEnableKrypton(this.a, z);
    }

    private boolean o() {
        l lVar = this.i;
        return (lVar == null || !lVar.d() || this.i.e()) ? false : true;
    }

    private boolean p() {
        l lVar = this.i;
        return lVar != null && (lVar.d() || this.i.e());
    }
}
