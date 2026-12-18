package com.bytedance.android.livesdk.user;

import android.content.Context;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.HostInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.customize.IInternalFollowTool;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.customize.api.UserSetting;
import com.bytedance.android.livesdk.customize.api.UserSettingApi;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.t;

/* compiled from: FollowToolUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0002J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\nH\u0002J4\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00140\u0013H\u0007J4\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u0013H\u0007J\u001c\u0010\u0017\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0007J \u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0010H\u0007¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/user/FollowToolUtil;", "", "()V", "getFollowStateSyncAuth", "Lio/reactivex/Observable;", "", "ctx", "Landroid/content/Context;", "logExtra", "", "", "getFollowingStateLogParamFromRoom", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getSecretUserName", "makeFollowByRoom", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "context", "paramBuilder", "Lkotlin/Function1;", "Lcom/bytedance/android/livesdk/user/FollowParams;", "makeUnFollowByRoom", "Lcom/bytedance/android/livesdk/user/UnFollowParams;", "shouldTreatAsFollowed", "followPair", "showToastWithFollowStateSyncCheck", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.user.FollowToolUtil, reason: from Kotlin metadata */
/* loaded from: /Volumes/FollowToolUtil/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class FollowToolUtil {
    public static final FollowToolUtil a = new FollowToolUtil();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FollowToolUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u00012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "kotlin.jvm.PlatformType", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/customize/api/UserSetting;", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.FollowToolUtil$a */
    /* loaded from: /Volumes/FollowToolUtil/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ Context a;
        final /* synthetic */ Map b;

        a(Context context, Map map) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = map2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.live.network.response.FollowToolUtil) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.FollowToolUtil.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Observable<Boolean> a(com.bytedance.android.live.network.response.FollowToolUtil<UserSetting> dVar) {
            kotlin.jvm.internal.l.FollowToolUtil(dVar, "it");
            UserSetting userSetting = (UserSetting) ZeusTransformUtils.preCheckCast(dVar.data, UserSetting.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (dVar.statusCode != 0 || userSetting == null) {
                return ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showFollowSyncDialog(this.a, this.b);
            }
            if (userSetting.allowFollowSyncToHost == 1) {
                Observable<Boolean> just = PublishSubject.just(true);
                kotlin.jvm.internal.l.b(just, "PublishSubject.just(true)");
                return just;
            }
            return ((IInternalFollowTool) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IInternalFollowTool.class), IInternalFollowTool.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).showFollowSyncDialog(this.a, this.b);
        }
    }

    /* compiled from: FollowToolUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "allow", "", "apply", "(Ljava/lang/Boolean;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.FollowToolUtil$b */
    /* loaded from: /Volumes/FollowToolUtil/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ Function1 a;

        b(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Observable<FollowPair> a(final Boolean bool) {
            kotlin.jvm.internal.l.FollowToolUtil(bool, "allow");
            return TTLiveSDKContext.getHostService().g().a((com.bytedance.android.livesdk.user.b) ZeusTransformUtils.preCheckCast(this.a.invoke(bool), com.bytedance.android.livesdk.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.livesdk.user.FollowToolUtil.b.1
                public /* synthetic */ Object apply(Object obj) {
                    return a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final FollowPair a(FollowPair followPair) {
                    kotlin.jvm.internal.l.FollowToolUtil(followPair, "it");
                    Boolean bool2 = bool;
                    kotlin.jvm.internal.l.b(bool2, "allow");
                    followPair.setSyncFollow(bool2.booleanValue());
                    return followPair;
                }
            }, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: FollowToolUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "kotlin.jvm.PlatformType", "allow", "", "apply", "(Ljava/lang/Boolean;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.user.FollowToolUtil$c */
    /* loaded from: /Volumes/FollowToolUtil/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c<T, R> implements Function<T, ObservableSource<? extends R>> {
        final /* synthetic */ Function1 a;

        c(Function1 function1) {
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Observable<FollowPair> a(final Boolean bool) {
            kotlin.jvm.internal.l.FollowToolUtil(bool, "allow");
            return TTLiveSDKContext.getHostService().g().a((j) ZeusTransformUtils.preCheckCast(this.a.invoke(bool), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.livesdk.user.FollowToolUtil.c.1
                public /* synthetic */ Object apply(Object obj) {
                    return a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }

                public final FollowPair a(FollowPair followPair) {
                    kotlin.jvm.internal.l.FollowToolUtil(followPair, "it");
                    Boolean bool2 = bool;
                    kotlin.jvm.internal.l.b(bool2, "allow");
                    followPair.setSyncFollow(bool2.booleanValue());
                    return followPair;
                }
            }, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    private FollowToolUtil() {
    }

    @JvmStatic
    public static final Observable<FollowPair> a(Context context, Room room, Function1<? super Boolean, ? extends com.bytedance.android.livesdk.user.b> function1) {
        Observable<FollowPair> a2;
        RoomAuthStatus roomAuthStatus;
        User owner;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.FollowToolUtil(context2, "context");
        kotlin.jvm.internal.l.FollowToolUtil(function12, "paramBuilder");
        com.bytedance.android.livesdk.user.b bVar = (com.bytedance.android.livesdk.user.b) ZeusTransformUtils.preCheckCast(function12.invoke(false), com.bytedance.android.livesdk.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!com.bytedance.android.live.base.f.a_.a((room == null || (owner = room.getOwner()) == null) ? null : owner.getUserId(), bVar.a)) {
            Observable<FollowPair> a3 = TTLiveSDKContext.getHostService().g().a(bVar);
            kotlin.jvm.internal.l.b(a3, "TTLiveSDKContext.getHost…ser().follow(followParam)");
            return a3;
        }
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.useHostInfo == 1) {
            FollowToolUtil followToolUtil = a;
            a2 = followToolUtil.a(context2, ak.a(t.a("relationships_authorization_type", followToolUtil.a(room)))).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(new b(function12), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            a2 = TTLiveSDKContext.getHostService().g().a(bVar);
        }
        kotlin.jvm.internal.l.b(a2, "if (room?.roomAuthStatus…ow(followParam)\n        }");
        return a2;
    }

    @JvmStatic
    public static final Observable<FollowPair> b(Context context, Room room, Function1<? super Boolean, ? extends j> function1) {
        Observable<FollowPair> a2;
        RoomAuthStatus roomAuthStatus;
        User owner;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.FollowToolUtil(context2, "context");
        kotlin.jvm.internal.l.FollowToolUtil(function12, "paramBuilder");
        j jVar = (j) ZeusTransformUtils.preCheckCast(function12.invoke(false), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!com.bytedance.android.live.base.f.a_.a((room == null || (owner = room.getOwner()) == null) ? null : owner.getUserId(), jVar.a)) {
            Observable<FollowPair> a3 = TTLiveSDKContext.getHostService().g().a(jVar);
            kotlin.jvm.internal.l.b(a3, "TTLiveSDKContext.getHost…r().unFollow(followParam)");
            return a3;
        }
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.useHostInfo == 1) {
            FollowToolUtil followToolUtil = a;
            a2 = followToolUtil.a(context2, ak.a(t.a("relationships_authorization_type", followToolUtil.a(room)))).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(new c(function12), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            a2 = TTLiveSDKContext.getHostService().g().a(jVar);
        }
        kotlin.jvm.internal.l.b(a2, "if (room?.roomAuthStatus…ow(followParam)\n        }");
        return a2;
    }

    @JvmStatic
    public static final void a(Context context, Room room, FollowPair followPair) {
        RoomAuthStatus roomAuthStatus;
        kotlin.jvm.internal.l.FollowToolUtil((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "context");
        kotlin.jvm.internal.l.FollowToolUtil(room, "room");
        kotlin.jvm.internal.l.FollowToolUtil(followPair, "followPair");
        kotlin.jvm.internal.l.b(room.getOwner(), "room.owner");
        if ((!kotlin.jvm.internal.l.a(r9.getUserId(), followPair.getUserId())) || (roomAuthStatus = room.getRoomAuthStatus()) == null || roomAuthStatus.useHostInfo != 1 || followPair.followStatus == 0) {
            return;
        }
        if (followPair.isSyncFollow()) {
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "room.owner");
            FollowInfo followInfo = owner.getFollowInfo();
            kotlin.jvm.internal.l.b(followInfo, "room.owner.followInfo");
            if (followInfo.isFollowing()) {
                return;
            }
            String a2 = a.a();
            SettingKey settingKey = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
            au.a(kotlin.e.n.a(((com.bytedance.android.livesdk.config.n) ZeusTransformUtils.preCheckCast(settingKey.getValue(), com.bytedance.android.livesdk.config.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), "{userName}", a2, false, 4, (Object) null));
            return;
        }
        User owner2 = room.getOwner();
        kotlin.jvm.internal.l.b(owner2, "room.owner");
        FollowInfo followInfo2 = owner2.getFollowInfo();
        kotlin.jvm.internal.l.b(followInfo2, "room.owner.followInfo");
        if (!followInfo2.isFollowing()) {
            String a3 = a.a();
            SettingKey settingKey2 = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
            au.a(kotlin.e.n.a(((com.bytedance.android.livesdk.config.n) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), com.bytedance.android.livesdk.config.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), "{userName}", a3, false, 4, (Object) null));
            return;
        }
        SettingKey settingKey3 = LiveConfigSettingKeys.INTERNAL_FOLLOW_SYNC_CONTENT_CONFIG_SETTING_KEY;
        kotlin.jvm.internal.l.b(settingKey3, "LiveConfigSettingKeys.IN…ONTENT_CONFIG_SETTING_KEY");
        String c2 = ((com.bytedance.android.livesdk.config.n) ZeusTransformUtils.preCheckCast(settingKey3.getValue(), com.bytedance.android.livesdk.config.n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        String appName = TTLiveSDKContext.getHostService().a().appName();
        kotlin.jvm.internal.l.b(appName, "TTLiveSDKContext.getHost…().appContext().appName()");
        au.a(kotlin.e.n.a(c2, "{host}", appName, false, 4, (Object) null));
    }

    private final Observable<Boolean> a(Context context, Map<String, String> map) {
        Observable<Boolean> flatMap = UserSettingApi.a.a((UserSettingApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(UserSettingApi.class), UserSettingApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) null, 1, (Object) null).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(new a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        kotlin.jvm.internal.l.b(flatMap, "LiveClient.get().getServ…)\n            }\n        }");
        return flatMap;
    }

    private final String a() {
        f g = TTLiveSDKContext.getHostService().g();
        kotlin.jvm.internal.l.b(g, "TTLiveSDKContext.getHostService().user()");
        com.bytedance.android.live.base.model.user.h a2 = g.a();
        kotlin.jvm.internal.l.b(a2, "TTLiveSDKContext.getHost…vice().user().currentUser");
        String nickName = a2.getNickName();
        StringBuilder sb = new StringBuilder();
        kotlin.jvm.internal.l.b(nickName, "userName");
        sb.append(String.valueOf(kotlin.e.n.g((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) + "*");
        sb.append(kotlin.e.n.h((CharSequence) ZeusTransformUtils.preCheckCast(nickName, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        return sb.toString();
    }

    @JvmStatic
    public static final boolean a(Room room, FollowPair followPair) {
        RoomAuthStatus roomAuthStatus;
        if (room != null && (roomAuthStatus = room.getRoomAuthStatus()) != null && roomAuthStatus.useHostInfo == 1 && followPair != null && !followPair.isSyncFollow()) {
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "room.owner");
            HostInfo hostInfo = owner.getHostInfo();
            kotlin.jvm.internal.l.b(hostInfo, "room.owner.hostInfo");
            boolean isFollowing = hostInfo.isFollowing();
            boolean z = followPair.followStatus != 0;
            if (!isFollowing || !z) {
                return false;
            }
        } else if (followPair != null && followPair.followStatus == 0) {
            return false;
        }
        return true;
    }

    public final String a(Room room) {
        HostInfo hostInfo;
        FollowInfo followInfo;
        kotlin.jvm.internal.l.FollowToolUtil(room, "room");
        User owner = room.getOwner();
        kotlin.jvm.internal.l.b(owner, "room.owner");
        FollowInfo followInfo2 = owner.getFollowInfo();
        kotlin.jvm.internal.l.b(followInfo2, "room.owner.followInfo");
        String str = followInfo2.isFollowing() ? "y" : "n";
        User owner2 = room.getOwner();
        return "douyin_" + str + "_suzhu_" + ((owner2 == null || (hostInfo = owner2.getHostInfo()) == null || (followInfo = hostInfo.getFollowInfo()) == null || !followInfo.isFollowing()) ? "n" : "y");
    }
}
