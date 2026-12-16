package com.bytedance.ies.tools.prefetch;

import com.bytedance.android.livesdkapi.util.url.URLEncodedUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.TypedParam;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.collections.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import kotlin.u;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ProcessManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 A2\u00020\u0001:\u0001AB'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0010H\u0002J2\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0014H\u0002J\u0011\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010 2\u0006\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001a\u0010&\u001a\u00020'2\u0010\u0010(\u001a\f\u0012\u0004\u0012\u00020'0)j\u0002`*H\u0016Jd\u0010+\u001a\u00020,2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\b\u0001\u0012\u000201\u0018\u00010.2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u0003030.H\u0002Jp\u00104\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002010.2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\b\u0001\u0012\u000201\u0018\u00010.2\u0016\u00105\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u0006\u0012\u0002\b\u0003030.H\u0002J\u0018\u00106\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0010H\u0002J\u0010\u00108\u001a\u00020'2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J^\u0010\u0018\u001a\u00020'2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010.2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\b\u0001\u0012\u000201\u0018\u00010.2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020'H\u0016J1\u0010<\u001a\u0004\u0018\u000101\"\u0012\b\u0000\u0010=*\u00020>*\b\u0012\u0004\u0012\u00020\r03*\u0002H=2\b\u0010?\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010@R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ProcessManager;", "Lcom/bytedance/ies/tools/prefetch/IProcessManager;", "localStorage", "Lcom/bytedance/ies/tools/prefetch/ILocalStorage;", "networkExecutor", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;", "workerExecutor", "Ljava/util/concurrent/Executor;", "cacheCapacity", "", "(Lcom/bytedance/ies/tools/prefetch/ILocalStorage;Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;Ljava/util/concurrent/Executor;I)V", "availableKeySet", "Ljava/util/LinkedHashSet;", "", "lruCache", "Lcom/bytedance/ies/tools/prefetch/TrimmableLruCache;", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "getLruCache", "()Lcom/bytedance/ies/tools/prefetch/TrimmableLruCache;", "checkExpires", "", "prefetchProcess", "fetchInternal", "logKey", "request", "Lcom/bytedance/ies/tools/prefetch/PrefetchRequest;", "expires", "", "fallback", "putCacheImmediately", "get", "getCacheByScheme", "", "scheme", "startTime", "monitor", "Lcom/bytedance/ies/tools/prefetch/IMonitor;", "getSkipCache", "init", "", "initCallback", "Lkotlin/Function0;", "Lcom/bytedance/ies/tools/prefetch/InitCallback;", "parsePostBodyToValues", "Lorg/json/JSONObject;", "pathParamMap", "Ljava/util/SortedMap;", "queryMap", "variableMap", "", "dataMap", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "parseQueryToValues", "paramMap", "putCache", "process", "removeCache", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/ies/tools/prefetch/RequestConfig;", "trim", "toSpecifiedType", "T", "Lcom/bytedance/ies/tools/prefetch/TypedParam$WithSpecifiedType;", "value", "(Lcom/bytedance/ies/tools/prefetch/TypedParam;Ljava/lang/String;)Ljava/lang/Object;", "Companion", "prefetch_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.ies.c.a.ab, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class ProcessManager implements IProcessManager {
    public static final a a = new a(null);
    private final TrimmableLruCache<String, PrefetchProcess> b;
    private final LinkedHashSet<String> c;
    private final ILocalStorage d;
    private final INetworkExecutor e;
    private final Executor f;

    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "", "v", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class d extends m implements Function2<String, PrefetchProcess, Boolean> {
        d() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (PrefetchProcess) ZeusTransformUtils.preCheckCast(obj2, PrefetchProcess.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }

        public final boolean a(String str, PrefetchProcess prefetchProcess) {
            l.d(str, "<anonymous parameter 0>");
            l.d(prefetchProcess, "v");
            return ProcessManager.this.a(prefetchProcess);
        }
    }

    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "k", "", "v", "Lcom/bytedance/ies/tools/prefetch/PrefetchProcess;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e extends m implements Function2<String, PrefetchProcess, ab> {
        e() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (PrefetchProcess) ZeusTransformUtils.preCheckCast(obj2, PrefetchProcess.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(String str, PrefetchProcess prefetchProcess) {
            l.d(str, "k");
            l.d(prefetchProcess, "v");
            ILocalStorage iLocalStorage = ProcessManager.this.d;
            if (iLocalStorage != null) {
                synchronized (ProcessManager.this) {
                    iLocalStorage.c(str);
                    ProcessManager.this.c.remove(str);
                    iLocalStorage.a("__prefetch_cache_key_array", (Collection<String>) ZeusTransformUtils.preCheckCast(ProcessManager.this.c, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    ab abVar = ab.a;
                }
            }
            LogUtil.a.a("PrefetchRequest " + prefetchProcess.getI().getE() + " expired(expires: " + prefetchProcess.getK() + "), removed from cache.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0018\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00012*\u0010\u0005\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u00070\u0006H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "", "<name for destructuring parameter 0>", "", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "invoke", "com/bytedance/ies/tools/prefetch/ProcessManager$parsePostBodyToValues$1$1"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends m implements Function1<Map.Entry<String, TypedParam<?>>, n<? extends String, ? extends Object>> {
        final /* synthetic */ ProcessManager a;
        final /* synthetic */ SortedMap b;
        final /* synthetic */ SortedMap c;
        final /* synthetic */ SortedMap d;
        final /* synthetic */ SortedMap e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(ProcessManager processManager, SortedMap sortedMap, SortedMap sortedMap2, SortedMap sortedMap3, SortedMap sortedMap4) {
            super(1);
            SortedMap sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap7 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap8 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap4, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = processManager;
            this.b = sortedMap5;
            this.c = sortedMap6;
            this.d = sortedMap7;
            this.e = sortedMap8;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Map.Entry) ZeusTransformUtils.preCheckCast(obj, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final n<String, Object> a(Map.Entry<String, TypedParam<?>> entry) {
            Object a;
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(entry2, "<name for destructuring parameter 0>");
            String str = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TypedParam typedParam = (TypedParam) ZeusTransformUtils.preCheckCast(entry2.getValue(), TypedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(typedParam, StaticParam.class)) {
                a = ((StaticParam) ZeusTransformUtils.preCheckCast(typedParam, StaticParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            } else if (ZeusTransformUtils.instanceOf(typedParam, VariableParam.class)) {
                SortedMap sortedMap = this.c;
                if (sortedMap != null) {
                    a = sortedMap.get(((VariableParam) ZeusTransformUtils.preCheckCast(typedParam, VariableParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                }
                a = null;
            } else if (ZeusTransformUtils.instanceOf(typedParam, PathParam.class)) {
                SortedMap sortedMap2 = this.d;
                if (sortedMap2 != null) {
                    a = this.a.a(typedParam, (String) ZeusTransformUtils.preCheckCast(sortedMap2.get(((PathParam) ZeusTransformUtils.preCheckCast(typedParam, PathParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                a = null;
            } else if (ZeusTransformUtils.instanceOf(typedParam, ParameterizedParam.class)) {
                SortedMap sortedMap3 = this.e;
                if (sortedMap3 != null) {
                    a = this.a.a(typedParam, (String) ZeusTransformUtils.preCheckCast(sortedMap3.get(((ParameterizedParam) ZeusTransformUtils.preCheckCast(typedParam, ParameterizedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                a = null;
            } else {
                if (!ZeusTransformUtils.instanceOf(typedParam, NestedParam.class)) {
                    throw new kotlin.l();
                }
                a = ProcessManager.a(this.a, this.d, this.e, this.c, (SortedMap) ZeusTransformUtils.preCheckCast(((NestedParam) ZeusTransformUtils.preCheckCast(typedParam, NestedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (a != null) {
                return new n<>(str, a);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0018\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00012*\u0010\u0005\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u00070\u0006H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "", "<name for destructuring parameter 0>", "", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "invoke", "com/bytedance/ies/tools/prefetch/ProcessManager$parseQueryToValues$1$1"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends m implements Function1<Map.Entry<String, TypedParam<?>>, n<? extends String, ? extends Object>> {
        final /* synthetic */ SortedMap a;
        final /* synthetic */ SortedMap b;
        final /* synthetic */ SortedMap c;
        final /* synthetic */ SortedMap d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(SortedMap sortedMap, SortedMap sortedMap2, SortedMap sortedMap3, SortedMap sortedMap4) {
            super(1);
            SortedMap sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap7 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SortedMap sortedMap8 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap4, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = sortedMap5;
            this.b = sortedMap6;
            this.c = sortedMap7;
            this.d = sortedMap8;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Map.Entry) ZeusTransformUtils.preCheckCast(obj, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final n<String, Object> a(Map.Entry<String, TypedParam<?>> entry) {
            SortedMap sortedMap;
            Object obj;
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(entry2, "<name for destructuring parameter 0>");
            String str = (String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            TypedParam typedParam = (TypedParam) ZeusTransformUtils.preCheckCast(entry2.getValue(), TypedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(typedParam, StaticParam.class)) {
                obj = ((StaticParam) ZeusTransformUtils.preCheckCast(typedParam, StaticParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            } else if (ZeusTransformUtils.instanceOf(typedParam, VariableParam.class)) {
                SortedMap sortedMap2 = this.b;
                if (sortedMap2 != null) {
                    obj = sortedMap2.get(((VariableParam) ZeusTransformUtils.preCheckCast(typedParam, VariableParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b());
                }
                obj = null;
            } else if (ZeusTransformUtils.instanceOf(typedParam, PathParam.class)) {
                SortedMap sortedMap3 = this.c;
                if (sortedMap3 != null) {
                    obj = (String) ZeusTransformUtils.preCheckCast(sortedMap3.get(((PathParam) ZeusTransformUtils.preCheckCast(typedParam, PathParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                obj = null;
            } else {
                if (ZeusTransformUtils.instanceOf(typedParam, ParameterizedParam.class) && (sortedMap = this.d) != null) {
                    obj = (String) ZeusTransformUtils.preCheckCast(sortedMap.get(((ParameterizedParam) ZeusTransformUtils.preCheckCast(typedParam, ParameterizedParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }
                obj = null;
            }
            if (obj != null) {
                return new n<>(str, obj);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0012\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00052\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\n¢\u0006\u0002\b\t"}, d2 = {"tryConvertWithLog", "", "T", "Lcom/bytedance/ies/tools/prefetch/TypedParam$WithSpecifiedType;", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "", "exp", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class i extends m implements Function2<String, Function1<? super String, ? extends Object>, Object> {
        public static final i a = new i();

        i() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function1) ZeusTransformUtils.preCheckCast(obj2, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final Object a(String str, Function1<? super String, ? extends Object> function1) {
            Object f;
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(str, "$this$tryConvertWithLog");
            l.d(function12, "exp");
            try {
                o.a aVar = o.a;
                f = o.f(function12.invoke(str));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.c(f) != null) {
                LogUtil.a(LogUtil.a, "Failed to parse param value [" + str + "], keeping as String.", null, 2, null);
            }
            return o.b(f) ? str : f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0012\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u0004*\u00020\u0001H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T", "Lcom/bytedance/ies/tools/prefetch/TypedParam$WithSpecifiedType;", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class j extends m implements Function1<String, String> {
        public static final j a = new j();

        j() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final String a(String str) {
            l.d(str, "$receiver");
            double parseDouble = Double.parseDouble(str);
            if (parseDouble - Math.floor(parseDouble) < 1.0E-10d) {
                return String.valueOf((long) parseDouble);
            }
            return String.valueOf(parseDouble);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0012\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "Lcom/bytedance/ies/tools/prefetch/TypedParam$WithSpecifiedType;", "Lcom/bytedance/ies/tools/prefetch/TypedParam;", "", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class k extends m implements Function1<String, Boolean> {
        public static final k a = new k();

        k() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }

        public final boolean a(String str) {
            l.d(str, "$receiver");
            return Boolean.parseBoolean(str);
        }
    }

    public ProcessManager(ILocalStorage iLocalStorage, INetworkExecutor iNetworkExecutor, Executor executor, int i2) {
        ILocalStorage iLocalStorage2 = (ILocalStorage) ZeusTransformUtils.wrapperContextForParams(iLocalStorage, ILocalStorage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        INetworkExecutor iNetworkExecutor2 = (INetworkExecutor) ZeusTransformUtils.wrapperContextForParams(iNetworkExecutor, INetworkExecutor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iNetworkExecutor2, "networkExecutor");
        l.d(executor2, "workerExecutor");
        this.d = iLocalStorage2;
        this.e = iNetworkExecutor2;
        this.f = executor2;
        this.b = new TrimmableLruCache<>(i2, (Function2) ZeusTransformUtils.preCheckCast(new d(), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Function2) ZeusTransformUtils.preCheckCast(new e(), Function2.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.c = new LinkedHashSet<>();
    }

    public static final /* synthetic */ JSONObject a(ProcessManager processManager, SortedMap sortedMap, SortedMap sortedMap2, SortedMap sortedMap3, SortedMap sortedMap4) {
        return processManager.b((SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap4, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final TrimmableLruCache<String, PrefetchProcess> b() {
        return this.b;
    }

    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c implements Runnable {
        final /* synthetic */ ProcessManager a;
        final /* synthetic */ Function0 b;

        c(ProcessManager processManager, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = processManager;
            this.b = function02;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ILocalStorage iLocalStorage = this.a.d;
            if (iLocalStorage != null) {
                Collection<String> b = iLocalStorage.b("__prefetch_cache_key_array");
                if (b == null) {
                    LogUtil.a.a("Nothing found in LocalStorage.");
                    iLocalStorage.a();
                    return;
                }
                synchronized (this.a) {
                    Iterator<String> it = b.iterator();
                    while (it.hasNext()) {
                        String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        String a = iLocalStorage.a(str);
                        if (a != null) {
                            try {
                                PrefetchProcess a2 = PrefetchProcess.a.a(new JSONObject(a));
                                if (this.a.a(a2)) {
                                    iLocalStorage.c(str);
                                } else {
                                    this.a.b().c(str, a2);
                                    this.a.c.add(str);
                                }
                            } catch (JSONException e) {
                                LogUtil.a.a("Failed to load cache at " + str, (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            }
                        }
                    }
                    ab abVar = ab.a;
                }
            }
            this.b.invoke();
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IProcessManager
    public void a(Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function02, "initCallback");
        this.f.execute((Runnable) ZeusTransformUtils.preCheckCast(new c(this, function02), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.ies.tools.prefetch.IProcessManager
    public void a(String str, SortedMap<String, String> sortedMap, SortedMap<String, String> sortedMap2, SortedMap<String, ? extends Object> sortedMap3, RequestConfig requestConfig) {
        PrefetchProcess prefetchProcess;
        SortedMap<String, String> sortedMap4 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, String> sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap<String, ? extends Object> sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(requestConfig, MetadataParser.ParserState.START_CONFIG);
        LogUtil.a.a("Start request: " + requestConfig);
        SortedMap<String, TypedParam<?>> e2 = requestConfig.e();
        SortedMap<String, Object> a2 = e2 != null ? a(sortedMap4, sortedMap5, sortedMap6, e2) : null;
        SortedMap<String, TypedParam<?>> f2 = requestConfig.f();
        PrefetchRequest prefetchRequest = new PrefetchRequest(requestConfig.getA(), requestConfig.getB(), requestConfig.d(), a2, f2 != null ? b(sortedMap4, sortedMap5, sortedMap6, f2) : null, requestConfig.getH(), requestConfig.i(), requestConfig.getJ());
        String f3 = prefetchRequest.getF();
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        if (f3 == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = f3.toLowerCase(locale);
        l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        a(str, prefetchRequest, requestConfig.getG(), false, (l.a(lowerCase, UGCMonitor.TYPE_POST) || (prefetchProcess = (PrefetchProcess) ZeusTransformUtils.preCheckCast(this.b.a((TrimmableLruCache<String, PrefetchProcess>) prefetchRequest.toString()), PrefetchProcess.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? true : a(prefetchProcess));
    }

    @Override // com.bytedance.ies.tools.prefetch.IProcessManager
    public void a() {
        this.b.a();
        synchronized (this) {
            ILocalStorage iLocalStorage = this.d;
            if (iLocalStorage != null) {
                iLocalStorage.a("__prefetch_cache_key_array", (Collection<String>) ZeusTransformUtils.preCheckCast(this.c, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                ab abVar = ab.a;
            }
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IProcessManager
    public PrefetchProcess a(PrefetchRequest prefetchRequest) {
        String a2;
        Object f2;
        l.d(prefetchRequest, "request");
        LogUtil.a.a("Start to get from cache for " + prefetchRequest + '.');
        String prefetchRequest2 = prefetchRequest.toString();
        PrefetchProcess prefetchProcess = (PrefetchProcess) ZeusTransformUtils.preCheckCast(this.b.a((TrimmableLruCache<String, PrefetchProcess>) prefetchRequest2), PrefetchProcess.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (prefetchProcess == null) {
            LogUtil.a.a("Not found in lruCache.");
            ILocalStorage iLocalStorage = this.d;
            if (iLocalStorage != null && (a2 = iLocalStorage.a(prefetchRequest2)) != null) {
                try {
                    o.a aVar = o.a;
                    f2 = o.f(PrefetchProcess.a.a(new JSONObject(a2)));
                } catch (Throwable th) {
                    o.a aVar2 = o.a;
                    f2 = o.f(p.a(th));
                }
                if (o.b(f2)) {
                    f2 = null;
                }
                PrefetchProcess prefetchProcess2 = (PrefetchProcess) ZeusTransformUtils.preCheckCast(f2, PrefetchProcess.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (prefetchProcess2 == null || a(prefetchProcess2)) {
                    LogUtil.a.a("Found in local storage but expired.");
                    c(prefetchRequest);
                } else {
                    LogUtil.a.a("Found in local storage.");
                    prefetchProcess2.a(PrefetchProcess.b.CACHED);
                    a(prefetchRequest, prefetchProcess2);
                    return prefetchProcess2;
                }
            }
        } else {
            if (!a(prefetchProcess)) {
                LogUtil.a.a("Found in lruCache.");
                if (prefetchProcess.getG() != null) {
                    prefetchProcess.a(PrefetchProcess.b.CACHED);
                }
                return prefetchProcess;
            }
            LogUtil.a.a("Found in lruCache but expired.");
            c(prefetchRequest);
        }
        LogUtil.a.a("Fallback to normal fetch.");
        return a((String) null, prefetchRequest, -1L, true, true);
    }

    @Override // com.bytedance.ies.tools.prefetch.IProcessManager
    public PrefetchProcess b(PrefetchRequest prefetchRequest) {
        l.d(prefetchRequest, "request");
        LogUtil.a.a("Skip Cache to normal fetch for " + prefetchRequest + '.');
        return a((String) null, prefetchRequest, -1L, true, true);
    }

    private final PrefetchProcess a(String str, PrefetchRequest prefetchRequest, long j2, boolean z, boolean z2) {
        String str2;
        long j3;
        PrefetchProcess.b bVar;
        String str3;
        String a2 = ak.a(prefetchRequest.getE(), (Map) ZeusTransformUtils.preCheckCast(prefetchRequest.e(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (str != null) {
            j3 = j2;
            str2 = str;
        } else {
            str2 = "";
            j3 = j2;
        }
        PrefetchProcess prefetchProcess = new PrefetchProcess(str2, prefetchRequest, j3);
        if (z2) {
            a(prefetchRequest, prefetchProcess);
        }
        b bVar2 = new b(a2, prefetchProcess, prefetchRequest);
        String f2 = prefetchRequest.getF();
        Locale locale = Locale.ROOT;
        l.b(locale, "Locale.ROOT");
        if (f2 == null) {
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        String lowerCase = f2.toLowerCase(locale);
        l.b(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        int hashCode = lowerCase.hashCode();
        if (hashCode == 102230) {
            if (lowerCase.equals("get")) {
                LogUtil.a.b("[request_key:" + str + "] get");
                INetworkExecutor iNetworkExecutor = this.e;
                SortedMap<String, String> d2 = prefetchRequest.d();
                iNetworkExecutor.a(a2, d2 != null ? (Map) ZeusTransformUtils.preCheckCast(d2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ak.a(), prefetchRequest.getJ(), prefetchRequest.h(), (INetworkExecutor.a) ZeusTransformUtils.preCheckCast(bVar2, INetworkExecutor.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LogUtil.b(LogUtil.a, "No network impl for method '" + prefetchRequest.getF() + '\'', null, 2, null);
        } else {
            if (hashCode == 3446944 && lowerCase.equals(UGCMonitor.TYPE_POST)) {
                LogUtil.a.b("[request_key:" + str + "] post");
                INetworkExecutor iNetworkExecutor2 = this.e;
                SortedMap<String, String> d3 = prefetchRequest.d();
                Map<String, String> a3 = d3 != null ? (Map) ZeusTransformUtils.preCheckCast(d3, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ak.a();
                SortedMap<String, String> d4 = prefetchRequest.d();
                if (d4 == null || (str3 = (String) ZeusTransformUtils.preCheckCast(d4.get(UrlUtils.CONTENT_TYPE), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                    str3 = URLEncodedUtils.CONTENT_TYPE;
                }
                String str4 = str3;
                JSONObject i2 = prefetchRequest.getI();
                if (i2 == null) {
                    i2 = new JSONObject();
                }
                iNetworkExecutor2.a(a2, a3, str4, i2, prefetchRequest.getJ(), prefetchRequest.h(), (INetworkExecutor.a) ZeusTransformUtils.preCheckCast(bVar2, INetworkExecutor.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            LogUtil.b(LogUtil.a, "No network impl for method '" + prefetchRequest.getF() + '\'', null, 2, null);
        }
        if (prefetchProcess.getK() == -1 || z) {
            bVar = PrefetchProcess.b.FALLBACK;
        } else {
            bVar = PrefetchProcess.b.PENDING;
        }
        prefetchProcess.a(bVar);
        return prefetchProcess;
    }

    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/ies/tools/prefetch/ProcessManager$fetchInternal$netCallback$1", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$Callback;", "onRequestFailed", "", "throwable", "", "onRequestSucceed", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements INetworkExecutor.a {
        final /* synthetic */ String b;
        final /* synthetic */ PrefetchProcess c;
        final /* synthetic */ PrefetchRequest d;

        b(String str, PrefetchProcess prefetchProcess, PrefetchRequest prefetchRequest) {
            this.b = str;
            this.c = prefetchProcess;
            this.d = prefetchRequest;
        }

        @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.a
        public void a(INetworkExecutor.b bVar) {
            l.d(bVar, "response");
            LogUtil.a.a("Received response, url: " + this.b);
            this.c.a(bVar);
            if (this.c.getK() > 0) {
                LogUtil.a.a("Putting to cache, key: " + this.d + ", expires: " + this.c.getK());
                ProcessManager.this.a(this.d, this.c);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.INetworkExecutor.a
        public void a(Throwable th) {
            l.d(th, "throwable");
            LogUtil.a.a("Request failed, url: " + this.b);
            this.c.a(th);
        }
    }

    private final SortedMap<String, Object> a(SortedMap<String, String> sortedMap, SortedMap<String, String> sortedMap2, SortedMap<String, ? extends Object> sortedMap3, SortedMap<String, TypedParam<?>> sortedMap4) {
        SortedMap sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap7 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap8 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap4, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TreeMap treeMap = new TreeMap();
        Set entrySet = sortedMap8.entrySet();
        l.b(entrySet, "paramMap.entries");
        Iterator a2 = kotlin.d.h.d(s.r((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), (Function1) ZeusTransformUtils.preCheckCast(new g(sortedMap8, sortedMap7, sortedMap5, sortedMap6), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        while (a2.hasNext()) {
            n nVar = (n) ZeusTransformUtils.preCheckCast(a2.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object d2 = nVar.d();
            Map map = (Map) ZeusTransformUtils.preCheckCast(treeMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.b(str, Api.KEY_ENCRYPT_RESP_KEY);
            map.put(str, d2);
            LogUtil.a.a("Append param: " + str + " = " + d2);
        }
        return (SortedMap) ZeusTransformUtils.preCheckCast(treeMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final JSONObject b(SortedMap<String, String> sortedMap, SortedMap<String, String> sortedMap2, SortedMap<String, ? extends Object> sortedMap3, SortedMap<String, TypedParam<?>> sortedMap4) {
        SortedMap sortedMap5 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap6 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap2, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap7 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap3, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        SortedMap sortedMap8 = (SortedMap) ZeusTransformUtils.wrapperContextForParams(sortedMap4, SortedMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        Set entrySet = sortedMap8.entrySet();
        l.b(entrySet, "dataMap.entries");
        Iterator a2 = kotlin.d.h.d(s.r((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), (Function1) ZeusTransformUtils.preCheckCast(new f(this, sortedMap8, sortedMap7, sortedMap5, sortedMap6), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        while (a2.hasNext()) {
            n nVar = (n) ZeusTransformUtils.preCheckCast(a2.next(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(nVar.c(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Object d2 = nVar.d();
            jSONObject.put(str, d2);
            LogUtil.a.a("Append param: " + str + " = " + d2);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Incorrect types in method signature: <T:Lcom/bytedance/ies/c/a/ai<Ljava/lang/String;>;:Lcom/bytedance/ies/c/a/ai$a;>(TT;Ljava/lang/String;)Ljava/lang/Object; */
    public final Object a(TypedParam typedParam, String str) {
        i iVar = i.a;
        if (str == null) {
            return null;
        }
        String a2 = ((TypedParam.a) ZeusTransformUtils.preCheckCast(typedParam, TypedParam.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA();
        int hashCode = a2.hashCode();
        return hashCode != -1034364087 ? (hashCode == 3029738 && a2.equals("bool")) ? iVar.a(str, (Function1) ZeusTransformUtils.preCheckCast(k.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : str : a2.equals("number") ? iVar.a(str, (Function1) ZeusTransformUtils.preCheckCast(j.a, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(PrefetchProcess prefetchProcess) {
        return (System.currentTimeMillis() - prefetchProcess.getJ()) - prefetchProcess.getK() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PrefetchRequest prefetchRequest, PrefetchProcess prefetchProcess) {
        if (prefetchProcess.getK() <= 0) {
            return;
        }
        String prefetchRequest2 = prefetchRequest.toString();
        this.b.c(prefetchRequest2, prefetchProcess);
        this.f.execute((Runnable) ZeusTransformUtils.preCheckCast(new h(prefetchProcess, prefetchRequest2), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class h implements Runnable {
        final /* synthetic */ PrefetchProcess b;
        final /* synthetic */ String c;

        h(PrefetchProcess prefetchProcess, String str) {
            this.b = prefetchProcess;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ILocalStorage iLocalStorage;
            if (this.b.getG() == null || (iLocalStorage = ProcessManager.this.d) == null) {
                return;
            }
            synchronized (ProcessManager.this) {
                if (ProcessManager.this.c.add(this.c)) {
                    iLocalStorage.a("__prefetch_cache_key_array", (Collection<String>) ZeusTransformUtils.preCheckCast(ProcessManager.this.c, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                ab abVar = ab.a;
            }
            String str = this.c;
            String jSONObject = this.b.c().toString();
            l.b(jSONObject, "process.toJSONObject().toString()");
            iLocalStorage.a(str, jSONObject);
        }
    }

    private final void c(PrefetchRequest prefetchRequest) {
        String prefetchRequest2 = prefetchRequest.toString();
        this.b.b(prefetchRequest2);
        ILocalStorage iLocalStorage = this.d;
        if (iLocalStorage != null) {
            synchronized (this) {
                if (this.c.remove(prefetchRequest2)) {
                    iLocalStorage.a("__prefetch_cache_key_array", (Collection<String>) ZeusTransformUtils.preCheckCast(this.c, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                ab abVar = ab.a;
            }
            iLocalStorage.c(prefetchRequest2);
        }
    }

    /* compiled from: ProcessManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/ies/tools/prefetch/ProcessManager$Companion;", "", "()V", "KEY_ARRAY", "", "prefetch_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.ies.c.a.ab$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
