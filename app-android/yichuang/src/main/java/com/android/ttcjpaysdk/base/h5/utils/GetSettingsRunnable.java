package com.android.ttcjpaysdk.base.h5.utils;

import android.text.TextUtils;
import com.android.ttcjpaysdk.base.h5.bean.CJPayPrefetchBean;
import com.android.ttcjpaysdk.base.network.CJPayNetworkManager;
import com.android.ttcjpaysdk.base.network.ICJPayCallback;
import com.android.ttcjpaysdk.base.utils.CJPayParamsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: CJPayPreFetchDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012&\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR.\u0010\u0005\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0006j\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/utils/GetSettingsRunnable;", "Ljava/lang/Runnable;", "type", "", "path", "queryMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "host", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getType", "run", "", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetSettingsRunnable implements Runnable {
    private final String host;
    private final String path;
    private final HashMap<String, String> queryMap;
    private final String type;

    public GetSettingsRunnable(String str, String str2, HashMap<String, String> hashMap, String str3) {
        l.d(str, "type");
        l.d(hashMap, "queryMap");
        this.type = str;
        this.path = str2;
        this.queryMap = hashMap;
        this.host = str3;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getType() {
        return this.type;
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONObject jSONObject;
        JSONObject optJSONObject;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.path, CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.host, CharSequence.class, "com.byted.broadcast.lite"))) {
            return;
        }
        final String str = this.type + this.path + this.host;
        CJPayPrefetchBean prefetchData = CJPayPreFetchDataManager.getPrefetchData(this.path, this.host);
        if (prefetchData != null) {
            if (prefetchData.dataJson == null) {
                return;
            }
            ((Map) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getRequestTagMap(), Map.class, "com.byted.broadcast.lite")).put(str, false);
            ICJPayCallback iCJPayCallback = new ICJPayCallback() { // from class: com.android.ttcjpaysdk.base.h5.utils.GetSettingsRunnable$run$$inlined$let$lambda$1
                @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
                public void onResponse(JSONObject json) {
                    if (CJPayPreFetchDataManager.INSTANCE.getRequestTagMap().containsKey(str)) {
                        ((Map) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getRequestTagMap(), Map.class, "com.byted.broadcast.lite")).put(str, true);
                        ((Map) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getCacheDataMap(), Map.class, "com.byted.broadcast.lite")).put(str, json);
                    }
                }

                @Override // com.android.ttcjpaysdk.base.network.ICJPayCallback
                public void onFailure(JSONObject json) {
                    if (CJPayPreFetchDataManager.INSTANCE.getRequestTagMap().containsKey(str)) {
                        ((Map) ZeusTransformUtils.preCheckCast(CJPayPreFetchDataManager.INSTANCE.getRequestTagMap(), Map.class, "com.byted.broadcast.lite")).put(str, true);
                    }
                }
            };
            Iterator<CJPayPrefetchBean.TTCJPayNeedReplace> it = prefetchData.needReplacedList.iterator();
            while (it.hasNext()) {
                CJPayPrefetchBean.TTCJPayNeedReplace tTCJPayNeedReplace = (CJPayPrefetchBean.TTCJPayNeedReplace) ZeusTransformUtils.preCheckCast(it.next(), CJPayPrefetchBean.TTCJPayNeedReplace.class, "com.byted.broadcast.lite");
                String str2 = tTCJPayNeedReplace.path;
                l.b(str2, "needReplaceData.path");
                List b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), new String[]{"."}, false, 0, 6, (Object) null);
                if (b2.size() == 1) {
                    JSONObject jSONObject2 = prefetchData.dataJson;
                    if (jSONObject2 != null) {
                        jSONObject2.put(tTCJPayNeedReplace.key, this.queryMap.get(tTCJPayNeedReplace.key));
                    }
                } else if (b2.size() == 2 && l.a((String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, "com.byted.broadcast.lite"), "biz_content") && (jSONObject = prefetchData.dataJson) != null && (optJSONObject = jSONObject.optJSONObject("biz_content")) != null) {
                    optJSONObject.put((String) ZeusTransformUtils.preCheckCast(b2.get(1), String.class, "com.byted.broadcast.lite"), this.queryMap.get(b2.get(1)));
                }
            }
            if (l.a(prefetchData.data_type, "JSON")) {
                CJPayNetworkManager.postJson(prefetchData.api, null, (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite"), prefetchData.dataJson.toString(), (ICJPayCallback) ZeusTransformUtils.preCheckCast(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"));
                return;
            }
            String str3 = prefetchData.api;
            CJPayPreFetchDataManager cJPayPreFetchDataManager = CJPayPreFetchDataManager.INSTANCE;
            String optString = prefetchData.dataJson.optString("method");
            l.b(optString, "it.dataJson.optString(\"method\")");
            JSONObject jSONObject3 = prefetchData.dataJson;
            l.b(jSONObject3, "it.dataJson");
            CJPayNetworkManager.postForm(str3, cJPayPreFetchDataManager.getHttpData(optString, jSONObject3), CJPayParamsUtils.getNetHeaderData(prefetchData.api, prefetchData.dataJson.optString("method"), null), (ICJPayCallback) ZeusTransformUtils.preCheckCast(iCJPayCallback, ICJPayCallback.class, "com.byted.broadcast.lite"));
        }
    }
}
