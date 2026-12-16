package com.bytedance.android.live.saas.middleware.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Pair;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.util.IDownloadPublisher;
import com.bytedance.frameworks.baselib.network.http.util.TaskInfo;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.retrofit2.mime.TypedString;
import com.bytedance.ttnet.INetworkApi;
import com.bytedance.ttnet.http.IRequestHolder;
import com.bytedance.ttnet.http.RequestContext;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.receiver.PluginBroadcastReceiver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: CompatNetworkUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0006H\u0007J\u008f\u0001\u0010\u001b\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010!\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00062\u0010\u0010$\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010\u00062\b\u0010'\u001a\u0004\u0018\u00010(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*2\u0010\u0010,\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0007¢\u0006\u0002\u00100J\b\u00101\u001a\u000202H\u0002J\u001a\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006J\"\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u00105\u001a\u00020 J<\u00103\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u00105\u001a\u00020 2\u0018\u00106\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u000107J6\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0018\u00109\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u000107H\u0007JW\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0018\u00109\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001072\u0010\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010-2\b\u0010<\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0002\u0010>J{\u00108\u001a\u0004\u0018\u00010\u00062\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0018\u00109\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001072\u0018\u0010?\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001072\b\u0010@\u001a\u0004\u0018\u00010\u00062\u0010\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010-2\b\u0010<\u001a\u0004\u0018\u00010=H\u0007¢\u0006\u0002\u0010AJ_\u0010B\u001a\b\u0012\u0002\b\u0003\u0018\u00010C2\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0016\u0010D\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010F0E2\u0010\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010-2\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0007¢\u0006\u0002\u0010GJ\n\u0010H\u001a\u0004\u0018\u00010\nH\u0007J\b\u0010I\u001a\u00020 H\u0007J\b\u0010J\u001a\u00020 H\u0007J\b\u0010K\u001a\u00020 H\u0007J\b\u0010L\u001a\u00020 H\u0007Js\u0010M\u001a\b\u0012\u0002\b\u0003\u0018\u00010C2\u0006\u00104\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\b\u0010N\u001a\u0004\u0018\u00010\u00062\b\u0010O\u001a\u0004\u0018\u00010\u00062\u0018\u0010P\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001072\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*2\u0010\u0010:\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010;\u0018\u00010-¢\u0006\u0002\u0010QR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/bytedance/android/live/saas/middleware/utils/CompatNetworkUtils;", "", "()V", "CHECK_NET_INTERVAL", "", "TAG", "", "getTAG", "()Ljava/lang/String;", "sCurrNetworkType", "Lcom/bytedance/common/utility/NetworkUtils$NetworkType;", "getSCurrNetworkType", "()Lcom/bytedance/common/utility/NetworkUtils$NetworkType;", "setSCurrNetworkType", "(Lcom/bytedance/common/utility/NetworkUtils$NetworkType;)V", "sLastCheckTime", "getSLastCheckTime", "()J", "setSLastCheckTime", "(J)V", "sNetworkChangeListeners", "Lcom/bytedance/common/utility/collection/WeakContainer;", "Lcom/bytedance/android/live/saas/middleware/utils/NetChangeListener;", "getSNetworkChangeListeners", "()Lcom/bytedance/common/utility/collection/WeakContainer;", "sNetworkStateReceiver", "Landroid/content/BroadcastReceiver;", "downloadFile", "", "maxBytes", "", IHostAction.BUNDLE_URL, "", "dir", "alt_dir", "name", "publisher", "Lcom/bytedance/frameworks/baselib/network/http/util/IDownloadPublisher;", "key", "task", "Lcom/bytedance/frameworks/baselib/network/http/util/TaskInfo;", "extra_headers", "", "Lcom/bytedance/retrofit2/client/Header;", "outip", "", "outsize", "", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/frameworks/baselib/network/http/util/IDownloadPublisher;Ljava/lang/String;Lcom/bytedance/frameworks/baselib/network/http/util/TaskInfo;Ljava/util/List;[Ljava/lang/String;[I)Z", "ensureNetworkReceiver", "", "executeGet", "maxLength", "addCommonParams", "requestHeaders", "", "executePost", "postMap", "requestHolder", "Lcom/bytedance/ttnet/http/IRequestHolder;", "ctx", "Lcom/bytedance/ttnet/http/RequestContext;", "(ILjava/lang/String;Ljava/util/Map;[Lcom/bytedance/ttnet/http/IRequestHolder;Lcom/bytedance/ttnet/http/RequestContext;)Ljava/lang/String;", "headers", "contentType", "(ILjava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;[Lcom/bytedance/ttnet/http/IRequestHolder;Lcom/bytedance/ttnet/http/RequestContext;)Ljava/lang/String;", "executePostOfSsRes", "Lcom/bytedance/retrofit2/SsResponse;", "partMap", "", "Lcom/bytedance/retrofit2/mime/TypedOutput;", "(ILjava/lang/String;Ljava/util/Map;[Lcom/bytedance/ttnet/http/IRequestHolder;Ljava/util/List;)Lcom/bytedance/retrofit2/SsResponse;", "getCurrentNetworkType", "is2G", "isMobileCurrentNetwork", "isNetworkOn", "isWifiOn", "postFileOfSsRes", "paramName", "filePath", "postParamsMap", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;[Lcom/bytedance/ttnet/http/IRequestHolder;)Lcom/bytedance/retrofit2/SsResponse;", "middleware_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CompatNetworkUtils {
    private static long sLastCheckTime;
    private static PluginBroadcastReceiver sNetworkStateReceiver;
    public static final CompatNetworkUtils INSTANCE = new CompatNetworkUtils();
    private static final String TAG = TAG;
    private static final String TAG = TAG;
    private static NetworkUtils.NetworkType sCurrNetworkType = NetworkUtils.NetworkType.MOBILE;
    private static final WeakContainer<NetChangeListener> sNetworkChangeListeners = new WeakContainer<>();
    private static long CHECK_NET_INTERVAL = 120000;

    private CompatNetworkUtils() {
    }

    public final String getTAG() {
        return TAG;
    }

    public final NetworkUtils.NetworkType getSCurrNetworkType() {
        return sCurrNetworkType;
    }

    public final void setSCurrNetworkType(NetworkUtils.NetworkType networkType) {
        l.d(networkType, "<set-?>");
        sCurrNetworkType = networkType;
    }

    public final long getSLastCheckTime() {
        return sLastCheckTime;
    }

    public final void setSLastCheckTime(long j) {
        sLastCheckTime = j;
    }

    public final WeakContainer<NetChangeListener> getSNetworkChangeListeners() {
        return sNetworkChangeListeners;
    }

    private final void ensureNetworkReceiver() {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(BDLiveSdk.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            if (sNetworkStateReceiver != null) {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - sLastCheckTime > CHECK_NET_INTERVAL) {
                    NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context);
                    l.b(networkType, "NetworkUtils.getNetworkType(context)");
                    sCurrNetworkType = networkType;
                    sLastCheckTime = currentTimeMillis;
                    return;
                }
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            sNetworkStateReceiver = (PluginBroadcastReceiver) ZeusTransformUtils.preCheckCast(new PluginBroadcastReceiver() { // from class: com.bytedance.android.live.saas.middleware.utils.CompatNetworkUtils$ensureNetworkReceiver$1
                public void onReceive(Context context2, Intent intent) {
                    Context context3 = (Context) ZeusTransformUtils.wrapperContextForParams(context2, Context.class, "com.byted.broadcast.lite");
                    l.d(context3, "context");
                    l.d(intent, "intent");
                    if (l.a("android.net.conn.CONNECTIVITY_CHANGE", intent.getAction())) {
                        CompatNetworkUtils compatNetworkUtils = CompatNetworkUtils.INSTANCE;
                        NetworkUtils.NetworkType networkType2 = NetworkUtils.getNetworkType(context3);
                        l.b(networkType2, "NetworkUtils.getNetworkType(context)");
                        compatNetworkUtils.setSCurrNetworkType(networkType2);
                        CompatNetworkUtils.INSTANCE.setSLastCheckTime(System.currentTimeMillis());
                        if (Logger.debug()) {
                            Logger.d(CompatNetworkUtils.INSTANCE.getTAG(), "VirtualNetworkUtilsCompat.onReceive: mCurrNetworkType = " + CompatNetworkUtils.INSTANCE.getSCurrNetworkType());
                        }
                        synchronized (CompatNetworkUtils.INSTANCE.getSNetworkChangeListeners()) {
                            Iterator it = CompatNetworkUtils.INSTANCE.getSNetworkChangeListeners().iterator();
                            while (it.hasNext()) {
                                ((NetChangeListener) ZeusTransformUtils.preCheckCast(it.next(), NetChangeListener.class, "com.byted.broadcast.lite")).onReceive(CompatNetworkUtils.INSTANCE.getSCurrNetworkType());
                            }
                            ab abVar = ab.a;
                        }
                    }
                }
            }, PluginBroadcastReceiver.class, "com.byted.broadcast.lite");
            try {
                ZeusTransformUtils.registerReceiver((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), sNetworkStateReceiver, intentFilter, "com.byted.broadcast.lite");
            } catch (Throwable unused) {
                CHECK_NET_INTERVAL = 15000L;
            }
            NetworkUtils.NetworkType networkType2 = NetworkUtils.getNetworkType(context);
            l.b(networkType2, "NetworkUtils.getNetworkType(context)");
            sCurrNetworkType = networkType2;
            sLastCheckTime = System.currentTimeMillis();
        }
    }

    @JvmStatic
    public static final boolean isWifiOn() {
        INSTANCE.ensureNetworkReceiver();
        return NetworkUtils.NetworkType.WIFI == sCurrNetworkType;
    }

    @JvmStatic
    public static final boolean isNetworkOn() {
        INSTANCE.ensureNetworkReceiver();
        return NetworkUtils.NetworkType.NONE != sCurrNetworkType;
    }

    @JvmStatic
    public static final boolean is2G() {
        INSTANCE.ensureNetworkReceiver();
        return sCurrNetworkType == NetworkUtils.NetworkType.MOBILE || sCurrNetworkType == NetworkUtils.NetworkType.MOBILE_2G;
    }

    @JvmStatic
    public static final boolean isMobileCurrentNetwork() {
        INSTANCE.ensureNetworkReceiver();
        return (sCurrNetworkType == NetworkUtils.NetworkType.WIFI || sCurrNetworkType == NetworkUtils.NetworkType.NONE) ? false : true;
    }

    @JvmStatic
    public static final NetworkUtils.NetworkType getCurrentNetworkType() {
        INSTANCE.ensureNetworkReceiver();
        return sCurrNetworkType;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ba, code lost:
    
        if (r2 == null) goto L26;
     */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x013c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]), block:B:53:0x013c */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[Catch: all -> 0x013b, TRY_ENTER, TryCatch #4 {all -> 0x013b, blocks: (B:26:0x0082, B:30:0x008d, B:31:0x00d3, B:32:0x00f6, B:36:0x00bf, B:37:0x00d2, B:42:0x0112, B:43:0x0132, B:44:0x013a), top: B:10:0x0064 }] */
    @kotlin.Deprecated(message = "")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] downloadFile(int r16, final java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.saas.middleware.utils.CompatNetworkUtils.downloadFile(int, java.lang.String):byte[]");
    }

    @Deprecated(message = "")
    public final boolean downloadFile(int maxBytes, String url, String dir, String alt_dir, String name, IDownloadPublisher<String> publisher, String key, TaskInfo task, List<Header> extra_headers, String[] outip, int[] outsize) {
        IDownloadPublisher iDownloadPublisher = (IDownloadPublisher) ZeusTransformUtils.wrapperContextForParams(publisher, IDownloadPublisher.class, "com.byted.broadcast.lite");
        List list = (List) ZeusTransformUtils.wrapperContextForParams(extra_headers, List.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                list2.add(new Header(header.getName(), header.getValue()));
            }
        }
        return RetrofitUtils.downloadFile(maxBytes, url, dir, alt_dir, name, iDownloadPublisher, key, task, list2, outip, outsize);
    }

    public final String executeGet(int maxLength, String url) {
        return executeGet(maxLength, url, true);
    }

    public final String executeGet(int maxLength, String url, boolean addCommonParams) {
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Pair parseUrl = UrlUtils.parseUrl(url, map);
        String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        INetworkApi iNetworkApi = (INetworkApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createSsService(str, INetworkApi.class), INetworkApi.class, "com.byted.broadcast.lite");
        return iNetworkApi != null ? (String) ZeusTransformUtils.preCheckCast(iNetworkApi.doGet(addCommonParams, maxLength, str2, map, (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite"), (Object) null).execute().body(), String.class, "com.byted.broadcast.lite") : str3;
    }

    public final String executeGet(int maxLength, String url, boolean addCommonParams, Map<String, String> requestHeaders) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(requestHeaders, Map.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Pair parseUrl = UrlUtils.parseUrl(url, map2);
        String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        INetworkApi iNetworkApi = (INetworkApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createSsService(str, INetworkApi.class), INetworkApi.class, "com.byted.broadcast.lite");
        List list = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
        if (map != null && !map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                list.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }
        return iNetworkApi != null ? (String) ZeusTransformUtils.preCheckCast(iNetworkApi.doGet(addCommonParams, maxLength, str2, map2, list, (Object) null).execute().body(), String.class, "com.byted.broadcast.lite") : str3;
    }

    @Deprecated(message = "")
    public final String executePost(int maxLength, String url, Map<String, String> postMap) {
        return executePost(maxLength, url, (Map) ZeusTransformUtils.wrapperContextForParams(postMap, Map.class, "com.byted.broadcast.lite"), null, null);
    }

    @Deprecated(message = "")
    public final String executePost(int maxLength, String url, Map<String, String> postMap, IRequestHolder[] requestHolder, RequestContext ctx) {
        return executePost(maxLength, url, (Map) ZeusTransformUtils.wrapperContextForParams(postMap, Map.class, "com.byted.broadcast.lite"), null, null, requestHolder, ctx);
    }

    @Deprecated(message = "")
    public final String executePost(int maxLength, String url, Map<String, String> postMap, Map<String, String> headers, String contentType, IRequestHolder[] requestHolder, RequestContext ctx) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(postMap, Map.class, "com.byted.broadcast.lite");
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Pair parseUrl = UrlUtils.parseUrl(url, map3);
        String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
        String str3 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        INetworkApi iNetworkApi = (INetworkApi) ZeusTransformUtils.preCheckCast(RetrofitUtils.createSsService(str, INetworkApi.class), INetworkApi.class, "com.byted.broadcast.lite");
        if (map == null) {
            map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        }
        Map map4 = map;
        NetworkParams.putCommonParams(map4, true);
        List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (contentType != null && contentType.length() > 0) {
            list.add(new Header("Content-Type", contentType));
        }
        if (map2 != null && !map2.isEmpty()) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry != null) {
                    list.add(new Header((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                }
            }
        }
        if (iNetworkApi == null) {
            return str3;
        }
        final Call doPost = iNetworkApi.doPost(maxLength, str2, map3, map4, list, ctx);
        if (requestHolder != null && requestHolder.length > 0) {
            requestHolder[0] = (IRequestHolder) ZeusTransformUtils.preCheckCast(new IRequestHolder(doPost) { // from class: com.bytedance.android.live.saas.middleware.utils.CompatNetworkUtils$executePost$1
                final /* synthetic */ Call $call;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$call = (Call) ZeusTransformUtils.wrapperContextForParams(doPost, Call.class, "com.byted.broadcast.lite");
                }

                public final void abort() {
                    this.$call.cancel();
                }
            }, IRequestHolder.class, "com.byted.broadcast.lite");
        }
        return (String) ZeusTransformUtils.preCheckCast(doPost.execute().body(), String.class, "com.byted.broadcast.lite");
    }

    @Deprecated(message = "")
    public final SsResponse<?> executePostOfSsRes(int maxLength, String url, Map<String, TypedOutput> partMap, IRequestHolder[] requestHolder, List<Header> headers) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(partMap, Map.class, "com.byted.broadcast.lite");
        List list = (List) ZeusTransformUtils.wrapperContextForParams(headers, List.class, "com.byted.broadcast.lite");
        l.d(map, "partMap");
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        Map map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Pair parseUrl = UrlUtils.parseUrl(url, map2);
        String str = (String) ZeusTransformUtils.preCheckCast(parseUrl.first, String.class, "com.byted.broadcast.lite");
        String str2 = (String) ZeusTransformUtils.preCheckCast(parseUrl.second, String.class, "com.byted.broadcast.lite");
        SsResponse<?> ssResponse = (SsResponse) ZeusTransformUtils.preCheckCast((Object) null, SsResponse.class, "com.byted.broadcast.lite");
        Object createSsService = RetrofitUtils.createSsService(str, INetworkApi.class);
        l.b(createSsService, "RetrofitUtils.createSsSe… INetworkApi::class.java)");
        INetworkApi iNetworkApi = (INetworkApi) ZeusTransformUtils.preCheckCast(createSsService, INetworkApi.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.preCheckCast(new LinkedList(), List.class, "com.byted.broadcast.lite");
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                list2.add(new Header(header.getName(), header.getValue()));
            }
        }
        Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        NetworkParams.putCommonParams(map3, true);
        if (!map3.isEmpty()) {
            Iterator it2 = map3.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry != null) {
                    map.put(entry.getKey(), new TypedString((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
                }
            }
        }
        if (iNetworkApi == null) {
            return ssResponse;
        }
        final Call postMultiPart = iNetworkApi.postMultiPart(maxLength, str2, map2, map, list2);
        if (requestHolder != null && requestHolder.length > 0) {
            requestHolder[0] = (IRequestHolder) ZeusTransformUtils.preCheckCast(new IRequestHolder(postMultiPart) { // from class: com.bytedance.android.live.saas.middleware.utils.CompatNetworkUtils$executePostOfSsRes$1
                final /* synthetic */ Call $call;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.$call = (Call) ZeusTransformUtils.wrapperContextForParams(postMultiPart, Call.class, "com.byted.broadcast.lite");
                }

                public final void abort() {
                    this.$call.cancel();
                }
            }, IRequestHolder.class, "com.byted.broadcast.lite");
        }
        return postMultiPart.execute();
    }

    public final SsResponse<?> postFileOfSsRes(int maxLength, String url, String paramName, String filePath, Map<String, String> postParamsMap, List<Header> headers, IRequestHolder[] requestHolder) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(postParamsMap, Map.class, "com.byted.broadcast.lite");
        List<Header> list = (List) ZeusTransformUtils.wrapperContextForParams(headers, List.class, "com.byted.broadcast.lite");
        if (StringUtils.isEmpty(url)) {
            return null;
        }
        Map<String, TypedOutput> map2 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        if (map != null && !map.isEmpty()) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                map2.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), new TypedString((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
            }
        }
        map2.put(paramName, new TypedFile((String) null, new File(filePath)));
        return executePostOfSsRes(maxLength, url, map2, requestHolder, list);
    }
}
