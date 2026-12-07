package com.yunke.auxiliary.speech.token;
public class AccessToken {
    private static final String NODE_TOKEN = "Token";
    private static final String TAG = "AliSpeechSDK";
    private String accessKeyId;
    private String accessKeySecret;
    private String action;
    private String domain;
    private String errorMessage;
    private long expireTime;
    private String regionId;
    private String securityToken;
    private int statusCode;
    private String token;
    private String version;

    public AccessToken(String p2, String p3, String p4)
    {
        this.domain = "nls-meta.cn-shanghai.aliyuncs.com";
        this.regionId = "cn-shanghai";
        this.version = "2019-02-28";
        this.action = "CreateToken";
        this.accessKeyId = p2;
        this.accessKeySecret = p3;
        this.securityToken = p4;
        return;
    }

    public AccessToken(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.action = "CreateToken";
        this.accessKeyId = p2;
        this.accessKeySecret = p3;
        this.securityToken = p4;
        this.domain = p5;
        this.regionId = p6;
        this.version = p7;
        return;
    }

    public void apply()
    {
        String v2_5 = new com.yunke.auxiliary.speech.token.HttpRequest(this.accessKeyId, this.accessKeySecret, this.securityToken, this.domain, this.regionId, this.version);
        v2_5.authorize();
        String v2_0 = com.yunke.auxiliary.speech.token.HttpUtil.send(v2_5);
        android.util.Log.i("AliSpeechSDK", new StringBuilder("Get response token info :").append(com.alibaba.fastjson.JSON.toJSONString(v2_0)).toString());
        if (v2_0.getErrorMessage() != null) {
            android.util.Log.e("AliSpeechSDK", v2_0.getErrorMessage());
            this.statusCode = v2_0.getStatusCode();
            this.errorMessage = v2_0.getErrorMessage();
            return;
        } else {
            String v2_2 = v2_0.getResult();
            try {
                StringBuilder v3_6 = com.alibaba.fastjson.JSON.parseObject(v2_2);
            } catch (String v0_12) {
                throw new java.io.IOException(new StringBuilder("Failed to parse result: ").append(v2_2).toString(), v0_12);
            }
            if (!v3_6.containsKey("Token")) {
                this.statusCode = 500;
                this.errorMessage = new StringBuilder("Received unexpected result: ").append(v2_2).toString();
                return;
            } else {
                this.token = v3_6.getJSONObject("Token").getString("Id");
                this.expireTime = ((long) v3_6.getJSONObject("Token").getIntValue("ExpireTime"));
                return;
            }
        }
    }

    public long getExpireTime()
    {
        return this.expireTime;
    }

    public String getToken()
    {
        return this.token;
    }
}
