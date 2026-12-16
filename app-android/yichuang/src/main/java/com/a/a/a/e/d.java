package com.a.a.a.e;

import android.graphics.PointF;
import android.view.View;
import com.a.a.a.a.j;

/* compiled from: ScrollBoundaryDeciderAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d implements j {

    /* renamed from: a, reason: collision with root package name */
    public PointF f490a;

    /* renamed from: b, reason: collision with root package name */
    public j f491b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f492c = true;

    @Override // com.a.a.a.a.j
    public boolean a(View view) {
        j jVar = this.f491b;
        if (jVar != null) {
            return jVar.a(view);
        }
        return com.a.a.a.h.b.a(view, this.f490a);
    }

    @Override // com.a.a.a.a.j
    public boolean b(View view) {
        j jVar = this.f491b;
        if (jVar != null) {
            return jVar.b(view);
        }
        return com.a.a.a.h.b.a(view, this.f490a, this.f492c);
    }
}
