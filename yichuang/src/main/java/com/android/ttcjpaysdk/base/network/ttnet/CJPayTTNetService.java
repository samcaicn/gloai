package com.android.ttcjpaysdk.base.network.ttnet;

import android.text.TextUtils;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.ttnet.retrofit.SsRetrofitClient;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTTNetService {
    private static Map<String, Retrofit> sRetrofitMap = new HashMap();
    private static Client.Provider provider = new Client.Provider() { // from class: com.android.ttcjpaysdk.base.network.ttnet.CJPayTTNetService.1
        public Client get() {
            return new SsRetrofitClient();
        }
    };

    public static synchronized <S> S createRetrofitService(String str, Class<S> cls) {
        S s;
        synchronized (CJPayTTNetService.class) {
            s = (S) RetrofitUtils.createService(getRetrofit(str), cls);
        }
        return s;
    }

    private static synchronized Retrofit getRetrofit(String str) {
        synchronized (CJPayTTNetService.class) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Retrofit retrofit = (Retrofit) ZeusTransformUtils.preCheckCast(sRetrofitMap.get(str), Retrofit.class, "com.byted.broadcast.lite");
            if (retrofit != null) {
                return retrofit;
            }
            ArrayList arrayList = new ArrayList();
            if (CJPayTTNetInterceptorManager.getTTNetInterceptors() != null) {
                arrayList.addAll(CJPayTTNetInterceptorManager.getTTNetInterceptors());
            }
            Retrofit createRetrofit = RetrofitUtils.createRetrofit(str, arrayList, (Converter.Factory) null, (CallAdapter.Factory) null, provider);
            sRetrofitMap.put(str, createRetrofit);
            return createRetrofit;
        }
    }
}
