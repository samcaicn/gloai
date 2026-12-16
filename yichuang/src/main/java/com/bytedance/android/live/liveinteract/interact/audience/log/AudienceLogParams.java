package com.bytedance.android.live.liveinteract.interact.audience.log;

import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceGuestLog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u001f\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$¨\u0006("}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/log/AudienceLogParams;", "", "()V", "anchorId", "", "getAnchorId", "()Ljava/lang/String;", "setAnchorId", "(Ljava/lang/String;)V", "applySource", "", "getApplySource", "()I", "setApplySource", "(I)V", "connectionType", "getConnectionType", "setConnectionType", "fromUserId", "getFromUserId", "setFromUserId", "initLinkType", "getInitLinkType", "setInitLinkType", "isAutoApproved", "", "()Z", "setAutoApproved", "(Z)V", "isLinkMicQuickInvite", "setLinkMicQuickInvite", "roomId", "", "getRoomId", "()J", "setRoomId", "(J)V", "talkDuration", "getTalkDuration", "setTalkDuration", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudienceLogParams {

    /* renamed from: a, reason: collision with root package name */
    private boolean f5491a;
    private int d;
    private long e;
    private long h;

    /* renamed from: b, reason: collision with root package name */
    private String f5492b = "apply";

    /* renamed from: c, reason: collision with root package name */
    private String f5493c = "";
    private String f = "";
    private int g = 2;

    public final void a(boolean z) {
        this.f5491a = z;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getF5491a() {
        return this.f5491a;
    }

    public final void a(String str) {
        l.d(str, "<set-?>");
        this.f5492b = str;
    }

    /* renamed from: b, reason: from getter */
    public final String getF5492b() {
        return this.f5492b;
    }

    public final void b(String str) {
        l.d(str, "<set-?>");
        this.f5493c = str;
    }

    /* renamed from: c, reason: from getter */
    public final String getF5493c() {
        return this.f5493c;
    }

    public final void a(int i) {
        this.d = i;
    }

    /* renamed from: d, reason: from getter */
    public final int getD() {
        return this.d;
    }

    public final void a(long j) {
        this.e = j;
    }

    public final void c(String str) {
        l.d(str, "<set-?>");
        this.f = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void b(int i) {
        this.g = i;
    }

    /* renamed from: f, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final void b(long j) {
        this.h = j;
    }

    /* renamed from: g, reason: from getter */
    public final long getH() {
        return this.h;
    }
}
