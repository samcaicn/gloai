package com.bytedance.android.annie.lynx.resource;

import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.io.c;
import kotlin.jvm.internal.l;

/* compiled from: ByteUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nR\u0018\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/annie/lynx/resource/ByteUtil;", "", "()V", "closeStream", "", "kotlin.jvm.PlatformType", "Ljava/lang/Boolean;", "readBytes", "", "inputStream", "Ljava/io/InputStream;", "annie-lynx_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.lynx.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ByteUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final ByteUtil f1644a = new ByteUtil();

    /* renamed from: b, reason: collision with root package name */
    private static final Boolean f1645b;

    static {
        d<Boolean> dVar = a.N;
        l.b(dVar, "AnnieConfigSettingKeys.FIX_LYNX_FILE_STREAM_CLOSE");
        f1645b = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
    }

    private ByteUtil() {
    }

    public final byte[] a(InputStream inputStream) {
        if (inputStream == null) {
            return null;
        }
        Boolean bool = f1645b;
        l.b(bool, "closeStream");
        if (bool.booleanValue()) {
            Closeable closeable = (Closeable) ZeusTransformUtils.preCheckCast(inputStream, Closeable.class, "com.byted.broadcast.lite");
            Throwable th = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
            try {
                closeable = (Closeable) ZeusTransformUtils.preCheckCast(new ByteArrayOutputStream(Math.max(8192, inputStream.available())), Closeable.class, "com.byted.broadcast.lite");
                Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast((Object) null, Throwable.class, "com.byted.broadcast.lite");
                try {
                    ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) ZeusTransformUtils.preCheckCast(closeable, ByteArrayOutputStream.class, "com.byted.broadcast.lite");
                    b.a(inputStream, (OutputStream) ZeusTransformUtils.preCheckCast(byteArrayOutputStream, OutputStream.class, "com.byted.broadcast.lite"), 0, 2, (Object) null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    c.a(closeable, th2);
                    c.a(closeable, th);
                    return byteArray;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } finally {
                }
            }
        } else {
            return b.a(inputStream);
        }
    }
}
