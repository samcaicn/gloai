package com.bytedance.android.annie.service.network;

import com.bytedance.retrofit2.mime.MimeUtil;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* compiled from: NetworkRequestImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/annie/service/network/StringResponseBodyConverter;", "", "()V", "convert", "", "value", "Lcom/bytedance/retrofit2/mime/TypedInput;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.network.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StringResponseBodyConverter {

    /* renamed from: a, reason: collision with root package name */
    public static final StringResponseBodyConverter f1850a = new StringResponseBodyConverter();

    private StringResponseBodyConverter() {
    }

    public final String a(TypedInput typedInput) {
        TypedInput typedInput2 = (TypedInput) ZeusTransformUtils.wrapperContextForParams(typedInput, TypedInput.class, "com.byted.broadcast.lite");
        if (typedInput2 == null || !ZeusTransformUtils.instanceOf(typedInput2, TypedByteArray.class)) {
            return null;
        }
        try {
            String parseCharset = typedInput2.mimeType() != null ? MimeUtil.parseCharset(typedInput2.mimeType(), "UTF-8") : "UTF-8";
            byte[] bytes = ((TypedByteArray) ZeusTransformUtils.preCheckCast(typedInput2, TypedByteArray.class, "com.byted.broadcast.lite")).getBytes();
            kotlin.jvm.internal.l.b(bytes, "value.bytes");
            Charset forName = Charset.forName(parseCharset);
            kotlin.jvm.internal.l.b(forName, "Charset.forName(charset)");
            return new String(bytes, forName);
        } catch (Throwable unused) {
            return null;
        }
    }
}
