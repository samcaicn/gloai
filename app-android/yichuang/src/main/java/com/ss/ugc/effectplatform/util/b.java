package com.ss.ugc.effectplatform.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* compiled from: CommonUtilEx.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"convertToEncoding", "", "", "contentEncoding", "Lbytekn/foundation/io/file/ContentEncoding;", "effect_base_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {

    /* compiled from: CommonUtilEx.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/nio/charset/Charset;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function0<Charset> {
        final /* synthetic */ c.a.d.a.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c.a.d.a.b bVar) {
            super(0);
            this.a = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Charset invoke() {
            if (c.a[this.a.ordinal()] == 1) {
                return Charsets.f1669f;
            }
            return Charsets.b;
        }
    }

    public static final String a(byte[] convertToEncoding, c.a.d.a.b contentEncoding) {
        kotlin.jvm.internal.l.d(convertToEncoding, "$this$convertToEncoding");
        kotlin.jvm.internal.l.d(contentEncoding, "contentEncoding");
        return new String(convertToEncoding, (Charset) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(new a(contentEncoding), Function0.class, "com.byted.broadcast.lite")).invoke(), Charset.class, "com.byted.broadcast.lite"));
    }
}
