package com.lynx.tasm.behavior.ui.a_;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.ui.utils.BackgroundDrawable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: BackgroundLayerManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements Drawable.Callback {
    private List<c> a;
    private List<g> b;
    private List<Integer> c;
    private List<Integer> d;
    private List<i> e;
    private List<j> f;
    private com.lynx.tasm.behavior.j g;
    private BackgroundDrawable h;
    private float i;
    private Bitmap.Config j;
    private boolean k;

    public void a(ReadableArray readableArray, float[] fArr, float[] fArr2, int[] iArr, int[] iArr2, int[] iArr3) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    public d(com.lynx.tasm.behavior.j jVar, BackgroundDrawable backgroundDrawable, float f) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.j = null;
        this.k = false;
        this.g = jVar2;
        this.h = backgroundDrawable;
        this.i = f;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0165, code lost:
    
        if (r13 < r4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0167, code lost:
    
        r12 = r17 * r4;
        r13 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x016b, code lost:
    
        r12 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0177, code lost:
    
        if (r13 > r4) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.graphics.Canvas r25, android.graphics.RectF r26, android.graphics.RectF r27, android.graphics.RectF r28, android.graphics.RectF r29, android.graphics.Path r30) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.a_.d.a(android.graphics.Canvas, android.graphics.RectF, android.graphics.RectF, android.graphics.RectF, android.graphics.RectF, android.graphics.Path):void");
    }

    public boolean a() {
        return !this.a.isEmpty();
    }

    public void a(Bitmap.Config config) {
        this.j = config;
        List<c> list = this.a;
        if (list == null) {
            return;
        }
        Iterator<c> it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar != null) {
                cVar.a(this.j);
            }
        }
    }

    public void a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.clear();
        if (readableArray2 == null) {
            return;
        }
        Rect bounds = this.h.getBounds();
        int size = readableArray2.size();
        int i = 0;
        while (i < size) {
            int i2 = readableArray2.getInt(i);
            if (i2 == 1) {
                i++;
                if (LynxEnv.e().x() == null) {
                    i++;
                } else {
                    c a = LynxEnv.e().x().a(this.g, readableArray2.getString(i));
                    a.setCallback(this);
                    this.a.add(a);
                }
            } else if (i2 == 2) {
                i++;
                this.a.add(new e(readableArray2.getArray(i)));
            } else if (i2 == 3) {
                i++;
                this.a.add(new h(readableArray2.getArray(i)));
            } else if (i2 == 0) {
                i++;
                this.a.add(new f());
            }
            if (!bounds.isEmpty()) {
                List<c> list = this.a;
                ((c) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(bounds.width(), bounds.height());
            }
            i++;
        }
    }

    public void b(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b.clear();
        if (readableArray2 == null || readableArray2.size() % 2 != 0) {
            return;
        }
        for (int i = 0; i < readableArray2.size(); i += 2) {
            this.b.add(new g(readableArray2.getDouble(i), readableArray2.getInt(i + 1)));
        }
    }

    public void c(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c.clear();
        if (readableArray2 == null) {
            return;
        }
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            int i2 = readableArray2.getInt(i);
            if (i2 < 0 || i2 > 2) {
                i2 = 1;
            }
            this.c.add(Integer.valueOf(i2));
        }
    }

    public void d(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e.clear();
        if (readableArray2 == null) {
            return;
        }
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            this.e.add(i.a(readableArray2.getInt(i)));
        }
    }

    public void e(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d.clear();
        if (readableArray2 == null) {
            return;
        }
        int size = readableArray2.size();
        for (int i = 0; i < size; i++) {
            int i2 = readableArray2.getInt(i);
            if (i2 < 0 || i2 > 2) {
                this.d.add(1);
            } else {
                this.d.add(Integer.valueOf(i2));
            }
        }
    }

    public int b() {
        if (this.d.isEmpty()) {
            return 1;
        }
        List<Integer> list = this.d;
        return ((Integer) ZeusTransformUtils.preCheckCast(list.get(list.size() - 1), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public void f(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f.clear();
        if (readableArray2 == null || readableArray2.size() % 2 != 0) {
            return;
        }
        int size = readableArray2.size();
        for (int i = 0; i < size; i += 2) {
            this.f.add(new j(readableArray2.getDouble(i), readableArray2.getInt(i + 1)));
        }
    }

    public void c() {
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).d();
        }
    }

    public void d() {
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e();
        }
    }

    public void a(Rect rect) {
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            ((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(rect.width(), rect.height());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        this.h.invalidateSelf();
    }

    public void a(boolean z) {
        this.k = z;
    }
}
