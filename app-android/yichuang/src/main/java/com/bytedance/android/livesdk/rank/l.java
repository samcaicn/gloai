package com.bytedance.android.livesdk.rank;

import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;

/* compiled from: RankService_MembersInjector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class l implements dagger.b<RankService> {
    public static void a(RankService rankService, Class<? extends LiveRecyclableWidget> cls) {
        rankService.dailyRankClass = cls;
    }

    public static void b(RankService rankService, Class<? extends LiveRecyclableWidget> cls) {
        rankService.rankEntranceClass = cls;
    }

    public static void c(RankService rankService, Class<? extends LiveRecyclableWidget> cls) {
        rankService.verticalRankEntranceClass = cls;
    }
}
