package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.HttpStatus;
import com.facebook.imagepipeline.producers.af;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* compiled from: HttpUrlConnectionNetworkFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t extends c<s> {
    private int a;
    private final ExecutorService b;

    private static boolean a(int i) {
        return i >= 200 && i < 300;
    }

    private static boolean b(int i) {
        if (i == 307 || i == 308) {
            return true;
        }
        switch (i) {
            case 300:
            case HttpStatus.SC_MOVED_PERMANENTLY /* 301 */:
            case HttpStatus.SC_MOVED_TEMPORARILY /* 302 */:
            case HttpStatus.SC_SEE_OTHER /* 303 */:
                return true;
            default:
                return false;
        }
    }

    public t() {
        this(PThreadExecutorsUtils.newFixedThreadPool(3, new DefaultThreadFactory("HttpUrlConnectionNetworkFetcher")));
    }

    public t(int i) {
        this(PThreadExecutorsUtils.newFixedThreadPool(3, new DefaultThreadFactory("HttpUrlConnectionNetworkFetcher")));
        this.a = i;
    }

    t(ExecutorService executorService) {
        this.b = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.producers.af
    public s b(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        return new s((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.producers.af
    public void a(s sVar, af.a aVar) {
        af.a aVar2 = (af.a) ZeusTransformUtils.wrapperContextForParams(aVar, af.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        sVar.getContext().a(new e(this, this.b.submit(new Runnable(this, sVar, aVar2) { // from class: com.facebook.imagepipeline.producers.t.1
            final /* synthetic */ s a;
            final /* synthetic */ af.a b;
            final /* synthetic */ t c;

            {
                af.a aVar3 = (af.a) ZeusTransformUtils.wrapperContextForParams(aVar2, af.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = this;
                this.b = aVar3;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.c.b(this.a, this.b);
            }
        }), aVar2) { // from class: com.facebook.imagepipeline.producers.t.2
            final /* synthetic */ Future a;
            final /* synthetic */ af.a b;
            final /* synthetic */ t c;

            {
                Future future = (Future) ZeusTransformUtils.wrapperContextForParams(r4, Future.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                af.a aVar3 = (af.a) ZeusTransformUtils.wrapperContextForParams(aVar2, af.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.c = this;
                this.a = future;
                this.b = aVar3;
            }

            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                if (this.a.cancel(false)) {
                    this.b.a();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.facebook.imagepipeline.producers.s] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void b(com.facebook.imagepipeline.producers.s r3, com.facebook.imagepipeline.producers.af.a r4) {
        /*
            r2 = this;
            java.lang.Class<com.facebook.imagepipeline.producers.af$a> r0 = com.facebook.imagepipeline.producers.af.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.facebook.imagepipeline.producers.af$a r4 = (com.facebook.imagepipeline.producers.af.a) r4
            r0 = 0
            android.net.Uri r3 = r3.d()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            r1 = 5
            java.net.HttpURLConnection r3 = r2.a(r3, r1)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L2e
            if (r3 == 0) goto L21
            java.io.InputStream r0 = r3.getInputStream()     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L40
            r1 = -1
            r4.a(r0, r1)     // Catch: java.io.IOException -> L1f java.lang.Throwable -> L40
            goto L21
        L1f:
            r1 = move-exception
            goto L30
        L21:
            if (r0 == 0) goto L28
            r0.close()     // Catch: java.io.IOException -> L27
            goto L28
        L27:
        L28:
            if (r3 == 0) goto L3f
            goto L3c
        L2b:
            r4 = move-exception
            r3 = r0
            goto L41
        L2e:
            r1 = move-exception
            r3 = r0
        L30:
            r4.a(r1)     // Catch: java.lang.Throwable -> L40
            if (r0 == 0) goto L3a
            r0.close()     // Catch: java.io.IOException -> L39
            goto L3a
        L39:
        L3a:
            if (r3 == 0) goto L3f
        L3c:
            r3.disconnect()
        L3f:
            return
        L40:
            r4 = move-exception
        L41:
            if (r0 == 0) goto L48
            r0.close()     // Catch: java.io.IOException -> L47
            goto L48
        L47:
        L48:
            if (r3 == 0) goto L4d
            r3.disconnect()
        L4d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.t.b(com.facebook.imagepipeline.producers.s, com.facebook.imagepipeline.producers.af$a):void");
    }

    private HttpURLConnection a(Uri uri, int i) throws IOException {
        HttpURLConnection a = a(uri);
        a.setConnectTimeout(this.a);
        int responseCode = a.getResponseCode();
        if (a(responseCode)) {
            return a;
        }
        if (b(responseCode)) {
            String headerField = a.getHeaderField("Location");
            a.disconnect();
            Uri parse = headerField == null ? null : Uri.parse(headerField);
            String scheme = uri.getScheme();
            if (i > 0 && parse != null && !parse.getScheme().equals(scheme)) {
                return a(parse, i - 1);
            }
            throw new IOException(i == 0 ? a("URL %s follows too many redirects", uri.toString()) : a("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        a.disconnect();
        throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
    }

    static HttpURLConnection a(Uri uri) throws IOException {
        return (HttpURLConnection) ZeusTransformUtils.preCheckCast(com.facebook.common.j.f.a(uri).openConnection(), HttpURLConnection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private static String a(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }
}
