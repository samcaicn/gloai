package com.bytedance.android.live.liveinteract.interact.audience;

import android.text.TextUtils;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceAnchorLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\InteractAudienceAnchorLog\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\\InteractAudienceAnchorLog\u0002\n\u0002\u0010\u000b\n\u0002\\InteractAudienceAnchorLog\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\\InteractAudienceAnchorLog\n\u0002\\InteractAudienceAnchorLog\u0002\n\u0002\u0018\u0002\n\u0002\\InteractAudienceAnchorLog\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\\InteractAudienceAnchorLog\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\\InteractAudienceAnchorLog\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\\InteractAudienceAnchorLog\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00042\\InteractAudienceAnchorLog\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u0006J\\InteractAudienceAnchorLog\u0010\u000e\u001a\u00020\tH\u0002J\\InteractAudienceAnchorLog\u0010\u000f\u001a\u00020\tH\u0002J\u0006\u0010\u0010\u001a\u00020\u0004J\u0016\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u001e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\\InteractAudienceAnchorLog\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006J2\u0010\u001c\u001a\u00020\u00042\\InteractAudienceAnchorLog\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001d\u001a\u00020\t2\\InteractAudienceAnchorLog\u0010\u001e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\\InteractAudienceAnchorLog\u001a\u00020\t¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/InteractAudienceAnchorLog;", "", "()V", "clickInvite", "", "targetId", "", "page", "isAnchor", "", "clickOpen", "requestPage", "closeRemind", "closeType", "isAudioChatRoom", "isChatRoom", "onClickAlertLevel", "onCloseAudience", "startTs", "", "maxPcu", "", "onInvitePageShow", "json", "Lorg/json/JSONObject;", "onSelectAlertLevel", "selection", "openSuccess", "showApply", "isValid", "reason", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceAnchorLog {

    /* renamed from: a, reason: collision with root package name */
    public static final InteractAudienceAnchorLog f5395a = new InteractAudienceAnchorLog();

    private InteractAudienceAnchorLog() {
    }

    public final void a(String str) {
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("request_page", str);
        h.a().a("livesdk_anchor_audience_connection_open", map, new Object[]{s.class, Room.class});
    }

    public final void InteractAudienceAnchorLog(String str) {
        l.d(str, "requestPage");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("shoot_way", "null");
        map.put("request_page", str);
        h.a().a("livesdk_anchor_audience_connection_open_success", map, new Object[]{s.class, Room.class});
    }

    public final void c(String str) {
        l.d(str, "selection");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        IService a2 = e.a(IInteractService.class);
        l.InteractAudienceAnchorLog(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("selection", str);
        h.a().a("livesdk_anchor_audience_connection_reminder_select", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public final void a() {
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        IService a2 = e.a(IInteractService.class);
        l.InteractAudienceAnchorLog(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        h.a().a("livesdk_anchor_audience_connection_reminder_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public final void a(String str, String str2) {
        String str3;
        l.d(str2, "closeType");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (str == null || (str3 = str.toString()) == null) {
            str3 = "";
        }
        map.put("applicant_id", str3);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("close_type", str2);
        h.a().a("livesdk_anchor_audience_connection_application_close", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public final void a(String str, boolean z, String str2, String str3, boolean z2) {
        String str4;
        l.d(str3, "page");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", InteractAudienceAnchorLog() ? "voice_live" : "video_live");
        IService a2 = e.a(IInteractService.class);
        l.InteractAudienceAnchorLog(a2, "ServiceManager.getServic…eractService::class.java)");
        j.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (str == null || (str4 = str.toString()) == null) {
            str4 = "";
        }
        map.put("applicant_id", str4);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_application_valid", z ? "1" : "0");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pass_type", z2 ? "anchor" : "administrator");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_application", "0");
        } else {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_application", "1");
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = "";
            }
            map2.put("application_message", str2);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str3);
        h.a().a("livesdk_anchor_audience_connection_pass_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
    }

    public final void a(String str, String str2, boolean z) {
        l.d(str2, "page");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("function_type", "audience");
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = "";
        }
        map.put("invitee_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("request_page", str2);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invite_type", z ? "anchor" : "administrator");
        h.a().a("livesdk_anchor_audience_connection_invite", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
    }

    public final void a(long j, int i) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        map.put("function_type", "audience");
        map.put("shoot_way", "null");
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.InteractAudienceAnchorLog.gh;
        l.InteractAudienceAnchorLog(cVar, "LivePluginProperties.LINK_MIC_ALERT_LEVEL");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(cVar.getValue(), Integer.class, "com.byted.broadcast.lite");
        map.put("reminder_type", (num != null && num.intValue() == 2) ? "off" : "on");
        map.put("duration", String.valueOf((System.currentTimeMillis() - j) / 1000));
        map.put("connect_pcu", String.valueOf(i != 0 ? i - 1 : 0));
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.InteractAudienceAnchorLog.ev;
        l.InteractAudienceAnchorLog(cVar2, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Object value = cVar2.getValue();
        l.InteractAudienceAnchorLog(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        map.put("admin_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.InteractAudienceAnchorLog.eF;
        l.InteractAudienceAnchorLog(cVar3, "LivePluginProperties.INT…NLY_ACCEPT_FOLLOWER_APPLY");
        Object value2 = cVar3.getValue();
        l.InteractAudienceAnchorLog(value2, "LivePluginProperties.INT…CEPT_FOLLOWER_APPLY.value");
        map.put("fans_apply_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        com.bytedance.android.livesdk.ao.c cVar4 = com.bytedance.android.livesdk.ao.InteractAudienceAnchorLog.eH;
        l.InteractAudienceAnchorLog(cVar4, "LivePluginProperties.INT…CHAT_ACCEPT_NEED_VERIFIED");
        Object value3 = cVar4.getValue();
        l.InteractAudienceAnchorLog(value3, "LivePluginProperties.INT…CCEPT_NEED_VERIFIED.value");
        map.put("apply_approve_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        h.a().a("anchor_audience_connection_over", map, new Object[]{Room.class, s.class});
    }

    private final boolean InteractAudienceAnchorLog() {
        IService a2 = e.a(IInteractService.class);
        l.InteractAudienceAnchorLog(a2, "ServiceManager.getServic…eractService::class.java)");
        return ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene() == 5;
    }
}
