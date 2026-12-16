package com.apmplus.sdk.cloudmessage.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Map;

/* compiled from: DefaultHttpServiceImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b implements e {

    /* renamed from: a, reason: collision with root package name */
    private static String f911a = "GET";

    /* renamed from: b, reason: collision with root package name */
    private static String f912b = "POST";

    @Override // com.apmplus.sdk.cloudmessage.b.e
    public final d a(String str, byte[] bArr, Map<String, String> map) {
        return a(str, bArr, f912b, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.apmplus.sdk.cloudmessage.b.e
    public final f a(String str, String str2) {
        return new c(str, str2);
    }

    @Override // com.apmplus.sdk.cloudmessage.b.e
    public final f a(String str, String str2, Map<String, String> map) {
        return new c(str, str2, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.apmplus.sdk.cloudmessage.b.d a(java.lang.String r10, byte[] r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apmplus.sdk.cloudmessage.b.b.a(java.lang.String, byte[], java.lang.String, java.util.Map):com.apmplus.sdk.cloudmessage.b.d");
    }

    private static byte[] a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        if (inputStream != null) {
            inputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }
}
