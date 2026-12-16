package com.bytedance.android.openbroadcast.broadcast.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: JumpDouyinUtils.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nH\u0002J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004J\u0016\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004J\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004J*\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nJ\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004J*\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nJ\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0004J*\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\nJ\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/openbroadcast/broadcast/util/JumpDouyinUtils;", "", "()V", "PACKAGE_NAME_DOUYIN", "", "PACKAGE_NAME_DOUYIN_HUOSHAN", "PACKAGE_NAME_DOUYIN_LITE", "buildPathWithParams", "path", Api.COL_PARAM, "", "checkAndJumpToApp", "", "context", "Landroid/content/Context;", "packageName", "scheme", "isAppInstalled", "jumpToDouHuo", "pathWithParams", "jumpToDouLite", "jumpToDouyin", "jumpToOpenLive", "isGame", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* renamed from: com.bytedance.android.openbroadcast.a.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JumpDouyinUtils {
    public static final JumpDouyinUtils a = new JumpDouyinUtils();

    private JumpDouyinUtils() {
    }

    public final boolean a(Context context, boolean z) {
        l.e(context, "context");
        JSONObject jSONObject = new JSONObject();
        String str = LiveMode.SCENE_GAME;
        jSONObject.put(LiveMode.SCHEME_SOURCE_PARAMS_LIVE_SCENE, z ? LiveMode.SCENE_GAME : "video");
        if (!z) {
            str = "video_live";
        }
        jSONObject.put("live_type", str);
        jSONObject.put("enter_from", "tobsdk");
        String a2 = a("webcast_open_live", ak.a(t.a("source_params", jSONObject.toString())));
        return a(context, a2) || b(context, a2) || c(context, a2);
    }

    public final boolean a(Context context, String str) {
        l.e(context, "context");
        l.e(str, "pathWithParams");
        return a(context, "com.ss.android.ugc.aweme", "snssdk1128://" + str);
    }

    public final boolean b(Context context, String str) {
        l.e(context, "context");
        l.e(str, "pathWithParams");
        return a(context, "com.ss.android.ugc.aweme.lite", "snssdk2329://" + str);
    }

    public final boolean c(Context context, String str) {
        l.e(context, "context");
        l.e(str, "pathWithParams");
        return a(context, AppConstants.LIVE_STREAM_PKG, "snssdk8663://" + str);
    }

    public final boolean a(Context context, String str, String str2) {
        l.e(context, "context");
        l.e(str, "packageName");
        l.e(str2, "scheme");
        if (!d(context, str)) {
            return false;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str2));
        intent.setFlags(268435456);
        context.startActivity(intent);
        return true;
    }

    public final boolean d(Context context, String str) {
        l.e(context, "context");
        l.e(str, "packageName");
        return context.getPackageManager().getLaunchIntentForPackage(str) != null;
    }

    private final String a(String str, Map<String, String> map) {
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append('&');
            sb.append(entry.getKey());
            sb.append('=');
            sb.append(entry.getValue());
        }
        if (!map.isEmpty()) {
            sb.setCharAt(str.length(), '?');
        }
        String sb2 = sb.toString();
        l.c(sb2, "stringBuilder.toString()");
        return sb2;
    }
}
