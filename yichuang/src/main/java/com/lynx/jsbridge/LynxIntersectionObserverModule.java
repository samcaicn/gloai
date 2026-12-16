package com.lynx.jsbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.l;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxIntersectionObserverModule extends LynxContextModule {
    public static final String NAME = "IntersectionObserverModule";

    public LynxIntersectionObserverModule(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxMethod
    void createIntersectionObserver(int i, String str, ReadableMap readableMap) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, i, str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.jsbridge.LynxIntersectionObserverModule.1
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ ReadableMap c;
            final /* synthetic */ LynxIntersectionObserverModule d;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
                    java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                    com.lynx.react.bridge.ReadableMap r7 = (com.lynx.react.bridge.ReadableMap) r7
                    r2.d = r3
                    r2.a = r5
                    r2.b = r6
                    r2.c = r7
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxIntersectionObserverModule.AnonymousClass1.<init>(com.lynx.jsbridge.LynxIntersectionObserverModule, com.lynx.tasm.behavior.e, int, java.lang.String, com.lynx.react.bridge.ReadableMap):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                l l = this.d.mLynxContext.l();
                if (l.b(this.a) == null) {
                    l.a(new com.lynx.tasm.behavior.k(l, this.a, this.b.isEmpty() ? -1 : Integer.parseInt(this.b), this.c));
                }
            }
        });
    }

    @LynxMethod
    void relativeTo(int i, String str, ReadableMap readableMap) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, i, str, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.jsbridge.LynxIntersectionObserverModule.2
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ ReadableMap c;
            final /* synthetic */ LynxIntersectionObserverModule d;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
                    java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                    com.lynx.react.bridge.ReadableMap r7 = (com.lynx.react.bridge.ReadableMap) r7
                    r2.d = r3
                    r2.a = r5
                    r2.b = r6
                    r2.c = r7
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxIntersectionObserverModule.AnonymousClass2.<init>(com.lynx.jsbridge.LynxIntersectionObserverModule, com.lynx.tasm.behavior.e, int, java.lang.String, com.lynx.react.bridge.ReadableMap):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                com.lynx.tasm.behavior.k b = this.d.mLynxContext.l().b(this.a);
                if (b != null) {
                    b.a(this.b, this.c);
                }
            }
        });
    }

    @LynxMethod
    void relativeToViewport(int i, ReadableMap readableMap) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, i, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.jsbridge.LynxIntersectionObserverModule.3
            final /* synthetic */ int a;
            final /* synthetic */ ReadableMap b;
            final /* synthetic */ LynxIntersectionObserverModule c;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                    com.lynx.react.bridge.ReadableMap r6 = (com.lynx.react.bridge.ReadableMap) r6
                    r2.c = r3
                    r2.a = r5
                    r2.b = r6
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxIntersectionObserverModule.AnonymousClass3.<init>(com.lynx.jsbridge.LynxIntersectionObserverModule, com.lynx.tasm.behavior.e, int, com.lynx.react.bridge.ReadableMap):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                com.lynx.tasm.behavior.k b = this.c.mLynxContext.l().b(this.a);
                if (b != null) {
                    b.a(this.b);
                }
            }
        });
    }

    @LynxMethod
    void observe(int i, String str, int i2) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, i, str, i2) { // from class: com.lynx.jsbridge.LynxIntersectionObserverModule.4
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ int c;
            final /* synthetic */ LynxIntersectionObserverModule d;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    r2.d = r3
                    r2.a = r5
                    r2.b = r6
                    r2.c = r7
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxIntersectionObserverModule.AnonymousClass4.<init>(com.lynx.jsbridge.LynxIntersectionObserverModule, com.lynx.tasm.behavior.e, int, java.lang.String, int):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                com.lynx.tasm.behavior.k b = this.d.mLynxContext.l().b(this.a);
                if (b != null) {
                    b.a(this.b, this.c);
                }
            }
        });
    }

    @LynxMethod
    void disconnect(int i) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, i) { // from class: com.lynx.jsbridge.LynxIntersectionObserverModule.5
            final /* synthetic */ int a;
            final /* synthetic */ LynxIntersectionObserverModule b;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    r2.b = r3
                    r2.a = r5
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxIntersectionObserverModule.AnonymousClass5.<init>(com.lynx.jsbridge.LynxIntersectionObserverModule, com.lynx.tasm.behavior.e, int):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                com.lynx.tasm.behavior.k b = this.b.mLynxContext.l().b(this.a);
                if (b != null) {
                    b.c();
                }
            }
        });
    }
}
