package com.bytedance.android.live.core.setting.v2.tools;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.integrated.counter.outerpay.CJOuterPayManager;
import com.bytedance.android.live.core.setting.LiveSettingOldContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* compiled from: SettingV2Monitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JQ\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016¢\u0006\u0002\u0010\u001dJ6\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00042\b\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004J&\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007J?\u0010%\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\u00042\b\u0010$\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010&\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0002\u0010'R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/bytedance/android/live/core/setting/v2/tools/SettingV2Monitor;", "", "()V", "NO_STICKY", "", "REPORT_TYPE_READ", "REPORT_TYPE_UPDATE", "SETTING_FAIL", "", "SETTING_SUCCESS", "SETTING_V2_COVER", "SETTING_V2_GET_VALUE_EXCEPTION", "SETTING_V2_TIME", "SETTING_V2_UPDATE_RESULT", "SETTING_V2_UPDATE_ROOM_RESULT", "STICKY", "localUpdateResult", "", "statusCode", "dataType", "updateType", "time", "", "updateSize", "deleteSize", NotificationCompat.CATEGORY_MESSAGE, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;IILjava/lang/String;)V", "localUpdateRoomResult", "roomId", "(Ljava/lang/Long;)V", "reportGetValueException", "key", "typeClass", "defaultValue", "reportSettingCoverProbe", CJOuterPayManager.KEY_VERSION, "scene", "reportSettingTimeProbe", "reportType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "live-setting_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.setting.a.e.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SettingV2Monitor {

    /* renamed from: a, reason: collision with root package name */
    public static final SettingV2Monitor f3545a = new SettingV2Monitor();

    private SettingV2Monitor() {
    }

    @JvmStatic
    public static final void a(int i, String str, String str2, Long l, int i2, int i3, String str3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put("data_type", str);
        jSONObject.put("update_type", str2);
        JSONObject jSONObject2 = new JSONObject();
        if (l != null) {
            jSONObject2.put("update_time", ((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("update_size", i2);
        jSONObject3.put("delete_size", i3);
        jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, str3);
        LiveSettingOldContext.a("ttlive_setting_update_v2", jSONObject, jSONObject2, jSONObject3);
        SettingReportMonitor.f3543a.a("_SLADAR", "statusCode = " + i + ", dataType = " + str + ", updateType = " + str2 + ", time = " + l + ", updateSize = " + i2 + ",  deleteSize = " + i3 + ", msg = " + str3);
    }

    public final void a(int i, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put("key", str);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("default_value", str3);
        jSONObject2.put("type", str2);
        jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, str4);
        LiveSettingOldContext.a("ttlive_setting_get_local_value_exception", jSONObject, null, jSONObject2);
        SettingReportMonitor.f3543a.a("_SLADAR", "statusCode = " + i + ", key = " + str + ", msg = " + str4);
    }
}
