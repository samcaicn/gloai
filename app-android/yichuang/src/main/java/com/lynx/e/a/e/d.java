package com.lynx.e.a.e;

import android.graphics.PointF;
import android.view.View;
import com.lynx.e.a.a.j;

/* compiled from: ScrollBoundaryDeciderAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements j {
    public PointF a;
    public j b;
    public boolean c = true;

    @Override // com.lynx.e.a.a.j
    public boolean a(View view) {
        j jVar = this.b;
        if (jVar != null) {
            return jVar.a(view);
        }
        return com.lynx.e.a.h.b.a(view, this.a);
    }

    @Override // com.lynx.e.a.a.j
    public boolean b(View view) {
        j jVar = this.b;
        if (jVar != null) {
            return jVar.b(view);
        }
        return com.lynx.e.a.h.b.a(view, this.a, this.c);
    }
}
