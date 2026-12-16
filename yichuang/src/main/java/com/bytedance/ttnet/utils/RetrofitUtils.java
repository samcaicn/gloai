package com.bytedance.ttnet.utils;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.RequestHandler;
import com.bytedance.frameworks.baselib.network.http.parser.CacheControlParser;
import com.bytedance.frameworks.baselib.network.http.parser.MimeType;
import com.bytedance.frameworks.baselib.network.http.retrofit.RequestVertifyInterceptor;
import com.bytedance.frameworks.baselib.network.http.retrofit.SsHttpExecutor;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class RetrofitUtils {
    public static final int CONNECT_TIMEOUT = 15000;
    public static final String CONTENT_TYPE_JSON = "application/json; charset=utf-8";
    public static final String HNAME_CACHE_CONTROL = "Cache-Control";
    public static final String HNAME_ETAG = "ETag";
    public static final String HNAME_IF_MODIFIED_SINCE = "If-Modified-Since";
    public static final String HNAME_IF_NONE_MATCH = "If-None-Match";
    public static final String HNAME_LAST_MODIFIED = "Last-Modified";
    public static final int IO_TIMEOUT = 15000;
    public static final String PNAME_REMOTE_ADDRESS = "x-net-info.remoteaddr";
    private static final String TAG = "RetrofitUtils";
    private static volatile CopyOnWriteArrayList<Interceptor> sInterceptors = new CopyOnWriteArrayList<>();
    private static LRUCache<String, Retrofit> sOKRetrofitCache;
    private static LRUCache<String, Retrofit> sRetrofitCache;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a implements RequestHandler {
        final /* synthetic */ String a;
        final /* synthetic */ Call b;

        a(String str, Call call) {
            Call call2 = (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = str;
            this.b = call2;
        }

        @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
        public void abort() {
            try {
                Call call = this.b;
                if (call != null) {
                    call.cancel();
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.bytedance.frameworks.baselib.network.http.RequestHandler
        public URI getURI() {
            try {
                return URIUtils.safeCreateUri(this.a);
            } catch (RuntimeException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b implements Client.Provider {
        b() {
        }

        @Override // com.bytedance.retrofit2.client.Client.Provider
        public Client get() {
            return new SsRetrofitClient();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class c implements Client.Provider {
        c() {
        }

        @Override // com.bytedance.retrofit2.client.Client.Provider
        public Client get() {
            return new SsRetrofitClient();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d implements Client.Provider {
        d() {
        }

        @Override // com.bytedance.retrofit2.client.Client.Provider
        public Client get() {
            return new SsRetrofitClient();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class e implements Client.Provider {
        e() {
        }

        @Override // com.bytedance.retrofit2.client.Client.Provider
        public Client get() {
            return new SsRetrofitClient();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static abstract class f implements Interceptor {
        protected Interceptor a;

        public f(Interceptor interceptor) {
            this.a = (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum g {
        NONE(0),
        GZIP(1),
        DEFLATER(2);

        g(int i) {
        }

        public static g valueOf(String str) {
            return (g) ZeusTransformUtils.preCheckCast(Enum.valueOf(g.class, str), g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class h extends f {
        public h(Interceptor interceptor) {
            super((Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public SsResponse intercept(Interceptor.Chain chain) throws Exception {
            Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            long currentTimeMillis = System.currentTimeMillis();
            String name = this.a.getClass().getName();
            String substring = name.substring(name.lastIndexOf(46) + 1, name.length());
            chain2.metrics().interceptorNameAndTime.put(substring + "Time", Long.valueOf(currentTimeMillis));
            return this.a.intercept(chain2);
        }
    }

    static {
        Retrofit.setCommonInterceptor(sInterceptors);
        sRetrofitCache = new LRUCache<>(10);
        sOKRetrofitCache = new LRUCache<>(10);
    }

    public static void addCacheValidationHeaders(List<Header> list, String str, String str2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null) {
            return;
        }
        if (!StringUtils.isEmpty(str)) {
            list2.add(new Header(HNAME_IF_NONE_MATCH, str));
        }
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        list2.add(new Header(HNAME_IF_MODIFIED_SINCE, str2));
    }

    public static synchronized void addInterceptor(Interceptor interceptor) {
        synchronized (RetrofitUtils.class) {
            Interceptor interceptor2 = (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (interceptor2 == null) {
                return;
            }
            h hVar = new h(interceptor2);
            if (!sInterceptors.contains(hVar)) {
                sInterceptors.add(hVar);
            }
            TtnetUtil.safeAddInterceptorInRetrofitCache(sRetrofitCache, hVar);
            TtnetUtil.safeAddInterceptorInRetrofitCache(sOKRetrofitCache, hVar);
        }
    }

    @Deprecated
    public static synchronized Retrofit createOkRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2) {
        Retrofit createRetrofit;
        synchronized (RetrofitUtils.class) {
            createRetrofit = createRetrofit(str, (List<Interceptor>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), factory, factory2, new d());
        }
        return createRetrofit;
    }

    public static synchronized <S> S createOkService(String str, Class<S> cls) {
        S s;
        synchronized (RetrofitUtils.class) {
            s = (S) createService(getOkRetrofit(str), cls);
        }
        return s;
    }

    public static synchronized Retrofit createRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2, Client.Provider provider) {
        ArrayList arrayList;
        Retrofit createRetrofit;
        synchronized (RetrofitUtils.class) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Client.Provider provider2 = (Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ArrayList arrayList2 = null;
            if (factory != null) {
                arrayList = new ArrayList();
                arrayList.add(factory);
            } else {
                arrayList = null;
            }
            if (factory2 != null) {
                arrayList2 = new ArrayList();
                arrayList2.add(factory2);
            }
            createRetrofit = createRetrofit((List<Interceptor>) list2, arrayList, arrayList2, provider2, str);
        }
        return createRetrofit;
    }

    public static synchronized Retrofit createRetrofit(List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3, Client.Provider provider, String str) {
        boolean z;
        Retrofit build;
        synchronized (RetrofitUtils.class) {
            List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Client.Provider provider2 = (Client.Provider) ZeusTransformUtils.wrapperContextForParams(provider, Client.Provider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (provider2 == null) {
                provider2 = new e();
            }
            Retrofit.Builder httpExecutor = new Retrofit.Builder().setEndpoint(str).client(provider2).httpExecutor(new SsHttpExecutor());
            if (list5 == null) {
                list5 = new ArrayList();
            }
            if (list5.isEmpty()) {
                list5.add(GsonConverterFactory.create());
            }
            Iterator it = list5.iterator();
            while (it.hasNext()) {
                httpExecutor.addConverterFactory((Converter.Factory) ZeusTransformUtils.preCheckCast(it.next(), Converter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            if (list6 != null && !list6.isEmpty()) {
                Iterator it2 = list6.iterator();
                while (it2.hasNext()) {
                    httpExecutor.addCallAdapterFactory((CallAdapter.Factory) ZeusTransformUtils.preCheckCast(it2.next(), CallAdapter.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            }
            LinkedList linkedList = new LinkedList();
            if (list4 == null || list4.size() <= 0) {
                z = false;
            } else {
                Iterator it3 = list4.iterator();
                z = false;
                while (it3.hasNext()) {
                    Interceptor interceptor = (Interceptor) ZeusTransformUtils.preCheckCast(it3.next(), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (ZeusTransformUtils.instanceOf(interceptor, com.bytedance.ttnet.retrofit.b.class)) {
                        if (!z) {
                            linkedList.add(interceptor);
                            z = true;
                            linkedList.add(interceptor);
                        }
                    } else if (!ZeusTransformUtils.instanceOf(interceptor, RequestVertifyInterceptor.class)) {
                        linkedList.add(interceptor);
                    }
                }
            }
            if (!z) {
                linkedList.add(0, new com.bytedance.ttnet.retrofit.b());
            }
            if (sInterceptors != null && sInterceptors.size() > 0) {
                linkedList.addAll(sInterceptors);
            }
            linkedList.add(new RequestVertifyInterceptor());
            Iterator it4 = linkedList.iterator();
            while (it4.hasNext()) {
                httpExecutor.addInterceptor((Interceptor) ZeusTransformUtils.preCheckCast(it4.next(), Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            build = httpExecutor.build();
        }
        return build;
    }

    public static synchronized <S> S createService(Retrofit retrofit, Class<S> cls) {
        synchronized (RetrofitUtils.class) {
            if (retrofit == null) {
                return null;
            }
            return (S) retrofit.create(cls);
        }
    }

    public static synchronized Retrofit createSsRetrofit(String str, List<Interceptor> list, Converter.Factory factory) {
        Retrofit createSsRetrofit;
        synchronized (RetrofitUtils.class) {
            createSsRetrofit = createSsRetrofit(str, (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), factory, null);
        }
        return createSsRetrofit;
    }

    public static synchronized Retrofit createSsRetrofit(String str, List<Interceptor> list, Converter.Factory factory, CallAdapter.Factory factory2) {
        Retrofit createRetrofit;
        synchronized (RetrofitUtils.class) {
            createRetrofit = createRetrofit(str, (List<Interceptor>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), factory, factory2, new b());
        }
        return createRetrofit;
    }

    public static synchronized <S> S createSsService(String str, Class<S> cls) {
        S s;
        synchronized (RetrofitUtils.class) {
            s = (S) createService(getSsRetrofit(str), cls);
        }
        return s;
    }

    public static synchronized Retrofit createTTNetRetrofit(String str, List<Interceptor> list, List<Converter.Factory> list2, List<CallAdapter.Factory> list3) {
        Retrofit createRetrofit;
        synchronized (RetrofitUtils.class) {
            createRetrofit = createRetrofit((List<Interceptor>) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List<Converter.Factory>) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List<CallAdapter.Factory>) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new c(), str);
        }
        return createRetrofit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x023d: MOVE (r14 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY]), block:B:192:0x023b */
    /* JADX WARN: Not initialized variable reg: 25, insn: 0x023f: MOVE (r11 I:??[long, double]) = (r25 I:??[long, double]), block:B:192:0x023b */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02f6 A[Catch: all -> 0x02b9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x02b9, blocks: (B:150:0x01b2, B:152:0x01b8, B:154:0x01c0, B:155:0x01cb, B:157:0x01d1, B:158:0x01d9, B:87:0x02b3, B:91:0x02c3, B:93:0x02c9, B:95:0x02d1, B:97:0x02e5, B:101:0x02f6, B:187:0x0216, B:188:0x021d, B:189:0x021e, B:190:0x0239), top: B:60:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x030f A[Catch: all -> 0x0342, TryCatch #12 {all -> 0x0342, blocks: (B:104:0x0306, B:106:0x030f, B:108:0x0317, B:109:0x0319, B:111:0x031f, B:113:0x0323, B:114:0x032a, B:115:0x0330, B:116:0x0341), top: B:103:0x0306 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0367 A[Catch: all -> 0x037f, TryCatch #9 {all -> 0x037f, blocks: (B:28:0x035f, B:30:0x0367, B:33:0x037e, B:32:0x0370), top: B:27:0x035f }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0370 A[Catch: all -> 0x037f, TryCatch #9 {all -> 0x037f, blocks: (B:28:0x035f, B:30:0x0367, B:33:0x037e, B:32:0x0370), top: B:27:0x035f }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b3 A[Catch: all -> 0x02b9, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x02b9, blocks: (B:150:0x01b2, B:152:0x01b8, B:154:0x01c0, B:155:0x01cb, B:157:0x01d1, B:158:0x01d9, B:87:0x02b3, B:91:0x02c3, B:93:0x02c9, B:95:0x02d1, B:97:0x02e5, B:101:0x02f6, B:187:0x0216, B:188:0x021d, B:189:0x021e, B:190:0x0239), top: B:60:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c3 A[Catch: all -> 0x02b9, TRY_ENTER, TryCatch #6 {all -> 0x02b9, blocks: (B:150:0x01b2, B:152:0x01b8, B:154:0x01c0, B:155:0x01cb, B:157:0x01d1, B:158:0x01d9, B:87:0x02b3, B:91:0x02c3, B:93:0x02c9, B:95:0x02d1, B:97:0x02e5, B:101:0x02f6, B:187:0x0216, B:188:0x021d, B:189:0x021e, B:190:0x0239), top: B:60:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c9 A[Catch: all -> 0x02b9, TryCatch #6 {all -> 0x02b9, blocks: (B:150:0x01b2, B:152:0x01b8, B:154:0x01c0, B:155:0x01cb, B:157:0x01d1, B:158:0x01d9, B:87:0x02b3, B:91:0x02c3, B:93:0x02c9, B:95:0x02d1, B:97:0x02e5, B:101:0x02f6, B:187:0x0216, B:188:0x021d, B:189:0x021e, B:190:0x0239), top: B:60:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e5 A[Catch: all -> 0x02b9, TRY_LEAVE, TryCatch #6 {all -> 0x02b9, blocks: (B:150:0x01b2, B:152:0x01b8, B:154:0x01c0, B:155:0x01cb, B:157:0x01d1, B:158:0x01d9, B:87:0x02b3, B:91:0x02c3, B:93:0x02c9, B:95:0x02d1, B:97:0x02e5, B:101:0x02f6, B:187:0x0216, B:188:0x021d, B:189:0x021e, B:190:0x0239), top: B:60:0x00d4 }] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.bytedance.retrofit2.Call, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v13 */
    /* JADX WARN: Type inference failed for: r23v14 */
    /* JADX WARN: Type inference failed for: r23v15 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean downloadFile(int r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher<java.lang.String> r33, java.lang.String r34, com.bytedance.frameworks.baselib.network.http.util.TaskInfo r35, java.util.List<com.bytedance.retrofit2.client.Header> r36, java.lang.String[] r37, int[] r38) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ttnet.utils.RetrofitUtils.downloadFile(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher, java.lang.String, com.bytedance.frameworks.baselib.network.http.util.TaskInfo, java.util.List, java.lang.String[], int[]):boolean");
    }

    public static long extractMaxAge(List<Header> list) {
        Header firstHeader;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || (firstHeader = getFirstHeader(list2, HNAME_CACHE_CONTROL)) == null) {
            return -1L;
        }
        try {
            String value = new CacheControlParser(firstHeader.getValue()).getValue(CacheControlParser.Directive.MAXAGE);
            if (value != null) {
                return Long.parseLong(value);
            }
            return -1L;
        } catch (Exception e2) {
            Logger.w(TAG, "extract max-age exception: " + e2);
            return -1L;
        }
    }

    public static String getEtag(List<Header> list) {
        Header firstHeader;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || (firstHeader = getFirstHeader(list2, HNAME_ETAG)) == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    public static Header getFirstHeader(List<Header> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 != null && !StringUtils.isEmpty(str)) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str.equalsIgnoreCase(header.getName())) {
                    return header;
                }
            }
        }
        return null;
    }

    public static String getHeaderValueIgnoreCase(List<Header> list, String str) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty() || TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str.equalsIgnoreCase(header.getName())) {
                return header.getValue();
            }
        }
        return "";
    }

    public static String getHostAddress(Exception exc) {
        if (exc == null) {
            return "";
        }
        try {
            String[] split = exc.getMessage().split("\\|");
            if (split != null && split.length >= 2) {
                if (Logger.debug()) {
                    Logger.d(TAG, "getHostAddress remoteIp = " + split[0]);
                }
                return split[0];
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    public static String getLastModified(List<Header> list) {
        Header firstHeader;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || (firstHeader = getFirstHeader(list2, HNAME_LAST_MODIFIED)) == null) {
            return null;
        }
        return firstHeader.getValue();
    }

    @Deprecated
    public static synchronized Retrofit getOkRetrofit(String str) {
        synchronized (RetrofitUtils.class) {
            if (StringUtils.isEmpty(str)) {
                return null;
            }
            Retrofit retrofit = (Retrofit) ZeusTransformUtils.preCheckCast(sOKRetrofitCache.get(str), Retrofit.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (retrofit != null) {
                return retrofit;
            }
            Retrofit createOkRetrofit = createOkRetrofit(str, null, null, null);
            sOKRetrofitCache.put(str, createOkRetrofit);
            return createOkRetrofit;
        }
    }

    private static void getOutIp(BaseHttpRequestInfo baseHttpRequestInfo, String[] strArr, List<Header> list, RequestContext requestContext, Exception exc) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String str = null;
        if (list2 != null) {
            try {
                if (list2.size() > 0) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if ("x-net-info.remoteaddr".equalsIgnoreCase(header.getName())) {
                            str = header.getValue();
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        if (StringUtils.isEmpty(str) && requestContext != null) {
            str = requestContext.remoteIp;
        }
        if (StringUtils.isEmpty(str)) {
            str = getHostAddress(exc);
        }
        if (StringUtils.isEmpty(str)) {
            return;
        }
        if (strArr != null && strArr.length > 0) {
            strArr[0] = str;
        }
        if (baseHttpRequestInfo != null) {
            baseHttpRequestInfo.remoteIp = str;
            if (baseHttpRequestInfo.reqContext != 0) {
                baseHttpRequestInfo.reqContext.remoteIp = str;
            }
        }
    }

    public static synchronized Retrofit getSsRetrofit(String str) {
        synchronized (RetrofitUtils.class) {
            if (StringUtils.isEmpty(str)) {
                return null;
            }
            Retrofit retrofit = (Retrofit) ZeusTransformUtils.preCheckCast(sRetrofitCache.get(str), Retrofit.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (retrofit != null) {
                return retrofit;
            }
            Retrofit createSsRetrofit = createSsRetrofit(str, null, null, null);
            sRetrofitCache.put(str, createSsRetrofit);
            return createSsRetrofit;
        }
    }

    public static Pair<String, String> parseContentType(String str) {
        String str2;
        String str3 = null;
        if (str == null) {
            return null;
        }
        try {
            MimeType mimeType = new MimeType(str);
            str2 = mimeType.getBaseType();
            try {
                str3 = mimeType.getParameter("charset");
            } catch (Throwable th) {
                th = th;
                th.printStackTrace();
                return new Pair<>(str2, str3);
            }
        } catch (Throwable th2) {
            th = th2;
            str2 = null;
        }
        return new Pair<>(str2, str3);
    }

    public static synchronized void removeInterceptor(Interceptor interceptor) {
        synchronized (RetrofitUtils.class) {
            Interceptor interceptor2 = (Interceptor) ZeusTransformUtils.wrapperContextForParams(interceptor, Interceptor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (interceptor2 == null) {
                return;
            }
            sInterceptors.remove(interceptor2);
            TtnetUtil.safeRemoveInterceptorInRetrofitCache(sRetrofitCache, interceptor2);
            TtnetUtil.safeRemoveInterceptorInRetrofitCache(sOKRetrofitCache, interceptor2);
        }
    }

    public static void setTimeout(URLConnection uRLConnection) {
        if (uRLConnection != null) {
            uRLConnection.setConnectTimeout(15000);
            uRLConnection.setReadTimeout(15000);
        }
    }

    public static Pair<byte[], String> tryCompressData(byte[] bArr, g gVar) throws IOException {
        String str;
        byte[] bArr2 = null;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        if (g.GZIP == gVar && length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                bArr2 = byteArrayOutputStream.toByteArray();
                str = "gzip";
            } catch (Throwable th) {
                try {
                    Logger.w(TAG, "compress with gzip exception: " + th);
                    return null;
                } finally {
                    gZIPOutputStream.close();
                }
            }
        } else if (g.DEFLATER != gVar || length <= 128) {
            str = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr3 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream2.write(bArr3, 0, deflater.deflate(bArr3));
            }
            deflater.end();
            bArr2 = byteArrayOutputStream2.toByteArray();
            str = "deflate";
        }
        return new Pair<>(bArr2, str);
    }
}
