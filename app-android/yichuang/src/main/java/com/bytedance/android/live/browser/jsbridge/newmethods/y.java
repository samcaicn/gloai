package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.util.url.BasicNameValuePair;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FetchPbMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class y extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f3056a;

    static /* synthetic */ Disposable a(y yVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        yVar.f3056a = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.g gVar) throws JSONException {
        final String optString = jSONObject.optString("url", "");
        String lowerCase = jSONObject.optString("method", "get").toLowerCase();
        final JSONObject optJSONObject = jSONObject.optJSONObject("headers");
        final JSONObject optJSONObject2 = jSONObject.optJSONObject("params");
        final JSONObject optJSONObject3 = jSONObject.optJSONObject("data");
        Single.just(lowerCase).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$y$U7ZVIGMtDbu0pgrFJDOBduhhtkY
            public final Object apply(Object obj) {
                String a2;
                a2 = y.a(optString, optJSONObject, optJSONObject2, optJSONObject3, (String) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<String>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.y.1
            public /* synthetic */ void onSuccess(Object obj) {
                a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                y.a(y.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(String str) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("raw", str);
                    y.this.finishWithResult(jSONObject2);
                } catch (JSONException e) {
                    y.this.finishWithFailure(e);
                }
            }

            public void onError(Throwable th) {
                y.this.finishWithFailure(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str2) throws Exception {
        if (TextUtils.equals(str2, "post")) {
            return a(str, jSONObject, jSONObject2, jSONObject3);
        }
        return a(str, jSONObject, jSONObject2);
    }

    public void onTerminate() {
        Disposable disposable = this.f3056a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private static String a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws IOException, JSONException {
        String a2 = a(str, jSONObject2);
        ArrayList arrayList = new ArrayList();
        if (jSONObject3 != null) {
            Iterator<String> keys = jSONObject3.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                arrayList.add(new BasicNameValuePair(str2, jSONObject3.optString(str2, "")));
            }
        }
        String a3 = com.bytedance.android.live.browser.jsbridge.b.a(a2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BasicNameValuePair basicNameValuePair = (BasicNameValuePair) ZeusTransformUtils.preCheckCast(it.next(), BasicNameValuePair.class, "com.byted.broadcast.lite");
            if (byteArrayOutputStream.size() > 0) {
                byteArrayOutputStream.write(38);
            }
            try {
                String encode = URLEncoder.encode(basicNameValuePair.getName(), "UTF-8");
                String encode2 = URLEncoder.encode(basicNameValuePair.getValue(), "UTF-8");
                byteArrayOutputStream.write(encode.getBytes(Charset.forName("UTF-8")));
                byteArrayOutputStream.write(61);
                byteArrayOutputStream.write(encode2.getBytes(Charset.forName("UTF-8")));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return Base64.encodeToString(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post(a3, a(jSONObject), "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody(), 2);
    }

    private static String a(String str, JSONObject jSONObject, JSONObject jSONObject2) throws IOException, JSONException {
        return Base64.encodeToString(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).get(a(str, jSONObject2), a(jSONObject)).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody(), 2);
    }

    private static String a(String str, JSONObject jSONObject) {
        UrlBuilder urlBuilder = new UrlBuilder(str);
        Iterator<com.bytedance.android.live.base.model.e> it = a(jSONObject).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
            urlBuilder.addParam(eVar.a(), eVar.b());
        }
        Logger.d("FetchPbMethod", "build url is " + urlBuilder.build());
        return urlBuilder.build();
    }

    private static List<com.bytedance.android.live.base.model.e> a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                arrayList.add(new com.bytedance.android.live.base.model.e(str, jSONObject.optString(str, "")));
            }
        }
        return arrayList;
    }
}
