package com.yunke.shenlanvoice.http;
public class RequestManager {
    private static final String JSON_MEDIA_TYPE = "application/json;charset=UTF-8";
    private static okhttp3.Dispatcher dispatcher;
    private static int index;
    private static okhttp3.OkHttpClient okHttpClient;

    static RequestManager()
    {
        int v0_1 = new okhttp3.Dispatcher();
        com.yunke.shenlanvoice.http.RequestManager.dispatcher = v0_1;
        v0_1.setMaxRequests(3000000);
        com.yunke.shenlanvoice.http.RequestManager.dispatcher.setMaxRequestsPerHost(1000000);
        com.yunke.shenlanvoice.http.RequestManager.okHttpClient = 0;
        com.yunke.shenlanvoice.http.RequestManager.index = 0;
        return;
    }

    private RequestManager()
    {
        return;
    }

    static synthetic String access$100(okhttp3.Request p0, String p1, java.util.Map p2, java.util.Map p3)
    {
        return com.yunke.shenlanvoice.http.RequestManager.bodyToString(p0, p1, p2, p3);
    }

    static synthetic String access$200(okhttp3.Request p0)
    {
        return com.yunke.shenlanvoice.http.RequestManager.header(p0);
    }

    static synthetic void access$300(com.yunke.shenlanvoice.model.BaseResponse p0, String p1)
    {
        com.yunke.shenlanvoice.http.RequestManager.insertHttpError(p0, p1);
        return;
    }

    static synthetic void access$400(String p0, String p1, String p2)
    {
        com.yunke.shenlanvoice.http.RequestManager.insertErrorCode(p0, p1, p2);
        return;
    }

    private static String bodyToString(okhttp3.Request p4, String p5, java.util.Map p6, java.util.Map p7)
    {
        try {
            p4.header("encrypt");
            String v4_2 = new StringBuilder();
        } catch (Exception) {
            return "something error,when show requestBody";
        }
        if (!android.text.TextUtils.isEmpty(p5)) {
            v4_2.append(p5).append("\n");
        }
        if ((p6 != null) && (p6.size() > 0)) {
            StringBuilder v0_3 = p6.keySet().iterator();
            while (v0_3.hasNext()) {
                StringBuilder v2_4 = ((String) v0_3.next());
                v4_2.append(v2_4).append(": ").append(((String) p6.get(v2_4))).append("\n");
            }
        }
        if ((p7 != null) && (p7.size() > 0)) {
            java.util.Iterator v6_3 = p7.keySet().iterator();
            while (v6_3.hasNext()) {
                StringBuilder v0_6 = ((String) v6_3.next());
                v4_2.append(v0_6).append(": ").append(p7.get(v0_6)).append("\n");
            }
        }
        return v4_2.toString();
    }

    private static void cancelAll()
    {
        try {
            com.yunke.shenlanvoice.http.RequestManager.getInstance().dispatcher().cancelAll();
        } catch (Exception) {
        }
        return;
    }

    private static okhttp3.RequestBody createRequestBody(String p1, String p2)
    {
        if (!android.text.TextUtils.isEmpty(p1)) {
            return okhttp3.RequestBody.create(p1, okhttp3.MediaType.parse("application/json;charset=UTF-8"));
        } else {
            return okhttp3.RequestBody.create("", okhttp3.MediaType.parse("application/json;charset=UTF-8"));
        }
    }

    private static String encrypt(String p2)
    {
        String v2_2;
        if (!android.text.TextUtils.isEmpty(p2)) {
            v2_2 = new StringBuilder().append("响应头：\n").append(p2).append("\n").toString();
        } else {
            v2_2 = "";
        }
        return v2_2;
    }

