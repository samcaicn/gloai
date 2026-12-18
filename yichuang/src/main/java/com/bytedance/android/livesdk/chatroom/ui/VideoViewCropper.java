package com.bytedance.android.livesdk.chatroom.ui;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.model.CropSeiData;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoViewCropper;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: VideoViewCropper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0002'(B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\nH\u0016J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u0005H\u0002J\u0010\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\nH\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\fH\u0016J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020#H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VideoViewCropper;", "Lcom/bytedance/android/livesdkapi/view/IVideoViewCropper;", "cropCallback", "Lcom/bytedance/android/livesdkapi/view/IVideoViewCropper$CropCallback;", "isPortrait", "", "renderView", "Lcom/bytedance/android/livesdkapi/view/IRenderView;", "(Lcom/bytedance/android/livesdkapi/view/IVideoViewCropper$CropCallback;ZLcom/bytedance/android/livesdkapi/view/IRenderView;)V", "_currentCropSeiData", "Lcom/bytedance/android/livesdkapi/model/CropSeiData;", "_currentSeiStr", "", "alignWalkClock", "cachedQueue", "Lcom/bytedance/android/livesdk/chatroom/ui/VideoViewCropper$CachedQueue;", "enable", "getEnable", "()Z", "isCropping", "cropTextureViewBySEI", "", "cropSeiData", "textureRenderView", "Lcom/bytedance/android/livesdkapi/view/TextureRenderView;", "currentCropSeiData", "exitVideoViewCrop", "callResize", "resetValue", "handleCropData", "liveCropSeiData", "isInteract", "onOrientationChanged", "onSeiUpdate", "wallClockTime", "", "seiStr", "onSurfaceTextureUpdated", "timestamp", "CachedQueue", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.ui.at, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoViewCropper implements IVideoViewCropper {
    public static final b a = new b(null);
    private final boolean b;
    private a<CropSeiData> c;
    private boolean d;
    private CropSeiData e;
    private String f;
    private final IVideoViewCropper.CropCallback g;
    private boolean h;
    private final IRenderView i;

    public void onSurfaceTextureUpdated(long timestamp) {
    }

    public VideoViewCropper(IVideoViewCropper.CropCallback cropCallback, boolean z, IRenderView iRenderView) {
        IVideoViewCropper.CropCallback cropCallback2 = (IVideoViewCropper.CropCallback) ZeusTransformUtils.wrapperContextForParams(cropCallback, IVideoViewCropper.CropCallback.class, "com.byted.broadcast.lite");
        IRenderView iRenderView2 = (IRenderView) ZeusTransformUtils.wrapperContextForParams(iRenderView, IRenderView.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cropCallback2, "cropCallback");
        kotlin.jvm.internal.l.d(iRenderView2, "renderView");
        this.g = cropCallback2;
        this.h = z;
        this.i = iRenderView2;
        if (this.b && ZeusTransformUtils.instanceOf(iRenderView2, TextureRenderView.class)) {
            this.c = new a<>(5);
        }
    }

    /* compiled from: VideoViewCropper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VideoViewCropper$Companion;", "", "()V", "CACHE_SIZE", "", "DEBUG", "", "TAG", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.at$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    private final boolean a() {
        return ZeusTransformUtils.instanceOf(this.i, TextureRenderView.class) && this.h;
    }

    /* renamed from: currentCropSeiData, reason: from getter */
    public CropSeiData getE() {
        return this.e;
    }

    public boolean isInteract() {
        try {
            JSONObject jSONObject = new JSONObject(this.f);
            if (jSONObject.has("info") && jSONObject.has("source") && TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("zego", CharSequence.class, "com.byted.broadcast.lite"))) {
                Object obj = jSONObject.get("info");
                if (obj == null) {
                    throw new kotlin.u("null cannot be cast to non-null type org.json.JSONObject");
                }
                jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
            }
            if (!jSONObject.has("app_data")) {
                return false;
            }
            String string = jSONObject.getString("app_data");
            kotlin.jvm.internal.l.b(string, "seiObject.getString(\"app_data\")");
            int optInt = new JSONObject(new kotlin.e.k("\\\\").a((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), "")).optInt("ver");
            return optInt == 2 || optInt == 6;
        } catch (Exception unused) {
            return false;
        }
    }

    public void onSeiUpdate(long wallClockTime, String seiStr) {
        kotlin.jvm.internal.l.d(seiStr, "seiStr");
        if (a()) {
            Logger.d("VideoViewCropper", "onVideoFrameMetaData-receive:" + seiStr + ",thread=" + Thread.currentThread());
            try {
                this.f = seiStr;
                JSONObject jSONObject = new JSONObject(seiStr);
                if (!jSONObject.has("live_crop")) {
                    a(this, true, false, 2, null);
                    return;
                }
                CropSeiData parseCropSei = CropSeiData.parseCropSei(jSONObject.optJSONObject("live_crop"));
                if (parseCropSei == null) {
                    a(this, true, false, 2, null);
                    return;
                }
                if (!this.g.supportCrop()) {
                    a(true, false);
                    this.e = parseCropSei;
                    return;
                }
                IRenderView iRenderView = this.i;
                if (ZeusTransformUtils.instanceOf(iRenderView, SurfaceRenderView.class)) {
                    com.bytedance.android.live.core.b_.a.e("VideoViewCropper", "onVideoFrameMetaData, render view is surfaceRenderView");
                    return;
                }
                if (ZeusTransformUtils.instanceOf(iRenderView, TextureRenderView.class)) {
                    if (this.b) {
                        a<CropSeiData> aVar = this.c;
                        if (aVar != null) {
                            aVar.a(wallClockTime, parseCropSei);
                        }
                        Logger.d("VideoViewCropper", "align-walk-clock, onVideoFrameMetaData ,walk-clock=" + wallClockTime + ", seidata=" + parseCropSei);
                        return;
                    }
                    a(parseCropSei);
                    return;
                }
                com.bytedance.android.live.core.b_.a.e("VideoViewCropper", "onVideoFrameMetaData, illegal renderView:" + this.i);
            } catch (JSONException unused) {
                a(this, true, false, 2, null);
            }
        }
    }

    public void onOrientationChanged(boolean isPortrait) {
        this.h = isPortrait;
        a(this, false, false, 2, null);
    }

    private final void a(CropSeiData cropSeiData) {
        if (!kotlin.jvm.internal.l.a(cropSeiData, this.e)) {
            this.e = cropSeiData;
            if (!cropSeiData.isLegalCropSei()) {
                a(true, false);
                Logger.d("VideoViewCropper", "handleCropData, newCropSei is not crop :" + cropSeiData);
                return;
            }
            if (ZeusTransformUtils.instanceOf(this.i, TextureRenderView.class)) {
                IRenderView iRenderView = this.i;
                if (iRenderView == null) {
                    throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.TextureRenderView");
                }
                a(cropSeiData, (TextureRenderView) ZeusTransformUtils.preCheckCast(iRenderView, TextureRenderView.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(this.i, SurfaceRenderView.class)) {
                return;
            }
            this.g.resizeViewByCropper(true, cropSeiData.cropW, cropSeiData.cropH);
        }
    }

    private final void a(CropSeiData cropSeiData, TextureRenderView textureRenderView) {
        float f;
        float f2;
        Logger.d("VideoViewCropper", "cropBySEI :" + cropSeiData);
        Resources system = Resources.getSystem();
        kotlin.jvm.internal.l.b(system, "Resources.getSystem()");
        int i = system.getDisplayMetrics().heightPixels;
        Resources system2 = Resources.getSystem();
        kotlin.jvm.internal.l.b(system2, "Resources.getSystem()");
        int i2 = system2.getDisplayMetrics().widthPixels;
        if (i > i2) {
            f2 = i2;
            f = (cropSeiData.cropH * f2) / cropSeiData.cropW;
        } else {
            f = i;
            f2 = (cropSeiData.cropW * f) / cropSeiData.cropH;
        }
        Matrix matrix = new Matrix();
        float f3 = (cropSeiData.cropX / cropSeiData.cropW) * f2;
        matrix.preScale(cropSeiData.strideW / cropSeiData.cropW, cropSeiData.strideH / cropSeiData.cropH);
        matrix.postTranslate(-f3, -(f * (cropSeiData.cropY / cropSeiData.cropH)));
        Logger.d("VideoViewCropper", ",cropBySEI setTransform:" + matrix.toString() + "translateX=" + f3 + ",showWidth=" + f2 + "");
        this.d = true;
        textureRenderView.setTransform(matrix);
    }

    static /* synthetic */ void a(VideoViewCropper videoViewCropper, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        videoViewCropper.a(z, z2);
    }

    private final void a(boolean z, boolean z2) {
        if (z2) {
            this.e = (CropSeiData) ZeusTransformUtils.preCheckCast((Object) null, CropSeiData.class, "com.byted.broadcast.lite");
        }
        if (this.d) {
            if (ZeusTransformUtils.instanceOf(this.i, TextureRenderView.class)) {
                this.d = false;
                ((TextureRenderView) ZeusTransformUtils.preCheckCast(this.i, TextureRenderView.class, "com.byted.broadcast.lite")).setTransform((Matrix) null);
                if (z) {
                    this.g.resizeViewByCropper(false, 0, 0);
                    return;
                }
                return;
            }
            ZeusTransformUtils.instanceOf(this.i, SurfaceRenderView.class);
        }
    }

    /* compiled from: VideoViewCropper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0015\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0002\u0010\u0010J\u001b\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0002\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00028\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/ui/VideoViewCropper$CachedQueue;", "T", "", "maxSize", "", "(I)V", "isEmpty", "", "()Z", "map", "Ljava/util/LinkedHashMap;", "", "clear", "", "findData", "ts", "(J)Ljava/lang/Object;", "put", "data", "(JLjava/lang/Object;)V", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.at$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> {
        private final LinkedHashMap<Long, T> a = (LinkedHashMap) ZeusTransformUtils.preCheckCast(new C0070a(), LinkedHashMap.class, "com.byted.broadcast.lite");
        private final int b;

        public a(int i) {
            this.b = i;
        }

        /* compiled from: VideoViewCropper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0006H\u0014¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/ui/VideoViewCropper$CachedQueue$map$1", "Ljava/util/LinkedHashMap;", "", "removeEldestEntry", "", "entry", "", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.ui.at$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0070a extends LinkedHashMap<Long, T> {
            C0070a() {
            }

            public Object a(Long l, Object obj) {
                return super.getOrDefault(l, obj);
            }

            public Set a() {
                return super.entrySet();
            }

            public boolean a(Long l) {
                return super.containsKey(l);
            }

            public Object b(Long l) {
                return super.get(l);
            }

            public Set b() {
                return super.keySet();
            }

            public boolean b(Long l, Object obj) {
                return super.remove(l, obj);
            }

            public Object c(Long l) {
                return super.remove(l);
            }

            public Collection c() {
                return super.values();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final boolean containsKey(Object obj) {
                if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                    return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }
                return false;
            }

            public int d() {
                return super.size();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final Set<Map.Entry<Long, T>> entrySet() {
                return a();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final T get(Object obj) {
                if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                    return (T) b((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final Object getOrDefault(Object obj, Object obj2) {
                return ZeusTransformUtils.instanceOf(obj, Long.class) ? a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"), obj2) : obj2;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final Set<Long> keySet() {
                return b();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final T remove(Object obj) {
                if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                    return (T) c((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
                }
                return null;
            }

            @Override // java.util.HashMap, java.util.Map
            public final boolean remove(Object obj, Object obj2) {
                if (ZeusTransformUtils.instanceOf(obj, Long.class)) {
                    return b((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"), obj2);
                }
                return false;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final int size() {
                return d();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final Collection<T> values() {
                return c();
            }

            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<Long, ? extends T> entry) {
                kotlin.jvm.internal.l.d((Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite"), "entry");
                return size() > a.this.b;
            }
        }

        public final void a(long j, T t) {
            this.a.put(Long.valueOf(j), t);
        }
    }
}
