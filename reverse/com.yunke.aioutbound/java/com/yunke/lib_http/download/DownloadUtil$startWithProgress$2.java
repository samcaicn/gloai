package com.yunke.lib_http.download;
public final class DownloadUtil$startWithProgress$2 implements okhttp3.Callback {
    final synthetic kotlin.jvm.functions.Function1 $onError;
    final synthetic kotlin.jvm.functions.Function2 $onProgress;
    final synthetic kotlin.jvm.functions.Function1 $onSuccess;
    final synthetic java.io.File $target;
    final synthetic java.io.File $tmpFile;
    final synthetic String $url;

    public DownloadUtil$startWithProgress$2(java.io.File p1, kotlin.jvm.functions.Function1 p2, java.io.File p3, kotlin.jvm.functions.Function1 p4, String p5, kotlin.jvm.functions.Function2 p6)
    {
        this.$tmpFile = p1;
        this.$onError = p2;
        this.$target = p3;
        this.$onSuccess = p4;
        this.$url = p5;
        this.$onProgress = p6;
        return;
    }

    public void onFailure(okhttp3.Call p1, java.io.IOException p2)
    {
        p1.getClass();
        p2.getClass();
        this.$tmpFile.delete();
        this.$onError.invoke(p2);
        return;
    }

    public void onResponse(okhttp3.Call p23, okhttp3.Response p24)
    {
        p23.getClass();
        p24.getClass();
        String v3_6 = this.$tmpFile;
        kotlin.jvm.functions.Function1 v4 = this.$onError;
        String v5_4 = this.$target;
        StringBuilder v6_2 = this.$onSuccess;
        String v7 = this.$url;
        java.io.IOException v0_1 = this.$onProgress;
        try {
            if (p24.isSuccessful()) {
                String v2_3 = p24.body();
                if (v2_3 != null) {
                    long v10_0 = v2_3.contentLength();
                    String v2_5 = v2_3.byteStream();
                    try {
                        String v8_3 = new java.io.FileOutputStream(v3_6);
                    } catch (java.io.IOException v0_16) {
                        String v5_6 = v0_16;
                        try {
                            throw v5_6;
                        } catch (java.io.IOException v0_17) {
                            kotlin.io.CloseableKt.closeFinally(v2_5, v5_6);
                            throw v0_17;
                        }
                    }
                    byte[] v12_1 = new byte[8192];
                    int v13_1 = -1;
                    Long v14 = -1;
                    long v16 = 0;
                    while (!p23.isCanceled()) {
                        int v15_1 = v2_5.read(v12_1);
                        if (v15_1 == v13_1) {
                            v8_3.flush();
                            kotlin.io.CloseableKt.closeFinally(v8_3, 0);
                            kotlin.io.CloseableKt.closeFinally(v2_5, 0);
                            if (v5_4.exists()) {
                                v5_4.delete();
                            }
                            if (!v3_6.renameTo(v5_4)) {
                                throw new java.io.IOException("Rename tmp file failed");
                            } else {
                                v6_2.invoke(v5_4);
                                kotlin.io.CloseableKt.closeFinally(p24, 0);
                                return;
                            }
                        } else {
                            v8_3.write(v12_1, 0, v15_1);
                            long v20 = v10_0;
                            v16 += ((long) v15_1);
                            if (v20 <= 0) {
                                v0_1.invoke(Long.valueOf(v16), Long.valueOf(-1));
                            } else {
                                int v9_7 = ((int) ((100 * v16) / v20));
                                if (v9_7 != v14) {
                                    v0_1.invoke(Long.valueOf(v16), Long.valueOf(v20));
                                    v14 = v9_7;
                                }
                            }
                            v10_0 = v20;
                            v13_1 = -1;
                        }
                    }
                    throw new java.io.IOException("Canceled");
                } else {
                    v3_6.delete();
                    v4.invoke(new java.io.IOException("Empty response body"));
                    kotlin.io.CloseableKt.closeFinally(p24, 0);
                    return;
                }
            } else {
                v3_6.delete();
                String v3_5 = p24.code();
                String v5_2 = new StringBuilder("HTTP ");
                v5_2.append(v3_5);
                v4.invoke(new java.io.IOException(v5_2.toString()));
                kotlin.io.CloseableKt.closeFinally(p24, 0);
                return;
            }
        } catch (java.io.IOException v0_2) {
            String v2_0 = v0_2;
            try {
                throw v2_0;
            } catch (java.io.IOException v0_3) {
                kotlin.io.CloseableKt.closeFinally(p24, v2_0);
                throw v0_3;
            }
        }
    }
}
