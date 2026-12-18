package com.bytedance.ttnet;

import android.content.Context;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.bytedance.frameworks.baselib.network.http.IHttpClient;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetInitMetrics;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.SsCronetHttpClient;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.ttnet.utils.TtnetUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.MalformedURLException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c {
    private static volatile InterfaceC0106c a = null;
    static final d b;
    static final b c;
    static boolean d = false;
    static volatile boolean e = false;
    static String f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class b extends d {
        private b() {
            super();
        }

        @Override // com.bytedance.ttnet.c.d
        public IHttpClient a() {
            return e.a(SsCronetHttpClient.inst((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
        }
    }

    /* renamed from: com.bytedance.ttnet.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface InterfaceC0106c {
        boolean isChromiumOpen();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class d {
        private d() {
        }

        public IHttpClient a() {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(TTNetInit.getTTNetDepend().getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            SsOkHttp3Client inst = SsOkHttp3Client.inst(context);
            if (ProcessUtils.isMainProcessByProcessFlag(context)) {
                inst.setOk3TncBridge(com.bytedance.ttnet.f.c_.d());
            }
            return inst;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class e implements IHttpClient {
        private static volatile e c;
        private SsCronetHttpClient a;
        private volatile int b;

        private e(SsCronetHttpClient ssCronetHttpClient) {
            this.a = ssCronetHttpClient;
        }

        public static e a(SsCronetHttpClient ssCronetHttpClient) {
            if (c == null) {
                synchronized (e.class) {
                    if (c == null) {
                        c = new e(ssCronetHttpClient);
                    }
                }
            }
            return c;
        }

        private void a(Throwable th) {
            if (ZeusTransformUtils.instanceOf(th, MalformedURLException.class)) {
                return;
            }
            if ((th.getMessage() == null || !th.getMessage().contains("MalformedURLException")) && TTNetInitMetrics.inst().isPreOrForceInitCronet()) {
                int i = this.b + 1;
                this.b = i;
                if (i > 5) {
                    c.d = true;
                    c.f = TtnetUtil.outputThrowableStackTrace(th);
                    if (c.f.length() > 2048) {
                        c.f = c.f.substring(0, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
                    }
                }
            }
        }

        @Override // com.bytedance.retrofit2.client.Client
        public SsCall newSsCall(Request request) throws IOException {
            try {
                return this.a.newSsCall(request);
            } catch (Throwable th) {
                a(th);
                TTNetInit.notifyColdStartFinish();
                return c.b.a().newSsCall(request);
            }
        }
    }

    static {
        b = new d();
        c = new b();
    }

    public static IHttpClient a(String str) {
        return a() ? c.a() : b.a();
    }

    public static void a(InterfaceC0106c interfaceC0106c) {
        a = (InterfaceC0106c) ZeusTransformUtils.wrapperContextForParams(interfaceC0106c, InterfaceC0106c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(boolean z) {
        e = z;
    }

    public static boolean a() {
        if (a == null) {
            SsOkHttp3Client.setFallbackReason(9);
            return false;
        }
        if (!a.isChromiumOpen()) {
            return false;
        }
        if (!TTNetInit.getTTNetDepend().isCronetPluginInstalled()) {
            SsOkHttp3Client.setFallbackReason(6);
            return false;
        }
        if (!d || e) {
            return true;
        }
        SsOkHttp3Client.setFallbackReason(7);
        SsOkHttp3Client.setFallbackMessage(f);
        return false;
    }
}
