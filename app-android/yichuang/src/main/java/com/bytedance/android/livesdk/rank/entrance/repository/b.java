package com.bytedance.android.livesdk.rank.entrance.repository;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.rank.RankEntranceInfo;
import com.bytedance.android.livesdk.rank.RankEntrancePage;
import com.bytedance.android.livesdk.rank.RankEntranceSingleInfo;
import com.bytedance.android.livesdk.rank.entrance.widget.VerticalRankEntranceItem;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AllRankEntranceRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\t2\u0006\u0010\u0000\u001a\u00020\u0001H\u0002\u001a\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\b\u0012\u0004\u0012\u00020\n0\u0007H\u0002\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\tH\u0002\"\u001b\u0010\u0000\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\r"}, d2 = {"noShop", "", "getNoShop", "()Z", "noShop$delegate", "Lkotlin/Lazy;", "getVerticalItems", "", "Lcom/bytedance/android/livesdk/rank/entrance/widget/VerticalRankEntranceItem;", "Lcom/bytedance/android/livesdk/rank/RankEntranceInfo;", "Lcom/bytedance/android/livesdk/rank/RankEntranceSingleInfo;", "keepGlobalEntrancesOnly", "", "liverank-impl_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b {
    private static final g a = h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    /* compiled from: AllRankEntranceRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<Boolean> {
        public static final a a = new a();

        a() {
            super(0);
        }

        public final boolean a() {
            return false;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(a.a(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable<VerticalRankEntranceItem> b(RankEntranceInfo rankEntranceInfo, boolean z) {
        List<RankEntranceSingleInfo> list;
        if (z) {
            list = rankEntranceInfo.rankPagesNoShop;
        } else {
            list = rankEntranceInfo.rankPages;
        }
        if (list == null) {
            list = s.a();
        }
        return b((Iterable<? extends RankEntranceSingleInfo>) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(RankEntranceInfo rankEntranceInfo) {
        List<RankEntranceSingleInfo> list;
        List<RankEntranceSingleInfo> list2;
        List<RankEntranceSingleInfo> list3;
        List<RankEntranceSingleInfo> list4 = rankEntranceInfo.rankPages;
        List<RankEntranceSingleInfo> list5 = null;
        if (list4 != null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (Object obj : iterable) {
                if (((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).position == 0) {
                    collection.add(obj);
                }
            }
            list = (List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            list = null;
        }
        rankEntranceInfo.rankPages = list;
        List<RankEntranceSingleInfo> list6 = rankEntranceInfo.rankPagesNoShop;
        if (list6 != null) {
            Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(list6, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (Object obj2 : iterable2) {
                if (((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(obj2, RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).position == 0) {
                    collection2.add(obj2);
                }
            }
            list2 = (List) ZeusTransformUtils.preCheckCast(collection2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            list2 = null;
        }
        rankEntranceInfo.rankPagesNoShop = list2;
        List<RankEntranceSingleInfo> list7 = rankEntranceInfo.defaultPages;
        if (list7 != null) {
            Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast(list7, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (Object obj3 : iterable3) {
                if (((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(obj3, RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).position == 0) {
                    collection3.add(obj3);
                }
            }
            list3 = (List) ZeusTransformUtils.preCheckCast(collection3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } else {
            list3 = null;
        }
        rankEntranceInfo.defaultPages = list3;
        List<RankEntranceSingleInfo> list8 = rankEntranceInfo.defaultPagesNoShop;
        if (list8 != null) {
            Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list8, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection4 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            for (Object obj4 : iterable4) {
                if (((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(obj4, RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).position == 0) {
                    collection4.add(obj4);
                }
            }
            list5 = (List) ZeusTransformUtils.preCheckCast(collection4, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        rankEntranceInfo.defaultPagesNoShop = list5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable<VerticalRankEntranceItem> b(Iterable<? extends RankEntranceSingleInfo> iterable) {
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (Object obj : iterable2) {
            if (((RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(obj, RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).position == 1) {
                collection.add(obj);
            }
        }
        Iterable iterable3 = (Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable3, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Iterator it = iterable3.iterator();
        while (it.hasNext()) {
            RankEntranceSingleInfo rankEntranceSingleInfo = (RankEntranceSingleInfo) ZeusTransformUtils.preCheckCast(it.next(), RankEntranceSingleInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List<RankEntrancePage> list = rankEntranceSingleInfo.pages;
            l.b(list, "rank.pages");
            Iterable iterable4 = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Collection collection3 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable4, 10)), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = iterable4.iterator();
            while (it2.hasNext()) {
                RankEntrancePage rankEntrancePage = (RankEntrancePage) ZeusTransformUtils.preCheckCast(it2.next(), RankEntrancePage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String str = rankEntrancePage.content;
                l.b(str, "page.content");
                int i = rankEntrancePage.contentType;
                int i2 = rankEntrancePage.rankType;
                ImageModel imageModel = rankEntranceSingleInfo.icon;
                if (imageModel == null) {
                    imageModel = new ImageModel();
                }
                collection3.add(new VerticalRankEntranceItem(str, i, i2, imageModel));
            }
            collection2.add((List) ZeusTransformUtils.preCheckCast(collection3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        return (Iterable) ZeusTransformUtils.preCheckCast(s.b((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
