package com.bytedance.android.live.preinit.setting;

import android.content.Context;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.sp.TTOpenLiveSettingUtil;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.util.LiveSDKConstUtil;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveSettingManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u0004\u0018\u00010\u00042\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\n\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0015R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/preinit/setting/SettingsGetTask;", "Landroid/os/AsyncTask;", "", "Ljava/lang/Void;", "Lcom/google/gson/JsonObject;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "doInBackground", "strings", "", "([Ljava/lang/String;)Lcom/google/gson/JsonObject;", "onPostExecute", "", "jsonObject", "livehostadapter_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.preinit.setting.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SettingsGetTask extends PthreadAsyncTask<String, Void, JsonObject> {
    private final Context a;

    public SettingsGetTask(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        this.a = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
    }

    public /* synthetic */ void onPostExecute(Object obj) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonObject doInBackground(String... strArr) {
        String hostDomain;
        l.d(strArr, "strings");
        IHostNetwork iHostNetwork = (IHostNetwork) ZeusTransformUtils.preCheckCast(e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");
        if (iHostNetwork != null && (hostDomain = iHostNetwork.getHostDomain()) != null) {
            UrlBuilder urlBuilder = new UrlBuilder("https://" + hostDomain + LiveSettingManager.SETTING_PATH);
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            urlBuilder.addParam("webcast_app_id", iHostContext != null ? iHostContext.appId() : 0);
            String sdkVersion = LiveSDKConstUtil.getSdkVersion();
            l.b(sdkVersion, "it");
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(sdkVersion, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                sdkVersion = null;
            }
            if (sdkVersion != null) {
                urlBuilder.addParam("webcast_sdk_version", sdkVersion);
            }
            try {
                String str = NetworkClient.getDefault().get(urlBuilder.build());
                l.b(str, "it");
                if (!(((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0)) {
                    str = null;
                }
                if (str != null) {
                    LiveInitSettingKeys.canReadPerformanceSettings = true;
                    return ((LiveSDKSettingResponse) ZeusTransformUtils.preCheckCast(GsonHelper.get().fromJson(str, LiveSDKSettingResponse.class), LiveSDKSettingResponse.class, "com.byted.broadcast.lite")).getA();
                }
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("ttlive_error", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
        return null;
    }

    public void a(JsonObject jsonObject) {
        if (jsonObject != null) {
            TTOpenLiveSettingUtil.updateSettings(this.a, jsonObject);
        }
    }
}
