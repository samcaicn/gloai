package com.bytedance.android.live.liveinteract.chatroom.chatroom.util;

import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.a.d;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.IConstantNonNull;
import com.bytedance.ies.sdk.widgets.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: InviteFriendsLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0013\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0002J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0012\u001a\u00020\u0007H\u0002J\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004J\b\u0010\u0014\u001a\u00020\u0007H\u0002J:\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ:\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u000e\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0007J.\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0007J.\u0010#\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005J:\u0010$\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0005J<\u0010(\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0018\u001a\u00020\u00052\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ(\u0010)\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007J\u001e\u0010*\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001e\u0010+\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J=\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00052\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050/2\u0012\u00100\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000101\"\u00020\u0001H\u0002¢\u0006\u0002\u00102¨\u00063"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/util/InviteFriendsLogger;", "", "()V", "getFunctionType", "Lkotlin/Pair;", "", "isKtv", "", "isShortVideo", "isEqualTalk", "getInviteeId", "id", "getInviteeOnline", "inviteeOnline", "(Ljava/lang/Boolean;)Lkotlin/Pair;", "getLiveType", "isAudio", "getUserType", "isOnline", "getUserTypeWithAdmin", "isAnchorOrAdmin", "logAnchorInviteListItemShow", "", "inviteeId", "inviteeType", "canInvite", "recommendReason", "", "logAudienceInviteListItemShow", "logAudienceInviteUserButtonClick", "logAudienceInviteUserButtonShow", "logEmptySeatClick", "isInviteGuideShow", "logExpandMoreBtnClick", "logExpandMoreBtnShow", "logFriendOnlineInfoShow", "logInviteFragmentShow", "requestPage", "enterFrom", "taskName", "logInviteFriendConfirm", "logInviteMoreFriendsBtnClick", "logInviteMoreFriendsBtnShow", "logOptionDialogInviteClick", "sendCommonLog", "eventName", "map", "", "extra", "", "(Ljava/lang/String;Ljava/util/Map;[Ljava/lang/Object;)V", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.g.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InviteFriendsLogger {

    /* renamed from: a, reason: collision with root package name */
    public static final InviteFriendsLogger f4774a = new InviteFriendsLogger();

    private InviteFriendsLogger() {
    }

    public final void a(boolean z, boolean z2, boolean z3) {
        a("anchor_audience_connection_invite_click", ak.a(new n[]{c(z), d(z2), a(this, false, z3, false, 4, (Object) null)}), new Object[0]);
    }

    public static /* synthetic */ void a(InviteFriendsLogger inviteFriendsLogger, boolean z, String str, boolean z2, String str2, String str3, int[] iArr, int i, Object obj) {
        if ((i & 32) != 0) {
            iArr = (int[]) null;
        }
        inviteFriendsLogger.a(z, str, z2, str2, str3, iArr);
    }

    public final void a(boolean z, String str, boolean z2, String str2, String str3, int[] iArr) {
        q h;
        l.d(str, "inviteeId");
        l.d(str3, "inviteeType");
        HashMap hashMap = new HashMap();
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", z ? "voice_live" : "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("online_status", z2 ? "online" : "offline");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("enter_from", "live_detail");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str2 != null ? str2 : "");
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        i a3 = i.a.a(i.b, (a) null, 0L, 3, (Object) null);
        map2.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.b() ? "admin" : "link_user" : "anchor");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_id", str);
        IService a4 = e.a(IInteractService.class);
        l.b(a4, "ServiceManager.getServic…eractService::class.java)");
        if (((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() != 4) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_type", str3);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String arrays = Arrays.toString(iArr);
            l.b(arrays, "Arrays.toString(recommendReason)");
            map3.put("recommend_reason", arrays);
        }
        a("livesdk_anchor_friend_connection_invite", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    public static /* synthetic */ void a(InviteFriendsLogger inviteFriendsLogger, boolean z, boolean z2, boolean z3, String str, String str2, String str3, int i, Object obj) {
        if ((i & 32) != 0) {
            str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        }
        inviteFriendsLogger.a(z, z2, z3, str, str2, str3);
    }

    public final void a(boolean z, boolean z2, boolean z3, String str, String str2, String str3) {
        l.d(str, "requestPage");
        l.d(str2, "enterFrom");
        Map<String, String> b2 = ak.b(new n[]{c(z), a(), t.a("request_page", str), t.a("enter_from", str2)});
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, "com.byted.broadcast.lite"))) {
            b2.put("is_task", "1");
            if (str3 == null) {
                l.a();
            }
            b2.put("activity_name", str3);
        }
        j.a(b2, (Integer) null, (Integer) null, 6, (Object) null);
        a("anchor_invite_page_show", b2, new Object[0]);
    }

    public static /* synthetic */ void a(InviteFriendsLogger inviteFriendsLogger, boolean z, String str, boolean z2, String str2, boolean z3, int[] iArr, int i, Object obj) {
        if ((i & 32) != 0) {
            iArr = (int[]) null;
        }
        inviteFriendsLogger.a(z, str, z2, str2, z3, iArr);
    }

    public final void a(boolean z, String str, boolean z2, String str2, boolean z3, int[] iArr) {
        q h;
        l.d(str, "inviteeId");
        l.d(str2, "inviteeType");
        if (b()) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", z ? "voice_live" : "video_live");
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            IService a2 = e.a(IInteractService.class);
            l.b(a2, "ServiceManager.getServic…eractService::class.java)");
            j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_id", str);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("online_status", z2 ? "online" : "offline");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            i a3 = i.a.a(i.b, (a) null, 0L, 3, (Object) null);
            map2.put("user_type", (a3 == null || (h = a3.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "admin" : "anchor");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_type", str2);
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String arrays = Arrays.toString(iArr);
            l.b(arrays, "Arrays.toString(recommendReason)");
            map3.put("recommend_reason", arrays);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("icon_type", z3 ? "1" : "0");
            a("livesdk_anchor_invitee_show", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
        }
    }

    public final void a(boolean z) {
        if (b()) {
            return;
        }
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", z ? "voice_live" : "video_live");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        a("livesdk_audience_invite_user_button_show", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    public final void b(boolean z) {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", z ? "voice_live" : "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("user_type", "anchor");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        IService a2 = e.a(IInteractService.class);
        l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        a("livesdk_anchor_audience_connection_invite_more_button_show", (Map<String, String>) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[0]);
    }

    private final n<String, String> c(boolean z) {
        return t.a("live_type", z ? "voice_live" : "video_live");
    }

    private final n<String, String> d(boolean z) {
        q h;
        i a2 = i.a.a(i.b, (a) null, 0L, 3, (Object) null);
        return t.a("user_type", (a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? z ? "link_user" : "audience" : "anchor");
    }

    public final n<String, String> a() {
        q h;
        i a2 = i.a.a(i.b, (a) null, 0L, 3, (Object) null);
        return t.a("user_type", (a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) ? "admin" : "anchor");
    }

    public static /* synthetic */ n a(InviteFriendsLogger inviteFriendsLogger, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z3 = false;
        }
        return inviteFriendsLogger.b(z, z2, z3);
    }

    public final n<String, String> b(boolean z, boolean z2, boolean z3) {
        if (d.a_.a() != null || com.bytedance.android.live.liveinteract.plantform.a.e.b.a() != null) {
            return t.a("function_type", "audience");
        }
        return t.a("function_type", z2 ? "watch" : z ? "ktv" : z3 ? "party" : "radio");
    }

    private final boolean b() {
        q h;
        i a2 = i.a.a(i.b, (a) null, 0L, 3, (Object) null);
        return !(a2 == null || (h = a2.h()) == null || !((Boolean) ZeusTransformUtils.preCheckCast(h.c(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) || ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().h();
    }

    private final void a(String str, Map<String, String> map, Object... objArr) {
        h.a().a(str, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class, objArr});
    }
}
