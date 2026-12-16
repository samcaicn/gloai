package com.bytedance.android.live.core.feed;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: LiveAdParamsGlobal.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveAdParamsGlobal;", "", "()V", "isDrawIntoAdRoom", "", "()Z", "setDrawIntoAdRoom", "(Z)V", "roomId", "", "(Ljava/lang/Long;)Z", "resetLiveAdOuterFlow", "", "updateLiveAdInnerFlow", "Companion", "livecore_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.feed.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveAdParamsGlobal {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3357a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static LiveAdParamsGlobal f3358c;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3359b;

    @JvmStatic
    public static final synchronized LiveAdParamsGlobal d() {
        LiveAdParamsGlobal a2;
        synchronized (LiveAdParamsGlobal.class) {
            a2 = f3357a.a();
        }
        return a2;
    }

    private LiveAdParamsGlobal() {
    }

    public /* synthetic */ LiveAdParamsGlobal(kotlin.jvm.internal.g gVar) {
        this();
    }

    public final void a() {
        this.f3359b = false;
    }

    public final void b() {
        this.f3359b = true;
    }

    public final boolean a(Long l) {
        if (l != null) {
            return this.f3359b && !com.bytedance.android.livesdk.ac.a.a.a().a(((Number) ZeusTransformUtils.preCheckCast(l, Number.class, "com.byted.broadcast.lite")).longValue());
        }
        return this.f3359b;
    }

    /* compiled from: LiveAdParamsGlobal.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0007R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/core/feed/LiveAdParamsGlobal$Companion;", "", "()V", "instance", "Lcom/bytedance/android/live/core/feed/LiveAdParamsGlobal;", "getInstance", "()Lcom/bytedance/android/live/core/feed/LiveAdParamsGlobal;", "setInstance", "(Lcom/bytedance/android/live/core/feed/LiveAdParamsGlobal;)V", "get", "livecore_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.feed.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        private final LiveAdParamsGlobal b() {
            if (LiveAdParamsGlobal.f3358c == null) {
                LiveAdParamsGlobal.f3358c = new LiveAdParamsGlobal(null);
            }
            return LiveAdParamsGlobal.f3358c;
        }

        @JvmStatic
        public final synchronized LiveAdParamsGlobal a() {
            LiveAdParamsGlobal b2;
            b2 = ((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")).b();
            if (b2 == null) {
                l.a();
            }
            return b2;
        }
    }
}
