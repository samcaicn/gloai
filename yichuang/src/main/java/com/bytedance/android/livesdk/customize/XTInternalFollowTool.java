package com.bytedance.android.livesdk.customize;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.a.d;
import com.bytedance.android.live.core.utils.ad;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.InternalFollowSyncContentConfig;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.customize.api.RelationSyncSwitch;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.user.j;
import com.bytedance.android.livesdk.user.XTFollowSyncUtils;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: XTInternalFollowTool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J4\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016J4\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000eH\u0016J\u001c\u0010\u0013\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016J*\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0017H\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\bH\u0016¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/livesdk/customize/XTInternalFollowTool;", "Lcom/bytedance/android/live/customize/IInternalFollowTool;", "()V", "getUnFollowDialogText", "Lio/reactivex/Observable;", "", "openUserId", "makeFollowByRoom", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "context", "Landroid/content/Context;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "paramBuilder", "Lkotlin/Function1;", "", "Lcom/bytedance/android/livesdk/user/FollowParams;", "makeUnFollowByRoom", "Lcom/bytedance/android/livesdk/user/UnFollowParams;", "shouldTreatAsFollowed", "followPair", "showFollowSyncDialog", "logExtra", "", "showToastWithFollowStateSyncCheck", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class XTInternalFollowTool implements IInternalFollowTool {

    /* compiled from: XTInternalFollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Lcom/bytedance/android/live/core/utils/functional/Optional;", "Lcom/bytedance/android/livesdk/customize/api/RelationSyncSwitch;", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T, R> implements Function<T, R> {
        public static final a a = new a();

        a() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public final String a(d<RelationSyncSwitch> dVar) {
            RelationSyncSwitch relationSyncSwitch;
            l.d(dVar, "it");
            RelationSyncSwitch relationSyncSwitch2 = (RelationSyncSwitch) ZeusTransformUtils.preCheckCast(ad.a(dVar), RelationSyncSwitch.class, "com.byted.broadcast.lite");
            if (relationSyncSwitch2 != null && relationSyncSwitch2.getFollowedSync() && (relationSyncSwitch = (RelationSyncSwitch) ZeusTransformUtils.preCheckCast(ad.a(dVar), RelationSyncSwitch.class, "com.byted.broadcast.lite")) != null && relationSyncSwitch.getFollowerSync()) {
                SettingKey<InternalFollowSyncContentConfig> settingKey = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
                l.b(settingKey, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
                String e = ((InternalFollowSyncContentConfig) ZeusTransformUtils.preCheckCast(settingKey.getValue(), InternalFollowSyncContentConfig.class, "com.byted.broadcast.lite")).getE();
                String d = e.a.a.a.a_.a.d((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                l.b(d, "ToolUtils.getApplicationName(ResUtil.getContext())");
                return n.a(e, "{host}", d, false, 4, (Object) null);
            }
            return an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_un_follow_title, "string", "ttlive_live_profile_un_follow_title"));
        }
    }

    /* compiled from: XTInternalFollowTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "allow", "", "apply", "(Ljava/lang/Boolean;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ Function1 a;

        b(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
        }

        public final Observable<FollowPair> a(final Boolean bool) {
            l.d(bool, "allow");
            return TTLiveSDKContext.getHostService().g().a((com.bytedance.android.livesdk.user.b) ZeusTransformUtils.preCheckCast(this.a.invoke(bool), com.bytedance.android.livesdk.user.b.class, "com.byted.broadcast.lite")).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.livesdk.customize.XTInternalFollowTool.b.1
                public /* synthetic */ Object apply(Object obj) {
                    return a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
                }

                public final FollowPair a(FollowPair followPair) {
                    l.d(followPair, "it");
                    Boolean bool2 = bool;
                    l.b(bool2, "allow");
                    followPair.setSyncFollow(bool2.booleanValue());
                    return followPair;
                }
            }, Function.class, "com.byted.broadcast.lite"));
        }
    }

    public XTInternalFollowTool() {
        e.a((Class<IService>) IInternalFollowTool.class, (IService) ZeusTransformUtils.preCheckCast(this, IService.class, "com.byted.broadcast.lite"));
    }

    public Observable<FollowPair> makeFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends com.bytedance.android.livesdk.user.b> paramBuilder) {
        User owner;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(paramBuilder, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function1, "paramBuilder");
        com.bytedance.android.livesdk.user.b bVar = (com.bytedance.android.livesdk.user.b) ZeusTransformUtils.preCheckCast(function1.invoke(false), com.bytedance.android.livesdk.user.b.class, "com.byted.broadcast.lite");
        if (!com.bytedance.android.live.base.f.a_.a((room == null || (owner = room.getOwner()) == null) ? null : owner.getUserId(), bVar.a)) {
            Observable<FollowPair> a2 = TTLiveSDKContext.getHostService().g().a(bVar);
            l.b(a2, "TTLiveSDKContext.getHost…ser().follow(followParam)");
            return a2;
        }
        o oVar = o.a;
        String ownerUserId = room != null ? room.getOwnerUserId() : null;
        if (ownerUserId == null) {
            ownerUserId = "";
        }
        Observable<FollowPair> flatMap = oVar.a(context2, ownerUserId).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(new b(function1), Function.class, "com.byted.broadcast.lite"));
        l.b(flatMap, "XTFollowSyncUtils.checkX…      }\n                }");
        return flatMap;
    }

    public Observable<FollowPair> makeUnFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends j> paramBuilder) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Function1 function1 = (Function1) ZeusTransformUtils.wrapperContextForParams(paramBuilder, Function1.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(function1, "paramBuilder");
        Observable<FollowPair> a2 = TTLiveSDKContext.getHostService().g().a((j) ZeusTransformUtils.preCheckCast(function1.invoke(false), j.class, "com.byted.broadcast.lite"));
        l.b(a2, "TTLiveSDKContext.getHost…r().unFollow(followParam)");
        return a2;
    }

    public void showToastWithFollowStateSyncCheck(Context context, Room room, FollowPair followPair) {
        l.d((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "context");
        l.d(room, "room");
        l.d(followPair, "followPair");
        l.b(room.getOwner(), "room.owner");
        if (!(!l.a(r3.getUserId(), followPair.getUserId())) && followPair.isSyncFollow()) {
            o.a.a();
        }
    }

    public boolean shouldTreatAsFollowed(Room room, FollowPair followPair) {
        return followPair == null || followPair.followStatus != 0;
    }

    public Observable<Boolean> showFollowSyncDialog(Context context, Map<String, String> logExtra) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(logExtra, Map.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(map, "logExtra");
        if (!o.a.b()) {
            Observable<Boolean> just = Observable.just(false);
            l.b(just, "Observable.just(false)");
            return just;
        }
        o oVar = o.a;
        String str = (String) ZeusTransformUtils.preCheckCast(map.get("scene"), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "watch";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(map.get("auth"), String.class, "com.byted.broadcast.lite");
        if (str2 == null) {
            str2 = "scope";
        }
        oVar.a(context2, str, str2);
        Observable<Boolean> just2 = Observable.just(true);
        l.b(just2, "Observable.just(true)");
        return just2;
    }

    public Observable<String> getUnFollowDialogText(String openUserId) {
        l.d(openUserId, "openUserId");
        Observable<String> map = o.a.a(openUserId).map((Function) ZeusTransformUtils.preCheckCast(a.a, Function.class, "com.byted.broadcast.lite"));
        l.b(map, "XTFollowSyncUtils.getFol…          }\n            }");
        return map;
    }
}
