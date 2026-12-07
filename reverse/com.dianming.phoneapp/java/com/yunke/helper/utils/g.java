package com.yunke.helper.utils;
public class g {

    private g()
    {
        return;
    }

    synthetic g(com.yunke.helper.utils.h p1)
    {
        return;
    }

    public static final com.yunke.helper.utils.g c()
    {
        return com.yunke.helper.utils.g$a.a();
    }

    private static String d(java.io.BufferedInputStream p6)
    {
        if (p6 != null) {
            byte[] v1 = new byte[512];
            StringBuilder v2_1 = new StringBuilder();
            try {
                do {
                    int v3 = p6.read(v1);
                } while(v3 >= 512);
                return v2_1.toString();
            } catch (Exception) {
                return v2_1.toString();
            }
            if (v3 > 0) {
                v2_1.append(new String(v1, 0, v3));
            }
            if (v3 < 512) {
            }
            return v2_1.toString();
        } else {
            return "";
        }
    }

    public String a(String p6)
    {
        int v0 = 0;
        try {
            int v1_1 = Runtime.getRuntime().exec("sh");
            try {
                int v2_0 = new java.io.BufferedOutputStream(v1_1.getOutputStream());
                try {
                    int v3_1 = new java.io.BufferedInputStream(v1_1.getInputStream());
                    try {
                        v2_0.write(p6.getBytes());
                        v2_0.write(10);
                        v2_0.flush();
                        v2_0.close();
                        v1_1.waitFor();
                        Throwable v6_4 = com.yunke.helper.utils.g.d(v3_1);
                    } catch (Throwable v6_1) {
                        v0 = v2_0;
                        try {
                            if (v0 != 0) {
                                v0.close();
                            }
                            try {
                                if (v3_1 != 0) {
                                    v3_1.close();
                                }
                            } catch (java.io.IOException) {
                            }
                            if (v1_1 != 0) {
                                v1_1.destroy();
                            }
                            throw v6_1;
                        } catch (java.io.IOException) {
                        }
                    }
                    v2_0.close();
                    try {
                        v3_1.close();
                    } catch (java.io.IOException) {
                    }
                    v1_1.destroy();
                    return v6_4;
                } catch (Exception) {
                    v3_1 = 0;
                    try {
                        if (v2_0 != 0) {
                            v2_0.close();
                        }
                        try {
                            if (v3_1 != 0) {
                                v3_1.close();
                            }
                        } catch (java.io.IOException) {
                        }
                        if (v1_1 != 0) {
                            v1_1.destroy();
                        }
                        return 0;
                    } catch (java.io.IOException) {
                    }
                } catch (Throwable v6_1) {
                    v3_1 = 0;
                }
            } catch (Exception) {
                v2_0 = 0;
                v3_1 = v2_0;
            } catch (Throwable v6_1) {
                v3_1 = 0;
            }
        } catch (Exception) {
            v1_1 = 0;
            v2_0 = 0;
        } catch (Throwable v6_1) {
            v1_1 = 0;
            v3_1 = 0;
        } catch (Exception) {
        }
    }

    public String b(String p5)
    {
        try {
            String v5_2 = Class.forName("android.os.SystemProperties").getMethod("get", new Class[] {String})).invoke(0, new Object[] {p5}));
        } catch (Throwable) {
            return 0;
        }
        if (v5_2 == null) {
            return 0;
        } else {
            return ((String) v5_2);
        }
    }
}
