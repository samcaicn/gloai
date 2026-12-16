package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.android.livesdkapi.util.url.BasicNameValuePair;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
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
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: FetchMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class x extends com.bytedance.ies.web.jsbridge2.e<JSONObject, JSONObject> {

    /* renamed from: a, reason: collision with root package name */
    private Disposable f3051a;

    /* renamed from: b, reason: collision with root package name */
    private WebView f3052b;

    static /* synthetic */ Disposable a(x xVar, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        xVar.f3051a = disposable2;
        return disposable2;
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public x() {
    }

    public x(WebView webView) {
        this.f3052b = webView;
    }

    public void a(JSONObject jSONObject, final com.bytedance.ies.web.jsbridge2.g gVar) throws JSONException {
        final String optString = jSONObject.optString("url", "");
        final String lowerCase = jSONObject.optString("method", "get").toLowerCase();
        final JSONObject optJSONObject = jSONObject.optJSONObject("headers");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("params");
        final JSONObject optJSONObject3 = jSONObject.optJSONObject("data");
        final JSONObject a2 = a(b(optJSONObject2));
        Single.just(lowerCase).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.-$$Lambda$x$-Tuf8Ke46ONjyOjh9kEOCsLGtQI
            public final Object apply(Object obj) {
                JSONObject a3;
                a3 = x.a(optString, a2, optJSONObject, optJSONObject3, (String) obj);
                return a3;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<JSONObject>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.x.1
            public /* synthetic */ void onSuccess(Object obj) {
                a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                x.a(x.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void a(JSONObject jSONObject2) {
                Activity activity;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject2.optInt("status_code");
                    RequestError requestError = new RequestError();
                    if (!TextUtils.isEmpty(requestError.alert) && (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) != null) {
                        com.bytedance.android.live.core.utils.o.a(activity, requestError.alert, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_i_have_known, "string", "ttlive_core_i_have_known")));
                    }
                    jSONObject3.put("raw", jSONObject2);
                    x.this.finishWithResult(jSONObject3);
                } catch (JSONException e) {
                    x.this.finishWithFailure(e);
                    x.b(x.this.f3052b, optString, lowerCase, e);
                }
            }

            public void onError(Throwable th) {
                x.this.finishWithFailure(th);
                x.b(x.this.f3052b, optString, lowerCase, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String str2) throws Exception {
        if (str.contains("aweme/v1/user/") && !TextUtils.isEmpty(jSONObject.optString("sec_user_id"))) {
            jSONObject.remove("anchor_id");
        }
        if (TextUtils.equals(str2, "post")) {
            return a(str, jSONObject2, jSONObject, jSONObject3);
        }
        return a(str, jSONObject2, jSONObject);
    }

    public void onTerminate() {
        Disposable disposable = this.f3051a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private static JSONObject a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws IOException, JSONException {
        byte[] byteArray;
        String str2;
        String a2 = a(str, jSONObject2);
        if (jSONObject == null ? false : TextUtils.equals(jSONObject.optString("Content-Type"), "application/json")) {
            byteArray = jSONObject3.toString().getBytes();
            str2 = "application/json; charset=UTF-8";
        } else {
            ArrayList arrayList = new ArrayList();
            if (jSONObject3 != null) {
                Iterator<String> keys = jSONObject3.keys();
                while (keys.hasNext()) {
                    String str3 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    arrayList.add(new BasicNameValuePair(str3, jSONObject3.optString(str3, "")));
                }
            }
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
            byteArray = byteArrayOutputStream.toByteArray();
            str2 = "application/x-www-form-urlencoded; charset=UTF-8";
        }
        return new JSONObject(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post(com.bytedance.android.live.browser.jsbridge.b.a(a2), c(jSONObject), str2, byteArray).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()));
    }

    private JSONObject a(JSONObject jSONObject) {
        Map fEParamExtra;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            if (iHostContext != null && (fEParamExtra = iHostContext.getFEParamExtra()) != null) {
                Iterator it = fEParamExtra.keySet().iterator();
                while (it.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    String str2 = (String) ZeusTransformUtils.preCheckCast(fEParamExtra.get(str), String.class, "com.byted.broadcast.lite");
                    if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                        jSONObject.put(str, str2);
                    }
                }
            }
        } catch (JSONException e) {
            com.bytedance.android.live.core.b.a.b("FetchMethod", e);
        }
        return jSONObject;
    }

    private JSONObject b(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("live_request_from_jsb", 1);
        } catch (JSONException e) {
            com.bytedance.android.live.core.b.a.b("FetchMethod", e);
        }
        return jSONObject;
    }

    private static JSONObject a(String str, JSONObject jSONObject, JSONObject jSONObject2) throws IOException, JSONException {
        return new JSONObject(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).get(a(str, jSONObject2), c(jSONObject)).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()));
    }

    private static String a(String str, JSONObject jSONObject) {
        UrlBuilder urlBuilder = new UrlBuilder(str);
        Iterator<com.bytedance.android.live.base.model.e> it = c(jSONObject).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
            urlBuilder.addParam(eVar.a(), eVar.b());
        }
        Logger.d("FetchMethod", "build url is " + urlBuilder.build());
        return urlBuilder.build();
    }

    private static List<com.bytedance.android.live.base.model.e> c(JSONObject jSONObject) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(WebView webView, String str, String str2, Throwable th) {
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (iBrowserService != null) {
            iBrowserService.webViewMonitorHelper().a(webView, str, str2, -1, th.getMessage());
        }
    }
}
