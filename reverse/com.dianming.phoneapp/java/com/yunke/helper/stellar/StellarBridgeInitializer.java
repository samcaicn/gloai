package com.yunke.helper.stellar;
public final class StellarBridgeInitializer {
    public static final com.yunke.helper.stellar.StellarBridgeInitializer a = None;
    private static final String b = "StellarBridgeInitializer";
    private static volatile boolean c;
    private static final kotlinx.coroutines.CoroutineScope d;
    public static final int e;

    static StellarBridgeInitializer()
    {
        com.yunke.helper.stellar.StellarBridgeInitializer.a = new com.yunke.helper.stellar.StellarBridgeInitializer();
        com.yunke.helper.stellar.StellarBridgeInitializer.d = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        com.yunke.helper.stellar.StellarBridgeInitializer.e = 8;
        return;
    }

    private StellarBridgeInitializer()
    {
        return;
    }

    public final void a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            String v0_5 = new com.yunke.helper.stellar.bridge.StellarInputBridge();
            String v3_8 = p3.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "context.applicationContext");
            com.yunke.util.StellarActionHelper.f(v0_5, v3_8);
            String v3_2 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } catch (String v3_3) {
            v3_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
        }
        String v3_5 = kotlin.Result.exceptionOrNull-impl(v3_2);
        if (v3_5 != null) {
            String v3_6 = v3_5.getMessage();
            String v0_2 = new StringBuilder();
            v0_2.append("ensure bridge 失败: ");
            v0_2.append(v3_6);
            com.yunke.util.j.c("StellarBridgeInitializer", v0_2.toString());
        }
        return;
    }

    public final void b(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        if (!com.yunke.helper.stellar.StellarBridgeInitializer.c) {
            kotlinx.coroutines.flow.FlowKt.launchIn(kotlinx.coroutines.flow.FlowKt.onEach(com.yunke.helper.stellar.StellarManager.a.f(), new com.yunke.helper.stellar.StellarBridgeInitializer$a(p4, 0)), com.yunke.helper.stellar.StellarBridgeInitializer.d);
            com.yunke.helper.stellar.StellarBridgeInitializer.c = 1;
            this.a(p4);
            return;
        } else {
            this.a(p4);
            return;
        }
    }
}
