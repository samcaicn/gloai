package com.yunke.auxiliary.speech.token;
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
        java.util.Map v2_1 = new java.util.HashMap();
        this.header = v2_1;
        v2_1.put("Accept", "application/json");
        this.header.put("Content-Type", "application/x-www-form-urlencoded");
        this.header.put("HOST", p5);
        return;
    }

    private String canonicalizedQuery(java.util.Map p8)
    {
        int v1_0 = 0;
        StringBuilder v2_0 = new String[0];
        int v0_4 = ((String[]) p8.keySet().toArray(v2_0));
        java.util.Arrays.sort(v0_4);
        try {
            StringBuilder v2_2 = new StringBuilder();
            int v3 = v0_4.length;
        } catch (String v8_3) {
            android.util.Log.i("SIGN", "UTF-8 encoding is not supported.");
            v8_3.printStackTrace();
            return 0;
        }
        while (v1_0 < v3) {
            String v4_0 = v0_4[v1_0];
            v2_2.append("&").append(this.percentEncode(v4_0)).append("=").append(this.percentEncode(((String) p8.get(v4_0))));
            v1_0++;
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
        } catch (int v3_3) {
            android.util.Log.i("SIGN", "UTF-8 encoding is not supported.");
            v3_3.printStackTrace();
            return 0;
        }
    }

    private String getISO8601Time(java.util.Date p5)
    {
        if (p5 == null) {
            p5 = new java.util.Date();
        }
        java.text.SimpleDateFormat v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'");
        v0_1.setTimeZone(new java.util.SimpleTimeZone(0, "GMT"));
        return v0_1.format(p5);
    }

    private String getUniqueNonce()
    {
        return java.util.UUID.randomUUID().toString();
    }

    private String percentEncode(String p3)
    {
        if (p3 == 0) {
            return 0;
        } else {
            return java.net.URLEncoder.encode(p3, "UTF-8").replace("+", "%20").replace("*", "%2A").replace("%7E", "~");
        }
    }

    public void authorize()
    {
        String v1_1 = new java.util.HashMap();
        v1_1.put("AccessKeyId", this.AccessKeyId);
        String v2_13 = this.SecurityToken;
        if ((v2_13 != null) && (!v2_13.trim().isEmpty())) {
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
            android.util.Log.i("SIGN", new StringBuilder("String to sign is :").append(v4_6).toString());
            try {
                String v3_6 = new StringBuilder("Signature=").append(this.percentEncode(com.yunke.auxiliary.speech.token.Signer.signString(v4_6, new StringBuilder().append(this.AccessKeySecret).append("&").toString()))).append("&").append(v1_2).toString();
            } catch (java.io.UnsupportedEncodingException v0_5) {
                v0_5.printStackTrace();
            }
            this.queryString = v3_6;
            return;
        } else {
            android.util.Log.i("SIGN", "create the canonicalized query failed");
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

    public com.yunke.auxiliary.speech.token.HttpResponse parse(int p3, byte[] p4)
    {
        com.yunke.auxiliary.speech.token.HttpResponse v0_1 = new com.yunke.auxiliary.speech.token.HttpResponse();
        v0_1.setStatusCode(p3);
        String v3_2 = new String(p4, "UTF-8");
        if (v0_1.getStatusCode() != 200) {
            v0_1.setErrorMessage(v3_2);
            return v0_1;
        } else {
            v0_1.setResult(v3_2);
            return v0_1;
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
