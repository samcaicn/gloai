package com.yunke.home.data;
public final class ScriptStreamParser {
    public static final com.yunke.home.data.ScriptStreamParser a;

    static ScriptStreamParser()
    {
        com.yunke.home.data.ScriptStreamParser.a = new com.yunke.home.data.ScriptStreamParser();
        return;
    }

    private ScriptStreamParser()
    {
        return;
    }

    public static final synthetic String a(com.yunke.home.data.ScriptStreamParser p0, String p1)
    {
        return p0.c(p1);
    }

    public final kotlinx.coroutines.flow.c b(okhttp3.ResponseBody p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "responseBody");
        kotlinx.coroutines.flow.c v1_1 = new com.yunke.home.data.ScriptStreamParser$parse$1;
        v1_1(p2, 0);
        return kotlinx.coroutines.flow.e.x(v1_1);
    }

    public final String c(String p6)
    {
        String v5_0 = kotlin.text.v.a1(p6);
        if (v5_0 != null) {
            String v5_3 = v5_0.charValue();
            if ((v5_3 == 123) || (v5_3 == 91)) {
                String v5_1 = 0;
                com.google.gson.JsonElement v6_1 = com.google.gson.JsonParser.parseString(p6);
                if (v6_1.isJsonObject()) {
                    com.google.gson.JsonElement v6_5 = v6_1.getAsJsonObject();
                    boolean v1_10 = v6_5.getAsJsonArray("choices");
                    if ((!v1_10) || (v1_10.size() <= 0)) {
                        boolean v1_11 = v6_5.get("content");
                        if ((!v1_11) || ((v1_11.isJsonNull()) || (!v1_11.isJsonPrimitive()))) {
                            boolean v1_13 = v6_5.get("data");
                            if ((!v1_13) || ((v1_13.isJsonNull()) || (!v1_13.isJsonPrimitive()))) {
                                boolean v1_15 = v6_5.get("text");
                                if ((!v1_15) || ((v1_15.isJsonNull()) || (!v1_15.isJsonPrimitive()))) {
                                    com.google.gson.JsonElement v6_6 = v6_5.get("result");
                                    if ((v6_6 == null) || ((v6_6.isJsonNull()) || (!v6_6.isJsonPrimitive()))) {
                                        return "";
                                    } else {
                                        String v5_4 = v6_6.getAsString();
                                        if (v5_4 != null) {
                                            return v5_4;
                                        } else {
                                            return "";
                                        }
                                    }
                                } else {
                                    v5_1 = v1_15.getAsString();
                                    if (v5_1 != null) {
                                        return v5_1;
                                    } else {
                                        return "";
                                    }
                                }
                            } else {
                                v5_1 = v1_13.getAsString();
                                if (v5_1 != null) {
                                    return v5_1;
                                } else {
                                    return "";
                                }
                            }
                        } else {
                            v5_1 = v1_11.getAsString();
                            if (v5_1 != null) {
                                return v5_1;
                            } else {
                                return "";
                            }
                        }
                    } else {
                        boolean v1_0;
                        com.google.gson.JsonElement v6_8 = v1_10.get(0).getAsJsonObject();
                        boolean v1_22 = v6_8.get("finish_reason");
                        if ((!v1_22) || (v1_22.isJsonNull())) {
                            v1_0 = 0;
                        } else {
                            v1_0 = v1_22.getAsString();
                        }
                        if (v1_0) {
                            if (v1_0.length() != 0) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "null")) {
                                    return "";
                                }
                            } else {
                            }
                        }
                        boolean v1_3 = v6_8.getAsJsonObject("delta");
                        if (v1_3) {
                            boolean v1_4 = v1_3.get("content");
                            if ((v1_4) && (!v1_4.isJsonNull())) {
                                v5_1 = v1_4.getAsString();
                                if (v5_1 != null) {
                                    return v5_1;
                                } else {
                                    return "";
                                }
                                return 0;
                            }
                        }
                        com.google.gson.JsonElement v6_2 = v6_8.getAsJsonObject("message");
                        if (v6_2 != null) {
                            com.google.gson.JsonElement v6_3 = v6_2.get("content");
                            if ((v6_3 != null) && (!v6_3.isJsonNull())) {
                                v5_1 = v6_3.getAsString();
                                if (v5_1 != null) {
                                    return v5_1;
                                } else {
                                    return "";
                                }
                            }
                        }
                        return "";
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        }
        return 0;
    }
}
