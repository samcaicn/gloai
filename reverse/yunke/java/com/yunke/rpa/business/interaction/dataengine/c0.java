package com.yunke.rpa.business.interaction.dataengine;
public final class c0 implements kotlinx.coroutines.flow.d {
    public static final com.yunke.rpa.business.interaction.dataengine.c0 a;

    static c0()
    {
        com.yunke.rpa.business.interaction.dataengine.c0.a = new com.yunke.rpa.business.interaction.dataengine.c0();
        return;
    }

    public c0()
    {
        return;
    }

    public static kotlin.l a(com.yunke.api.rpa.model.DYWssInfo p5)
    {
        kotlinx.coroutines.flow.q v0_0 = timber.log.Timber.a;
        String v1_3 = p5.getWss_url();
        String v2_3 = p5.getCookie();
        Object[] v3_2 = new StringBuilder();
        v3_2.append("获取直播wss:");
        v3_2.append(v1_3);
        v3_2.append(", ");
        v3_2.append(v2_3);
        Object[] v3_0 = new Object[0];
        v0_0.k(v3_2.toString(), v3_0);
        if ((p5.getWss_url().length() != 0) && (p5.getCookie().length() != 0)) {
            String v1_7 = new Object[0];
            v0_0.k("获取直播wss成功", v1_7);
            com.yunke.rpa.business.websocket.e.m.h(p5.getWss_url(), p5.getCookie());
            kotlin.l v5_1 = p5.getRoom_id();
            kotlinx.coroutines.flow.q v0_3 = new StringBuilder();
            v0_3.append("wss roomId：");
            v0_3.append(v5_1);
            kotlin.l v5_2 = v0_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(v5_2, "message");
            h.a.a.setValue(v5_2);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }

    public final bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return com.yunke.rpa.business.interaction.dataengine.c0.a(((com.yunke.api.rpa.model.DYWssInfo) p1));
    }
}
