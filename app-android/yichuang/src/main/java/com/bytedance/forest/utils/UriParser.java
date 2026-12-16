package com.bytedance.forest.utils;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.model.GeckoModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: UriParser.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u001c\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¨\u0006\u000f"}, d2 = {"Lcom/bytedance/forest/utils/UriParser;", "", "()V", "buildRawUri", "", Api.KEY_CHANNEL, "bundle", "makeRelativeUri", "Landroid/net/Uri;", "path", "sourceUri", "parseChannelBundleByPrefix", "Lcom/bytedance/forest/model/GeckoModel;", "url", "prefix", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.d.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class UriParser {
    public static final UriParser a = new UriParser();

    private UriParser() {
    }

    public final GeckoModel a(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        l.d(str3, "url");
        l.d(str4, "prefix");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                Integer valueOf = Integer.valueOf(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '?', 0, false, 6, (Object) null));
                if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != -1)) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    str3 = str3.substring(0, ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue());
                    l.b(str3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                Integer valueOf2 = Integer.valueOf(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '#', 0, false, 6, (Object) null));
                if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf2, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != -1)) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    int intValue = ((Number) ZeusTransformUtils.preCheckCast(valueOf2, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
                    if (str3 == null) {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                    str3 = str3.substring(0, intValue);
                    l.b(str3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(str4, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '/', false, 2, (Object) null)) {
                    str4 = str4 + '/';
                }
                Integer valueOf3 = Integer.valueOf(n.a((CharSequence) ZeusTransformUtils.preCheckCast(str3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str4, 0, false, 6, (Object) null));
                if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf3, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != -1)) {
                    valueOf3 = null;
                }
                if (valueOf3 != null) {
                    int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(valueOf3, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + str4.length();
                    if (str3 == null) {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                    String substring = str3.substring(intValue2);
                    l.b(substring, "(this as java.lang.String).substring(startIndex)");
                    int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(substring, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '/', 0, false, 6, (Object) null);
                    if (substring != null) {
                        String substring2 = substring.substring(0, a2);
                        l.b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        int i = a2 + 1;
                        if (substring != null) {
                            String substring3 = substring.substring(i);
                            l.b(substring3, "(this as java.lang.String).substring(startIndex)");
                            if ((!n.a((CharSequence) ZeusTransformUtils.preCheckCast(substring2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) && (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(substring3, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)))) {
                                return new GeckoModel("", substring2, substring3);
                            }
                        } else {
                            throw new u("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        throw new u("null cannot be cast to non-null type java.lang.String");
                    }
                }
            }
        }
        return null;
    }

    public final String b(String str, String str2) {
        l.d(str, Api.KEY_CHANNEL);
        if (str2 == null) {
            return str;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            return str;
        }
        return str + '/' + n.a(str2, (CharSequence) ZeusTransformUtils.preCheckCast("/", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public static /* synthetic */ Uri a(UriParser uriParser, String str, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            uri = (Uri) ZeusTransformUtils.preCheckCast((Object) null, Uri.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return uriParser.a(str, uri);
    }

    public final Uri a(String str, Uri uri) {
        l.d(str, "path");
        Uri.Builder path = new Uri.Builder().scheme("local_file").authority("relative").path(str);
        l.b(path, "Uri.Builder()\n        .s…RITY_RELATIVE).path(path)");
        Uri build = g.a(path, uri).build();
        l.b(build, "Uri.Builder()\n        .s…urceUri)\n        .build()");
        return build;
    }
}
