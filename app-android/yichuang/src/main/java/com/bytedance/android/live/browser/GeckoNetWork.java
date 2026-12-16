package com.bytedance.android.live.browser;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: GeckoNetWork.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0016J.\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0011\u0018\u00010\u0010H\u0016J$\u0010\u0012\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\f\u0010\u0018\u001a\u00020\n*\u00020\u0019H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/GeckoNetWork;", "Lcom/bytedance/geckox/net/INetWork;", "()V", "hostNetwork", "Lcom/bytedance/android/livehostapi/foundation/IHostNetwork;", "getHostNetwork", "()Lcom/bytedance/android/livehostapi/foundation/IHostNetwork;", "hostNetwork$delegate", "Lkotlin/Lazy;", "doGet", "Lcom/bytedance/geckox/net/Response;", "url", "", "doPost", "json", "params", "", "Landroid/util/Pair;", "downloadFile", "", "length", "", "outputStream", "Lcom/bytedance/geckox/buffer/stream/BufferOutputStream;", "toGeckoResponse", "Lcom/bytedance/android/livesdkapi/model/HttpResponse;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GeckoNetWork implements INetWork {

    /* renamed from: a, reason: collision with root package name */
    private final kotlin.g f2475a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f2477a, Function0.class, "com.byted.broadcast.lite"));

    private final IHostNetwork a() {
        return (IHostNetwork) ZeusTransformUtils.preCheckCast(this.f2475a.a(), IHostNetwork.class, "com.byted.broadcast.lite");
    }

    /* compiled from: GeckoNetWork.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livehostapi/foundation/IHostNetwork;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function0<IHostNetwork> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f2477a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final IHostNetwork invoke() {
            return (IHostNetwork) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostNetwork.class), IHostNetwork.class, "com.byted.broadcast.lite");
        }
    }

    public Response doPost(String url, List<Pair<String, String>> params) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(params, List.class, "com.byted.broadcast.lite");
        IHostNetwork a2 = a();
        List a3 = kotlin.collections.s.a();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_TOB_CDN_PPE;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_TOB_CDN_PPE");
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(settingKey.getValue(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (list == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_TOB_CDN_PPE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_TOB_CDN_PPE");
            list.add(new Pair("x-tt-env", settingKey2.getValue()));
            list.add(new Pair("x-use-ppe", "1"));
        }
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String encode = URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), "UTF-8");
                String str = (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite");
                if (str == null) {
                    str = "";
                }
                String encode2 = URLEncoder.encode(str, "UTF-8");
                kotlin.jvm.internal.l.b(encode, "name");
                Charset forName = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName, "Charset.forName(\"UTF-8\")");
                Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = encode.getBytes(forName);
                kotlin.jvm.internal.l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                kotlin.jvm.internal.l.b(encode2, "value");
                Charset forName2 = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName2, "Charset.forName(\"UTF-8\")");
                Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes2 = encode2.getBytes(forName2);
                kotlin.jvm.internal.l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
            }
        }
        Object execute = a2.post(url, a3, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).execute();
        kotlin.jvm.internal.l.b(execute, "hostNetwork.post(\n      …ray()\n        ).execute()");
        return a((HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
    
        if (r6 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.geckox.net.Response doPost(java.lang.String r5, java.lang.String r6) {
        /*
            r4 = this;
            com.bytedance.android.livehostapi.foundation.IHostNetwork r0 = r4.a()
            java.util.List r1 = kotlin.collections.s.a()
            if (r6 == 0) goto L1d
            java.nio.charset.Charset r2 = kotlin.e.d.b
            java.lang.String r3 = "null cannot be cast to non-null type java.lang.String"
            java.util.Objects.requireNonNull(r6, r3)
            byte[] r6 = r6.getBytes(r2)
            java.lang.String r2 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.l.c(r6, r2)
            if (r6 == 0) goto L1d
            goto L20
        L1d:
            r6 = 0
            byte[] r6 = new byte[r6]
        L20:
            java.lang.String r2 = "application/json; charset=UTF-8"
            com.bytedance.android.livehostapi.foundation.depend.LiveCall r5 = r0.post(r5, r1, r2, r6)
            java.lang.Object r5 = r5.execute()
            java.lang.String r6 = "hostNetwork.post(\n      …ay(0)\n        ).execute()"
            kotlin.jvm.internal.l.b(r5, r6)
            java.lang.Class<com.bytedance.android.livesdkapi.model.HttpResponse> r6 = com.bytedance.android.livesdkapi.model.HttpResponse.class
            java.lang.String r0 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r0)
            com.bytedance.android.livesdkapi.model.HttpResponse r5 = (com.bytedance.android.livesdkapi.model.HttpResponse) r5
            com.bytedance.geckox.net.Response r5 = r4.a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.GeckoNetWork.doPost(java.lang.String, java.lang.String):com.bytedance.geckox.net.Response");
    }

    public Response doGet(String url) {
        Object execute = a().get(url, kotlin.collections.s.a()).execute();
        kotlin.jvm.internal.l.b(execute, "hostNetwork.get(url, listOf()).execute()");
        return a((HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite"));
    }

    public void downloadFile(String url, long length, BufferOutputStream outputStream) {
        if (outputStream != null) {
            Object execute = a().downloadFileStreaming(false, (int) length, url, kotlin.collections.s.a(), (Object) null).execute();
            kotlin.jvm.internal.l.b(execute, "hostNetwork.downloadFile…l)\n            .execute()");
            InputStream stream = ((HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite")).getStream();
            if (stream != null) {
                Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(stream, Closeable.class, "com.byted.broadcast.lite");
                Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    Long.valueOf(kotlin.io.b.a((InputStream) ZeusTransformUtils.preCheckCast(closeable, InputStream.class, "com.byted.broadcast.lite"), (OutputStream) ZeusTransformUtils.preCheckCast(outputStream, OutputStream.class, "com.byted.broadcast.lite"), 2048));
                    kotlin.io.c.a(closeable, th);
                    return;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        kotlin.io.c.a(closeable, th2);
                        throw th3;
                    }
                }
            }
            com.bytedance.android.live.core.b.a.e("DEMO_GECKO", "null stream!");
        }
    }

    private final Response a(HttpResponse httpResponse) {
        HashMap hashMap = new HashMap();
        List headers = httpResponse.getHeaders();
        kotlin.jvm.internal.l.b(headers, "headers");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(headers, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(eVar, "it");
            hashMap.put(eVar.a(), eVar.b());
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        byte[] body = httpResponse.getBody();
        kotlin.jvm.internal.l.b(body, "body");
        return new Response(map, new String(body, kotlin.e.d.b), httpResponse.getStatusCode(), httpResponse.getReason());
    }
}
