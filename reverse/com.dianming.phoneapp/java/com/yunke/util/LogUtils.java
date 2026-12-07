package com.yunke.util;
public final class LogUtils {
    public static final com.yunke.util.LogUtils a;
    private static String b;
    private static String c;
    private static Integer d;

    static LogUtils()
    {
        com.yunke.util.LogUtils.a = new com.yunke.util.LogUtils();
        return;
    }

    private LogUtils()
    {
        return;
    }

    private final String a(String p3)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(com.yunke.util.LogUtils.c);
        v0_1.append(40);
        v0_1.append(com.yunke.util.LogUtils.b);
        v0_1.append(58);
        v0_1.append(com.yunke.util.LogUtils.d);
        v0_1.append("): ");
        v0_1.append(p3);
        return v0_1.toString();
    }

    private final void d(Throwable p3)
    {
        com.yunke.util.LogUtils.b = p3.getStackTrace()[1].getFileName();
        com.yunke.util.LogUtils.c = p3.getStackTrace()[1].getMethodName();
        com.yunke.util.LogUtils.d = Integer.valueOf(p3.getStackTrace()[1].getLineNumber());
        return;
    }

    private final boolean g()
    {
        return 1;
    }

    public final void b(Object p3)
    {
        if (this.g()) {
            this.d(new Throwable());
            if (p3 != null) {
                boolean v0_2;
                boolean v1 = 1;
                if (!(p3 instanceof Integer)) {
                    v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.LongCompanionObject.INSTANCE);
                } else {
                    v0_2 = 1;
                }
                boolean v0_4;
                if (!v0_2) {
                    v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                } else {
                    v0_4 = 1;
                }
                boolean v0_6;
                if (!v0_4) {
                    v0_6 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.DoubleCompanionObject.INSTANCE);
                } else {
                    v0_6 = 1;
                }
                if (!v0_6) {
                    v1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.BooleanCompanionObject.INSTANCE);
                }
                if (!v1) {
                    if (!(p3 instanceof String)) {
                        this.a(p3.toString());
                        return;
                    } else {
                        this.a(((String) p3));
                        return;
                    }
                } else {
                    this.a(String.valueOf(p3));
                    return;
                }
            } else {
                this.a("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void c(Object p3)
    {
        try {
            if (this.g()) {
                this.d(new Throwable());
                if (p3 != null) {
                    boolean v0_2;
                    boolean v1 = 1;
                    if (!(p3 instanceof Integer)) {
                        v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.LongCompanionObject.INSTANCE);
                    } else {
                        v0_2 = 1;
                    }
                    boolean v0_4;
                    if (!v0_2) {
                        v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                    } else {
                        v0_4 = 1;
                    }
                    boolean v0_6;
                    if (!v0_4) {
                        v0_6 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.DoubleCompanionObject.INSTANCE);
                    } else {
                        v0_6 = 1;
                    }
                    if (!v0_6) {
                        v1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.BooleanCompanionObject.INSTANCE);
                    } else {
                    }
                    if (!v1) {
                        if (!(p3 instanceof String)) {
                            this.a(p3.toString());
                        } else {
                            this.a(((String) p3));
                            return;
                        }
                    } else {
                        this.a(String.valueOf(p3));
                        return;
                    }
                } else {
                    this.a("<===== empty =====>");
                    return;
                }
            } else {
            }
        } catch (Exception) {
        }
        return;
    }

    public final void e(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        if (((!kotlin.text.StringsKt.startsWith$default(p5, "{", 0, 2, 0)) || (!kotlin.text.StringsKt.endsWith$default(p5, "}", 0, 2, 0))) && ((!kotlin.text.StringsKt.startsWith$default(p5, "[", 0, 2, 0)) || (!kotlin.text.StringsKt.endsWith$default(p5, "]", 0, 2, 0)))) {
            this.i(p5);
            return;
        } else {
            this.h(p5);
            return;
        }
    }

    public final void f(Object p3)
    {
        if (this.g()) {
            this.d(new Throwable());
            if (p3 != null) {
                boolean v0_2;
                boolean v1 = 1;
                if (!(p3 instanceof Integer)) {
                    v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.LongCompanionObject.INSTANCE);
                } else {
                    v0_2 = 1;
                }
                boolean v0_4;
                if (!v0_2) {
                    v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                } else {
                    v0_4 = 1;
                }
                boolean v0_6;
                if (!v0_4) {
                    v0_6 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.DoubleCompanionObject.INSTANCE);
                } else {
                    v0_6 = 1;
                }
                if (!v0_6) {
                    v1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.BooleanCompanionObject.INSTANCE);
                }
                if (!v1) {
                    if (!(p3 instanceof String)) {
                        this.a(p3.toString());
                        return;
                    } else {
                        this.a(((String) p3));
                        return;
                    }
                } else {
                    this.a(String.valueOf(p3));
                    return;
                }
            } else {
                this.a("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void h(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "json");
        if (!kotlin.text.StringsKt.isBlank(p6)) {
            String v0_2 = 0;
            String v1_3;
            if (!kotlin.text.StringsKt.startsWith$default(p6, "{", 0, 2, 0)) {
                if (!kotlin.text.StringsKt.startsWith$default(p6, "[", 0, 2, 0)) {
                    v1_3 = "";
                } else {
                    v1_3 = new org.json.JSONArray(p6).toString(4);
                }
            } else {
                v1_3 = new org.json.JSONObject(p6).toString(4);
            }
            this.d(new Throwable());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "message");
            this.a(v1_3);
            return;
        } else {
            this.f("blank json data");
            return;
        }
    }

    public final void i(Object p3)
    {
        if (this.g()) {
            this.d(new Throwable());
            if (p3 != null) {
                boolean v0_2;
                boolean v1 = 1;
                if (!(p3 instanceof Integer)) {
                    v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.LongCompanionObject.INSTANCE);
                } else {
                    v0_2 = 1;
                }
                boolean v0_4;
                if (!v0_2) {
                    v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                } else {
                    v0_4 = 1;
                }
                boolean v0_6;
                if (!v0_4) {
                    v0_6 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.DoubleCompanionObject.INSTANCE);
                } else {
                    v0_6 = 1;
                }
                if (!v0_6) {
                    v1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.BooleanCompanionObject.INSTANCE);
                }
                if (!v1) {
                    if (!(p3 instanceof String)) {
                        this.a(p3.toString());
                        return;
                    } else {
                        this.a(((String) p3));
                        return;
                    }
                } else {
                    this.a(String.valueOf(p3));
                    return;
                }
            } else {
                this.a("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void j(Object p3)
    {
        if (this.g()) {
            this.d(new Throwable());
            if (p3 != null) {
                boolean v0_2;
                boolean v1 = 1;
                if (!(p3 instanceof Integer)) {
                    v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.LongCompanionObject.INSTANCE);
                } else {
                    v0_2 = 1;
                }
                boolean v0_4;
                if (!v0_2) {
                    v0_4 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.FloatCompanionObject.INSTANCE);
                } else {
                    v0_4 = 1;
                }
                boolean v0_6;
                if (!v0_4) {
                    v0_6 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.DoubleCompanionObject.INSTANCE);
                } else {
                    v0_6 = 1;
                }
                if (!v0_6) {
                    v1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, kotlin.jvm.internal.BooleanCompanionObject.INSTANCE);
                }
                if (!v1) {
                    if (!(p3 instanceof String)) {
                        this.a(p3.toString());
                        return;
                    } else {
                        this.a(((String) p3));
                        return;
                    }
                } else {
                    this.a(String.valueOf(p3));
                    return;
                }
            } else {
                this.a("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void k(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "xml");
        if (!kotlin.text.StringsKt.isBlank(p9)) {
            try {
                String v0_11 = new javax.xml.transform.stream.StreamSource(new java.io.StringReader(p9));
                StringBuilder v2_1 = new javax.xml.transform.stream.StreamResult(new java.io.StringWriter());
                String v3_3 = javax.xml.transform.TransformerFactory.newInstance().newTransformer();
                v3_3.setOutputProperty("indent", "yes");
                v3_3.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
                v3_3.transform(v0_11, v2_1);
                StringBuilder v2_2 = v2_1.getWriter().toString();
                String v0_3 = new StringBuilder();
                v0_3.append(62);
                v0_3.append(System.getProperty("line.separator"));
                String v0_5 = kotlin.text.StringsKt.replaceFirst$default(v2_2, ">", v0_3.toString(), 0, 4, 0);
                this.d(new Throwable());
                this.a(v0_5);
                return;
            } catch (String v0_6) {
                StringBuilder v2_6 = new StringBuilder();
                String v0_7 = v0_6.getCause();
                if (v0_7 == null) {
                    String v0_8 = 0;
                } else {
                    v0_8 = v0_7.getMessage();
                }
                v2_6.append(v0_8);
                v2_6.append(System.getProperty("line.separator"));
                v2_6.append(p9);
                this.c(v2_6.toString());
                return;
            }
        } else {
            this.f("blank xml data");
            return;
        }
    }
}
