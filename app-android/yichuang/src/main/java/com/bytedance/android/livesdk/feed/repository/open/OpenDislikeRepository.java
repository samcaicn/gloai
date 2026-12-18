package com.bytedance.android.livesdk.feed.repository.open;

import com.bytedance.android.live.base.model.live.DislikeResult;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.saas.middleware.store.FileUtils;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.feed.dislike.DislikeApi;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.open.OpenRoom;
import com.bytedance.android.livesdkapi.depend.model.open.OpenUser;
import com.bytedance.android.livesdkapi.feed.CommonCallback;
import com.bytedance.android.livesdkapi.feed.EnterParams;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableTransformer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenDislikeRepository.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/livesdk/feed/repository/open/OpenDislikeRepository;", "Lcom/bytedance/android/livesdkapi/feed/IDislikeRepository;", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "detach", "", "dislike", "", "enterParams", "Lcom/bytedance/android/livesdkapi/feed/EnterParams;", "openRoom", "Lcom/bytedance/android/livesdkapi/depend/model/open/OpenRoom;", "callback", "Lcom/bytedance/android/livesdkapi/feed/CommonCallback;", "logDislike", "livefeed_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.feed.repository.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class OpenDislikeRepository implements IDislikeRepository {
    private Disposable a = (Disposable) ZeusTransformUtils.preCheckCast(new CompositeDisposable(), Disposable.class, "com.byted.broadcast.lite");

    /* compiled from: OpenDislikeRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/live/base/model/live/DislikeResult;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.repository.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Consumer<d<DislikeResult>> {
        final /* synthetic */ CommonCallback a;

        a(CommonCallback commonCallback) {
            this.a = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final void a(d<DislikeResult> dVar) {
            this.a.onSuccess();
        }
    }

    /* compiled from: OpenDislikeRepository.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.feed.repository.a.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ CommonCallback a;

        b(CommonCallback commonCallback) {
            this.a = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(commonCallback, CommonCallback.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            CommonCallback commonCallback = this.a;
            l.b(th, "it");
            commonCallback.onFailed(th);
        }
    }

    public boolean dislike(EnterParams enterParams, OpenRoom openRoom, CommonCallback callback) {
        CommonCallback commonCallback = (CommonCallback) ZeusTransformUtils.wrapperContextForParams(callback, CommonCallback.class, "com.byted.broadcast.lite");
        l.d(enterParams, "enterParams");
        l.d(openRoom, "openRoom");
        l.d(commonCallback, "callback");
        SettingKey<Boolean> settingKey = LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED;
        l.b(settingKey, "LiveConfigSettingKeys.ENABLE_DISLIKE_IN_FEED");
        if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return false;
        }
        a(openRoom);
        String enterFromMerge = enterParams.getEnterFromMerge();
        String enterMethod = enterParams.getEnterMethod();
        DislikeApi dislikeApi = (DislikeApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(DislikeApi.class), DislikeApi.class, "com.byted.broadcast.lite");
        long id = openRoom.getId();
        OpenUser owner = openRoom.getOwner();
        Disposable subscribe = dislikeApi.dislikeRoomForDouyin(id, owner != null ? owner.getOpenId() : null, openRoom.getResId(), "", enterFromMerge, enterMethod, 1).compose((ObservableTransformer) ZeusTransformUtils.preCheckCast(j.a(), ObservableTransformer.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(commonCallback), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new b(commonCallback), Consumer.class, "com.byted.broadcast.lite"));
        l.b(subscribe, "LiveClient.get().getServ…ed(it)\n                })");
        this.a = subscribe;
        return true;
    }

    private final void a(OpenRoom openRoom) {
        String str;
        String openId;
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        i a2 = h.a().a(s.class);
        l.b(a2, FileUtils.FILTER);
        String str2 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_from_merge", str2);
        String str4 = (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite");
        if (str4 == null) {
            str4 = "";
        }
        map.put("enter_method", str4);
        map.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(openRoom.getId()));
        OpenUser owner = openRoom.getOwner();
        if (owner == null || (str = owner.getOpenId()) == null) {
            str = "";
        }
        map.put("anchor_id", str);
        map.put("action_type", "click");
        String resId = openRoom.getResId();
        if (resId == null) {
            resId = "";
        }
        map.put("request_id", resId);
        String logPb = openRoom.getLogPb();
        if (logPb == null) {
            logPb = "";
        }
        map.put(DefaultLivePlayerActivity.LOG_PB, logPb);
        OpenUser owner2 = openRoom.getOwner();
        if (owner2 != null && (openId = owner2.getOpenId()) != null) {
            str3 = openId;
        }
        map.put("to_user_id", str3);
        map.put("room_in_or_out", "out");
        map.put("is_ad", "no_ad");
        h.a().a("livesdk_dislike", map, new Object[0]);
    }

    public void detach() {
        this.a.dispose();
    }
}
