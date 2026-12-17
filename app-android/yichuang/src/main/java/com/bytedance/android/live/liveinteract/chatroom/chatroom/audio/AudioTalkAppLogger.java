package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio;

import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AudioTalkAppLogger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\bJ \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0016\u001a\u00020\bJ8\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkAppLogger;", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "logAnchorInviteGuideClick", "", "userType", "", "logAnchorInviteGuideShow", "logConnectionOneMinute", "connectCount", "", "logGuestApply", "applySource", "isAutoJoin", "", "logGuestApplyGuideShow", "logGuestConnected", "connectType", "logGuestGuideBubbleShow", "logGuestOver", "disconnectSource", "overType", "duration", "", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioTalkAppLogger {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4522a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final com.bytedance.ies.sdk.widgets.a f4523b;

    public AudioTalkAppLogger(com.bytedance.ies.sdk.widgets.a aVar) {
        l.d(aVar, "dataCenter");
        this.f4523b = aVar;
    }

    /* compiled from: AudioTalkAppLogger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/AudioTalkAppLogger$Companion;", "", "()V", "logAnchorInvite", "", "uid", "", "fromProfile", "", "logGuestInvited", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        @JvmStatic
        public final void a() {
            h.a().a("guest_connection_invited", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class, s.class});
        }
    }

    public final void a(int i, boolean z) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
            map.put("request_page", "seat");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
            map.put("request_page", "bottom");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
            map.put("request_page", "popup");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.e) {
            map.put("request_page", "seat_popup");
        }
        if (z) {
            map.put("is_approve_needed", "0");
        } else {
            map.put("is_approve_needed", "1");
        }
        Object b2 = this.f4523b.b("data_audio_chat_support_send_gift_to_linker", true);
        l.b(b2, "dataCenter.get(WidgetCon…END_GIFT_TO_LINKER, true)");
        map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        map.put("guest_connection_type", "live_chat");
        h.a().a("livesdk_guest_connection_apply", map, new Object[]{Room.class, s.class});
    }

    public final void a(int i, boolean z, String str) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
            map.put("request_page", "seat");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
            map.put("request_page", "bottom");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
            map.put("request_page", "popup");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.e) {
            map.put("request_page", "seat_popup");
        }
        map.put("connect_type", str != null ? str : "");
        if (l.a(str, "apply")) {
            if (z) {
                map.put("is_approve_needed", "0");
            } else {
                map.put("is_approve_needed", "1");
            }
        }
        map.put("guest_connection_type", "live_chat");
        Object b2 = this.f4523b.b("data_audio_chat_support_send_gift_to_linker", true);
        l.b(b2, "dataCenter.get(WidgetCon…END_GIFT_TO_LINKER, true)");
        map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        h.a().a("guest_connection_success", map, new Object[]{Room.class, s.class});
    }

    public final void a(int i, int i2, boolean z, String str, String str2, long j) {
        l.d(str2, "overType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        if (i == com.bytedance.android.live.liveinteract.plantform.c.a.b) {
            map.put("request_page", "seat");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.c) {
            map.put("request_page", "bottom");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.d) {
            map.put("request_page", "popup");
        } else if (i == com.bytedance.android.live.liveinteract.plantform.c.a.e) {
            map.put("request_page", "seat_popup");
        }
        if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.j) {
            map.put("break_page", "bottom");
        } else if (i2 == com.bytedance.android.live.liveinteract.plantform.c.a.i) {
            map.put("break_page", "seat");
        }
        map.put("connect_type", str != null ? str : "");
        map.put("over_type", str2);
        if (j < 0) {
            map.put("duration", "0");
        } else {
            map.put("duration", String.valueOf(j));
        }
        if (l.a(str, "apply")) {
            if (z) {
                map.put("is_approve_needed", "0");
            } else {
                map.put("is_approve_needed", "1");
            }
        }
        Object b2 = this.f4523b.b("data_audio_chat_support_send_gift_to_linker", true);
        l.b(b2, "dataCenter.get(WidgetCon…END_GIFT_TO_LINKER, true)");
        map.put("gift_guest_switch_type", ((Boolean) ZeusTransformUtils.preCheckCast(b2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? "on" : "off");
        h.a().a("guest_connection_over", map, new Object[]{Room.class, s.class});
    }

    public final void a(int i) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("connect_acu", String.valueOf(i));
        map.put("room_type", "radio");
        h.a().a("anchor_audience_connection_onemin", map, new Object[]{Room.class});
    }

    public final void a(String str) {
        l.d(str, "userType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", "seat");
        map.put("user_type", str);
        h.a().a("anchor_invite_guide_show", map, new Object[]{Room.class});
    }

    public final void b(String str) {
        l.d(str, "userType");
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", "seat");
        map.put("user_type", str);
        h.a().a("anchor_invite_guide_icon_click", map, new Object[]{Room.class});
    }

    public final void a() {
        h.a().a("anchor_head_toast_show", (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    public final void b() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("request_page", "seat");
        h.a().a("guest_apply_guide_show", map, new Object[]{Room.class});
    }
}
