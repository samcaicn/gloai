package com.yunke.helper.ui.weworkMessageReceiver;
public final class WeworkMediaUploader {
    public static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader a = None;
    private static final String b = "WeworkMediaUploader";
    private static final long c = 60;
    private static final long d = 104857600;
    private static final String e = "图片";
    private static final String f = "文件";
    private static final String g = "视频";
    private static final String h = "语音";
    private static final String i = "3";
    private static final String j = "34";
    private static final String k = "43";
    private static final String l = "49";

    static WeworkMediaUploader()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader.a = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader();
        return;
    }

    private WeworkMediaUploader()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader p0, byte[] p1, String p2, String p3, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p4, kotlin.coroutines.Continuation p5)
    {
        return p0.f(p1, p2, p3, p4, p5);
    }

    public static final synthetic Object b(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader p0, java.io.File p1, String p2, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p3, kotlin.coroutines.Continuation p4)
    {
        return p0.g(p1, p2, p3, p4);
    }

    public static final synthetic Object c(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader p0, okhttp3.MultipartBody$Part p1, String p2, long p3, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p5, kotlin.coroutines.Continuation p6)
    {
        return p0.h(p1, p2, p3, p5, p6);
    }

    private final com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel d(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p21, String p22, String p23)
    {
        String v2_8;
        com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel v1_1 = new com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, 0);
        v1_1.setType(p22);
        v1_1.setContent(p23);
        String v2_2 = com.yunke.common.utils.e.L(p21.j0());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "timestrap3Day(info.sortKey)");
        v1_1.setTime(v2_2);
        v1_1.setIstoSend(p21.X());
        v1_1.setRole("user");
        v1_1.setMessageId(p21.N());
        String v3_1 = "";
        if (!p21.q0()) {
            v2_8 = "";
        } else {
            v2_8 = p21.h0();
        }
        v1_1.setGroupMemberId(v2_8);
        if (p21.q0()) {
            v3_1 = p21.S();
        }
        v1_1.setGroupMemberNickName(v3_1);
        v1_1.setMsgCreateTime(String.valueOf(p21.j0()));
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p22, "49")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p22, "43"))) {
            return v1_1;
        } else {
            v1_1.setFileName(p21.Q());
            return v1_1;
        }
    }

    private final Object f(byte[] p9, String p10, String p11, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p12, kotlin.coroutines.Continuation p13)
    {
        return this.h(okhttp3.MultipartBody$Part.Companion.createFormData("files", p10, okhttp3.RequestBody$Companion.create$default(okhttp3.RequestBody.Companion, p9, okhttp3.MediaType.Companion.parse(p11), 0, 0, 6, 0)), p10, ((long) p9.length), p12, p13);
    }

    private final Object g(java.io.File p11, String p12, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p13, kotlin.coroutines.Continuation p14)
    {
        return this.h(okhttp3.MultipartBody$Part.Companion.createFormData("files", p12, okhttp3.RequestBody.Companion.create(p11, okhttp3.MediaType.Companion.parse("application/octet-stream"))), p12, p11.length(), p13, p14);
    }

    private final Object h(okhttp3.MultipartBody$Part p9, String p10, long p11, com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p13, kotlin.coroutines.Continuation p14)
    {
        return kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadPart$2(p13, p10, p11, p9, 0), p14);
    }

    public final Object e(com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo p18, kotlin.coroutines.Continuation p19)
    {
        String v2_5;
        if (!(p19 instanceof com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadAndBuildItem$1)) {
            v2_5 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadAndBuildItem$1(this, p19);
        } else {
            v2_5 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadAndBuildItem$1) p19);
            String v3_17 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadAndBuildItem$1) p19).e;
            if ((v3_17 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader$uploadAndBuildItem$1) p19).e = (v3_17 - -2147483648);
            }
        }
        String v2_0;
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v4_1;
        String v2_12;
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v0_1;
        long v5_1 = v2_5;
        Object v1_8 = v5_1.c;
        String v6_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_14 = v5_1.e;
        if (v2_14 == null) {
            kotlin.ResultKt.throwOnFailure(v1_8);
            Object v1_23 = p18.Z();
            switch (v1_23.hashCode()) {
                case 719625:
                    if (v1_23.equals("图片")) {
                        Object v1_7 = com.yunke.helper.ui.wxMessageReceiver.WxgfImageUtil.a.b(p18.U(), p18.T());
                        if (v1_7 != null) {
                            String v2_9 = p18.N();
                            String v3_5 = new StringBuilder();
                            v3_5.append(v2_9);
                            v3_5.append(".jpg");
                            String v2_11 = v3_5.toString();
                            v5_1.a = this;
                            v5_1.b = p18;
                            v5_1.e = 1;
                            v1_8 = this.f(v1_7, v2_11, "multipart/form-data", p18, v5_1);
                            if (v1_8 != v6_0) {
                                v0_1 = this;
                                v2_12 = p18;
                                Object v1_18 = ((String) v1_8);
                                if (v1_18 != null) {
                                    return v0_1.d(v2_12, "3", v1_18);
                                } else {
                                    return 0;
                                }
                            } else {
                                return v6_0;
                            }
                        } else {
                            Object v1_9 = p18.N();
                            String v2_13 = p18.U();
                            String v3_8 = p18.T().length();
                            com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v4_6 = new StringBuilder();
                            v4_6.append("图片无可用字节，丢弃: dedupKey=");
                            v4_6.append(v1_9);
                            v4_6.append(", path=");
                            v4_6.append(v2_13);
                            v4_6.append(", base64Len=");
                            v4_6.append(v3_8);
                            com.yunke.util.j.c("WeworkMediaUploader", v4_6.toString());
                            return 0;
                        }
                    } else {
                    }
                case 825935:
                    if (v1_23.equals("文件")) {
                        Object v1_32 = new java.io.File(p18.R());
                        if ((v1_32.exists()) && (v1_32.length() != 0)) {
                            if (v1_32.length() <= 104857600) {
                                String v2_33 = p18.Q();
                                if (v2_33.length() == 0) {
                                    v2_33 = p18.N();
                                }
                                v5_1.a = this;
                                v5_1.b = p18;
                                v5_1.e = 2;
                                v1_8 = this.g(v1_32, v2_33, p18, v5_1);
                                if (v1_8 != v6_0) {
                                    v2_0 = p18;
                                    v4_1 = this;
                                }
                            } else {
                                String v2_1 = p18.Z();
                                long v5_0 = v1_32.length();
                                Object v1_0 = p18.Q();
                                String v3_0 = p18.N();
                                com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v4_2 = p18.R();
                                StringBuilder v7_1 = new StringBuilder();
                                v7_1.append(v2_1);
                                v7_1.append("超过大小上限丢弃: size=");
                                v7_1.append(v5_0);
                                v7_1.append(", max=104857600, fileName=");
                                v7_1.append(v1_0);
                                v7_1.append(", dedupKey=");
                                v7_1.append(v3_0);
                                v7_1.append(", path=");
                                v7_1.append(v4_2);
                                com.yunke.util.j.c("WeworkMediaUploader", v7_1.toString());
                                return 0;
                            }
                        } else {
                            Object v1_2 = p18.Z();
                            String v2_6 = p18.N();
                            String v3_2 = p18.R();
                            com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v4_4 = new StringBuilder();
                            v4_4.append(v1_2);
                            v4_4.append("文件不存在或为空，丢弃: dedupKey=");
                            v4_4.append(v2_6);
                            v4_4.append(", path=");
                            v4_4.append(v3_2);
                            com.yunke.util.j.c("WeworkMediaUploader", v4_4.toString());
                            return 0;
                        }
                    } else {
                    }
                case 1132427:
                    if (v1_23.equals("视频")) {
                    } else {
                    }
                    break;
                case 1149350:
                    if (v1_23.equals("语音")) {
                        Object v1_25 = p18.n0();
                        if (v1_25.length() == 0) {
                            v1_25 = p18.f0();
                        }
                        if (v1_25.length() != 0) {
                            return this.d(p18, "34", v1_25);
                        } else {
                            Object v1_27 = p18.N();
                            String v2_27 = new StringBuilder();
                            v2_27.append("语音转写文本为空，丢弃: dedupKey=");
                            v2_27.append(v1_27);
                            com.yunke.util.j.c("WeworkMediaUploader", v2_27.toString());
                            return 0;
                        }
                    } else {
                    }
                default:
            }
            Object v1_13 = p18.Z();
            String v2_15 = p18.N();
            String v3_10 = p18.d0();
            com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader v4_7 = p18.e0();
            long v5_4 = new StringBuilder();
            v5_4.append("未知 mediaCategory，丢弃: category=");
            v5_4.append(v1_13);
            v5_4.append(", dedupKey=");
            v5_4.append(v2_15);
            v5_4.append(", messageType=");
            v5_4.append(v3_10);
            v5_4.append("(");
            v5_4.append(v4_7);
            v5_4.append(")");
            com.yunke.util.j.c("WeworkMediaUploader", v5_4.toString());
            return 0;
        } else {
            if (v2_14 == 1) {
                v2_12 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) v5_1.b);
                String v3_12 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader) v5_1.a);
                kotlin.ResultKt.throwOnFailure(v1_8);
                v0_1 = v3_12;
            } else {
                if (v2_14 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    v2_0 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaMessageInfo) v5_1.b);
                    v4_1 = ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMediaUploader) v5_1.a);
                    kotlin.ResultKt.throwOnFailure(v1_8);
                }
            }
        }
        Object v1_21 = ((String) v1_8);
        if (v1_21 != null) {
            String v3_15;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_0.Z(), "视频")) {
                v3_15 = "49";
            } else {
                v3_15 = "43";
            }
            return v4_1.d(v2_0, v3_15, v1_21);
        } else {
            return 0;
        }
    }
}
