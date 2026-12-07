package com.yunke.whats4b;
public class NetRequest {
    private static final String TAG = "NetRequest";
    private static int TEST_UPLOAD_VOIP_FAIL_RETRY_INDEX = 1;
    public static String domainUrl = "";
    private static android.content.ContentResolver mContentResolver = None;
    private static android.os.Handler mHandler = None;
    private static android.os.Handler mHandler1 = None;
    private static android.os.Handler mHandler2 = None;
    static com.yunke.whats4b.NetRequest request = None;
    public static String serverURLDef = "http://qa.yunkecn.com/yunkeCellPhone/";
    private String companyno;
    private String idno;
    private android.content.Context mContext;
    private com.yunke.whats4b.database.DBManager mDBManager;
    private Object mIDNOLock;
    private String token;

    static NetRequest()
    {
        return;
    }

    private NetRequest()
    {
        this.mDBManager = 0;
        this.mIDNOLock = new Object();
        return;
    }

    synthetic NetRequest(com.yunke.whats4b.NetRequest$1 p1)
    {
        return;
    }

    static synthetic android.os.Bundle access$100(com.yunke.whats4b.NetRequest p0, android.content.Context p1)
    {
        return p0.requestStsAuthentication(p1);
    }

    private void checkVoiceResponse(com.yunke.whats4b.database.DBManager p5, String p6)
    {
        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload NetRequest.checkVoiceResponse:response=").append(p6).toString());
        StringBuilder v0_3 = new org.json.JSONObject(p6);
        int v6_2 = v0_3.optString("code");
        StringBuilder v0_4 = v0_3.optString("data");
        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload NetRequest.checkVoiceResponse:res_code=").append(v6_2).append(" res_data=").append(v0_4).toString());
        if (!v6_2.equals("10000")) {
            throw new Exception(new StringBuilder().append("weixin upload: NetRequest.uploadVoice: response code failed ").append(v6_2).toString());
        } else {
            p5.uploadQQVoiceSuccess(com.yunke.whats4b.util.YunkeUtil.parseVoiceResponseFromJson(v0_4));
            Exception v5_3 = com.yunke.whats4b.NetRequest.mHandler;
            if (v5_3 != null) {
                v5_3.sendEmptyMessage(1010);
            }
            return;
        }
    }

