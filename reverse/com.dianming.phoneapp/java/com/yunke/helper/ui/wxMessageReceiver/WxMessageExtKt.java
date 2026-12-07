package com.yunke.helper.ui.wxMessageReceiver;
public final class WxMessageExtKt {
    private static final String TAG = "WxMessageParser";
    private static final String VOICE_PREFIX = "【收到短语音消息】内容：";

    private static final String getAsString(android.os.Bundle p0, String p1)
    {
        String v0_1 = p0.get(p1);
        if (v0_1 != null) {
            return v0_1.toString();
        } else {
            return "";
        }
    }

    private static final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult parseImageReferMsg(String p19)
    {
        int v0_2 = kotlin.text.StringsKt.trim(p19).toString();
        if (kotlin.text.StringsKt.startsWith$default(v0_2, "value=", 0, 2, 0)) {
            v0_2 = v0_2.substring(6);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "this as java.lang.String).substring(startIndex)");
        }
        String v6 = v0_2;
        int v0_3 = kotlin.text.StringsKt.indexOf$default(v6, "<?xml", 0, 0, 6, 0);
        if (v0_3 > 0) {
            v6 = v6.substring(v0_3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "this as java.lang.String).substring(startIndex)");
        }
        if ((kotlin.text.StringsKt.contains$default(v6, "<extcommoninfo", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(v6, "<refermsg", 0, 2, 0))) {
            int v0_8 = org.xmlpull.v1.XmlPullParserFactory.newInstance();
            v0_8.setNamespaceAware(0);
            int v0_9 = v0_8.newPullParser();
            v0_9.setInput(new java.io.StringReader(v6));
            long v1_6 = v0_9.getEventType();
            String v8_1 = 0;
            int v9_1 = 0;
            long v11_0 = 0;
            String v10_1 = "";
            String v15 = "";
            while (v1_6 != 1) {
                if (v1_6 == 2) {
                    v10_1 = v0_9.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "parser.name");
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "extcommoninfo")) {
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "refermsg")) && (v9_1 != 0)) {
                            v8_1 = 1;
                        }
                    } else {
                        v9_1 = 1;
                    }
                } else {
                    if (v1_6 == 3) {
                        long v1_13 = v0_9.getName();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_13, "refermsg")) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(v1_13, "extcommoninfo")) {
                                v9_1 = 0;
                            }
                        } else {
                            v8_1 = 0;
                        }
                        v10_1 = "";
                    } else {
                        if (v1_6 == 4) {
                            long v1_2;
                            long v1_0 = v0_9.getText();
                            if (v1_0 == 0) {
                                v1_2 = "";
                            } else {
                                v1_2 = kotlin.text.StringsKt.trim(v1_0).toString();
                                if (v1_2 == 0) {
                                }
                            }
                            if ((v1_2.length() > 0) && (v8_1 != null)) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "svrid")) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "createtime")) {
                                        long v1_4 = kotlin.text.StringsKt.toLongOrNull(v1_2);
                                        if (v1_4 == 0) {
                                            v11_0 = 0;
                                        } else {
                                            v11_0 = v1_4.longValue();
                                        }
                                    }
                                } else {
                                    v15 = v1_2;
                                }
                            }
                        }
                    }
                }
                v1_6 = v0_9.next();
            }
            if (v15.length() != 0) {
                return new com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult("", "", v11_0, "", "", v15, 0, "", 0);
            } else {
                return 0;
            }
        }
        return 0;
    }

    private static final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult parseInnerAppMsgTitle(String p17)
    {
        if ((kotlin.text.StringsKt.contains$default(p17, "<appmsg", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(p17, "<title>", 0, 2, 0))) {
            org.xmlpull.v1.XmlPullParser v1_2 = org.xmlpull.v1.XmlPullParserFactory.newInstance();
            v1_2.setNamespaceAware(0);
            org.xmlpull.v1.XmlPullParser v1_3 = v1_2.newPullParser();
            v1_3.setInput(new java.io.StringReader(p17));
            int v0_1 = v1_3.getEventType();
            int v6_0 = 0;
            int v14 = 0;
            String v7 = "";
            String v8_0 = "";
            while (v0_1 != 1) {
                if (v0_1 == 2) {
                    v8_0 = v1_3.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "parser.name");
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getName(), "appmsg")) {
                        v6_0++;
                    }
                } else {
                    if (v0_1 == 3) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_3.getName(), "appmsg")) {
                            v6_0--;
                        }
                        v8_0 = "";
                    } else {
                        if (v0_1 == 4) {
                            int v0_10;
                            int v0_8 = v1_3.getText();
                            if (v0_8 == 0) {
                                v0_10 = "";
                            } else {
                                v0_10 = kotlin.text.StringsKt.trim(v0_8).toString();
                                if (v0_10 == 0) {
                                }
                            }
                            if ((v0_10.length() > 0) && (v6_0 > 0)) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_0, "title")) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v8_0, "type")) {
                                        int v0_11 = kotlin.text.StringsKt.toIntOrNull(v0_10);
                                        if (v0_11 == 0) {
                                            v14 = 0;
                                        } else {
                                            v14 = v0_11.intValue();
                                        }
                                    }
                                } else {
                                    v7 = v0_10;
                                }
                            }
                        }
                    }
                }
                v0_1 = v1_3.next();
            }
            if (v7.length() != 0) {
                return new com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult(v7, v7, 0, "", "", "", v14, "", 0);
            } else {
                return 0;
            }
        }
        return 0;
    }

    private static final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult parseNestedRefer(String p4)
    {
        if (kotlin.text.StringsKt.contains$default(p4, "<appmsg", 0, 2, 0)) {
            if (!kotlin.text.StringsKt.contains$default(p4, "<refermsg", 0, 2, 0)) {
                if ((!kotlin.text.StringsKt.contains$default(p4, "<type>57</type>", 0, 2, 0)) && (!kotlin.text.StringsKt.contains$default(p4, "<type>57", 0, 2, 0))) {
                    return 0;
                } else {
                    return com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.parseInnerAppMsgTitle(p4);
                }
            } else {
                return com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.parseReferMsgXml(p4);
            }
        } else {
            return 0;
        }
    }

    public static final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult parseReferMessage(com.yunke.helper.ui.wxMessageReceiver.WxMessage p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        return p1.J();
    }

    private static final com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult parseReferMsgXml(String p19)
    {
        Exception v0_1 = kotlin.text.StringsKt.trim(p19).toString();
        long v3_19 = 2;
        if (kotlin.text.StringsKt.startsWith$default(v0_1, "value=", 0, 2, 0)) {
            v0_1 = v0_1.substring(6);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "this as java.lang.String).substring(startIndex)");
        }
        String v6 = v0_1;
        Exception v0_3 = kotlin.text.StringsKt.indexOf$default(v6, "<?xml", 0, 0, 6, 0);
        if (v0_3 > null) {
            v6 = v6.substring(v0_3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6, "this as java.lang.String).substring(startIndex)");
        }
        if ((kotlin.text.StringsKt.contains$default(v6, "<appmsg", 0, 2, 0)) && (kotlin.text.StringsKt.contains$default(v6, "<refermsg", 0, 2, 0))) {
            try {
                Exception v0_8 = org.xmlpull.v1.XmlPullParserFactory.newInstance();
                v0_8.setNamespaceAware(0);
                Exception v0_9 = v0_8.newPullParser();
                v0_9.setInput(new java.io.StringReader(v6));
                int v1_6 = v0_9.getEventType();
                int v8_1 = 0;
                int v16 = 0;
                com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult v18_0 = 0;
                long v11_0 = 0;
                String v2_1 = "";
                String v9_0 = "";
                Integer v10_0 = "";
                Long v13 = "";
                String v14 = "";
                Integer v15 = "";
                Integer v17 = "";
            } catch (Exception v0_2) {
                v18_0 = 0;
                v0_2.getMessage();
            }
            while (v1_6 != 1) {
                if (v1_6 == v3_19) {
                    v2_1 = v0_9.getName();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "parser.name");
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "refermsg")) {
                        v8_1 = 1;
                    }
                } else {
                    if (v1_6 == 3) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_9.getName(), "refermsg")) {
                            v8_1 = 0;
                        }
                        v2_1 = "";
                    } else {
                        if (v1_6 == 4) {
                            int v1_1;
                            int v1_15 = v0_9.getText();
                            if (v1_15 == 0) {
                                v1_1 = "";
                            } else {
                                v1_1 = kotlin.text.StringsKt.trim(v1_15).toString();
                                if (v1_1 == 0) {
                                }
                            }
                            if (v1_1.length() > 0) {
                                if ((v8_1 != 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "title"))) {
                                    if (v8_1 != 0) {
                                        switch (v2_1.hashCode()) {
                                            case -594307670:
                                                if (v2_1.equals("fromusr")) {
                                                    v14 = v1_1;
                                                } else {
                                                }
                                                break;
                                            case 3575610:
                                                if (v2_1.equals("type")) {
                                                    int v1_4 = kotlin.text.StringsKt.toIntOrNull(v1_1);
                                                    if (v1_4 == 0) {
                                                        v16 = 0;
                                                    } else {
                                                        v16 = v1_4.intValue();
                                                    }
                                                } else {
                                                }
                                                break;
                                            case 109833162:
                                                if (v2_1.equals("svrid")) {
                                                    v15 = v1_1;
                                                } else {
                                                }
                                                break;
                                            case 739136316:
                                                if (v2_1.equals("chatusr")) {
                                                    v17 = v1_1;
                                                } else {
                                                }
                                                break;
                                            case 951530617:
                                                if (v2_1.equals("content")) {
                                                    v10_0 = v1_1;
                                                }
                                                break;
                                            case 1370166729:
                                                if (v2_1.equals("createtime")) {
                                                    int v1_3 = kotlin.text.StringsKt.toLongOrNull(v1_1);
                                                    if (v1_3 == 0) {
                                                        v11_0 = 0;
                                                    } else {
                                                        v11_0 = v1_3.longValue();
                                                    }
                                                } else {
                                                }
                                                break;
                                            case 1715102285:
                                                if (v2_1.equals("displayname")) {
                                                    v13 = v1_1;
                                                } else {
                                                }
                                                break;
                                            default:
                                        }
                                    }
                                } else {
                                    v9_0 = v1_1;
                                }
                            }
                        }
                    }
                }
                v1_6 = v0_9.next();
                v3_19 = 2;
            }
            if ((v9_0.length() != 0) || (v10_0.length() != 0)) {
                return new com.yunke.helper.ui.wxMessageReceiver.ReferMsgParseResult(v9_0, v10_0, v11_0, v13, v14, v15, v16, v17, com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.parseNestedRefer(v10_0));
            } else {
                return 0;
            }
        } else {
            v18_0 = 0;
        }
        return v18_0;
    }

    public static final com.yunke.helper.ui.wxMessageReceiver.WxMessage toWxMessage(android.content.Intent p34)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "<this>");
        String v4_7 = p34.getBundleExtra("contentValues");
        if (v4_7 != null) {
            boolean v15_3;
            String v8 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "msgSvrId");
            Integer v9_0 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "content");
            String v5_3 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "talker");
            String v6_1 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "type");
            String v7_10 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "isSend");
            String v4_5 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.getAsString(v4_7, "createTime");
            int v10_12 = p34.getStringExtra("wxid");
            if (v10_12 != 0) {
                v15_3 = v10_12;
            } else {
                v15_3 = "";
            }
            Integer v12_8 = 0;
            String v16_1 = p34.getBooleanExtra("isAtMe", 0);
            String v17_1 = p34.getBooleanExtra("isAtAll", 0);
            String v18_1 = p34.getStringExtra("atUserList");
            boolean v19_1 = p34.getStringExtra("talkerDisplayName");
            String v20_1 = p34.getStringExtra("senderDisplayName");
            int v10_19 = p34.getBooleanExtra("isHdImage", 0);
            Integer v13_8 = p34.getStringExtra("imageData");
            String v14_12 = p34.getStringExtra("imagePath");
            if (v14_12 == null) {
                v14_12 = "";
            }
            String v21_2;
            String v3_5 = p34.getStringExtra("imageType");
            if (v3_5 != null) {
                v21_2 = "";
            } else {
                v3_5 = "";
                v21_2 = "";
            }
            String v11_15 = p34.getIntExtra("imageSize", 0);
            if (v13_8 != null) {
                v12_8 = v13_8.length();
            }
            int v23_2 = v13_8;
            String v16_0;
            String v20_0;
            boolean v15_0;
            String v18_0;
            Integer v13_10 = new StringBuilder();
            boolean v24_1 = v15_3;
            v13_10.append("----isHdImage--");
            v13_10.append(v10_19);
            v13_10.append("---imageData--");
            v13_10.append(v12_8);
            v13_10.append("---imagePath--");
            v13_10.append(v14_12);
            v13_10.append("---imageType--");
            v13_10.append(v3_5);
            v13_10.append("---imageSize--");
            v13_10.append(v11_15);
            com.yunke.util.j.a("WxMessageParser", v13_10.toString());
            if ((v10_19 == 0) || (v23_2 == 0)) {
                v15_0 = v16_1;
                v16_0 = v18_1;
                v18_0 = v20_1;
                v20_0 = v21_2;
            } else {
                if (v23_2.length() != 0) {
                    v15_0 = v16_1;
                    v16_0 = v18_1;
                    v18_0 = v20_1;
                    v20_0 = v23_2;
                } else {
                }
            }
            Integer v12_2 = p34.getBooleanExtra("isFileDownloaded", 0);
            Integer v13_2 = p34.getStringExtra("filePath");
            if (v13_2 == null) {
                v13_2 = v21_2;
            }
            int v23_0 = v3_5;
            String v3_1 = p34.getStringExtra("fileName");
            if (v3_1 == null) {
                v3_1 = v21_2;
            }
            int v0_5;
            String v21_0 = v10_19;
            String v25_0 = v14_12;
            String v26_0 = v15_0;
            int v27_0 = v11_15;
            int v10_1 = p34.getLongExtra("fileSize", 0);
            boolean v28_0 = v4_5;
            String v14_1 = p34.getLongExtra("fileLocalSize", 0);
            int v29_0 = v7_10;
            int v0_1 = p34.getIntExtra("msgId", 0);
            String v4_3 = new StringBuilder();
            v4_3.append("----文件字段--isFileDownloaded=");
            v4_3.append(v12_2);
            v4_3.append("--filePath=");
            v4_3.append(v13_2);
            v4_3.append("--fileName=");
            v4_3.append(v3_1);
            v4_3.append("--fileSize=");
            v4_3.append(v10_1);
            v4_3.append("--fileLocalSize=");
            v4_3.append(v14_1);
            v4_3.append("--msgId=");
            v4_3.append(v0_1);
            com.yunke.util.j.a("WxMessageParser", v4_3.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "822083633")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "3")) {
                    v0_5 = 0;
                } else {
                    v0_5 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.parseImageReferMsg(v9_0);
                }
            } else {
                v0_5 = com.yunke.helper.ui.wxMessageReceiver.WxMessageExtKt.parseReferMsgXml(v9_0);
            }
            int v10_3;
            int v29_1;
            String v7_8 = kotlin.text.StringsKt.endsWith$default(v5_3, "@chatroom", 0, 2, 0);
            if ((v26_0 == null) || (v17_1 != null)) {
                v10_3 = v29_0;
                v29_1 = 0;
            } else {
                v10_3 = v29_0;
                v29_1 = 1;
            }
            int v30;
            if (kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "822083633")) {
                v30 = 1;
            } else {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "3")) || (v0_5 == 0)) {
                    v30 = 0;
                } else {
                }
            }
            Integer v12_4;
            String v14_6 = new StringBuilder();
            v14_6.append("Bundle 字段: svrid=");
            v14_6.append(v8);
            v14_6.append(", content=");
            v14_6.append(v9_0);
            v14_6.append(", talker=");
            v14_6.append(v5_3);
            v14_6.append(", type=");
            v14_6.append(v6_1);
            v14_6.append(", isSend=");
            v14_6.append(v10_3);
            v14_6.append(", createTime=");
            String v11_7 = v28_0;
            v14_6.append(v11_7);
            com.yunke.util.j.a("WxMessageParser", v14_6.toString());
            int v1_1 = v10_3;
            boolean v28_1 = v13_2;
            String v32 = v11_7;
            boolean v33 = v12_2;
            int v10_5 = kotlin.text.StringsKt.indexOf$default(v9_0, "【收到短语音消息】内容：", 0, 0, 6, 0);
            if (v10_5 < 0) {
                v12_4 = 0;
            } else {
                v12_4 = 1;
            }
            if (v12_4 != null) {
                v9_0 = kotlin.text.StringsKt.removeRange(v9_0, v10_5, (v10_5 + 12)).toString();
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "822083633")) && ((v0_5 != 0) && (v0_5.v().length() > 0))) {
                v9_0 = v0_5.v();
            }
            String v11_12;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "822083633")) {
                if ((v12_4 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "1"))) {
                    if (!kotlin.collections.CollectionsKt.contains(kotlin.collections.SetsKt.setOf(new Integer[] {Integer.valueOf(20), Integer.valueOf(21), Integer.valueOf(22), Integer.valueOf(26), Integer.valueOf(27)})), kotlin.text.StringsKt.toIntOrNull(v6_1))) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "1090519089")) {
                            v6_1 = "49";
                        }
                    } else {
                        v11_12 = "3";
                        return new com.yunke.helper.ui.wxMessageReceiver.WxMessage(v24_1, v8, v5_3, v9_0, v11_12, v1_1, v32, v26_0, v17_1, v16_0, v19_1, v18_0, v21_0, v20_0, v25_0, v23_0, v27_0, v33, v28_1, v3_1, v0_5, v7_8, v29_1, v30);
                    }
                } else {
                    v6_1 = "34";
                }
                v11_12 = v6_1;
            } else {
                v11_12 = "1";
            }
            return new com.yunke.helper.ui.wxMessageReceiver.WxMessage(v24_1, v8, v5_3, v9_0, v11_12, v1_1, v32, v26_0, v17_1, v16_0, v19_1, v18_0, v21_0, v20_0, v25_0, v23_0, v27_0, v33, v28_1, v3_1, v0_5, v7_8, v29_1, v30);
        } else {
            return 0;
        }
    }
}
