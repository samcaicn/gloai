package com.bytedance.android.livesdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpHost;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: LynxSafeDomainUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/utils/LynxSafeDomainUtil;", "", "()V", "inSafeDomain", "", "urlStr", "", "reportUnsafeUrl", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.ax, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxSafeDomainUtil {
    public static final LynxSafeDomainUtil a = new LynxSafeDomainUtil();

    private LynxSafeDomainUtil() {
    }

    public final boolean a(String str) {
        String host;
        String scheme;
        kotlin.jvm.internal.l.d(str, "urlStr");
        Uri parse = Uri.parse(str);
        if (parse == null || (scheme = parse.getScheme()) == null || !scheme.equals("https")) {
            com.bytedance.android.livesdk.log.h.a().a("livesdk_lynx_host_block", kotlin.collections.ak.b(new kotlin.n[]{kotlin.t.a("url", str), kotlin.t.a("reason", HttpHost.DEFAULT_SCHEME_NAME)}), new Object[0]);
        }
        if (parse != null && (host = parse.getHost()) != null) {
            SettingKey settingKey = LiveConfigSettingKeys.LYNX_SAFE_DOMAIN_LIST;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LYNX_SAFE_DOMAIN_LIST");
            String[] strArr = (String[]) settingKey.getValue();
            String[] strArr2 = {"snssdk.com", "jinritemai.com", "bytegecko.com", "bytescm.com", "pstatp.com", "byted.org", "bytedance.net"};
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(host, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return false;
            }
            kotlin.jvm.internal.l.b(strArr, "safeDomainFromSetting");
            for (String str2 : (String[]) kotlin.collections.j.a(strArr2, strArr)) {
                if (!kotlin.jvm.internal.l.a(host, str2)) {
                    if (!kotlin.e.n.c(host, '.' + str2, false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "urlStr");
        if (k.a()) {
            com.bytedance.android.live.core.utils.au.a(str + " not in safe domain");
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_lynx_host_block", kotlin.collections.ak.b(new kotlin.n[]{kotlin.t.a("url", str), kotlin.t.a("reason", "unsafe_domain")}), new Object[0]);
    }
}
