package com.yunke.whats4b;
 class NetRequest$2 implements okhttp3.Callback {
    final synthetic com.yunke.whats4b.NetRequest this$0;
    final synthetic android.content.Context val$context;
    final synthetic int val$count;
    final synthetic com.yunke.whats4b.database.DBManager val$dbManager;
    final synthetic String val$idno1;
    final synthetic android.os.Handler val$mHandler;
    final synthetic com.yunke.whats4b.bean.WhatsAppPicture val$pic;
    final synthetic String val$token1;

    NetRequest$2(com.yunke.whats4b.NetRequest p1, com.yunke.whats4b.bean.WhatsAppPicture p2, com.yunke.whats4b.database.DBManager p3, android.os.Handler p4, android.content.Context p5, int p6, String p7, String p8)
    {
        this.this$0 = p1;
        this.val$pic = p2;
        this.val$dbManager = p3;
        this.val$mHandler = p4;
        this.val$context = p5;
        this.val$count = p6;
        this.val$token1 = p7;
        this.val$idno1 = p8;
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
            int v14_60 = p14.body().string();
        } catch (String v13_36) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5 caught > ").append(v13_36.toString()).toString(), v13_36);
            return;
        }
        if (!android.text.TextUtils.isEmpty(v14_60)) {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5 result:").append(v14_60).toString());
            int v4_13 = new org.json.JSONObject(v14_60);
            int v14_31 = v4_13.optString("code");
            int v4_14 = v4_13.optString("data");
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5: 校验结果1:").append(v4_14).append(":").toString());
            if (!v14_31.equals("10000")) {
                return;
            } else {
                if (!android.text.TextUtils.isEmpty(v4_14)) {
                    if (!"[]".equals(v4_14.replaceAll(" ", "").trim())) {
                        String v13_37 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(this.val$context, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppPicture whatsAppDomainUrl:").append(v13_37).toString());
                        String v13_40 = new StringBuilder().append(v13_37).append("WhatsAppUpload/uploadWhatsAppFiles").toString();
                        if (this.val$count > 3) {
                            com.yunke.util.YunkeLog.v("NetRequest", "reach max upload count");
                        }
                        int v4_2 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("pictures_").append(this.val$pic.getKeyId()).append(".zip").toString());
                        if (v4_2.exists()) {
                            if (!v4_2.isDirectory()) {
                                String v13_5 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(this.val$context), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(this.val$context)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$2$YcKSNjncokOwALut5HW9a9doM5A.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("token", this.val$token1).addHeader("userId", this.val$idno1).url(v13_40).post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("file", new StringBuilder().append("pictures_").append(this.val$pic.getKeyId()).append(".zip").toString(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), v4_2)).build()).build()).execute();
                                if (v13_5.isSuccessful()) {
                                    String v13_7 = v13_5.body().string();
                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("upload picture result：").append(v13_7).append(":").toString());
                                    if (!android.text.TextUtils.isEmpty(v13_7)) {
                                        if (!new org.json.JSONObject(v13_7).optString("code").equals("10000")) {
                                            String v13_10 = this.val$mHandler;
                                            if ((v13_10 == null) || (this.val$count > 4)) {
                                                return;
                                            } else {
                                                v13_10.sendEmptyMessageDelayed(1206, 300000);
                                                return;
                                            }
                                        } else {
                                            int v14_30 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("pictures_").append(this.val$pic.getKeyId()).append(".zip").toString());
                                            if (v14_30.exists()) {
                                                v14_30.delete();
                                            }
                                            this.val$dbManager.uploadWhatsAppPictureSuccess(this.val$pic);
                                            String v13_20 = this.val$mHandler;
                                            if (v13_20 == null) {
                                                com.yunke.util.YunkeLog.e("NetRequest", "upload failed. invalid handler ");
                                                return;
                                            } else {
                                                v13_20.sendEmptyMessage(1205);
                                                return;
                                            }
                                        }
                                    } else {
                                        String v13_22 = this.val$mHandler;
                                        if ((v13_22 != null) && (this.val$count <= 4)) {
                                            v13_22.sendEmptyMessageDelayed(1206, 300000);
                                        }
                                        return;
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppPicture 请求失败");
                                    String v13_24 = this.val$mHandler;
                                    if ((v13_24 != null) && (this.val$count <= 4)) {
                                        v13_24.sendEmptyMessageDelayed(1206, 300000);
                                    }
                                    return;
                                }
                            } else {
                            }
                        }
                        return;
                    } else {
                    }
                }
                com.yunke.util.YunkeLog.v("NetRequest", "NetRequest.uploadWhatsAppPicture existPostFileTypeMd5: 校验结果存在:");
                int v14_39 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("pictures_").append(this.val$pic.getKeyId()).append(".zip").toString());
                if (v14_39.exists()) {
                    v14_39.delete();
                }
                this.val$dbManager.uploadWhatsAppPictureSuccess(this.val$pic);
                String v13_35 = this.val$mHandler;
                if (v13_35 == null) {
                    return;
                } else {
                    v13_35.sendEmptyMessage(1205);
                    return;
                }
            }
        } else {
            return;
        }
    }
}