    private static boolean errorCodeResponse(com.yunke.shenlanvoice.model.BaseResponse p2)
    {
        if ((!"90001".equals(p2.getCode())) && ((!"90002".equals(p2.getCode())) && ((!"90003".equals(p2.getCode())) && (!"90005".equals(p2.getCode()))))) {
            int v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        return v2_3;
    }

    public static void exitDialogShow(com.yunke.shenlanvoice.model.BaseResponse p0)
    {
        try {
            com.yunke.shenlanvoice.http.RequestManager.cancelAll();
        } catch (Exception) {
        }
        return;
    }

    private static void fifterConfigAndApp(okhttp3.Request p4, int p5, long p6, String p8, String p9, String p10, String p11)
    {
        if ((p11.length() > 2000) && ((!p8.contains("phoneConf")) && (!p8.contains("login")))) {
            p11 = p11.substring(0, 2000);
        }
        boolean v0_3 = new String[1];
        v0_3[0] = new StringBuilder().append("响应码：").append(p5).append("\t\t请求时间：").append(p6).append("\n").append(p8).append("\n").append(com.yunke.shenlanvoice.http.RequestManager.header(p4)).append(com.yunke.shenlanvoice.http.RequestManager.encrypt(p9)).append(p10).append("响应结果：\n").append(p11).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v0_3);
        if (p5 != 200) {
            com.yunke.shenlanvoice.http.RequestManager.insertErrorCode(new StringBuilder().append(p5).append("").toString(), p11, p8);
        }
        return;
    }

    public static okhttp3.OkHttpClient getInstance()
    {
        if (com.yunke.shenlanvoice.http.RequestManager.okHttpClient == null) {
            try {
                if (com.yunke.shenlanvoice.http.RequestManager.okHttpClient == null) {
                    com.yunke.shenlanvoice.http.RequestManager.okHttpClient = new okhttp3.OkHttpClient$Builder().dispatcher(com.yunke.shenlanvoice.http.RequestManager.dispatcher).protocols(java.util.Collections.singletonList(okhttp3.Protocol.HTTP_1_1)).proxy(java.net.Proxy.NO_PROXY).retryOnConnectionFailure(0).sslSocketFactory(com.yunke.shenlanvoice.http.SslUtil.createSslSocketFactory(), com.yunke.shenlanvoice.http.SslUtil.x509TrustManager()).addInterceptor(new com.yunke.shenlanvoice.http.RequestManager$DynamicConnectTimeout(0)).build();
                }
            } catch (okhttp3.OkHttpClient v1_7) {
                throw v1_7;
            }
        }
        return com.yunke.shenlanvoice.http.RequestManager.okHttpClient;
    }

    private static okhttp3.Request$Builder getOkHeaders(String p1)
    {
        return com.yunke.shenlanvoice.http.RequestManager.getOkHeaders(p1, 0);
    }

    private static okhttp3.Request$Builder getOkHeaders(String p10, String p11)
    {
        okhttp3.Request$Builder v0_2 = new okhttp3.Request$Builder().url(p10);
        String v1 = com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginUserId();
        String v2 = com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginToken();
        String v3_0 = com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginCompany();
        long v4 = System.currentTimeMillis();
        String v6_1 = com.yunke.shenlanvoice.http.PhoneUtil.getInstance();
        try {
            if (!android.text.TextUtils.isEmpty(v6_1.getIMEI())) {
                v0_2.header("imei", v6_1.getIMEI());
            }
        } catch (Exception) {
            if (!android.text.TextUtils.isEmpty(v6_1.getPackageName())) {
                v0_2.header("package", v6_1.getPackageName());
            }
            if (!android.text.TextUtils.isEmpty(v6_1.getYunkeAppVersionName())) {
                v0_2.header("version", v6_1.getYunkeAppVersionName());
            }
            if (!p10.contains("/portaluser/phone/expire")) {
                if (!android.text.TextUtils.isEmpty(v2)) {
                    v0_2.header("token", v2);
                }
                if (!android.text.TextUtils.isEmpty(v1)) {
                    v0_2.header("userId", v1);
                }
            }
            v0_2.header("reqtime", new StringBuilder().append(v4).append("").toString());
            return v0_2;
        }
        if (!android.text.TextUtils.isEmpty(v3_0)) {
            v0_2.header("company", v3_0);
        }
        String v3_7 = new StringBuilder();
        if (!android.text.TextUtils.isEmpty(v6_1.getDeviceName())) {
            v3_7.append("").append(v6_1.getDeviceName()).append("_");
        }
        if (!android.text.TextUtils.isEmpty(v6_1.getSysTemDevice())) {
            v3_7.append("").append(v6_1.getSysTemDevice()).append("_");
        }
        if (!android.text.TextUtils.isEmpty(v6_1.getModel())) {
            v3_7.append("").append(v6_1.getModel()).append("_");
        }
        if (!android.text.TextUtils.isEmpty(v6_1.getRunningTime())) {
            v3_7.append("").append(v6_1.getRunningTime()).append("_");
        }
        v3_7.append("").append(v6_1.getAvailableSpace());
        v0_2.header("androidInfo", v3_7.toString());
        v0_2.header("phonetype", android.os.Build.MANUFACTURER.toLowerCase());
    }

