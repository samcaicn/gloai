package com.bytedance.forest.chain.fetchers;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.FileMetaInfo;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.ResourceMetaData;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.UriParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: GeckoFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J,\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J*\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002JF\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0014H\u0002J>\u0010 \u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00060\u0014H\u0002¨\u0006\""}, d2 = {"Lcom/bytedance/forest/chain/fetchers/GeckoFetcher;", "Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "forest", "Lcom/bytedance/forest/Forest;", "(Lcom/bytedance/forest/Forest;)V", "cancel", "", "checkUpdate", Api.KEY_CHANNEL, "", "request", "Lcom/bytedance/forest/model/Request;", "lazyUpdate", "", "updateListener", "Lcom/bytedance/forest/chain/fetchers/OnUpdateListener;", "fetchAsync", "response", "Lcom/bytedance/forest/model/Response;", "callback", "Lkotlin/Function1;", "fetchSync", "geckoLoadOfflineFile", "Ljava/io/File;", "relativePath", "innerLoadFromGeckoFile", "Lcom/bytedance/forest/model/ResourceMetaData;", AppConstants.BUNDLE_URI, "Landroid/net/Uri;", "loadGeckoFile", "bundle", "isCache", "pullGeckoPackSync", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class GeckoFetcher extends ResourceFetcher {
    public static final String TAG = "GeckoFetcher";

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    /* compiled from: GeckoFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class c extends m implements Function1<Response, ab> {
        final /* synthetic */ CountDownLatch a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CountDownLatch countDownLatch) {
            super(1);
            this.a = countDownLatch;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Response) ZeusTransformUtils.preCheckCast(obj, Response.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return ab.a;
        }

        public final void a(Response response) {
            l.d(response, "it");
            this.a.countDown();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeckoFetcher(Forest forest) {
        super(forest);
        l.d(forest, "forest");
    }

    public static final /* synthetic */ void access$loadGeckoFile(GeckoFetcher geckoFetcher, Request request, Response response, String str, String str2, boolean z, Function1 function1) {
        geckoFetcher.loadGeckoFile(request, response, str, str2, z, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        l.d(request, "request");
        l.d(response, "response");
        LogUtils.a.a(TAG, "start to fetchSync from gecko");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        fetchAsync(request, response, (Function1) ZeusTransformUtils.preCheckCast(new c(countDownLatch), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        countDownLatch.await(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(response, "response");
        l.d(function12, "callback");
        Response.a(response, "gecko_total_start", null, 2, null);
        LogUtils.a.a(TAG, "start to fetchAsync from gecko");
        String channel = request.getB().getChannel();
        String bundle = request.getB().getBundle();
        if (!(((CharSequence) ZeusTransformUtils.preCheckCast(channel, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0)) {
            if (!(((CharSequence) ZeusTransformUtils.preCheckCast(bundle, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0)) {
                String accessKey = request.getB().getAccessKey();
                if (((CharSequence) ZeusTransformUtils.preCheckCast(accessKey, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
                    LogUtils.a.b(TAG, "config accessKey not found, using default");
                }
                GeckoConfig a = getForest().getE().a(accessKey);
                String d2 = a.getD();
                LogUtils.a.a(TAG, "accessKey=" + d2 + ", channel=" + channel + ", bundle=" + bundle);
                boolean c2 = getForest().getC().c(a.getE(), a.getD(), channel);
                boolean d3 = request.getD();
                LogUtils.a.a(TAG, "offline resource exist:" + c2 + ", waitGeckoUpdate:" + d3);
                if (c2 || !d3) {
                    loadGeckoFile(request, response, channel, bundle, true, function12);
                    checkUpdate(channel, request, c2, (OnUpdateListener) ZeusTransformUtils.preCheckCast(new b(d3, bundle), OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    return;
                } else {
                    pullGeckoPackSync(request, response, channel, bundle, function12);
                    return;
                }
            }
        }
        response.getErrorInfo().b(3, "channel is empty for gecko");
        function12.invoke(response);
    }

    /* compiled from: GeckoFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\u001a\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/forest/chain/fetchers/GeckoFetcher$fetchAsync$2", "Lcom/bytedance/forest/chain/fetchers/OnUpdateListener;", "onUpdateFailed", "", Api.KEY_CHANNEL, "", "throwable", "", "onUpdateSuccess", "path", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements OnUpdateListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;

        b(boolean z, String str) {
            this.a = z;
            this.b = str;
        }

        @Override // com.bytedance.forest.chain.fetchers.OnUpdateListener
        public void a(String str, String str2) {
            l.d(str, Api.KEY_CHANNEL);
            LogUtils.a.a(GeckoFetcher.TAG, "onUpdateSuccess with waitGeckoUpdate=" + this.a + " , channel=" + str + ",bundle=" + this.b);
        }

        @Override // com.bytedance.forest.chain.fetchers.OnUpdateListener
        public void a(String str, Throwable th) {
            l.d(str, Api.KEY_CHANNEL);
            LogUtils.a.a(GeckoFetcher.TAG, "download failed with waitGeckoUpdate=" + this.a + " ,channel = " + str + ",bundle = " + this.b, th);
        }
    }

    private final void pullGeckoPackSync(Request request, Response response, String str, String str2, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Response.a(response, "gecko_update_start", null, 2, null);
        boolean e = request.getE();
        if (e) {
            response.getErrorInfo().b(7, "gecko only local");
            function12.invoke(response);
        }
        request.f(true);
        checkUpdate(str, request, false, (OnUpdateListener) ZeusTransformUtils.preCheckCast(new d(this, response, request, str2, e, function12), OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: GeckoFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"com/bytedance/forest/chain/fetchers/GeckoFetcher$pullGeckoPackSync$1", "Lcom/bytedance/forest/chain/fetchers/OnUpdateListener;", "called", "", "getCalled", "()Z", "setCalled", "(Z)V", "onUpdateFailed", "", Api.KEY_CHANNEL, "", "throwable", "", "onUpdateSuccess", "path", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements OnUpdateListener {
        final /* synthetic */ GeckoFetcher a;
        final /* synthetic */ Response b;
        final /* synthetic */ Request c;
        final /* synthetic */ String d;
        final /* synthetic */ boolean e;
        final /* synthetic */ Function1 f;
        private boolean g;

        d(GeckoFetcher geckoFetcher, Response response, Request request, String str, boolean z, Function1 function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = geckoFetcher;
            this.b = response;
            this.c = request;
            this.d = str;
            this.e = z;
            this.f = function12;
        }

        @Override // com.bytedance.forest.chain.fetchers.OnUpdateListener
        public void a(String str, String str2) {
            l.d(str, Api.KEY_CHANNEL);
            if (this.g) {
                return;
            }
            this.g = true;
            Response.a(this.b, "gecko_update_finish", null, 2, null);
            LogUtils.a.a(GeckoFetcher.TAG, "download success with waitGeckoUpdate=" + this.c.getD() + " , channel=" + str + ",bundle=" + this.d);
            if (this.e) {
                LogUtils.a.a(GeckoFetcher.TAG, "success, skip callbacks when onlyLocal is true");
            } else {
                GeckoFetcher.access$loadGeckoFile(this.a, this.c, this.b, str, this.d, false, this.f);
            }
        }

        @Override // com.bytedance.forest.chain.fetchers.OnUpdateListener
        public void a(String str, Throwable th) {
            l.d(str, Api.KEY_CHANNEL);
            if (this.g) {
                return;
            }
            this.g = true;
            LogUtils logUtils = LogUtils.a;
            StringBuilder sb = new StringBuilder();
            sb.append("download failed with waitGeckoUpdate=");
            sb.append(this.c.getD());
            sb.append(" ,channel = ");
            sb.append(str);
            sb.append(",bundle = ");
            sb.append(this.d);
            sb.append(',');
            sb.append(th != null ? th.getMessage() : null);
            LogUtils.a(logUtils, GeckoFetcher.TAG, sb.toString(), null, 4, null);
            ErrorInfo errorInfo = this.b.getErrorInfo();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CheckUpdate Failed:");
            sb2.append(th != null ? th.getMessage() : null);
            errorInfo.b(5, sb2.toString());
            if (this.e) {
                LogUtils.a.a(GeckoFetcher.TAG, "failed, skip callbacks when onlyLocal is true");
            } else {
                GeckoFetcher.access$loadGeckoFile(this.a, this.c, this.b, str, this.d, false, this.f);
            }
        }
    }

    static /* synthetic */ void checkUpdate$default(GeckoFetcher geckoFetcher, String str, Request request, boolean z, OnUpdateListener onUpdateListener, int i, Object obj) {
        OnUpdateListener onUpdateListener2 = (OnUpdateListener) ZeusTransformUtils.wrapperContextForParams(onUpdateListener, OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 4) != 0) {
            z = false;
        }
        geckoFetcher.checkUpdate(str, request, z, onUpdateListener2);
    }

    private final void checkUpdate(String str, Request request, boolean z, OnUpdateListener onUpdateListener) {
        OnUpdateListener onUpdateListener2 = (OnUpdateListener) ZeusTransformUtils.wrapperContextForParams(onUpdateListener, OnUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            onUpdateListener2.a("", (Throwable) ZeusTransformUtils.preCheckCast(new Exception("update failed because channel is null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } else {
            getForest().getC().a(request, str, z, onUpdateListener2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: FileNotFoundException -> 0x00f1, TryCatch #0 {FileNotFoundException -> 0x00f1, blocks: (B:3:0x0007, B:6:0x0011, B:8:0x001a, B:10:0x0022, B:12:0x0028, B:17:0x0038, B:19:0x0040, B:22:0x0047, B:24:0x0062, B:28:0x004d, B:30:0x0055, B:33:0x005c, B:34:0x00b7, B:35:0x00d3, B:36:0x00d4, B:37:0x00f0), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.forest.model.ResourceMetaData innerLoadFromGeckoFile(android.net.Uri r9, com.bytedance.forest.model.Request r10, java.lang.String r11, com.bytedance.forest.model.Response r12) {
        /*
            r8 = this;
            java.lang.String r0 = "gecko_start"
            r1 = 0
            r2 = 2
            com.bytedance.forest.model.Response.a(r12, r0, r1, r2, r1)
            java.lang.String r0 = r9.getScheme()     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r3 = " not found"
            java.lang.String r4 = "com.byted.broadcast.lite"
            if (r0 == 0) goto Ld4
            int r5 = r0.hashCode()     // Catch: java.io.FileNotFoundException -> Lf1
            r6 = 1303296464(0x4daeb9d0, float:3.66426624E8)
            if (r5 != r6) goto Ld4
            java.lang.String r5 = "local_file"
            boolean r0 = r0.equals(r5)     // Catch: java.io.FileNotFoundException -> Lf1
            if (r0 == 0) goto Ld4
            java.lang.String r0 = r9.getAuthority()     // Catch: java.io.FileNotFoundException -> Lf1
            if (r0 == 0) goto Lb7
            int r5 = r0.hashCode()     // Catch: java.io.FileNotFoundException -> Lf1
            r6 = -554435892(0xffffffffdef3facc, float:-8.7902942E18)
            java.lang.String r7 = ""
            if (r5 == r6) goto L4d
            r6 = 1728122231(0x67010d77, float:6.0943366E23)
            if (r5 != r6) goto Lb7
            java.lang.String r5 = "absolute"
            boolean r0 = r0.equals(r5)     // Catch: java.io.FileNotFoundException -> Lf1
            if (r0 == 0) goto Lb7
            java.lang.String r9 = r9.getPath()     // Catch: java.io.FileNotFoundException -> Lf1
            if (r9 == 0) goto L47
            r7 = r9
        L47:
            java.io.File r9 = new java.io.File     // Catch: java.io.FileNotFoundException -> Lf1
            r9.<init>(r7)     // Catch: java.io.FileNotFoundException -> Lf1
            goto L60
        L4d:
            java.lang.String r5 = "relative"
            boolean r0 = r0.equals(r5)     // Catch: java.io.FileNotFoundException -> Lf1
            if (r0 == 0) goto Lb7
            java.lang.String r9 = r9.getPath()     // Catch: java.io.FileNotFoundException -> Lf1
            if (r9 == 0) goto L5c
            r7 = r9
        L5c:
            java.io.File r9 = r8.geckoLoadOfflineFile(r7, r10)     // Catch: java.io.FileNotFoundException -> Lf1
        L60:
            if (r9 == 0) goto Lb6
            com.bytedance.forest.b.p r0 = new com.bytedance.forest.b.p     // Catch: java.io.FileNotFoundException -> Lf1
            r0.<init>()     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r3 = "gecko_finish"
            com.bytedance.forest.model.Response.a(r12, r3, r1, r2, r1)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.d.b r12 = com.bytedance.forest.utils.LogUtils.a     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r3 = "GeckoFetcher"
            java.lang.String r5 = "load from gecko success"
            r12.a(r3, r5)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.f r12 = new com.bytedance.forest.b.f     // Catch: java.io.FileNotFoundException -> Lf1
            r12.<init>(r9, r1, r2, r1)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.o r9 = com.bytedance.forest.model.ResourceFrom.GECKO     // Catch: java.io.FileNotFoundException -> Lf1
            r12.a(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.j r9 = r10.getB()     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r9 = r9.getAccessKey()     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.a r10 = r8.getForest()     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.g r10 = r10.getE()     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.i r10 = r10.a(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.a r2 = r8.getForest()     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.chain.fetchers.a r2 = r2.getC()     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r10 = r10.getE()     // Catch: java.io.FileNotFoundException -> Lf1
            long r9 = r2.a(r10, r9, r11)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Long r9 = java.lang.Long.valueOf(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            r12.a(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Class<com.bytedance.forest.b.a> r9 = com.bytedance.forest.model.BasicMetaInfo.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r12, r9, r4)     // Catch: java.io.FileNotFoundException -> Lf1
            com.bytedance.forest.b.a r9 = (com.bytedance.forest.model.BasicMetaInfo) r9     // Catch: java.io.FileNotFoundException -> Lf1
            r0.a(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            r1 = r0
        Lb6:
            return r1
        Lb7:
            java.io.FileNotFoundException r10 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Lf1
            r11.<init>()     // Catch: java.io.FileNotFoundException -> Lf1
            r11.append(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            r11.append(r3)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r9 = r11.toString()     // Catch: java.io.FileNotFoundException -> Lf1
            r10.<init>(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Class<java.lang.Throwable> r9 = java.lang.Throwable.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r9, r4)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Throwable r9 = (java.lang.Throwable) r9     // Catch: java.io.FileNotFoundException -> Lf1
            throw r9     // Catch: java.io.FileNotFoundException -> Lf1
        Ld4:
            java.io.FileNotFoundException r10 = new java.io.FileNotFoundException     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.io.FileNotFoundException -> Lf1
            r11.<init>()     // Catch: java.io.FileNotFoundException -> Lf1
            r11.append(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            r11.append(r3)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.String r9 = r11.toString()     // Catch: java.io.FileNotFoundException -> Lf1
            r10.<init>(r9)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Class<java.lang.Throwable> r9 = java.lang.Throwable.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r9, r4)     // Catch: java.io.FileNotFoundException -> Lf1
            java.lang.Throwable r9 = (java.lang.Throwable) r9     // Catch: java.io.FileNotFoundException -> Lf1
            throw r9     // Catch: java.io.FileNotFoundException -> Lf1
        Lf1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.chain.fetchers.GeckoFetcher.innerLoadFromGeckoFile(android.net.Uri, com.bytedance.forest.b.l, java.lang.String, com.bytedance.forest.b.q):com.bytedance.forest.b.p");
    }

    private final void loadGeckoFile(Request request, Response response, String str, String str2, boolean z, Function1<? super Response, ab> function1) {
        FileInputStream fileInputStream;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ResourceMetaData innerLoadFromGeckoFile = innerLoadFromGeckoFile(UriParser.a(UriParser.a, UriParser.a.b(str, str2), null, 2, null), request, str, response);
        FileMetaInfo a = innerLoadFromGeckoFile != null ? innerLoadFromGeckoFile.a() : null;
        if (a != null && a.getB().exists()) {
            try {
                o.a aVar = o.a;
                fileInputStream = new FileInputStream(a.getB());
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                o.f(p.a(th));
            }
            if (fileInputStream.available() == 0) {
                response.getErrorInfo().b(8, "file available size =0");
                function12.invoke(response);
                fileInputStream.close();
                return;
            }
            fileInputStream.close();
            o.f(ab.a);
            Response.a(response, "gecko_total_finish", null, 2, null);
            response.c(true);
            response.b(a.getB().getAbsolutePath());
            response.b(ResourceFrom.GECKO);
            Long a2 = a.getA();
            response.a(a2 != null ? a2.longValue() : 0L);
            response.d(z);
            function12.invoke(response);
            return;
        }
        if (((CharSequence) ZeusTransformUtils.preCheckCast(request.getB().getAccessKey(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(response.getErrorInfo().getF(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
                response.getErrorInfo().b(2, "gecko accessKey invalid");
                function12.invoke(response);
            }
        }
        response.getErrorInfo().b(6, "gecko File Not Found");
        function12.invoke(response);
    }

    private final File geckoLoadOfflineFile(String str, Request request) {
        String accessKey = request.getB().getAccessKey();
        String b2 = getForest().getC().b(getForest().getE().a(accessKey).getE(), accessKey, str);
        LogUtils.a.a(TAG, "using gecko info [accessKey=" + accessKey + ",filePath=" + b2 + ']');
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(b2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return null;
        }
        return new File(b2);
    }
}
