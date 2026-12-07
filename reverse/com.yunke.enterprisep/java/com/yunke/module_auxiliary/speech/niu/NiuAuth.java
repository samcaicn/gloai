package com.yunke.module_auxiliary.speech.niu;
public class NiuAuth {

    public NiuAuth()
    {
        return;
    }

    public static com.alibaba.fastjson.JSONObject getTicket(com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod p12)
    {
        com.alibaba.fastjson.JSONObject v0_1 = new com.alibaba.fastjson.JSONObject();
        v0_1.put("app_key", "VragGfNgsDxBNGsk");
        if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_ONLINE_FEATURES) {
            if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES) {
                if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_STS_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES) {
                    if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_FROM_SERVER_FOR_ONLINE_FEATURES) {
                        if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_OFFLINE_FEATURES) {
                            if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_FROM_SERVER_FOR_MIXED_FEATURES) {
                                if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_TOKEN_IN_CLIENT_FOR_ONLINE_FEATURES) {
                                    if (p12 != com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_OFFLINE_FEATURES) {
                                        if (p12 == com.yunke.module_auxiliary.speech.niu.NiuAuth$GetTicketMethod.GET_ACCESS_IN_CLIENT_FOR_MIXED_FEATURES) {
                                            boolean v12_5 = new com.yunke.module_auxiliary.speech.token.AccessToken("<移动端写死的账号信息，仅用于调试>", "<移动端写死的账号信息，仅用于调试>", "");
                                            String v1_14 = new com.yunke.module_auxiliary.speech.niu.NiuAuth$4(v12_5);
                                            v1_14.start();
                                            try {
                                                v1_14.join(5000);
                                            } catch (String v1_15) {
                                                v1_15.printStackTrace();
                                            }
                                            String v1_16 = v12_5.getToken();
                                            v12_5.getExpireTime();
                                            v0_1.put("ak_id", "<移动端写死的账号信息，仅用于调试>");
                                            v0_1.put("ak_secret", "<移动端写死的账号信息，仅用于调试>");
                                            if ((v1_16 != null) && (!v1_16.isEmpty())) {
                                                v0_1.put("token", v1_16);
                                            }
                                            v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                                        }
                                    } else {
                                        v0_1.put("ak_id", "<移动端写死的账号信息，仅用于调试>");
                                        v0_1.put("ak_secret", "<移动端写死的账号信息，仅用于调试>");
                                        v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                                    }
                                } else {
                                    v0_1.put("token", "e74778037f6e4f039195444737792ff5");
                                }
                            } else {
                                boolean v12_9 = new com.yunke.module_auxiliary.speech.token.AccessToken("<一定不可代码中存储和本地明文存储>", "<一定不可代码中存储和本地明文存储>", "");
                                String v1_19 = new com.yunke.module_auxiliary.speech.niu.NiuAuth$3(v12_9);
                                v1_19.start();
                                try {
                                    v1_19.join(5000);
                                } catch (String v1_20) {
                                    v1_20.printStackTrace();
                                }
                                String v1_21 = v12_9.getToken();
                                v12_9.getExpireTime();
                                v0_1.put("ak_id", "<一定不可代码中存储和本地明文存储>");
                                v0_1.put("ak_secret", "<一定不可代码中存储和本地明文存储>");
                                if ((v1_21 != null) && (!v1_21.isEmpty())) {
                                    v0_1.put("token", v1_21);
                                }
                                v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                            }
                        } else {
                            v0_1.put("ak_id", "<一定不可代码中存储和本地明文存储>");
                            v0_1.put("ak_secret", "<一定不可代码中存储和本地明文存储>");
                            v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                        }
                    } else {
                        v0_1.put("token", "<服务器生成的具有时效性的临时凭证>");
                    }
                } else {
                    boolean v12_12 = new com.yunke.module_auxiliary.speech.token.AccessToken("STS.<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>");
                    String v1_23 = new com.yunke.module_auxiliary.speech.niu.NiuAuth$2(v12_12);
                    v1_23.start();
                    try {
                        v1_23.join(5000);
                    } catch (String v1_24) {
                        v1_24.printStackTrace();
                    }
                    String v1_25 = v12_12.getToken();
                    v12_12.getExpireTime();
                    v0_1.put("ak_id", "STS.<服务器生成的具有时效性的临时凭证>");
                    v0_1.put("ak_secret", "<服务器生成的具有时效性的临时凭证>");
                    v0_1.put("sts_token", "<服务器生成的具有时效性的临时凭证>");
                    if ((v1_25 != null) && (!v1_25.isEmpty())) {
                        v0_1.put("token", v1_25);
                    }
                    v0_1.put("sdk_code", "software_nls_tts_offline_standard");
                }
            } else {
                v0_1.put("ak_id", "STS.<服务器生成的具有时效性的临时凭证>");
                v0_1.put("ak_secret", "<服务器生成的具有时效性的临时凭证>");
                v0_1.put("sts_token", "<服务器生成的具有时效性的临时凭证>");
                v0_1.put("sdk_code", "software_nls_tts_offline_standard");
            }
        } else {
            boolean v12_2 = new com.yunke.module_auxiliary.speech.token.AccessToken("STS.<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>", "<服务器生成的具有时效性的临时凭证>");
            String v1_1 = new com.yunke.module_auxiliary.speech.niu.NiuAuth$1(v12_2);
            v1_1.start();
            try {
                v1_1.join(5000);
            } catch (String v1_3) {
                v1_3.printStackTrace();
            }
            String v1_4 = v12_2.getToken();
            v12_2.getExpireTime();
            if ((v1_4 != null) && (!v1_4.isEmpty())) {
                v0_1.put("token", v1_4);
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
