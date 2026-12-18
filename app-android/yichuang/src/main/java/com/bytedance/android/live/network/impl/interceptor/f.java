package com.bytedance.android.live.network.impl.interceptor;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.network.NetworkSettingKeys;
import com.bytedance.android.live.network.PbRequestCallAdapter;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.a_;
import com.bytedance.android.live.network.response.b;
import com.bytedance.android.live.network.response.c;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.network.response.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.account.api.IAuthAbility;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ResponseInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f implements Interceptor {
    private static final Pattern a = Pattern.compile(".*/webcast/wallet_api/diamond_buy.*");
    private static final Pattern b = Pattern.compile(".*/webcast/wallet/recharge/.*");
    private static f c;
    private List<ICustomResponseInterceptor> d;
    private ICustomErrorCodeInterceptor e = null;

    private f() {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        arrayList.add(LiveRechargeInterceptor.a);
    }

    public static f a() {
        if (c == null) {
            synchronized (glide.class) {
                if (c == null) {
                    c = new f();
                }
            }
        }
        return c;
    }

    private void b(Request request, SsResponse ssResponse) throws Exception {
        Log.i("RetrofitProvider", "intercept: " + request.getPath());
        a(request, ssResponse);
        Object body = ssResponse.body();
        if (ZeusTransformUtils.instanceOf(body, e.class)) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(body, e.class, "com.byted.broadcast.lite");
            if (eVar.a != 0) {
                if (eVar.d == null) {
                    eVar.d = new RequestError();
                }
                eVar.d.url = request.getUrl();
                eVar.d.message = ((Room) ZeusTransformUtils.preCheckCast(eVar.b, Room.class, "com.byted.broadcast.lite")).message;
                eVar.d.prompts = ((Room) ZeusTransformUtils.preCheckCast(eVar.b, Room.class, "com.byted.broadcast.lite")).prompts;
                a(request, ssResponse, eVar.a, eVar.d);
                o.a(eVar.a, eVar.d, GsonHelper.get().toJson(eVar.c), a(ssResponse));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(body, d.class)) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(body, d.class, "com.byted.broadcast.lite");
            dVar.logId = a(ssResponse);
            b(request, ssResponse, dVar.statusCode, dVar.error);
            if (dVar.statusCode != 0) {
                if (dVar.error == null) {
                    dVar.error = new RequestError();
                }
                dVar.error.url = request.getUrl();
                a(request, ssResponse, dVar.statusCode, dVar.error);
                o.a(dVar.statusCode, dVar.error, dVar.extra, a(ssResponse));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(body, c.class)) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(body, c.class, "com.byted.broadcast.lite");
            if (cVar.a != 0) {
                if (cVar.d == null) {
                    cVar.d = new RequestError();
                }
                cVar.d.url = request.getUrl();
                a(request, ssResponse, cVar.a, cVar.d);
                o.a(cVar.a, cVar.d, cVar.c, a(ssResponse));
                return;
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(body, a.class)) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(body, a.class, "com.byted.broadcast.lite");
            if (aVar.a != 0) {
                if (aVar.d == null) {
                    aVar.d = new RequestError();
                }
                aVar.d.url = request.getUrl();
                a(request, ssResponse, aVar.a, aVar.d);
                o.a(aVar.a, aVar.d, aVar.c, a(ssResponse));
                return;
            }
            if (aVar.b == null) {
                throw new com.bytedance.android.live.a_.a.a.c();
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(body, b.class)) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(body, b.class, "com.byted.broadcast.lite");
            bVar.logId = a(ssResponse);
            if (bVar.statusCode != 0) {
                if (bVar.error == null) {
                    bVar.error = new RequestError();
                }
                bVar.error.url = request.getUrl();
                a(request, ssResponse, bVar.statusCode, bVar.error);
                o.a(bVar.statusCode, bVar.error, bVar.extra, a(ssResponse));
                return;
            }
            if (bVar.data == 0) {
                throw new com.bytedance.android.live.a_.a.a.c(bVar);
            }
            return;
        }
        if (ZeusTransformUtils.instanceOf(body, String.class)) {
            if (StringUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(body, String.class, "com.byted.broadcast.lite"))) {
                throw new com.bytedance.android.live.a_.a.a.b();
            }
            JSONObject jSONObject = new JSONObject((String) ZeusTransformUtils.preCheckCast(body, String.class, "com.byted.broadcast.lite"));
            if (!a(jSONObject)) {
                int optInt = jSONObject.optInt("status_code");
                JSONObject optJSONObject = jSONObject.optJSONObject("data");
                RequestError requestError = new RequestError();
                requestError.prompts = optJSONObject.optString("prompts", "");
                requestError.message = optJSONObject.optString("message", "");
                requestError.alert = optJSONObject.optString("alert", "");
                requestError.url = request.getUrl();
                a(request, ssResponse, optInt, requestError);
                o.a(optInt, requestError, jSONObject.optString("extra", ""), a(ssResponse));
                return;
            }
            if (!jSONObject.has("data")) {
                throw new com.bytedance.android.live.a_.a.a.c();
            }
        }
    }

    private static Request a(Request request) {
        if (!((Boolean) ZeusTransformUtils.preCheckCast(NetworkSettingKeys.ENABLE_PB_REQUESTS.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || !PbRequestCallAdapter.a(request)) {
            return request;
        }
        LinkedList linkedList = new LinkedList(request.getHeaders());
        linkedList.add(new Header("response-format", "protobuf"));
        return request.newBuilder().headers(linkedList).build();
    }

    private static boolean a(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has("status_code") && jSONObject.optInt("status_code") == 0;
    }

    private void a(Request request, SsResponse ssResponse, int i, RequestError requestError) {
        if ((i == 42201 || i == 42202 || i == 42200) && request != null && !a.matcher(request.getUrl()).matches() && !b.matcher(request.getUrl()).matches()) {
            ICustomErrorCodeInterceptor iCustomErrorCodeInterceptor = this.e;
            if (iCustomErrorCodeInterceptor != null) {
                iCustomErrorCodeInterceptor.a(i, "live_detail", requestError);
                return;
            }
            return;
        }
        IAuthAbility iAuthAbility = (IAuthAbility) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IAuthAbility.class), IAuthAbility.class, "com.byted.broadcast.lite");
        if (i == 4019001) {
            iAuthAbility.requestRefresh(null, null, null, false);
        } else if (i == 4019002 && iAuthAbility.shouldTreatAsLoggedIn()) {
            iAuthAbility.requestRefresh(null, null, null, false);
        }
    }

    private void b(Request request, SsResponse ssResponse, int i, RequestError requestError) {
        Iterator<ICustomResponseInterceptor> it = this.d.iterator();
        while (it.hasNext() && !((ICustomResponseInterceptor) ZeusTransformUtils.preCheckCast(it.next(), ICustomResponseInterceptor.class, "com.byted.broadcast.lite")).a(request, i, (d) ZeusTransformUtils.preCheckCast(ssResponse.body(), d.class, "com.byted.broadcast.lite"), "live_detail", requestError)) {
        }
    }

    private String a(SsResponse ssResponse) {
        List headers = ssResponse.raw().headers("X-Tt-Logid");
        return (headers == null || headers.size() <= 0) ? "" : ((Header) ZeusTransformUtils.preCheckCast(headers.get(0), Header.class, "com.byted.broadcast.lite")).getValue();
    }

    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Interceptor.Chain chain2 = (Interceptor.Chain) ZeusTransformUtils.wrapperContextForParams(chain, Interceptor.Chain.class, "com.byted.broadcast.lite");
        Request a2 = a(chain2.request());
        SsResponse proceed = chain2.proceed(a2);
        b(a2, proceed);
        return proceed;
    }

    public void a(Request request, SsResponse ssResponse) {
        Response raw;
        int status;
        if (ssResponse == null || request == null || (raw = ssResponse.raw()) == null || (status = raw.getStatus()) != 200) {
            return;
        }
        Object body = ssResponse.body();
        String url = request.getUrl();
        String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_network_ss_error_unknown, "string", "ttlive_network_ss_error_unknown"));
        String str = "";
        int i = 0;
        if (ZeusTransformUtils.instanceOf(body, e.class)) {
            e eVar = (e) ZeusTransformUtils.preCheckCast(body, e.class, "com.byted.broadcast.lite");
            i = eVar.a;
            if (ZeusTransformUtils.instanceOf(eVar.b, Room.class)) {
                a2 = ((Room) ZeusTransformUtils.preCheckCast(eVar.b, Room.class, "com.byted.broadcast.lite")).message;
            }
        } else if (ZeusTransformUtils.instanceOf(body, Response.class)) {
            i = ((Response) ZeusTransformUtils.preCheckCast(body, Response.class, "com.byted.broadcast.lite")).getStatus();
        } else if (ZeusTransformUtils.instanceOf(body, c.class)) {
            i = ((c) ZeusTransformUtils.preCheckCast(body, c.class, "com.byted.broadcast.lite")).a;
        } else if (ZeusTransformUtils.instanceOf(body, a.class)) {
            i = ((a) ZeusTransformUtils.preCheckCast(body, a.class, "com.byted.broadcast.lite")).a;
        } else if (ZeusTransformUtils.instanceOf(body, b.class)) {
            i = ((b) ZeusTransformUtils.preCheckCast(body, b.class, "com.byted.broadcast.lite")).statusCode;
        } else if (ZeusTransformUtils.instanceOf(body, String.class) && TextUtils.isEmpty((String) ZeusTransformUtils.preCheckCast(body, String.class, "com.byted.broadcast.lite"))) {
            JSONObject a3 = a((String) ZeusTransformUtils.preCheckCast(body, String.class, "com.byted.broadcast.lite"));
            i = a(a3, "status_code", 0);
            a2 = a(a3, "message", "");
        }
        if (i == 0) {
            return;
        }
        try {
            Uri parse = Uri.parse(url);
            if (com.bytedance.android.live.network.b_.a.a() != null && com.bytedance.android.live.network.b_.a.a().a() != null) {
                if (com.bytedance.android.live.network.b_.a.a().a().contains(parse.getPath())) {
                    return;
                }
            }
        } catch (Exception unused) {
        }
        List headers = raw.getHeaders();
        if (headers != null && !headers.isEmpty()) {
            Iterator it = headers.iterator();
            while (it.hasNext()) {
                Header header = (Header) ZeusTransformUtils.preCheckCast(it.next(), Header.class, "com.byted.broadcast.lite");
                if (header != null && "x-tt-Logid".equalsIgnoreCase(header.getName())) {
                    str = header.getValue();
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        b(jSONObject, "xLogId", str);
        b(jSONObject, "code", status);
        b(jSONObject, "status_code", i);
        b(jSONObject, IHostAction.BUNDLE_URL, url);
        b(jSONObject, "message", a2);
        b(jSONObject, "classes", "com.bytedance.android.livesdk.network.ResponseInterceptor");
        com.bytedance.android.live.core.b_.a.b("ttlive_net", a("ttlive_net", jSONObject, (JSONObject) null));
        JSONObject jSONObject2 = new JSONObject();
        b(jSONObject2, "xLogId", str);
        b(jSONObject2, "code", status);
        b(jSONObject2, "status_code", i);
        try {
            Uri parse2 = Uri.parse(url);
            b(jSONObject2, "host", parse2.getHost());
            b(jSONObject2, "path", parse2.getPath());
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
        b(jSONObject2, "message", a2);
        com.bytedance.android.live.core.monitor.f.b("ttlive_network_request_error", 1, jSONObject2);
    }

    private String a(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("tag", str);
            if (jSONObject2 != null) {
                jSONObject.put("extra", jSONObject2.toString());
            }
            jSONObject3.put("data", jSONObject.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject3.toString();
    }

    private int a(JSONObject jSONObject, String str, int i) {
        return jSONObject == null ? i : jSONObject.optInt(str, i);
    }

    private String a(JSONObject jSONObject, String str, String str2) {
        return jSONObject == null ? str2 : jSONObject.optString(str, str2);
    }

    private void b(JSONObject jSONObject, String str, String str2) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, str2);
        } catch (Exception unused) {
        }
    }

    private void b(JSONObject jSONObject, String str, int i) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put(str, i);
        } catch (Exception unused) {
        }
    }

    private JSONObject a(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
