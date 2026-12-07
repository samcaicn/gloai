package com.yunke.module_auxiliary.speech.token;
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
        com.yunke.module_auxiliary.speech.token.HttpRequest v9 = new com.yunke.module_auxiliary.speech.token.HttpRequest;
        v9(this.accessKeyId, this.accessKeySecret, this.securityToken, this.domain, this.regionId, this.version);
        v9.authorize();
        String v2_0 = com.yunke.module_auxiliary.speech.token.HttpUtil.send(v9);
        com.alibaba.fastjson.JSON.toJSONString(v2_0);
        if (v2_0.getErrorMessage() != null) {
            v2_0.getErrorMessage();
            this.statusCode = v2_0.getStatusCode();
            this.errorMessage = v2_0.getErrorMessage();
        } else {
            String v2_1 = v2_0.getResult();
            try {
                String v3_1 = com.alibaba.fastjson.JSON.parseObject(v2_1);
            } catch (String v0_10) {
                throw new java.io.IOException(g.j("Failed to parse result: ", v2_1), v0_10);
            }
            if (!v3_1.containsKey("Token")) {
                this.statusCode = 500;
                String v0_5 = new StringBuilder("Received unexpected result: ");
                v0_5.append(v2_1);
                this.errorMessage = v0_5.toString();
            } else {
                this.token = v3_1.getJSONObject("Token").getString("Id");
                this.expireTime = ((long) v3_1.getJSONObject("Token").getIntValue("ExpireTime"));
            }
        }
        return;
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
