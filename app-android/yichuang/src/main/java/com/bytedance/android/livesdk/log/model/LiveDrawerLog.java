package com.bytedance.android.livesdk.log.model;

import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: LiveDrawerLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/log/model/LiveDrawerLog;", "", "()V", "id", "", "getRoomId", "setRoomId", "roomId", "Companion", "livelogger_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.u.c.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveDrawerLog {
    private long b = -1;
    public static final a a = new a(null);
    private static final String c = c;
    private static final String c = c;
    private static final String d = d;
    private static final String d = d;
    private static final String e = e;
    private static final String e = e;
    private static final String[] f = {e, d, c};

    /* compiled from: LiveDrawerLog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/log/model/LiveDrawerLog$Companion;", "", "()V", "LIVE_DRAWER_LOG_DRAWER_PAGE", "", "LIVE_DRAWER_LOG_IS_FANS", "LIVE_DRAWER_LOG_IS_HOT", "LIVE_DRAWER_LOG_KEYS", "", "getLIVE_DRAWER_LOG_KEYS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "livelogger_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.u.c.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final String[] a() {
            return LiveDrawerLog.f;
        }
    }

    public final LiveDrawerLog a(long j) {
        this.b = j;
        return this;
    }

    /* renamed from: a, reason: from getter */
    public final long getB() {
        return this.b;
    }
}
