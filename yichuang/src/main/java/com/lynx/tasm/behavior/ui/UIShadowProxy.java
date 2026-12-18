package com.lynx.tasm.behavior.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.utils.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class UIShadowProxy extends UIGroup<d> {
    private LynxBaseUI a;
    private List<e> b;
    private b c;
    private Boolean d;
    private i e;
    private Matrix f;

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBoundRectForOverflow() {
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public /* synthetic */ View createView(Context context) {
        return a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public UIShadowProxy(j jVar, LynxBaseUI lynxBaseUI) {
        super((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.f = new Matrix();
        this.mOverflow = 3;
        this.a = lynxBaseUI;
        lynxBaseUI.setParent(this);
        setSign(lynxBaseUI.getSign(), lynxBaseUI.getTagName());
        initialize();
        super.insertChild(this.a, 0);
        super.insertDrawList(null, this.a);
        super.insertView((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        b();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public String getTagName() {
        LynxBaseUI lynxBaseUI = this.a;
        if (lynxBaseUI != null) {
            return lynxBaseUI.getTagName();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public String getIdSelector() {
        LynxBaseUI lynxBaseUI = this.a;
        if (lynxBaseUI != null) {
            return lynxBaseUI.getIdSelector();
        }
        return null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public void insertDrawList(LynxBaseUI lynxBaseUI, LynxBaseUI lynxBaseUI2) {
        ((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).insertDrawList(lynxBaseUI, lynxBaseUI2);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void insertView(LynxUI lynxUI) {
        ((UIGroup) ZeusTransformUtils.preCheckCast(this.a, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).insertView(lynxUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFlatten() {
        return this.a.isFlatten();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public List<LynxBaseUI> getChildren() {
        return this.a.getChildren();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public LynxBaseUI getChildAt(int i) {
        return (LynxBaseUI) ZeusTransformUtils.preCheckCast(this.a.mChildren.get(i), LynxBaseUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public LynxBaseUI a() {
        return this.a;
    }

    public d a(Context context) {
        return new d(this, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void a(com.lynx.tasm.behavior.ui.utils.c cVar) {
        f().a = cVar;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOutlineColor(int i) {
        f().b = Integer.valueOf(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setOutlineWidth(float f) {
        f().c = f;
    }

    private b f() {
        if (this.c == null) {
            this.c = new b();
            if (this.mView != 0) {
                ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.c);
            }
        }
        return this.c;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayout(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        this.a.updateLayout(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateSticky(float[] fArr) {
        this.a.updateSticky(fArr);
        invalidate();
    }

    public void b() {
        this.e = null;
        this.d = Boolean.valueOf(this.a.getTransformRaws() != null);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public Rect getBound() {
        return this.a.getBound();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getWidth() {
        return this.a.getWidth();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getHeight() {
        return this.a.getHeight();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getTop() {
        return this.a.getTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getLeft() {
        return this.a.getLeft();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOriginTop() {
        return this.a.getOriginTop();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public int getOriginLeft() {
        return this.a.getOriginLeft();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setLeft(int i) {
        this.a.setLeft(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setTop(int i) {
        this.a.setTop(i);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBound(Rect rect) {
        this.a.setBound(rect);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void layout() {
        View view = (View) ZeusTransformUtils.preCheckCast(((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view == null) {
            return;
        }
        ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout(0, 0, view.getWidth(), view.getHeight());
        if (ZeusTransformUtils.instanceOf(((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), ViewGroup.class)) {
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (getOverflow() != 0) {
                viewGroup.setClipChildren(false);
            }
            ViewCompat.setClipBounds(this.mView, getBoundRectForOverflow());
        }
        if (ZeusTransformUtils.instanceOf(this.a, LynxUI.class)) {
            ((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).layout();
        }
        h();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateDrawingLayoutInfo(int i, int i2, Rect rect) {
        this.a.updateDrawingLayoutInfo(i, i2, rect);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void measure() {
        this.a.measure();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void insertChild(LynxBaseUI lynxBaseUI, int i) {
        this.a.insertChild(lynxBaseUI, i);
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void removeChild(LynxBaseUI lynxBaseUI) {
        this.a.removeChild(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public JavaOnlyMap getProps() {
        return this.a.getProps();
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup
    public void removeView(LynxBaseUI lynxBaseUI) {
        ((UIGroup) ZeusTransformUtils.preCheckCast(this.a, UIGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).removeView(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        this.a.updateExtraData(obj);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateLayoutInfo(LynxBaseUI lynxBaseUI) {
        this.a.updateLayoutInfo(lynxBaseUI);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setBoxShadow(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        this.b = e.a(readableArray2);
        h();
    }

    public void a(List<e> list) {
        List<e> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        this.b = list2;
        h();
    }

    public float c() {
        if (ZeusTransformUtils.instanceOf(this.a, LynxUI.class)) {
            return ((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView().getAlpha();
        }
        return 1.0f;
    }

    public Matrix d() {
        this.f.reset();
        if (!ZeusTransformUtils.instanceOf(this.a, LynxUI.class)) {
            return this.f;
        }
        View view = ((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getView();
        float pivotX = view.getPivotX() + getLeft();
        float pivotY = view.getPivotY() + getTop();
        this.f.preTranslate(view.getTranslationX(), view.getTranslationY());
        this.f.preScale(view.getScaleX(), view.getScaleY(), pivotX, pivotY);
        this.f.preRotate(view.getRotation(), pivotX, pivotY);
        return this.f;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public float getTranslationZ() {
        if (ZeusTransformUtils.instanceOf(this.a, LynxUI.class)) {
            return ((LynxUI) ZeusTransformUtils.preCheckCast(this.a, LynxUI.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTranslationZ();
        }
        return 0.0f;
    }

    public void e() {
        invalidate();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onPropsUpdated() {
        LynxBaseUI lynxBaseUI = this.a;
        if (lynxBaseUI != null) {
            lynxBaseUI.onPropsUpdated();
        }
        super.onPropsUpdated();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean checkStickyOnParentScroll(int i, int i2) {
        boolean checkStickyOnParentScroll = this.a.checkStickyOnParentScroll(i, i2);
        if (checkStickyOnParentScroll) {
            invalidate();
        }
        return checkStickyOnParentScroll;
    }

    private Rect g() {
        return new Rect(this.a.getLeft(), this.a.getTop(), this.a.getLeft() + this.a.getWidth(), this.a.getTop() + this.a.getHeight());
    }

    private void h() {
        float[] fArr;
        com.lynx.tasm.behavior.ui.utils.b e = this.a.getLynxBackground().e();
        int width = this.a.getWidth();
        int height = this.a.getHeight();
        if (width == 0 || height == 0) {
            ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
            ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
            return;
        }
        a aVar = null;
        if (e != null) {
            if (width > 0 && height > 0) {
                e.a(width, height);
            }
            fArr = e.c();
        } else {
            fArr = null;
        }
        if (width > 0 && height > 0) {
            Rect g = g();
            b bVar = this.c;
            if (bVar != null) {
                bVar.d = g;
            }
            ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.c);
            ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.b, g, fArr);
        }
        if (((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
            LynxBaseUI lynxBaseUI = this.a;
            if (lynxBaseUI != null && lynxBaseUI.getLynxBackground() != null) {
                aVar = this.a.getLynxBackground().h();
            }
            if (aVar == null) {
                aVar = new a((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                this.a.getLynxBackground().a(aVar);
            }
            aVar.a(this.a.getLeft(), this.a.getTop());
        }
        ((d) ZeusTransformUtils.preCheckCast(this.mView, d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invalidate();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        public Integer b;
        public Rect d;
        private Paint e;
        private Path f;
        public float c = 0.0f;
        public com.lynx.tasm.behavior.ui.utils.c a = com.lynx.tasm.behavior.ui.utils.c.NONE;

        public b() {
            this.b = null;
            this.b = -16777216;
        }

        public void a(Canvas canvas) {
            Rect rect;
            com.lynx.tasm.behavior.ui.utils.c cVar = this.a;
            if (cVar == null || cVar.equals(com.lynx.tasm.behavior.ui.utils.c.NONE) || this.a.equals(com.lynx.tasm.behavior.ui.utils.c.HIDDEN) || this.c < 0.001d || (rect = this.d) == null || rect.width() < 1 || this.d.height() < 1) {
                return;
            }
            int save = canvas.save();
            b(canvas);
            canvas.restoreToCount(save);
        }

        private void a(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
            if (this.f == null) {
                this.f = new Path();
            }
            this.f.reset();
            this.f.moveTo(f, f2);
            this.f.lineTo(f3, f4);
            this.f.lineTo(f5, f6);
            this.f.lineTo(f7, f8);
            this.f.lineTo(f, f2);
            canvas.clipPath(this.f);
        }

        private void b(Canvas canvas) {
            Rect rect = this.d;
            int i = rect.left;
            int i2 = rect.top;
            int width = rect.width();
            int height = rect.height();
            float f = this.c;
            int round = f < 1.0f ? 1 : Math.round(f);
            Paint paint = new Paint();
            this.e = paint;
            paint.setAntiAlias(false);
            this.e.setStyle(Paint.Style.STROKE);
            Integer num = this.b;
            int intValue = num != null ? num.intValue() : -16777216;
            float f2 = i;
            float f3 = i2;
            float f4 = i - round;
            float f5 = i2 - round;
            int i3 = i + width;
            float f6 = i3 + round;
            float f7 = i3;
            float f8 = round;
            float f9 = f8 * 0.5f;
            float f10 = f3 - f9;
            canvas.save();
            a(canvas, f2, f3, f4, f5, f6, f5, f7, f3);
            int i4 = round * 2;
            float f11 = width + i4;
            int i5 = intValue;
            this.a.a(canvas, this.e, 1, this.c, i5, f4, f10, f6, f10, f11, f8);
            canvas.restore();
            int i6 = i2 + height;
            float f12 = i6;
            float f13 = i6 + round;
            float f14 = f7 + f9;
            canvas.save();
            a(canvas, f7, f3, f7, f12, f6, f13, f6, f5);
            float f15 = height + i4;
            this.a.a(canvas, this.e, 2, this.c, i5, f14, f5, f14, f13, f15, f8);
            canvas.restore();
            float f16 = f12 + f9;
            canvas.save();
            a(canvas, f2, f12, f7, f12, f6, f13, f4, f13);
            this.a.a(canvas, this.e, 3, this.c, i5, f6, f16, f4, f16, f11, f8);
            canvas.restore();
            float f17 = f2 - f9;
            canvas.save();
            a(canvas, f2, f3, f4, f5, f4, f13, f2, f12);
            this.a.a(canvas, this.e, 0, this.c, i5, f17, f13, f17, f5, f15, f8);
            canvas.restore();
            this.e.setAntiAlias(true);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d extends com.lynx.tasm.behavior.ui.view.a {
        private boolean a;
        private ArrayList<c> b;
        private b c;
        private WeakReference<UIShadowProxy> d;

        @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }

        public d(UIShadowProxy uIShadowProxy, Context context) {
            super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d = new WeakReference<>(uIShadowProxy);
            setWillNotDraw(false);
        }

        public boolean a() {
            return this.a;
        }

        public void a(b bVar) {
            this.c = bVar;
        }

        public void a(List<e> list, Rect rect, float[] fArr) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = null;
            if (list2 == null || list2.isEmpty()) {
                return;
            }
            this.b = new ArrayList<>();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                e eVar = (e) ZeusTransformUtils.preCheckCast(it.next(), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                c cVar = new c();
                cVar.a(eVar, rect, fArr);
                if (cVar.k != null && cVar.k.a()) {
                    this.a = true;
                }
                this.b.add(cVar);
            }
            invalidate();
        }

        public void b() {
            ArrayList<c> arrayList = this.b;
            if (arrayList != null) {
                arrayList.clear();
            }
            invalidate();
        }

        public void c() {
            this.c = null;
        }

        public void a(Canvas canvas) {
            ArrayList<c> arrayList = this.b;
            if ((arrayList == null || arrayList.isEmpty()) && this.c == null) {
                return;
            }
            ArrayList<c> arrayList2 = this.b;
            if (arrayList2 != null) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    c cVar = (c) ZeusTransformUtils.preCheckCast(this.b.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (cVar != null && cVar.k.a()) {
                        cVar.a(canvas);
                    }
                }
            }
            b bVar = this.c;
            if (bVar != null) {
                bVar.a(canvas);
            }
        }

        private void b(Canvas canvas) {
            ArrayList<c> arrayList = this.b;
            if ((arrayList == null || arrayList.isEmpty()) && this.c == null) {
                return;
            }
            UIShadowProxy uIShadowProxy = (UIShadowProxy) ZeusTransformUtils.preCheckCast(this.d.get(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            float c = uIShadowProxy != null ? uIShadowProxy.c() : 1.0f;
            if (c <= 0.001f) {
                return;
            }
            if (c < 1.0f) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (c * 255.0f), 31);
            } else {
                canvas.save();
            }
            if (uIShadowProxy != null) {
                Matrix d = ((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.d.get(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
                if (!d.isIdentity()) {
                    canvas.concat(d);
                }
                if (Build.VERSION.SDK_INT >= 21) {
                    setTranslationZ(((UIShadowProxy) ZeusTransformUtils.preCheckCast(this.d.get(), UIShadowProxy.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTranslationZ());
                }
                if (uIShadowProxy.a.mSticky != null) {
                    canvas.translate(uIShadowProxy.a.mSticky.a, uIShadowProxy.a.mSticky.b);
                }
            }
            ArrayList<c> arrayList2 = this.b;
            if (arrayList2 != null) {
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    c cVar = (c) ZeusTransformUtils.preCheckCast(this.b.get(size), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (cVar != null && !cVar.k.a()) {
                        cVar.a(canvas);
                    }
                }
            }
            canvas.restore();
        }

        private void c(Canvas canvas) {
            b bVar = this.c;
            if (bVar != null) {
                bVar.a(canvas);
            }
        }

        @Override // com.lynx.tasm.behavior.ui.view.a, android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            b(canvas);
            super.dispatchDraw(canvas);
            c(canvas);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c {
        static double[] w = {1.0d, 0.8027415617602307d, 0.6443940149772542d, 0.5172818579717866d, 0.41524364653850576d, 0.3333333333333333d, 0.2075805205867436d, 0.1147980049924181d, 0.0424272859905955d, 0.0d};
        Paint b;
        Paint c;
        Paint d;
        Paint e;
        Paint f;
        final RectF g;
        final RectF h;
        float[] i;
        float[] j;
        e k;
        final Path l = new Path();
        final Path m = new Path();
        final Path n = new Path();
        final Path o = new Path();
        final Path p = new Path();
        final Path q = new Path();
        final Path r = new Path();
        final Path s = new Path();
        final Path t = new Path();
        final Path u = new Path();
        boolean v = false;
        Paint a = new Paint(5);

        public c() {
            Paint paint = new Paint(5);
            this.b = paint;
            paint.setStyle(Paint.Style.FILL);
            this.b.setDither(true);
            this.c = new Paint(this.b);
            this.d = new Paint(this.b);
            this.e = new Paint(this.b);
            this.g = new RectF();
            this.h = new RectF();
            this.f = new Paint(this.b);
            this.i = new float[8];
            this.j = new float[8];
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0034, code lost:
        
            if (r1 < 1.0f) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(android.graphics.RectF r8, float[] r9) {
            /*
                r7 = this;
                float r0 = r8.width()
                r1 = 0
                boolean r0 = com.lynx.tasm.utils.d.a(r0, r1)
                if (r0 != 0) goto La4
                float r0 = r8.height()
                boolean r0 = com.lynx.tasm.utils.d.a(r0, r1)
                if (r0 == 0) goto L17
                goto La4
            L17:
                r0 = 0
                r1 = r9[r0]
                r2 = 2
                r3 = r9[r2]
                float r1 = r1 + r3
                float r3 = r8.width()
                r4 = 1065353216(0x3f800000, float:1.0)
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 <= 0) goto L37
                float r1 = r8.width()
                r3 = r9[r0]
                r2 = r9[r2]
                float r3 = r3 + r2
                float r1 = r1 / r3
                int r2 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r2 >= 0) goto L37
                goto L39
            L37:
                r1 = 1065353216(0x3f800000, float:1.0)
            L39:
                r2 = 4
                r3 = r9[r2]
                r5 = 6
                r6 = r9[r5]
                float r3 = r3 + r6
                float r6 = r8.width()
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 <= 0) goto L57
                float r3 = r8.width()
                r2 = r9[r2]
                r5 = r9[r5]
                float r2 = r2 + r5
                float r3 = r3 / r2
                int r2 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r2 >= 0) goto L57
                r1 = r3
            L57:
                r2 = 1
                r3 = r9[r2]
                r5 = 7
                r6 = r9[r5]
                float r3 = r3 + r6
                float r6 = r8.height()
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 <= 0) goto L75
                float r3 = r8.height()
                r2 = r9[r2]
                r5 = r9[r5]
                float r2 = r2 + r5
                float r3 = r3 / r2
                int r2 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                if (r2 >= 0) goto L75
                r1 = r3
            L75:
                r2 = 3
                r3 = r9[r2]
                r5 = 5
                r6 = r9[r5]
                float r3 = r3 + r6
                float r6 = r8.height()
                int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                if (r3 <= 0) goto L93
                float r8 = r8.height()
                r2 = r9[r2]
                r3 = r9[r5]
                float r2 = r2 + r3
                float r8 = r8 / r2
                int r2 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                if (r2 >= 0) goto L93
                r1 = r8
            L93:
                int r8 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                if (r8 >= 0) goto La4
            L97:
                r8 = 8
                if (r0 >= r8) goto La4
                r8 = r9[r0]
                float r8 = r8 * r1
                r9[r0] = r8
                int r0 = r0 + 1
                goto L97
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.UIShadowProxy.c.a(android.graphics.RectF, float[]):void");
        }

        public void a(e eVar, Rect rect, float[] fArr) {
            this.k = eVar;
            if (fArr != null && fArr.length == 8) {
                System.arraycopy(fArr, 0, this.j, 0, 8);
            } else {
                Arrays.fill(this.j, 0.0f);
            }
            System.arraycopy(this.j, 0, this.i, 0, 8);
            this.g.set(rect);
            this.h.set(rect);
            e eVar2 = this.k;
            if (eVar2 != null) {
                float f = (eVar2.e - (this.k.d / 2.0f)) * (this.k.a() ? 1 : -1);
                if (f > 0.0f) {
                    float min = Math.min(this.g.width(), this.g.height()) / 2.0f;
                    if (f > min) {
                        f = min;
                    }
                }
                this.g.inset(f, f);
                this.g.offset(this.k.b, this.k.c);
                for (int i = 0; i < 8; i++) {
                    float[] fArr2 = this.i;
                    fArr2[i] = Math.max(fArr2[i] - f, 0.0f);
                }
                a(this.g, this.i);
            }
            if (this.k != null) {
                float[] fArr3 = this.i;
                a(this.n, fArr3[0], fArr3[1]);
                a(this.q, fArr3[2], fArr3[3]);
                a(this.o, fArr3[4], fArr3[5]);
                a(this.p, fArr3[6], fArr3[7]);
                b();
                a();
            }
        }

        private void a() {
            Path path = new Path();
            Path path2 = new Path();
            Path path3 = new Path();
            Path path4 = new Path();
            this.l.reset();
            this.m.reset();
            float f = this.k.e;
            float f2 = this.k.d;
            this.l.addRoundRect(this.g, this.i, Path.Direction.CW);
            this.m.addRoundRect(this.h, this.j, Path.Direction.CW);
            if (Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22) {
                if (this.g.left >= this.h.left && this.g.top >= this.g.top && this.g.right <= this.h.right && this.g.bottom <= this.h.bottom) {
                    this.v = true;
                } else {
                    this.v = false;
                }
            } else if (Build.VERSION.SDK_INT >= 19) {
                this.l.op(this.m, this.k.a() ? Path.Op.REVERSE_DIFFERENCE : Path.Op.DIFFERENCE);
            }
            this.a.setColor(this.k.a);
            path.reset();
            path.set(this.m);
            path.offset(-this.g.left, -this.g.top);
            Matrix matrix = new Matrix();
            path2.reset();
            path2.set(this.m);
            matrix.reset();
            matrix.preRotate(-180.0f);
            matrix.preTranslate(-this.g.right, -this.g.bottom);
            path2.transform(matrix);
            path3.reset();
            path3.set(this.m);
            matrix.reset();
            matrix.preRotate(-270.0f);
            matrix.preTranslate(-this.g.left, -this.g.bottom);
            path3.transform(matrix);
            path4.reset();
            path4.set(this.m);
            matrix.reset();
            matrix.preRotate(-90.0f);
            matrix.preTranslate(-this.g.right, -this.g.top);
            path4.transform(matrix);
            if (Build.VERSION.SDK_INT >= 19) {
                Path.Op op = this.k.a() ? Path.Op.INTERSECT : Path.Op.DIFFERENCE;
                if (!this.n.isEmpty()) {
                    this.n.op(path, op);
                }
                if (!this.o.isEmpty()) {
                    this.o.op(path2, op);
                }
                if (!this.p.isEmpty()) {
                    this.p.op(path3, op);
                }
                if (!this.q.isEmpty()) {
                    this.q.op(path4, op);
                }
            }
            this.r.reset();
            this.s.reset();
            this.t.reset();
            this.u.reset();
            float[] fArr = this.i;
            float f3 = this.k.a() ? 0.0f : -this.k.f;
            float f4 = this.k.a() ? this.k.f : 0.0f;
            this.r.addRect(fArr[0], f3, this.g.width() - fArr[2], f4, Path.Direction.CW);
            float f5 = f3;
            this.s.addRect(fArr[4], f5, this.g.width() - fArr[6], f4, Path.Direction.CW);
            this.t.addRect(fArr[7], f5, this.g.height() - fArr[1], f4, Path.Direction.CW);
            this.u.addRect(fArr[3], f5, this.g.height() - fArr[5], f4, Path.Direction.CW);
            if (Build.VERSION.SDK_INT >= 19) {
                Path.Op op2 = this.k.a() ? Path.Op.INTERSECT : Path.Op.DIFFERENCE;
                if (!this.r.isEmpty()) {
                    this.r.op(path, op2);
                }
                if (!this.s.isEmpty()) {
                    this.s.op(path2, op2);
                }
                if (!this.t.isEmpty()) {
                    this.t.op(path3, op2);
                }
                if (this.u.isEmpty()) {
                    return;
                }
                this.u.op(path4, op2);
            }
        }

        private void a(Path path, float f, float f2) {
            path.reset();
            float f3 = this.k.a() ? this.k.f : -this.k.f;
            RectF rectF = new RectF(0.0f, 0.0f, f * 2.0f, f2 * 2.0f);
            RectF rectF2 = new RectF(rectF);
            if (f3 > 0.0f) {
                float min = Math.min(rectF2.width(), rectF2.height()) / 2.0f;
                if (f3 > min) {
                    f3 = min;
                }
            }
            if (f3 <= -0.1f || f3 >= 0.1f) {
                rectF2.inset(f3, f3);
                path.setFillType(Path.FillType.EVEN_ODD);
                path.moveTo(0.0f, f2);
                path.rLineTo(f3, 0.0f);
                path.arcTo(rectF2, 180.0f, 90.0f, false);
                path.arcTo(rectF, 270.0f, -90.0f, false);
                path.close();
            }
        }

        private void b() {
            float f = this.k.f;
            int[] iArr = {Color.alpha(this.k.a), Color.red(this.k.a), Color.green(this.k.a), Color.blue(this.k.a)};
            this.a.setColor(this.k.a);
            int[] iArr2 = new int[w.length];
            int i = 0;
            while (true) {
                double[] dArr = w;
                if (i >= dArr.length) {
                    break;
                }
                iArr2[i] = Color.argb((int) (iArr[0] * dArr[i]), iArr[1], iArr[2], iArr[3]);
                i++;
            }
            Paint paint = this.f;
            if (!this.k.a()) {
                f = -f;
            }
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, iArr2, (float[]) null, Shader.TileMode.CLAMP));
            float[] fArr = this.i;
            a(this.b, iArr, fArr[0], fArr[1]);
            a(this.c, iArr, fArr[2], fArr[3]);
            a(this.e, iArr, fArr[4], fArr[5]);
            a(this.d, iArr, fArr[6], fArr[7]);
        }

        private void a(Paint paint, int[] iArr, float f, float f2) {
            float f3 = this.k.f;
            float f4 = (f + f2) / 2.0f;
            int length = w.length;
            float f5 = 1.0f;
            float f6 = 0.0f;
            char c = 2;
            if (!this.k.a()) {
                float f7 = f3 + f4;
                if (f7 <= 1.0E-6d) {
                    paint.setShader(null);
                    return;
                }
                float f8 = f4 / f7;
                int i = length + 1;
                float[] fArr = new float[i];
                int[] iArr2 = new int[i];
                fArr[0] = 0.0f;
                fArr[1] = f8;
                iArr2[0] = this.k.a;
                iArr2[1] = this.k.a;
                for (int i2 = 2; i2 <= length; i2++) {
                    int i3 = i2 - 1;
                    fArr[i2] = (((1.0f - f8) * i3) / (length - 1)) + f8;
                    iArr2[i2] = Color.argb((int) (iArr[0] * w[i3]), iArr[1], iArr[2], iArr[3]);
                }
                paint.setShader(new RadialGradient(f, f2, f7, iArr2, fArr, Shader.TileMode.CLAMP));
                return;
            }
            if (f4 <= 1.0E-6d) {
                paint.setShader(null);
                return;
            }
            float f9 = f3 / f4;
            int i4 = length + 1;
            float[] fArr2 = new float[i4];
            int[] iArr3 = new int[i4];
            fArr2[length] = 1.0f;
            iArr3[length] = this.k.a;
            int i5 = 1;
            while (i5 < length) {
                int i6 = length - i5;
                fArr2[i6] = Math.max(f5 - ((i5 * f9) / (length - 1)), f6);
                iArr3[i6] = Color.argb((int) (iArr[0] * w[i5]), iArr[1], iArr[c], iArr[3]);
                i5++;
                f5 = 1.0f;
                f6 = 0.0f;
                c = 2;
            }
            fArr2[0] = 0.0f;
            iArr3[0] = Color.argb(0, iArr[1], iArr[2], iArr[3]);
            paint.setShader(new RadialGradient(f, f2, f4, iArr3, fArr2, Shader.TileMode.CLAMP));
        }

        public void a(Canvas canvas) {
            if (this.k == null) {
                return;
            }
            int save = canvas.save();
            if (!this.v) {
                canvas.drawPath(this.l, this.a);
            }
            b(canvas);
            canvas.restoreToCount(save);
        }

        private void b(Canvas canvas) {
            if (this.k == null) {
                return;
            }
            if (this.v) {
                canvas.clipPath(this.m, Region.Op.DIFFERENCE);
            }
            int save = canvas.save();
            canvas.translate(this.g.left, this.g.top);
            canvas.drawPath(this.n, this.b);
            canvas.drawPath(this.r, this.f);
            canvas.restoreToCount(save);
            int save2 = canvas.save();
            canvas.translate(this.g.right, this.g.bottom);
            canvas.rotate(180.0f);
            canvas.drawPath(this.o, this.e);
            canvas.drawPath(this.s, this.f);
            canvas.restoreToCount(save2);
            int save3 = canvas.save();
            canvas.translate(this.g.left, this.g.bottom);
            canvas.rotate(270.0f);
            canvas.drawPath(this.p, this.d);
            canvas.drawPath(this.t, this.f);
            canvas.restoreToCount(save3);
            int save4 = canvas.save();
            canvas.translate(this.g.right, this.g.top);
            canvas.rotate(90.0f);
            canvas.drawPath(this.q, this.c);
            canvas.drawPath(this.u, this.f);
            canvas.restoreToCount(save4);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private d a;
        private float b;
        private float c;

        a(d dVar) {
            this.a = dVar;
        }

        public void a(float f, float f2) {
            this.b = f;
            this.c = f2;
        }

        public void a(Canvas canvas) {
            if (this.a != null) {
                int save = canvas.save();
                canvas.translate(-this.b, -this.c);
                this.a.a(canvas);
                canvas.restoreToCount(save);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean enableLayoutAnimation() {
        return this.a.enableLayoutAnimation();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.animation.b_.c getLayoutAnimator() {
        return this.a.getLayoutAnimator();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public com.lynx.tasm.animation.c_.a getTransitionAnimator() {
        return this.a.getTransitionAnimator();
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updatePropertiesInterval(q qVar) {
        a().updateProperties(qVar);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public boolean isFirstAnimatedReady() {
        return this.a.isFirstAnimatedReady();
    }
}
