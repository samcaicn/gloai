package com.bytedance.android.monitor.lynx.data.entity;

import com.bytedance.android.monitor.b_.b;
import com.bytedance.android.monitor.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LynxPerfData.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020+H\u0002J\u0010\u0010?\u001a\u00020=2\u0006\u0010>\u001a\u00020+H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010\bR\u001c\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001a\u00100\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001a\u00103\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001a\u00106\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0006\"\u0004\b8\u0010\bR\u001a\u00109\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0006\"\u0004\b;\u0010\b¨\u0006@"}, d2 = {"Lcom/bytedance/android/monitor/lynx/data/entity/LynxPerfData;", "Lcom/bytedance/android/monitor/base/BaseNativeInfo;", "()V", "diffRootCreate", "", "getDiffRootCreate", "()D", "setDiffRootCreate", "(D)V", "diffSameRoot", "getDiffSameRoot", "setDiffSameRoot", "fmp", "getFmp", "setFmp", "fp", "getFp", "setFp", "layout", "getLayout", "setLayout", "lifecycleData", "Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "getLifecycleData", "()Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;", "setLifecycleData", "(Lcom/bytedance/android/monitor/lynx/data/entity/LynxLifecycleData;)V", "lynxState", "", "getLynxState", "()I", "setLynxState", "(I)V", "perfReportTime", "", "getPerfReportTime", "()J", "setPerfReportTime", "(J)V", "renderPage", "getRenderPage", "setRenderPage", "sourceJsonObj", "Lorg/json/JSONObject;", "getSourceJsonObj", "()Lorg/json/JSONObject;", "setSourceJsonObj", "(Lorg/json/JSONObject;)V", "tasmBinaryDecode", "getTasmBinaryDecode", "setTasmBinaryDecode", "tasmFinishLoadTemplate", "getTasmFinishLoadTemplate", "setTasmFinishLoadTemplate", "tasmRndDecodeFinishLoadTemplate", "getTasmRndDecodeFinishLoadTemplate", "setTasmRndDecodeFinishLoadTemplate", "tti", "getTti", "setTti", "appendNativeInfoParams", "", "jsonObj", "fillInJsonObject", "lynx_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitor.lynx.c.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LynxPerfData extends b {
    private double b;
    private double c;
    private double d;
    private double e;
    private double f;
    private double g;
    private double h;
    private double i;
    private double j;
    private double k;
    private LynxLifecycleData l;
    private JSONObject m;
    private int n;
    private long o;

    public LynxPerfData() {
        super("performance");
        this.o = System.currentTimeMillis();
    }

    public final void a(double d) {
        this.b = d;
    }

    public final void b(double d) {
        this.c = d;
    }

    /* renamed from: b, reason: from getter */
    public final double getD() {
        return this.d;
    }

    public final void c(double d) {
        this.d = d;
    }

    public final void d(double d) {
        this.e = d;
    }

    public final void e(double d) {
        this.f = d;
    }

    public final void f(double d) {
        this.g = d;
    }

    public final void g(double d) {
        this.h = d;
    }

    public final void h(double d) {
        this.i = d;
    }

    public final void i(double d) {
        this.j = d;
    }

    public final void j(double d) {
        this.k = d;
    }

    public final void a(LynxLifecycleData lynxLifecycleData) {
        this.l = lynxLifecycleData;
    }

    public final void b(JSONObject jSONObject) {
        this.m = jSONObject;
    }

    /* renamed from: c, reason: from getter */
    public final JSONObject getM() {
        return this.m;
    }

    public final void a(int i) {
        this.n = i;
    }

    @Override // com.bytedance.android.monitor.b_.a
    public void a(JSONObject jSONObject) {
        l.d(jSONObject, "jsonObj");
        c(jSONObject);
        LynxLifecycleData lynxLifecycleData = this.l;
        if (lynxLifecycleData != null) {
            lynxLifecycleData.a(jSONObject);
        }
    }

    private final void c(JSONObject jSONObject) {
        e.a(jSONObject, this.m);
        e.a(jSONObject, "fp", Double.valueOf(this.b));
        e.a(jSONObject, "fmp", Double.valueOf(this.c));
        e.a(jSONObject, "tti", Double.valueOf(this.d));
        e.a(jSONObject, "Layout", Double.valueOf(this.e));
        e.a(jSONObject, "render_page", Double.valueOf(this.k));
        e.a(jSONObject, "Diff_root_create", Double.valueOf(this.f));
        e.a(jSONObject, "Diff_same_root", Double.valueOf(this.g));
        e.a(jSONObject, "tasm_binary_decode", Double.valueOf(this.i));
        e.a(jSONObject, "tasm_end_decode_finish_load_template", Double.valueOf(this.h));
        e.a(jSONObject, "tasm_finish_load_template", Double.valueOf(this.j));
        e.a(jSONObject, "state", this.n);
        e.a(jSONObject, "report_ts", this.o);
    }
}
