package com.bytedance.android.livesdk.player;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.livesdk.player.utils.LivePlayerResUtils;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* compiled from: LivePlayerStreamTracer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class s implements ILivePlayerVqosLogger {
    private boolean a = false;
    private float b = 0.0f;
    private String c = "tt";
    private int d = 0;
    private int e = 0;

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void vqosMonitor(String str, JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void markStart() {
        this.a = true;
        this.d = LivePlayerResUtils.a();
        this.e = LivePlayerResUtils.b();
        ag.a().a(new Callable() { // from class: com.bytedance.android.livesdk.player.-$$Lambda$s$jQVugj7dWWiPVoRORk47x_0Q6Fk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object a2;
                a2 = s.this.a();
                return a2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a() throws Exception {
        ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
        if (hostService == null) {
            return null;
        }
        Map<String, Long> pssInfo = hostService.getPssInfo(true, true);
        final long j = -1;
        if (pssInfo != null && pssInfo.containsKey(IPerformanceManager.MEM.mem_pss_total) && ((Long) ZeusTransformUtils.preCheckCast(pssInfo.get(IPerformanceManager.MEM.mem_pss_total), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > 0) {
            j = ((Long) ZeusTransformUtils.preCheckCast(pssInfo.get(IPerformanceManager.MEM.mem_pss_total), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() / 1024;
        }
        ag.a().a(new Runnable() { // from class: com.bytedance.android.livesdk.player.-$$Lambda$s$_GS9LMq4hiiVxmAPVEfggkp_MFQ
            @Override // java.lang.Runnable
            public final void run() {
                s.this.a(j);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j) {
        if (!this.a || j < 0) {
            return;
        }
        this.b = (float) j;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void resetMark() {
        this.a = false;
        this.b = 0.0f;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void asyncSendLiveLog(JSONObject jSONObject) {
        ag.a().a(new a(this.d, this.e, this.b, jSONObject));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVqosLogger
    public void asyncSendLiveLogV2(JSONObject jSONObject, String str) {
        ag.a().a(new b(this.d, this.e, this.b, jSONObject, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LivePlayerStreamTracer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b implements Callable {
        private final float a;
        private final JSONObject b;
        private String c;
        private int d;
        private int e;

        b(int i, int i2, float f, JSONObject jSONObject, String str) {
            this.d = i;
            this.e = i2;
            this.a = f;
            this.b = jSONObject;
            this.c = str;
            if (str == null) {
                this.c = "live_client_monitor_log";
            }
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            try {
                a();
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x006a A[Catch: Exception -> 0x0220, TryCatch #0 {Exception -> 0x0220, blocks: (B:7:0x0013, B:10:0x003a, B:12:0x0040, B:14:0x0046, B:16:0x0140, B:18:0x0192, B:19:0x01ad, B:21:0x01c7, B:22:0x01cc, B:24:0x01de, B:28:0x01e9, B:30:0x01f6, B:32:0x01fc, B:34:0x0212, B:37:0x0218, B:40:0x004c, B:42:0x0052, B:44:0x0058, B:48:0x0062, B:50:0x006a, B:52:0x0072, B:54:0x007c, B:56:0x0090, B:57:0x00a5, B:59:0x00ab, B:61:0x00bf, B:63:0x00d7, B:65:0x00f7, B:70:0x0100, B:76:0x0122, B:80:0x012f, B:83:0x013d, B:84:0x0118, B:85:0x010a), top: B:6:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0100 A[Catch: Exception -> 0x0220, TRY_LEAVE, TryCatch #0 {Exception -> 0x0220, blocks: (B:7:0x0013, B:10:0x003a, B:12:0x0040, B:14:0x0046, B:16:0x0140, B:18:0x0192, B:19:0x01ad, B:21:0x01c7, B:22:0x01cc, B:24:0x01de, B:28:0x01e9, B:30:0x01f6, B:32:0x01fc, B:34:0x0212, B:37:0x0218, B:40:0x004c, B:42:0x0052, B:44:0x0058, B:48:0x0062, B:50:0x006a, B:52:0x0072, B:54:0x007c, B:56:0x0090, B:57:0x00a5, B:59:0x00ab, B:61:0x00bf, B:63:0x00d7, B:65:0x00f7, B:70:0x0100, B:76:0x0122, B:80:0x012f, B:83:0x013d, B:84:0x0118, B:85:0x010a), top: B:6:0x0013 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a() {
            /*
                Method dump skipped, instructions count: 570
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.s.b.a():void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LivePlayerStreamTracer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a implements Callable {
        private final float a;
        private final JSONObject b;
        private int c;
        private int d;

        private a(int i, int i2, float f, JSONObject jSONObject) {
            this.c = i;
            this.d = i2;
            this.a = f;
            this.b = jSONObject;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            try {
                a();
                return null;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        private void a() throws Exception {
            ILivePlayerHostService hostService = LivePlayerService.INSTANCE.hostService();
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(hostService.context(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context == null) {
                return;
            }
            this.b.put("product_line", "live");
            this.b.put("start_memory", (int) this.a);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", this.b);
            jSONObject.put("did", hostService.appLogServerDeviceID());
            jSONObject.put(Api.KEY_UID, hostService.currentUserId());
            jSONObject.put("net_type", com.bytedance.android.livesdk.player.utils.g.d(context));
            jSONObject.put("net_des", com.bytedance.android.livesdk.player.utils.g.a());
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), RoomErrorKt.ERROR_CODE_TEEN_MODE).metaData != null) {
                jSONObject.put("app_version_four", context.getPackageManager().getApplicationInfo(context.getPackageName(), RoomErrorKt.ERROR_CODE_TEEN_MODE).metaData.getInt("UPDATE_VERSION_CODE"));
            }
            Log.i("LivePlayerLog", jSONObject.toString());
            this.b.put(Api.KEY_CHANNEL, hostService.channel());
            this.b.put("device_name", Build.MODEL);
            int dalvikPss = LivePlayerService.INSTANCE.hostService().getDalvikPss(context);
            if (dalvikPss != -1) {
                this.b.put("dalvik_pss", dalvikPss);
            }
            this.b.put("screen_height", this.c);
            this.b.put("screen_width", this.d);
            ILivePlayerHostService hostService2 = LivePlayerService.INSTANCE.hostService();
            if (hostService2 != null) {
                hostService2.reportDataToDiagnoseDataManager(this.b);
                String optString = this.b.optString("event_key");
                if (TextUtils.equals(optString, "connect_start") || TextUtils.equals(optString, "connect_end") || TextUtils.equals(optString, "push_stream") || TextUtils.equals(optString, "push_stream_fail")) {
                    this.b.put("audience_count", hostService2.audienceCount());
                }
            }
            PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) ZeusTransformUtils.preCheckCast(LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class), PlayerMonitorConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (playerMonitorConfig != null && playerMonitorConfig.getAnchorLogUseAppLog()) {
                Iterator<String> keys = this.b.keys();
                HashMap hashMap = new HashMap();
                while (keys != null && keys.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    hashMap.put(str, this.b.getString(str));
                }
                hostService.teaLog("livesdk_live_client_monitor_log", hashMap);
                return;
            }
            hostService.slardarLog("live_client_monitor_log", this.b);
        }
    }
}
