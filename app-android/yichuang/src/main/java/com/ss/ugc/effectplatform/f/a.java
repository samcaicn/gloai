package com.ss.ugc.effectplatform.f;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.text.Charsets;

/* compiled from: ByteArrayEx.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\"\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"toByteArrayExt", "", "", "toString", "startPos", "", "len", "contentEncoding", "Lbytekn/foundation/io/file/ContentEncoding;", "effect_base_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {

    /* compiled from: ByteArrayEx.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/nio/charset/Charset;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.f.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class C0051a extends Lambda implements Function0<Charset> {
        final /* synthetic */ c.a.d.a.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0051a(c.a.d.a.b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Charset invoke() {
            if (b.a[this.a.ordinal()] == 1) {
                return Charsets.f1669f;
            }
            return Charsets.b;
        }
    }

    public static final String a(byte[] toString, int i, int i2, c.a.d.a.b contentEncoding) {
        l.d(toString, "$this$toString");
        l.d(contentEncoding, "contentEncoding");
        return new String(toString, i, i2, (Charset) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(new C0051a(contentEncoding), Function0.class, "com.byted.broadcast.lite")).invoke(), Charset.class, "com.byted.broadcast.lite"));
    }

    public static final byte[] a(String toByteArrayExt) {
        l.d(toByteArrayExt, "$this$toByteArrayExt");
        byte[] bytes = toByteArrayExt.getBytes(Charsets.b);
        l.b(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }
}
