package com.bytedance.android.livesdkapi.util;

import android.os.Bundle;
import android.os.IBinder;
import androidx.core.app.BundleCompat;
import com.bytedance.android.live.m.c;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveSdkApiBundleOptUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/util/LiveSdkApiBundleOptUtils;", "", "()V", "enableBundleOpt", "", "getBundleBinderData", "Landroid/os/Bundle;", "bundle", Api.KEY_ENCRYPT_RESP_KEY, "", "livesdkapi_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveSdkApiBundleOptUtils {
    public static final LiveSdkApiBundleOptUtils INSTANCE = new LiveSdkApiBundleOptUtils();

    private LiveSdkApiBundleOptUtils() {
    }

    @JvmStatic
    public static final boolean enableBundleOpt() {
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (bool = (Boolean) ZeusTransformUtils.preCheckCast(liveService.getLiveSettingValue("live_bundle_opt_switch", false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @JvmStatic
    public static final Bundle getBundleBinderData(Bundle bundle, String key) {
        l.d(key, Api.KEY_ENCRYPT_RESP_KEY);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(key);
        if (obj != null && ZeusTransformUtils.instanceOf(obj, Bundle.class)) {
            return (Bundle) ZeusTransformUtils.preCheckCast(obj, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (enableBundleOpt()) {
            IBinder binder = BundleCompat.getBinder(bundle, key);
            if (!ZeusTransformUtils.instanceOf(binder, c.class)) {
                binder = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(binder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                Object a = cVar.a();
                return (Bundle) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a, Bundle.class) ? a : null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }
}
