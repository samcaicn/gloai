package com.bytedance.android.annie.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* compiled from: RomUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0003\u0010\u0006R!\u0010\t\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\b\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\t\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/util/RomUtils;", "", "()V", "isFlyme", "", "isFlyme$annotations", "()Z", "isFlyme$delegate", "Lkotlin/Lazy;", "isMiui", "isMiui$annotations", "isMiui$delegate", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.j.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RomUtils {

    /* renamed from: a, reason: collision with root package name */
    public static final RomUtils f1592a = new RomUtils();

    /* renamed from: b, reason: collision with root package name */
    private static final g f1593b = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f1596a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: c, reason: collision with root package name */
    private static final g f1594c = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1595a, Function0.class, "com.byted.broadcast.lite"));

    public static final boolean a() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(f1593b.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public static final boolean b() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(f1594c.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    /* compiled from: RomUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.j.n$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1595a = new a();

        a() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0036, code lost:
        
            if (kotlin.e.n.a((java.lang.CharSequence) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, java.lang.CharSequence.class, "com.byted.broadcast.lite"), "Flyme", 0, false, 6, (java.lang.Object) null) < 0) goto L12;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean a() {
            /*
                r10 = this;
                java.lang.String r0 = android.os.Build.DISPLAY
                java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r1 = 0
                r3 = 1
                if (r0 == 0) goto L19
                int r0 = r0.length()
                if (r0 != 0) goto L17
                goto L19
            L17:
                r0 = 0
                goto L1a
            L19:
                r0 = 1
            L1a:
                if (r0 != 0) goto L38
                java.lang.String r0 = android.os.Build.DISPLAY
                java.lang.String r4 = "Build.DISPLAY"
                kotlin.jvm.internal.l.b(r0, r4)
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
                r4 = r0
                java.lang.CharSequence r4 = (java.lang.CharSequence) r4
                r6 = 0
                r7 = 0
                r8 = 6
                r9 = 0
                java.lang.String r5 = "Flyme"
                int r0 = kotlin.e.n.a(r4, r5, r6, r7, r8, r9)
                if (r0 >= 0) goto L5a
            L38:
                java.lang.String r0 = android.os.Build.USER
                java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                if (r0 == 0) goto L4d
                int r0 = r0.length()
                if (r0 != 0) goto L4b
                goto L4d
            L4b:
                r0 = 0
                goto L4e
            L4d:
                r0 = 1
            L4e:
                if (r0 != 0) goto L5b
                java.lang.String r0 = android.os.Build.USER
                java.lang.String r2 = "flyme"
                boolean r0 = kotlin.jvm.internal.l.a(r0, r2)
                if (r0 == 0) goto L5b
            L5a:
                r1 = 1
            L5b:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.util.RomUtils.a.a():boolean");
        }
    }

    /* compiled from: RomUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.j.n$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1596a = new b();

        b() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Boolean.valueOf(a());
        }

        public final boolean a() {
            try {
                return ZeusTransformUtils.forName("miui.os.Build", "com.byted.broadcast.lite") != null;
            } catch (Exception unused) {
                return false;
            }
        }
    }

    private RomUtils() {
    }
}
