package com.bytedance.android.livesdk.room.util;

import android.os.Bundle;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.be;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.room.state.RoomState;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: Convertor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aV\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u0003\u001an\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0006\u0010\r\u001a\u00020\u0003\u001a\u0012\u0010\u0012\u001a\u00020\u0001*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0001¨\u0006\u0015"}, d2 = {"roomParametersToRoomState", "Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "isAnchor", "", "isPortrait", "extra", "Landroid/os/Bundle;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "eventParams", "", "", "enterRoomParams", "isSpecialAd", "itemType", "", "panelHeight", "Lkotlin/Function0;", "filter", "Lcom/bytedance/android/livesdk/config/RoomContentFilterConfig;", "state", "livesdk_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class a {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends m implements Function0<Boolean> {
        public static final b a = new b();

        b() {
            super(0);
        }

        public final boolean a() {
            return false;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends m implements Function0<Boolean> {
        public static final c a = new c();

        c() {
            super(0);
        }

        public final boolean a() {
            return false;
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }
    }

    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function0<Integer> {
        public static final d a = new d();

        d() {
            super(0);
        }

        public final int a() {
            return 0;
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }
    }

    public static final RoomState a(boolean z, boolean z2, Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, boolean z3) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bundle, "extra");
        l.d(room, "room");
        l.d(map3, "eventParams");
        l.d(map4, "enterRoomParams");
        return a(z, z2, bundle, room, map3, map4, 0, (Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z3);
    }

    public static final RoomState a(boolean z, boolean z2, Bundle bundle, Room room, Map<String, String> map, Map<String, String> map2, int i, Function0<Integer> function0, boolean z3) {
        String str;
        String city;
        FollowInfo followInfo;
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(bundle, "extra");
        l.d(room, "room");
        l.d(map3, "eventParams");
        l.d(map4, "enterRoomParams");
        l.d(function02, "panelHeight");
        User owner = room.getOwner();
        String str2 = room.getOwnerUserId().toString();
        boolean z4 = owner != null && owner.isFollowing();
        String idStr = room.getIdStr();
        l.b(idStr, "room.idStr");
        Function0 function03 = (Function0) ZeusTransformUtils.preCheckCast(e.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int ordinal = room.getStreamType().ordinal();
        Function0 function04 = (Function0) ZeusTransformUtils.preCheckCast(f.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0 function05 = (Function0) ZeusTransformUtils.preCheckCast(g.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String requestId = room.getRequestId();
        String str3 = requestId != null ? requestId : "";
        String log_pb = room.getLog_pb();
        String str4 = log_pb != null ? log_pb : "";
        if (owner == null || (str = owner.getNickName()) == null) {
            str = "'";
        }
        String str5 = str;
        String title = room.getTitle();
        String str6 = title != null ? title : "";
        ImageModel cover = room.getCover();
        if (cover == null) {
            cover = new ImageModel();
        }
        ImageModel imageModel = cover;
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl == null) {
            streamUrl = new StreamUrl();
        }
        StreamUrl streamUrl2 = streamUrl;
        String valueOf = String.valueOf(room.getAudienceCount());
        String valueOf2 = String.valueOf((owner == null || (followInfo = owner.getFollowInfo()) == null) ? 0L : followInfo.getFollowerCount());
        LiveHashTagInfo liveHashTagInfo = room.liveHashTagInfo;
        if (liveHashTagInfo == null) {
            liveHashTagInfo = new LiveHashTagInfo();
        }
        LiveHashTagInfo liveHashTagInfo2 = liveHashTagInfo;
        ImageModel imageModel2 = room.contentLabel;
        if (imageModel2 == null) {
            imageModel2 = new ImageModel();
        }
        return new RoomState(i, z, z2, idStr, str2, z4, false, function03, ordinal, map3, bundle, 2114, map4, function04, function05, str3, str4, str5, str6, imageModel, streamUrl2, valueOf, valueOf2, liveHashTagInfo2, imageModel2, (owner == null || (city = owner.getCity()) == null) ? "" : city, z3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class e extends m implements Function0<Boolean> {
        public static final e a = new e();

        e() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            com.bytedance.android.livesdk.user.f g;
            com.bytedance.android.livesdk.al.d hostService = TTLiveSDKContext.getHostService();
            return (hostService == null || (g = hostService.g()) == null || !g.d()) ? false : true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends m implements Function0<Boolean> {
        public static final f a = new f();

        f() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            IKtvService iKtvService = (IKtvService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IKtvService.class), IKtvService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iKtvService != null) {
                return iKtvService.isInKtv();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends m implements Function0<Boolean> {
        public static final g a = new g();

        g() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            IBroadcastService iBroadcastService = (IBroadcastService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBroadcastService.class), IBroadcastService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return iBroadcastService != null && iBroadcastService.isInDrawGuessGame();
        }
    }

    public static final RoomState a(be beVar, RoomState roomState) {
        l.d(beVar, "$this$filter");
        l.d(roomState, "state");
        return new RoomState(0, false, roomState.getIsPortrait(), beVar.a() ? roomState.getRoomId() : "-1", roomState.getRoomAnchorId(), false, false, (Function0) ZeusTransformUtils.preCheckCast(C0010a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), roomState.getStreamType(), ak.a(), new Bundle(), 0, ak.a(), (Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function0) ZeusTransformUtils.preCheckCast(c.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), beVar.b() ? roomState.getRequestId() : "", beVar.c() ? roomState.getLogPb() : "", beVar.d() ? roomState.getAnchorName() : "", beVar.e() ? roomState.getTitle() : "", beVar.f() ? roomState.getCover() : new ImageModel(), beVar.g() ? roomState.getStreamUrl() : new StreamUrl(), beVar.h() ? roomState.getViewCount() : Room.USER_FROM_TIMELINE, beVar.i() ? roomState.getAnchorFollowerCount() : Room.USER_FROM_TIMELINE, beVar.j() ? roomState.getChallengeInfo() : new LiveHashTagInfo(), beVar.k() ? roomState.getContentLabel() : new ImageModel(), beVar.l() ? roomState.getAnchorLocation() : "", roomState.getEnterFromSpecialAd());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Convertor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.room.d.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0010a extends m implements Function0<Boolean> {
        public static final C0010a a = new C0010a();

        C0010a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            com.bytedance.android.livesdk.user.f g;
            com.bytedance.android.livesdk.al.d hostService = TTLiveSDKContext.getHostService();
            return (hostService == null || (g = hostService.g()) == null || !g.d()) ? false : true;
        }
    }
}
