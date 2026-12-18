package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.a;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxLifecycleData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020$H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006'"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "Lcom/bytedance/android/monitor/base/BaseMonitorData;", "()V", "firstScreen", "", "getFirstScreen", "()J", "setFirstScreen", "(J)V", "loadFailed", "getLoadFailed", "setLoadFailed", "loadFinish", "getLoadFinish", "setLoadFinish", "loadStart", "getLoadStart", "setLoadStart", "receiveError", "getReceiveError", "setReceiveError", "runtimeReady", "getRuntimeReady", "setRuntimeReady", "viewAttached", "", "getViewAttached", "()Z", "setViewAttached", "(Z)V", "viewVisible", "getViewVisible", "setViewVisible", "appendLifeCycleInfo", "", "dataJSON", "Lorg/json/JSONObject;", "fillInJsonObject", "jsonObject", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxLifecycleData extends a {
    private long a;
    private long b;
    private long c;
    private long d;
    private long e;
    private long f;
    private boolean g;
    private boolean h;

    public final void a(long j) {
        this.a = j;
    }

    public final void b(long j) {
        this.b = j;
    }

    public final void c(long j) {
        this.e = j;
    }

    public final void d(long j) {
        this.f = j;
    }

    public final void a(boolean z) {
        this.g = z;
    }

    public final void b(boolean z) {
        this.h = z;
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        b(jSONObject);
    }

    private final void b(JSONObject jSONObject) {
        e.a(jSONObject, "load_start", this.a);
        e.a(jSONObject, "load_finish", this.b);
        e.a(jSONObject, "load_failed", this.c);
        e.a(jSONObject, "receive_error", this.d);
        e.a(jSONObject, "first_screen", this.e);
        e.a(jSONObject, "runtime_ready", this.f);
    }
}
