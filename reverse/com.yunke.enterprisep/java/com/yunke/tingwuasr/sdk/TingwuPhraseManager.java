package com.yunke.tingwuasr.sdk;
public final class TingwuPhraseManager {
    public static final com.yunke.tingwuasr.sdk.TingwuPhraseManager$Companion Companion = None;
    private static final String TAG = "TingwuPhraseManager";
    private final String accessKeyId;
    private final String accessKeySecret;

    public static TingwuPhraseManager()
    {
        com.yunke.tingwuasr.sdk.TingwuPhraseManager.Companion = new com.yunke.tingwuasr.sdk.TingwuPhraseManager$Companion(0);
        return;
    }

    public TingwuPhraseManager(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "accessKeyId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "accessKeySecret");
        this.accessKeyId = p2;
        this.accessKeySecret = p3;
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult a(com.yunke.tingwuasr.sdk.TingwuPhraseManager p0, org.json.JSONObject p1)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.getPhraseList$lambda$8(p0, p1);
    }

    public static final synthetic Object access$executeRequest(com.yunke.tingwuasr.sdk.TingwuPhraseManager p0, String p1, String p2, String p3, String p4, kotlin.jvm.functions.Function1 p5, kotlin.coroutines.Continuation p6)
    {
        return p0.executeRequest(p1, p2, p3, p4, p5, p6);
    }

    public static final synthetic String access$getAccessKeyId$p(com.yunke.tingwuasr.sdk.TingwuPhraseManager p0)
    {
        return p0.accessKeyId;
    }

    public static final synthetic String access$getAccessKeySecret$p(com.yunke.tingwuasr.sdk.TingwuPhraseManager p0)
    {
        return p0.accessKeySecret;
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult b(org.json.JSONObject p0)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.createPhraseList$lambda$5(p0);
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult c(String p0, org.json.JSONObject p1)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.deletePhraseList$lambda$14(p0, p1);
    }

