package com.lynx.tasm.behavior.ui.list;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: AppearEventCourier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements d {
    private com.lynx.tasm.c a;
    private RecyclerView b;
    private d c;
    private boolean d = false;

    public a(com.lynx.tasm.c cVar, RecyclerView recyclerView) {
        this.a = cVar;
        this.b = recyclerView;
        this.c = new b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
        if (z) {
            this.c = new c(this.a, this.b);
        } else {
            this.c = new b(this.a);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a(h hVar) {
        this.c.a(hVar);
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void b(h hVar) {
        this.c.b(hVar);
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void c(h hVar) {
        this.c.c(hVar);
    }

    @Override // com.lynx.tasm.behavior.ui.list.d
    public void a() {
        this.c.a();
    }
}
