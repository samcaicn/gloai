package com.yunke.repository.net.interceptor;
public final class HttpLogInterceptor$Companion {

    private HttpLogInterceptor$Companion()
    {
        return;
    }

    public synthetic HttpLogInterceptor$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic boolean access$bodyHasUnknownEncoding(com.yunke.repository.net.interceptor.HttpLogInterceptor$Companion p0, okhttp3.Headers p1)
    {
        return p0.bodyHasUnknownEncoding(p1);
    }

    private final boolean bodyHasUnknownEncoding(okhttp3.Headers p3)
    {
        boolean v3_3 = p3.get("Content-Encoding");
        if ((!v3_3) || ((kotlin.text.StringsKt.equals(v3_3, "identity", 1)) || (kotlin.text.StringsKt.equals(v3_3, "gzip", 1)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isPlaintext$yunke_repository_release(okio.Buffer p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "buffer");
        try {
            okio.Buffer v2_1 = new okio.Buffer();
            long v5 = 64;
        } catch (java.io.EOFException) {
            return 0;
        }
        if (p8.size() < 64) {
            v5 = p8.size();
        }
        p8.copyTo(v2_1, 0, v5);
        int v8_1 = 0;
        while (v8_1 < 16) {
            if (!v2_1.exhausted()) {
                boolean v1_3 = v2_1.readUtf8CodePoint();
                if ((!Character.isISOControl(v1_3)) || (Character.isWhitespace(v1_3))) {
                    v8_1++;
                } else {
                    return 0;
                }
            } else {
                break;
            }
        }
        return 1;
    }
}
