package com.yunke.auxiliary.speech.niu;
public class NiuAuth {

    public NiuAuth()
    {
        return;
    }

    public static com.alibaba.fastjson.JSONObject getTicket(com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod p12)
    {
        com.alibaba.fastjson.JSONObject v0_1 = new com.alibaba.fastjson.JSONObject();
        v0_1.put("app_key", "VragGfNgsDxBNGsk");
        if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES) {
            if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES) {
                if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES) {
                    if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES) {
                        if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES) {
                            if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES) {
                                if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES) {
                                    if (p12 != com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES) {
                                        if (p12 == com.yunke.auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES) {
                                            boolean v12_6 = new com.yunke.auxiliary.speech.token.AccessToken("<移动端写死的账号信息，仅用于调试>", "<移动端写死的账号信息，仅用于调试>", "");
                                            String v1_15 = new com.yunke.auxiliary.speech.niu.NiuAuth$4(v12_6);
                                            v1_15.start();
                                            try {
                                                v1_15.join(5000);
                                            } catch (String v1_16) {
                                                v1_16.printStackTrace();
                                            }
                                            String v1_17 = v12_6.getToken();
                                            v12_6.getExpireTime();
                                            v0_1.put("ak_id", "<移动端写死的账号信息，仅用于调试>");
                                            v0_1.put("ak_secret", "<移动端写死的账号信息，仅用于调试>");
                                            if ((v1_17 != null) && (!v1_17.isEmpty())) {
                                                v0_1.put("token", v1_17);
                                            }
                                            v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                                        }
                                    } else {
                                        v0_1.put("ak_id", "<移动端写死的账号信息，仅用于调试>");
                                        v0_1.put("ak_secret", "<移动端写死的账号信息，仅用于调试>");
                                        v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                                        return v0_1;
                                    }
                                } else {
                                    if (!"e74778037f6e4f039195444737792ff5".isEmpty()) {
                                        v0_1.put("token", "e74778037f6e4f039195444737792ff5");
                                        return v0_1;
                                    }
                                }
                            } else {
                                boolean v12_10 = new com.yunke.auxiliary.speech.token.AccessToken("<一定不可代码中存储和本地明文存储>", "<一定不可代码中存储和本地明文存储>", "");
                                String v1_21 = new com.yunke.auxiliary.speech.niu.NiuAuth$3(v12_10);
                                v1_21.start();
                                try {
                                    v1_21.join(5000);
                                } catch (String v1_22) {
                                    v1_22.printStackTrace();
                                }
                                String v1_23 = v12_10.getToken();
                                v12_10.getExpireTime();
                                v0_1.put("ak_id", "<一定不可代码中存储和本地明文存储>");
                                v0_1.put("ak_secret", "<一定不可代码中存储和本地明文存储>");
                                if ((v1_23 != null) && (!v1_23.isEmpty())) {
                                    v0_1.put("token", v1_23);
                                }
                                v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                            }
                        } else {
                            v0_1.put("ak_id", "<一定不可代码中存储和本地明文存储>");
                            v0_1.put("ak_secret", "<一定不可代码中存储和本地明文存储>");
                            v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                            return v0_1;
                        }
                    } else {
                        if (!"<服务器生成的具有时效性的临时凭证>".isEmpty()) {
                            v0_1.put("token", "<服务器生成的具有时效性的临时凭证>");
                            return v0_1;
                        }
                    }
                } else {
                    boolean v12_14 = new com.yunke.auxiliary.speech.token.AccessToken("STS.<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>");
                    String v1_25 = new com.yunke.auxiliary.speech.niu.NiuAuth$2(v12_14);
                    v1_25.start();
                    try {
                        v1_25.join(5000);
                    } catch (String v1_26) {
                        v1_26.printStackTrace();
                    }
                    String v1_0 = v12_14.getToken();
                    v12_14.getExpireTime();
                    v0_1.put("ak_id", "STS.<服务器生成的具有时效性的临时凭证>");
                    v0_1.put("ak_secret", "<服务器生成的具有时效性的临时凭证>");
                    v0_1.put("sts_token", "<服务器生成的具有时效性的临时凭证>");
                    if ((v1_0 != null) && (!v1_0.isEmpty())) {
                        v0_1.put("token", v1_0);
                    }
                    v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                }
            } else {
                v0_1.put("ak_id", "STS.<服务器生成的具有时效性的临时凭证>");
                v0_1.put("ak_secret", "<服务器生成的具有时效性的临时凭证>");
                v0_1.put("sts_token", "<服务器生成的具有时效性的临时凭证>");
                v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                return v0_1;
            }
        } else {
            boolean v12_3 = new com.yunke.auxiliary.speech.token.AccessToken("STS.<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>");
            String v1_3 = new com.yunke.auxiliary.speech.niu.NiuAuth$1(v12_3);
            v1_3.start();
            try {
                v1_3.join(5000);
            } catch (String v1_4) {
                v1_4.printStackTrace();
            }
            String v1_5 = v12_3.getToken();
            v12_3.getExpireTime();
            if ((v1_5 != null) && (!v1_5.isEmpty())) {
                v0_1.put("token", v1_5);
            }
        }
        return v0_1;
    }

    public static com.alibaba.fastjson.JSONObject getTicketFromJsonFile(String p4)
    {
        try {
            StringBuffer v0_1 = new java.io.File(p4);
            com.alibaba.fastjson.JSONObject v4_6 = new java.io.FileReader(v0_1);
            java.io.InputStreamReader v1_1 = new java.io.InputStreamReader(new java.io.FileInputStream(v0_1), "utf-8");
            StringBuffer v0_2 = new StringBuffer();
        } catch (com.alibaba.fastjson.JSONObject v4_4) {
            v4_4.printStackTrace();
            return 0;
        }
        while(true) {
            char v2_0 = v1_1.read();
            if (v2_0 == -1) {
                break;
            }
            v0_2.append(((char) v2_0));
        }
        v4_6.close();
        v1_1.close();
        return com.alibaba.fastjson.JSON.parseObject(v0_2.toString());
    }
}
