package com.bytedance.android.live.effect.soundeffect;

import com.bytedance.c.a.aa;
import com.bytedance.c.a.g;
import com.bytedance.c.a.w;
import com.bytedance.c.a.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;

/* compiled from: SoundRepelContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B\u0005¢\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0011\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext;", "Lcom/bytedance/live/datacontext/DataContext;", "()V", "effectGameState", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "", "getEffectGameState", "()Lcom/bytedance/live/datacontext/IMutableNonNull;", "effectGameState$delegate", "Lcom/bytedance/live/datacontext/MemberDelegate;", "ktvState", "getKtvState", "ktvState$delegate", "soundEffectState", "Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext$SoundEffectState;", "getSoundEffectState", "soundEffectState$delegate", "soundEffectUsing", "getSoundEffectUsing", "()Z", "Companion", "SoundEffectState", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.soundeffect.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class SoundRepelContext extends g {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ h[] f4077a = {(h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(SoundRepelContext.class), "soundEffectState", "getSoundEffectState()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(SoundRepelContext.class), "ktvState", "getKtvState()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite"), (h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(SoundRepelContext.class), "effectGameState", "getEffectGameState()Lcom/bytedance/live/datacontext/IMutableNonNull;")), h.class, "com.byted.broadcast.lite")};

    /* renamed from: b, reason: collision with root package name */
    public static final a f4078b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private final z f4079c = aa.a(this, b.ENABLE, (Function1) null, 2, (Object) null);
    private final z d = aa.a(this, false, (Function1) null, 2, (Object) null);
    private final z e = aa.a(this, false, (Function1) null, 2, (Object) null);

    /* compiled from: SoundRepelContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext$SoundEffectState;", "", "(Ljava/lang/String;I)V", "ENABLE", "USING", "DISABLE_CAUSE_KTV", "DISABLE_CAUSE_SOUNDSTICKER", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum b {
        ENABLE,
        USING,
        DISABLE_CAUSE_KTV,
        DISABLE_CAUSE_SOUNDSTICKER;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    public final w<b> a() {
        return (w) ZeusTransformUtils.preCheckCast(this.f4079c.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"), f4077a[0]), w.class, "com.byted.broadcast.lite");
    }

    public final w<Boolean> b() {
        return (w) ZeusTransformUtils.preCheckCast(this.e.a((g) ZeusTransformUtils.preCheckCast(this, g.class, "com.byted.broadcast.lite"), f4077a[2]), w.class, "com.byted.broadcast.lite");
    }

    /* compiled from: SoundRepelContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/effect/soundeffect/SoundRepelContext$Companion;", "", "()V", "TAG", "", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.soundeffect.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
