package com.lynx.jsbridge;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxGetUIResult;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxUIMethodModule extends LynxContextModule {
    public static final String NAME = "LynxUIMethodModule";

    static /* synthetic */ Callback access$000(Callback callback) {
        return wrapCallback((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public LynxUIMethodModule(j jVar) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @LynxMethod
    void invokeUIMethodForSelectorQuery(String str, String str2, String str3, ReadableMap readableMap, Callback callback) {
        this.mLynxContext.a(new com.lynx.react.bridge.d(this, this.mLynxContext, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, str2, wrapCallback((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), str3) { // from class: com.lynx.jsbridge.LynxUIMethodModule.1
            final /* synthetic */ ReadableMap a;
            final /* synthetic */ String b;
            final /* synthetic */ String c;
            final /* synthetic */ Callback d;
            final /* synthetic */ String e;
            final /* synthetic */ LynxUIMethodModule f;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                    com.lynx.react.bridge.ReadableMap r5 = (com.lynx.react.bridge.ReadableMap) r5
                    java.lang.Class<com.lynx.react.bridge.Callback> r0 = com.lynx.react.bridge.Callback.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                    com.lynx.react.bridge.Callback r8 = (com.lynx.react.bridge.Callback) r8
                    r2.f = r3
                    r2.a = r5
                    r2.b = r6
                    r2.c = r7
                    r2.d = r8
                    r2.e = r9
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxUIMethodModule.AnonymousClass1.<init>(com.lynx.jsbridge.LynxUIMethodModule, com.lynx.tasm.behavior.e, com.lynx.react.bridge.ReadableMap, java.lang.String, java.lang.String, com.lynx.react.bridge.Callback, java.lang.String):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                ReadableMap readableMap2 = this.a;
                LynxGetUIResult a = this.f.mLynxContext.a(this.b, this.c, readableMap2 != null && readableMap2.size() > 0 && this.a.hasKey("_isCallByRefId") && this.a.getBoolean("_isCallByRefId"), true);
                if (a == null) {
                    this.d.invoke(1, "");
                } else if (!a.a()) {
                    this.d.invoke(Integer.valueOf(a.c()), a.d());
                } else {
                    k.b(new com.lynx.react.bridge.d(this, this.f.mLynxContext, a) { // from class: com.lynx.jsbridge.LynxUIMethodModule.1.1
                        final /* synthetic */ LynxGetUIResult a;
                        final /* synthetic */ AnonymousClass1 b;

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
                            throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxUIMethodModule.AnonymousClass1.C01451.<init>(com.lynx.jsbridge.LynxUIMethodModule$1, com.lynx.tasm.behavior.e, com.lynx.tasm.LynxGetUIResult):void");
                        }

                        @Override // com.lynx.react.bridge.d
                        public void a() {
                            this.b.f.mLynxContext.a(this.a.b().getInt(0), this.b.e, this.b.a, this.b.d);
                        }
                    });
                }
            }
        });
    }

    @LynxMethod
    void invokeUIMethod(String str, ReadableArray readableArray, String str2, ReadableMap readableMap, Callback callback) {
        k.a(new com.lynx.react.bridge.d(this, this.mLynxContext, str, (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.jsbridge.LynxUIMethodModule.2
            final /* synthetic */ String a;
            final /* synthetic */ ReadableArray b;
            final /* synthetic */ String c;
            final /* synthetic */ ReadableMap d;
            final /* synthetic */ Callback e;
            final /* synthetic */ LynxUIMethodModule f;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.lynx.tasm.behavior.e> r0 = com.lynx.tasm.behavior.e.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.lynx.tasm.behavior.e r4 = (com.lynx.tasm.behavior.e) r4
                    java.lang.Class<com.lynx.react.bridge.ReadableArray> r0 = com.lynx.react.bridge.ReadableArray.class
                    java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                    com.lynx.react.bridge.ReadableArray r6 = (com.lynx.react.bridge.ReadableArray) r6
                    java.lang.Class<com.lynx.react.bridge.ReadableMap> r0 = com.lynx.react.bridge.ReadableMap.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                    com.lynx.react.bridge.ReadableMap r8 = (com.lynx.react.bridge.ReadableMap) r8
                    java.lang.Class<com.lynx.react.bridge.Callback> r0 = com.lynx.react.bridge.Callback.class
                    java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
                    com.lynx.react.bridge.Callback r9 = (com.lynx.react.bridge.Callback) r9
                    r2.f = r3
                    r2.a = r5
                    r2.b = r6
                    r2.c = r7
                    r2.d = r8
                    r2.e = r9
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.lynx.jsbridge.LynxUIMethodModule.AnonymousClass2.<init>(com.lynx.jsbridge.LynxUIMethodModule, com.lynx.tasm.behavior.e, java.lang.String, com.lynx.react.bridge.ReadableArray, java.lang.String, com.lynx.react.bridge.ReadableMap, com.lynx.react.bridge.Callback):void");
            }

            @Override // com.lynx.react.bridge.d
            public void a() {
                this.f.mLynxContext.a(!this.a.isEmpty() ? Integer.parseInt(this.a) : -1, this.b, this.c, this.d, LynxUIMethodModule.access$000(this.e));
            }
        });
    }

    private static Callback wrapCallback(Callback callback) {
        return new Callback((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.lynx.jsbridge.LynxUIMethodModule.3
            final /* synthetic */ Callback a;

            {
                this.a = (Callback) ZeusTransformUtils.wrapperContextForParams(r3, Callback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            @Override // com.lynx.react.bridge.Callback
            public void invoke(Object... objArr) {
                if (this.a == null) {
                    return;
                }
                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                javaOnlyMap.putInt("code", ((Integer) ZeusTransformUtils.preCheckCast(objArr[0], Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                if (objArr.length > 1) {
                    javaOnlyMap.put("data", objArr[1]);
                }
                this.a.invoke(javaOnlyMap);
            }
        };
    }
}
