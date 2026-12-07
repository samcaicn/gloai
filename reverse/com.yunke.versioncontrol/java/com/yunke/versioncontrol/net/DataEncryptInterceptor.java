package com.yunke.versioncontrol.net;
public class DataEncryptInterceptor implements okhttp3.Interceptor {
    private static final String TAG = "DataEncryptInterceptor";

    public DataEncryptInterceptor()
    {
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p9)
    {
        okhttp3.Request v0_0 = p9.request();
        okhttp3.MediaType v1_1 = okhttp3.MediaType.parse("text/plain;charset=utf-8");
        String v2_6 = v0_0.url();
        StringBuilder v3_6 = v2_6.toString();
        String v4 = com.yunke.versioncontrol.net.DataEncryptInterceptor.TAG;
        String v5_1 = new StringBuilder("拦截到的请求地址：");
        v5_1.append(v3_6);
        com.elvishew.xlog.XLog$Log.d(v4, v5_1.toString());
        if (v3_6.toLowerCase().contains("yunke")) {
            StringBuilder v3_2 = com.yunke.versioncontrol.utils.PhoneUtil.getIMEI();
            if (android.text.TextUtils.isEmpty(v3_2)) {
                com.elvishew.xlog.XLog$Log.w(v4, "IMEI为空，无法添加imei参数");
            } else {
                String v5_5 = v2_6.newBuilder();
                String v2_1 = v2_6.query();
                if (!android.text.TextUtils.isEmpty(v2_1)) {
                    if (!v2_1.contains("imei=")) {
                        v5_5.addQueryParameter("imei", v3_2);
                    }
                } else {
                    v5_5.addQueryParameter("imei", v3_2);
                }
                String v2_3 = v5_5.build();
                v0_0 = v0_0.newBuilder().url(v2_3).build();
                StringBuilder v3_4 = new StringBuilder("新请求地址：");
                v3_4.append(v2_3.toString());
                com.elvishew.xlog.XLog$Log.d(v4, v3_4.toString());
            }
        }
        okhttp3.Response v9_1 = p9.proceed(v0_0);
        okhttp3.Request v0_3 = v9_1.code();
        String v2_8 = new StringBuilder("DataEncryptInterceptor 拦截器返回 code：");
        v2_8.append(v0_3);
        com.elvishew.xlog.XLog$Log.d(v4, v2_8.toString());
        if (v0_3 == 200) {
            okhttp3.Request v0_5 = v9_1.header("encrypt");
            if (!android.text.TextUtils.isEmpty(v0_5)) {
                String v2_12 = v9_1.body();
                okhttp3.Request v0_6 = com.yunke.versioncontrol.utils.EncryptUtils.decryptResponse(v2_12.string(), v0_5);
                v2_12.close();
                v9_1 = v9_1.newBuilder().body(okhttp3.ResponseBody.create(v1_1, v0_6)).build();
            }
        }
        return v9_1;
    }
}
