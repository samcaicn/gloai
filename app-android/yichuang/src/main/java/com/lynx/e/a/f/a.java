package com.lynx.e.a.f;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.e.a.a;
import com.lynx.e.a.a.e;
import com.lynx.e.a.a.f;
import com.lynx.e.a.a.g;
import com.lynx.e.a.a.h;
import com.lynx.e.a.a.i;
import com.lynx.e.a.b.c;
import com.lynx.e.a.e.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: InternalAbstract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a extends RelativeLayout implements g {
    protected View w;
    protected c x;
    protected g y;

    public a(View view) {
        this(view, ZeusTransformUtils.instanceOf(view, g.class) ? (g) ZeusTransformUtils.preCheckCast(view, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, g gVar) {
        super((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null, 0);
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.w = view;
        this.y = gVar2;
        if (ZeusTransformUtils.instanceOf(this, b.class) && ZeusTransformUtils.instanceOf(this.y, f.class) && this.y.getSpinnerStyle() == c.e) {
            gVar2.getView().setScaleY(-1.0f);
        } else if (ZeusTransformUtils.instanceOf(this, com.lynx.e.a.e.c.class) && ZeusTransformUtils.instanceOf(this.y, e.class) && this.y.getSpinnerStyle() == c.e) {
            gVar2.getView().setScaleY(-1.0f);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
    }

    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return true;
        }
        return ZeusTransformUtils.instanceOf(obj, g.class) && getView() == ((g) ZeusTransformUtils.preCheckCast(obj, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
    }

    @Override // com.lynx.e.a.a.g
    public View getView() {
        View view = this.w;
        return view == null ? this : view;
    }

    public int a(i iVar, boolean z) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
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

    @Override // com.lynx.e.a.a.g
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
                c cVar2 = ((a.c) ZeusTransformUtils.preCheckCast(layoutParams, a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b;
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
        c cVar4 = c.a;
        this.x = cVar4;
        return cVar4;
    }

    @Override // com.lynx.e.a.a.g
    public void a(h hVar, int i, int i2) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.y;
        if (gVar != null && gVar != this) {
            gVar.a(hVar2, i, i2);
            return;
        }
        View view = this.w;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (ZeusTransformUtils.instanceOf(layoutParams, a.c.class)) {
                hVar2.a(this, ((a.c) ZeusTransformUtils.preCheckCast(layoutParams, a.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a);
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

    public void a(i iVar, int i, int i2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.a(iVar2, i, i2);
    }

    public void b(i iVar, int i, int i2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        gVar.b(iVar2, i, i2);
    }

    public void a(i iVar, com.lynx.e.a.b.b bVar, com.lynx.e.a.b.b bVar2) {
        i iVar2 = (i) ZeusTransformUtils.wrapperContextForParams(iVar, i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar = this.y;
        if (gVar == null || gVar == this) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(this, b.class) && ZeusTransformUtils.instanceOf(this.y, f.class)) {
            if (bVar.s) {
                bVar = bVar.b();
            }
            if (bVar2.s) {
                bVar2 = bVar2.b();
            }
        } else if (ZeusTransformUtils.instanceOf(this, com.lynx.e.a.e.c.class) && ZeusTransformUtils.instanceOf(this.y, e.class)) {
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
        return ZeusTransformUtils.instanceOf(this.y, e.class) && ((e) ZeusTransformUtils.preCheckCast(this.y, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z);
    }
}
