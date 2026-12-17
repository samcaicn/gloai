package com.bytedance.android.livesdk.utils;

import android.net.Uri;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* compiled from: UriQueryView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0086\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0003J\u0019\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0000H\u0086\u0002J\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0086\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\u0006\u0010\u0011\u001a\u00020\u0006J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/livesdk/utils/UriQueryView;", "", "baseUriString", "", "(Ljava/lang/String;)V", "baseUri", "Landroid/net/Uri;", "(Landroid/net/Uri;)V", "queryMap", "", "get", Api.KEY_ENCRYPT_RESP_KEY, "remove", "", "set", "value", "toString", "toUri", "view", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.utils.UriQueryView, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UriQueryView {
    private final Map<String, Object> a;
    private final Uri b;

    public UriQueryView(Uri uri) {
        kotlin.jvm.internal.l.d(uri, "baseUri");
        this.b = uri;
        this.a = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (uri.isHierarchical()) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            kotlin.jvm.internal.l.b(queryParameterNames, "baseUri.queryParameterNames");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(queryParameterNames, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String queryParameter = this.b.getQueryParameter(str);
                if (queryParameter == null) {
                    kotlin.jvm.internal.l.a();
                }
                Map<String, Object> map = this.a;
                kotlin.jvm.internal.l.b(str, "it");
                map.put(str, queryParameter);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UriQueryView(java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "baseUriString"
            kotlin.jvm.internal.l.d(r2, r0)
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r0 = "Uri.parse(baseUriString)"
            kotlin.jvm.internal.l.b(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.utils.UriQueryView.<init>(java.lang.String):void");
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        if (str2 != null) {
            this.a.put(str, str2);
        } else {
            this.a.remove(str);
        }
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        this.a.remove(str);
    }

    public final UriQueryView b(String str) {
        UriQueryView uriQueryView;
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        Object obj = this.a.get(str);
        if (ZeusTransformUtils.instanceOf(obj, UriQueryView.class)) {
            return (UriQueryView) ZeusTransformUtils.preCheckCast(obj, UriQueryView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (ZeusTransformUtils.instanceOf(obj, String.class)) {
            Uri parse = Uri.parse((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            kotlin.jvm.internal.l.b(parse, AppConstants.BUNDLE_URI);
            if (parse.isHierarchical()) {
                uriQueryView = new UriQueryView(parse);
            } else {
                Uri uri = Uri.EMPTY;
                kotlin.jvm.internal.l.b(uri, "Uri.EMPTY");
                uriQueryView = new UriQueryView(uri);
            }
        } else {
            Uri uri2 = Uri.EMPTY;
            kotlin.jvm.internal.l.b(uri2, "Uri.EMPTY");
            uriQueryView = new UriQueryView(uri2);
        }
        this.a.put(str, uriQueryView);
        return uriQueryView;
    }

    public final Uri a() {
        String obj;
        Uri.Builder clearQuery = this.b.buildUpon().clearQuery();
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a.entrySet(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object value = entry.getValue();
            if (ZeusTransformUtils.instanceOf(value, UriQueryView.class)) {
                obj = ((UriQueryView) ZeusTransformUtils.preCheckCast(value, UriQueryView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().toString();
            } else {
                obj = value.toString();
            }
            kotlin.jvm.internal.l.b(obj, "if (v is UriQueryView) {….toString()\n            }");
            clearQuery.appendQueryParameter(str, obj);
        }
        Uri build = clearQuery.build();
        kotlin.jvm.internal.l.b(build, "builder.build()");
        return build;
    }

    public String toString() {
        String uri = a().toString();
        kotlin.jvm.internal.l.b(uri, "toUri().toString()");
        return uri;
    }
}
