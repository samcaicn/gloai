package com.bytedance.android.annie.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.jvm.internal.l;

/* compiled from: Md5Utils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/annie/util/Md5Utils;", "", "()V", "hexDigits", "", "hexDigest", "", "bytes", "", "string", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Md5Utils {

    /* renamed from: a, reason: collision with root package name */
    public static final Md5Utils f1585a = new Md5Utils();

    /* renamed from: b, reason: collision with root package name */
    private static final char[] f1586b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private Md5Utils() {
    }

    public final String a(String str) {
        l.d(str, "string");
        String str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        try {
            byte[] bytes = str.getBytes(d.b);
            l.c(bytes, "(this as java.lang.String).getBytes(charset)");
            return a(bytes);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    private final String a(byte[] bArr) {
        String str = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] digest = messageDigest.digest();
            l.b(digest, "messageDigest.digest()");
            char[] cArr = new char[32];
            int i = 0;
            for (int i2 = 0; i2 < 16; i2++) {
                byte b2 = digest[i2];
                int i3 = i + 1;
                char[] cArr2 = f1586b;
                cArr[i] = cArr2[(b2 >>> 4) & 15];
                i = i3 + 1;
                cArr[i3] = cArr2[b2 & 15];
            }
            return cArr.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }
}
