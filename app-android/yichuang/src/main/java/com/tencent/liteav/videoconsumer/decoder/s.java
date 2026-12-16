package com.tencent.liteav.videoconsumer.decoder;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.frame.l;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.consumer.ServerVideoConsumerConfig;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.decoder.aw;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class s implements SurfaceTexture.OnFrameAvailableListener, aw {
    private String a;

    @NonNull
    private final com.tencent.liteav.base.util.n b;

    @NonNull
    private final IVideoReporter c;
    private final JSONArray d;
    private final String e;
    private volatile CustomHandler f;
    private MediaCodec g;
    private ax h;
    private final MediaCodec.BufferInfo i;
    private EncodedVideoFrame j;
    private boolean k;
    private com.tencent.liteav.videobase.b.e l;
    private int m;
    private com.tencent.liteav.videobase.frame.l n;
    private SurfaceTexture o;
    private Surface p;
    private VideoDecoderDef.ConsumerScene q;
    private boolean r;
    private final r s;
    private boolean t;
    private MediaFormat u;
    private com.tencent.liteav.videobase.frame.j v;
    private com.tencent.liteav.videobase.frame.e w;
    private final boolean x;

    public s(@NonNull com.tencent.liteav.base.util.n nVar, boolean z, boolean z2, @Nullable JSONArray jSONArray, @NonNull IVideoReporter iVideoReporter) {
        this(nVar, z ? "video/hevc" : "video/avc", z2, jSONArray, iVideoReporter);
    }

    private boolean b() {
        try {
            com.tencent.liteav.videobase.b.e eVar = this.l;
            if (eVar == null) {
                return true;
            }
            eVar.a();
            return true;
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e(this.a, "makeCurrent failed.", e);
            return false;
        }
    }

    public static /* synthetic */ void c(s sVar) {
        EncodedVideoFrame encodedVideoFrame;
        LiteavLog.i(sVar.a, "Stop internal");
        MediaCodec mediaCodec = sVar.g;
        if (mediaCodec != null) {
            sVar.a(mediaCodec);
            sVar.g = null;
        }
        synchronized (sVar) {
            encodedVideoFrame = sVar.j;
            sVar.j = null;
        }
        a(encodedVideoFrame);
        LiteavLog.i(sVar.a, "uninitialize gl components");
        if (sVar.b()) {
            com.tencent.liteav.videobase.frame.l lVar = sVar.n;
            if (lVar != null) {
                lVar.b();
            }
            Surface surface = sVar.p;
            if (surface != null) {
                surface.release();
                sVar.p = null;
            }
            SurfaceTexture surfaceTexture = sVar.o;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                sVar.o = null;
            }
            com.tencent.liteav.videobase.frame.e eVar = sVar.w;
            if (eVar != null) {
                eVar.b();
                sVar.w = null;
            }
            com.tencent.liteav.videobase.frame.j jVar = sVar.v;
            if (jVar != null) {
                jVar.a();
                sVar.v = null;
            }
            OpenGlUtils.deleteTexture(sVar.m);
            sVar.m = -1;
            com.tencent.liteav.videobase.b.e.a(sVar.l);
            sVar.l = null;
        }
        sVar.k = true;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final boolean decode(EncodedVideoFrame encodedVideoFrame) {
        synchronized (this) {
            if (this.j == null && encodedVideoFrame != null) {
                this.j = encodedVideoFrame;
                a(w.a(this));
                return true;
            }
            a(v.a(this));
            return false;
        }
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final aw.a getDecoderType() {
        return aw.a.HARDWARE;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void initialize() {
        HandlerThread handlerThread = new HandlerThread("HardwareVideoDecoder_" + hashCode());
        handlerThread.start();
        this.f = new CustomHandler(handlerThread.getLooper());
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        a(z.a(this, surfaceTexture));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void setScene(VideoDecoderDef.ConsumerScene consumerScene) {
        a(t.a(this, consumerScene));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void setServerConfig(ServerVideoConsumerConfig serverVideoConsumerConfig) {
        a(y.a(this, serverVideoConsumerConfig));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void start(Object obj, ax axVar) {
        a(u.a(this, obj, axVar));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void stop() {
        a(x.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.aw
    public final void uninitialize() {
        if (this.f != null) {
            LiteavLog.i(this.a, "uninitialize quitLooper");
            this.f.a();
        }
    }

    public s(@NonNull MediaFormat mediaFormat, boolean z, @Nullable JSONArray jSONArray, @NonNull IVideoReporter iVideoReporter) {
        this(new com.tencent.liteav.base.util.n(mediaFormat.getInteger("width"), mediaFormat.getInteger("height")), mediaFormat.getString("mime"), z, jSONArray, iVideoReporter);
        this.u = mediaFormat;
    }

    private boolean a(Object obj) {
        com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
        this.l = eVar;
        try {
            eVar.a(obj, null, 128, 128);
            this.l.a();
            this.m = OpenGlUtils.generateTextureOES();
            this.n = new com.tencent.liteav.videobase.frame.l();
            try {
                this.o = new SurfaceTexture(this.m);
                this.p = new Surface(this.o);
                this.o.setOnFrameAvailableListener(this);
                LiteavLog.i(this.a, "initialize gl components");
                return true;
            } catch (Surface.OutOfResourcesException e) {
                LiteavLog.e(this.a, "create SurfaceTexture failed.", e);
                a(i.c.WARNING_VIDEO_DECODE_START_FAILED_INSUFFICIENT_RESOURCE, "VideoDecode: insufficient resource, Start decoder failed:" + e.getMessage(), new Object[0]);
                return false;
            }
        } catch (com.tencent.liteav.videobase.b.g e2) {
            LiteavLog.e(this.a, "create EGLCore failed.", e2);
            a(i.c.WARNING_VIDEO_DECODE_EGL_CORE_CREATE_FAILED, "VideoDecode: create EGLCore failed errorCode:" + e2.mErrorCode, new Object[0]);
            return false;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public MediaCodec a;
        public i.c b;
        public String c;
        public Exception d;

        private a() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    private s(@NonNull com.tencent.liteav.base.util.n nVar, String str, boolean z, @Nullable JSONArray jSONArray, @NonNull IVideoReporter iVideoReporter) {
        this.a = "HardwareVideoDecoder";
        this.g = null;
        this.i = new MediaCodec.BufferInfo();
        this.j = null;
        this.k = true;
        this.m = -1;
        this.q = VideoDecoderDef.ConsumerScene.UNKNOWN;
        this.r = false;
        this.s = new r();
        this.t = false;
        this.b = new com.tencent.liteav.base.util.n(nVar);
        this.e = str;
        this.c = iVideoReporter;
        this.d = jSONArray;
        this.x = z;
        String str2 = this.a + "_" + hashCode();
        this.a = str2;
        LiteavLog.i(str2, "create decoder isLowLatencyEnabled:" + z + ", format: " + this.u + " , params: " + jSONArray);
    }

    private void a(MediaCodec mediaCodec) {
        try {
            try {
                if (mediaCodec != null) {
                    try {
                        LiteavLog.i(this.a, "mediaCodec stop");
                        mediaCodec.stop();
                        LiteavLog.i(this.a, "mediaCodec release");
                        mediaCodec.release();
                    } catch (Exception e) {
                        LiteavLog.e(this.a, "Stop MediaCodec failed." + e.getMessage());
                        LiteavLog.i(this.a, "mediaCodec release");
                        mediaCodec.release();
                    }
                }
            } catch (Throwable th) {
                try {
                    LiteavLog.i(this.a, "mediaCodec release");
                    mediaCodec.release();
                } catch (Exception e2) {
                    LiteavLog.e(this.a, "release MediaCodec failed.", e2);
                }
                throw th;
            }
        } catch (Exception e3) {
            LiteavLog.e(this.a, "release MediaCodec failed.", e3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102 A[Catch: Exception -> 0x029c, TryCatch #1 {Exception -> 0x029c, blocks: (B:8:0x000f, B:12:0x0019, B:16:0x002e, B:18:0x00a1, B:21:0x003a, B:25:0x00a7, B:27:0x00b5, B:29:0x00c0, B:30:0x00c3, B:182:0x00c7, B:35:0x00d9, B:41:0x00e1, B:43:0x00e5, B:45:0x00e9, B:48:0x00f1, B:50:0x00f9, B:55:0x0102, B:60:0x0288, B:66:0x0291, B:71:0x0297, B:72:0x010a, B:74:0x0117, B:76:0x011b, B:78:0x0121, B:80:0x0127, B:82:0x012b, B:85:0x0133, B:86:0x014a, B:88:0x014e, B:90:0x0158, B:93:0x015f, B:94:0x0161, B:98:0x01a6, B:131:0x0217, B:133:0x0227, B:134:0x022c, B:138:0x020d, B:139:0x0167, B:140:0x016d, B:142:0x0171, B:144:0x0175, B:146:0x017b, B:149:0x0195, B:151:0x0181, B:153:0x0185, B:155:0x018b, B:157:0x0191, B:161:0x019a, B:150:0x019d, B:169:0x0245, B:171:0x0266, B:173:0x026a, B:175:0x027d, B:180:0x029b, B:101:0x01ac, B:102:0x01b3, B:104:0x01b6, B:106:0x01ba, B:108:0x01be, B:110:0x01c4, B:112:0x01ca, B:114:0x01d0, B:117:0x01de, B:120:0x01e9, B:122:0x01ec, B:125:0x01fa, B:128:0x0207, B:62:0x0289, B:64:0x028d, B:65:0x0290, B:37:0x00da, B:38:0x00dc), top: B:7:0x000f, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0288 A[Catch: Exception -> 0x029c, TRY_LEAVE, TryCatch #1 {Exception -> 0x029c, blocks: (B:8:0x000f, B:12:0x0019, B:16:0x002e, B:18:0x00a1, B:21:0x003a, B:25:0x00a7, B:27:0x00b5, B:29:0x00c0, B:30:0x00c3, B:182:0x00c7, B:35:0x00d9, B:41:0x00e1, B:43:0x00e5, B:45:0x00e9, B:48:0x00f1, B:50:0x00f9, B:55:0x0102, B:60:0x0288, B:66:0x0291, B:71:0x0297, B:72:0x010a, B:74:0x0117, B:76:0x011b, B:78:0x0121, B:80:0x0127, B:82:0x012b, B:85:0x0133, B:86:0x014a, B:88:0x014e, B:90:0x0158, B:93:0x015f, B:94:0x0161, B:98:0x01a6, B:131:0x0217, B:133:0x0227, B:134:0x022c, B:138:0x020d, B:139:0x0167, B:140:0x016d, B:142:0x0171, B:144:0x0175, B:146:0x017b, B:149:0x0195, B:151:0x0181, B:153:0x0185, B:155:0x018b, B:157:0x0191, B:161:0x019a, B:150:0x019d, B:169:0x0245, B:171:0x0266, B:173:0x026a, B:175:0x027d, B:180:0x029b, B:101:0x01ac, B:102:0x01b3, B:104:0x01b6, B:106:0x01ba, B:108:0x01be, B:110:0x01c4, B:112:0x01ca, B:114:0x01d0, B:117:0x01de, B:120:0x01e9, B:122:0x01ec, B:125:0x01fa, B:128:0x0207, B:62:0x0289, B:64:0x028d, B:65:0x0290, B:37:0x00da, B:38:0x00dc), top: B:7:0x000f, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010a A[Catch: Exception -> 0x029c, TryCatch #1 {Exception -> 0x029c, blocks: (B:8:0x000f, B:12:0x0019, B:16:0x002e, B:18:0x00a1, B:21:0x003a, B:25:0x00a7, B:27:0x00b5, B:29:0x00c0, B:30:0x00c3, B:182:0x00c7, B:35:0x00d9, B:41:0x00e1, B:43:0x00e5, B:45:0x00e9, B:48:0x00f1, B:50:0x00f9, B:55:0x0102, B:60:0x0288, B:66:0x0291, B:71:0x0297, B:72:0x010a, B:74:0x0117, B:76:0x011b, B:78:0x0121, B:80:0x0127, B:82:0x012b, B:85:0x0133, B:86:0x014a, B:88:0x014e, B:90:0x0158, B:93:0x015f, B:94:0x0161, B:98:0x01a6, B:131:0x0217, B:133:0x0227, B:134:0x022c, B:138:0x020d, B:139:0x0167, B:140:0x016d, B:142:0x0171, B:144:0x0175, B:146:0x017b, B:149:0x0195, B:151:0x0181, B:153:0x0185, B:155:0x018b, B:157:0x0191, B:161:0x019a, B:150:0x019d, B:169:0x0245, B:171:0x0266, B:173:0x026a, B:175:0x027d, B:180:0x029b, B:101:0x01ac, B:102:0x01b3, B:104:0x01b6, B:106:0x01ba, B:108:0x01be, B:110:0x01c4, B:112:0x01ca, B:114:0x01d0, B:117:0x01de, B:120:0x01e9, B:122:0x01ec, B:125:0x01fa, B:128:0x0207, B:62:0x0289, B:64:0x028d, B:65:0x0290, B:37:0x00da, B:38:0x00dc), top: B:7:0x000f, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 703
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoconsumer.decoder.s.a():void");
    }

    private static void a(EncodedVideoFrame encodedVideoFrame) {
        if (encodedVideoFrame == null) {
            return;
        }
        encodedVideoFrame.release();
    }

    public static /* synthetic */ void a(s sVar, ServerVideoConsumerConfig serverVideoConsumerConfig) {
        if (serverVideoConsumerConfig == null) {
            return;
        }
        sVar.r = serverVideoConsumerConfig.enableVui;
    }

    public static /* synthetic */ void a(s sVar, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sVar.o;
        if (surfaceTexture2 != null && surfaceTexture == surfaceTexture2) {
            sVar.b();
            l.b bVar = null;
            try {
                bVar = sVar.n.a();
            } catch (InterruptedException unused) {
                LiteavLog.w(sVar.a, "textureholderpool obtain interrupted.");
            }
            int i = sVar.m;
            com.tencent.liteav.base.util.n nVar = sVar.b;
            bVar.a(36197, i, nVar.a, nVar.b);
            PixelFrame a2 = bVar.a(sVar.l.c());
            if (a2.getMatrix() == null) {
                a2.setMatrix(new float[16]);
            }
            try {
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(a2.getMatrix());
            } catch (Exception e) {
                LiteavLog.w(sVar.a, "updateTexImage exception: ".concat(String.valueOf(e)));
            }
            sVar.k = true;
            long millis = TimeUnit.NANOSECONDS.toMillis(surfaceTexture.getTimestamp());
            if (millis == 0) {
                millis = TimeUnit.MICROSECONDS.toMillis(sVar.i.presentationTimeUs);
            }
            if (LiteavSystemInfo.getSystemOSVersionInt() <= 22) {
                a2 = sVar.a(a2);
            }
            a2.setTimestamp(millis);
            sVar.h.a(a2, millis);
            bVar.release();
            a2.release();
            if (sVar.t) {
                ax axVar = sVar.h;
                if (axVar != null) {
                    axVar.c();
                }
                sVar.t = false;
                return;
            }
            return;
        }
        LiteavLog.i(sVar.a, "mSurfaceTexture= " + sVar.o + " ,surfaceTexture= " + surfaceTexture);
    }

    private PixelFrame a(PixelFrame pixelFrame) {
        int width = pixelFrame.getWidth();
        int height = pixelFrame.getHeight();
        com.tencent.liteav.videobase.frame.j jVar = this.v;
        if (jVar != null) {
            com.tencent.liteav.base.util.n nVar = new com.tencent.liteav.base.util.n(jVar.a, jVar.b);
            if (nVar.a != width || nVar.b != height) {
                this.v.a();
                this.v = null;
            }
        }
        if (this.v == null) {
            this.v = new com.tencent.liteav.videobase.frame.j(width, height);
        }
        if (this.w == null) {
            this.w = new com.tencent.liteav.videobase.frame.e();
        }
        OpenGlUtils.glViewport(0, 0, width, height);
        com.tencent.liteav.videobase.frame.d a2 = this.w.a(width, height);
        this.v.a(pixelFrame, GLConstants.GLScaleType.CENTER_CROP, a2);
        PixelFrame a3 = a2.a(this.l.c());
        GLES20.glFinish();
        a2.release();
        pixelFrame.release();
        return a3;
    }

    private void a(i.c cVar, String str, Object... objArr) {
        this.c.notifyWarning(cVar, str, objArr);
        ax axVar = this.h;
        if (axVar != null) {
            axVar.a();
        }
    }

    private void a(Runnable runnable) {
        CustomHandler customHandler = this.f;
        if (customHandler != null) {
            if (customHandler.getLooper() == Looper.myLooper()) {
                runnable.run();
            } else {
                customHandler.post(runnable);
            }
        }
    }

    private boolean a(a aVar, boolean z) {
        String str;
        MediaFormat mediaFormat = this.u;
        if (mediaFormat == null) {
            String str2 = this.e;
            com.tencent.liteav.base.util.n nVar = this.b;
            mediaFormat = MediaFormat.createVideoFormat(str2, nVar.a, nVar.b);
        }
        if (z) {
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 30) {
                mediaFormat.setInteger("low-latency", 1);
            }
            if (LiteavSystemInfo.getSystemOSVersionInt() >= 26 && LiteavSystemInfo.getHardware().toLowerCase().contains("qcom")) {
                mediaFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
                mediaFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
            } else if (LiteavSystemInfo.getSystemOSVersionInt() >= 29 && LiteavSystemInfo.getHardware().toLowerCase().contains("kirin")) {
                mediaFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                mediaFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
            } else if (LiteavSystemInfo.getSystemOSVersionInt() >= 26 && LiteavSystemInfo.getHardware().toLowerCase().contains("exynos")) {
                mediaFormat.setInteger("vendor.rtc-ext-dec-low-latency.enable", 1);
            }
        }
        JSONArray jSONArray = this.d;
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    mediaFormat.setInteger(jSONObject.optString("key"), jSONObject.optInt("value"));
                } catch (JSONException e) {
                    LiteavLog.e("HardwareVideoDecoder", "set MediaCodec device related params failed.", e);
                }
            }
        }
        LiteavLog.i(this.a, "mediaFormat:".concat(String.valueOf(mediaFormat)));
        try {
            MediaCodec createDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            aVar.a = createDecoderByType;
            createDecoderByType.configure(mediaFormat, this.p, (MediaCrypto) null, 0);
            aVar.a.setVideoScalingMode(1);
            aVar.a.start();
            LiteavLog.i(this.a, "Start MediaCodec success.");
            return true;
        } catch (Exception e2) {
            LiteavLog.e(this.a, "Start MediaCodec failed.", e2);
            a(aVar.a);
            aVar.a = null;
            i.c cVar = i.c.WARNING_VIDEO_DECODE_START_FAILED;
            if (e2 instanceof IllegalArgumentException) {
                cVar = i.c.WARNING_VIDEO_DECODE_START_FAILED_ILLEGAL_ARGUMENT;
                str = "VideoDecode: illegal argument, Start decoder failed";
            } else if (e2 instanceof IllegalStateException) {
                cVar = i.c.WARNING_VIDEO_DECODE_START_FAILED_ILLEGAL_STATE;
                str = "VideoDecode: illegal state, Start decoder failed";
            } else {
                str = "VideoDecode: Start decoder failed";
            }
            aVar.b = cVar;
            aVar.c = str;
            aVar.d = e2;
            return false;
        }
    }

    public static /* synthetic */ void a(s sVar, Object obj, ax axVar) {
        LiteavLog.i(sVar.a, "Start internal");
        if (sVar.l != null) {
            LiteavLog.w(sVar.a, "Decoder already started.");
            return;
        }
        sVar.h = axVar;
        if (sVar.a(obj)) {
            a aVar = new a((byte) 0);
            boolean a2 = sVar.a(aVar, sVar.x);
            if (!a2 && !sVar.a(aVar, false)) {
                sVar.a(aVar.b, "decoder config fail, message:" + aVar.c + " exception:" + aVar.d.getMessage(), new Object[0]);
                return;
            }
            sVar.g = aVar.a;
            ax axVar2 = sVar.h;
            if (axVar2 != null) {
                axVar2.a(sVar.x && a2);
            }
            sVar.c.notifyEvent(i.b.EVT_VIDEO_DECODE_START_SUCCESS, "Start decoder success", new Object[0]);
        }
    }
}
