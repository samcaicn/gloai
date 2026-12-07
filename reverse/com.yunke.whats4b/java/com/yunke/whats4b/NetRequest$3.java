package com.yunke.whats4b;
 class NetRequest$3 implements okhttp3.Callback {
    final synthetic com.yunke.whats4b.NetRequest this$0;
    final synthetic android.content.Context val$context;
    final synthetic int val$count;
    final synthetic com.yunke.whats4b.database.DBManager val$dbManager;
    final synthetic String val$idno1;
    final synthetic android.os.Handler val$mHandler;
    final synthetic String val$token1;
    final synthetic java.io.File val$uploadVideo;
    final synthetic com.yunke.whats4b.bean.WhatsAppVideo val$video;

    NetRequest$3(com.yunke.whats4b.NetRequest p1, com.yunke.whats4b.bean.WhatsAppVideo p2, com.yunke.whats4b.database.DBManager p3, android.os.Handler p4, android.content.Context p5, java.io.File p6, int p7, String p8, String p9)
    {
        this.this$0 = p1;
        this.val$video = p2;
        this.val$dbManager = p3;
        this.val$mHandler = p4;
        this.val$context = p5;
        this.val$uploadVideo = p6;
        this.val$count = p7;
        this.val$token1 = p8;
        this.val$idno1 = p9;
        return;
    }

    static synthetic boolean lambda$onResponse$0(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    public void onFailure(okhttp3.Call p1, java.io.IOException p2)
    {
        return;
    }

    public void onResponse(okhttp3.Call p13, okhttp3.Response p14)
    {
        try {
            int v14_69 = p14.body().string();
        } catch (String v13_46) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5 caught > ").append(v13_46.toString()).toString(), v13_46);
            return;
        }
        if (!android.text.TextUtils.isEmpty(v14_69)) {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5 result:").append(v14_69).toString());
            int v4_16 = new org.json.JSONObject(v14_69);
            int v14_32 = v4_16.optString("code");
            int v4_17 = v4_16.optString("data");
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5: 校验结果1:").append(v4_17).append(":").toString());
            if (!v14_32.equals("10000")) {
                return;
            } else {
                if (!android.text.TextUtils.isEmpty(v4_17)) {
                    if (!"[]".equals(v4_17.replaceAll(" ", "").trim())) {
                        String v13_47 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.val$context, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppVideo whatsAppDomainUrl:").append(v13_47).toString());
                        String v13_50 = new StringBuilder().append(v13_47).append("WhatsAppUpload/uploadWhatsAppFiles").toString();
                        if (this.val$uploadVideo.exists()) {
                            if (this.val$uploadVideo.length() < 52428800) {
                                if (this.val$count > 3) {
                                    com.yunke.util.YunkeLog.v("NetRequest", "reach max upload count");
                                }
                                int v4_5 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("videos_").append(this.val$video.getKeyId()).append(".zip").toString());
                                if (v4_5.exists()) {
                                    if (!v4_5.isDirectory()) {
                                        String v13_5 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(this.val$context), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(this.val$context)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$3$5eLok1vIcUaWJmb5oxNNNaN89dk.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("token", this.val$token1).addHeader("userId", this.val$idno1).url(v13_50).post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("file", new StringBuilder().append("videos_").append(this.val$video.getKeyId()).append(".zip").toString(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), v4_5)).build()).build()).execute();
                                        if (v13_5.isSuccessful()) {
                                            String v13_7 = v13_5.body().string();
                                            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("upload video result：").append(v13_7).append(":").toString());
                                            if (!android.text.TextUtils.isEmpty(v13_7)) {
                                                if (!new org.json.JSONObject(v13_7).optString("code").equals("10000")) {
                                                    String v13_10 = this.val$mHandler;
                                                    if ((v13_10 == null) || (this.val$count > 4)) {
                                                        return;
                                                    } else {
                                                        v13_10.sendEmptyMessageDelayed(1012, 300000);
                                                        return;
                                                    }
                                                } else {
                                                    int v14_34 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("videos_").append(this.val$video.getKeyId()).append(".zip").toString());
                                                    if (v14_34.exists()) {
                                                        v14_34.delete();
                                                    }
                                                    this.val$dbManager.uploadWhatsAppVideoSuccess(this.val$video);
                                                    String v13_20 = this.val$mHandler;
                                                    if (v13_20 == null) {
                                                        com.yunke.util.YunkeLog.e("NetRequest", "upload failed. invalid handler ");
                                                        return;
                                                    } else {
                                                        v13_20.sendEmptyMessage(1011);
                                                        return;
                                                    }
                                                }
                                            } else {
                                                String v13_22 = this.val$mHandler;
                                                if ((v13_22 != null) && (this.val$count <= 4)) {
                                                    v13_22.sendEmptyMessageDelayed(1012, 300000);
                                                }
                                                return;
                                            }
                                        } else {
                                            com.yunke.util.YunkeLog.e("NetRequest", "uploadVideo 请求失败");
                                            String v13_24 = this.val$mHandler;
                                            if ((v13_24 != null) && (this.val$count <= 4)) {
                                                v13_24.sendEmptyMessageDelayed(1012, 300000);
                                            }
                                            return;
                                        }
                                    } else {
                                    }
                                }
                                return;
                            } else {
                                int v14_42 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("videos_").append(this.val$video.getKeyId()).append(".zip").toString());
                                if (v14_42.exists()) {
                                    v14_42.delete();
                                }
                                this.val$dbManager.uploadWhatsAppVideoSuccess(this.val$video);
                                String v13_34 = this.val$mHandler;
                                if (v13_34 != null) {
                                    v13_34.sendEmptyMessage(1011);
                                }
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                    }
                }
                com.yunke.util.YunkeLog.v("NetRequest", "NetRequest.uploadWhatsAppVideo existPostFileTypeMd5: 校验结果存在:");
                int v14_48 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("videos_").append(this.val$video.getKeyId()).append(".zip").toString());
                if (v14_48.exists()) {
                    v14_48.delete();
                }
                this.val$dbManager.uploadWhatsAppVideoSuccess(this.val$video);
                String v13_45 = this.val$mHandler;
                if (v13_45 == null) {
                    return;
                } else {
                    v13_45.sendEmptyMessage(1011);
                    return;
                }
            }
        } else {
            return;
        }
    }
}
