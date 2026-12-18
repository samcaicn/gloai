package com.bytedance.android.livesdk.feed.squarefeed.filter;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.b_.b;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feed.a;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.feed.k_.d;
import com.bytedance.android.livesdk.feed.k_.e;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: FeedItemFilter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fJ2\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/feed/squarefeed/filter/FeedItemFilter;", "Lcom/bytedance/android/livesdk/feed/model/ItemFilter;", "()V", "feedUrl", "", "newFeedStyle", "", "getNewFeedStyle", "()Z", "setNewFeedStyle", "(Z)V", "tabItemPos", "Landroidx/lifecycle/MutableLiveData;", "", "getTabItemPos", "onItemFilter", "", IHostAction.BUNDLE_URL, "items", "", "Lcom/bytedance/android/live/base/model/feed/FeedItem;", "extra", "Lcom/bytedance/android/live/base/model/feed/FeedExtra;", "initial", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.squarefeed.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class FeedItemFilter implements e {
    private boolean a;
    private String b;
    private final MutableLiveData<Integer> c = new MutableLiveData<>();

    @Override // com.bytedance.android.livesdk.feed.k_.e
    public void onItemFilter(String str, List<FeedItem> list, a aVar, boolean z) {
        FeedItem feedItem;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "items");
        if (Lists.isEmpty(list2) || aVar == null) {
            return;
        }
        this.b = str;
        String str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            try {
                str2 = Uri.parse(str).getQueryParameter("style");
            } catch (Exception unused) {
            }
        }
        if (z) {
            ListIterator listIterator = list2.listIterator();
            while (listIterator.hasNext()) {
                FeedItem feedItem2 = (FeedItem) ZeusTransformUtils.preCheckCast(listIterator.next(), FeedItem.class, "com.byted.broadcast.lite");
                if ((feedItem2 != null && feedItem2.type == 1001) || ((feedItem2 != null && feedItem2.type == 1002) || (feedItem2 != null && feedItem2.type == 1003))) {
                    listIterator.remove();
                }
            }
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                FeedItem feedItem3 = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
                if (feedItem3 != null && feedItem3.type == 6) {
                    if (feedItem3.bannerContainer != null) {
                        b bVar = feedItem3.bannerContainer;
                        l.b(bVar, "item.bannerContainer");
                        if (!CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(bVar.a(), Collection.class, "com.byted.broadcast.lite"))) {
                            b bVar2 = feedItem3.bannerContainer;
                            l.b(bVar2, "item.bannerContainer");
                            feedItem3.banners = bVar2.a();
                        }
                    }
                    it.remove();
                }
            }
            int size = list2.size();
            SettingKey<Integer> settingKey = LiveFeedSettings.FEED_LIVE_BANNER_POSITION;
            l.b(settingKey, "LiveFeedSettings.FEED_LIVE_BANNER_POSITION");
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num != null && num.intValue() == 0 && aVar.g != null) {
                b bVar3 = aVar.g;
                l.b(bVar3, "extra.bannerContainer");
                if (Lists.notEmpty(bVar3.a()) && (!l.a("5", str2))) {
                    FeedItem feedItem4 = new FeedItem();
                    feedItem4.type = 1001;
                    b bVar4 = aVar.g;
                    l.b(bVar4, "extra.bannerContainer");
                    feedItem4.banners = bVar4.a();
                    list2.add((list2.size() <= 0 || (feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(list2.get(0), FeedItem.class, "com.byted.broadcast.lite")) == null || feedItem.type != 1004) ? 0 : 1, feedItem4);
                }
            }
            List list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                FeedItem feedItem5 = (FeedItem) ZeusTransformUtils.preCheckCast(it2.next(), FeedItem.class, "com.byted.broadcast.lite");
                if (feedItem5 != null && feedItem5.type == 2) {
                    list3.add(feedItem5);
                    it2.remove();
                }
            }
            if (!Lists.isEmpty(list3) && !this.a) {
                d dVar = new d(list3);
                dVar.type = 1004;
                dVar.resId = "";
                dVar.item = (com.bytedance.android.live.base.model.d) ZeusTransformUtils.preCheckCast((Object) null, com.bytedance.android.live.base.model.d_.class, "com.byted.broadcast.lite");
                list2.add(0, dVar);
            }
            SettingKey<Integer> settingKey2 = LiveFeedSettings.FEED_LIVE_BANNER_POSITION;
            l.b(settingKey2, "LiveFeedSettings.FEED_LIVE_BANNER_POSITION");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num2 == null || num2.intValue() != 1 || aVar.g == null) {
                return;
            }
            b bVar5 = aVar.g;
            l.b(bVar5, "extra.bannerContainer");
            if (bVar5.a() != null) {
                b bVar6 = aVar.g;
                l.b(bVar6, "extra.bannerContainer");
                if (bVar6.a().size() <= 0 || !(!l.a("5", str2))) {
                    return;
                }
                FeedItem feedItem6 = new FeedItem();
                feedItem6.type = 1001;
                b bVar7 = aVar.g;
                l.b(bVar7, "extra.bannerContainer");
                feedItem6.banners = bVar7.a();
                if (size % 2 == 0) {
                    list2.add(feedItem6);
                    return;
                } else {
                    list2.add(list2.size() - 1, feedItem6);
                    return;
                }
            }
            return;
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            FeedItem feedItem7 = (FeedItem) ZeusTransformUtils.preCheckCast(it3.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem7 != null && feedItem7.type == 6) {
                if (feedItem7.bannerContainer != null) {
                    b bVar8 = feedItem7.bannerContainer;
                    l.b(bVar8, "item.bannerContainer");
                    if (!CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(bVar8.a(), Collection.class, "com.byted.broadcast.lite"))) {
                        b bVar9 = feedItem7.bannerContainer;
                        l.b(bVar9, "item.bannerContainer");
                        feedItem7.banners = bVar9.a();
                    }
                }
                it3.remove();
            }
        }
    }
}
