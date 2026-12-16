package com.bytedance.android.monitorV2;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitorV2.dedupcheck.DataDeduplicationManager;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.a;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.apm.ApmAgent;
import com.bytedance.applog.server.Api;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.z;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DataReporter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J6\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0018\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010 \u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0004H\u0002J\u0012\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u0004H\u0002J\u0018\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0012\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0004H\u0002J<\u0010,\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\u001a\u0010-\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010.2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u001c\u0010/\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010.2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u00100\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u000102J\u0012\u00103\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u000102H\u0002J(\u00104\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/bytedance/android/monitorV2/DataReporter;", "", "()V", "SERVICE", "", "TAG", "dataDeduplicationManager", "Lcom/bytedance/android/monitorV2/dedupcheck/DataDeduplicationManager;", "enableDedup", "", "sIncIdMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicLong;", "singleExecutorService", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "checkAllEventSample", "customInfo", "Lcom/bytedance/android/monitorV2/entity/CustomInfo;", "checkCanSample", "checkEventSample", "dedupMonitor", "", "monitor", "Lcom/bytedance/android/monitorV2/webview/IHybridMonitor;", "jsonObj", "Lorg/json/JSONObject;", "eventType", "containerType", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/HybridEvent;", "doubleReport", "extractBid", "getIncId", "bid", "getShortMsg", "msg", "hitSample", "data", "bidConfig", "Lcom/bytedance/android/monitorV2/hybridSetting/entity/BidInfo$BidConfig;", "isInALogFilter", "parseBid", "url", "realMonitor", "reportCommonEvent", "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "reportCommonEventInner", "reportCustomEvent", "customEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "reportCustomEventInner", "upload", "service", "result", "com.bytedance.android.hybrid.monitor.base"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DataReporter {
    public static final DataReporter a = new DataReporter();
    private static DataDeduplicationManager b = new DataDeduplicationManager();
    private static final ExecutorService c = PThreadExecutorsUtils.newSingleThreadExecutor(new DefaultThreadFactory("/DataReporter"));
    private static final ConcurrentHashMap<String, AtomicLong> d = new ConcurrentHashMap<>();

    private DataReporter() {
    }

    public static final /* synthetic */ void a(DataReporter dataReporter, CommonEvent commonEvent, com.bytedance.android.monitorV2.webview.b bVar) {
        dataReporter.b(commonEvent, (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final boolean a(Object obj, a.C0027a c0027a) {
        if (ZeusTransformUtils.instanceOf(obj, CommonEvent.class)) {
            String str = ((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getD().c;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 117588) {
                    if (hashCode == 3337239 && str.equals("lynx")) {
                        return com.bytedance.android.monitorV2.util.b.a(((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEventType(), c0027a);
                    }
                } else if (str.equals(HotsoonAd.AdType.TYPE_WEB)) {
                    return com.bytedance.android.monitorV2.util.b.b(((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEventType(), c0027a);
                }
            }
            return com.bytedance.android.monitorV2.util.b.c(((CommonEvent) ZeusTransformUtils.preCheckCast(obj, CommonEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEventType(), c0027a);
        }
        if (!ZeusTransformUtils.instanceOf(obj, CustomEvent.class)) {
            return false;
        }
        com.bytedance.android.monitorV2.entity.c a2 = ((CustomEvent) ZeusTransformUtils.preCheckCast(obj, CustomEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
        if (a2 == null) {
            l.a();
        }
        return a(a2);
    }

    private final String a(String str) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str2 = "";
        if (charSequence == null || n.a(charSequence)) {
            return "";
        }
        Matcher matcher = Pattern.compile("[?&]bd_hybrid_monitor_bid=([^&#]+)").matcher((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (matcher.find()) {
            String group = matcher.group(1);
            l.b(group, "matcher.group(1)");
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(group, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int length = charSequence2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = charSequence2.charAt(!z ? i : length) <= ' ';
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            str2 = charSequence2.subSequence(i, length + 1).toString();
        }
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            RegexMatcher regexMatcher = RegexMatcher.a;
            HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
            l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
            com.bytedance.android.monitorV2.j.g hybridSettingManager = hybridMultiMonitor.getHybridSettingManager();
            l.b(hybridSettingManager, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
            str2 = regexMatcher.a(str, hybridSettingManager.d());
        }
        com.bytedance.android.monitorV2.l.b.b("DataReporter", "regexMatcher: " + str2);
        return str2;
    }

    private final String a(String str, JSONObject jSONObject) {
        if (!l.a("custom", str)) {
            try {
                String string = jSONObject.getJSONObject("nativeBase").getJSONObject("bid_info").getString("setting_bid");
                l.b(string, "jsonObj.getJSONObject(Re…Const.Params.SETTING_BID)");
                return string;
            } catch (JSONException e) {
                com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        } else {
            try {
                String string2 = jSONObject.getJSONObject("bid_info").getString("setting_bid");
                l.b(string2, "jsonObj.getJSONObject(Re…Const.Params.SETTING_BID)");
                return string2;
            } catch (JSONException e2) {
                com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        return "";
    }

    private final AtomicLong b(String str) {
        ConcurrentHashMap<String, AtomicLong> concurrentHashMap = d;
        AtomicLong atomicLong = (AtomicLong) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(str), AtomicLong.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (atomicLong != null) {
            return atomicLong;
        }
        AtomicLong atomicLong2 = new AtomicLong();
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, atomicLong2);
        return atomicLong2;
    }

    private final void b(String str, JSONObject jSONObject) {
        DoubleReportChecker.a.c(str, a(str, jSONObject));
    }

    private final String c(String str) {
        if (str.length() <= 500) {
            return str;
        }
        if (str == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String substring = str.substring(0, 500);
        l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    private final boolean d(String str) {
        return l.a("jsbPerf", str) || l.a("custom", str);
    }

    public static /* synthetic */ void a(DataReporter dataReporter, com.bytedance.android.monitorV2.webview.b bVar, JSONObject jSONObject, String str, String str2, HybridEvent hybridEvent, int i, Object obj) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 16) != 0) {
            hybridEvent = (HybridEvent) ZeusTransformUtils.preCheckCast((Object) null, HybridEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        dataReporter.a(bVar2, jSONObject, str, str2, hybridEvent);
    }

    public final void a(com.bytedance.android.monitorV2.webview.b bVar, JSONObject jSONObject, String str, String str2, HybridEvent hybridEvent) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONObject == null || str == null || str2 == null) {
            if (hybridEvent != null) {
                hybridEvent.a(HybridEvent.c.PARAM_EXCEPTION);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject2, "extra", jSONObject);
        b(str, jSONObject);
        try {
            if (bVar2 != null) {
                com.bytedance.android.monitorV2.l.b.b("DataReporter", "use another " + bVar2);
                bVar2.a("bd_hybrid_monitor_service_all_in_one", 0, null, jSONObject2);
            } else {
                a("bd_hybrid_monitor_service_all_in_one", str, str2, jSONObject2);
            }
            if (hybridEvent != null) {
                hybridEvent.m();
            }
            com.bytedance.android.monitorV2.l.b.b("DataReporter", "upload " + str);
            HybridMultiMonitor.getInstance().notifyReportInterceptor("bd_hybrid_monitor_service_all_in_one", str, str2, jSONObject2);
            if (d(str)) {
                return;
            }
            z zVar = z.a;
            String jSONObject3 = jSONObject2.toString();
            l.b(jSONObject3, "result.toString()");
            String format = String.format("report: event:%s container:%s data:%s", Arrays.copyOf(new Object[]{str, str2, c(jSONObject3)}, 3));
            l.b(format, "java.lang.String.format(format, *args)");
            com.bytedance.android.monitorV2.l.b.b("DataReporter", format);
        } catch (Throwable th) {
            if (hybridEvent != null) {
                hybridEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            }
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    private final void a(String str, String str2, String str3, JSONObject jSONObject) {
        ApmAgent.monitorEvent(str, (JSONObject) null, (JSONObject) null, jSONObject);
    }

    private final void b(com.bytedance.android.monitorV2.webview.b bVar, JSONObject jSONObject, String str, String str2, HybridEvent hybridEvent) {
        b.a((com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), jSONObject, str, str2, hybridEvent);
    }

    /* compiled from: DataReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Runnable {
        final /* synthetic */ CommonEvent a;
        final /* synthetic */ com.bytedance.android.monitorV2.webview.b b;

        a(CommonEvent commonEvent, com.bytedance.android.monitorV2.webview.b bVar) {
            com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = commonEvent;
            this.b = bVar2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DataReporter.a(DataReporter.a, this.a, this.b);
        }
    }

    public final void a(CommonEvent commonEvent, com.bytedance.android.monitorV2.webview.b bVar) {
        c.submit((Runnable) ZeusTransformUtils.preCheckCast(new a(commonEvent, (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void b(CommonEvent commonEvent, com.bytedance.android.monitorV2.webview.b bVar) {
        com.bytedance.android.monitorV2.webview.b bVar2 = (com.bytedance.android.monitorV2.webview.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.bytedance.android.monitorV2.webview.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (commonEvent == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new NullPointerException("data should not be null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            com.bytedance.android.monitorV2.l.b.b("DataReporter", "reportNormalData: " + commonEvent.getD().c + ", " + commonEvent.getEventType());
            commonEvent.f().put("regex_bid", a(commonEvent.getD().a));
            String a2 = ReportDataUtils.a.a((Object) commonEvent);
            a.C0027a a3 = ReportDataUtils.a.a(a2);
            boolean a4 = a(commonEvent, a3);
            DoubleReportChecker doubleReportChecker = DoubleReportChecker.a;
            String n = commonEvent.getEventType();
            String str = a3.a;
            l.b(str, "bidConfig.bid");
            doubleReportChecker.a(n, str);
            DoubleReportChecker.a.a(commonEvent, a2, a4);
            if (!a4) {
                commonEvent.l();
                return;
            }
            DoubleReportChecker doubleReportChecker2 = DoubleReportChecker.a;
            String n2 = commonEvent.getEventType();
            String str2 = a3.a;
            l.b(str2, "bidConfig.bid");
            doubleReportChecker2.b(n2, str2);
            JSONObject a5 = ReportDataUtils.a.a(commonEvent);
            AtomicLong b2 = b(a2);
            JSONObject jSONObject = new JSONObject();
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "uuid", UUID.randomUUID().toString());
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "inc_id", b2.incrementAndGet());
            com.bytedance.android.monitorV2.util.f.a(a5, "debugLog", jSONObject);
            String str3 = commonEvent.getD().c;
            if (str3 == null) {
                str3 = "";
            }
            b(bVar2, a5, commonEvent.getEventType(), str3, (HybridEvent) ZeusTransformUtils.preCheckCast(commonEvent, HybridEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Throwable th) {
            if (commonEvent != null) {
                commonEvent.a(HybridEvent.c.CATCH_EXCEPTION);
            }
            com.bytedance.android.monitorV2.util.c.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataReporter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ CustomEvent a;

        b(CustomEvent customEvent) {
            this.a = customEvent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DataReporter.a.b(this.a);
        }
    }

    public final void a(CustomEvent customEvent) {
        c.submit((Runnable) ZeusTransformUtils.preCheckCast(new b(customEvent), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(CustomEvent customEvent) {
        StringBuilder sb = new StringBuilder();
        sb.append("monitorCustom: ");
        sb.append(customEvent != null ? customEvent.getA() : null);
        com.bytedance.android.monitorV2.l.b.b("DataReporter", sb.toString());
        if ((customEvent != null ? customEvent.getA() : null) == null) {
            return;
        }
        Map<String, Object> f = customEvent.f();
        com.bytedance.android.monitorV2.entity.c a2 = customEvent.getA();
        if (a2 == null) {
            l.a();
        }
        f.put("regex_bid", a(a2.a()));
        String a3 = ReportDataUtils.a.a((Object) customEvent);
        com.bytedance.android.monitorV2.entity.c a4 = customEvent.getA();
        if (a4 == null) {
            l.a();
        }
        a4.b(a3);
        a.C0027a a5 = ReportDataUtils.a.a(a3);
        DoubleReportChecker doubleReportChecker = DoubleReportChecker.a;
        String str = a5.a;
        l.b(str, "bidConfig.bid");
        doubleReportChecker.a("custom", str);
        if (!a(customEvent, a5)) {
            if (customEvent != null) {
                customEvent.l();
                return;
            }
            return;
        }
        DoubleReportChecker doubleReportChecker2 = DoubleReportChecker.a;
        String str2 = a5.a;
        l.b(str2, "bidConfig.bid");
        doubleReportChecker2.b("custom", str2);
        z zVar = z.a;
        Object[] objArr = new Object[2];
        com.bytedance.android.monitorV2.entity.c a6 = customEvent.getA();
        if (a6 == null) {
            l.a();
        }
        objArr[0] = a6.b();
        com.bytedance.android.monitorV2.entity.c a7 = customEvent.getA();
        if (a7 == null) {
            l.a();
        }
        objArr[1] = a7.c();
        String format = String.format("do report bid: %s, event: %s", Arrays.copyOf(objArr, 2));
        l.b(format, "java.lang.String.format(format, *args)");
        com.bytedance.android.monitorV2.l.b.b("DataReporter", format);
        JSONObject a8 = ReportDataUtils.a.a(customEvent);
        AtomicLong b2 = b(a3);
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "uuid", UUID.randomUUID().toString());
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "inc_id", b2.incrementAndGet());
        com.bytedance.android.monitorV2.util.f.a(a8, "debugLog", jSONObject);
        try {
            com.bytedance.android.monitorV2.entity.c a9 = customEvent.getA();
            if (a9 == null) {
                l.a();
            }
            b(a9.n(), a8, "custom", "", (HybridEvent) ZeusTransformUtils.preCheckCast(customEvent, HybridEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
            com.bytedance.android.monitorV2.l.b.c("DataReporter", "monitorCustom error: " + th.getMessage());
        }
    }

    private final boolean a(com.bytedance.android.monitorV2.entity.c cVar) {
        String b2 = cVar.b();
        String c2 = cVar.c();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return false;
        }
        if (com.bytedance.android.monitorV2.util.b.a(b2, c2) == 1) {
            z zVar = z.a;
            String format = String.format("bid: %s, event: %s, sample hit", Arrays.copyOf(new Object[]{b2, c2}, 2));
            l.b(format, "java.lang.String.format(format, *args)");
            com.bytedance.android.monitorV2.l.b.b("DataReporter", format);
            return true;
        }
        if (com.bytedance.android.monitorV2.util.b.a(b2, c2) == 0) {
            z zVar2 = z.a;
            String format2 = String.format("bid: %s, event: %s, sample not hit", Arrays.copyOf(new Object[]{b2, c2}, 2));
            l.b(format2, "java.lang.String.format(format, *args)");
            com.bytedance.android.monitorV2.l.b.b("DataReporter", format2);
            return false;
        }
        z zVar3 = z.a;
        String format3 = String.format("bid: %s, event: %s, sample not found, checking all...", Arrays.copyOf(new Object[]{b2, c2}, 2));
        l.b(format3, "java.lang.String.format(format, *args)");
        com.bytedance.android.monitorV2.l.b.b("DataReporter", format3);
        return b(cVar);
    }

    private final boolean b(com.bytedance.android.monitorV2.entity.c cVar) {
        String c2 = cVar.c();
        if (com.bytedance.android.monitorV2.util.b.b(c2) == 1) {
            z zVar = z.a;
            String format = String.format("event: %s, sample hit", Arrays.copyOf(new Object[]{c2}, 1));
            l.b(format, "java.lang.String.format(format, *args)");
            com.bytedance.android.monitorV2.l.b.b("DataReporter", format);
            return true;
        }
        if (com.bytedance.android.monitorV2.util.b.b(c2) == 0) {
            z zVar2 = z.a;
            String format2 = String.format("event: %s, sample not hit", Arrays.copyOf(new Object[]{c2}, 1));
            l.b(format2, "java.lang.String.format(format, *args)");
            com.bytedance.android.monitorV2.l.b.b("DataReporter", format2);
            return false;
        }
        z zVar3 = z.a;
        String format3 = String.format("event: %s, sample not found, checking canSample level...", Arrays.copyOf(new Object[]{c2}, 1));
        l.b(format3, "java.lang.String.format(format, *args)");
        com.bytedance.android.monitorV2.l.b.b("DataReporter", format3);
        return c(cVar);
    }

    private final boolean c(com.bytedance.android.monitorV2.entity.c cVar) {
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
        com.bytedance.android.monitorV2.j.g hybridSettingManager = hybridMultiMonitor.getHybridSettingManager();
        l.b(hybridSettingManager, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
        com.bytedance.android.monitorV2.hybridSetting.entity.a b2 = hybridSettingManager.b();
        l.b(b2, "HybridMultiMonitor.getIn…ridSettingManager.bidInfo");
        a.C0027a a2 = b2.a(cVar.b());
        if (a2 != null) {
            return com.bytedance.android.monitorV2.util.b.b(a2, cVar.j());
        }
        return false;
    }
}
