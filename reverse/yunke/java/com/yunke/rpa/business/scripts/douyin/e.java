package com.yunke.rpa.business.scripts.douyin;
public abstract class e {

    public static void a(String p18)
    {
        if (p18 != null) {
            com.yunke.rpa.business.d.a();
            Object[] v3_0 = new kotlin.jvm.internal.Ref$ObjectRef();
            com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$captureMoreLiveData$2 v4_0 = com.yunke.base.utils.q.a;
            int v5_2 = com.yunke.base.YKAppContext.Companion;
            String v6_2 = v4_0.c(v5_2.getContext());
            if (v6_2 != null) {
                kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseBasicData$1$1(v6_2, v3_0, 0), 1, 0);
            }
            Object[] v3_19;
            kotlin.Pair v7_2 = kotlin.f.a(((String) kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseBasicData$basicDataUrl$1(0), 1, 0)), v3_0.element);
            kotlin.jvm.internal.Ref$ObjectRef v8_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            kotlin.jvm.internal.Ref$ObjectRef v9_1 = new kotlin.jvm.internal.Ref$ObjectRef();
            kotlin.Pair v0_5 = com.yunke.rpa.util.By.a;
            Object[] v3_17 = v0_5.x("收获音浪").s(1000);
            if (v3_17 == null) {
                v3_19 = 800;
            } else {
                Object[] v3_18 = v3_17.bounds();
                if (v3_18 == null) {
                } else {
                    v3_19 = v3_18.bottom;
                }
            }
            kotlin.c v14 = com.yunke.rpa.business.scripts.c.c;
            int v15_3 = v3_19;
            android.graphics.Bitmap v11_4 = v0_5.c("TextView").K("更多数据").L(1).c(0, 0, ((Number) v14.getValue()).intValue(), v3_19).s(2000);
            if (v11_4 != null) {
                int v5_1;
                timber.log.Timber$a v12_3 = timber.log.Timber.a;
                Object[] v3_20 = v12_3.v("DY");
                int v1_23 = v11_4.text();
                int v10_15 = new StringBuilder();
                com.yunke.base.YKAppContext$Companion v17 = v5_2;
                v10_15.append("点击 单场");
                v10_15.append(v1_23);
                int v10_16 = new Object[0];
                v3_20.a(v10_15.toString(), v10_16);
                v11_4.clicks();
                v0_5.v(8000);
                int v1_26 = new kotlin.jvm.internal.Ref$ObjectRef();
                Object[] v3_24 = v0_5.x("数据表现").u(3000);
                if (v3_24 == null) {
                    v5_1 = 0;
                } else {
                    v3_24.clicks();
                    int v10_19 = new Object[0];
                    v12_3.v("DY").a("点击数据表现按钮", v10_19);
                    v0_5.v(5000);
                    Object[] v3_3 = kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseSingleData$1$1(0), 1, 0);
                    android.graphics.Bitmap v11_1 = v4_0.c(v17.getContext());
                    Object v16 = v3_3;
                    if (v11_1 != null) {
                        kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseSingleData$1$2$1(v11_1, v1_26, 0), 1, 0);
                    }
                    v5_1 = v16;
                }
                int v5_3;
                v0_5.b();
                v0_5.v(2000);
                v8_1.element = kotlin.f.a(v5_1, v1_26.element);
                int v1_4 = v0_5.c("TextView").H("交易数据").s(2000);
                if (v1_4 == 0) {
                    v5_3 = 0;
                } else {
                    v5_3 = v1_4.parent();
                }
                if (v5_3 != 0) {
                    v5_3.bounds();
                    int v1_8 = v0_5.c("TextView").F("更多数据").c(0, v15_3, ((Number) v14.getValue()).intValue(), ((Number) com.yunke.rpa.business.scripts.c.b.getValue()).intValue()).s(2000);
                    if (v1_8 != 0) {
                        Object[] v3_10 = v12_3.v("DY");
                        int v5_8 = v1_8.text();
                        String v6_4 = new StringBuilder();
                        v6_4.append("点击 交易数据");
                        v6_4.append(v5_8);
                        v6_4.append(" ");
                        int v10_5 = new Object[0];
                        v3_10.a(v6_4.toString(), v10_5);
                        v1_8.clicks();
                        v0_5.v(5000);
                        int v1_11 = v0_5.y("近5分钟数据").s(1000);
                        if (v1_11 != 0) {
                            int v5_11 = new Object[0];
                            v12_3.v("DY").a("点击 近5分钟数据 ", v5_11);
                            v1_11.clicks();
                            v0_5.v(2000);
                        }
                        int v1_14 = v0_5.y("查看更多").s(1500);
                        if (v1_14 != 0) {
                            Object[] v3_12 = new Object[0];
                            v12_3.v("DY").a("点击 查看更多 ", v3_12);
                            int v1_15 = v1_14.parent();
                            if (v1_15 != 0) {
                                v1_15.clicks();
                            }
                            v0_5.v(1000);
                        }
                        int v1_18;
                        kotlin.Pair v0_2 = new kotlin.jvm.internal.Ref$ObjectRef();
                        int v1_17 = v4_0.c(v17.getContext());
                        if (v1_17 == 0) {
                            v1_18 = 0;
                        } else {
                            kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseGoodsData$1$1(v1_17, v0_2, 0), 1, 0);
                            v1_18 = kotlinx.coroutines.g.d(0, new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$parseGoodsData$1$2(0), 1, 0);
                        }
                        v9_1.element = kotlin.f.a(v1_18, v0_2.element);
                    }
                }
            }
            int v1_21 = com.yunke.base.app.AppScopeKt.b();
            com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$captureMoreLiveData$2 v4_1 = new com.yunke.rpa.business.scripts.douyin.DyCaptureMoreLiveDataModel$captureMoreLiveData$2;
            v4_1(v7_2, v8_1, v9_1, p18, 0);
            kotlinx.coroutines.g.b(v1_21, 0, 0, v4_1, 3, 0);
            return;
        } else {
            return;
        }
    }
}
