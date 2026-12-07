package com.yunke.rpa.business.interaction.dataengine;
public final class i0 extends android.content.BroadcastReceiver {
    public final synthetic com.yunke.rpa.business.interaction.dataengine.o0 a;

    public i0(com.yunke.rpa.business.interaction.dataengine.o0 p1)
    {
        this.a = p1;
        return;
    }

    public final void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        if ((p5 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p5.getAction(), "com.yunke.ks.wss"))) {
            String v4_1;
            if (android.os.Build$VERSION.SDK_INT < 33) {
                v4_1 = ((com.yunke.rpa.model.KSWebSocketInfo) p5.getParcelableExtra("data"));
            } else {
                v4_1 = ((com.yunke.rpa.model.KSWebSocketInfo) com.yunke.home.ui.bgmusic.local.e.a(p5, "data", com.yunke.rpa.model.KSWebSocketInfo));
            }
            com.yunke.rpa.business.websocket.i v3_1 = this.a;
            v3_1.getClass();
            if (v4_1 != null) {
                String v0_2 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.c0(v4_1.getWebsocketUrls()));
                String v1_0 = v4_1.getToken();
                v3_1.c.getClass();
                String v2_1 = com.yunke.rpa.data.h.n();
                String v4_5 = v4_1.getLiveStreamId();
                if (v4_5 == null) {
                    v4_5 = "";
                }
                com.yunke.api.rpa.model.KSWssInfo v5_2 = new com.yunke.api.rpa.model.KSWssInfo(v0_2, v1_0, v2_1, v4_5);
                com.yunke.rpa.business.websocket.i v3_2 = v3_1.h;
                if (v3_2 != null) {
                    v3_2.h(v5_2);
                }
            } else {
                String v4_7 = new Object[0];
                timber.log.Timber.a.a("ksWebSocketInfo is null", v4_7);
                return;
            }
        }
        return;
    }
}
