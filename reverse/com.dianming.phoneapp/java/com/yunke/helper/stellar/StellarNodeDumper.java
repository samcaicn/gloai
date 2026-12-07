package com.yunke.helper.stellar;
public final class StellarNodeDumper {
    public static final com.yunke.helper.stellar.StellarNodeDumper a = None;
    private static final String b = "StellarNodeDumper";
    private static final String c = "/sdcard";
    private static final long d = 300;
    private static final long e = 15000;
    private static final java.util.concurrent.atomic.AtomicLong f;
    private static volatile com.yunke.rpa.accessibilty.StellarDumpBridge g;
    public static final int h;

    static StellarNodeDumper()
    {
        com.yunke.helper.stellar.StellarNodeDumper.a = new com.yunke.helper.stellar.StellarNodeDumper();
        com.yunke.helper.stellar.StellarNodeDumper.f = new java.util.concurrent.atomic.AtomicLong(System.currentTimeMillis());
        com.yunke.helper.stellar.StellarNodeDumper.h = 8;
        return;
    }

    private StellarNodeDumper()
    {
        return;
    }

    public static final synthetic Object a(com.yunke.helper.stellar.StellarNodeDumper p0, java.io.File p1, kotlin.coroutines.Continuation p2)
    {
        return p0.f(p1, p2);
    }

