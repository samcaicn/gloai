package com.bytedance.android.livesdk.chatroom.utils;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.room.EnterConfig;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.pangle.PangleAdLogger;
import com.bytedance.android.livesdk.preview.LiveAdHelper;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.service.ILiveCallback;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: NewFeedStyleEntranceUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class q {
    private static boolean a = false;
    private static int b;
    private static CompositeDisposable c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NewFeedStyleEntranceUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        public static final Throwable a = new IllegalStateException("is fetching");
        public static final Throwable b = new IllegalStateException("no tab data");
        public static final Throwable c = new IllegalStateException("request is empty");
        public static final Throwable d = new RuntimeException("enter room failed.");
    }

    public static void a() {
        c = new CompositeDisposable();
    }

    public static void b() {
        CompositeDisposable compositeDisposable = c;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
            c = null;
        }
    }

    public static boolean a(Map<String, String> map) {
        return a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (EnterForTaskModel) null, (ILiveCallback<OpenRoom>) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00c2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(java.util.Map<java.lang.String, java.lang.String> r27, final com.bytedance.android.livesdk.chatroom.utils.EnterForTaskModel r28, com.bytedance.android.livesdkapi.service.ILiveCallback<com.bytedance.android.livesdkapi.depend.model.open.OpenRoom> r29) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.utils.q.a(java.util.Map, com.bytedance.android.livesdk.chatroom.n.e, com.bytedance.android.livesdkapi.service.ILiveCallback):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Pair a(com.bytedance.android.live.network.response.a aVar) throws Exception {
        ArrayList arrayList = new ArrayList(aVar.b);
        a(arrayList);
        if (!Lists.isEmpty(arrayList)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite"));
            }
        }
        return Pair.create(arrayList, aVar.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Pair pair) throws Exception {
        if (pair == null || Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")) || pair.second == null) {
            return;
        }
        Iterator it = ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem != null && ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a() != null) {
                feedItem.logPb = ((com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite")).a().toString();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ILiveCallback iLiveCallback, EnterForTaskModel enterForTaskModel, Map map, String str, long j, long j2, Pair pair) throws Exception {
        int i;
        String str2;
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        a = false;
        JSONObject jSONObject = new JSONObject();
        if (pair == null || Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")) || ((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).get(0) == null) {
            if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                i = R.string.ttlive_enter_feed_fail_try_again;
                str2 = "ttlive_enter_feed_fail_try_again";
            } else {
                i = R.string.ttlive_live_enter_failed;
                str2 = "ttlive_live_enter_failed";
            }
            au.a(ZeusTransformUtils.mapRes(i, "string", str2));
            if (iLiveCallback2 != null) {
                iLiveCallback2.onFailed(a.d);
            }
            glide.a("ttlive_feed_enter_all", 2, jSONObject);
            return;
        }
        glide.a("ttlive_feed_enter_all", 0, jSONObject);
        EnterConfig enterConfig = null;
        if (enterForTaskModel != null) {
            enterConfig = new EnterConfig();
            enterConfig.a(true);
            enterConfig.b(true);
            enterConfig.a(enterForTaskModel.getCoinTaskStatus());
            if (map2 != null && map2.containsKey("gift_id")) {
                enterConfig.a((String) ZeusTransformUtils.preCheckCast(map2.get("gift_id"), String.class, "com.byted.broadcast.lite"));
            }
        }
        Bundle a2 = a((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite"), (com.bytedance.android.live.base.model.feed.a) ZeusTransformUtils.preCheckCast(pair.second, com.bytedance.android.live.base.model.feed.a.class, "com.byted.broadcast.lite"), str, j, map2, enterConfig);
        a(a2, j2, (Map<String, String>) map2);
        a(j, a2);
        long id = ((FeedItem) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).get(0), FeedItem.class, "com.byted.broadcast.lite")).item.getId();
        if (map2 != null && map2.containsKey("enter_from_merge") && "live_treasure_box_task".equals(map2.get("enter_from_merge"))) {
            j b2 = j.b();
            StringBuilder sb = new StringBuilder();
            sb.append("fetchDrawFeed: NEED_LOG_SHOW=");
            sb.append(a2 != null ? a2.getString("live.intent.extra.EXTRA_LIVE_ENTER_NEED_LOG_SHOW", "false") : "false");
            b2.a("tqh_coin_task", sb.toString());
        }
        TTLiveSDKContext.getHostService().f().startLive((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTLiveSDK.hostService().appContext().context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), id, a2);
        if (iLiveCallback2 != null) {
            if (((FeedItem) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).get(0), FeedItem.class, "com.byted.broadcast.lite")).data != null) {
                iLiveCallback2.onSuccess(OpenRoomConverter.a(((FeedItem) ZeusTransformUtils.preCheckCast(((List) ZeusTransformUtils.preCheckCast(pair.first, List.class, "com.byted.broadcast.lite")).get(0), FeedItem.class, "com.byted.broadcast.lite")).data));
            } else {
                iLiveCallback2.onFailed(a.d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(ILiveCallback iLiveCallback, Throwable th) throws Exception {
        int i;
        String str;
        ILiveCallback iLiveCallback2 = (ILiveCallback) ZeusTransformUtils.wrapperContextForParams(iLiveCallback, ILiveCallback.class, "com.byted.broadcast.lite");
        a = false;
        JSONObject jSONObject = new JSONObject();
        if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            i = R.string.ttlive_enter_feed_fail_try_again;
            str = "ttlive_enter_feed_fail_try_again";
        } else {
            i = R.string.ttlive_live_enter_failed;
            str = "ttlive_live_enter_failed";
        }
        au.a(ZeusTransformUtils.mapRes(i, "string", str));
        if (iLiveCallback2 != null) {
            iLiveCallback2.onFailed(a.d);
        }
        com.bytedance.android.live.core.monitor.a.a(jSONObject, "error_msg", th.toString());
        glide.a("ttlive_feed_enter_all", 1, jSONObject);
        glide.a("ttlive_feed_enter_error", 1, jSONObject);
        com.bytedance.android.live.core.b_.a.b("NewFeedStyleEntranceUtils", th);
    }

    private static String a(String str, EnterForTaskModel enterForTaskModel) {
        return ChannelIdUtils.a(str, enterForTaskModel.getChannelId());
    }

    private static void a(Bundle bundle, long j, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (bundle == null || map2 == null || !map2.containsKey("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME") || !map2.containsKey("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE")) {
            return;
        }
        try {
            String str = (String) ZeusTransformUtils.preCheckCast(map2.get("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME"), String.class, "com.byted.broadcast.lite");
            if (str != null) {
                bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", Long.parseLong(str));
                bundle.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_with_feed");
                bundle.putLong("live.intent.extra.EXTRA_FEED_REQUEST_START_TIME", j);
                bundle.putLong("live.intent.extra.EXTRA_FEED_REQUEST_END_TIME", System.currentTimeMillis());
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private static void a(FeedItem feedItem) {
        if (feedItem == null) {
            return;
        }
        boolean z = true;
        if (feedItem.type != 1 && feedItem.type != 2 && feedItem.type != 14) {
            z = false;
        }
        if (z && ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite");
            PangleAdLogger.a.a().a(room.getId(), feedItem.type);
            room.adRawString = feedItem.adRawString;
            room.setLog_pb(feedItem.logPb);
            if (room.getOwner() != null) {
                room.getOwner().setLogPb(feedItem.logPb);
            }
            room.setRequestId(feedItem.resId);
            if (((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                room.adRawString = feedItem.adRawString;
            }
        }
    }

    private static void a(List<FeedItem> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list2)) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(it.next(), FeedItem.class, "com.byted.broadcast.lite");
            if (feedItem != null && feedItem.item == null) {
                try {
                    feedItem.item = feedItem.getRoom();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static Bundle a(List<FeedItem> list, com.bytedance.android.live.base.model.feed.a aVar, String str, long j, Map<String, String> map, EnterConfig enterConfig) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        FeedItem feedItem = (FeedItem) ZeusTransformUtils.preCheckCast(list2.get(0), FeedItem.class, "com.byted.broadcast.lite");
        boolean z = ((FeedItem) ZeusTransformUtils.preCheckCast(list2.get(0), FeedItem.class, "com.byted.broadcast.lite")).isRecommendCard;
        String str2 = ((FeedItem) ZeusTransformUtils.preCheckCast(list2.get(0), FeedItem.class, "com.byted.broadcast.lite")).liveReason;
        Bundle a2 = (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) ? null : a(feedItem, aVar);
        if (a2 == null) {
            if (map2 != null && map2.containsKey("enter_from_merge") && "live_treasure_box_task".equals(map2.get("enter_from_merge"))) {
                j.b().a("tqh_coin_task", "getBundle: 未添加NEED_LOG_SHOW参数");
            }
            return new Bundle();
        }
        if (enterConfig != null) {
            enterConfig.a(a2);
        }
        a2.putString("live.intent.extra.EXTRA_LIVE_FEED_URL_NEW", str);
        a2.putString("live.intent.extra.ENTER_TYPE", "click");
        a2.putBoolean("live.intent.extra.EXTRA_LIVE_ENTER_NEED_LOG_SHOW", true);
        a2.putString("live.intent.extra.FEED_URL", str);
        a2.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
        a2.putString("enter_from_live_source", "live_square");
        a2.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        a2.putLong("live.intent.extra.LOAD_DURATION", j);
        a2.putLong("live.intent.extra.LOADING_SHOW", j);
        if (map2 != null && map2.containsKey("enter_from_merge")) {
            a2.putString("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(map2.get("enter_from_merge"), String.class, "com.byted.broadcast.lite"));
            if ("live_treasure_box_task".equals(map2.get("enter_from_merge"))) {
                j.b().a("tqh_coin_task", "getBundle: 金币入口点击-构建bundle");
            }
        } else {
            a2.putString("enter_from_merge", "live_merge");
        }
        if (map2 != null && map2.containsKey("enter_method")) {
            a2.putString("enter_method", (String) ZeusTransformUtils.preCheckCast(map2.get("enter_method"), String.class, "com.byted.broadcast.lite"));
        } else {
            a2.putString("enter_method", "live_cover");
        }
        a2.putString("enter_from_merge_recommend", z ? "pop_card" : null);
        if (TextUtils.isEmpty(str2)) {
            str2 = null;
        }
        a2.putString("live_reason", str2);
        Bundle bundle = new Bundle();
        bundle.putAll(a2);
        if (map2 != null && map2.containsKey("enter_from_merge")) {
            bundle.putString("enter_from_merge", (String) ZeusTransformUtils.preCheckCast(map2.get("enter_from_merge"), String.class, "com.byted.broadcast.lite"));
            map2.remove("enter_from_merge");
        }
        if (map2 != null && map2.containsKey("enter_method")) {
            bundle.putString("enter_method", (String) ZeusTransformUtils.preCheckCast(map2.get("enter_method"), String.class, "com.byted.broadcast.lite"));
            map2.remove("enter_method");
        }
        if (map2 != null && map2.containsKey("ugp_tasktoken")) {
            bundle.putString("ugp_tasktoken", (String) ZeusTransformUtils.preCheckCast(map2.get("ugp_tasktoken"), String.class, "com.byted.broadcast.lite"));
            map2.remove("ugp_tasktoken");
        }
        if (enterConfig == null) {
            if (map2 != null && map2.containsKey("pop_type")) {
                bundle.putString("pop_type", (String) ZeusTransformUtils.preCheckCast(map2.get("pop_type"), String.class, "com.byted.broadcast.lite"));
                map2.remove("pop_type");
            }
            if (map2 != null && map2.containsKey("gift_id")) {
                bundle.putString("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID", (String) ZeusTransformUtils.preCheckCast(map2.get("gift_id"), String.class, "com.byted.broadcast.lite"));
                map2.remove("gift_id");
            }
        } else {
            map2.remove("pop_type");
            map2.remove("gift_id");
        }
        if (map2 != null && map2.containsKey("campaign_task_token")) {
            a2.putString("campaign_task_token", (String) ZeusTransformUtils.preCheckCast(map2.get("campaign_task_token"), String.class, "com.byted.broadcast.lite"));
            bundle.putBoolean("live.intent.extra.EXTRA_LIVE_ENTER_NEED_LOG_SHOW", true);
        }
        if (map2 != null && map2.containsKey("campaign_task_timer_interval")) {
            a2.putInt("campaign_task_timer_interval", Integer.parseInt((String) ZeusTransformUtils.preCheckCast(map2.get("campaign_task_timer_interval"), String.class, "com.byted.broadcast.lite")));
        }
        if (map2 != null && map2.containsKey("campaign_task_timer_left_times")) {
            a2.putInt("campaign_task_timer_left_times", Integer.parseInt((String) ZeusTransformUtils.preCheckCast(map2.get("campaign_task_timer_left_times"), String.class, "com.byted.broadcast.lite")));
        }
        if (map2 != null && map2.containsKey("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB")) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(map2.get("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB"), String.class, "com.byted.broadcast.lite");
            if (!TextUtils.isEmpty(str3)) {
                a2.putString("live.intent.extra.ENTER_ROOM_ENTER_FROM_TOB", str3);
            }
        }
        a2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>(list2.size());
        int size = list2.size();
        for (int i = 1; i < size; i++) {
            Bundle a3 = a((FeedItem) ZeusTransformUtils.preCheckCast(list2.get(i), FeedItem.class, "com.byted.broadcast.lite"), aVar);
            if (a3 != null) {
                if (!TextUtils.isEmpty(((FeedItem) ZeusTransformUtils.preCheckCast(list2.get(i), FeedItem.class, "com.byted.broadcast.lite")).adRawString) && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    a3.putString("data_live_effect_ad_log_extra_string", ((FeedItem) ZeusTransformUtils.preCheckCast(list2.get(i), FeedItem.class, "com.byted.broadcast.lite")).adRawString);
                }
                sparseArray.put(i, a3);
            }
        }
        a2.putSparseParcelableArray("live.intent.extra.MORE_BUNDLE", sparseArray);
        if (feedItem != null && ZeusTransformUtils.instanceOf(feedItem.item, Room.class) && !TextUtils.isEmpty(feedItem.adRawString) && ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_HANDLE_AD_IN_NewFeedStyleEntranceUtils.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            d.a_.a(a2, (Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite"));
        }
        if (aVar != null) {
            a2.putBoolean("live.intent.extra.HAS_MORE", aVar.hasMore);
            a2.putLong("live.intent.extra.MAX_TIME", aVar.e);
            a2.putString("live.intent.extra.UNREAD_ID", aVar.c);
        }
        if (map2 != null && !map2.isEmpty()) {
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str4 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (!StringUtils.isEmpty(str4)) {
                    bundle.putString(str4, (String) ZeusTransformUtils.preCheckCast(map2.get(str4), String.class, "com.byted.broadcast.lite"));
                }
            }
        }
        return a2;
    }

    private static Bundle a(FeedItem feedItem, com.bytedance.android.live.base.model.feed.a aVar) {
        if (feedItem == null || feedItem.item == null || !ZeusTransformUtils.instanceOf(feedItem.item, Room.class)) {
            return null;
        }
        Bundle buildRoomArgs = ArgumentsBuilder.buildRoomArgs((Room) ZeusTransformUtils.preCheckCast(feedItem.item, Room.class, "com.byted.broadcast.lite"));
        if (aVar != null) {
            try {
                buildRoomArgs.putString("live.intent.extra.LOG_PB", String.valueOf(aVar.a()));
                buildRoomArgs.putString(DefaultLivePlayerActivity.LOG_PB, String.valueOf(aVar.a()));
                if (TextUtils.isEmpty(aVar.f) && !TextUtils.isEmpty(String.valueOf(aVar.a()))) {
                    aVar.f = new JSONObject(aVar.a().toString()).getString("impr_id");
                }
                buildRoomArgs.putString("live.intent.extra.REQUEST_ID", aVar.f);
                buildRoomArgs.putString("request_id", aVar.f);
                buildRoomArgs.putString("enter_from_merge_recommend", feedItem.isRecommendCard ? "pop_card" : null);
                if (!TextUtils.isEmpty(feedItem.liveReason)) {
                    buildRoomArgs.putString("live_reason", feedItem.liveReason);
                }
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("NewFeedStyleEntranceUtils", e);
            }
        }
        return buildRoomArgs;
    }

    private static void a(long j, Bundle bundle) {
        HashMap hashMap = new HashMap();
        if (j <= 0 || bundle == null) {
            return;
        }
        hashMap.put("duration", String.valueOf(SystemClock.elapsedRealtime() - j));
        hashMap.put("enter_from_merge", "live_merge");
        hashMap.put("enter_method", "live_cover");
        hashMap.put("anchor_id", String.valueOf(bundle.getString("anchor_id")));
        hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(bundle.getLong("live.intent.extra.ROOM_ID", 0L)));
        hashMap.put("request_id", bundle.getString("live.intent.extra.REQUEST_ID", ""));
        hashMap.put("action_type", "click");
        hashMap.put("live_window_mode", "full_screen");
        hashMap.put(DefaultLivePlayerActivity.LOG_PB, bundle.getString("live.intent.extra.LOG_PB", ""));
        h.a().a("livesdk_new_style_feed_duration", hashMap, new Object[0]);
    }
}
