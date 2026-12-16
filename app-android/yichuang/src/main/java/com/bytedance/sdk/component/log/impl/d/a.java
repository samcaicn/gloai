package com.bytedance.sdk.component.log.impl.d;

/* compiled from: EncryptUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    public static byte[] a(byte[] bArr, int i) {
        com.bytedance.sdk.component.log.impl.f l;
        com.bytedance.sdk.component.log.impl.h logNetDepend;
        if (bArr != null && i > 0) {
            try {
                if (bArr.length != i || (l = com.bytedance.sdk.component.log.impl.i.d().l()) == null || (logNetDepend = l.getLogNetDepend()) == null) {
                    return null;
                }
                return logNetDepend.encrypt(bArr, i);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }
}
