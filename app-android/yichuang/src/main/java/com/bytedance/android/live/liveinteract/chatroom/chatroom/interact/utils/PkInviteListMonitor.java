package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils;

import com.bytedance.android.live.core.monitor.f;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: PkInviteListMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u001d\u001a\u00020\u001cJ\u0006\u0010\u001e\u001a\u00020\u001cR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/interact/utils/PkInviteListMonitor;", "", "()V", "dataTime", "", "getDataTime", "()J", "setDataTime", "(J)V", "drawTime", "getDrawTime", "setDrawTime", "json", "Lorg/json/JSONObject;", "getJson", "()Lorg/json/JSONObject;", "setJson", "(Lorg/json/JSONObject;)V", "startTime", "getStartTime", "setStartTime", "stats", "", "getStats", "()I", "setStats", "(I)V", "reportData", "", "reportDraw", "reportStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkInviteListMonitor {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f5237a = new JSONObject();

    /* renamed from: b, reason: collision with root package name */
    private long f5238b;

    /* renamed from: c, reason: collision with root package name */
    private long f5239c;
    private long d;
    private int e;

    public final void a() {
        this.f5238b = System.currentTimeMillis();
    }

    public final void a(int i) {
        long currentTimeMillis = System.currentTimeMillis();
        this.f5239c = currentTimeMillis;
        long j = this.f5238b;
        if (j == 0) {
            return;
        }
        this.f5237a.put("reqeust_time", currentTimeMillis - j);
        this.e = i;
        if (i == 1) {
            glide.b("ttlive_pk_performance_fetch_invite_list_time", 1, this.f5237a);
            this.f5238b = 0L;
        }
    }

    public final void b() {
        if (this.f5238b == 0 || this.f5239c == 0) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.d = currentTimeMillis;
        this.f5237a.put("draw_time", currentTimeMillis - this.f5239c);
        long j = this.d - this.f5238b;
        if (this.e == 0) {
            glide.a("ttlive_pk_performance_fetch_invite_list_time", 0, j, this.f5237a);
            this.f5238b = 0L;
            this.f5239c = 0L;
        }
    }
}
