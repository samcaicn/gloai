package com.bytedance.android.livesdk.action.instance;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.action.ActionManager;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.HttpResponse;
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

@ActionMethod("webcast_inroom_fetch")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class FetchAction extends BaseActionMethod<JSONObject> {
    private static final String GET_METHOD = "get";
    private static final String POST_METHOD = "post";
    private static final String TAG = "FetchMethod";
    private Disposable disposable;

    static /* synthetic */ Disposable access$002(FetchAction fetchAction, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        fetchAction.disposable = disposable2;
        return disposable2;
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> map) throws Exception {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        final String valueOf = String.valueOf(map2.get(IHostAction.BUNDLE_URL));
        Object obj = map2.get("method");
        String lowerCase = obj != null ? obj.toString().toLowerCase() : POST_METHOD;
        Object obj2 = map2.get("headers");
        final JSONObject jSONObject = obj2 != null ? new JSONObject(obj2.toString()) : null;
        Object obj3 = map2.get("params");
        final JSONObject jSONObject2 = obj3 != null ? new JSONObject(obj3.toString()) : null;
        Object obj4 = map2.get("data");
        final JSONObject jSONObject3 = obj4 != null ? new JSONObject(obj4.toString()) : null;
        Single.just(lowerCase).subscribeOn(Schedulers.io()).map(new Function() { // from class: com.bytedance.android.livesdk.action.instance.-$$Lambda$FetchAction$Ef_-zU_JWd4yXt7m2ZdQHNPNmZg
            public final Object apply(Object obj5) {
                return FetchAction.this.lambda$invoke$0$FetchAction(jSONObject2, valueOf, jSONObject3, jSONObject, (String) obj5);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<JSONObject>() { // from class: com.bytedance.android.livesdk.action.instance.FetchAction.1
            public /* synthetic */ void onSuccess(Object obj5) {
                onSuccess((JSONObject) ZeusTransformUtils.preCheckCast(obj5, JSONObject.class, "com.byted.broadcast.lite"));
            }

            public void onSubscribe(Disposable disposable) {
                FetchAction.access$002(FetchAction.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            public void onSuccess(JSONObject jSONObject4) {
                try {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("data");
                    if (jSONObject4.getInt("status_code") == 0) {
                        ActionManager.getInstance().action(jSONObject5.getString("schema"));
                    } else {
                        au.a(jSONObject5.getString("prompts"));
                    }
                    FetchAction.this.finishWithResult(jSONObject4);
                } catch (JSONException e) {
                    e.printStackTrace();
                    FetchAction.this.finishWithError(e);
                }
            }

            public void onError(Throwable th) {
                au.a(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_network_error, "string", "ttlive_network_error")));
                FetchAction.this.finishWithError(th);
            }
        });
    }

    public /* synthetic */ JSONObject lambda$invoke$0$FetchAction(JSONObject jSONObject, String str, JSONObject jSONObject2, JSONObject jSONObject3, String str2) throws Exception {
        if (jSONObject != null && str.contains("aweme/v1/user/") && !TextUtils.isEmpty(jSONObject.optString("sec_user_id"))) {
            jSONObject.remove("anchor_id");
        }
        if (TextUtils.equals(str2, POST_METHOD)) {
            addPublicParams(jSONObject2);
            return handlePost(str, jSONObject3, jSONObject, jSONObject2);
        }
        addPublicParams(jSONObject);
        return handleGet(str, jSONObject3, jSONObject);
    }

    private void addPublicParams(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        Room currentRoom = ((m) ZeusTransformUtils.preCheckCast(e.a(m.class), m.class, "com.byted.broadcast.lite")).getCurrentRoom();
        if (currentRoom != null) {
            try {
                jSONObject.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(currentRoom.getId()));
                jSONObject.put("anchor_id", currentRoom.getOwnerUserId());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private static JSONObject handlePost(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws IOException, JSONException {
        String buildUrl = buildUrl(str, jSONObject2);
        ArrayList arrayList = new ArrayList();
        if (jSONObject3 != null) {
            Iterator<String> keys = jSONObject3.keys();
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                arrayList.add(new com.ss.android.a.a.b_.e(str2, jSONObject3.optString(str2, "")));
            }
        }
        String filterRequestUrl = ((IBrowserService) ZeusTransformUtils.preCheckCast(e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).filterRequestUrl(buildUrl);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            com.ss.android.a.a.b_.e eVar = (com.ss.android.a.a.b_.e) ZeusTransformUtils.preCheckCast(it.next(), com.ss.android.a.a.b_.e.class, "com.byted.broadcast.lite");
            if (byteArrayOutputStream.size() > 0) {
                byteArrayOutputStream.write(38);
            }
            try {
                String encode = URLEncoder.encode(eVar.a(), "UTF-8");
                String encode2 = URLEncoder.encode(eVar.b(), "UTF-8");
                byteArrayOutputStream.write(encode.getBytes(Charset.forName("UTF-8")));
                byteArrayOutputStream.write(61);
                byteArrayOutputStream.write(encode2.getBytes(Charset.forName("UTF-8")));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return new JSONObject(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post(filterRequestUrl, parseParams(jSONObject), "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()));
    }

    private static JSONObject handleGet(String str, JSONObject jSONObject, JSONObject jSONObject2) throws IOException, JSONException {
        return new JSONObject(new String(((HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).get(buildUrl(str, jSONObject2), parseParams(jSONObject)).execute(), HttpResponse.class, "com.byted.broadcast.lite")).getBody()));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d A[LOOP:0: B:14:0x0047->B:16:0x004d, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String buildUrl(java.lang.String r4, org.json.JSONObject r5) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "https://"
            r0.<init>(r1)
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostNetwork> r1 = com.bytedance.android.livehostapi.foundation.IHostNetwork.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.m.e.a(r1)
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostNetwork> r2 = com.bytedance.android.livehostapi.foundation.IHostNetwork.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            com.bytedance.android.livehostapi.foundation.IHostNetwork r1 = (com.bytedance.android.livehostapi.foundation.IHostNetwork) r1
            java.lang.String r2 = "/"
            if (r1 == 0) goto L2c
            java.lang.String r1 = r1.getHostDomain()
            r0.append(r1)
            if (r1 == 0) goto L2c
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto L2c
            r1 = 0
            goto L2d
        L2c:
            r1 = 1
        L2d:
            if (r1 == 0) goto L3a
            if (r4 == 0) goto L3a
            boolean r1 = r4.startsWith(r2)
            if (r1 != 0) goto L3a
            r0.append(r2)
        L3a:
            com.ss.android.common.util.UrlBuilder r1 = new com.ss.android.common.util.UrlBuilder
            r1.<init>(r4)
            java.util.List r4 = parseParams(r5)
            java.util.Iterator r4 = r4.iterator()
        L47:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L65
            java.lang.Object r5 = r4.next()
            java.lang.Class<com.bytedance.android.live.base.model.e> r2 = com.bytedance.android.live.base.model.e.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r2, r3)
            com.bytedance.android.live.base.model.e r5 = (com.bytedance.android.live.base.model.e) r5
            java.lang.String r2 = r5.a()
            java.lang.String r5 = r5.b()
            r1.addParam(r2, r5)
            goto L47
        L65:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "build url is "
            r4.append(r5)
            java.lang.String r5 = r1.build()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "FetchMethod"
            com.bytedance.common.utility.Logger.d(r5, r4)
            java.lang.String r4 = r1.build()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.action.instance.FetchAction.buildUrl(java.lang.String, org.json.JSONObject):java.lang.String");
    }

    private static List<com.bytedance.android.live.base.model.e> parseParams(JSONObject jSONObject) {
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
