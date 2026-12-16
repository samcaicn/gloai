package com.bytedance.android.livesdk.schema;

import android.net.Uri;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: SchemaInterceptHandler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/schema/SchemaInterceptHandler;", "", "()V", "isSystemHandle", "", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.schema.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SchemaInterceptHandler {
    public static final SchemaInterceptHandler a = new SchemaInterceptHandler();

    private SchemaInterceptHandler() {
    }

    @JvmStatic
    public static final boolean a(Uri uri) {
        String scheme;
        if (uri != null && (scheme = uri.getScheme()) != null) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(scheme, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                SettingKey settingKey = LiveConfigSettingKeys.LIVE_SCHEME_HOST_HANDLE_LIST;
                kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_SCHEME_HOST_HANDLE_LIST");
                if (((List) ZeusTransformUtils.preCheckCast(settingKey.getValue(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }
}
