package com.bytedance.android.livesdkapi.room.state;

import android.os.Bundle;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveHashTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;

/* compiled from: RoomState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 I2\u00020\u0001:\u0001IB\u009b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\r\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0019\u001a\u00020\b\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\b\u0012\b\u0010 \u001a\u0004\u0018\u00010\b\u0012\b\u0010!\u001a\u0004\u0018\u00010\"\u0012\b\u0010#\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010$\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010%\u001a\u00020\u0005¢\u0006\u0002\u0010&J\u0006\u0010G\u001a\u00020HR\u0013\u0010 \u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0013\u0010$\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0019\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0013\u0010!\u001a\u0004\u0018\u00010\"¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0013\u0010#\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010%\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u00101R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u00101R\u0011\u00106\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u00101R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u00107R\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b8\u00101R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u00107R\u0011\u00109\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u00101R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u00107R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u00101R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u00101R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010;R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b=\u0010(R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0010¢\u0006\b\n\u0000\u001a\u0004\b>\u00103R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010(R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b@\u0010(R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\bA\u0010(R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010;R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bE\u0010(R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\bF\u0010(¨\u0006J"}, d2 = {"Lcom/bytedance/android/livesdkapi/room/state/RoomState;", "", "itemType", "", "isAnchor", "", "isPortrait", "roomId", "", "roomAnchorId", "isFollowed", "isReplayOpen", "isLoginFunc", "Lkotlin/Function0;", "streamType", "reportParams", "", "extra", "Landroid/os/Bundle;", "liveSdkVersion", "enterRoomParams", "isKtvFun", "isInInteractionGameFun", "requestId", "logPb", "anchorName", AppConstants.BUNDLE_TITLE, LynxVideoManagerLite.COVER, "Lcom/bytedance/android/live/base/model/ImageModel;", "streamUrl", "Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "viewCount", "anchorFollowerCount", "challengeInfo", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveHashTagInfo;", "contentLabel", "anchorLocation", "enterFromSpecialAd", "(IZZLjava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;ILjava/util/Map;Landroid/os/Bundle;ILjava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/live/base/model/ImageModel;Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/LiveHashTagInfo;Lcom/bytedance/android/live/base/model/ImageModel;Ljava/lang/String;Z)V", "getAnchorFollowerCount", "()Ljava/lang/String;", "getAnchorLocation", "getAnchorName", "getChallengeInfo", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveHashTagInfo;", "getContentLabel", "()Lcom/bytedance/android/live/base/model/ImageModel;", "getCover", "getEnterFromSpecialAd", "()Z", "getEnterRoomParams", "()Ljava/util/Map;", "getExtra", "()Landroid/os/Bundle;", "isInInteractionGame", "()Lkotlin/jvm/functions/Function0;", "isKtv", "isLogin", "getItemType", "()I", "getLiveSdkVersion", "getLogPb", "getReportParams", "getRequestId", "getRoomAnchorId", "getRoomId", "getStreamType", "getStreamUrl", "()Lcom/bytedance/android/livesdkapi/depend/model/live/StreamUrl;", "getTitle", "getViewCount", "convert", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Companion", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class RoomState {
    public static final String EXTRA_BOOL_ANCHOR_HAS_COMMERCE_PERMISSION = "EXTRA_BOOL_ANCHOR_HAS_COMMERCE_PERMISSION";
    public static final String EXTRA_BOOL_FROM_AD = "EXTRA_BOOL_FROM_AD";
    public static final String EXTRA_BOOL_FULL_FEATURED_LIVE_COMMERCE = "EXTRA_BOOL_FULL_FEATURED_LIVE_COMMERCE";
    public static final String EXTRA_BOOL_ROOM_HAS_CART_INFO = "EXTRA_BOOL_ROOM_HAS_CART_INFO";
    public static final String EXTRA_BOOL_ROOM_HAS_COMMERCE = "EXTRA_BOOL_ROOM_HAS_COMMERCE";
    public static final String EXTRA_BOOL_ROOM_HAS_INIT_GOOD = "EXTRA_BOOL_ROOM_HAS_INIT_GOOD";
    public static final String EXTRA_BOOL_SLIDED_IN_VIEW_PAGER = "EXTRA_BOOL_SLIDED_IN_VIEW_PAGER";
    public static final String EXTRA_INT_FLASH_SHOPPING_GOOD = "EXTRA_INT_FLASH_SHOPPING_GOOD";
    public static final String EXTRA_INT_SHOW_CART = "EXTRA_INT_SHOW_CART";
    public static final String EXTRA_INT_TOTAL_SHOPPING_GOOD = "EXTRA_INT_TOTAL_SHOPPING_GOOD";
    public static final String EXTRA_IS_D_ROOM = "EXTRA_IS_D_ROOM";
    public static final String EXTRA_STRING_CART_ICON = "EXTRA_STRING_CART_ICON";
    public static final int ITEM_TYPE_ROOM = 0;
    public static final int ITEM_TYPE_VS_FIRST_SHOW = 2;
    public static final int ITEM_TYPE_VS_ROOM = 1;
    public static final int ITEM_TYPE_VS_VIDEO = 3;
    private final String anchorFollowerCount;
    private final String anchorLocation;
    private final String anchorName;
    private final LiveHashTagInfo challengeInfo;
    private final ImageModel contentLabel;
    private final ImageModel cover;
    private final boolean enterFromSpecialAd;
    private final Map<String, String> enterRoomParams;
    private final Bundle extra;
    private final boolean isAnchor;
    private final boolean isFollowed;
    private final boolean isInInteractionGame;
    private final Function0<Boolean> isInInteractionGameFun;
    private final Function0<Boolean> isKtvFun;
    private final Function0<Boolean> isLoginFunc;
    private final boolean isPortrait;
    private final boolean isReplayOpen;
    private final int itemType;
    private final int liveSdkVersion;
    private final String logPb;
    private final Map<String, String> reportParams;
    private final String requestId;
    private final String roomAnchorId;
    private final String roomId;
    private final int streamType;
    private final StreamUrl streamUrl;
    private final String title;
    private final String viewCount;

    public RoomState(int i, boolean z, boolean z2, String str, String str2, boolean z3, boolean z4, Function0<Boolean> function0, int i2, Map<String, String> map, Bundle bundle, int i3, Map<String, String> map2, Function0<Boolean> function02, Function0<Boolean> function03, String str3, String str4, String str5, String str6, ImageModel imageModel, StreamUrl streamUrl, String str7, String str8, LiveHashTagInfo liveHashTagInfo, ImageModel imageModel2, String str9, boolean z5) {
        Function0<Boolean> function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, String> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<Boolean> function05 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Function0<Boolean> function06 = (Function0) ZeusTransformUtils.wrapperContextForParams(function03, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "roomId");
        l.d(str2, "roomAnchorId");
        l.d(function04, "isLoginFunc");
        l.d(map3, "reportParams");
        l.d(bundle, "extra");
        l.d(map4, "enterRoomParams");
        l.d(function05, "isKtvFun");
        l.d(function06, "isInInteractionGameFun");
        l.d(str5, "anchorName");
        this.itemType = i;
        this.isAnchor = z;
        this.isPortrait = z2;
        this.roomId = str;
        this.roomAnchorId = str2;
        this.isFollowed = z3;
        this.isReplayOpen = z4;
        this.isLoginFunc = function04;
        this.streamType = i2;
        this.reportParams = map3;
        this.extra = bundle;
        this.liveSdkVersion = i3;
        this.enterRoomParams = map4;
        this.isKtvFun = function05;
        this.isInInteractionGameFun = function06;
        this.requestId = str3;
        this.logPb = str4;
        this.anchorName = str5;
        this.title = str6;
        this.cover = imageModel;
        this.streamUrl = streamUrl;
        this.viewCount = str7;
        this.anchorFollowerCount = str8;
        this.challengeInfo = liveHashTagInfo;
        this.contentLabel = imageModel2;
        this.anchorLocation = str9;
        this.enterFromSpecialAd = z5;
        this.isInInteractionGame = ((Boolean) ZeusTransformUtils.preCheckCast(function06.invoke(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public final int getItemType() {
        return this.itemType;
    }

    /* renamed from: isAnchor, reason: from getter */
    public final boolean getIsAnchor() {
        return this.isAnchor;
    }

    /* renamed from: isPortrait, reason: from getter */
    public final boolean getIsPortrait() {
        return this.isPortrait;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getRoomAnchorId() {
        return this.roomAnchorId;
    }

    /* renamed from: isFollowed, reason: from getter */
    public final boolean getIsFollowed() {
        return this.isFollowed;
    }

    /* renamed from: isReplayOpen, reason: from getter */
    public final boolean getIsReplayOpen() {
        return this.isReplayOpen;
    }

    public final Function0<Boolean> isLoginFunc() {
        return this.isLoginFunc;
    }

    public final int getStreamType() {
        return this.streamType;
    }

    public final Map<String, String> getReportParams() {
        return this.reportParams;
    }

    public final Bundle getExtra() {
        return this.extra;
    }

    public final int getLiveSdkVersion() {
        return this.liveSdkVersion;
    }

    public final Map<String, String> getEnterRoomParams() {
        return this.enterRoomParams;
    }

    public final Function0<Boolean> isKtvFun() {
        return this.isKtvFun;
    }

    public final Function0<Boolean> isInInteractionGameFun() {
        return this.isInInteractionGameFun;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    public final String getAnchorName() {
        return this.anchorName;
    }

    public final String getTitle() {
        return this.title;
    }

    public final ImageModel getCover() {
        return this.cover;
    }

    public final StreamUrl getStreamUrl() {
        return this.streamUrl;
    }

    public final String getViewCount() {
        return this.viewCount;
    }

    public final String getAnchorFollowerCount() {
        return this.anchorFollowerCount;
    }

    public final LiveHashTagInfo getChallengeInfo() {
        return this.challengeInfo;
    }

    public final ImageModel getContentLabel() {
        return this.contentLabel;
    }

    public final String getAnchorLocation() {
        return this.anchorLocation;
    }

    public final boolean getEnterFromSpecialAd() {
        return this.enterFromSpecialAd;
    }

    public final boolean isLogin() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.isLoginFunc.invoke(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public final boolean isKtv() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(this.isKtvFun.invoke(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    /* renamed from: isInInteractionGame, reason: from getter */
    public final boolean getIsInInteractionGame() {
        return this.isInInteractionGame;
    }

    public final Room convert() {
        Room room = new Room();
        Long d = n.d(this.roomId);
        room.setId(d != null ? d.longValue() : 0L);
        room.setOwnerUserId(this.roomAnchorId);
        room.setRequestId(this.requestId);
        room.setLog_pb(this.logPb);
        room.setTitle(this.title);
        room.setStreamUrl(this.streamUrl);
        return room;
    }
}
