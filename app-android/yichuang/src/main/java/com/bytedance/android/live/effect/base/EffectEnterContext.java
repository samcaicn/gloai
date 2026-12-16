package com.bytedance.android.live.effect.base;

import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: EffectEnterContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/live/effect/base/EffectEnterContext;", "", "beautyClickTime", "", "enterSourceType", "", "(JI)V", "getBeautyClickTime", "()J", "setBeautyClickTime", "(J)V", "getEnterSourceType", "()I", "setEnterSourceType", "(I)V", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.base.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EffectEnterContext {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3841a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private long f3842b;

    /* renamed from: c, reason: collision with root package name */
    private int f3843c;

    public EffectEnterContext() {
        this(0L, 0, 3, null);
    }

    /* compiled from: EffectEnterContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/effect/base/EffectEnterContext$Companion;", "", "()V", "SOURCE_PREVIEW", "", "SOURCE_ROOM", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.base.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    public EffectEnterContext(long j, int i) {
        this.f3842b = j;
        this.f3843c = i;
    }

    public /* synthetic */ EffectEnterContext(long j, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? 0 : i);
    }

    /* renamed from: a, reason: from getter */
    public final long getF3842b() {
        return this.f3842b;
    }

    /* renamed from: b, reason: from getter */
    public final int getF3843c() {
        return this.f3843c;
    }
}
