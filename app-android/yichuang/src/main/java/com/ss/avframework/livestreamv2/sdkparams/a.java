package com.ss.avframework.livestreamv2.sdkparams;

import com.ss.avframework.livestreamv2.tinyjson.Serialized;

/* compiled from: CaptureBase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a {

    @Serialized(name = "audioCapture")
    public C0037a a = new C0037a();

    @Serialized(name = "videoCapture")
    public b b = new b();

    /* compiled from: CaptureBase.java */
    /* renamed from: com.ss.avframework.livestreamv2.i.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class C0037a {

        @Serialized(name = "audioCaptureDevice")
        public int a = 5;

        @Serialized(name = "delayScreenMicPackage")
        public int b = 0;

        @Serialized(name = "gameInnerVolume")
        public float c = 0.1f;

        /* renamed from: d, reason: collision with root package name */
        @Serialized(name = "audioCaptureSample")
        public int f801d = 44100;

        /* renamed from: e, reason: collision with root package name */
        @Serialized(name = "audioCaptureChannel")
        public int f802e = 1;

        /* renamed from: f, reason: collision with root package name */
        public int f803f = 16;

        /* renamed from: g, reason: collision with root package name */
        @Serialized(name = "audioUsingHighQuality")
        public boolean f804g = false;

        @Serialized(name = "audioCaptureSampleOnVoIP")
        public int h = 16000;

        @Serialized(name = "audioCaptureChannelOnVoIP")
        public int i = 1;
    }

    /* compiled from: CaptureBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class b {

        @Serialized(name = "textureMinFilter")
        public String u;

        @Serialized(name = "videoCaptureDevice")
        public int a = 4;

        @Serialized(name = "videoCaptureWidth")
        public int b = 720;

        @Serialized(name = "videoCaptureHeight")
        public int c = 1280;

        /* renamed from: d, reason: collision with root package name */
        @Serialized(name = "videoCaptureFps")
        public int f805d = 30;

        /* renamed from: e, reason: collision with root package name */
        @Serialized(name = "videoCaptureMinFps")
        public int f806e = 0;

        /* renamed from: f, reason: collision with root package name */
        @Serialized(name = "cameraFrameRateStrategy")
        public int f807f = 0;

        /* renamed from: g, reason: collision with root package name */
        @Serialized(name = "useCamera2API")
        public boolean f808g = false;

        @Serialized(name = "cameraType")
        public int h = 0;

        @Serialized(name = "enableCameraStabilization")
        public boolean i = false;

        @Serialized(name = "camera_open_retry_cnt")
        public int j = 0;

        @Serialized(name = "camera_retry_start_preview_cnt")
        public int k = 0;

        @Serialized(name = "resetFpsRange")
        public boolean l = false;

        @Serialized(name = "enableWideFov")
        public boolean m = true;

        @Serialized(name = "enableFallback")
        public boolean n = false;

        @Serialized(name = "isForceCloseCamera")
        public boolean o = false;

        @Serialized(name = "cameraFrameFormat")
        public int p = 0;

        @Serialized(name = "camera_log_level")
        public int q = 0;

        @Serialized(name = "is_camera_open_close_sync")
        public boolean r = false;

        @Serialized(name = "cameraFaceAEStrategy")
        public int s = 0;

        @Serialized(name = "enableWideAngle")
        public boolean t = false;

        @Serialized(name = "enableOpenCamera1Opt")
        public boolean v = false;

        @Serialized(name = "requiredCameraLevel")
        public int w = -1;

        @Serialized(name = "cameraMode")
        public int x = -1;

        @Serialized(name = "enableFrontFacingVideoContinueFocus")
        public boolean y = true;

        @Serialized(name = "enablePreviewTemplate")
        public boolean z = false;
    }
}
