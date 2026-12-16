package com.bytedance.android.livesdk.gecko;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.debug.WebOfflineAnalyze;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveResourcesDistribution.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0016\u001a\u00020\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019J\u000e\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo;", "", "()V", "mAccessKey", "", "getMAccessKey", "()Ljava/lang/String;", "setMAccessKey", "(Ljava/lang/String;)V", "mAppVersion", "getMAppVersion", "setMAppVersion", "mDeviceId", "getMDeviceId", "setMDeviceId", "mInterceptInfo", "", "Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo$InterceptInfo;", "getMInterceptInfo", "()Ljava/util/List;", "setMInterceptInfo", "(Ljava/util/List;)V", "setInterceptInfo", "", "matchResult", "", "Lcom/bytedance/falconx/debug/WebOfflineAnalyze$MatchResult;", "setWebOfflineConfig", "webOfflineConfig", "Lcom/bytedance/falconx/WebOfflineConfig;", "InterceptInfo", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.r.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WebOfflineDebugInfo {
    private List<a> a = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public final List<a> a() {
        return this.a;
    }

    public final void a(List<? extends WebOfflineAnalyze.MatchResult> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                WebOfflineAnalyze.MatchResult matchResult = (WebOfflineAnalyze.MatchResult) ZeusTransformUtils.preCheckCast(it.next(), WebOfflineAnalyze.MatchResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                List<a> list3 = this.a;
                boolean z = matchResult.match;
                String str = matchResult.url;
                l.b(str, "info.url");
                String str2 = matchResult.msg;
                l.b(str2, "info.msg");
                list3.add(0, new a(z, str, str2, matchResult.version));
            }
        }
    }

    /* compiled from: LiveResourcesDistribution.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/livesdk/gecko/WebOfflineDebugInfo$InterceptInfo;", "", "match", "", "url", "", "msg", "version", "", "(ZLjava/lang/String;Ljava/lang/String;J)V", "getMatch", "()Z", "getMsg", "()Ljava/lang/String;", "getUrl", "getVersion", "()J", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.r.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private final boolean a;
        private final String b;
        private final String c;
        private final long d;

        public a(boolean z, String str, String str2, long j) {
            l.d(str, "url");
            l.d(str2, "msg");
            this.a = z;
            this.b = str;
            this.c = str2;
            this.d = j;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final String getB() {
            return this.b;
        }

        /* renamed from: c, reason: from getter */
        public final String getC() {
            return this.c;
        }

        /* renamed from: d, reason: from getter */
        public final long getD() {
            return this.d;
        }
    }
}