    private boolean existPostFileTypeMd5(java.io.File p8, String p9, int p10, String p11, android.content.Context p12)
    {
        try {
            String v3_1 = new org.json.JSONArray();
            String v4_6 = new org.json.JSONObject();
            v4_6.put("accountId", p11);
            v4_6.put("msgUid", p9);
            v4_6.put("md5", com.yunke.whats4b.util.MD5Utils.getFileMD5String(p8));
            v4_6.put("filename", p8.getName());
            v4_6.put("type", p10);
            v3_1.put(v4_6);
            String v4_1 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p12, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("existPostFileTypeMd5 whatsAppDomainUrl:").append(v4_1).toString());
            String v4_4 = new StringBuilder().append(v4_1).append("WhatsAppUpload/checkWhatsAppFiles").toString();
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload existPostFileTypeMd5111:").append(v3_1.toString()).toString());
            String v12_1 = this.post(v4_4, v3_1, p12);
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload existPostFileTypeMd5: 校验结果文件名:").append(p8.getName()).append(" accountId=").append(p11).append(" msgUid=").append(p9).append(" md5=").append(com.yunke.whats4b.util.MD5Utils.getFileMD5String(p8)).append(" type=").append(p10).append(", 结果: ").append(v12_1).toString());
        } catch (int v8_9) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.existPostFileTypeMd5: caught > ").append(v8_9.toString()).toString(), v8_9);
            return 0;
        }
        if (!android.text.TextUtils.isEmpty(v12_1)) {
            int v8_2 = new org.json.JSONObject(v12_1);
            String v9_2 = v8_2.optString("code");
            int v8_3 = v8_2.optString("data");
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload existPostFileTypeMd5: 校验结果1:").append(v8_3).append(":").toString());
            if ((!v9_2.equals("10000")) || ((!android.text.TextUtils.isEmpty(v8_3)) && (!"[]".equals(v8_3.replaceAll(" ", "").trim())))) {
                return 0;
            } else {
                com.yunke.util.YunkeLog.v("NetRequest", "weixin upload existPostFileTypeMd5: 校验结果存在:");
                return 1;
            }
        } else {
            return 0;
        }
    }

    private String getDomainUrl(android.content.Context p11)
    {
        Exception v2_0 = "";
        try {
            android.database.Cursor v3 = p11.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.domain/domain"), 0, 0, 0, 0);
        } catch (Exception v11_2) {
            com.yunke.util.YunkeLog.e("NetRequest", "getDomainUrl: caught exception. ", v11_2);
            if (v3 == null) {
                return v2_0;
            } else {
                v3.close();
                return v2_0;
            }
        } catch (Exception v11_3) {
            if (v3 != null) {
                try {
                    v3.close();
                } catch (Exception v2_1) {
                    com.yunke.util.YunkeLog.e("NetRequest", "getDomainUrl: close cursor caught exception. ", v2_1);
                }
            }
            throw v11_3;
        } catch (Exception v11_7) {
            com.yunke.util.YunkeLog.e("NetRequest", "getDomainUrl: close cursor caught exception. ", v11_7);
            return v2_0;
        }
        if ((v3 != null) && (v3.moveToNext())) {
            v2_0 = v3.getString(v3.getColumnIndex("url"));
        }
        if (v3 == null) {
            return v2_0;
        } else {
            v3.close();
            return v2_0;
        }
    }

    private String getEndpoint(android.content.Context p4, int p5)
    {
        String v4_2;
        if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p4)) {
            v4_2 = com.yunke.whats4b.NetRequest.getServerUrl(p4);
        } else {
            String v4_9 = this.getDomainUrl(p4);
            com.yunke.whats4b.NetRequest.domainUrl = v4_9;
            if (!android.text.TextUtils.isEmpty(v4_9)) {
                v4_2 = com.yunke.whats4b.NetRequest.domainUrl;
            } else {
                com.yunke.util.YunkeLog.e("NetRequest", "upload picture url is null");
                return 0;
            }
        }
        if (!v4_2.endsWith("/")) {
            v4_2 = new StringBuilder().append(v4_2).append("/").toString();
        }
        if (p5 == 1) {
            v4_2 = new StringBuilder().append(v4_2).append("ossSts/getPutObjToken").toString();
        } else {
            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.getEndpoint: invalid type.");
        }
        return v4_2;
    }

    public static com.yunke.whats4b.NetRequest getNetRequest()
    {
        return com.yunke.whats4b.NetRequest$NetRequestInstance.access$000();
    }

    public static com.yunke.whats4b.NetRequest getNetRequest(android.os.Handler p1)
    {
        if ((p1 != null) && (com.yunke.whats4b.NetRequest.mHandler == null)) {
            com.yunke.whats4b.NetRequest.mHandler = p1;
        }
        return com.yunke.whats4b.NetRequest$NetRequestInstance.access$000();
    }

    public static String getServerUrl(android.content.Context p2)
    {
        String v2_3 = com.yunke.whats4b.util.YunkeUtil.getConfigStringValue("SERVER_URL_CONFIG", p2, com.yunke.whats4b.NetRequest.serverURLDef);
        if (!v2_3.endsWith("/")) {
            v2_3 = new StringBuilder().append(v2_3).append("/").toString();
        }
        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("getServerUrl: serverURL=").append(v2_3).toString());
        return v2_3;
    }

    private com.yunke.whats4b.database.DBManager getmDBManager(android.content.Context p2)
    {
        if (this.mDBManager == null) {
            this.mDBManager = com.yunke.whats4b.database.DBManager.getInstance(p2);
        }
        return this.mDBManager;
    }

    static synthetic boolean lambda$checkProductStatus$8(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$requestDomainUrl$6(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$test$7(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadVoice$3(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppFile$0(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppHead$5(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppMessage$4(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppPicture$1(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    static synthetic boolean lambda$uploadWhatsAppVideo$2(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    private String post(String p9, org.json.JSONArray p10, android.content.Context p11)
    {
        try {
            java.net.HttpURLConnection v3_3 = new java.net.URL(p9);
            Exception v9_13 = p10.toString().getBytes();
            Exception v10_4 = 0;
            try {
                int v6_2;
                String v11_20;
                String v11_19 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p11);
            } catch (Exception v9_5) {
                java.net.HttpURLConnection v3_2 = 0;
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught1 >").append(v9_5.toString()).toString(), v9_5);
                if (v10_4 != null) {
                    try {
                        v10_4.close();
                    } catch (Exception v9_6) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught2 >").append(v9_6.toString()).toString(), v9_6);
                    }
                }
                if (v3_2 == null) {
                    return "";
                } else {
                    v3_2.disconnect();
                    return "";
                }
            } catch (Exception v9_4) {
                v3_2 = 0;
                if (v10_4 != null) {
                    try {
                        v10_4.close();
                    } catch (Exception v10_5) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught2 >").append(v10_5.toString()).toString(), v10_5);
                    }
                }
                if (v3_2 != null) {
                    v3_2.disconnect();
                }
                throw v9_4;
            } catch (Exception v9_4) {
            }
            if ((v11_19 == null) || (v11_19.length < 3)) {
                v11_20 = "";
                v6_2 = "";
            } else {
                v6_2 = v11_19[0];
                v11_20 = v11_19[1];
            }
            v3_2 = ((java.net.HttpURLConnection) v3_3.openConnection());
            try {
                v3_2.setDoOutput(1);
                v3_2.setUseCaches(0);
                v3_2.setFixedLengthStreamingMode(v9_13.length);
                v3_2.setRequestMethod("POST");
                v3_2.setRequestProperty("userId", v6_2);
                v3_2.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
                v3_2.setRequestProperty("token", v11_20);
                String v11_22 = new java.io.DataOutputStream(v3_2.getOutputStream());
                try {
                    v11_22.write(v9_13);
                    v11_22.flush();
                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: status=").append(v3_2.getResponseCode()).toString());
                    Exception v9_11 = v3_2.getInputStream();
                } catch (Exception v9_5) {
                    v10_4 = v11_22;
                } catch (Exception v9_4) {
                    v10_4 = v11_22;
                }
                if (v9_11 == null) {
                    com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.post: invalid input stream.");
                    try {
                        v11_22.close();
                    } catch (Exception v9_14) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught2 >").append(v9_14.toString()).toString(), v9_14);
                    }
                    if (v3_2 == null) {
                        return "";
                    } else {
                    }
                } else {
                    Exception v10_23 = new StringBuffer();
                    java.io.InputStreamReader v4_11 = new java.io.InputStreamReader(v9_11, "UTF-8");
                    Exception v9_2 = new char[1024];
                    while(true) {
                        int v6_0 = v4_11.read(v9_2);
                        if (v6_0 <= 0) {
                            break;
                        }
                        v10_23.append(v9_2, 0, v6_0);
                    }
                    Exception v9_3 = v10_23.toString();
                    try {
                        v11_22.close();
                    } catch (Exception v10_1) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught2 >").append(v10_1.toString()).toString(), v10_1);
                    }
                    if (v3_2 != null) {
                        v3_2.disconnect();
                    }
                    return v9_3;
                }
            } catch (Exception v9_5) {
            }
        } catch (Exception v9_1) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.post: caught >").append(v9_1.toString()).toString(), v9_1);
            return "";
        }
    }

    private android.os.Bundle requestStsAuthentication(android.content.Context p15)
    {
        if (com.yunke.whats4b.NetRequest.mContentResolver == null) {
            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: the content provider is invalid, reset it. ");
            this.setContentResolver(p15.getContentResolver());
        }
        Exception v15_17;
        String v7_3 = this.getEndpoint(p15, 1);
        Exception v15_13 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p15);
        String v8_0 = "";
        if ((v15_13 == null) || (v15_13.length < 3)) {
            v15_17 = "";
        } else {
            v8_0 = v15_13[0];
            v15_17 = v15_13[1];
        }
        int v10_0 = 0;
        try {
            try {
                int v11_4 = ((java.net.HttpURLConnection) new java.net.URL(v7_3).openConnection());
                try {
                    v11_4.setDoInput(1);
                    v11_4.setDoOutput(0);
                    v11_4.setUseCaches(0);
                    v11_4.setRequestMethod("POST");
                    v11_4.setRequestProperty("userId", v8_0);
                    v11_4.setRequestProperty("token", v15_17);
                    v11_4.setRequestProperty("Connection", "Keep-Alive");
                    v11_4.setRequestProperty("Charset", "UTF-8");
                    v11_4.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    v11_4.connect();
                    String v5_18 = v11_4.getResponseCode();
                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestStsAuthentication: status=").append(v5_18).append(" userid=").append(v8_0).append(" token=").append(v15_17).append(" endpoint=").append(v7_3).toString());
                } catch (Exception v15_14) {
                    com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: caught exception -> ", v15_14);
                    if (v11_4 != 0) {
                        try {
                            v11_4.disconnect();
                        } catch (Exception v15_16) {
                            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: close connection caught exception -> ", v15_16);
                        }
                    }
                    return 0;
                }
                if (v5_18 != 200) {
                    if (v11_4 != 0) {
                        try {
                            v11_4.disconnect();
                        } catch (Exception v15_24) {
                            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: close connection caught exception -> ", v15_24);
                        }
                    }
                    return 0;
                } else {
                    Exception v15_1 = v11_4.getInputStream();
                    String v5_1 = new StringBuffer();
                    String v7_1 = new java.io.InputStreamReader(v15_1, "UTF-8");
                    Exception v15_3 = new char[1024];
                    while(true) {
                        org.json.JSONObject v2_0 = v7_1.read(v15_3);
                        if (v2_0 <= null) {
                            break;
                        }
                        v5_1.append(v15_3, 0, v2_0);
                    }
                    org.json.JSONObject v2_2 = new org.json.JSONObject(v5_1.toString());
                    Exception v15_6 = v2_2.optString("code");
                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestStsAuthentication: res_code=").append(v15_6).toString());
                    if (!v15_6.equals("10000")) {
                        if (v11_4 != 0) {
                            try {
                                v11_4.disconnect();
                            } catch (Exception v15_8) {
                                com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: close connection caught exception -> ", v15_8);
                            }
                        }
                        return 0;
                    } else {
                        Exception v15_10 = v2_2.optString("data");
                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestStsAuthentication: data=").append(v15_10).toString());
                        org.json.JSONObject v2_9 = new org.json.JSONObject(v15_10);
                        Exception v15_12 = new android.os.Bundle();
                        v15_12.putString("accessKeyId", v2_9.getString("accessKeyId"));
                        v15_12.putString("accessKeySecret", v2_9.getString("accessKeySecret"));
                        v15_12.putString("token", v2_9.getString("token"));
                        if (v11_4 != 0) {
                            try {
                                v11_4.disconnect();
                            } catch (Exception v0_2) {
                                com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: close connection caught exception -> ", v0_2);
                            }
                        }
                        return v15_12;
                    }
                }
            } catch (Exception v15_14) {
                v11_4 = 0;
            } catch (Exception v15_15) {
                if (v10_0 != 0) {
                    try {
                        v10_0.disconnect();
                    } catch (Exception v0_4) {
                        com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestStsAuthentication: close connection caught exception -> ", v0_4);
                    }
                }
                throw v15_15;
            } catch (Exception v15_15) {
                v10_0 = v11_4;
            }
        } catch (Exception v15_18) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestStsAuthentication: caught > ").append(v15_18.toString()).toString(), v15_18);
            return 0;
        }
    }

    private void sendVoiceReuploadMsg(int p4)
    {
        if ((p4 < 3) && (com.yunke.whats4b.NetRequest.mHandler != null)) {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadVoice send retry msg 1009 count=").append(p4).toString());
            com.yunke.whats4b.NetRequest.mHandler.sendEmptyMessageDelayed(1009, 300000);
        }
        return;
    }

    public boolean checkOSSUploadFileExist(String p7, String p8, int p9, String p10, android.content.Context p11, String p12)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            return this.existPostFileTypeMd5(new java.io.File(p7), p8, p9, p10, p11);
        } else {
            com.yunke.util.YunkeLog.e(p12, "sip call intercept: NetRequest.checkOSSUploadFileExist: invalid file path name.");
            return 0;
        }
    }

    public boolean checkOSSUploadMyDBCallExist(String p14, android.content.Context p15)
    {
        if (!android.text.TextUtils.isEmpty(p14)) {
            String v3_5 = 0;
            try {
                String v7_8;
                java.io.InputStreamReader v6_11 = new StringBuilder().append("fileName=").append(java.net.URLEncoder.encode(p14, "UTF-8")).toString();
            } catch (Exception v14_1) {
                java.net.HttpURLConnection v8_0 = 0;
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: caught exception. ", v14_1);
                if (v3_5 != null) {
                    try {
                        v3_5.close();
                    } catch (Exception v14_22) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: close output stream caught exception. ", v14_22);
                    }
                }
                if (v8_0 == null) {
                    return 0;
                } else {
                    v8_0.disconnect();
                    return 0;
                }
            } catch (Exception v14_20) {
                v8_0 = 0;
                if (v3_5 != null) {
                    try {
                        v3_5.close();
                    } catch (Exception v15_7) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: close output stream caught exception. ", v15_7);
                    }
                }
                if (v8_0 != null) {
                    try {
                        v8_0.disconnect();
                    } catch (Exception v15_8) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: NetRequest.checkOSSUploadMyDBCallExist: disconnect caught exception. ", v15_8);
                    }
                }
                throw v14_20;
            } catch (Exception v14_20) {
            } catch (Exception v14_23) {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: NetRequest.checkOSSUploadMyDBCallExist: disconnect caught exception. ", v14_23);
                return 0;
            }
            if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p15)) {
                String v7_3 = com.yunke.whats4b.NetRequest.getServerUrl(p15);
                if (!v7_3.endsWith("/")) {
                    v7_3 = new StringBuilder().append(v7_3).append("/").toString();
                }
                v7_8 = new StringBuilder().append(v7_3).append("wechat/uploadWeChatVoiceOSSFileExist").toString();
            } else {
                String v7_9 = this.getDomainUrl(p15);
                com.yunke.whats4b.NetRequest.domainUrl = v7_9;
                if (!android.text.TextUtils.isEmpty(v7_9)) {
                    if (!com.yunke.whats4b.NetRequest.domainUrl.endsWith("/")) {
                        com.yunke.whats4b.NetRequest.domainUrl = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/").toString();
                    }
                    v7_8 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("wechat/uploadWeChatVoiceOSSFileExist").toString();
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", "weixin upload NetRequest.checkOSSUploadMyDBCallExist: domain url is null");
                    return 0;
                }
            }
            v8_0 = ((java.net.HttpURLConnection) new java.net.URL(v7_8).openConnection());
            try {
                Exception v15_10;
                v8_0.setDoOutput(1);
                v8_0.setDoInput(1);
                v8_0.setUseCaches(0);
                Exception v15_9 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p15);
                String v10_4 = "";
            } catch (Exception v14_1) {
            }
            if ((v15_9 == null) || (v15_9.length < 3)) {
                v15_10 = "";
            } else {
                v10_4 = v15_9[0];
                v15_10 = v15_9[1];
            }
            v8_0.setRequestMethod("POST");
            v8_0.setRequestProperty("userId", v10_4);
            v8_0.setRequestProperty("token", v15_10);
            v8_0.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            Exception v15_3 = new java.io.DataOutputStream(v8_0.getOutputStream());
            try {
                v15_3.writeBytes(v6_11);
                v15_3.flush();
                v8_0.connect();
                String v3_0 = v8_0.getResponseCode();
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept NetRequest.checkOSSUploadMyDBCallExist: status=").append(v3_0).append(" fileName=").append(p14).append(" endpoint=").append(v7_8).toString());
            } catch (Exception v14_1) {
                v3_5 = v15_3;
            } catch (Exception v14_20) {
                v3_5 = v15_3;
            }
            if (v3_0 != 200) {
                try {
                    v15_3.close();
                } catch (Exception v14_7) {
                    com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: close output stream caught exception. ", v14_7);
                }
                if (v8_0 == null) {
                    return 0;
                } else {
                    v8_0.disconnect();
                    return 0;
                }
            } else {
                Exception v14_8 = v8_0.getInputStream();
                String v3_2 = new StringBuffer();
                java.io.InputStreamReader v6_9 = new java.io.InputStreamReader(v14_8, "UTF-8");
                Exception v14_10 = new char[1024];
                while(true) {
                    String v0_1 = v6_9.read(v14_10);
                    if (v0_1 <= null) {
                        break;
                    }
                    v3_2.append(v14_10, 0, v0_1);
                }
                Exception v14_11 = v3_2.toString();
                com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept NetRequest.checkOSSUploadMyDBCallExist: response=").append(v14_11).toString());
                String v0_8 = new org.json.JSONObject(v14_11);
                if (!v0_8.optString("code").equals("10000")) {
                    try {
                        v15_3.close();
                    } catch (Exception v14_15) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: close output stream caught exception. ", v14_15);
                    }
                    if (v8_0 != null) {
                        try {
                            v8_0.disconnect();
                        } catch (Exception v14_16) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: NetRequest.checkOSSUploadMyDBCallExist: disconnect caught exception. ", v14_16);
                        }
                    }
                    return 0;
                } else {
                    Exception v14_19 = v0_8.optString("data").equals("70001");
                    try {
                        v15_3.close();
                    } catch (Exception v15_4) {
                        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept NetRequest.checkOSSUploadMyDBCallExist: close output stream caught exception. ", v15_4);
                    }
                    if (v8_0 != null) {
                        try {
                            v8_0.disconnect();
                        } catch (Exception v15_5) {
                            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: NetRequest.checkOSSUploadMyDBCallExist: disconnect caught exception. ", v15_5);
                        }
                    }
                    return v14_19;
                }
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "weixin upload NetRequest.checkOSSUploadMyDBCallExist: invalid file name.");
            return 0;
        }
    }

    public declared_synchronized void checkProductStatus(android.content.Context p10, android.os.Handler p11)
    {
        try {
            com.yunke.util.YunkeLog.v("NetRequest", "checkProductStatus");
        } catch (Throwable v10_1) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("checkProductStatus caught > ").append(v10_1.toString()).toString(), v10_1);
            return;
        } catch (Throwable v10_2) {
            throw v10_2;
        }
        if (com.yunke.whats4b.util.YunkeUtil.isNetworkAvailable(p10)) {
            okhttp3.Call v0_13 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p10), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p10)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$y9_ADPPoedCvjJ7a-pb6AxMc8f0.INSTANCE).build();
            okhttp3.RequestBody v2_5 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p10);
            String v3_2 = "";
            String v4_1 = "";
            if ((v2_5 != null) && (v2_5.length >= 3)) {
                v3_2 = v2_5[0];
                v4_1 = v2_5[1];
            }
            if (!android.text.TextUtils.isEmpty(v3_2)) {
                if (!android.text.TextUtils.isEmpty(v4_1)) {
                    com.yunke.whats4b.NetRequest$6 v1_7 = com.yunke.whats4b.util.YunkeUtil.getIMEI(p10);
                    okhttp3.RequestBody v2_7 = okhttp3.MediaType.parse("application/json; charset=utf-8");
                    String v5_1 = "";
                    if (com.yunke.util.YunkeSwitch.DOMAIN_URL_ENABLED) {
                        String v5_2 = this.getDomainUrl(p10);
                        com.yunke.whats4b.NetRequest.domainUrl = v5_2;
                        if (!android.text.TextUtils.isEmpty(v5_2)) {
                            v5_1 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("phone/control/getProductStatus").toString();
                        } else {
                            return;
                        }
                    }
                    String v6_5 = new org.json.JSONObject();
                    v6_5.put("appSwitchCode", "upload_WhatsAppBusiness");
                    v0_13.newCall(new okhttp3.Request$Builder().addHeader("imei", v1_7).addHeader("userId", v3_2).addHeader("token", v4_1).url(v5_1).post(okhttp3.RequestBody.create(v2_7, v6_5.toString())).build()).enqueue(new com.yunke.whats4b.NetRequest$6(this, p10, p11));
                    return;
                } else {
                }
            }
            return;
        } else {
            return;
        }
    }

    public android.os.Handler getHandler1(android.os.Handler p1)
    {
        if (p1 != null) {
            com.yunke.whats4b.NetRequest.mHandler1 = p1;
        }
        return com.yunke.whats4b.NetRequest.mHandler1;
    }

    public android.os.Handler getHandler2(android.os.Handler p1)
    {
        if (p1 != null) {
            com.yunke.whats4b.NetRequest.mHandler2 = p1;
        }
        return com.yunke.whats4b.NetRequest.mHandler2;
    }

    public String getOSSUploadMyDBCallCallbackEndpoint(android.content.Context p4, String p5)
    {
        String v4_6;
        if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p4)) {
            String v4_3 = com.yunke.whats4b.NetRequest.getServerUrl(p4);
            if (!v4_3.endsWith("/")) {
                v4_3 = new StringBuilder().append(v4_3).append("/").toString();
            }
            v4_6 = new StringBuilder().append(v4_3).append("wechat/uploadWeChatVoiceOSSCallBack").toString();
        } else {
            String v4_7 = this.getDomainUrl(p4);
            com.yunke.whats4b.NetRequest.domainUrl = v4_7;
            if (!android.text.TextUtils.isEmpty(v4_7)) {
                if (!com.yunke.whats4b.NetRequest.domainUrl.endsWith("/")) {
                    com.yunke.whats4b.NetRequest.domainUrl = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/").toString();
                }
                v4_6 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("wechat/uploadWeChatVoiceOSSCallBack").toString();
            } else {
                com.yunke.util.YunkeLog.e(p5, "sip call intercept NetRequest.getOSSUploadMyDBCallCallbackEndpoint: domain url is null");
                return "";
            }
        }
        return v4_6;
    }

    public String getidno(android.content.Context p9)
    {
        try {
            String v1_1 = p9.getContentResolver();
        } catch (String v9_5) {
            throw v9_5;
        }
        if (com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL != null) {
            String v9_1 = v1_1.query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
            if (v9_1 != null) {
                if (v9_1.getCount() != 0) {
                    if (v9_1.moveToNext()) {
                        this.idno = v9_1.getString(v9_1.getColumnIndex("ID"));
                        v9_1.close();
                    }
                } else {
                    v9_1.close();
                    return 0;
                }
            }
            return this.idno;
        } else {
            com.yunke.util.YunkeLog.e("NetRequest", "getidno LOGIN_MODEL is null");
            return 0;
        }
    }

    public String gettoken(android.content.Context p10)
    {
        String v0_0 = p10.getContentResolver();
        if (com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL != null) {
            try {
                String v10_1 = v0_0.query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
            } catch (String v10_4) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("gettoken caught >").append(v10_4.toString()).toString(), v10_4);
                return 0;
            }
            if (v10_1 != null) {
                if (v10_1.getCount() != 0) {
                    if (v10_1.moveToNext()) {
                        this.token = v10_1.getString(v10_1.getColumnIndex("TOKEN"));
                        v10_1.close();
                    }
                } else {
                    v10_1.close();
                    return 0;
                }
            }
            return this.token;
        } else {
            com.yunke.util.YunkeLog.e("NetRequest", "gettoken LOGIN_MODEL is null");
            return 0;
        }
    }

    public boolean isNetAvilible(android.content.Context p2)
    {
        int v2_5 = ((android.net.ConnectivityManager) p2.getSystemService("connectivity")).getActiveNetworkInfo();
        if ((v2_5 == 0) || (!v2_5.isAvailable())) {
            return 0;
        } else {
            return 1;
        }
    }

    public String ossUploadFileCallback(android.content.Context p22, String p23, String p24, String p25, String p26, String p27)
    {
        if (p22 != null) {
            if (!android.text.TextUtils.isEmpty(p23)) {
                if (!android.text.TextUtils.isEmpty(p24)) {
                    if (!android.text.TextUtils.isEmpty(p26)) {
                        java.net.HttpURLConnection v9_11 = com.yunke.whats4b.util.FileUtil.readOSSUploadFileCheckExistInfo(p26, p27);
                        if (v9_11 != null) {
                            try {
                                int v18;
                                String v14_1;
                                int v6_9;
                                String v11_16 = ((String) v9_11.get("mydb.upload.para.msgsvrid"));
                                String v12_4 = ((String) v9_11.get("mydb.upload.para.check_exit_file_type"));
                                java.net.HttpURLConnection v9_13 = ((String) v9_11.get("mydb.upload.para.check_exit_wechat_id"));
                                String v13_1 = com.yunke.whats4b.util.FileUtil.parseFileName(p26);
                                String v14_0 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p22);
                                try {
                                    if (v14_0 == null) {
                                        v18 = "sip call intercept: NetRequest.ossUploadFileCallback: disconnect caught exception. ";
                                        v6_9 = "";
                                        v14_1 = "";
                                    } else {
                                        try {
                                            v18 = "sip call intercept: NetRequest.ossUploadFileCallback: disconnect caught exception. ";
                                        } catch (String v0_3) {
                                            java.io.DataOutputStream v10_9 = 0;
                                            java.net.HttpURLConnection v17 = 0;
                                            int v7_13 = 3;
                                            int v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                            try {
                                                com.yunke.util.YunkeLog.e(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: caught exception. ").append(p23).toString(), v0_3);
                                            } catch (String v0_48) {
                                                Exception v3_0 = v0_48;
                                                if (v10_9 != null) {
                                                    try {
                                                        v10_9.close();
                                                    } catch (String v0_49) {
                                                        com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v6_0).append(p23).toString(), v0_49);
                                                    }
                                                }
                                                if (v17 != null) {
                                                    try {
                                                        v17.disconnect();
                                                    } catch (String v0_55) {
                                                        com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v7_13).append(p23).toString(), v0_55);
                                                    }
                                                }
                                                throw v3_0;
                                            }
                                            if (v10_9 != null) {
                                                try {
                                                    v10_9.close();
                                                } catch (String v0_61) {
                                                    com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v6_0).append(p23).toString(), v0_61);
                                                }
                                            }
                                            if (v17 != null) {
                                                try {
                                                    v17.disconnect();
                                                } catch (String v0_67) {
                                                    com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v7_13).append(p23).toString(), v0_67);
                                                }
                                            }
                                            return "-1";
                                        } catch (String v0_78) {
                                            v3_0 = v0_78;
                                            v10_9 = 0;
                                            v17 = 0;
                                            v7_13 = 3;
                                            v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                        }
                                        if (v14_0.length < 3) {
                                        } else {
                                            try {
                                                v14_1 = v14_0[1];
                                                v6_9 = v14_0[0];
                                            } catch (String v0_79) {
                                                v3_0 = v0_79;
                                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                v7_13 = "sip call intercept: NetRequest.ossUploadFileCallback: disconnect caught exception. ";
                                                v10_9 = 0;
                                                v17 = 0;
                                            }
                                        }
                                    }
                                    try {
                                        org.json.JSONObject v15_2 = new org.json.JSONObject();
                                        v15_2.put("md5", p24);
                                        v15_2.put("objName", p23);
                                        v15_2.put("userId", v6_9);
                                        java.io.DataOutputStream v10_18 = new org.json.JSONObject();
                                        try {
                                            int v7_12;
                                            v10_18.put("wechatId", v9_13);
                                            v10_18.put("msgSvrId", v11_16);
                                            v10_18.put("filename", v13_1);
                                            v10_18.put("type", v12_4);
                                            v15_2.put("fileInfo", v10_18.toString());
                                            com.yunke.util.YunkeLog.v(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: content=").append(v15_2.toString()).toString());
                                            try {
                                                if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p22)) {
                                                    int v7_7 = com.yunke.whats4b.NetRequest.getServerUrl(p22);
                                                    if (!v7_7.endsWith("/")) {
                                                        v7_7 = new StringBuilder().append(v7_7).append("/").toString();
                                                    }
                                                    v7_12 = new StringBuilder().append(v7_7).append("wechat/callback/upfile").toString();
                                                } else {
                                                    int v7_14 = this.getDomainUrl(p22);
                                                    com.yunke.whats4b.NetRequest.domainUrl = v7_14;
                                                    if (!android.text.TextUtils.isEmpty(v7_14)) {
                                                        if (!com.yunke.whats4b.NetRequest.domainUrl.endsWith("/")) {
                                                            com.yunke.whats4b.NetRequest.domainUrl = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/").toString();
                                                        }
                                                        v7_12 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("wechat/callback/upfile").toString();
                                                    } else {
                                                        com.yunke.util.YunkeLog.e(p27, "sip call intercept NetRequest.ossUploadFileCallback: domain url is null");
                                                        return "-1";
                                                    }
                                                }
                                            } catch (String v0_47) {
                                                v3_0 = v0_47;
                                                v7_13 = v18;
                                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                            }
                                            java.net.HttpURLConnection v9_10 = ((java.net.HttpURLConnection) new java.net.URL(v7_12).openConnection());
                                            try {
                                                v9_10.setDoOutput(1);
                                                v9_10.setUseCaches(0);
                                                v9_10.setRequestMethod("POST");
                                                v9_10.setRequestProperty("userId", v6_9);
                                                v9_10.setRequestProperty("token", v14_1);
                                                v9_10.setRequestProperty("Content-Type", "application/json;charset=utf-8");
                                                java.io.DataOutputStream v5_3 = new java.io.DataOutputStream(v9_10.getOutputStream());
                                                try {
                                                    v5_3.write(v15_2.toString().getBytes("UTF-8"));
                                                    v5_3.flush();
                                                    v9_10.connect();
                                                    java.io.DataOutputStream v10_12 = v9_10.getResponseCode();
                                                    com.yunke.util.YunkeLog.v(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: status=").append(v10_12).append(" objName=").append(p23).append(" md5=").append(p24).append(" type=").append(p25).append(" endpoint=").append(v7_12).append(" user id=").append(v6_9).append(" token=").append(v14_1).toString());
                                                } catch (String v0_3) {
                                                    v7_13 = v18;
                                                    v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                    v10_9 = v5_3;
                                                    v17 = v9_10;
                                                } catch (String v0_32) {
                                                    v7_13 = v18;
                                                    v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                    v3_0 = v0_32;
                                                    v10_9 = v5_3;
                                                    v17 = v9_10;
                                                }
                                                if (v10_12 != 200) {
                                                    int v7_28 = v18;
                                                    try {
                                                        v5_3.close();
                                                    } catch (String v0_15) {
                                                        com.yunke.util.YunkeLog.e(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ").append(p23).toString(), v0_15);
                                                    }
                                                    if (v9_10 != null) {
                                                        try {
                                                            v9_10.disconnect();
                                                        } catch (String v0_21) {
                                                            com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v7_28).append(p23).toString(), v0_21);
                                                        }
                                                    }
                                                    return "-1";
                                                } else {
                                                    String v0_27 = v9_10.getInputStream();
                                                    int v6_4 = new StringBuffer();
                                                    int v7_30 = new java.io.InputStreamReader(v0_27, "UTF-8");
                                                    String v0_29 = new char[1024];
                                                    while(true) {
                                                        Exception v4_0 = v7_30.read(v0_29);
                                                        if (v4_0 <= null) {
                                                            break;
                                                        }
                                                        try {
                                                            v6_4.append(v0_29, 0, v4_0);
                                                        } catch (String v0_3) {
                                                            v10_9 = v5_3;
                                                            v17 = v9_10;
                                                            v7_13 = v18;
                                                            v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                        } catch (String v0_45) {
                                                            v3_0 = v0_45;
                                                            v10_9 = v5_3;
                                                            v17 = v9_10;
                                                            v7_13 = v18;
                                                            v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                        }
                                                    }
                                                    String v0_30 = v6_4.toString();
                                                    com.yunke.util.YunkeLog.v(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: response=").append(v0_30).append(" objName=").append(p23).toString());
                                                    Exception v3_9 = new org.json.JSONObject(v0_30).optString("code");
                                                    try {
                                                        v5_3.close();
                                                    } catch (String v0_33) {
                                                        com.yunke.util.YunkeLog.e(p27, new StringBuilder().append("sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ").append(p23).toString(), v0_33);
                                                    }
                                                    if (v9_10 != null) {
                                                        try {
                                                            v9_10.disconnect();
                                                        } catch (String v0_39) {
                                                            com.yunke.util.YunkeLog.e(p27, new StringBuilder().append(v18).append(p23).toString(), v0_39);
                                                        }
                                                    }
                                                    return v3_9;
                                                }
                                            } catch (String v0_3) {
                                                v7_13 = v18;
                                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                v17 = v9_10;
                                                v10_9 = 0;
                                            } catch (String v0_2) {
                                                v7_13 = v18;
                                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                                v3_0 = v0_2;
                                                v17 = v9_10;
                                                v10_9 = 0;
                                            }
                                        } catch (String v0_3) {
                                            v7_13 = v18;
                                            v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                            v10_9 = 0;
                                            v17 = 0;
                                        } catch (String v0_1) {
                                            v7_13 = v18;
                                            v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                            v3_0 = v0_1;
                                        }
                                    } catch (String v0_1) {
                                        v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                        v7_13 = v18;
                                    }
                                } catch (String v0_3) {
                                    v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                                    v7_13 = v18;
                                }
                            } catch (String v0_3) {
                                v7_13 = "sip call intercept: NetRequest.ossUploadFileCallback: disconnect caught exception. ";
                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                            } catch (String v0_1) {
                                v7_13 = "sip call intercept: NetRequest.ossUploadFileCallback: disconnect caught exception. ";
                                v6_0 = "sip call intercept NetRequest.ossUploadFileCallback: close output stream caught exception. ";
                            }
                        } else {
                            com.yunke.util.YunkeLog.e(p27, "sip call intercept: NetRequest.ossUploadFileCallback: invalid check exist info.");
                            return "-1";
                        }
                    } else {
                        com.yunke.util.YunkeLog.e(p27, "sip call intercept: NetRequest.ossUploadFileCallback: invalid upload file path name.");
                        return "-1";
                    }
                } else {
                    com.yunke.util.YunkeLog.e(p27, "sip call intercept: NetRequest.ossUploadFileCallback: invalid md5.");
                    return "-1";
                }
            } else {
                com.yunke.util.YunkeLog.e(p27, "sip call intercept: NetRequest.ossUploadFileCallback: invalid file name.");
                return "-1";
            }
        } else {
            com.yunke.util.YunkeLog.e(p27, "sip call intercept: NetRequest.ossUploadFileCallback: invalid context.");
            return "-1";
        }
    }

    public String ossUploadMyDBCallCallback(android.content.Context p17, String p18, String p19)
    {
        if (p17 != null) {
            if (!android.text.TextUtils.isEmpty(p18)) {
                try {
                    java.io.InputStreamReader v9_14;
                    String v8_8 = new StringBuilder().append("fileName=").append(java.net.URLEncoder.encode(p18, "UTF-8")).toString();
                } catch (String v0_1) {
                    StringBuilder v7_0 = 0;
                    java.net.HttpURLConnection v10_1 = 0;
                    try {
                        com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: caught exception. ").append(p18).toString(), v0_1);
                    } catch (String v0_35) {
                        Exception v3_0 = v0_35;
                        if (v7_0 != null) {
                            try {
                                v7_0.close();
                            } catch (String v0_36) {
                                com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: close output stream caught exception. ").append(p18).toString(), v0_36);
                            }
                        }
                        if (v10_1 != null) {
                            try {
                                v10_1.disconnect();
                            } catch (String v0_42) {
                                com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept: NetRequest.ossUploadMyDBCallCallback: disconnect caught exception. ").append(p18).toString(), v0_42);
                            }
                        }
                        throw v3_0;
                    }
                    if (v7_0 != null) {
                        try {
                            v7_0.close();
                        } catch (String v0_48) {
                            com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: close output stream caught exception. ").append(p18).toString(), v0_48);
                        }
                    }
                    if (v10_1 != null) {
                        try {
                            v10_1.disconnect();
                        } catch (String v0_54) {
                            com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept: NetRequest.ossUploadMyDBCallCallback: disconnect caught exception. ").append(p18).toString(), v0_54);
                        }
                    }
                    return "-1";
                } catch (String v0_34) {
                    v3_0 = v0_34;
                    v7_0 = 0;
                    v10_1 = 0;
                }
                if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p17)) {
                    java.io.InputStreamReader v9_9 = com.yunke.whats4b.NetRequest.getServerUrl(p17);
                    if (!v9_9.endsWith("/")) {
                        v9_9 = new StringBuilder().append(v9_9).append("/").toString();
                    }
                    v9_14 = new StringBuilder().append(v9_9).append("wechat/uploadWeChatVoiceOSSCallBack").toString();
                } else {
                    java.io.InputStreamReader v9_15 = this.getDomainUrl(p17);
                    com.yunke.whats4b.NetRequest.domainUrl = v9_15;
                    if (!android.text.TextUtils.isEmpty(v9_15)) {
                        if (!com.yunke.whats4b.NetRequest.domainUrl.endsWith("/")) {
                            com.yunke.whats4b.NetRequest.domainUrl = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/").toString();
                        }
                        v9_14 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("wechat/uploadWeChatVoiceOSSCallBack").toString();
                    } else {
                        com.yunke.util.YunkeLog.e(p19, "sip call intercept NetRequest.ossUploadMyDBCallCallback: domain url is null");
                        return "-1";
                    }
                }
                v10_1 = ((java.net.HttpURLConnection) new java.net.URL(v9_14).openConnection());
                try {
                    StringBuilder v7_12;
                    v10_1.setDoOutput(1);
                    v10_1.setUseCaches(0);
                    String v13_11 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p17);
                    String v14 = "";
                } catch (String v0_1) {
                    v7_0 = 0;
                } catch (String v0_0) {
                    v3_0 = v0_0;
                    v7_0 = 0;
                }
                if ((v13_11 == null) || (v13_11.length < 3)) {
                    v7_12 = "";
                } else {
                    v14 = v13_11[0];
                    v7_12 = v13_11[1];
                }
                v10_1.setRequestMethod("POST");
                v10_1.setRequestProperty("userId", v14);
                v10_1.setRequestProperty("token", v7_12);
                v10_1.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                java.io.DataOutputStream v11_3 = new java.io.DataOutputStream(v10_1.getOutputStream());
                try {
                    v11_3.writeBytes(v8_8);
                    v11_3.flush();
                    v10_1.connect();
                    String v8_1 = v10_1.getResponseCode();
                    com.yunke.util.YunkeLog.v(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: status=").append(v8_1).append(" fileName=").append(p18).append(" endpoint=").append(v9_14).append(" user id=").append(v14).append(" token=").append(v7_12).toString());
                } catch (String v0_1) {
                    v7_0 = v11_3;
                } catch (String v0_32) {
                    v3_0 = v0_32;
                    v7_0 = v11_3;
                }
                if (v8_1 != 200) {
                    try {
                        v11_3.close();
                    } catch (String v0_2) {
                        com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: close output stream caught exception. ").append(p18).toString(), v0_2);
                    }
                    if (v10_1 != null) {
                        try {
                            v10_1.disconnect();
                        } catch (String v0_8) {
                            com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept: NetRequest.ossUploadMyDBCallCallback: disconnect caught exception. ").append(p18).toString(), v0_8);
                        }
                    }
                    return "-1";
                } else {
                    StringBuilder v7_4 = v10_1.getInputStream();
                    String v8_5 = new StringBuffer();
                    java.io.InputStreamReader v9_7 = new java.io.InputStreamReader(v7_4, "UTF-8");
                    Exception v3_4 = new char[1024];
                    while(true) {
                        StringBuilder v7_5 = v9_7.read(v3_4);
                        if (v7_5 <= null) {
                            break;
                        }
                        v8_5.append(v3_4, 0, v7_5);
                    }
                    Exception v3_5 = v8_5.toString();
                    com.yunke.util.YunkeLog.v(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: response=").append(v3_5).append(" fileName=").append(p18).toString());
                    Exception v3_7 = new org.json.JSONObject(v3_5).optString("code");
                    try {
                        v11_3.close();
                    } catch (String v0_20) {
                        com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept NetRequest.ossUploadMyDBCallCallback: close output stream caught exception. ").append(p18).toString(), v0_20);
                    }
                    if (v10_1 != null) {
                        try {
                            v10_1.disconnect();
                        } catch (String v0_26) {
                            com.yunke.util.YunkeLog.e(p19, new StringBuilder().append("sip call intercept: NetRequest.ossUploadMyDBCallCallback: disconnect caught exception. ").append(p18).toString(), v0_26);
                        }
                    }
                    return v3_7;
                }
            } else {
                com.yunke.util.YunkeLog.e(p19, "sip call intercept: NetRequest.ossUploadMyDBCallCallback: invalid file name.");
                return "-1";
            }
        } else {
            com.yunke.util.YunkeLog.e(p19, "sip call intercept: NetRequest.ossUploadMyDBCallCallback: invalid context.");
            return "-1";
        }
    }

    public declared_synchronized void requestDomainUrl(android.content.Context p5, String p6, android.os.Handler p7, boolean p8)
    {
        try {
            com.yunke.whats4b.NetRequest$5 v0_0 = com.yunke.whats4b.util.YunkeUtil.isNetworkAvailable(p5);
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("start get domain url, network available :").append(v0_0).append(":").append(p6).toString());
        } catch (Exception v5_2) {
            throw v5_2;
        }
        if (v0_0 != null) {
            try {
                new okhttp3.OkHttpClient$Builder().connectTimeout(10, java.util.concurrent.TimeUnit.SECONDS).readTimeout(30, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p5), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p5)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$tc-8D62HR3H-Tg0nHlErU0n05Dk.INSTANCE).build().newCall(new okhttp3.Request$Builder().url(new StringBuilder().append("https://ykphone.yunkecn.com/yunkeCellPhone/initial/getRequestDomain").append(new StringBuilder().append("?imei=").append(p6).append("&platform=10&package=").append(p5.getPackageName()).toString()).toString()).build()).enqueue(new com.yunke.whats4b.NetRequest$5(this, p5, p8, p7));
            } catch (Exception v5_1) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("requestDomainUrl: caught exception -> ").append(v5_1.toString()).toString(), v5_1);
            }
        }
        return;
    }

    public void requestOSSAccessKey(long p9, android.content.Context p11, com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB p12)
    {
        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestOSSAccessKey: id=").append(p9).toString());
        com.yunke.whats4b.NetRequest$4 v0_2 = new com.yunke.whats4b.NetRequest$4;
        v0_2(this, p11, p12, p9);
        v0_2.start();
        return;
    }

    public android.os.Bundle requestOSSBucketMap(android.content.Context p17, String p18)
    {
        if (com.yunke.whats4b.NetRequest.mContentResolver == null) {
            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: the content provider is invalid, reset it. ");
            this.setContentResolver(p17.getContentResolver());
        }
        org.json.JSONObject v7_19;
        org.json.JSONObject v7_11 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p17);
        String v11_6 = "";
        if ((v7_11 == null) || (v7_11.length < 3)) {
            v7_19 = "";
        } else {
            v11_6 = v7_11[0];
            v7_19 = v7_11[1];
        }
        try {
            int v12_8;
            if (!com.yunke.util.YunkeSwitch.getDomainUrlEnabled(p17)) {
                int v13_2 = com.yunke.whats4b.NetRequest.getServerUrl(p17);
                if (!v13_2.endsWith("/")) {
                    v13_2 = new StringBuilder().append(v13_2).append("/").toString();
                }
                v12_8 = new StringBuilder().append(v13_2).append("/ossSts/getBucketMap").toString();
            } else {
                String v14_13 = this.getDomainUrl(p17);
                com.yunke.whats4b.NetRequest.domainUrl = v14_13;
                if (!android.text.TextUtils.isEmpty(v14_13)) {
                    if (!com.yunke.whats4b.NetRequest.domainUrl.endsWith("/")) {
                        com.yunke.whats4b.NetRequest.domainUrl = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/").toString();
                    }
                    v12_8 = new StringBuilder().append(com.yunke.whats4b.NetRequest.domainUrl).append("/ossSts/getBucketMap").toString();
                } else {
                    com.yunke.util.YunkeLog.e(p18, "weixin upload NetRequest.requestOSSBucketMap: domain url is null");
                    return 0;
                }
            }
        } catch (Exception v0_10) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestOSSBucketMap: caught > ").append(v0_10.toString()).toString(), v0_10);
            return 0;
        }
        try {
            int v13_10 = ((java.net.HttpURLConnection) new java.net.URL(v12_8).openConnection());
            try {
                v13_10.setDoInput(1);
                v13_10.setDoOutput(0);
                v13_10.setUseCaches(0);
                v13_10.setRequestMethod("POST");
                v13_10.setRequestProperty("userId", v11_6);
                v13_10.setRequestProperty("token", v7_19);
                v13_10.setRequestProperty("Connection", "Keep-Alive");
                v13_10.setRequestProperty("Charset", "UTF-8");
                v13_10.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                v13_10.connect();
                String v10_5 = v13_10.getResponseCode();
                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestOSSBucketMap: status=").append(v10_5).append(" userid=").append(v11_6).append(" token=").append(v7_19).append(" endpoint=").append(v12_8).toString());
            } catch (Exception v0_5) {
                com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: caught exception -> ", v0_5);
                if (v13_10 != 0) {
                    try {
                        v13_10.disconnect();
                    } catch (Exception v0_8) {
                        com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: close connection caught exception -> ", v0_8);
                    }
                }
                return 0;
            }
            if (v10_5 != 200) {
                if (v13_10 != 0) {
                    try {
                        v13_10.disconnect();
                    } catch (Exception v0_1) {
                        com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: close connection caught exception -> ", v0_1);
                    }
                }
                return 0;
            } else {
                org.json.JSONObject v7_7 = v13_10.getInputStream();
                String v10_7 = new StringBuffer();
                String v11_4 = new java.io.InputStreamReader(v7_7, "UTF-8");
                android.os.Bundle v4_1 = new char[1024];
                while(true) {
                    org.json.JSONObject v7_8 = v11_4.read(v4_1);
                    if (v7_8 <= null) {
                        break;
                    }
                    v10_7.append(v4_1, 0, v7_8);
                }
                org.json.JSONObject v7_10 = new org.json.JSONObject(v10_7.toString());
                android.os.Bundle v4_4 = v7_10.optString("code");
                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestOSSBucketMap: res_code=").append(v4_4).toString());
                if (!v4_4.equals("10000")) {
                    if (v13_10 != 0) {
                        try {
                            v13_10.disconnect();
                        } catch (Exception v0_2) {
                            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: close connection caught exception -> ", v0_2);
                        }
                    }
                    return 0;
                } else {
                    android.os.Bundle v4_7 = v7_10.optString("data");
                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("weixin upload: NetRequest.requestOSSBucketMap: data=").append(v4_7).toString());
                    org.json.JSONObject v7_18 = new org.json.JSONObject(v4_7);
                    android.os.Bundle v4_9 = new android.os.Bundle();
                    v4_9.putString("weChatFile", v7_18.getString("weChatFile"));
                    v4_9.putString("weChatVoice", v7_18.getString("weChatVoice"));
                    v4_9.putString("weChatCall", v7_18.getString("weChatCall"));
                    v4_9.putString("weChatPic", v7_18.getString("weChatPic"));
                    v4_9.putString("phoneCall", v7_18.getString("phoneCall"));
                    v4_9.putString("weChatPic", v7_18.getString("weChatPic"));
                    if (v13_10 != 0) {
                        try {
                            v13_10.disconnect();
                        } catch (Exception v0_4) {
                            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: close connection caught exception -> ", v0_4);
                        }
                    }
                    return v4_9;
                }
            }
        } catch (Exception v0_5) {
            v13_10 = 0;
        } catch (Exception v0_11) {
            Exception v1_9 = v0_11;
            v13_10 = 0;
            if (v13_10 != 0) {
                try {
                    v13_10.disconnect();
                } catch (Exception v0_7) {
                    com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSBucketMap: close connection caught exception -> ", v0_7);
                }
            }
            throw v1_9;
        } catch (Exception v0_6) {
            v1_9 = v0_6;
        }
    }

    public void resetToken(android.content.Context p11)
    {
        try {
            this.idno = 0;
            this.companyno = 0;
            this.token = 0;
            Exception v11_1 = p11.getContentResolver().query(com.yunke.whats4b.other.MyDBConsts.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
        } catch (Exception v11_2) {
            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("resetToken caught >").append(v11_2.toString()).toString(), v11_2);
            return;
        }
        if ((v11_1 == null) || (!v11_1.moveToNext())) {
            return;
        } else {
            this.idno = v11_1.getString(v11_1.getColumnIndex("ID"));
            this.companyno = v11_1.getString(v11_1.getColumnIndex("COMPANY"));
            this.token = v11_1.getString(v11_1.getColumnIndex("TOKEN"));
            v11_1.close();
            return;
        }
    }

    public void setContentResolver(android.content.ContentResolver p2)
    {
        if ((p2 == null) || (com.yunke.whats4b.NetRequest.mContentResolver != null)) {
            if (p2 == null) {
                com.yunke.util.YunkeLog.v("NetRequest", "setContentResolver: the inputted content provider is null.");
            }
            if (com.yunke.whats4b.NetRequest.mContentResolver != null) {
                com.yunke.util.YunkeLog.v("NetRequest", "setContentResolver: the content provider is set.");
            }
        } else {
            com.yunke.whats4b.NetRequest.mContentResolver = p2;
        }
        return;
    }

    public void setContext(android.content.Context p2)
    {
        if ((p2 != null) && (this.mContext == null)) {
            this.mContext = p2;
        }
        return;
    }

    public declared_synchronized void test(android.content.Context p8)
    {
        try {
            if (this.isNetAvilible(p8)) {
                if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p8, "com.yunke.enterprisep") != null)) {
                    String v0_3 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p8);
                    String v1_2 = "";
                    String v2_1 = "";
                    if ((v0_3 != null) && (v0_3.length >= 3)) {
                        v1_2 = v0_3[0];
                        v2_1 = v0_3[1];
                    }
                    if (!android.text.TextUtils.isEmpty(v1_2)) {
                        if (!android.text.TextUtils.isEmpty(v2_1)) {
                            String v8_15 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p8), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p8)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$3bgeSMQ09DXCMlExQlbSWKYu98E.INSTANCE).build();
                            String v0_29 = okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), new java.io.File(new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/files.zip").toString()));
                            String v4_8 = new String("云客PC端管理员使用手册20210426最新.docx".getBytes(), "UTF-8");
                            String v8_2 = v8_15.newCall(new okhttp3.Request$Builder().addHeader("token", v2_1).addHeader("userId", v1_2).url("http://test.yunkecn.com/qqweb/upload/uploadQqFiles").post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("filename", v4_8).addFormDataPart("file", v4_8, v0_29).build()).build()).execute();
                            if (v8_2.isSuccessful()) {
                                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("upload file result11：").append(v8_2.body().string()).append(":").toString());
                                return;
                            } else {
                                return;
                            }
                        } else {
                        }
                    }
                    com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadVideoMutiThread: idno=").append(v1_2).append(" token=").append(v2_1).append(" invalid.").toString());
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", " NetRequest.uploadVideoMutiThread: com.yunke.enterprisep inavail.");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadVideoMutiThread: net inavail.");
                return;
            }
        } catch (Exception) {
            return;
        } catch (String v8_8) {
            throw v8_8;
        }
    }

    public void unBind(android.content.Context p5)
    {
        this.idno = 0;
        this.companyno = 0;
        this.token = 0;
        com.yunke.whats4b.NetRequest.domainUrl = 0;
        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(p5, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
        return;
    }

    public declared_synchronized void uploadVoice(android.content.Context p17, java.util.List p18, int p19)
    {
        void v1 = this;
        try {
            com.yunke.util.YunkeLog.v("NetRequest", "NetRequest.uploadVoice: ");
            try {
                if (this.isNetAvilible(p17)) {
                    if (p18 != 0) {
                        if (p18.size() > 0) {
                            String v0_1 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p17);
                            String v3_9 = "";
                            String v4_3 = "";
                            String v6_6 = 0;
                            if ((v0_1 != null) && (v0_1.length >= 3)) {
                                v3_9 = v0_1[0];
                                v4_3 = v0_1[1];
                            }
                            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadVoice: count=").append(p19).append(" idno=").append(v3_9).append(" token=").append(v4_3).toString());
                            if (!android.text.TextUtils.isEmpty(v3_9)) {
                                if (!android.text.TextUtils.isEmpty(v4_3)) {
                                    String v0_12 = this.getmDBManager(p17);
                                    String v7_11 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p17, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadVoice whatsAppDomainUrl:").append(v7_11).toString());
                                    String v7_14 = new StringBuilder().append(v7_11).append("WhatsAppUpload/uploadWhatsAppVoiceFiles").toString();
                                    okhttp3.MultipartBody$Builder v8_11 = new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM);
                                    String v9_8 = p18.iterator();
                                    while (v9_8.hasNext()) {
                                        okhttp3.RequestBody v11_1 = ((com.yunke.whats4b.bean.WhatsAppVoice) v9_8.next());
                                        String v12_1 = new java.io.File(v11_1.getPath());
                                        if (v12_1.exists()) {
                                            int v18_1 = v6_6;
                                            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadVoice voice filename ").append(v11_1.getFileName()).append(",filesize is ").append(v12_1.length()).append(",url:").append(v11_1.getPath()).toString());
                                            v8_11.addFormDataPart(new StringBuilder().append(v11_1.getUid()).append("_").append(v11_1.getKeyId()).toString(), v11_1.getFileName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), v12_1));
                                            v6_6 = (v18_1 + 1);
                                        } else {
                                            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadVoice voice file not exist:").append(v11_1.getPath()).toString());
                                        }
                                    }
                                    if (v6_6 > null) {
                                        String v3_6 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p17), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p17)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$VNvJxQhQlDTvl9OSVXN_D38tqAU.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("userId", v3_9).addHeader("token", v4_3).url(v7_14).post(v8_11.build()).build()).execute();
                                        if (v3_6.isSuccessful()) {
                                            String v3_8 = v3_6.body().string();
                                            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadVoice result：").append(v3_8).append(":").toString());
                                            v1 = this.checkVoiceResponse(v0_12, v3_8);
                                        } else {
                                            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadVoice 请求失败: count=").append(p19).toString());
                                            this.sendVoiceReuploadMsg(p19);
                                            return;
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.e("NetRequest", "uploadVoice: no valid voice file.");
                                        this.sendVoiceReuploadMsg(p19);
                                        return;
                                    }
                                } else {
                                }
                            }
                            return;
                        } else {
                        }
                    }
                    com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadVoice: empty voice list.");
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadVoice: net unavailible.");
                    return;
                }
            } catch (String v0_7) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadVoice caught exception -> ").append(v0_7.toString()).toString(), v0_7);
                v1.sendVoiceReuploadMsg(p19);
            }
            return;
        } catch (String v0_8) {
            throw v0_8;
        }
    }

    public declared_synchronized void uploadWhatsAppFile(android.content.Context p12, com.yunke.whats4b.bean.WhatsAppFile p13, int p14, android.os.Handler p15)
    {
        try {
            com.yunke.util.YunkeLog.v("NetRequest", "NetRequest.uploadWhatsAppFile");
            com.yunke.whats4b.database.DBManager v5 = this.getmDBManager(p12);
            try {
                if (this.isNetAvilible(p12)) {
                    if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p12, "com.yunke.enterprisep") != null)) {
                        if (p13 != null) {
                            String v10;
                            String v9;
                            String v0_8 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p12);
                            if ((v0_8 == null) || (v0_8.length < 3)) {
                                v10 = "";
                                v9 = "";
                            } else {
                                v9 = v0_8[1];
                                v10 = v0_8[0];
                            }
                            if (!android.text.TextUtils.isEmpty(v10)) {
                                if (!android.text.TextUtils.isEmpty(v9)) {
                                    String v0_32 = new java.io.File(p13.getPath());
                                    if (v0_32.exists()) {
                                        if (!v0_32.isDirectory()) {
                                            if (v0_32.length() < 52428800) {
                                                try {
                                                    String v1_16 = new org.json.JSONArray();
                                                    com.yunke.whats4b.NetRequest$1 v2_13 = new org.json.JSONObject();
                                                    v2_13.put("accountId", p13.getUid());
                                                    v2_13.put("msgUid", p13.getKeyId());
                                                    v2_13.put("md5", com.yunke.whats4b.util.MD5Utils.getFileMD5String(v0_32));
                                                    v2_13.put("filename", v0_32.getName());
                                                    v2_13.put("type", 2);
                                                    v1_16.put(v2_13);
                                                    String v0_37 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p12, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadFile existPostFileTypeMd5 whatsAppDomainUrl:").append(v0_37).toString());
                                                    String v0_1 = new StringBuilder().append(v0_37).append("WhatsAppUpload/checkWhatsAppFiles").toString();
                                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadFile existPostFileTypeMd5111:").append(v1_16.toString()).toString());
                                                    String v0_7 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p12), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p12)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$RmyHgSaDrO4uk_5UR6pEUiQIyT0.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("imei", com.yunke.whats4b.util.YunkeUtil.getIMEI(p12)).addHeader("userId", v10).addHeader("token", v9).url(v0_1).post(okhttp3.RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"), v1_16.toString())).build());
                                                    String v1_3 = new com.yunke.whats4b.NetRequest$1;
                                                    v1_3(this, p13, v5, p15, p12, p14, v9, v10);
                                                    v0_7.enqueue(v1_3);
                                                } catch (int v12_1) {
                                                    com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadFile existPostFileTypeMd5: caught > ").append(v12_1.toString()).toString(), v12_1);
                                                }
                                            } else {
                                                String v0_19 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("files_").append(p13.getKeyId()).append(".zip").toString());
                                                if (v0_19.exists()) {
                                                    v0_19.delete();
                                                }
                                                v5.uploadFileSuccess(p13);
                                                if (p15 != null) {
                                                    p15.sendEmptyMessage(1014);
                                                }
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                }
                            }
                            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppFile: idno=").append(v10).append(" token=").append(v9).append(" invalid").toString());
                            return;
                        } else {
                            com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppFile: invalid file.");
                            return;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppFile: com.yunke.enterprisep inavail.");
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppFile: net inavail.");
                    return;
                }
            } catch (int v12_13) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadFile caught > ").append(v12_13.toString()).toString(), v12_13);
                if (p14 <= 4) {
                    if (p15 != null) {
                        p15.sendEmptyMessageDelayed(1015, 300000);
                    }
                }
            }
            return;
        } catch (int v12_16) {
            throw v12_16;
        }
    }

    public declared_synchronized void uploadWhatsAppHead(android.content.Context p17, java.io.File p18, int p19, android.os.Handler p20, boolean p21)
    {
        try {
            if (this.isNetAvilible(p17)) {
                if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p17, "com.yunke.enterprisep") != null)) {
                    try {
                        org.json.JSONArray v10_0 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p17);
                        int v11_0 = "";
                        String v12_0 = "";
                    } catch (String v0_8) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadWhatsAppHead caught exception -> ").append(v0_8.toString()).toString(), v0_8);
                        int v8_21 = 1;
                    }
                    if ((v10_0 != null) && (v10_0.length >= 3)) {
                        v11_0 = v10_0[0];
                        v12_0 = v10_0[1];
                    }
                    if (!android.text.TextUtils.isEmpty(v11_0)) {
                        if (!android.text.TextUtils.isEmpty(v12_0)) {
                            if (p18.exists()) {
                                this.getmDBManager(p17);
                                org.json.JSONArray v10_9 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p17, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppHead whatsAppDomainUrl:").append(v10_9).toString());
                                org.json.JSONArray v10_12 = new StringBuilder().append(v10_9).append("WhatsAppUpload/uploadHeadImgs").toString();
                                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppHead idno:").append(v11_0).append(", token:").append(v12_0).append(",filesize:").append(p18.length()).append(",url:").append(v10_12).toString());
                                String v4_8 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p17), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p17)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$ObokhTsD5zxnI8ofeXuF6mXUUUk.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("token", v12_0).addHeader("userId", v11_0).url(v10_12).post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("filename", p18.getName()).addFormDataPart("zipFile", p18.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), p18)).build()).build()).execute();
                                if (v4_8.isSuccessful()) {
                                    String v4_10 = v4_8.body().string();
                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppHead result：").append(v4_10).append(":").toString());
                                    if (!android.text.TextUtils.isEmpty(v4_10)) {
                                        int v5_14 = new org.json.JSONObject(v4_10);
                                        String v4_12 = v5_14.optString("code");
                                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppHead code:").append(v4_12).toString());
                                        if (!v4_12.equals("10000")) {
                                            if ((p20 != null) && (p19 <= 4)) {
                                                p20.sendEmptyMessageDelayed(1200, 300000);
                                            }
                                            return;
                                        } else {
                                            if (p18.exists()) {
                                                p18.delete();
                                            }
                                            int v8_20;
                                            String v4_17 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH, p17);
                                            String v0_1 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH, p17);
                                            if (v4_17 == null) {
                                                v8_20 = 1;
                                            } else {
                                                if (!android.text.TextUtils.isEmpty(v4_17.getUid())) {
                                                    v8_20 = 0;
                                                } else {
                                                }
                                            }
                                            int v9_14;
                                            if (v0_1 == null) {
                                                v9_14 = 1;
                                            } else {
                                                if (!android.text.TextUtils.isEmpty(v0_1.getUid())) {
                                                    v9_14 = 0;
                                                } else {
                                                }
                                            }
                                            org.json.JSONArray v10_4 = new org.json.JSONArray(v5_14.optString("data"));
                                            if (v10_4.length() > 0) {
                                                int v5_17 = v10_4.length();
                                                int v11_1 = 0;
                                                while (v11_1 < v5_17) {
                                                    String v12_1 = v10_4.getString(v11_1);
                                                    if (!android.text.TextUtils.isEmpty(v12_1)) {
                                                        if ((v8_20 == 0) && ((v4_17 != null) && (v12_1.equals(v4_17.getUid())))) {
                                                            v8_20 = 1;
                                                        }
                                                        if ((v9_14 == 0) && ((v0_1 != null) && (v12_1.equals(v0_1.getUid())))) {
                                                            v9_14 = 1;
                                                        }
                                                        this.mDBManager.updateWhatsAppHeadUploadState(v12_1);
                                                    }
                                                    v11_1++;
                                                }
                                            }
                                            if ((v8_20 == 0) || (v9_14 == 0)) {
                                                String v0_2 = p21;
                                            } else {
                                                v0_2 = 1;
                                            }
                                            if (p20 == null) {
                                                com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead upload failed. invalid handler ");
                                            } else {
                                                String v4_19 = p20.obtainMessage();
                                                v4_19.what = 1201;
                                                v4_19.obj = Boolean.valueOf(v0_2);
                                                p20.sendMessage(v4_19);
                                            }
                                            v8_21 = 0;
                                            if ((v8_21 != 0) && ((p20 != null) && (p19 <= 4))) {
                                                p20.sendEmptyMessageDelayed(1200, 300000);
                                            }
                                            return;
                                        }
                                    } else {
                                        if ((p20 != null) && (p19 <= 4)) {
                                            p20.sendEmptyMessageDelayed(1200, 300000);
                                        }
                                        return;
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead 请求失败");
                                    if ((p20 != null) && (p19 <= 4)) {
                                        p20.sendEmptyMessageDelayed(1200, 300000);
                                    }
                                    return;
                                }
                            } else {
                                com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead file not exist");
                                return;
                            }
                        } else {
                        }
                    }
                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead idno or token error");
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead no login");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppHead no network");
                return;
            }
        } catch (String v0_9) {
            throw v0_9;
        }
    }

    public declared_synchronized void uploadWhatsAppMessage(android.content.Context p10, java.io.File p11, int p12, android.os.Handler p13)
    {
        try {
            if (this.isNetAvilible(p10)) {
                if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p10, "com.yunke.enterprisep") != null)) {
                    try {
                        com.yunke.whats4b.database.DBManager v12_1 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p10);
                        String v0_0 = "";
                        long v1_0 = "";
                    } catch (int v10_7) {
                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadWhatsAppMessage caught exception -> ").append(v10_7.toString()).toString(), v10_7);
                        return;
                    }
                    if ((v12_1 != null) && (v12_1.length >= 3)) {
                        v0_0 = v12_1[0];
                        v1_0 = v12_1[1];
                    }
                    if (!android.text.TextUtils.isEmpty(v0_0)) {
                        if (!android.text.TextUtils.isEmpty(v1_0)) {
                            if (p11.exists()) {
                                com.yunke.whats4b.database.DBManager v12_10 = this.getmDBManager(p10);
                                String v4_5 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p10, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                okhttp3.MultipartBody v5_13 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesBoolean(p10, 0, "phoneInfo", "productState1", 1);
                                com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppMessage whatsAppDomainUrl:").append(v4_5).append(",productState:").append(v5_13).toString());
                                if (v5_13 != null) {
                                    String v4_8 = new StringBuilder().append(v4_5).append("WhatsAppUpload/businessUploadFile").toString();
                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppMessage idno:").append(v0_0).append(", token:").append(v1_0).append(",filesize:").append(p11.length()).append(",url:").append(v4_8).toString());
                                    String v0_6 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p10), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p10)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$3ntAWJaEsq35MK9MmSUKpcQ1nB8.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("token", v1_0).addHeader("userId", v0_0).url(v4_8).post(new okhttp3.MultipartBody$Builder().setType(okhttp3.MultipartBody.FORM).addFormDataPart("filename", p11.getName()).addFormDataPart("whatsAppFile", p11.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("multipart/form-data"), p11)).build()).build()).execute();
                                    if (v0_6.isSuccessful()) {
                                        String v0_8 = v0_6.body().string();
                                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppMessage result：").append(v0_8).append(":").toString());
                                        if (!android.text.TextUtils.isEmpty(v0_8)) {
                                            String v0_10 = new org.json.JSONObject(v0_8).optString("code");
                                            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("uploadWhatsAppMessage code:").append(v0_10).toString());
                                            if (!v0_10.equals("10000")) {
                                                return;
                                            } else {
                                                if (p11.exists()) {
                                                    p11.delete();
                                                }
                                                int v10_2 = p10.getSharedPreferences("whatsAppMessageTimeInfo", 0).getAll();
                                                java.util.Iterator v11_3 = v10_2.keySet().iterator();
                                                while (v11_3.hasNext()) {
                                                    String v0_15 = ((String) v11_3.next());
                                                    v12_10.updateWhatsAppMessageTime(v0_15, ((Long) v10_2.get(v0_15)).longValue());
                                                }
                                                if (p13 == null) {
                                                    return;
                                                } else {
                                                    p13.sendEmptyMessage(700);
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppMessage 请求失败");
                                        return;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppMessage file not exist");
                                return;
                            }
                        } else {
                        }
                    }
                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppMessage idno or token error");
                    return;
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppMessage no login");
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("NetRequest", "uploadWhatsAppMessage no network");
                return;
            }
        } catch (int v10_8) {
            throw v10_8;
        }
    }

    public declared_synchronized void uploadWhatsAppPicture(android.content.Context p12, com.yunke.whats4b.bean.WhatsAppPicture p13, int p14, android.os.Handler p15)
    {
        try {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture: pic url=").append(p13.getPicturePath()).toString());
            com.yunke.whats4b.database.DBManager v5 = this.getmDBManager(p12);
            try {
                if (this.isNetAvilible(p12)) {
                    if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p12, "com.yunke.enterprisep") != null)) {
                        if (p13 != null) {
                            String v9;
                            String v10;
                            String v0_31 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p12);
                            if ((v0_31 == null) || (v0_31.length < 3)) {
                                v10 = "";
                                v9 = "";
                            } else {
                                v9 = v0_31[1];
                                v10 = v0_31[0];
                            }
                            if (!android.text.TextUtils.isEmpty(v10)) {
                                if (!android.text.TextUtils.isEmpty(v9)) {
                                    String v0_36 = new java.io.File(p13.getPicturePath());
                                    if (v0_36.exists()) {
                                        if (!v0_36.isDirectory()) {
                                            if (v0_36.length() < 52428800) {
                                                try {
                                                    String v1_19 = new org.json.JSONArray();
                                                    com.yunke.whats4b.NetRequest$2 v2_17 = new org.json.JSONObject();
                                                    v2_17.put("accountId", p13.getUid());
                                                    v2_17.put("msgUid", p13.getKeyId());
                                                    v2_17.put("md5", com.yunke.whats4b.util.MD5Utils.getFileMD5String(v0_36));
                                                    v2_17.put("filename", v0_36.getName());
                                                    v2_17.put("type", 0);
                                                    v1_19.put(v2_17);
                                                    String v0_40 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p12, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5 whatsAppDomainUrl:").append(v0_40).toString());
                                                    String v0_3 = new StringBuilder().append(v0_40).append("WhatsAppUpload/checkWhatsAppFiles").toString();
                                                    com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5111:").append(v1_19.toString()).toString());
                                                    String v0_8 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p12), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p12)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$fuNn1Bbzw5hzYH3_S3XdAlJmekQ.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("imei", com.yunke.whats4b.util.YunkeUtil.getIMEI(p12)).addHeader("userId", v10).addHeader("token", v9).url(v0_3).post(okhttp3.RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"), v1_19.toString())).build());
                                                    String v1_4 = new com.yunke.whats4b.NetRequest$2;
                                                    v1_4(this, p13, v5, p15, p12, p14, v9, v10);
                                                    v0_8.enqueue(v1_4);
                                                } catch (int v12_1) {
                                                    com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture existPostFileTypeMd5: caught > ").append(v12_1.toString()).toString(), v12_1);
                                                }
                                            } else {
                                                String v0_21 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("pictures_").append(p13.getKeyId()).append(".zip").toString());
                                                if (v0_21.exists()) {
                                                    v0_21.delete();
                                                }
                                                v5.uploadWhatsAppPictureSuccess(p13);
                                                if (p15 != null) {
                                                    p15.sendEmptyMessage(1205);
                                                }
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                }
                            }
                            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppPicture: idno=").append(v10).append(" token=").append(v9).append(" invalid.").toString());
                            return;
                        } else {
                            com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppPicture: invalid pic.");
                            return;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("NetRequest", " NetRequest.uploadWhatsAppPicture: com.yunke.enterprisep inavail.");
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppPicture: net inavail.");
                    return;
                }
            } catch (int v12_13) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadPicture caught > ").append(v12_13.toString()).toString(), v12_13);
                if (p14 <= 4) {
                    p15.sendEmptyMessageDelayed(1206, 300000);
                }
            }
            return;
        } catch (int v12_16) {
            throw v12_16;
        }
    }

    public declared_synchronized void uploadWhatsAppVideo(android.content.Context p14, com.yunke.whats4b.bean.WhatsAppVideo p15, int p16, android.os.Handler p17)
    {
        try {
            com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo: video url=").append(p15.getVideoPath()).toString());
            com.yunke.whats4b.database.DBManager v4 = this.getmDBManager(p14);
            try {
                if (this.isNetAvilible(p14)) {
                    if ((!com.yunke.whats4b.util.SdkUtil.isXiaomi()) || (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(p14, "com.yunke.enterprisep") != null)) {
                        if (p15 != null) {
                            String v9;
                            String v10;
                            String v1_25 = com.yunke.whats4b.util.YunkeUtil.getAccountAttr(p14);
                            if ((v1_25 == null) || (v1_25.length < 3)) {
                                v10 = "";
                                v9 = "";
                            } else {
                                v9 = v1_25[1];
                                v10 = v1_25[0];
                            }
                            if (!android.text.TextUtils.isEmpty(v10)) {
                                if (!android.text.TextUtils.isEmpty(v9)) {
                                    java.io.File v7_2 = new java.io.File(p15.getVideoPath());
                                    try {
                                        String v1_31 = new org.json.JSONArray();
                                        String v2_23 = new org.json.JSONObject();
                                        v2_23.put("accountId", p15.getUid());
                                        v2_23.put("msgUid", p15.getKeyId());
                                        v2_23.put("md5", com.yunke.whats4b.util.MD5Utils.getFileMD5String(v7_2));
                                        v2_23.put("filename", v7_2.getName());
                                        v2_23.put("type", 1);
                                        v1_31.put(v2_23);
                                        String v2_26 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p14, 0, "whatsAppInfo", "whatsAppDomainUrl", "");
                                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5 whatsAppDomainUrl:").append(v2_26).toString());
                                        String v2_1 = new StringBuilder().append(v2_26).append("WhatsAppUpload/checkWhatsAppFiles").toString();
                                        com.yunke.util.YunkeLog.v("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5111:").append(v1_31.toString()).toString());
                                        okhttp3.Call v11_1 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(30, java.util.concurrent.TimeUnit.SECONDS).readTimeout(60, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(60, java.util.concurrent.TimeUnit.SECONDS).sslSocketFactory(com.yunke.whats4b.util.WhatsAppUtil.createSslSocketFactory(p14), com.yunke.whats4b.util.WhatsAppUtil.x509TrustManager(p14)).hostnameVerifier(com.yunke.whats4b.-$$Lambda$NetRequest$5j5yQHYXPTgw1E0QalbkPNjQt68.INSTANCE).build().newCall(new okhttp3.Request$Builder().addHeader("imei", com.yunke.whats4b.util.YunkeUtil.getIMEI(p14)).addHeader("userId", v10).addHeader("token", v9).url(v2_1).post(okhttp3.RequestBody.create(okhttp3.MediaType.parse("application/json; charset=utf-8"), v1_31.toString())).build());
                                        com.yunke.whats4b.NetRequest$3 v12 = new com.yunke.whats4b.NetRequest$3;
                                        v12(this, p15, v4, p17, p14, v7_2, p16, v9, v10);
                                        v11_1.enqueue(v12);
                                    } catch (Exception v0_0) {
                                        com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo existPostFileTypeMd5: caught > ").append(v0_0.toString()).toString(), v0_0);
                                    }
                                } else {
                                }
                            }
                            com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("NetRequest.uploadWhatsAppVideo: idno=").append(v10).append(" token=").append(v9).append(" invalid.").toString());
                            return;
                        } else {
                            com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppVideo: invalid video.");
                            return;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("NetRequest", " NetRequest.uploadWhatsAppVideo: com.yunke.enterprisep inavail.");
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("NetRequest", "NetRequest.uploadWhatsAppVideo: net inavail.");
                    return;
                }
            } catch (Exception v0_3) {
                com.yunke.util.YunkeLog.e("NetRequest", new StringBuilder().append("uploadVideo caught > ").append(v0_3.toString()).toString(), v0_3);
                if (p16 <= 4) {
                    p17.sendEmptyMessageDelayed(1012, 300000);
                }
            }
            return;
        } catch (Exception v0_6) {
            throw v0_6;
        }
    }
}
