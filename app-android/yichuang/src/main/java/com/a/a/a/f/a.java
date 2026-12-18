package com.a.a.a.f;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.a.a.a.a_;
import com.a.a.a.a_.e;
import com.a.a.a.a_.f;
import com.a.a.a.a_.g;
import com.a.a.a.a_.h;
import com.a.a.a.a_.i;
import com.a.a.a.b.c;
import com.a.a.a.e.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InternalAbstract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class a extends RelativeLayout implements g {
    protected View w;
    protected c x;
    protected g y;

    public a(View view) {
        this(view, ZeusTransformUtils.instanceOf(view, g.class) ? (g) ZeusTransformUtils.preCheckCast(view, g.class, "com.byted.broadcast.lite") : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, g gVar) {
        super((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, 0);
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        this.w = view;
        this.y = gVar2;
        if (ZeusTransformUtils.instanceOf(this, b.class) && ZeusTransformUtils.instanceOf(this.y, glide.class) && this.y.getSpinnerStyle() == c.e) {
            gVar2.getView().setScaleY(-1.0f);
        } else if (ZeusTransformUtils.instanceOf(this, com.a.a.a.e.c.class) && ZeusTransformUtils.instanceOf(this.y, e.class) && this.y.getSpinnerStyle() == c.e) {
            gVar2.getView().setScaleY(-1.0f);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, g.class) && getView() == ((g) ZeusTransformUtils.preCheckCast(obj, g.class, "com.byted.broadcast.lite")).getView();
    }

    @Override // com.a.a.a.a_.g
    public View getView() {
        View view = this.w;
        return view == null ? this : view;
    }

    public int a(i iVar, boolean z) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return 0;
        }
        return gVar.a(iVar2, z);
    }

    public void setPrimaryColors(int... iArr) {
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.setPrimaryColors(iArr);
    }

    @Override // com.a.a.a.a_.g
    public c getSpinnerStyle() {
        c cVar = this.x;
        if (cVar != null) {
            return cVar;
        }
        g gVar = this.y;
        if (gVar != null && gVar != this) {
            return gVar.getSpinnerStyle();
        }
        View view = this.w;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, a.c.class)) {
                c cVar2 = ((a.c) ZeusTransformUtils.preCheckCast(layoutParams, a.c.class, "com.byted.broadcast.lite")).f467b;
                this.x = cVar2;
                if (cVar2 != null) {
                    return cVar2;
                }
            }
            if (layoutParams != null && (layoutParams.height == 0 || layoutParams.height == -1)) {
                for (c cVar3 : c.f) {
                    if (cVar3.i) {
                        this.x = cVar3;
                        return cVar3;
                    }
                }
            }
        }
        c cVar4 = c.f475a;
        this.x = cVar4;
        return cVar4;
    }

    @Override // com.a.a.a.a_.g
    public void a(h hVar, int i, int i2) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        g gVar = this.y;
        if (gVar != null && gVar != this) {
            gVar.a(hVar2, i, i2);
            return;
        }
        View view = this.w;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, a.c.class)) {
                hVar2.a(this, ((a.c) ZeusTransformUtils.preCheckCast(layoutParams, a.c.class, "com.byted.broadcast.lite")).f466a);
            }
        }
    }

    public boolean a() {
        g gVar = this.y;
        return (gVar == null || gVar == this || !gVar.a()) ? false : true;
    }

    public void a(float f, int i, int i2) {
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.a(f, i, i2);
    }

    public void a(boolean z, float f, int i, int i2, int i3) {
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.a(z, f, i, i2, i3);
    }

    public void b(i iVar, int i, int i2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.b(iVar2, i, i2);
    }

    public void a(i iVar, int i, int i2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.a(iVar2, i, i2);
    }

    public void a(i iVar, com.a.a.a.b.b bVar, com.a.a.a.b.b bVar2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, "com.byted.broadcast.lite");
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this, b.class) && ZeusTransformUtils.instanceOf(this.y, glide.class)) {
            if (bVar.s) {
                bVar = bVar.b();
            }
            if (bVar2.s) {
                bVar2 = bVar2.b();
            }
        } else if (ZeusTransformUtils.instanceOf(this, com.a.a.a.e.c.class) && ZeusTransformUtils.instanceOf(this.y, e.class)) {
            if (bVar.r) {
                bVar = bVar.a();
            }
            if (bVar2.r) {
                bVar2 = bVar2.a();
            }
        }
        g gVar2 = this.y;
        if (gVar2 != null) {
            gVar2.a(iVar2, bVar, bVar2);
        }
    }

    public boolean a(boolean z) {
        return ZeusTransformUtils.instanceOf(this.y, e.class) && ((e) ZeusTransformUtils.preCheckCast(this.y, e.class, "com.byted.broadcast.lite")).a(z);
    }
}