    private static String getOkRequestUrl(String p2)
    {
        return new StringBuilder().append(com.yunke.shenlanvoice.http.GreenDaoUtils.getHttpUrl()).append(p2).toString();
    }

    private static String header(okhttp3.Request p2)
    {
        String v2_5 = p2.headers().toString();
        if (android.text.TextUtils.isEmpty(v2_5)) {
            return "";
        } else {
            return new StringBuilder().append("请求头：\n").append(v2_5).append("\n").toString();
        }
    }

    private static void insertErrorCode(String p0, String p1, String p2)
    {
        return;
    }

    private static void insertHttpError(com.yunke.shenlanvoice.model.BaseResponse p2, String p3)
    {
        if ((!p2.getCode().equals("10000")) && ((!p2.getCode().equals("200")) && ((!p2.getCode().equals("99999")) && ((!p2.getCode().equals("90001")) && ((!p2.getCode().equals("90002")) && ((!p2.getCode().equals("90003")) && ((!p2.getCode().equals("90005")) && ((!p2.getCode().equals("80001")) && ((!p2.getCode().equals("-1")) && ((!p2.getCode().equals("-2")) && ((!p2.getCode().equals("-3")) && ((!p2.getCode().equals("-4")) && ((!p2.getCode().equals("10005")) && ((!p2.getCode().equals("50001")) && ((!p2.getCode().equals("10300")) && ((!p2.getCode().equals("30002")) && ((!p2.getCode().equals("10200")) && ((!p2.getCode().equals("80002")) && ((!p2.getCode().equals("80003")) && ((!p2.getCode().equals("80005")) && ((!p2.getCode().equals("-9")) && ((!p2.getCode().equals("10301")) && (!p2.getCode().equals("10015")))))))))))))))))))))))) {
            com.yunke.shenlanvoice.http.RequestManager.insertErrorCode(p2.getCode(), p2.getMessage(), p3);
        }
        return;
    }

    private static boolean isRequestDomain(String p1, com.yunke.shenlanvoice.http.RequestListener p2)
    {
        if ((!android.text.TextUtils.isEmpty(p1)) && (p1.startsWith("http"))) {
            return 0;
        } else {
            if (p2 != null) {
                p2.onError("接口地址获取失败，请重新请求。");
            }
            return 1;
        }
    }

    static synthetic void lambda$okHttpRequest$0(okhttp3.Call p12, long p13, okhttp3.Request p15, String p16, java.util.Map p17, java.util.Map p18, String p19, okhttp3.Response[] p20, long[] p21, io.reactivex.rxjava3.core.ObservableEmitter p22)
    {
        com.yunke.shenlanvoice.http.RequestManager$1 v11 = new com.yunke.shenlanvoice.http.RequestManager$1;
        v11(p13, p15, p16, p17, p18, p19, p22, p20, p21);
        p12.enqueue(v11);
        return;
    }

    static synthetic void lambda$okHttpRequest$1(okhttp3.Request p11, String p12, java.util.Map p13, java.util.Map p14, long[] p15, String p16, okhttp3.Response[] p17, com.yunke.shenlanvoice.http.RequestListener p18, Object p19)
    {
        String v6 = com.yunke.shenlanvoice.http.RequestManager.bodyToString(p11, p12, p13, p14);
        if ((p15[0] / 1000) >= 300) {
            com.yunke.shenlanvoice.http.RequestManager.insertErrorCode("810005", "超时5分钟错误", p16);
        }
        if (p17[0] != null) {
            com.yunke.shenlanvoice.http.RequestManager.fifterConfigAndApp(p11, p17[0].code(), p15[0], p16, p17[0].header("encrypt"), v6, ((String) p19));
        }
        if (!((String) p19).startsWith("onError_")) {
            boolean v0_5 = ((com.yunke.shenlanvoice.model.BaseResponse) com.yunke.shenlanvoice.http.GsonUtils.object(((String) p19), com.yunke.shenlanvoice.model.BaseResponse));
            if (!v0_5) {
                if (p18 != null) {
                    p18.onError("");
                }
            } else {
                if (android.text.TextUtils.isEmpty(v0_5.getCode())) {
                    if (p18 != null) {
                        p18.onSuccess(((String) p19));
                    }
                } else {
                    if (!com.yunke.shenlanvoice.http.RequestManager.errorCodeResponse(v0_5)) {
                        if (p18 != null) {
                            p18.onSuccess(((String) p19));
                        }
                    } else {
                        com.yunke.shenlanvoice.http.RequestManager.exitDialogShow(v0_5);
                        if ((p16.contains("/phone/control/getPhoneConfByImei")) && (p18 != null)) {
                            p18.onSuccess(((String) p19));
                        }
                    }
                }
            }
        } else {
            if (p18 != null) {
                p18.onError(((String) p19).replace("onError_onResponse", "").replace("onError_onFailure", ""));
            }
        }
        return;
    }