    public static synthetic Object createPhraseList$default(com.yunke.tingwuasr.sdk.TingwuPhraseManager p0, String p1, java.util.Map p2, String p3, kotlin.coroutines.Continuation p4, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = "";
        }
        return p0.createPhraseList(p1, p2, p3, p4);
    }

    private static final com.yunke.tingwuasr.sdk.PhraseResult createPhraseList$lambda$5(org.json.JSONObject p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "json");
        com.yunke.tingwuasr.sdk.PhraseResult$Success v3_7 = p3.optJSONObject("Data");
        String v0_1 = "";
        if (v3_7 != null) {
            com.yunke.tingwuasr.sdk.PhraseResult$Success v3_8 = v3_7.optString("PhraseId", "");
            if (v3_8 != null) {
                v0_1 = v3_8;
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v0_1)) {
            com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuPhraseManager", "Phrase list created: phraseId=".concat(v0_1));
            return new com.yunke.tingwuasr.sdk.PhraseResult$Success(v0_1);
        } else {
            return new com.yunke.tingwuasr.sdk.PhraseResult$Error("UnknownError", "Response missing PhraseId");
        }
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult d(org.json.JSONObject p0)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.listPhraseLists$lambda$0(p0);
    }

    private static final com.yunke.tingwuasr.sdk.PhraseResult deletePhraseList$lambda$14(String p2, org.json.JSONObject p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_2 = new StringBuilder("Phrase list deleted: phraseId=");
        v0_2.append(p2);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuPhraseManager", v0_2.toString());
        return new com.yunke.tingwuasr.sdk.PhraseResult$Success(Boolean.TRUE);
    }

    public static synthetic com.yunke.tingwuasr.sdk.PhraseResult e(String p0, org.json.JSONObject p1)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.updatePhraseList$lambda$13(p0, p1);
    }

    private final Object executeRequest(String p11, String p12, String p13, String p14, kotlin.jvm.functions.Function1 p15, kotlin.coroutines.Continuation p16)
    {
        Object v0_0 = kotlinx.coroutines.Dispatchers.getIO();
        com.yunke.tingwuasr.sdk.TingwuPhraseManager$executeRequest$2 v9 = new com.yunke.tingwuasr.sdk.TingwuPhraseManager$executeRequest$2;
        v9(p11, p12, p13, p14, this, p15, 0);
        return kotlinx.coroutines.BuildersKt.withContext(v0_0, v9, p16);
    }

    public static synthetic Object executeRequest$default(com.yunke.tingwuasr.sdk.TingwuPhraseManager p7, String p8, String p9, String p10, String p11, kotlin.jvm.functions.Function1 p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if ((p14 & 8) != 0) {
            p11 = "";
        }
        return p7.executeRequest(p8, p9, p10, p11, p12, p13);
    }

    private static final com.yunke.tingwuasr.sdk.PhraseResult getPhraseList$lambda$8(com.yunke.tingwuasr.sdk.TingwuPhraseManager p7, org.json.JSONObject p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "json");
        com.yunke.tingwuasr.sdk.PhraseResult$Success v7_5 = p8.optJSONObject("Data");
        if (v7_5 != null) {
            com.yunke.tingwuasr.sdk.PhraseResult$Success v7_11 = v7_5.optJSONArray("Phrases");
            if ((v7_11 != null) && (v7_11.length() != 0)) {
                com.yunke.tingwuasr.sdk.PhraseResult$Success v7_1 = v7_11.getJSONObject(0);
                String v0_1 = v7_1.optString("PhraseId", "");
                String v2_1 = v7_1.optString("Name", "");
                String v1_1 = v7_1.optString("Description", "");
                java.util.LinkedHashMap v3_2 = new java.util.LinkedHashMap();
                com.yunke.tingwuasr.sdk.PhraseResult$Success v7_3 = v7_1.optJSONObject("WordWeights");
                if (v7_3 != null) {
                    java.util.Iterator v4_1 = v7_3.keys();
                    if (v4_1 == null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                        return new com.yunke.tingwuasr.sdk.PhraseResult$Success(new com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo(v0_1, v2_1, v1_1, v3_2));
                    }
                    while (v4_1.hasNext()) {
                        String v5_2 = ((String) v4_1.next());
                        v3_2.put(v5_2, Integer.valueOf(v7_3.optInt(v5_2, 0)));
                    }
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                return new com.yunke.tingwuasr.sdk.PhraseResult$Success(new com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo(v0_1, v2_1, v1_1, v3_2));
            } else {
                return new com.yunke.tingwuasr.sdk.PhraseResult$Error("PHS.InvalidId", "Phrase not found");
            }
        } else {
            return new com.yunke.tingwuasr.sdk.PhraseResult$Error("UnknownError", "Response missing Data");
        }
    }

    private static final com.yunke.tingwuasr.sdk.PhraseResult listPhraseLists$lambda$0(org.json.JSONObject p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "json");
        com.yunke.tingwuasr.sdk.PhraseResult$Success v10_4 = p10.optJSONObject("Data");
        if (v10_4 != null) {
            com.yunke.tingwuasr.sdk.PhraseResult$Success v10_9 = v10_4.optJSONArray("Phrases");
            if ((v10_9 != null) && (v10_9.length() != 0)) {
                java.util.ArrayList v0_3 = new java.util.ArrayList();
                String v1_0 = v10_9.length();
                String v2_0 = 0;
                while (v2_0 < v1_0) {
                    String v3_1 = v10_9.getJSONObject(v2_0);
                    String v5_1 = v3_1.optString("PhraseId", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "optString(...)");
                    String v8_1 = v3_1.optString("Name", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "optString(...)");
                    String v3_2 = v3_1.optString("Description", "");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "optString(...)");
                    v0_3.add(new com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseSummary(v5_1, v8_1, v3_2));
                    v2_0++;
                }
                String v1_1 = v0_3.size();
                String v2_2 = new StringBuilder("Found ");
                v2_2.append(v1_1);
                v2_2.append(" phrase lists");
                com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuPhraseManager", v2_2.toString());
                return new com.yunke.tingwuasr.sdk.PhraseResult$Success(v0_3);
            } else {
                return new com.yunke.tingwuasr.sdk.PhraseResult$Success(kotlin.collections.CollectionsKt.emptyList());
            }
        } else {
            return new com.yunke.tingwuasr.sdk.PhraseResult$Success(kotlin.collections.CollectionsKt.emptyList());
        }
    }

    public static synthetic Object updatePhraseList$default(com.yunke.tingwuasr.sdk.TingwuPhraseManager p6, String p7, String p8, java.util.Map p9, String p10, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p10 = "";
        }
        return p6.updatePhraseList(p7, p8, p9, p10, p11);
    }

    private static final com.yunke.tingwuasr.sdk.PhraseResult updatePhraseList$lambda$13(String p2, org.json.JSONObject p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_2 = new StringBuilder("Phrase list updated: phraseId=");
        v0_2.append(p2);
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuPhraseManager", v0_2.toString());
        return new com.yunke.tingwuasr.sdk.PhraseResult$Success(Boolean.TRUE);
    }

    private final com.yunke.tingwuasr.sdk.PhraseResult validatePhraseParams(String p6, java.util.Map p7)
    {
        if (!kotlin.text.StringsKt.isBlank(p6)) {
            if (p6.length() <= 50) {
                if (!p7.isEmpty()) {
                    if (p7.size() <= 100) {
                        com.yunke.tingwuasr.sdk.PhraseResult$Error v6_3 = p7.entrySet().iterator();
                        while (v6_3.hasNext()) {
                            String v7_3 = ((java.util.Map$Entry) v6_3.next());
                            String v1_1 = ((String) v7_3.getKey());
                            String v7_6 = ((Number) v7_3.getValue()).intValue();
                            if ((!kotlin.text.StringsKt.isBlank(v1_1)) && (v1_1.length() <= 50)) {
                                int v4 = 0;
                                if ((-6 <= v7_6) && (v7_6 < 6)) {
                                    v4 = 1;
                                }
                                if (v4 == 0) {
                                    String v0_3 = new StringBuilder("词\'");
                                    v0_3.append(v1_1);
                                    v0_3.append("\'权重");
                                    v0_3.append(v7_6);
                                    v0_3.append("超出范围[-6,5]");
                                    return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesWeight", v0_3.toString());
                                }
                            } else {
                                return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesWordLength", g.k("词\'", v1_1, "\'长度必须在1-50之间"));
                            }
                        }
                        return 0;
                    } else {
                        return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesWordNum", "词表词数量不能超过100");
                    }
                } else {
                    return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesWordNum", "词表不能为空");
                }
            } else {
                return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesParameterLength", "词表名称长度不能超过50");
            }
        } else {
            return new com.yunke.tingwuasr.sdk.PhraseResult$Error("BRK.InvalidPhrasesParameter", "词表名称不能为空");
        }
    }

    public final Object createPhraseList(String p9, java.util.Map p10, String p11, kotlin.coroutines.Continuation p12)
    {
        org.json.JSONObject v0_0 = this.validatePhraseParams(p9, p10);
        if (v0_0 == null) {
            org.json.JSONObject v0_2 = new org.json.JSONObject();
            v0_2.put("Name", p9);
            if ((kotlin.text.StringsKt.isBlank(p11) ^ 1) != 0) {
                v0_2.put("Description", p11);
            }
            Object v9_3 = new org.json.JSONObject();
            String v10_2 = p10.entrySet().iterator();
            while (v10_2.hasNext()) {
                int v11_3 = ((java.util.Map$Entry) v10_2.next());
                v9_3.put(((String) v11_3.getKey()), ((Number) v11_3.getValue()).intValue());
            }
            v0_2.put("WordWeights", v9_3);
            String v5 = v0_2.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "toString(...)");
            return this.executeRequest("CreateTranscriptionPhrases", "POST", "/openapi/tingwu/v2/resources/phrases", v5, new com.yunke.tingwuasr.sdk.a(3), p12);
        } else {
            return v0_0;
        }
    }

    public final Object deletePhraseList(String p10, kotlin.coroutines.Continuation p11)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.executeRequest$default(this, "DeleteTranscriptionPhrases", "DELETE", g.j("/openapi/tingwu/v2/resources/phrases/", p10), 0, new com.yunke.tingwuasr.sdk.b(p10, 1), p11, 8, 0);
    }

    public final Object getPhraseList(String p10, kotlin.coroutines.Continuation p11)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.executeRequest$default(this, "GetTranscriptionPhrases", "GET", g.j("/openapi/tingwu/v2/resources/phrases/", p10), 0, new com.yunke.tingwuasr.sdk.c(this, 0), p11, 8, 0);
    }

    public final Object listPhraseLists(kotlin.coroutines.Continuation p10)
    {
        return com.yunke.tingwuasr.sdk.TingwuPhraseManager.executeRequest$default(this, "GetTranscriptionPhrases", "GET", "/openapi/tingwu/v2/resources/phrases", 0, new com.yunke.tingwuasr.sdk.a(2), p10, 8, 0);
    }

    public final Object updatePhraseList(String p9, String p10, java.util.Map p11, String p12, kotlin.coroutines.Continuation p13)
    {
        if (!kotlin.text.StringsKt.isBlank(p9)) {
            org.json.JSONObject v0_1 = this.validatePhraseParams(p10, p11);
            if (v0_1 == null) {
                org.json.JSONObject v0_3 = new org.json.JSONObject();
                v0_3.put("Name", p10);
                if ((kotlin.text.StringsKt.isBlank(p12) ^ 1) != 0) {
                    v0_3.put("Description", p12);
                }
                int v10_5 = new org.json.JSONObject();
                String v11_2 = p11.entrySet().iterator();
                while (v11_2.hasNext()) {
                    int v12_3 = ((java.util.Map$Entry) v11_2.next());
                    v10_5.put(((String) v12_3.getKey()), ((Number) v12_3.getValue()).intValue());
                }
                v0_3.put("WordWeights", v10_5);
                String v5 = v0_3.toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5, "toString(...)");
                return this.executeRequest("UpdateTranscriptionPhrases", "PUT", g.j("/openapi/tingwu/v2/resources/phrases/", p9), v5, new com.yunke.tingwuasr.sdk.b(p9, 0), p13);
            } else {
                return v0_1;
            }
        } else {
            return new com.yunke.tingwuasr.sdk.PhraseResult$Error("PHS.InvalidId", "词表ID不能为空");
        }
    }
}
