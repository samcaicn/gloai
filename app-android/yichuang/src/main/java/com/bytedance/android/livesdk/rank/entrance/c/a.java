package com.bytedance.android.livesdk.rank.entrance.c;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.rank.IRankService;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DailyRankGotoLiveMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends f<C0009a, Object> {
    private com.bytedance.ies.sdk.widgets.a a;
    private com.bytedance.android.livesdk.rank.c b;

    @Override // com.bytedance.ies.web.jsbridge2.f
    public /* synthetic */ Object invoke(C0009a c0009a, g gVar) throws Exception {
        return a((C0009a) ZeusTransformUtils.preCheckCast(c0009a, C0009a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), gVar);
    }

    public a(com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.livesdk.rank.c cVar) {
        com.bytedance.android.livesdk.rank.c cVar2 = (com.bytedance.android.livesdk.rank.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.rank.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = aVar;
        this.b = cVar2;
    }

    public Object a(C0009a c0009a, g gVar) throws Exception {
        ((IRankService) ZeusTransformUtils.preCheckCast(e.a(IRankService.class), IRankService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).jump2Room((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a, c0009a.a, c0009a.c, c0009a.b, c0009a.d, c0009a.e, c0009a.f, this.b);
        return null;
    }

    /* compiled from: DailyRankGotoLiveMethod.java */
    /* renamed from: com.bytedance.android.livesdk.rank.entrance.c.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0009a {

        @SerializedName("rank_type")
        private String a;

        @SerializedName("rank")
        private String b;

        @SerializedName(Api.KEY_USER_ID)
        private String c;

        @SerializedName("room_ids")
        private long[] d;

        @SerializedName(IPerformanceManager.Params.room_id)
        private long e;

        @SerializedName("orientation")
        private int f;
    }
}