    private static void loadPostString(android.content.Context p7, String p8, String p9, com.yunke.shenlanvoice.http.RequestListener p10)
    {
        String v2 = com.yunke.shenlanvoice.http.RequestManager.getOkRequestUrl(p9);
        if (!com.yunke.shenlanvoice.http.RequestManager.isRequestDomain(v2, p10)) {
            com.yunke.shenlanvoice.http.RequestManager.okHttpRequest(p7, p10, v2, com.yunke.shenlanvoice.http.RequestManager.getOkHeaders(v2, p8).post(com.yunke.shenlanvoice.http.RequestManager.createRequestBody(p8, v2)).build(), p8, 0, 0);
            return;
        } else {
            return;
        }
    }

    public static void loadString(android.content.Context p0, String p1, String p2, com.yunke.shenlanvoice.http.RequestListener p3)
    {
        com.yunke.shenlanvoice.http.RequestManager.loadPostString(p0, p1, p2, p3);
        return;
    }

    public static void loadString(android.content.Context p9, String p10, java.util.Map p11, String p12, com.yunke.shenlanvoice.http.RequestListener p13)
    {
        StringBuilder v12_1 = com.yunke.shenlanvoice.http.RequestManager.getOkRequestUrl(p12);
        if (!com.yunke.shenlanvoice.http.RequestManager.isRequestDomain(v12_1, p13)) {
            StringBuilder v0_1 = new StringBuilder(v12_1);
            if ((p11 != null) && (!p11.isEmpty())) {
                v0_1.append("?");
                StringBuilder v12_4 = p11.keySet().iterator();
                while (v12_4.hasNext()) {
                    int v1_6 = ((String) v12_4.next());
                    v0_1.append(v1_6).append("=").append(((String) p11.get(v1_6))).append("&");
                }
                v0_1 = new StringBuilder(v0_1.substring(0, (v0_1.length() - 1)));
            }
            StringBuilder v12_8 = com.yunke.shenlanvoice.http.RequestManager.getOkHeaders(v0_1.toString());
            int v1_3 = v12_8.get().build();
            if (p10.equals("post")) {
                v1_3 = v12_8.post(okhttp3.RequestBody.create(0, "")).build();
            }
            com.yunke.shenlanvoice.http.RequestManager.okHttpRequest(p9, p13, v0_1.toString(), v1_3, 0, p11, 0);
            return;
        } else {
            return;
        }
    }

    public static void loadString(android.content.Context p0, java.util.Map p1, java.util.Map p2, String p3, com.yunke.shenlanvoice.http.RequestListener p4)
    {
        com.yunke.shenlanvoice.http.RequestManager.uploadFile(p0, p1, p2, p3, p4);
        return;
    }

    public static void loadStringLog(android.content.Context p0, java.util.Map p1, java.util.Map p2, String p3, com.yunke.shenlanvoice.http.RequestListener p4)
    {
        com.yunke.shenlanvoice.http.RequestManager.uploadFileLog(p0, p1, p2, p3, p4);
        return;
    }

