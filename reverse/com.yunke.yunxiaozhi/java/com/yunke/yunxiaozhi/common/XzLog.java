package com.yunke.yunxiaozhi.common;
public final class XzLog {
    private static final int MAX_LOG_BODY_LEN = 800;
    private static final String PREFIX = "云小智-";
    private static final java.util.Set SENSITIVE_KEYS;
    private static boolean debuggable;

    static XzLog()
    {
        String v3 = "pwd";
        String v5 = "smscode";
        String v7 = "cellphone";
        String v9 = "mobile";
        String v11 = "captcha";
        String v13 = "key";
        com.yunke.yunxiaozhi.common.XzLog.SENSITIVE_KEYS = new java.util.HashSet(java.util.Arrays.asList(new String[] {"token", "authorization"})));
        com.yunke.yunxiaozhi.common.XzLog.debuggable = 1;
        return;
    }

    private XzLog()
    {
        return;
    }

    public static void e(String p2, String p3)
    {
        if (com.yunke.yunxiaozhi.common.XzLog.debuggable) {
            String vtmp2 = new StringBuilder("云小智-").append(p2).toString();
            if (p3 == null) {
                p3 = "";
            }
            android.util.Log.e(vtmp2, p3);
        }
        return;
    }

    public static void e(String p2, String p3, Throwable p4)
    {
        if (com.yunke.yunxiaozhi.common.XzLog.debuggable) {
            String vtmp2 = new StringBuilder("云小智-").append(p2).toString();
            if (p3 == null) {
                p3 = "";
            }
            android.util.Log.e(vtmp2, p3, p4);
        }
        return;
    }

    public static void i(String p2, String p3)
    {
        if (com.yunke.yunxiaozhi.common.XzLog.debuggable) {
            String vtmp2 = new StringBuilder("云小智-").append(p2).toString();
            if (p3 == null) {
                p3 = "";
            }
            android.util.Log.i(vtmp2, p3);
        }
        return;
    }

    public static void init(android.content.Context p1)
    {
        try {
            int v1_4;
            if ((p1.getApplicationInfo().flags & 2) == 0) {
                v1_4 = 0;
                com.yunke.yunxiaozhi.common.XzLog.debuggable = v1_4;
            } else {
                v1_4 = 1;
            }
        } catch (Exception) {
            com.yunke.yunxiaozhi.common.XzLog.debuggable = 1;
        }
        return;
    }

    private static boolean isSensitiveKey(String p2)
    {
        if ((p2 == 0) || (!com.yunke.yunxiaozhi.common.XzLog.SENSITIVE_KEYS.contains(p2.toLowerCase(java.util.Locale.US)))) {
            int v2_3 = 0;
        } else {
            v2_3 = 1;
        }
        return v2_3;
    }

    private static org.json.JSONArray redactArray(org.json.JSONArray p4)
    {
        org.json.JSONArray v0_1 = new org.json.JSONArray();
        int v1 = 0;
        while (v1 < p4.length()) {
            org.json.JSONArray v2_5 = p4.opt(v1);
            if (!(v2_5 instanceof org.json.JSONObject)) {
                if (!(v2_5 instanceof org.json.JSONArray)) {
                    v0_1.put(v2_5);
                } else {
                    v0_1.put(com.yunke.yunxiaozhi.common.XzLog.redactArray(((org.json.JSONArray) v2_5)));
                }
            } else {
                v0_1.put(com.yunke.yunxiaozhi.common.XzLog.redactObject(((org.json.JSONObject) v2_5)));
            }
            v1++;
        }
        return v0_1;
    }

    private static org.json.JSONObject redactObject(org.json.JSONObject p5)
    {
        org.json.JSONObject v0_1 = new org.json.JSONObject();
        java.util.Iterator v1 = p5.keys();
        while (v1.hasNext()) {
            String v2_0 = ((String) v1.next());
            org.json.JSONArray v3_0 = p5.opt(v2_0);
            if (!com.yunke.yunxiaozhi.common.XzLog.isSensitiveKey(v2_0)) {
                if (!(v3_0 instanceof org.json.JSONObject)) {
                    if (!(v3_0 instanceof org.json.JSONArray)) {
                        v0_1.put(v2_0, v3_0);
                    } else {
                        v0_1.put(v2_0, com.yunke.yunxiaozhi.common.XzLog.redactArray(((org.json.JSONArray) v3_0)));
                    }
                } else {
                    v0_1.put(v2_0, com.yunke.yunxiaozhi.common.XzLog.redactObject(((org.json.JSONObject) v3_0)));
                }
            } else {
                v0_1.put(v2_0, "***");
            }
        }
        return v0_1;
    }

    public static String sanitizeBodyText(String p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            String v3_2 = p3.trim();
            try {
                if (!v3_2.startsWith("{")) {
                    if (v3_2.startsWith("[")) {
                        return com.yunke.yunxiaozhi.common.XzLog.truncate(com.yunke.yunxiaozhi.common.XzLog.redactArray(new org.json.JSONArray(v3_2)).toString());
                    }
                } else {
                    v3_2 = com.yunke.yunxiaozhi.common.XzLog.truncate(com.yunke.yunxiaozhi.common.XzLog.redactObject(new org.json.JSONObject(v3_2)).toString());
                    return v3_2;
                }
            } catch (String v0_11) {
                com.yunke.yunxiaozhi.common.XzLog.e("日志", "JSON 脱敏解析失败，回退截断输出", v0_11);
            }
            return com.yunke.yunxiaozhi.common.XzLog.truncate(v3_2);
        } else {
            return "";
        }
    }

    public static String sanitizeJson(org.json.JSONObject p0)
    {
        if (p0 != null) {
            try {
                return com.yunke.yunxiaozhi.common.XzLog.truncate(com.yunke.yunxiaozhi.common.XzLog.redactObject(p0).toString());
            } catch (Exception) {
                return "{...}";
            }
        } else {
            return "{}";
        }
    }

    public static String sanitizeUrl(String p4)
    {
        if ((p4 != null) && (!p4.isEmpty())) {
            String v1_7 = p4.indexOf(63);
            if ((v1_7 >= null) && (v1_7 != (p4.length() - 1))) {
                int v2_1 = 0;
                int v3_0 = p4.substring(0, v1_7);
                String v4_1 = p4.substring((v1_7 + 1));
                StringBuilder v0_1 = new StringBuilder(v3_0).append(63);
                String v4_2 = v4_1.split("&", -1);
                while (v2_1 < v4_2.length) {
                    if (v2_1 > 0) {
                        v0_1.append(38);
                    }
                    String v1_6 = v4_2[v2_1];
                    if (v1_6.indexOf(61) > 0) {
                        v0_1.append(v1_6);
                    } else {
                        v0_1.append(v1_6);
                    }
                    v2_1++;
                }
                p4 = v0_1.toString();
            }
            return p4;
        } else {
            return "";
        }
    }

    public static void toast(android.content.Context p1, String p2)
    {
        if (p1 != null) {
            android.widget.Toast.makeText(p1.getApplicationContext(), p2, 0).show();
        }
        return;
    }

    private static String truncate(String p3)
    {
        if (p3.length() > 800) {
            return new StringBuilder().append(p3.substring(0, 800)).append("...(truncated, len=").append(p3.length()).append(")").toString();
        } else {
            return p3;
        }
    }
}
