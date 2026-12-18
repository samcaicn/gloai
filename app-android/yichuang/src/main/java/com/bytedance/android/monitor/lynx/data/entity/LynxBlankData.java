package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxBlankData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\b¨\u0006+"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxBlankData;", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "()V", "alpha", "", "getAlpha", "()I", "setAlpha", "(I)V", "calculateTime", "", "getCalculateTime", "()J", "setCalculateTime", "(J)V", "collectTime", "getCollectTime", "setCollectTime", "costTime", "getCostTime", "setCostTime", "detectType", "getDetectType", "setDetectType", "effectivePercentage", "", "getEffectivePercentage", "()F", "setEffectivePercentage", "(F)V", "elementCount", "getElementCount", "setElementCount", "height", "getHeight", "setHeight", "width", "getWidth", "setWidth", "fillInJsonObject", "", "jsonObject", "Lorg/json/JSONObject;", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxBlankData extends b {
    private float b;
    private int c;
    private int d;
    private long e;
    private long f;
    private long g;
    private int h;
    private int i;
    private int j;

    public LynxBlankData() {
        super("blank");
    }

    public final void a(float f) {
        this.b = f;
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void b(int i) {
        this.d = i;
    }

    public final void a(long j) {
        this.e = j;
    }

    public final void b(long j) {
        this.f = j;
    }

    public final void c(long j) {
        this.g = j;
    }

    public final void c(int i) {
        this.i = i;
    }

    public final void d(int i) {
        this.j = i;
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObject");
        e.a(jSONObject, "effective_percentage", Float.valueOf(this.b));
        e.a(jSONObject, "view_height", this.c);
        e.a(jSONObject, "view_width", this.d);
        e.a(jSONObject, "view_alpha", this.i);
        e.a(jSONObject, "element_count", this.j);
        e.a(jSONObject, "collect_time", this.f);
        e.a(jSONObject, "calculate_time", this.g);
        e.a(jSONObject, "cost_time", this.e);
        e.a(jSONObject, "detect_type", this.h);
    }
}
