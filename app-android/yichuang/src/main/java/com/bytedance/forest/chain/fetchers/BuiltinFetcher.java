package com.bytedance.forest.chain.fetchers;

import android.app.Application;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.CountDownLatch;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.j;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;
import kotlin.u;

/* compiled from: BuiltinFetcher.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J,\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/BuiltinFetcher;", "Lcom/bytedance/forest/chain/fetchers/ResourceFetcher;", "forest", "Lcom/bytedance/forest/Forest;", "(Lcom/bytedance/forest/Forest;)V", "cancel", "", "fetchAsync", "request", "Lcom/bytedance/forest/model/Request;", "response", "Lcom/bytedance/forest/model/Response;", "callback", "Lkotlin/Function1;", "fetchSync", "Companion", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BuiltinFetcher extends ResourceFetcher {
    private static final String BUILTIN_DIR = "offline";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static String[] dirList;

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void cancel() {
    }

    /* compiled from: BuiltinFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/forest/model/Response;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends m implements Function1<Response, ab> {
        final /* synthetic */ CountDownLatch a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CountDownLatch countDownLatch) {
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
    public BuiltinFetcher(Forest forest) {
        super(forest);
        l.d(forest, "forest");
    }

    /* compiled from: BuiltinFetcher.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/bytedance/forest/chain/fetchers/BuiltinFetcher$Companion;", "", "()V", "BUILTIN_DIR", "", "dirList", "", "[Ljava/lang/String;", "checkBuiltinChannelExists", "", HotsoonAd.AdType.TYPE_APP, "Landroid/app/Application;", "channelName", "checkBuiltinFileExists", "builtinPath", "getBuiltinPath", "geckoModel", "Lcom/bytedance/forest/model/GeckoModel;", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.forest.chain.fetchers.BuiltinFetcher$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public static final /* synthetic */ boolean a(Companion companion, Application application, String str) {
            return companion.a((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        }

        public static final /* synthetic */ boolean b(Companion companion, Application application, String str) {
            return companion.b((Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String a(GeckoModel geckoModel) {
            String b = geckoModel.b();
            if (n.b(b, "/", false, 2, (Object) null)) {
                return BuiltinFetcher.BUILTIN_DIR + b;
            }
            return "offline/" + b;
        }

        private final boolean a(Application application, String str) {
            Object f;
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (BuiltinFetcher.dirList == null) {
                synchronized (BuiltinFetcher.BUILTIN_DIR) {
                    if (BuiltinFetcher.dirList == null) {
                        try {
                            o.a aVar = o.a;
                            f = o.f(application2.getAssets().list(BuiltinFetcher.BUILTIN_DIR));
                        } catch (Throwable th) {
                            o.a aVar2 = o.a;
                            f = o.f(p.a(th));
                        }
                        String[] strArr = new String[0];
                        if (o.b(f)) {
                            f = strArr;
                        }
                        BuiltinFetcher.dirList = (String[]) f;
                    }
                    ab abVar = ab.a;
                }
            }
            String[] strArr2 = BuiltinFetcher.dirList;
            return strArr2 != null && j.a(strArr2, str);
        }

        private final boolean b(Application application, String str) {
            Object f;
            Application application2 = (Application) ZeusTransformUtils.wrapperContextForParams(application, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '/', 0, false, 6, (Object) null);
            if (b == -1) {
                return false;
            }
            if (str != null) {
                String substring = str.substring(0, b);
                l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int i = b + 1;
                if (str != null) {
                    String substring2 = str.substring(i);
                    l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                    try {
                        o.a aVar = o.a;
                        f = o.f(application2.getAssets().list(substring));
                    } catch (Throwable th) {
                        o.a aVar2 = o.a;
                        f = o.f(p.a(th));
                    }
                    if (o.b(f)) {
                        f = null;
                    }
                    String[] strArr = (String[]) f;
                    return strArr != null && j.a(strArr, substring2);
                }
                throw new u("null cannot be cast to non-null type java.lang.String");
            }
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchSync(Request request, Response response) {
        l.d(request, "request");
        l.d(response, "response");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        fetchAsync(request, response, (Function1) ZeusTransformUtils.preCheckCast(new b(countDownLatch), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        countDownLatch.await();
    }

    @Override // com.bytedance.forest.chain.fetchers.ResourceFetcher
    public void fetchAsync(Request request, Response response, Function1<? super Response, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(request, "request");
        l.d(response, "response");
        l.d(function12, "callback");
        Response.a(response, "builtin_start", null, 2, null);
        if (request.getB().a()) {
            response.getErrorInfo().e(1, "Could not get Channel Or Bundle");
            Response.a(response, "builtin_finish", null, 2, null);
            function12.invoke(response);
            return;
        }
        Companion companion = INSTANCE;
        String a = companion.a(request.getB());
        if (Companion.a(companion, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getForest().getD(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), request.getB().getChannel()) && Companion.b(companion, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getForest().getD(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a)) {
            response.c(true);
            response.b(a);
            response.b(ResourceFrom.BUILTIN);
            response.d(true);
        } else {
            response.getErrorInfo().e(3, "builtin resource not exists");
        }
        Response.a(response, "builtin_finish", null, 2, null);
        function12.invoke(response);
    }
}
