package com.bytedance.android.live.browser.jsbridge.state.p001b;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.BaseStaticState;
import com.bytedance.android.live.linkpk.UserListInviteType;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.h;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.m;
import com.bytedance.android.live.user.b;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LinkMicState.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0014\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/static/LinkMicState;", "Lcom/bytedance/android/live/browser/jsbridge/state/BaseStaticState;", "Lcom/google/gson/JsonObject;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "stateType", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "getStateType", "()Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$StaticState;", "currentValue", "params", "Lcom/google/gson/JsonElement;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkMicState extends BaseStaticState<JsonObject> {

    /* renamed from: b, reason: collision with root package name */
    public static final a f2684b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private final com.bytedance.ies.sdk.widgets.a f2685c;

    public LinkMicState(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.f2685c = aVar;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    public /* synthetic */ IStateObservingService.e d() {
        return (IStateObservingService.e) ZeusTransformUtils.preCheckCast(b(), IStateObservingService.e.class, "com.byted.broadcast.lite");
    }

    public IStateObservingService.f b() {
        return IStateObservingService.f.LINKMIC;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.state.BaseState
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public JsonObject b(JsonElement jsonElement) {
        int i;
        JsonObject jsonObject = new JsonObject();
        com.bytedance.android.live.liveinteract.api.a.a.a a2 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
        l.b(a2, "LinkPlayerState.inst()");
        jsonObject.addProperty("link_audience_state", (Number) ZeusTransformUtils.preCheckCast(a2.q(), Number.class, "com.byted.broadcast.lite"));
        IService a3 = e.a(m.class);
        l.b(a3, "ServiceManager.getServic…IRoomService::class.java)");
        boolean isRecording = ((m) ZeusTransformUtils.preCheckCast(a3, m.class, "com.byted.broadcast.lite")).isRecording();
        int i2 = 1;
        if (isRecording) {
            i = 1;
        } else {
            if (isRecording) {
                throw new kotlin.l();
            }
            i = 0;
        }
        jsonObject.addProperty("is_recording", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(i), Number.class, "com.byted.broadcast.lite"));
        c h = c.h();
        jsonObject.addProperty("channel_id", (Number) ZeusTransformUtils.preCheckCast(Long.valueOf(h.f4368c), Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("pk_id", (Number) ZeusTransformUtils.preCheckCast(Long.valueOf(h.d), Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("pk_time", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(h.j), Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("right_user_id", h.e);
        jsonObject.addProperty("match_type", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(h.N), Number.class, "com.byted.broadcast.lite"));
        jsonObject.addProperty("invitee_list", UserListInviteType.f4399a.d((int) h.g));
        IService a4 = e.a(IInteractService.class);
        l.b(a4, "ServiceManager.getServic…eractService::class.java)");
        jsonObject.addProperty("connection_type", ((IInteractService) ZeusTransformUtils.preCheckCast(a4, IInteractService.class, "com.byted.broadcast.lite")).getLinkConnectionType());
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.f2685c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite");
        jsonObject.addProperty("link_mode", (Number) ZeusTransformUtils.preCheckCast(this.f2685c.b("data_link_state", 0), Number.class, "com.byted.broadcast.lite"));
        IService a5 = e.a(IInteractService.class);
        l.b(a5, "ServiceManager.getServic…eractService::class.java)");
        jsonObject.addProperty("scene", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a5, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), Number.class, "com.byted.broadcast.lite"));
        IService a6 = e.a(IInteractService.class);
        l.b(a6, "ServiceManager.getServic…eractService::class.java)");
        h videoTalkService = ((IInteractService) ZeusTransformUtils.preCheckCast(a6, IInteractService.class, "com.byted.broadcast.lite")).getVideoTalkService();
        l.b(bool, "isAnchor");
        jsonObject.addProperty("self_in_video_talk", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(videoTalkService.a(bool.booleanValue(), ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b()) ? 1 : 0), Number.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.liveinteract.api.a.a.a a7 = com.bytedance.android.live.liveinteract.api.a.a.a.a();
        l.b(a7, "LinkPlayerState.inst()");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(a7.q(), Integer.class, "com.byted.broadcast.lite");
        if (num != null && num.intValue() == 0) {
            i2 = 0;
        }
        jsonObject.addProperty("is_ktv_guest", (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(i2), Number.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.b.ev;
        l.b(cVar, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Object value = cVar.getValue();
        l.b(value, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        jsonObject.addProperty("video_talk_admin_operate", ((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "1" : "0");
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.b.ev;
        l.b(cVar2, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Object value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        jsonObject.addProperty("audio_chat_admin_operate", ((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "1" : "0");
        com.bytedance.android.livesdk.ao.c cVar3 = com.bytedance.android.livesdk.ao.b.ev;
        l.b(cVar3, "LivePluginProperties.LIN…MIC_SUPPORT_ADMIN_OPERATE");
        Object value3 = cVar3.getValue();
        l.b(value3, "LivePluginProperties.LIN…PPORT_ADMIN_OPERATE.value");
        jsonObject.addProperty("intimate_chat_admin_operate", ((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "1" : "0");
        return jsonObject;
    }

    /* compiled from: LinkMicState.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/static/LinkMicState$Companion;", "", "()V", "STATE_ANCHOR", "", "STATE_AUDIENCE", "STATE_NONE", "STATE_PK", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
