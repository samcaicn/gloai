package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: UserState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0001+Bo\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jy\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u001f\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012¨\u0006,"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/state/UserState;", "", "userName", "", "avatarUrl", "openId", "secUid", "isLoginFunc", "Lkotlin/Function0;", "", "streamType", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "reportParams", "", "extra", "Landroid/os/Bundle;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;Ljava/util/Map;Landroid/os/Bundle;)V", "getAvatarUrl", "()Ljava/lang/String;", "getExtra", "()Landroid/os/Bundle;", "()Lkotlin/jvm/functions/Function0;", "getOpenId", "getReportParams", "()Ljava/util/Map;", "getSecUid", "getStreamType", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "getUserName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "Companion", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final /* data */ class UserState {
    private final String avatarUrl;
    private final Bundle extra;
    private final Function0<Boolean> isLoginFunc;
    private final String openId;
    private final Map<String, String> reportParams;
    private final String secUid;
    private final LiveMode streamType;
    private final String userName;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE = EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE;
    private static final String EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE = EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE;
    private static final String EXTRA_BOOL_HAS_LAST_ROOM = EXTRA_BOOL_HAS_LAST_ROOM;
    private static final String EXTRA_BOOL_HAS_LAST_ROOM = EXTRA_BOOL_HAS_LAST_ROOM;

    public static /* synthetic */ UserState copy$default(UserState userState, String str, String str2, String str3, String str4, Function0 function0, LiveMode liveMode, Map map, Bundle bundle, int i, Object obj) {
        Function0<Boolean> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str5 = (i & 1) != 0 ? userState.userName : str;
        String str6 = (i & 2) != 0 ? userState.avatarUrl : str2;
        String str7 = (i & 4) != 0 ? userState.openId : str3;
        String str8 = (i & 8) != 0 ? userState.secUid : str4;
        if ((i & 16) != 0) {
            function02 = userState.isLoginFunc;
        }
        LiveMode liveMode2 = (i & 32) != 0 ? userState.streamType : liveMode;
        if ((i & 64) != 0) {
            map2 = userState.reportParams;
        }
        return userState.copy(str5, str6, str7, str8, function02, liveMode2, map2, (i & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? userState.extra : bundle);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final String getOpenId() {
        return this.openId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSecUid() {
        return this.secUid;
    }

    public final Function0<Boolean> component5() {
        return this.isLoginFunc;
    }

    /* renamed from: component6, reason: from getter */
    public final LiveMode getStreamType() {
        return this.streamType;
    }

    public final Map<String, String> component7() {
        return this.reportParams;
    }

    /* renamed from: component8, reason: from getter */
    public final Bundle getExtra() {
        return this.extra;
    }

    public final UserState copy(String userName, String avatarUrl, String openId, String secUid, Function0<Boolean> isLoginFunc, LiveMode streamType, Map<String, String> reportParams, Bundle extra) {
        Function0 function0 = (Function0) ZeusTransformUtils.wrapperContextForParams(isLoginFunc, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(reportParams, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function0, "isLoginFunc");
        return new UserState(userName, avatarUrl, openId, secUid, function0, streamType, map, extra);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, UserState.class)) {
            return false;
        }
        UserState userState = (UserState) ZeusTransformUtils.preCheckCast(other, UserState.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return l.a(this.userName, userState.userName) && l.a(this.avatarUrl, userState.avatarUrl) && l.a(this.openId, userState.openId) && l.a(this.secUid, userState.secUid) && l.a(this.isLoginFunc, userState.isLoginFunc) && l.a(this.streamType, userState.streamType) && l.a(this.reportParams, userState.reportParams) && l.a(this.extra, userState.extra);
    }

    public int hashCode() {
        String str = this.userName;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.avatarUrl;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.openId;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.secUid;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Function0<Boolean> function0 = this.isLoginFunc;
        int hashCode5 = (hashCode4 + (function0 != null ? function0.hashCode() : 0)) * 31;
        LiveMode liveMode = this.streamType;
        int hashCode6 = (hashCode5 + (liveMode != null ? liveMode.hashCode() : 0)) * 31;
        Map<String, String> map = this.reportParams;
        int hashCode7 = (hashCode6 + (map != null ? map.hashCode() : 0)) * 31;
        Bundle bundle = this.extra;
        return hashCode7 + (bundle != null ? bundle.hashCode() : 0);
    }

    public String toString() {
        return "UserState(userName=" + this.userName + ", avatarUrl=" + this.avatarUrl + ", openId=" + this.openId + ", secUid=" + this.secUid + ", isLoginFunc=" + this.isLoginFunc + ", streamType=" + this.streamType + ", reportParams=" + this.reportParams + ", extra=" + this.extra + ")";
    }

    public UserState(String str, String str2, String str3, String str4, Function0<Boolean> function0, LiveMode liveMode, Map<String, String> map, Bundle bundle) {
        Function0<Boolean> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function02, "isLoginFunc");
        this.userName = str;
        this.avatarUrl = str2;
        this.openId = str3;
        this.secUid = str4;
        this.isLoginFunc = function02;
        this.streamType = liveMode;
        this.reportParams = map2;
        this.extra = bundle;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public /* synthetic */ UserState(String str, String str2, String str3, String str4, Function0 function0, LiveMode liveMode, Map map, Bundle bundle, int i, g gVar) {
        this(str, str2, (i & 4) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : str3, (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : str4, (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i & 32) != 0 ? (LiveMode) ZeusTransformUtils.preCheckCast((Object) null, LiveMode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : liveMode, (i & 64) != 0 ? (Map) ZeusTransformUtils.preCheckCast((Object) null, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (i & RoomErrorKt.ERROR_CODE_TEEN_MODE) != 0 ? (Bundle) ZeusTransformUtils.preCheckCast((Object) null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : bundle);
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final Function0<Boolean> isLoginFunc() {
        return this.isLoginFunc;
    }

    public final LiveMode getStreamType() {
        return this.streamType;
    }

    public final Map<String, String> getReportParams() {
        return this.reportParams;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    /* compiled from: UserState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/state/UserState$Companion;", "", "()V", UserState.EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE, "", "getEXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE", "()Ljava/lang/String;", UserState.EXTRA_BOOL_HAS_LAST_ROOM, "getEXTRA_BOOL_HAS_LAST_ROOM", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getEXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE() {
            return UserState.EXTRA_BOOL_ENABLE_SHOW_COMMERCE_SALE;
        }

        public final String getEXTRA_BOOL_HAS_LAST_ROOM() {
            return UserState.EXTRA_BOOL_HAS_LAST_ROOM;
        }
    }
}
