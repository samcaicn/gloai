package com.lynx.tasm.behavior;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableArray;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.utils.LynxUIMethodsExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class PaintingContext {
    private final m a;
    private final com.lynx.tasm.behavior.c_.a_.a b;
    private boolean c = false;

    private native void nativeInvokeCallback(long j, int i, WritableArray writableArray);

    public void onCollectExtraUpdates(int i) {
    }

    static /* synthetic */ void a(PaintingContext paintingContext, long j, int i, WritableArray writableArray) {
        paintingContext.nativeInvokeCallback(j, i, (WritableArray) ZeusTransformUtils.wrapperContextForParams(writableArray, WritableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public PaintingContext(m mVar, com.lynx.tasm.behavior.c_.a_.a aVar) {
        this.a = mVar;
        this.b = aVar;
    }

    public void a() {
        this.c = true;
        this.b.a();
    }

    public void updateLayout(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float[] fArr, float[] fArr2, float f17) {
        this.b.a(i, f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, fArr, fArr2, f17);
    }

    public void updateProps(int i, boolean z, ReadableMap readableMap) {
        this.b.a(i, z, (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void createNode(int i, String str, ReadableMap readableMap, ReadableArray readableArray, boolean z) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        q qVar = readableMap2 != null ? new q(readableMap2) : null;
        this.b.a(i, str, qVar, com.lynx.tasm.b_.a.a(readableArray2), z);
    }

    public void insertNode(int i, int i2, int i3) {
        this.b.a(i, i2, i3);
    }

    public void removeNode(int i, int i2) {
        this.b.a(i, i2);
    }

    public void destroyNode(int i, int i2) {
        this.b.b(i, i2);
    }

    public void updateFlattenStatus(int i, boolean z) {
        this.b.a(i, z);
    }

    public void setKeyframes(ReadableMap readableMap) {
        this.b.a((ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void validate(int i) {
        this.b.a(i);
    }

    public void FinishTasmOperation(long j) {
        this.b.a(j);
    }

    public void FinishLayoutOperation(long j, boolean z, boolean z2, String str) {
        this.b.a(j, z, z2, str);
    }

    public void flush() {
        this.b.c();
    }

    public void updateExtraData(int i, Object obj) {
        this.b.a(i, obj);
    }

    public float[] getBoundingClientOrigin(int i) {
        float[] fArr = {0.0f, 0.0f};
        LynxBaseUI b = this.a.b(i);
        if (b != null) {
            Rect boundingClientRect = b.getBoundingClientRect();
            fArr[0] = boundingClientRect.left;
            fArr[1] = boundingClientRect.top;
        }
        return fArr;
    }

    public float[] getRectToWindow(int i) {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        LynxBaseUI b = this.a.b(i);
        if (b != null) {
            Rect rectToWindow = b.getRectToWindow();
            fArr[0] = rectToWindow.left;
            fArr[1] = rectToWindow.top;
            fArr[2] = rectToWindow.width();
            fArr[3] = rectToWindow.height();
        }
        return fArr;
    }

    public float[] getRectToLynxView(int i) {
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        LynxBaseUI b = this.a.b(i);
        if (b != null) {
            Rect boundingClientRect = b.getBoundingClientRect();
            fArr[0] = boundingClientRect.left;
            fArr[1] = boundingClientRect.top;
            fArr[2] = boundingClientRect.width();
            fArr[3] = boundingClientRect.height();
        }
        return fArr;
    }

    public float[] scrollBy(int i, float f, float f2) {
        return this.a.b(i).scrollBy(f, f2);
    }

    public void invoke(int i, String str, ReadableMap readableMap, long j, int i2) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        LynxBaseUI b = this.a.b(i);
        if (b != null) {
            LynxUIMethodsExecutor.a(b, str, readableMap2, new AnonymousClass1(j, i2));
        }
    }

    /* renamed from: com.lynx.tasm.behavior.PaintingContext$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class AnonymousClass1 implements Callback {
        final /* synthetic */ long a;
        final /* synthetic */ int b;

        AnonymousClass1(long j, int i) {
            this.a = j;
            this.b = i;
        }

        @Override // com.lynx.react.bridge.Callback
        public void invoke(final Object... objArr) {
            Runnable runnable = new Runnable() { // from class: com.lynx.tasm.behavior.PaintingContext.1.1
                @Override // java.lang.Runnable
                public void run() {
                    if (PaintingContext.this.c || ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PaintingContext.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                        return;
                    }
                    ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(PaintingContext.this.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Runnable() { // from class: com.lynx.tasm.behavior.PaintingContext.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PaintingContext.a(PaintingContext.this, AnonymousClass1.this.a, AnonymousClass1.this.b, JavaOnlyArray.a(objArr));
                        }
                    });
                }
            };
            if (Looper.myLooper() == Looper.getMainLooper()) {
                runnable.run();
            } else {
                new Handler(Looper.getMainLooper()).post(runnable);
            }
        }
    }

    private void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, Rect rect, float[] fArr, int i18) {
        this.b.a(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, rect, fArr, i18);
    }

    public void UpdateLayoutPatching(int[] iArr, int[] iArr2, float[] fArr, float[] fArr2) {
        Rect rect;
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = i3 * 19;
            float[] fArr3 = null;
            if (iArr2[i4 + 16] != 0) {
                int i5 = i * 4;
                i++;
                rect = new Rect((int) fArr[i5], (int) fArr[i5 + 1], (int) fArr[i5 + 2], (int) fArr[i5 + 3]);
            } else {
                rect = null;
            }
            if (iArr2[i4 + 17] != 0) {
                int i6 = i2 * 4;
                fArr3 = new float[]{fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3]};
                i2++;
            }
            a(iArr[i3], iArr2[i4 + 0], iArr2[i4 + 1], iArr2[i4 + 2], iArr2[i4 + 3], iArr2[i4 + 4], iArr2[i4 + 5], iArr2[i4 + 6], iArr2[i4 + 7], iArr2[i4 + 8], iArr2[i4 + 9], iArr2[i4 + 10], iArr2[i4 + 11], iArr2[i4 + 12], iArr2[i4 + 13], iArr2[i4 + 14], iArr2[i4 + 15], rect, fArr3, iArr2[i4 + 18]);
        }
    }

    public void b() {
        this.b.d();
    }

    public void onAnimatedNodeReady(int i) {
        this.b.b(i);
    }

    public int GetCurrentIndex(int i) {
        LynxBaseUI b = this.a.b(i);
        if (ZeusTransformUtils.instanceOf(b, com.lynx.tasm.behavior.ui.c.class)) {
            return ((com.lynx.tasm.behavior.ui.c) ZeusTransformUtils.preCheckCast(b, com.lynx.tasm.behavior.ui.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        return 0;
    }

    public void setTiming(String str, long j, String str2) {
        this.b.a(str, j, str2);
    }

    public void setAsyncTiming(String str, String str2) {
        this.b.a(str, str2);
    }

    public void a(String str, long j, String str2) {
        this.a.a(str, j, str2);
    }
}
