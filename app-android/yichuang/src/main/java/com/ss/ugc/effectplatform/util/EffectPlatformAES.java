package com.ss.ugc.effectplatform.util;

import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EffectPlatformAES.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u0006J\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/util/EffectPlatformAES;", "", "()V", "TAG", "", "defaultCryptKey", "", "getDefaultCryptKey", "()[B", "defaultCryptKey$delegate", "Lkotlin/Lazy;", "iMonitorReport", "Lbytekn/foundation/concurrent/SharedReference;", "Lcom/ss/ugc/effectplatform/monitor/IMonitorReport;", "getIMonitorReport", "()Lbytekn/foundation/concurrent/SharedReference;", "platformVersion", "getPlatformVersion", "()Ljava/lang/String;", "setPlatformVersion", "(Ljava/lang/String;)V", "decrypt", "content", "cryptKey", "encrypt", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.util.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectPlatformAES {
    public static final EffectPlatformAES a = new EffectPlatformAES();
    private static String b = PlatformUtil.a.a();
    private static final c.a.b.b<IMonitorReport> c = new c.a.b.b<>((Object) null);

    /* renamed from: d, reason: collision with root package name */
    private static final Lazy f1194d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, "com.byted.broadcast.lite"));

    public final byte[] c() {
        return (byte[]) f1194d.a();
    }

    private EffectPlatformAES() {
    }

    public final String a() {
        return b;
    }

    public final c.a.b.b<IMonitorReport> b() {
        return c;
    }

    /* compiled from: EffectPlatformAES.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.util.h$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class a extends Lambda implements Function0<byte[]> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            String a2 = EffectPlatformAES.a.a();
            c.a.e.b.a.a("EffectPlatformAES", "initialize-->platformVersion=" + a2);
            if (a2 == null) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException(), Throwable.class, "com.byted.broadcast.lite"));
            }
            String a3 = c.a.c.c.a(c.a.c.h.a(com.ss.ugc.effectplatform.f.a.a(a2 + ":android")));
            if (a3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String substring = a3.substring(8, 24);
            kotlin.jvm.internal.l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            c.a.e.b.a.a("EffectPlatformAES", "md5: " + a2 + ":android -> " + substring);
            return com.ss.ugc.effectplatform.f.a.a(substring);
        }
    }

    public static /* synthetic */ String a(EffectPlatformAES effectPlatformAES, String str, byte[] bArr, int i, Object obj) {
        if ((i & 2) != 0) {
            bArr = effectPlatformAES.c();
        }
        return effectPlatformAES.a(str, bArr);
    }

    public final String a(String str, byte[] cryptKey) {
        kotlin.jvm.internal.l.d(cryptKey, "cryptKey");
        if (str == null) {
            return null;
        }
        if (kotlin.text.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return "";
        }
        RuntimeException runtimeException = new RuntimeException();
        try {
            return b.a(c.a.c.a.a.a(c.a.c.a.a.a.a(str), cryptKey, cryptKey, c.a.c.i.b), c.a.d.a.b.a);
        } catch (Exception e2) {
            c.a.e.b.a.a("EffectPlatformAES", "decrypt failed!, content: " + str + ", platformVersion: " + b, (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            boolean a2 = kotlin.jvm.internal.l.a((Object) b, (Object) PlatformUtil.a.a());
            IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(c.a(), IMonitorReport.class, "com.byted.broadcast.lite");
            if (iMonitorReport == null) {
                return null;
            }
            com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, str, e2.getMessage(), c.a.g.b.a((Exception) ZeusTransformUtils.preCheckCast(runtimeException, Exception.class, "com.byted.broadcast.lite")), a2 ? 1 : 0, b, !Arrays.equals(c(), cryptKey) ? 1 : 0);
            return null;
        }
    }
}
