package com.bytedance.android.livesdk.utils.config;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.core.app.BundleCompat;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.c;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveBundleOptUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0007J.\u0010\u0010\u001a\n\u0012\u0004\u0012\u0002H\u0012\u0018\u00010\u0011\"\n\b\u0000\u0010\u0012*\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0007J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0007J\"\u0010\u0015\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\nH\u0007J\"\u0010\u0018\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u000fH\u0007J(\u0010\u0019\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0007J\"\u0010\u001a\u001a\u00020\u00162\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH\u0007R\u001b\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/livesdk/utils/config/LiveBundleOptUtils;", "", "()V", "enableBundleOpt", "", "kotlin.jvm.PlatformType", "getEnableBundleOpt", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBundleBinderData", "Landroid/os/Bundle;", "bundle", Api.KEY_ENCRYPT_RESP_KEY, "", "getSerializableBinderData", "Ljava/io/Serializable;", "getSparseArrayBinderData", "Landroid/util/SparseArray;", "T", "Landroid/os/Parcelable;", "getStringBinderData", "putBundleBinderData", "", "value", "putSerializableBinderData", "putSparseArrayBinderData", "putStringBinderData", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveBundleOptUtils {
    public static final LiveBundleOptUtils a = new LiveBundleOptUtils();
    private static final Boolean b;

    static {
        SettingKey settingKey = LiveSettingKeys.LIVE_BUNDLE_OPT_SWITCH;
        l.b(settingKey, "LiveSettingKeys.LIVE_BUNDLE_OPT_SWITCH");
        b = (Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private LiveBundleOptUtils() {
    }

    @JvmStatic
    public static final boolean a() {
        Boolean bool = b;
        l.b(bool, "enableBundleOpt");
        return bool.booleanValue();
    }

    @JvmStatic
    public static final String a(Bundle bundle, String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj != null && ZeusTransformUtils.instanceOf(obj, String.class)) {
            return (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (a()) {
            IBinder binder = BundleCompat.getBinder(bundle, str);
            if (!ZeusTransformUtils.instanceOf(binder, c.class)) {
                binder = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(binder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                Object a2 = cVar.a();
                return (String) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, String.class) ? a2 : null, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }

    @JvmStatic
    public static final Bundle b(Bundle bundle, String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj != null && ZeusTransformUtils.instanceOf(obj, Bundle.class)) {
            return (Bundle) ZeusTransformUtils.preCheckCast(obj, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (a()) {
            IBinder binder = BundleCompat.getBinder(bundle, str);
            if (!ZeusTransformUtils.instanceOf(binder, c.class)) {
                binder = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(binder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                Object a2 = cVar.a();
                return (Bundle) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, Bundle.class) ? a2 : null, Bundle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void a(Bundle bundle, String str, Bundle bundle2) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        l.d(bundle2, "value");
        if (bundle == null) {
            return;
        }
        if (a()) {
            BundleCompat.putBinder(bundle, str, (IBinder) ZeusTransformUtils.preCheckCast(new c(bundle2), IBinder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            bundle.putBundle(str, bundle2);
        }
    }

    @JvmStatic
    public static final Serializable c(Bundle bundle, String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj != null && ZeusTransformUtils.instanceOf(obj, Serializable.class)) {
            return (Serializable) ZeusTransformUtils.preCheckCast(obj, Serializable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (a()) {
            IBinder binder = BundleCompat.getBinder(bundle, str);
            if (!ZeusTransformUtils.instanceOf(binder, c.class)) {
                binder = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(binder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                Object a2 = cVar.a();
                return (Serializable) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, Serializable.class) ? a2 : null, Serializable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }

    @JvmStatic
    public static final <T extends Parcelable> SparseArray<T> d(Bundle bundle, String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj != null && ZeusTransformUtils.instanceOf(obj, SparseArray.class)) {
            return (SparseArray) ZeusTransformUtils.preCheckCast(obj, SparseArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (a()) {
            IBinder binder = BundleCompat.getBinder(bundle, str);
            if (!ZeusTransformUtils.instanceOf(binder, c.class)) {
                binder = null;
            }
            c cVar = (c) ZeusTransformUtils.preCheckCast(binder, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                Object a2 = cVar.a();
                return (SparseArray) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(a2, SparseArray.class) ? a2 : null, SparseArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }
}
