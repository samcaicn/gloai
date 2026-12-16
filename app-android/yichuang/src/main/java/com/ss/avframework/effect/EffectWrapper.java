package com.ss.avframework.effect;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.b;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectWrapper extends NativeObject implements b {
    private static WeakReference<a> c = new WeakReference<>(null);
    public Long a = new Long(0);
    private AudioDeviceModule.AudioRenderSink b;

    /* renamed from: d, reason: collision with root package name */
    private boolean f495d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f496e;

    /* renamed from: f, reason: collision with root package name */
    private b.c f497f;

    /* renamed from: g, reason: collision with root package name */
    private b.InterfaceC0024b f498g;
    private b.a i;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
    }

    private static String c(String str) {
        return str == null ? "" : str;
    }

    private static native String nativeAlgorithmResultGameSizeCheck(long j);

    private native int nativeAudioStrangeVoiceProcess(Buffer buffer, int i, int i2, int i3, long j);

    private static native int nativeBuildBufferFromString(int i, String str, ByteBuffer byteBuffer);

    private native int nativeComposerAppendNodes(String[] strArr, int i);

    private native int nativeComposerAppendNodesWithTags(String[] strArr, int i, String[] strArr2);

    private native int nativeComposerCheckNodeExclusion(String str, String str2, int[] iArr);

    private native int nativeComposerExclusionCompare(String str, String str2, String str3, int[] iArr);

    private native int nativeComposerReloadNodes(String[] strArr, int i);

    private native int nativeComposerReloadNodesWithTags(String[] strArr, int i, String[] strArr2);

    private native int nativeComposerRemoveNodes(String[] strArr, int i);

    private native int nativeComposerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3);

    private native int nativeComposerSetMode(int i, int i2);

    private native int nativeComposerSetNodes(String[] strArr, int i);

    private native int nativeComposerSetNodesWithTags(String[] strArr, int i, String[] strArr2);

    private native int nativeComposerUpdateNode(String str, String str2, float f2);

    private static native int nativeConfigABBooleanValue(String str, boolean z);

    private static native int nativeConfigABFloatValue(String str, float f2);

    private static native int nativeConfigABIntValue(String str, int i);

    private static native int nativeConfigABStringValue(String str, String str2);

    private native int nativeConfigEffect(int i, int i2, String str, String str2, boolean z, boolean z2, String str3);

    private native AlgorithmResult nativeCreateAlgorithmResult();

    private native void nativeCreateEffectWrapper(AudioDeviceModule audioDeviceModule, AudioDeviceModule.AudioRenderSink audioRenderSink, boolean z);

    private native int nativeDetectFaceFromBitMap(Bitmap bitmap);

    private native long nativeEffectNativeHandler();

    private native void nativeEnableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6);

    private native int nativeEnableFindContour(boolean z, String str);

    private native long nativeGetAlgorithmRequirment();

    private native long nativeGetAlgorithmRequirmentParams();

    private native long nativeGetAlgorithmResult(AlgorithmResult algorithmResult, long j);

    private native boolean nativeGetAudioRecognizeStatus();

    private native ByteBuffer nativeGetContourInfo(AlgorithmResult algorithmResult);

    private native EffectImageInfo nativeGetEffectCapturedImageWithKey(String str);

    private static native String nativeGetEffectVersion();

    private native boolean nativeGetExpressionDetectResult(TEBundle[] tEBundleArr, int i);

    private native float nativeGetFilterIntensity(String str);

    private native int nativeGetMattingResult(ByteBuffer byteBuffer);

    private native String nativeName();

    private static native AlgorithmResult nativeParseParcelBuffer(AlgorithmResult algorithmResult, long j, ByteBuffer byteBuffer, int i, int i2);

    private static native String nativeParseStringFromByteBuffer(int i, ByteBuffer byteBuffer);

    private native int nativePauseEffect();

    private static native int nativePeekParcelSize();

    @Deprecated
    private native int nativeProcess(int i, int i2, int i3, int i4, long j, Long l, RoiInfo roiInfo, boolean z, int i5, long j2);

    private native void nativeProcessDoubleClickEvent(float f2, float f3);

    private native void nativeProcessLongPressEvent(float f2, float f3);

    private native void nativeProcessPanEvent(float f2, float f3, float f4, float f5, float f6);

    private native void nativeProcessRotationEvent(float f2, float f3);

    private native void nativeProcessScaleEvent(float f2, float f3);

    private native void nativeProcessTouchDownEvent(float f2, float f3, int i);

    private native void nativeProcessTouchEvent(float f2, float f3);

    private native void nativeProcessTouchEventWithTouchType(long j, float f2, float f3, float f4, float f5, int i, int i2);

    private native void nativeProcessTouchUpEvent(float f2, float f3, int i);

    private static native int nativeReadParcel(long j, ByteBuffer byteBuffer);

    private native int nativeRefreshAlgorithmRequirment(long j, long j2);

    private native void nativeReleaseContetDetector();

    private native int nativeRenderCacheBitmap(String str, Bitmap bitmap);

    private native int nativeRenderCacheString(String str, String str2);

    private native int nativeRenderCacheTexture(String str, String str2);

    private native int nativeResumeEffect();

    private native int nativeSendEffectMsg(int i, int i2, int i3, String str);

    private native int nativeSetABLicense(String str);

    private native void nativeSetAlgorithmAB(boolean z);

    private native int nativeSetAlgorithmRequirment(long j);

    private native int nativeSetAssetManager(AssetManager assetManager);

    private native int nativeSetAudioRecognizeDict(String str);

    private native int nativeSetBeautify(String str, float f2, float f3);

    private native int nativeSetBeautifyWithSharp(String str, float f2, float f3, float f4);

    private native void nativeSetContourInfoInteractId(String str);

    private native int nativeSetCustomEffectOrientation(String str, int i);

    private native void nativeSetDoubleViewRect(double d2, double d3, double d4, double d5);

    private native int nativeSetEffect(String str);

    private native int nativeSetFaceAttribute(boolean z);

    private native int nativeSetFilter(String str, float f2, boolean z);

    private native int nativeSetMusicNodeFilePath(String str);

    private native int nativeSetReshape(String str, float f2, float f3);

    private native int nativeSetResourceFinder(Object obj);

    private native int nativeSetSendContourInfoType(int i);

    private native int nativeSetTwoFilters(String str, String str2, float f2, float f3, float f4, boolean z);

    private native int nativeStartAudioRecognize(ByteBuffer byteBuffer, int i, int i2, int i3);

    private native int nativeUpdateAudioConfig(String str);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class AlgorithmResult extends NativeObject implements VideoFrame.a {
        @Override // com.ss.avframework.buffer.VideoFrame.a
        public void a(Object obj) {
            a();
        }
    }

    public EffectWrapper() {
        if (f()) {
            throw new AndroidRuntimeException("unsupport");
        }
        this.f495d = false;
    }

    public EffectWrapper(AudioDeviceModule audioDeviceModule, boolean z) {
        if (f()) {
            if (audioDeviceModule != null) {
                AudioDeviceModule.AudioRenderSink h = audioDeviceModule.h();
                this.b = h;
                h.b(0L);
            }
            nativeCreateEffectWrapper(audioDeviceModule, this.b, z);
        }
        this.f495d = false;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        c = new WeakReference<>(null);
        b.a aVar = this.i;
        if (aVar != null) {
            c.b(aVar);
            this.i = null;
        }
        this.f497f = null;
        this.f498g = null;
        if (!this.f495d) {
            super.a();
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink = this.b;
        if (audioRenderSink != null) {
            audioRenderSink.b(0L);
            this.b.a((AudioTrack) null);
            this.b.a();
            this.b = null;
        }
    }

    private boolean f() {
        try {
            String d2 = d();
            boolean z = !TextUtils.isEmpty(d2);
            this.f496e = z;
            if (z) {
                AVLog.h("EffectWrapper", "Effect Version:" + d2);
            }
        } catch (Throwable unused) {
            this.f496e = false;
        }
        return this.f496e;
    }

    @Override // com.ss.avframework.effect.b
    public boolean b() {
        return this.f496e;
    }

    @Override // com.ss.avframework.effect.b
    public int a(AssetManager assetManager) {
        return nativeSetAssetManager(assetManager);
    }

    @Override // com.ss.avframework.effect.b
    public int a(Object obj) {
        return nativeSetResourceFinder(obj);
    }

    @Override // com.ss.avframework.effect.b
    public void a(int i, int i2, String str, String str2, boolean z, boolean z2, String str3) {
        if (this.f496e) {
            nativeConfigEffect(i, i2, c(str), c(str2), z, z2, c(str3));
        }
    }

    @Override // com.ss.avframework.effect.b
    public void a(boolean z) {
        if (this.f496e) {
            nativeSetAlgorithmAB(z);
        }
    }

    @Override // com.ss.avframework.effect.b
    public void a(b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (this.f496e) {
            b.a aVar3 = this.i;
            if (aVar3 != null) {
                c.b(aVar3);
                this.i = null;
            }
            if (aVar2 != null) {
                this.i = aVar2;
                c.a(aVar2);
            }
        }
    }

    @Override // com.ss.avframework.effect.b
    public int a(boolean z, String str) {
        if (this.f496e) {
            return nativeEnableFindContour(z, str);
        }
        return 0;
    }

    @Override // com.ss.avframework.effect.b
    public void a(String str) {
        if (this.f496e) {
            nativeSetContourInfoInteractId(str);
        }
    }

    @Override // com.ss.avframework.effect.b
    public void a(b.c cVar) {
        b.c cVar2 = (b.c) ZeusTransformUtils.wrapperContextForParams(cVar, b.c.class, "com.byted.broadcast.lite");
        if (this.f496e) {
            this.f497f = cVar2;
        }
    }

    public static void a(a aVar) {
        c = new WeakReference<>((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    @Override // com.ss.avframework.effect.b
    public String c() {
        return !this.f496e ? "Dummy Effect" : nativeName();
    }

    @Override // com.ss.avframework.effect.b
    public String d() {
        return nativeGetEffectVersion();
    }

    @Override // com.ss.avframework.engine.NativeObject
    public void a_(long j) {
        super.a_(j);
    }

    public int b(String str) {
        return nativeUpdateAudioConfig(str);
    }

    @Override // com.ss.avframework.effect.b
    public AudioDeviceModule.AudioRenderSink e() {
        return this.b;
    }
}
