package com.bytedance.android.live.pushstream.monitor;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.pushstream.c.a;
import com.bytedance.android.livehostapi.platform.IHostMonitor;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.ws.LiveWsManager;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PushStreamLogUploader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/pushstream/monitor/PushStreamLogUploader;", "Lcom/bytedance/android/live/pushstream/log/ILogUploader;", "()V", "uploadLog", "", "type", "", "jobj", "Lorg/json/JSONObject;", "livepushstream-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.pushstream.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class PushStreamLogUploader implements a {
    @Override // com.bytedance.android.live.pushstream.c.a
    public void a(String str, JSONObject jSONObject) {
        if (!l.a("live_client_monitor_log", str)) {
            ((IHostMonitor) ZeusTransformUtils.preCheckCast(e.a(IHostMonitor.class), IHostMonitor.class, "com.byted.broadcast.lite")).monitorCommonLog(str, jSONObject);
            return;
        }
        if (jSONObject != null) {
            try {
                String optString = jSONObject.optString("mode");
                l.b(optString, "jobj.optString(\"mode\")");
                if (l.a("live_client_monitor_log", str) && l.a("rtc", optString)) {
                    LiveWsManager liveWsManager = LiveWsManager.getInstance();
                    l.b(liveWsManager, "LiveWsManager.getInstance()");
                    jSONObject.put("live_message_fetch_type", liveWsManager.isWsConnected() ? 1 : 0);
                    ((IHostMonitor) ZeusTransformUtils.preCheckCast(e.a(IHostMonitor.class), IHostMonitor.class, "com.byted.broadcast.lite")).monitorCommonLog(str, jSONObject);
                }
            } catch (Exception e) {
                Logger.e("uploadLog", e.getMessage());
            }
        }
    }
}
