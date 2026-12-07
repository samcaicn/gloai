package com.yunke.module_auxiliary.speech.token;
public class Signer {
    private static final String ALGORITHM_NAME = "HmacSHA1";
    public static final String ENCODING = "UTF-8";

    public Signer()
    {
        return;
    }

    public static String signString(String p4, String p5)
    {
        try {
            javax.crypto.Mac v2 = javax.crypto.Mac.getInstance("HmacSHA1");
            v2.init(new javax.crypto.spec.SecretKeySpec(p5.getBytes("UTF-8"), "HmacSHA1"));
            String v4_3 = android.util.Base64.encodeToString(v2.doFinal(p4.getBytes("UTF-8")), 0);
            return v4_3.substring(0, (v4_3.length() - 1));
        } catch (String v4_9) {
            throw new IllegalArgumentException(v4_9.toString());
        } catch (String v4_7) {
            throw new IllegalArgumentException(v4_7.toString());
        } catch (String v4_5) {
            throw new IllegalArgumentException(v4_5.toString());
        }
    }

    public static String toGMTString()
    {
        return com.yunke.module_auxiliary.speech.token.Signer.toGMTString(new java.util.Date());
    }

    private static String toGMTString(java.util.Date p4)
    {
        int v0_3 = new java.text.SimpleDateFormat("E, dd MMM yyyy HH:mm:ss z", java.util.Locale.UK);
        v0_3.setTimeZone(new java.util.SimpleTimeZone(0, "GMT"));
        String v4_1 = v0_3.format(p4);
        if (!v4_1.endsWith("GMT")) {
            v4_1 = androidx.work.impl.f.m(v4_1, -6, 0);
        }
        return v4_1;
    }

    public String getSignerName()
    {
        return "HMAC-SHA1";
    }

    public String getSignerType()
    {
        return 0;
    }

    public String getSignerVersion()
    {
        return "1.0";
    }
}
