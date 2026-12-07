package com.yunke.aioutbound.provider;
public final class AIOutProvider extends android.content.ContentProvider {
    public static final android.content.UriMatcher a;

    static AIOutProvider()
    {
        android.content.UriMatcher v0_1 = new android.content.UriMatcher(-1);
        com.yunke.aioutbound.provider.AIOutProvider.a = v0_1;
        v0_1.addURI("com.yunke.aioutbound.provider.AIOutProvider", "*", 1);
        v0_1.addURI("com.yunke.aioutbound.provider.AIOutProvider", "first_property/*", 2);
        v0_1.addURI("com.yunke.aioutbound.provider.AIOutProvider", "second_property/*", 2);
        return;
    }

    public AIOutProvider()
    {
        return;
    }

    public static boolean a(android.content.Context p10, long p11, boolean p13, String p14)
    {
        int v0_3 = java.time.Instant.ofEpochMilli(p11).atZone(java.time.ZoneId.systemDefault()).toLocalTime();
        String v14_2 = ((z34) com.yunke.lib_common.util.GSonUtil.fromJson(p14, z34));
        if (v14_2 != null) {
            if (p13 == null) {
                if (v14_2.m()) {
                    if (!v14_2.R()) {
                        if (v14_2.Q()) {
                            int v6_4 = of0.a();
                            ec4.p("判断呼出是否自动接管  是否是节假日=", "SettingConfigManage", v6_4);
                            if (v6_4 != 0) {
                                ec4.l(p11, "判断是否AI接管 callTime=", " 不在接管时间内", "AIOutProvider");
                                return 0;
                            }
                        }
                        java.time.LocalDate v2_3;
                        if (v0_3 != 0) {
                            v2_3 = java.time.LocalDate.now().atTime(v0_3).toLocalDate();
                            v2_3.getClass();
                        } else {
                            v2_3 = java.time.LocalDate.now();
                            v2_3.getClass();
                        }
                        String v14_9 = v14_2.t();
                        java.util.ArrayList v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v14_9));
                        int v6_6 = v14_9.size();
                        int v7_5 = 0;
                        while (v7_5 < v6_6) {
                            kotlin.Unit v8_3 = v14_9.get(v7_5);
                            v7_5++;
                            kotlin.Unit v8_4 = ((vl4) v8_3);
                            if ((!b44.f(v8_4.c(), v2_3)) || (!b44.e(v8_4.b(), v8_4.a(), v0_3))) {
                                v3_2.add(kotlin.Unit.INSTANCE);
                            } else {
                                if (!((Boolean) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new xt2(p10, p11, 0), 1, 0)).booleanValue()) {
                                    String v13_1;
                                    if (p13 == null) {
                                        v13_1 = "呼入";
                                    } else {
                                        v13_1 = "呼出";
                                    }
                                    ec4.t(s12.n(p11, "判断是否AI接管 callTime=", " ", v13_1), " 在接管时间内", "AIOutProvider");
                                    return 1;
                                } else {
                                    ec4.l(p11, "判断是否AI接管 callTime=", " 在接管时间内但为转人工通话", "AIOutProvider");
                                    return 0;
                                }
                            }
                        }
                    }
                }
            } else {
                if (v14_2.n()) {
                    if (com.yunke.lib_http.account.AccountManage.INSTANCE.isLogin()) {
                        if (!v14_2.U()) {
                            if (v14_2.T()) {
                                int v6_12 = of0.a();
                                ec4.p("判断呼出是否自动接管  是否是节假日=", "SettingConfigManage", v6_12);
                                if (v6_12 != 0) {
                                }
                            }
                            String v14_10 = v14_2.v();
                            java.time.LocalDate v2_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v14_10));
                            java.util.ArrayList v3_4 = v14_10.size();
                            int v6_0 = 0;
                            while (v6_0 < v3_4) {
                                int v7_0 = v14_10.get(v6_0);
                                v6_0++;
                                int v7_1 = ((vl4) v7_0);
                                kotlin.Unit v8_0 = v7_1.c();
                                String v9_0 = java.time.LocalDate.now();
                                v9_0.getClass();
                                if ((!b44.f(v8_0, v9_0)) || (!b44.e(v7_1.b(), v7_1.a(), v0_3))) {
                                    v2_5.add(kotlin.Unit.INSTANCE);
                                }
                            }
                        }
                    } else {
                        com.yunke.lib_common.util.LogUtil.w("SettingConfigManage", "判断呼出是否自动接管  isLogin=false  没有登录账号");
                    }
                }
            }
        }
        return 0;
    }

    public static boolean b(android.content.Context p4, long p5, boolean p7, String p8)
    {
        String v0_3 = java.time.Instant.ofEpochMilli(p5).atZone(java.time.ZoneId.systemDefault()).toLocalTime();
        String v8_2 = ((com.yunke.module_api.bean.DirectionConfigBean) com.yunke.lib_common.util.GSonUtil.fromJson(p8, com.yunke.module_api.bean.DirectionConfigBean));
        if (v8_2 == null) {
            return 0;
        } else {
            if (tm2.U(v0_3, v8_2)) {
                if (!((Boolean) kotlinx.coroutines.BuildersKt.runBlocking$default(0, new xt2(p4, p5, 0), 1, 0)).booleanValue()) {
                    String v7_1;
                    if (p7 == null) {
                        v7_1 = "呼入";
                    } else {
                        v7_1 = "呼出";
                    }
                    ec4.t(s12.n(p5, "判断是否AI接管 callTime=", " ", v7_1), " 在接管时间内", "AIOutProvider");
                    return 1;
                } else {
                    ec4.l(p5, "判断是否AI接管 callTime=", " 在接管时间内但为转人工通话", "AIOutProvider");
                    return 0;
                }
            } else {
                ec4.l(p5, "判断是否AI接管 callTime=", " 不在接管时间内", "AIOutProvider");
                return 0;
            }
        }
    }

    public final android.os.Bundle call(String p11, String p12, android.os.Bundle p13)
    {
        p11.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, "getAICallSwitch")) {
            com.yunke.lib_common.util.LogUtil.w("AIOutProvider", "暴露数据  method=".concat(p11));
        }
        boolean v3 = 0;
        switch (p11.hashCode()) {
            case -1776259120:
                if (p11.equals("getAICallSwitch")) {
                    String v10_7 = new android.os.Bundle;
                    v10_7();
                    if ((tm2.Y(java.time.LocalTime.now())) || (tm2.U(java.time.LocalTime.now(), tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType())))) {
                        v3 = 1;
                    }
                    v10_7.putBoolean("isOpen", v3);
                    return v10_7;
                } else {
                }
            case -1720823854:
                if (!p11.equals("getAIOutConfig")) {
                } else {
                    String v10_6 = new android.os.Bundle;
                    v10_6();
                    String v11_6 = com.yunke.lib_common.util.SharedManage.INSTANCE;
                    String v13_2 = v11_6.getString("setting_config");
                    if ((v13_2 == null) || (v13_2.length() <= 0)) {
                        v10_6.putString("settingConfig", com.yunke.lib_common.util.GSonUtil.toJson(new z34()));
                        return v10_6;
                    } else {
                        v10_6.putString("settingConfig", v11_6.getString("setting_config"));
                        return v10_6;
                    }
                }
            case 646681163:
                if (p11.equals("isAICallTakeover")) {
                    String v0_12;
                    if (p13 == null) {
                        v0_12 = 0;
                    } else {
                        v0_12 = p13.getLong("callTime");
                    }
                    String v13_4;
                    if (p13 == null) {
                        v13_4 = 1;
                    } else {
                        v13_4 = p13.getBoolean("isCallOut");
                    }
                    android.os.Bundle v5_2 = new android.os.Bundle();
                    String v6_3 = new StringBuilder("判断是否AI接管 callTime=");
                    v6_3.append(v0_12);
                    v6_3.append(" isCallOut=");
                    v6_3.append(v13_4);
                    com.yunke.lib_common.util.LogUtil.w("AIOutProvider", v6_3.toString());
                    if (v0_12 > 0) {
                        String v10_9 = this.getContext();
                        if (v10_9 != null) {
                            String v10_10 = v10_9.getApplicationContext();
                            if (v10_10 != null) {
                                String v11_19;
                                if (v13_4 == null) {
                                    v11_19 = com.yunke.module_db.manage.CallConfigDbManage.INSTANCE.queryByTime(v0_12, com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType());
                                } else {
                                    v11_19 = com.yunke.module_db.manage.CallConfigDbManage.INSTANCE.queryByTime(v0_12, com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType());
                                }
                                if (v11_19 == null) {
                                    v11_19 = com.yunke.module_db.manage.CallConfigDbManage.INSTANCE.queryByTime(v0_12);
                                } else {
                                }
                                String v6_5;
                                int v12_15 = 0;
                                if (v11_19 == null) {
                                    v6_5 = 0;
                                } else {
                                    v6_5 = Integer.valueOf(v11_19.getCallType());
                                }
                                int v8_1;
                                if (v11_19 == null) {
                                    v8_1 = 0;
                                } else {
                                    v8_1 = v11_19.getNewConfig();
                                }
                                if (v11_19 != null) {
                                    v12_15 = v11_19.getConfig();
                                }
                                StringBuilder v9_1 = new StringBuilder("判断是否AI接管 callTime=");
                                v9_1.append(v0_12);
                                v9_1.append("  callType=");
                                v9_1.append(v6_5);
                                v9_1.append("  newConfig=");
                                v9_1.append(v8_1);
                                v9_1.append("  config=");
                                v9_1.append(v12_15);
                                com.yunke.lib_common.util.LogUtil.w("AIOutProvider", v9_1.toString());
                                if (v11_19 != null) {
                                    int v12_2 = v11_19.getNewConfig();
                                    if ((v12_2 != 0) && (v12_2.length() > 0)) {
                                        v3 = com.yunke.aioutbound.provider.AIOutProvider.b(v10_10, v0_12, v13_4, v11_19.getNewConfig());
                                        v5_2.putBoolean("isTakeover", v3);
                                        return v5_2;
                                    }
                                }
                                if (v11_19 != null) {
                                    int v12_4 = v11_19.getConfig();
                                    if ((v12_4 != 0) && (v12_4.length() > 0)) {
                                        v3 = com.yunke.aioutbound.provider.AIOutProvider.a(v10_10, v0_12, v13_4, v11_19.getConfig());
                                        v5_2.putBoolean("isTakeover", v3);
                                        return v5_2;
                                    }
                                }
                                v3 = 1;
                                v5_2.putBoolean("isTakeover", v3);
                                return v5_2;
                            }
                        }
                        ec4.k(v0_12, "判断是否AI接管 context 不可用 callTime=", "AIOutProvider");
                    }
                    v5_2.putBoolean("isTakeover", v3);
                    return v5_2;
                } else {
                }
            case 1904786590:
                if (p11.equals("getCallData")) {
                    String v0_8;
                    if (p13 == null) {
                        v0_8 = "";
                    } else {
                        v0_8 = p13.getString("callActionId");
                        if (v0_8 == null) {
                        }
                    }
                    com.yunke.lib_common.util.LogUtil.w("AIOutProvider", "查询通话数据 callActionId=".concat(v0_8));
                } else {
                }
                break;
            default:
        }
        return super.call(p11, p12, p13);
    }

    public final int delete(android.net.Uri p1, String p2, String[] p3)
    {
        p1.getClass();
        this = new UnsupportedOperationException;
        super("Delete operation not supported");
        throw super;
    }

    public final String getType(android.net.Uri p2)
    {
        p2.getClass();
        int v1_4 = com.yunke.aioutbound.provider.AIOutProvider.a.match(p2);
        if (v1_4 == 1) {
            return "vnd.android.cursor.dir/vnd.your.authority.all";
        } else {
            if (v1_4 != 2) {
                wq1.C(p2, "Unknown URI: ");
                return 0;
            } else {
                return "vnd.android.cursor.item/vnd.your.authority.specific";
            }
        }
    }

    public final android.net.Uri insert(android.net.Uri p1, android.content.ContentValues p2)
    {
        p1.getClass();
        this = new UnsupportedOperationException;
        super("Insert operation not supported");
        throw super;
    }

    public final boolean onCreate()
    {
        return 1;
    }

    public final android.database.Cursor query(android.net.Uri p1, String[] p2, String p3, String[] p4, String p5)
    {
        p1.getClass();
        int v0_6 = com.yunke.aioutbound.provider.AIOutProvider.a.match(p1);
        if (v0_6 == 1) {
            return 0;
        } else {
            if (v0_6 != 2) {
                wq1.C(p1, "Unknown URI: ");
                return 0;
            } else {
                int v0_5 = ((String) p1.getPathSegments().get(0));
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "first_property")) {
                    kotlin.jvm.internal.Intrinsics.areEqual(v0_5, "second_property");
                    return 0;
                } else {
                    return 0;
                }
            }
        }
    }

    public final int update(android.net.Uri p1, android.content.ContentValues p2, String p3, String[] p4)
    {
        p1.getClass();
        this = new UnsupportedOperationException;
        super("Update operation not supported");
        throw super;
    }
}
