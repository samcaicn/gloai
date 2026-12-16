package com.lynx.tasm.behavior.ui.utils;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import androidx.core.view.ViewCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.utils.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: BackgroundManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends f {
    private WeakReference<LynxUI> c;
    private i d;
    private PointF e;
    private float f;
    private boolean g;

    public a(LynxUI lynxUI, com.lynx.tasm.behavior.j jVar) {
        super((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.e = null;
        this.g = true;
        this.c = new WeakReference<>(lynxUI);
    }

    @Override // com.lynx.tasm.behavior.ui.utils.f
    public BackgroundDrawable a() {
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUI == null) {
            return null;
        }
        BackgroundDrawable a = super.a();
        Drawable background = lynxUI.getView().getBackground();
        k.a(lynxUI.getView(), null);
        if (background == null) {
            k.a(lynxUI.getView(), a);
        } else {
            k.a(lynxUI.getView(), new LayerDrawable(new Drawable[]{a, background}));
        }
        return a;
    }

    private void i() {
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUI == null) {
            return;
        }
        lynxUI.getView().setTranslationX(0.0f);
        lynxUI.getView().setTranslationY(0.0f);
        lynxUI.getView().setRotation(0.0f);
        lynxUI.getView().setRotationX(0.0f);
        lynxUI.getView().setRotationY(0.0f);
        lynxUI.getView().setScaleX(1.0f);
        lynxUI.getView().setScaleY(1.0f);
        this.d = null;
        j();
    }

    public void a(PointF pointF) {
        this.e = pointF;
        j();
    }

    public void a(h hVar) {
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUI == null || hVar == null) {
            return;
        }
        i a = i.a(hVar, lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        lynxUI.getView().setPivotX(a.j());
        lynxUI.getView().setPivotY(a.k());
        lynxUI.getView().invalidate();
    }

    public void a(List<j> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUI == null) {
            return;
        }
        i();
        if (list2 == null) {
            return;
        }
        this.d = i.a(list2, this.a.p().getFontSize(), this.b, this.a.p().getLatestWidth(), this.a.p().getLatestHeight(), lynxUI.getLatestWidth(), lynxUI.getLatestHeight());
        if (this.g) {
            g.a aVar = new g.a();
            aVar.a();
            double[] dArr = new double[16];
            this.d.a(dArr);
            com.lynx.tasm.utils.g.a(dArr, aVar);
            this.d = new i(aVar);
        }
        j();
        if (Build.VERSION.SDK_INT >= 21) {
            lynxUI.getView().setOutlineProvider(null);
            ViewCompat.setTranslationZ(lynxUI.getView(), this.d.d());
        }
        lynxUI.getView().setRotation(this.d.e());
        lynxUI.getView().setRotationX(this.d.f());
        lynxUI.getView().setRotationY(this.d.g());
        lynxUI.getView().setScaleX(this.d.h());
        lynxUI.getView().setScaleY(this.d.i());
        lynxUI.getView().invalidate();
    }

    private void j() {
        float f;
        LynxUI lynxUI = (LynxUI) ZeusTransformUtils.preCheckCast(this.c.get(), LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (lynxUI == null) {
            return;
        }
        PointF pointF = this.e;
        float f2 = 0.0f;
        if (pointF != null) {
            f2 = pointF.x + 0.0f;
            f = 0.0f + this.e.y;
        } else {
            f = 0.0f;
        }
        i iVar = this.d;
        if (iVar != null) {
            f2 += iVar.b();
            f += this.d.c();
        }
        lynxUI.getView().setTranslationX(f2);
        lynxUI.getView().setTranslationY(f);
    }

    public float b() {
        return this.f;
    }

    public void a(boolean z) {
        this.g = z;
    }
}
