package com.bytedance.android.live.liveinteract.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;

/* compiled from: LinkUserTalkDurationHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u0004J/\u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/liveinteract/utils/LinkUserTalkDurationHelper;", "", "()V", "duration", "", "isTalking", "", "lastTalkingTime", "targetLinkerId", "", "getTalkDuration", "onTalkStateUpdated", "", "linkIds", "", "talkState", "", "talkVolumes", "", "([Ljava/lang/String;[Z[I)V", "reset", "start", "interactId", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LinkUserTalkDurationHelper {

    /* renamed from: a, reason: collision with root package name */
    private String f4463a;

    /* renamed from: b, reason: collision with root package name */
    private long f4464b;

    /* renamed from: c, reason: collision with root package name */
    private long f4465c;
    private boolean d;

    public final void a(String str) {
        l.d(str, "interactId");
        this.f4463a = str;
        this.f4464b = 0L;
        this.f4465c = 0L;
        this.d = false;
    }

    public final void a() {
        this.f4463a = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
        this.f4464b = 0L;
        this.f4465c = 0L;
        this.d = false;
    }

    /* renamed from: b, reason: from getter */
    public final long getF4464b() {
        return this.f4464b;
    }

    public final void a(String[] strArr, boolean[] zArr, int[] iArr) {
        String str = this.f4463a;
        if (str == null || strArr == null || iArr == null || strArr.length != iArr.length) {
            return;
        }
        Integer valueOf = Integer.valueOf(j.b(strArr, str));
        if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() != -1)) {
            valueOf = null;
        }
        if (valueOf != null) {
            ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
        }
    }
}
