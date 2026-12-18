package com.bytedance.android.live.core.monitor;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.core.monitor.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveTraceSchemaMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0007J\b\u0010\u0014\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/core/monitor/LiveTraceSchemaMonitor;", "Lcom/bytedance/android/live/core/monitor/BaseMonitor;", "()V", "CLASS_NAME", "", "SERVICE_NAME_TRACE_SCHEMA_MONITOR", "START_TIME", "canMonitor", "", "monitorEvent", "", "eventModule", "Lcom/bytedance/android/live/core/monitor/BaseMonitor$EventModule;", NotificationCompat.CATEGORY_STATUS, "Lcom/bytedance/android/live/core/monitor/LiveTraceSchemaMonitor$Status;", "statusMsg", "schema", "className", "extraParam", "Lorg/json/JSONObject;", "whenHandleSchemaStart", "HybridType", "Status", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.monitor.LiveTraceSchemaMonitor, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveTraceSchemaMonitor extends com.bytedance.android.live.core.monitor.a {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveTraceSchemaMonitor f3301a = new LiveTraceSchemaMonitor();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f3302b;

    @JvmStatic
    public static final void a(a.EnumC0099a enumC0099a, b bVar, String str, String str2, String str3) {
        a(enumC0099a, bVar, str, str2, str3, null, 32, null);
    }

    private LiveTraceSchemaMonitor() {
    }

    /* compiled from: LiveTraceSchemaMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/core/monitor/LiveTraceSchemaMonitor$Status;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "SUCCESS", "SDK_INIT_UNFINISHED", "URI_INVALID", "ERROR_UNKNOWN", "ENTER_ROOM_PARAMS_INVALID", "ENTER_ROOM_GET_USER_INFO_FAIL", "ENTER_ROOM_COIN_TASK_FAIL", "ENTER_ROOM_ACTIVITY_CREATE_FAIL", "ENTER_ROOM_FRAGMENT_CREATE_FAIL", "BROADCAST_MODULE_NOT_LAUNCH", "BROADCAST_PAGE_CREATE_FAIL", "HYBRID_URL_INVALID", "HYBRID_GET_CONTAINER_TYPE_FAIL", "HYBRID_ANNIE_LOAD_FAIL", "HYBRID_LYNX_LOAD_FAIL", "HYBRID_WEB_LOAD_FAIL", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.c.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        SUCCESS(0),
        SDK_INIT_UNFINISHED(1),
        URI_INVALID(2),
        ERROR_UNKNOWN(3),
        ENTER_ROOM_PARAMS_INVALID(11),
        ENTER_ROOM_GET_USER_INFO_FAIL(12),
        ENTER_ROOM_COIN_TASK_FAIL(13),
        ENTER_ROOM_ACTIVITY_CREATE_FAIL(14),
        ENTER_ROOM_FRAGMENT_CREATE_FAIL(15),
        BROADCAST_MODULE_NOT_LAUNCH(21),
        BROADCAST_PAGE_CREATE_FAIL(22),
        HYBRID_URL_INVALID(31),
        HYBRID_GET_CONTAINER_TYPE_FAIL(32),
        HYBRID_ANNIE_LOAD_FAIL(33),
        HYBRID_LYNX_LOAD_FAIL(34),
        HYBRID_WEB_LOAD_FAIL(35);

        private final int r;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }

        b(int i) {
            this.r = i;
        }

        /* renamed from: a, reason: from getter */
        public final int getR() {
            return this.r;
        }
    }

    /* compiled from: LiveTraceSchemaMonitor.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/core/monitor/LiveTraceSchemaMonitor$HybridType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "ANNIE", "LYNX", "WEB", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.c.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum a {
        ANNIE("annie"),
        LYNX("lynx"),
        WEB("web");

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }

        a(String str) {
        }
    }

    public static /* synthetic */ void a(a.EnumC0099a enumC0099a, b bVar, String str, String str2, String str3, JSONObject jSONObject, int i, Object obj) {
        String str4 = (i & 4) != 0 ? "" : str;
        String str5 = (i & 8) != 0 ? "" : str2;
        String str6 = (i & 16) != 0 ? "" : str3;
        if ((i & 32) != 0) {
            jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast((Object) null, JSONObject.class, "com.byted.broadcast.lite");
        }
        a(enumC0099a, bVar, str4, str5, str6, jSONObject);
    }

    @JvmStatic
    public static final void a(a.EnumC0099a enumC0099a, b bVar, String str, String str2, String str3, JSONObject jSONObject) {
        l.d(enumC0099a, "eventModule");
        l.d(bVar, NotificationCompat.CATEGORY_STATUS);
        l.d(str, "statusMsg");
        if (f3302b) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "event_module", enumC0099a.a());
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "status_msg", str);
            if (str2 == null) {
                str2 = "";
            }
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "schema", str2);
            if (str3 == null) {
                str3 = "";
            }
            com.bytedance.android.live.core.monitor.a.a(jSONObject, "class_name", str3);
            glide.b("ttlive_trace_schema_monitor", bVar.getR(), jSONObject);
            f3302b = false;
        }
    }

    @JvmStatic
    public static final void a() {
        f3302b = true;
    }
}