    private final declared_synchronized com.yunke.rpa.accessibilty.StellarDumpBridge d()
    {
        String v0_0 = com.yunke.helper.stellar.StellarNodeDumper.g;
        if (v0_0 == null) {
            String v0_2 = 0;
            try {
                String v1_3 = com.yunke.rpa.b.e();
            } catch (String v1_4) {
                String v1_5 = v1_4.getMessage();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("获取Rpa infoProvider失败: ");
                v3_1.append(v1_5);
                com.yunke.util.j.c("StellarNodeDumper", v3_1.toString());
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                String v1_2 = new com.yunke.rpa.accessibilty.StellarDumpBridge(v0_2);
                m3.b.b().c(v1_2);
                com.yunke.util.j.c("StellarNodeDumper", "StellarDumpBridge已注册到AccessibilityDevice");
                return v1_2;
            }
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                v1_2 = new com.yunke.rpa.accessibilty.StellarDumpBridge(v0_2);
                m3.b.b().c(v1_2);
                com.yunke.util.j.c("StellarNodeDumper", "StellarDumpBridge已注册到AccessibilityDevice");
                return v1_2;
            } else {
                v0_2 = v1_3.d();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                v1_2 = new com.yunke.rpa.accessibilty.StellarDumpBridge(v0_2);
                m3.b.b().c(v1_2);
                com.yunke.util.j.c("StellarNodeDumper", "StellarDumpBridge已注册到AccessibilityDevice");
                return v1_2;
            }
        } else {
            return v0_0;
        }
    }

    private final String e(java.io.File p3)
    {
        try {
            if (!p3.exists()) {
                return 0;
            } else {
                return kotlin.io.FilesKt.readText$default(p3, 0, 1, 0);
            }
        } catch (Exception) {
            return 0;
        }
    }

    private final Object f(java.io.File p11, kotlin.coroutines.Continuation p12)
    {
        com.yunke.helper.stellar.StellarNodeDumper$b v0_2;
        if (!(p12 instanceof com.yunke.helper.stellar.StellarNodeDumper$b)) {
            v0_2 = new com.yunke.helper.stellar.StellarNodeDumper$b(this, p12);
        } else {
            v0_2 = ((com.yunke.helper.stellar.StellarNodeDumper$b) p12);
            Object v1_2 = ((com.yunke.helper.stellar.StellarNodeDumper$b) p12).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.stellar.StellarNodeDumper$b) p12).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.stellar.StellarNodeDumper v2_1;
        long v4_1;
        Object v12_1 = v0_2.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.stellar.StellarNodeDumper v2_0 = v0_2.f;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            v4_1 = (System.currentTimeMillis() + 15000);
            v2_1 = this;
        } else {
            if (v2_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v4_1 = v0_2.c;
                p11 = ((java.io.File) v0_2.b);
                v2_1 = ((com.yunke.helper.stellar.StellarNodeDumper) v0_2.a);
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        while (System.currentTimeMillis() < v4_1) {
            Object v12_4 = v2_1.e(p11);
            if ((v12_4 == null) || (!kotlin.text.StringsKt.endsWith$default(v12_4, "</hierarchy>", 0, 2, 0))) {
                v0_2.a = v2_1;
                v0_2.b = p11;
                v0_2.c = v4_1;
                v0_2.f = 1;
                if (kotlinx.coroutines.DelayKt.delay(300, v0_2) == v1_1) {
                    return v1_1;
                }
            } else {
                return v12_4;
            }
        }
        return 0;
    }

    public final com.yunke.rpa.accessibilty.StellarDumpBridge b()
    {
        return com.yunke.helper.stellar.StellarNodeDumper.g;
    }

    public final Object c(kotlin.coroutines.Continuation p13)
    {
        com.yunke.helper.stellar.StellarNodeDumper v0_4;
        if (!(p13 instanceof com.yunke.helper.stellar.StellarNodeDumper$a)) {
            v0_4 = new com.yunke.helper.stellar.StellarNodeDumper$a(this, p13);
        } else {
            v0_4 = ((com.yunke.helper.stellar.StellarNodeDumper$a) p13);
            Object v1_2 = ((com.yunke.helper.stellar.StellarNodeDumper$a) p13).f;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.stellar.StellarNodeDumper$a) p13).f = (v1_2 - -2147483648);
            }
        }
        com.yunke.helper.stellar.StellarNodeDumper v4_1;
        String v2_7;
        com.yunke.helper.stellar.StellarNodeDumper v0_1;
        int v5_6;
        Object v13_4 = v0_4.d;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_2 = v0_4.f;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v13_4);
            Object v13_12 = com.yunke.helper.stellar.StellarManager.a;
            if ((v13_12.f().getValue() instanceof com.yunke.helper.stellar.StellarState$Connected)) {
                StringBuilder v8_3 = com.yunke.helper.stellar.StellarNodeDumper.f.incrementAndGet();
                String v10_1 = new StringBuilder();
                v10_1.append("/sdcard/stellar_dump_");
                v10_1.append(v8_3);
                v10_1.append(".xml");
                v2_7 = new java.io.File(v10_1.toString());
                StringBuilder v8_6 = v2_7.getAbsolutePath();
                String v9_2 = new StringBuilder();
                v9_2.append("uiautomator dump ");
                v9_2.append(v8_6);
                StringBuilder v8_7 = v9_2.toString();
                v0_4.a = this;
                v0_4.b = v2_7;
                v0_4.f = 1;
                v13_4 = v13_12.l(v8_7, v0_4);
                if (v13_4 != v1_1) {
                    v5_6 = this;
                    if (((Boolean) v13_4).booleanValue()) {
                        v0_4.a = v5_6;
                        v0_4.b = v2_7;
                        v0_4.f = 2;
                        v13_4 = v5_6.f(v2_7, v0_4);
                        if (v13_4 != v1_1) {
                            v4_1 = v5_6;
                            Object v13_19 = ((String) v13_4);
                            if (v13_19 != null) {
                                int v5_0;
                                com.yunke.helper.stellar.StellarNodeDumper v4_4 = v4_1.d().g(v13_19);
                                if (v4_4 == null) {
                                    v5_0 = "失败";
                                } else {
                                    v5_0 = "成功";
                                }
                                Object v13_1 = v13_19.length();
                                String v6_0 = v2_7.getName();
                                StringBuilder v8_1 = new StringBuilder();
                                v8_1.append("dump赋值");
                                v8_1.append(v5_0);
                                v8_1.append("，xml长度=");
                                v8_1.append(v13_1);
                                v8_1.append("，文件=");
                                v8_1.append(v6_0);
                                com.yunke.util.j.c("StellarNodeDumper", v8_1.toString());
                                String v2_0 = v2_7.getAbsolutePath();
                                int v5_3 = new StringBuilder();
                                v5_3.append("rm -f ");
                                v5_3.append(v2_0);
                                String v2_1 = v5_3.toString();
                                v0_4.a = 0;
                                v0_4.b = 0;
                                v0_4.c = v4_4;
                                v0_4.f = 3;
                                if (com.yunke.helper.stellar.StellarManager.a.l(v2_1, v0_4) != v1_1) {
                                    v0_1 = v4_4;
                                } else {
                                    return v1_1;
                                }
                            } else {
                                com.yunke.util.j.c("StellarNodeDumper", "等待dump文件超时/失败");
                                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                            }
                        }
                    } else {
                        com.yunke.util.j.c("StellarNodeDumper", "dump命令提交失败（Stellar服务异常）");
                        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
                    }
                }
            } else {
                com.yunke.util.j.c("StellarNodeDumper", "Stellar未连接，无法dump");
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
            }
        } else {
            if (v2_2 == 1) {
                v2_7 = ((java.io.File) v0_4.b);
                v5_6 = ((com.yunke.helper.stellar.StellarNodeDumper) v0_4.a);
                kotlin.ResultKt.throwOnFailure(v13_4);
            } else {
                if (v2_2 == 2) {
                    v2_7 = ((java.io.File) v0_4.b);
                    v4_1 = ((com.yunke.helper.stellar.StellarNodeDumper) v0_4.a);
                    kotlin.ResultKt.throwOnFailure(v13_4);
                } else {
                    if (v2_2 != 3) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v0_1 = v0_4.c;
                        kotlin.ResultKt.throwOnFailure(v13_4);
                    }
                }
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_1);
    }
}
