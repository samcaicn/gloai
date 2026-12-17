package com.bytedance.android.live.liveinteract.plantform.utils;

import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.UserType;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.filter.t;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: TalkRoomLogUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0007J;\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0015J0\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\tH\u0007J(\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\tH\u0007JE\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\"J*\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010#\u001a\u00020\u0007H\u0007J\b\u0010$\u001a\u00020\u001aH\u0007J\b\u0010%\u001a\u00020\u0007H\u0002J3\u0010&\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010'J3\u0010(\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001a2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010*J3\u0010+\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0007¢\u0006\u0002\u0010'J!\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010.J1\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u00102J\u0016\u00103\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u00104\u001a\u00020\tJ\u000e\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\tJ\u0018\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\tH\u0007J\"\u0010:\u001a\u00020\u00042\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001a2\b\b\u0002\u0010=\u001a\u00020\u001aH\u0007J+\u0010>\u001a\u00020\u00042\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020\u001a2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010CJ\u0012\u0010D\u001a\u00020\u00042\b\b\u0002\u0010A\u001a\u00020\u001aH\u0007J\u0018\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020\tH\u0007J\u0018\u0010H\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020\u001aH\u0007J<\u0010K\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u00072\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\b\u0002\u0010M\u001a\u00020\u00072\b\b\u0002\u0010N\u001a\u00020\tJ$\u0010O\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010Q\u001a\u00020\tJ\u001a\u0010R\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006J9\u0010S\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010TJ/\u0010U\u001a\u00020\u00042\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010VJ,\u0010W\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010A\u001a\u00020\u001a2\u0006\u0010X\u001a\u00020\tH\u0007J&\u0010Y\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J&\u0010\\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010A\u001a\u00020\u001aH\u0007J(\u0010]\u001a\u00020\u00042\u0014\u0010P\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\b\b\u0002\u0010A\u001a\u00020\u001aH\u0007J\u001c\u0010^\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J8\u0010_\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010`\u001a\u00020\u001a2\b\b\u0002\u0010a\u001a\u00020\u00072\b\b\u0002\u0010b\u001a\u00020\tH\u0007J0\u0010c\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010`\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010b\u001a\u00020\tH\u0007J\u001c\u0010d\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J&\u0010e\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010Z\u001a\u0004\u0018\u00010[H\u0007J\u001c\u0010f\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J&\u0010g\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010h\u001a\u0004\u0018\u00010\u0007H\u0007J\u001c\u0010i\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J+\u0010j\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010A\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010VJ$\u0010k\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\u001aH\u0007J\b\u0010l\u001a\u00020\u0004H\u0007J\u0018\u0010m\u001a\u00020\u00042\u0006\u0010n\u001a\u00020\u001a2\u0006\u0010o\u001a\u00020\u001aH\u0007J\u0018\u0010p\u001a\u00020\u00042\u0006\u0010q\u001a\u00020\u00072\u0006\u00109\u001a\u00020\tH\u0007J\u0018\u0010r\u001a\u00020\u00042\u0006\u00109\u001a\u00020\t2\u0006\u0010q\u001a\u00020\u0007H\u0007J*\u0010s\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010t\u001a\u00020\u00072\b\b\u0002\u00104\u001a\u00020\t2\b\b\u0002\u0010u\u001a\u00020\t¨\u0006v"}, d2 = {"Lcom/bytedance/android/live/liveinteract/plantform/utils/TalkRoomLogUtils;", "", "()V", "addCommonSwitchParams", "", "params", "", "", "isVideoTalk", "", "addShootWayParams", "clickSeatHeadLog", "userId", "userType", "disconnectAudienceLog", "applicantId", "interruptType", "isKtv", "songList", "", "Lcom/bytedance/android/livesdk/lyrics/model/KtvMusic;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "emojiItemShowLog", "isAnchor", "requestPage", "curScene", "", "emoji", "Lcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;", "isSelf", "emojiPanelShowLog", "emojiSendSuccessLog", "toUid", "isToAnchor", "(ZLjava/lang/String;ILcom/bytedance/android/live/liveinteract/videotalk/emoji/model/TalkRoomDynamicEmoji;Ljava/lang/String;Ljava/lang/Boolean;)V", "gameName", "getCurrentScene", "getOperationUserType", "guestConnectionMuteCancelLog", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "guestConnectionMuteLog", "linkCnt", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "guestDisconnectClickLog", "guestRefuseInvitedMsgLog", "refuseType", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "inviteAudienceLog", "inviteType", "inviteeId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "ktvCameraFlip", "isFront", "ktvChangeCameraSetting", "settingOn", "ktvOperateGuestCamera", "toUserId", "isOpen", "logChatRoomLinkedTotal", "totalApply", "totalLink", "fromScene", "logLinkGuestConnectionDuration", "duration", "", "scene", "playMode", "(JILjava/lang/Integer;)V", "logLinkGuestConnectionShow", "logPreOnlineSwitchShow", "switchOn", "equalRightLayout", "logSwitchScene", "oldScene", "newScene", "permitAudienceLog", "passType", "page", "hasReason", "putFromInfoToLogMap", "logMap", "withInviteType", "putFromUidAndUserTypeToLogMap", "putFunctionTypeToLogMap", "(Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/Integer;)V", "putFunctionTypeToLogMapNullable", "(Ljava/util/Map;Ljava/lang/Integer;)V", "putGuestConnectionTypeToLogMap", "hasSelfSong", "putInviteeTypeToLogMap", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "putLiveTypeToLogMap", "putLiveTypeToLogMapNullable", "putMatchEnterToLogMap", "putMatchResultInfo", "applySource", "matchType", "isPrevious", "putMatchResultInfoInAudio", "putPlayTypeToLogMap", "putRecommendReasonToLogMap", "putRequestPageToLogMap", "putRoomRequestId", "requestId", "putSelfSeatInfo", "putStrongReminderInfo", "putToUserTypeToLogMap", "reportSelfOnPreOnlineSeat", "switchConnectionSeatLog", "originalSeat", "switchSeat", "talkRoomAdminAuthLog", "connectionType", "talkRoomAdminAuthSwitchLog", "userCameraOpenSuccess", "functionType", "isAvatar", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TalkRoomLogUtils {
    public static final TalkRoomLogUtils a = new TalkRoomLogUtils();

    @JvmStatic
    public static final void a(Map<String, String> map, a aVar) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "logMap");
    }

    @JvmStatic
    public static final void a(Map<String, String> map, Integer num) {
        a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), num, (Integer) null, 4, (Object) null);
    }

    @JvmStatic
    public static final void b(Map<String, String> map) {
        a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Integer) null, (Integer) null, 6, (Object) null);
    }

    @JvmStatic
    public static final void b(Map<String, String> map, a aVar) {
        l.d((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), "logMap");
    }

    private TalkRoomLogUtils() {
    }

    @JvmStatic
    public static final void a(boolean z, String str) {
        l.d(str, "connectionType");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_live_platfom", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_page", "live_take_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a(z ? "livesdk_admin_authorization_switch_open" : "livesdk_admin_authorization_switch_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(String str, boolean z) {
        l.d(str, "connectionType");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_open", z ? "open" : "close");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("_param_live_platfom", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("event_belong", "live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("local_time_ms", String.valueOf(System.currentTimeMillis()));
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_admin_authorization_switch_use", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 8) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        a(str, str2, str3, bool);
    }

    @JvmStatic
    public static final void a(String str, String str2, String str3, Boolean bool) {
        l.d(str, "inviteType");
        l.d(str2, "inviteeId");
        l.d(str3, "requestPage");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invite_type", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_id", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str3);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        IService a3 = e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), currentScene);
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_anchor_audience_connection_invite", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(TalkRoomLogUtils talkRoomLogUtils, String str, String str2, List list, String str3, boolean z, int i, Object obj) {
        List<Object> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        List<Object> list3 = list2;
        if ((i & 8) != 0) {
            str3 = "";
        }
        talkRoomLogUtils.a(str, str2, list3, str3, (i & 16) != 0 ? false : z);
    }

    public final void a(String str, String str2, List<Object> list, String str3, boolean z) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "applicantId");
        l.d(str2, "passType");
        l.d(str3, "page");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("applicant_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pass_type", str2);
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str3);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_application", z ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        a((Map<String, String>) map, currentScene, !(collection == null || collection.isEmpty()));
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), currentScene);
        h.a().a("livesdk_anchor_audience_connection_pass", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(String str, String str2, Boolean bool, List list, int i, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 4) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        if ((i & 8) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        a(str, str2, bool, (List<Object>) list2);
    }

    @JvmStatic
    public static final void a(String str, String str2, Boolean bool, List<Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "applicantId");
        l.d(str2, "interruptType");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("applicant_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interrupt_type", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", a.b());
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a((Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), currentScene);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        a((Map<String, String>) map, currentScene, !(collection == null || collection.isEmpty()));
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        h.a().a("livesdk_anchor_audience_connection_interrupt", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(boolean z, String str, boolean z2, boolean z3) {
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", z ? "anchor" : "guest");
        map.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        map.put("request_page", str);
        map.put("interact_type", z3 ? "self" : "others");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map<String, String>) map, currentScene);
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a(map);
        h.a().a("livesdk_chat_emoji_panel_show", map, new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(boolean z, String str, int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, boolean z2) {
        l.d(str, "requestPage");
        l.d(talkRoomDynamicEmoji, "emoji");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", z ? "anchor" : "guest");
        map.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        map.put("request_page", str);
        a((Map<String, String>) map, i);
        a(map, Integer.valueOf(i), (Integer) null, 4, (Object) null);
        a(map);
        map.put("emoji_type", talkRoomDynamicEmoji.isRandomEmoji ? "random" : "normal");
        map.put("emoji_id", String.valueOf(talkRoomDynamicEmoji.emojiId));
        String str2 = talkRoomDynamicEmoji.emojiName;
        l.b(str2, "emoji.emojiName");
        map.put("emoji_name", str2);
        map.put("interact_type", z2 ? "self" : "others");
        h.a().a("livesdk_chat_emoji_show", map, new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(boolean z, String str, int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, String str2, Boolean bool, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        String str3 = str2;
        if ((i2 & 32) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        a(z, str, i, talkRoomDynamicEmoji, str3, bool);
    }

    @JvmStatic
    public static final void a(boolean z, String str, int i, TalkRoomDynamicEmoji talkRoomDynamicEmoji, String str2, Boolean bool) {
        l.d(str, "requestPage");
        l.d(talkRoomDynamicEmoji, "emoji");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", z ? "anchor" : "guest");
        map.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b().toString());
        map.put("request_page", str);
        a((Map<String, String>) map, i);
        a(map, Integer.valueOf(i), (Integer) null, 4, (Object) null);
        a(map);
        map.put("emoji_type", talkRoomDynamicEmoji.isRandomEmoji ? "random" : "normal");
        map.put("emoji_id", String.valueOf(talkRoomDynamicEmoji.emojiId));
        String str3 = talkRoomDynamicEmoji.emojiName;
        if (str3 != null) {
            map.put("emoji_name", str3);
        }
        map.put("interact_type", talkRoomDynamicEmoji.isInteractEmoji() ? "others" : "self");
        map.put("is_voice", talkRoomDynamicEmoji.isSoundEmoji() ? IHostAction.IBeautyValueChangeService.GENDER_FEMALE : IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (str2 != null) {
            map.put("to_user_id", str2);
            map.put("to_user_type", l.a(bool, true) ? "anchor" : "guest");
        }
        h.a().a("livesdk_chat_emoji_send", map, new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(String str, String str2) {
        l.d(str, "userId");
        l.d(str2, "userType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_id", str);
        map.put("user_type", str2);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map<String, String>) map, currentScene);
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a(map);
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("livesdk_seat_head_click", map, new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(String str, Boolean bool, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        a(str, bool);
    }

    @JvmStatic
    public static final void a(String str, Boolean bool) {
        l.d(str, "refuseType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("refuse_type", str);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        a((Map<String, String>) map, ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene());
        IService a3 = e.a(IInteractService.class);
        l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        a(map);
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("livesdk_guest_refuse_chat_invited", map, new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(Map<String, String> map) {
        String str;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a2;
        List<Integer> b;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene.a()) != null && (b = a2.b()) != null) {
            if (!b.contains(1)) {
                b = null;
            }
            if (b != null) {
                str = "video_friend";
                map2.put("play_type", str);
            }
        }
        str = "";
        map2.put("play_type", str);
    }

    @JvmStatic
    public static final void a(int i, int i2) {
        HashMap hashMap = new HashMap();
        a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), 0, 2, (Object) null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("before_function", (i == 8 || i != 12) ? "chat_room" : "party_room");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interact_function", (i2 == 8 || i2 != 12) ? "chat_room" : "party_room");
        h.a().a("anchor_switch_room_type", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public static /* synthetic */ void a(String str, Integer num, List list, int i, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            num = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        a(str, num, (List<Object>) list2);
    }

    @JvmStatic
    public static final void a(String str, Integer num, List<Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", str);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map<String, String>) map, currentScene);
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        a((Map<String, String>) map, currentScene, !(collection == null || collection.isEmpty()));
        map.put("user_type", a.b());
        if (num != null) {
            map.put("link_cnt", String.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue()));
        }
        a(map);
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("livesdk_guest_connection_mute", map, new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(String str, Boolean bool, List list, int i, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        a(str, bool, (List<Object>) list2);
    }

    @JvmStatic
    public static final void a(String str, Boolean bool, List<Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", str);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map<String, String>) map, currentScene);
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a(map);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        a((Map<String, String>) map, currentScene, !(collection == null || collection.isEmpty()));
        map.put("user_type", a.b());
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("livesdk_guest_connection_mute_cancel", map, new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void b(String str, Boolean bool, List list, int i, Object obj) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            bool = (Boolean) ZeusTransformUtils.preCheckCast((Object) null, Boolean.class, "com.byted.broadcast.lite");
        }
        if ((i & 4) != 0) {
            list2 = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, "com.byted.broadcast.lite");
        }
        b(str, bool, list2);
    }

    @JvmStatic
    public static final void b(String str, Boolean bool, List<Object> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", str);
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a((Map<String, String>) map, currentScene);
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite");
        a((Map<String, String>) map, currentScene, !(collection == null || collection.isEmpty()));
        a(map);
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("livesdk_guest_connection_break_click", map, new Object[]{s.class, Room.class});
    }

    public static /* synthetic */ void a(Map map, Integer num, Integer num2, int i, Object obj) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i & 2) != 0) {
            num = Integer.valueOf(a());
        }
        if ((i & 4) != 0) {
            num2 = (Integer) ZeusTransformUtils.preCheckCast((Object) null, Integer.class, "com.byted.broadcast.lite");
        }
        a((Map<String, String>) map2, num, num2);
    }

    @JvmStatic
    public static final void a(Map<String, String> map, Integer num, Integer num2) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if (num != null && num.intValue() == 5) {
            map2.put("function_type", "radio");
            return;
        }
        if (num != null && num.intValue() == 8) {
            map2.put("function_type", "radio");
            return;
        }
        if (num != null && num.intValue() == 9) {
            map2.put("function_type", "ktv");
            return;
        }
        if (num != null && num.intValue() == 10) {
            map2.put("function_type", "watch");
            return;
        }
        if (num != null && num.intValue() == 4) {
            map2.put("function_type", "audience");
        } else if (num != null && num.intValue() == 12) {
            map2.put("function_type", "party");
        }
    }

    public static /* synthetic */ void a(Map map, int i, int i2, Object obj) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if ((i2 & 2) != 0) {
            i = a();
        }
        a((Map<String, String>) map2, i);
    }

    @JvmStatic
    public static final void a(Map<String, String> map, int i) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if (i == 4) {
            map2.put("live_type", "video_live");
            return;
        }
        if (i == 5) {
            map2.put("live_type", "voice_live");
            return;
        }
        if (i != 12) {
            switch (i) {
                case 8:
                    map2.put("live_type", "video_live");
                    return;
                case DailyRankMessage.TYPE_CUSTOMIZED_HOUR_RANK /* 9 */:
                    map2.put("live_type", "voice_live");
                    return;
                case Prop.CNY_PROP_SEND_COUNT /* 10 */:
                    map2.put("live_type", "voice_live");
                    return;
                default:
                    return;
            }
        }
        map2.put("live_type", "video_live");
    }

    @JvmStatic
    public static final int a() {
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        return ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
    }

    @JvmStatic
    public static final void a(Map<String, String> map, int i, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if (i == 9 && z) {
            map2.put("guest_connection_type", "live_song");
        } else {
            map2.put("guest_connection_type", "live_chat");
        }
    }

    @JvmStatic
    public static final void b(int i, int i2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("original_seat", String.valueOf(i));
        map.put("switch_seat", String.valueOf(i2));
        map.put("guest_connection_type", "live_chat");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int currentScene = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene();
        a(map, Integer.valueOf(currentScene), (Integer) null, 4, (Object) null);
        a(map);
        a((Map<String, String>) map, currentScene);
        h.a().a("livesdk_guest_switch_connection_seat", map, new Object[]{s.class, Room.class});
    }

    @JvmStatic
    public static final void a(Map<String, String> map, boolean z) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "params");
        c<Boolean> cVar = b.ev;
        l.b(cVar, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Boolean value = cVar.getValue();
        l.b(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        map2.put("admin_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        if (z) {
            c<Boolean> cVar2 = b.eu;
            l.b(cVar2, "LivePluginProperties.VIDEO_TALK_ONLY_ACCEPT_FOLLOW");
            Boolean value2 = cVar2.getValue();
            l.b(value2, "LivePluginProperties.VID…_ONLY_ACCEPT_FOLLOW.value");
            map2.put("fans_apply_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            c<Boolean> cVar3 = b.et;
            l.b(cVar3, "LivePluginProperties.VIDEO_TALK_NEED_VERIFY");
            Boolean value3 = cVar3.getValue();
            l.b(value3, "LivePluginProperties.VIDEO_TALK_NEED_VERIFY.value");
            map2.put("apply_approve_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
            return;
        }
        c<Boolean> cVar4 = b.eE;
        l.b(cVar4, "LivePluginProperties.AUDIO_TALK_ONLY_ACCEPT_FOLLOW");
        Boolean value4 = cVar4.getValue();
        l.b(value4, "LivePluginProperties.AUD…_ONLY_ACCEPT_FOLLOW.value");
        map2.put("fans_apply_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value4, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        c<Boolean> cVar5 = b.eD;
        l.b(cVar5, "LivePluginProperties.AUDIO_TALK_NEED_VERIFY");
        Boolean value5 = cVar5.getValue();
        l.b(value5, "LivePluginProperties.AUDIO_TALK_NEED_VERIFY.value");
        map2.put("apply_approve_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value5, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
    }

    @JvmStatic
    public static final void c(Map<String, String> map) {
        String d;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "params");
        i a2 = h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a2, t.class) || (d = ((t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite")).d()) == null) {
            return;
        }
    }

    private final String b() {
        q<Boolean> h;
        RoomContext a2 = RoomContext.a.a(RoomContext.b, null, 0L, 3, null);
        return (a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() ? "user" : "guest" : "anchor";
    }

    @JvmStatic
    public static final void b(Map<String, String> map, int i) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if (i == UserType.ANCHOR.getF()) {
            map2.put("to_user_type", "anchor");
        } else if (i == UserType.AUDIENCE.getF()) {
            map2.put("to_user_type", "link_user");
        } else if (i == UserType.GUEST.getF()) {
            map2.put("to_user_type", "guest");
        }
    }

    @JvmStatic
    public static final void d(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        i a2 = h.a().a(s.class);
        if (!ZeusTransformUtils.instanceOf(a2, t.class)) {
            a2 = null;
        }
        t tVar = (t) ZeusTransformUtils.preCheckCast(a2, t.class, "com.byted.broadcast.lite");
        String f = tVar != null ? tVar.f() : null;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(f, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        if (f == null) {
            l.a();
        }
        map2.put("request_page", f);
    }

    @JvmStatic
    public static final void a(Map<String, String> map, String str) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if (str != null) {
            map2.put("request_id", str);
        }
    }

    @JvmStatic
    public static final void e(Map<String, String> map) {
        String str;
        Map a2;
        String str2;
        Map a3;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        i a4 = h.a().a(s.class);
        String str3 = "";
        if (a4 == null || (a3 = a4.a()) == null || (str = (String) ZeusTransformUtils.preCheckCast(a3.get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) {
            str = "";
        }
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("homepage_fresh", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            i a5 = h.a().a(s.class);
            if (a5 != null && (a2 = a5.a()) != null && (str2 = (String) ZeusTransformUtils.preCheckCast(a2.get("enter_method"), String.class, "com.byted.broadcast.lite")) != null) {
                str3 = str2;
            }
            int hashCode = str3.hashCode();
            if (hashCode != 103668165) {
                if (hashCode == 109399814 && str3.equals("shake")) {
                    map2.put("match_enter_from", "live_outside");
                    return;
                }
                return;
            }
            if (str3.equals("match")) {
                map2.put("match_enter_from", "live_outside");
                return;
            }
            return;
        }
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast("live_detail", CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            map2.put("match_enter_from", "live_detail");
        }
    }

    @JvmStatic
    public static final void b(Map<String, String> map, Integer num) {
        String str;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(map2, "logMap");
        if ((num != null && num.intValue() == 12) || ((num != null && num.intValue() == 8) || (num != null && num.intValue() == 5))) {
            c<Integer> cVar = b.gh;
            l.b(cVar, "LivePluginProperties.LINK_MIC_ALERT_LEVEL");
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
            map2.put("reminder_type", (num2 != null && num2.intValue() == 2) ? "off" : "on");
            c<Integer> cVar2 = b.gh;
            l.b(cVar2, "LivePluginProperties.LINK_MIC_ALERT_LEVEL");
            Integer num3 = (Integer) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Integer.class, "com.byted.broadcast.lite");
            if (num3 != null && num3.intValue() == 2) {
                str = "close";
            } else if (num3 != null && num3.intValue() == 20) {
                str = "follow";
            } else if (num3 != null && num3.intValue() == 21) {
                str = "fans_club";
            } else if (num3 != null && num3.intValue() == 22) {
                str = "fans";
            } else {
                str = (num3 != null && num3.intValue() == 23) ? "all" : "";
            }
            map2.put("reminder_selection", str);
        }
    }
}