    private static void okHttpRequest(android.content.Context p15, com.yunke.shenlanvoice.http.RequestListener p16, String p17, okhttp3.Request p18, String p19, java.util.Map p20, java.util.Map p21)
    {
        okhttp3.Response[] v13 = new okhttp3.Response[1];
        long[] v0_2 = new long[1];
        com.yunke.shenlanvoice.http.RequestManager$$ExternalSyntheticLambda0 v14 = new com.yunke.shenlanvoice.http.RequestManager$$ExternalSyntheticLambda0;
        v14(com.yunke.shenlanvoice.http.RequestManager.getInstance().newCall(p18), System.currentTimeMillis(), p18, p19, p20, p21, p17, v13, v0_2);
        com.yunke.shenlanvoice.http.RequestManager$$ExternalSyntheticLambda1 v10_1 = new com.yunke.shenlanvoice.http.RequestManager$$ExternalSyntheticLambda1;
        v10_1(p18, p19, p20, p21, v0_2, p17, v13, p16);
        com.yunke.shenlanvoice.http.ObservableUtils.createMainThread(v14, v10_1);
        return;
    }

    private static void uploadFile(android.content.Context p7, java.util.Map p8, java.util.Map p9, String p10, com.yunke.shenlanvoice.http.RequestListener p11)
    {
        String v2 = com.yunke.shenlanvoice.http.RequestManager.getOkRequestUrl(p10);
        okhttp3.Request$Builder v10_1 = com.yunke.shenlanvoice.http.RequestManager.getOkHeaders(v2);
        android.content.Context v0_4 = new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM);
        v0_4.addFormDataPart("tmp", "tmp");
        if ((p8 != null) && (!p8.isEmpty())) {
            java.util.Iterator v1_2 = p8.keySet().iterator();
            while (v1_2.hasNext()) {
                String v3_6 = ((String) v1_2.next());
                String v4_5 = ((String) p8.get(v3_6));
                if (!android.text.TextUtils.isEmpty(v4_5)) {
                    v0_4.addFormDataPart(v3_6, v4_5);
                }
            }
        }
        if ((p9 != null) && (!p9.isEmpty())) {
            java.util.Iterator v1_5 = p9.keySet().iterator();
            while (v1_5.hasNext()) {
                String v3_4 = ((String) v1_5.next());
                String v4_2 = ((java.io.File) p9.get(v3_4));
                if (v4_2 != null) {
                    okhttp3.RequestBody v5_1 = v4_2.getName();
                    if (!android.text.TextUtils.isEmpty(v5_1)) {
                        v0_4.addFormDataPart(v3_4, v4_2.getName(), okhttp3.RequestBody.create(v4_2, okhttp3.MediaType.parse(v5_1.substring((v5_1.lastIndexOf(".") + 1)))));
                    }
                }
            }
        }
        com.yunke.shenlanvoice.http.RequestManager.okHttpRequest(p7, p11, v2, v10_1.post(v0_4.build()).build(), 0, p8, p9);
        return;
    }

    private static void uploadFileLog(android.content.Context p7, java.util.Map p8, java.util.Map p9, String p10, com.yunke.shenlanvoice.http.RequestListener p11)
    {
        String v2 = com.yunke.shenlanvoice.http.RequestManager.getOkRequestUrl(p10);
        okhttp3.Request$Builder v10_1 = com.yunke.shenlanvoice.http.RequestManager.getOkHeaders(v2);
        android.content.Context v0_4 = new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM);
        v0_4.addFormDataPart("tmp", "tmp");
        if ((p8 != null) && (!p8.isEmpty())) {
            java.util.Iterator v1_2 = p8.keySet().iterator();
            while (v1_2.hasNext()) {
                String v3_9 = ((String) v1_2.next());
                okhttp3.RequestBody v4_6 = ((String) p8.get(v3_9));
                if (!android.text.TextUtils.isEmpty(v4_6)) {
                    v0_4.addFormDataPart(v3_9, v4_6);
                }
            }
        }
        if ((p9 != null) && (!p9.isEmpty())) {
            java.util.Iterator v1_5 = p9.keySet().iterator();
            while (v1_5.hasNext()) {
                String v3_6 = ((java.io.File) p9.get(((String) v1_5.next())));
                if (v3_6 != null) {
                    okhttp3.RequestBody v4_1 = v3_6.getName();
                    if (!android.text.TextUtils.isEmpty(v4_1)) {
                        v0_4.addFormDataPart("images", v3_6.getName(), okhttp3.RequestBody.create(v3_6, okhttp3.MediaType.parse(v4_1.substring((v4_1.lastIndexOf(".") + 1)))));
                    }
                }
            }
        }
        com.yunke.shenlanvoice.http.RequestManager.okHttpRequest(p7, p11, v2, v10_1.post(v0_4.build()).build(), 0, p8, p9);
        return;
    }
}
