package com.yunke.repository.net.util;
public final class LogUtils {
    public static final com.yunke.repository.net.util.LogUtils INSTANCE;
    private static String className;
    private static Integer lineNumber;
    private static String methodName;

    static LogUtils()
    {
        com.yunke.repository.net.util.LogUtils.INSTANCE = new com.yunke.repository.net.util.LogUtils();
        return;
    }

    private LogUtils()
    {
        return;
    }

    private final String createLog(String p5)
    {
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(com.yunke.repository.net.util.LogUtils.methodName);
        v3_1.append("(");
        v3_1.append(com.yunke.repository.net.util.LogUtils.className);
        v3_1.append(":");
        v3_1.append(com.yunke.repository.net.util.LogUtils.lineNumber);
        v3_1.append("): ");
        v3_1.append(p5);
        return v3_1.toString();
    }

    private final void getMethodName(Throwable p3)
    {
        com.yunke.repository.net.util.LogUtils.className = p3.getStackTrace()[1].getFileName();
        com.yunke.repository.net.util.LogUtils.methodName = p3.getStackTrace()[1].getMethodName();
        com.yunke.repository.net.util.LogUtils.lineNumber = Integer.valueOf(p3.getStackTrace()[1].getLineNumber());
        return;
    }

    private final boolean isDebuggable()
    {
        return 1;
    }

    public final void debug(Object p3)
    {
        if (this.isDebuggable()) {
            this.getMethodName(new Throwable());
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
                        this.createLog(p3.toString());
                        return;
                    } else {
                        this.createLog(((String) p3));
                        return;
                    }
                } else {
                    this.createLog(String.valueOf(p3));
                    return;
                }
            } else {
                this.createLog("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void error(Object p3)
    {
        if (this.isDebuggable()) {
            this.getMethodName(new Throwable());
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
                        this.createLog(p3.toString());
                        return;
                    } else {
                        this.createLog(((String) p3));
                        return;
                    }
                } else {
                    this.createLog(String.valueOf(p3));
                    return;
                }
            } else {
                this.createLog("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void httpLog(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "message");
        if (((!kotlin.text.StringsKt.startsWith$default(p5, "{", 0, 2, 0)) || (!kotlin.text.StringsKt.endsWith$default(p5, "}", 0, 2, 0))) && ((!kotlin.text.StringsKt.startsWith$default(p5, "[", 0, 2, 0)) || (!kotlin.text.StringsKt.endsWith$default(p5, "]", 0, 2, 0)))) {
            this.verbose(p5);
            return;
        } else {
            this.json(p5);
            return;
        }
    }

    public final void info(Object p3)
    {
        if (this.isDebuggable()) {
            this.getMethodName(new Throwable());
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
                        this.createLog(p3.toString());
                        return;
                    } else {
                        this.createLog(((String) p3));
                        return;
                    }
                } else {
                    this.createLog(String.valueOf(p3));
                    return;
                }
            } else {
                this.createLog("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void json(String p6)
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
            this.getMethodName(new Throwable());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "message");
            this.createLog(v1_3);
            return;
        } else {
            this.info("blank json data");
            return;
        }
    }

    public final void verbose(Object p3)
    {
        if (this.isDebuggable()) {
            this.getMethodName(new Throwable());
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
                        this.createLog(p3.toString());
                        return;
                    } else {
                        this.createLog(((String) p3));
                        return;
                    }
                } else {
                    this.createLog(String.valueOf(p3));
                    return;
                }
            } else {
                this.createLog("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void warn(Object p3)
    {
        if (this.isDebuggable()) {
            this.getMethodName(new Throwable());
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
                        this.createLog(p3.toString());
                        return;
                    } else {
                        this.createLog(((String) p3));
                        return;
                    }
                } else {
                    this.createLog(String.valueOf(p3));
                    return;
                }
            } else {
                this.createLog("<===== empty =====>");
                return;
            }
        } else {
            return;
        }
    }

    public final void xml(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "xml");
        if (!kotlin.text.StringsKt.isBlank(p9)) {
            try {
                int v0_9 = new javax.xml.transform.stream.StreamSource(new java.io.StringReader(p9));
                StringBuilder v2_1 = new javax.xml.transform.stream.StreamResult(new java.io.StringWriter());
                String v3_3 = javax.xml.transform.TransformerFactory.newInstance().newTransformer();
                v3_3.setOutputProperty("indent", "yes");
                v3_3.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
                v3_3.transform(v0_9, v2_1);
                StringBuilder v2_2 = v2_1.getWriter().toString();
                int v0_2 = System.getProperty("line.separator");
                String v4_3 = new StringBuilder();
                v4_3.append(">");
                v4_3.append(v0_2);
                int v0_4 = kotlin.text.StringsKt.replaceFirst$default(v2_2, ">", v4_3.toString(), 0, 4, 0);
                this.getMethodName(new Throwable());
                this.createLog(v0_4);
                return;
            } catch (int v0_5) {
                int v0_6 = v0_5.getCause();
                if (v0_6 == 0) {
                    int v0_7 = 0;
                } else {
                    v0_7 = v0_6.getMessage();
                }
                String v1_1 = System.getProperty("line.separator");
                StringBuilder v2_6 = new StringBuilder();
                v2_6.append(v0_7);
                v2_6.append(v1_1);
                v2_6.append(p9);
                this.error(v2_6.toString());
                return;
            }
        } else {
            this.info("blank xml data");
            return;
        }
    }
}
