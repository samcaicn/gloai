package com.bytedance.android.livesdk.chatroom.viewmodule;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.slideuptip.SlideTaskManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;

/* compiled from: CrossRoomCountdownProvider.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0010J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\b¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/CrossRoomCountdownProvider;", "", "()V", "hasLuckyBox", "", "roomId", "", "onEnterRoom", "", "onEnterRoom$livesdk_release", "(Ljava/lang/String;)Ljava/lang/Long;", "onLeaveLive", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "onLeaveRoom", "onLeaveRoom$livesdk_release", "setInitialCountDown", "countDownSeconds", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CrossRoomCountdownProvider {
    public static final a a = new a(null);
    private static long b = -1;
    private static final Map<String, Long> c = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
    private static final CrossRoomCountdownProvider d = new CrossRoomCountdownProvider();

    private CrossRoomCountdownProvider() {
    }

    public final void a(String str, long j) {
        kotlin.jvm.internal.l.d(str, "roomId");
        if (j <= 0) {
            return;
        }
        long currentTimeMillis = j + System.currentTimeMillis();
        c.put(str, Long.valueOf(currentTimeMillis));
        b = currentTimeMillis;
    }

    public final Long a(String str) {
        Long d2;
        kotlin.jvm.internal.l.d(str, "roomId");
        a.a f = com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.f();
        if (f != null && glide.a()) {
            if (!com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.c() || com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.d()) {
                long j = b;
                if (j > 0) {
                    return Long.valueOf(j);
                }
                return null;
            }
            if (b > 0) {
                com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.d(true);
                if (b - System.currentTimeMillis() > 0) {
                    au.a("本次下滑直播间已减" + glide.e() + "s时长哦");
                    Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
                    map.put("duration", String.valueOf(glide.e()));
                    com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.a("tobsdk_livesdk_minus_time_result", map);
                    b = b - (glide.e() * ((long) 1000));
                }
                return Long.valueOf(b);
            }
        }
        com.bytedance.android.livesdk.provider.a.b a2 = com.bytedance.android.livesdk.provider.a.b.a.a();
        if (a2 != null && (d2 = a2.d()) != null) {
            long longValue = ((Number) ZeusTransformUtils.preCheckCast(d2, Number.class, "com.byted.broadcast.lite")).longValue();
            if (longValue > 0) {
                return Long.valueOf(longValue);
            }
        }
        Map<String, Long> map2 = c;
        Long l = (Long) ZeusTransformUtils.preCheckCast(map2.get(str), Long.class, "com.byted.broadcast.lite");
        if (l == null) {
            return null;
        }
        long longValue2 = l.longValue();
        if (longValue2 <= 604800000) {
            map2.put(str, Long.valueOf(longValue2 + System.currentTimeMillis()));
        }
        return (Long) ZeusTransformUtils.preCheckCast(map2.get(str), Long.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(androidx.fragment.app.FragmentActivity r15) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.CrossRoomCountdownProvider.a(androidx.fragment.app.FragmentActivity):void");
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "roomId");
        Map<String, Long> map = c;
        Long l = (Long) ZeusTransformUtils.preCheckCast(map.get(str), Long.class, "com.byted.broadcast.lite");
        if (l != null) {
            long longValue = l.longValue();
            if (longValue < 604800000) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis > longValue) {
                map.remove(str);
            } else {
                map.put(str, Long.valueOf(longValue - currentTimeMillis));
            }
        }
    }

    public final boolean c(String str) {
        kotlin.jvm.internal.l.d(str, "roomId");
        return c.containsKey(str);
    }

    /* compiled from: CrossRoomCountdownProvider.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0015\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/CrossRoomCountdownProvider$Companion;", "", "()V", "AUTH_REWARD_STATUS", "", "COUNTDOWN_STAMP_THRESHOLD", "", "INSTANCE", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/CrossRoomCountdownProvider;", "getINSTANCE", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/CrossRoomCountdownProvider;", "KEY_COUNT_DOWN", "csjBoxCountdownFinishTime", "roomIdExcitationBoxMap", "", "getCloseDialogSchema", IHostAction.BUNDLE_URL, "toOtherRoom", "", "getCloseDialogUrl", "getCountDownDuration", "getFirstRoomId", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final String d() {
            return "https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/webcast_saas/mono/h5/douyin_saas_h5_ad/template/pages/excitation_box/index.html?leave=1&web_bg_color=%2300000000";
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final CrossRoomCountdownProvider a() {
            return CrossRoomCountdownProvider.d;
        }

        public final String b() {
            String str = (String) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast(CrossRoomCountdownProvider.c.keySet(), Iterable.class, "com.byted.broadcast.lite")), String.class, "com.byted.broadcast.lite");
            return str != null ? str : "";
        }

        public final long c() {
            a.a f = com.bytedance.android.livesdk.slideuptip.SlideTaskManager.a.f();
            if (f == null || !glide.b()) {
                Long l = (Long) ZeusTransformUtils.preCheckCast(s.d((Iterable) ZeusTransformUtils.preCheckCast(CrossRoomCountdownProvider.c.values(), Iterable.class, "com.byted.broadcast.lite")), Long.class, "com.byted.broadcast.lite");
                long longValue = l != null ? l.longValue() : 0L;
                return longValue > 604800000 ? longValue - System.currentTimeMillis() : longValue;
            }
            long currentTimeMillis = CrossRoomCountdownProvider.b - System.currentTimeMillis();
            if (currentTimeMillis > 0) {
                return currentTimeMillis;
            }
            return 0L;
        }

        public final String a(String str, boolean z) {
            kotlin.jvm.internal.l.d(str, IHostAction.BUNDLE_URL);
            StringBuilder sb = new StringBuilder();
            SettingKey<String> settingKey = LiveConfigSettingKeys.GLIDE_CSJ_CUT_TIME_STAY_SCHEMA;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.GL…_CSJ_CUT_TIME_STAY_SCHEMA");
            sb.append((String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
            sb.append("&leave=1&jumping_other_room=");
            sb.append(z);
            return sb.toString();
        }
    }
}
