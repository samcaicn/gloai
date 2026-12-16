package com.bytedance.android.livesdk.rank;

import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveRankMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j implements b {
    private static int a = 1;

    private static String a(String str) {
        return com.bytedance.android.live.core.c.e.a(str);
    }

    private static String b(String str) {
        return com.bytedance.android.live.core.c.e.b(str);
    }

    @Override // com.bytedance.android.livesdk.rank.b
    public void a(int i, Throwable th) {
        a(i, th, -1);
    }

    public void a(int i, Throwable th, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_msg", th != null ? th.getMessage() : "");
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.b.class)) {
            hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()));
        }
        if (i == com.bytedance.android.livesdk.rank.constant.a.b()) {
            hashMap.put("rank_hour_info", Integer.valueOf(i2));
        }
        com.bytedance.android.live.core.c.f.a(a(a(i)), 1, hashMap);
        com.bytedance.android.live.core.c.f.a(b(a(i)), 1, hashMap);
    }

    @Override // com.bytedance.android.livesdk.rank.b
    public void a(int i, com.bytedance.android.live.network.response.b bVar) {
        a(i, bVar, -1);
    }

    public void a(int i, com.bytedance.android.live.network.response.b bVar, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("rank_type", Integer.valueOf(i));
        hashMap.put("rank_numbers", Integer.valueOf(a(bVar)));
        if (i == com.bytedance.android.livesdk.rank.constant.a.b()) {
            hashMap.put("rank_hour_info", Integer.valueOf(i2));
            if (i2 == 1 && bVar != null && ZeusTransformUtils.instanceOf(bVar.data, com.bytedance.android.livesdk.rank.model.b.class)) {
                hashMap.put("rank_hour_hide", Boolean.valueOf(((com.bytedance.android.livesdk.rank.model.b) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.livesdk.rank.model.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).j));
            }
        }
        if (bVar != null) {
            hashMap.put("error_code", Integer.valueOf(bVar.statusCode));
        }
        com.bytedance.android.live.core.c.f.a(a(a(i)), 0, hashMap);
    }

    private static int a(com.bytedance.android.live.network.response.b bVar) {
        if (bVar == null) {
            return 0;
        }
        if (ZeusTransformUtils.instanceOf(bVar.data, com.bytedance.android.livesdk.rank.model.b.class)) {
            com.bytedance.android.livesdk.rank.model.b bVar2 = (com.bytedance.android.livesdk.rank.model.b) ZeusTransformUtils.preCheckCast(bVar.data, com.bytedance.android.livesdk.rank.model.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (bVar2.a != null) {
                return bVar2.a.size();
            }
            return 0;
        }
        if (!ZeusTransformUtils.instanceOf(bVar.data, CurrentRankListResponse.class)) {
            return 0;
        }
        CurrentRankListResponse currentRankListResponse = (CurrentRankListResponse) ZeusTransformUtils.preCheckCast(bVar.data, CurrentRankListResponse.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (currentRankListResponse.ranks != null) {
            return currentRankListResponse.ranks.size();
        }
        return 0;
    }

    private static String a(int i) {
        if (i == com.bytedance.android.livesdk.rank.constant.a.b()) {
            return "ttlive_hour_rank_api";
        }
        if (i == -1) {
            return "ttlive_watermelon_rank_api";
        }
        if (i == 7 || i == 9) {
            return "ttlive_week_rank_api";
        }
        if (i != 12) {
            switch (i) {
                case 16:
                    break;
                case 17:
                case 18:
                    return "ttlive_current_rank_api";
                default:
                    return "";
            }
        }
        return "ttlive_hour_rank_api";
    }
}
