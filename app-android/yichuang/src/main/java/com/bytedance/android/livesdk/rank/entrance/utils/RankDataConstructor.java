package com.bytedance.android.livesdk.rank.entrance.utils;

import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdk.rank.RankEntrancePage;
import com.bytedance.android.livesdk.rank.RankEntranceSingleInfo;
import com.bytedance.android.livesdk.rank.entrance.model.RankEntranceData;
import com.bytedance.android.livesdk.rank.entrance.model.RankPage;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: RankDataConstructor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J$\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\r2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0002¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/rank/entrance/utils/RankDataConstructor;", "", "()V", "constructDefaultRankEntranceData", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankEntranceData;", "rankEntranceInfo", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "transformRankEntranceData", "transformRankPage", "Lcom/bytedance/android/livesdk/rank/entrance/model/RankPage;", "rankEntrancePage", "Lcom/bytedance/android/livesdk/rank/RankEntrancePage;", "transformRankPageList", "", "", "rankPages", "Lcom/bytedance/android/livesdk/rank/RankEntranceSingleInfo;", "liverank-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.rank.entrance.f.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RankDataConstructor {
    public static final RankDataConstructor a = new RankDataConstructor();

    private RankDataConstructor() {
    }

    public final RankEntranceData a(RankEntranceInfo rankEntranceInfo) {
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (rankEntranceInfo == null) {
            return new RankEntranceData(list, false, false, null);
        }
        return new RankEntranceData(a(rankEntranceInfo.rankPages), rankEntranceInfo.displayKtv, rankEntranceInfo.hiddenEntrance, rankEntranceInfo.icon);
    }

    private final List<List<RankPage>> a(List<? extends RankEntranceSingleInfo> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<List<RankPage>> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                RankEntranceSingleInfo rankEntranceSingleInfo = (RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(it.next(), RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                List<RankPage> list4 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                List<RankEntrancePage> list5 = rankEntranceSingleInfo.pages;
                if (list5 != null) {
                    Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list5, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                    while (it2.hasNext()) {
                        list4.add(a.a((RankEntrancePage) ZeusTransformUtils.preCheckCast(it2.next(), RankEntrancePage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    }
                }
                if (!((Collection) ZeusTransformUtils.preCheckCast(list4, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                    list3.add(list4);
                }
            }
        }
        return list3;
    }

    private final RankPage a(RankEntrancePage rankEntrancePage) {
        String str;
        if (rankEntrancePage == null || (str = rankEntrancePage.content) == null) {
            str = "";
        }
        return new RankPage(str, rankEntrancePage != null ? rankEntrancePage.contentType : 0, rankEntrancePage != null ? rankEntrancePage.rankType : 0);
    }

    public final RankEntranceData b(RankEntranceInfo rankEntranceInfo) {
        if (rankEntranceInfo == null) {
            return new RankEntranceData((List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, false, null);
        }
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<RankEntranceSingleInfo> list2 = rankEntranceInfo.defaultPages;
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                List<RankEntrancePage> list3 = ((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(it.next(), RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).pages;
                l.b(list3, "rank.pages");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it2.hasNext()) {
                    RankEntrancePage rankEntrancePage = (RankEntrancePage) ZeusTransformUtils.preCheckCast(it2.next(), RankEntrancePage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    List list4 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    list4.add(a.a(rankEntrancePage));
                    if (!((Collection) ZeusTransformUtils.preCheckCast(list4, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty()) {
                        list.add(list4);
                    }
                }
            }
        }
        return new RankEntranceData(list, rankEntranceInfo.displayKtv, rankEntranceInfo.hiddenEntrance, rankEntranceInfo.icon);
    }
}
