package com.yunke.lib_speech.token;
public class HttpRequest {
    public static final String ACCEPT = "application/json";
    public static final String CHARSET_UTF8 = "UTF-8";
    public static final String CONTENT_TYPE = "application/x-www-form-urlencoded";
    private static final String ENCODING = "UTF-8";
    private static final String FORMAT_ISO8601 = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    public static final String Format = "JSON";
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_CONTENT_TYPE = "Content-Type";
    public static final String METHOD_GET = "GET";
    public static final String METHOD_POST = "POST";
    public static final String SignatureMethod = "HMAC-SHA1";
    public static final String SignatureVersion = "1.0";
    public static final String TAG = "SIGN";
    private static final String TIME_ZONE = "GMT";
    private String AccessKeyId;
    private String AccessKeySecret;
    private String SecurityToken;
    private String action;
    private String domain;
    protected java.util.Map header;
    private String queryString;
    private String regionId;
    private String url;
    private String version;

    public HttpRequest(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.action = "CreateToken";
        this.AccessKeyId = p2;
        this.AccessKeySecret = p3;
        this.SecurityToken = p4;
        this.setDomain(p5);
        this.setVersion(p7);
        this.setRegionId(p6);
        String v2_1 = new java.util.HashMap();
        this.header = v2_1;
        v2_1.put("Accept", "application/json");
        this.header.put("Content-Type", "application/x-www-form-urlencoded");
        this.header.put("HOST", p5);
        return;
    }

    private String canonicalizedQuery(java.util.Map p7)
    {
        int v1 = 0;
        StringBuilder v2_0 = new String[0];
        String v0_3 = ((String[]) p7.keySet().toArray(v2_0));
        java.util.Arrays.sort(v0_3);
        try {
            StringBuilder v2_2 = new StringBuilder();
            int v3 = v0_3.length;
        } catch (String v6_3) {
            com.yunke.lib_common.util.LogUtil.e("SIGN", "UTF-8 encoding is not supported.");
            v6_3.printStackTrace();
            return 0;
        }
        while (v1 < v3) {
            String v4_0 = v0_3[v1];
            v2_2.append("&");
            v2_2.append(this.percentEncode(v4_0));
            v2_2.append("=");
            v2_2.append(this.percentEncode(((String) p7.get(v4_0))));
            v1++;
        }
        return v2_2.toString().substring(1);
    }

    private String createStringToSign(String p3, String p4, String p5)
    {
        try {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(p3);
            v1_1.append("&");
            v1_1.append(this.percentEncode(p4));
            v1_1.append("&");
            v1_1.append(this.percentEncode(p5));
            return v1_1.toString();
        } catch (int v2_3) {
            com.yunke.lib_common.util.LogUtil.e("SIGN", "UTF-8 encoding is not supported.");
            v2_3.printStackTrace();
            return 0;
        }
    }

    private String getISO8601Time(java.util.Date p4)
    {
        if (p4 == null) {
            p4 = new java.util.Date();
        }
        String v3_1 = new java.text.SimpleDateFormat;
        v3_1("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'");
        v3_1.setTimeZone(new java.util.SimpleTimeZone(0, "GMT"));
        return v3_1.format(p4);
    }

    private String getUniqueNonce()
    {
        return java.util.UUID.randomUUID().toString();
    }

    private String percentEncode(String p2)
    {
        if (p2 == null) {
            return 0;
        } else {
            return java.net.URLEncoder.encode(p2, "UTF-8").replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
        }
    }

    public void authorize()
    {
        String v1_1 = new java.util.HashMap();
        v1_1.put("AccessKeyId", this.AccessKeyId);
        String v2_14 = this.SecurityToken;
        if ((v2_14 != null) && (!v2_14.trim().isEmpty())) {
            v1_1.put("SecurityToken", this.SecurityToken);
        }
        v1_1.put("Action", this.action);
        v1_1.put("Version", this.version);
        v1_1.put("RegionId", this.regionId);
        v1_1.put("Timestamp", this.getISO8601Time(0));
        v1_1.put("Format", "JSON");
        v1_1.put("SignatureMethod", "HMAC-SHA1");
        v1_1.put("SignatureVersion", "1.0");
        v1_1.put("SignatureNonce", this.getUniqueNonce());
        String v1_2 = this.canonicalizedQuery(v1_1);
        if (v1_2 != null) {
            StringBuilder v4_6 = this.createStringToSign("GET", "/", v1_2);
            int v5_2 = new StringBuilder("String to sign is :");
            v5_2.append(v4_6);
            com.yunke.lib_common.util.LogUtil.i("SIGN", v5_2.toString());
            String v2_15 = ee.k(new StringBuilder(), this.AccessKeySecret, "&");
            try {
                javax.crypto.Mac v8 = javax.crypto.Mac.getInstance("HmacSHA1");
                v8.init(new javax.crypto.spec.SecretKeySpec(v2_15.getBytes("UTF-8"), "HmacSHA1"));
                String v2_19 = android.util.Base64.encodeToString(v8.doFinal(v4_6.getBytes("UTF-8")), 0);
                String v2_20 = v2_19.substring(0, (v2_19.length() - 1));
                try {
                    StringBuilder v4_9 = new StringBuilder("Signature=");
                    v4_9.append(this.percentEncode(v2_20));
                    v4_9.append("&");
                    v4_9.append(v1_2);
                    String v3_0 = v4_9.toString();
                } catch (java.io.UnsupportedEncodingException v0_1) {
                    v0_1.printStackTrace();
                }
                this.queryString = v3_0;
                return;
            } catch (java.security.InvalidKeyException v10_4) {
                br2.f(v10_4);
                return;
            } catch (java.security.InvalidKeyException v10_3) {
                br2.f(v10_3);
                return;
            } catch (java.security.InvalidKeyException v10_2) {
                br2.f(v10_2);
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.e("SIGN", "create the canonicalized query failed");
            return;
        }
    }

    public String getAction()
    {
        return this.action;
    }

    public byte[] getBodyBytes()
    {
        return 0;
    }

    public String getDomain()
    {
        return this.domain;
    }

    public java.util.Map getHeader()
    {
        return this.header;
    }

    public String getMethod()
    {
        return "GET";
    }

    public String getQueryString()
    {
        return this.queryString;
    }

    public String getRegionId()
    {
        return this.regionId;
    }

    public String getUrl()
    {
        return this.url;
    }

    public String getVersion()
    {
        return this.version;
    }

    public com.yunke.lib_speech.token.HttpResponse parse(int p2, byte[] p3)
    {
        this = new com.yunke.lib_speech.token.HttpResponse;
        this();
        this.setStatusCode(p2);
        String v2_2 = new String(p3, "UTF-8");
        if (this.getStatusCode() != 200) {
            this.setErrorMessage(v2_2);
            return this;
        } else {
            this.setResult(v2_2);
            return this;
        }
    }

    public void setAction(String p1)
    {
        this.action = p1;
        return;
    }

    public void setDomain(String p1)
    {
        this.domain = p1;
        return;
    }

    public void setRegionId(String p1)
    {
        this.regionId = p1;
        return;
    }

    public void setVersion(String p1)
    {
        this.version = p1;
        return;
    }
}
