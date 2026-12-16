package com.lansosdk.box;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.Camera;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import com.LanSongSDK.box.LSODataAlignType;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.meicam.sdk.NvsMakeupEffectInfo;
import f.a.c.a1;
import f.a.c.d0;
import f.a.c.e0;
import f.a.c.g0;
import f.a.c.h0;
import f.a.c.j0;
import f.a.c.k0;
import f.a.c.l0;
import f.a.c.m0;
import f.a.c.m1;
import f.a.c.n0;
import f.a.c.n1;
import f.a.c.o;
import f.a.c.q0;
import f.a.c.r0;
import f.a.c.s;
import f.a.c.s0;
import f.a.c.t0;
import f.a.c.u0;
import f.a.c.v;
import f.a.c.v0;
import f.a.c.x0;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOCameraLive extends LSOFrameLayout {
    private static boolean isCameraOpened;
    private String bgPath;
    private int compHeight;
    private int compWidth;
    private Context context;
    private boolean disablePreview;
    private boolean disableZoom;
    private long downTimeMs;
    private boolean frontCamera;
    private boolean fullscreen;
    private boolean isClickEvent;
    private boolean isEnableTouch;
    private boolean isSlideEvent;
    private boolean isZoomEvent;
    private v lastProtectRect;
    private n0 onCreateListener;
    private j0 onFocusListener;
    public k0 onSlideListener;
    private n1 render;
    private float touching;
    public float x1;
    public float x2;
    public float y1;
    public float y2;

    public LSOCameraLive(Context context) {
        super(context);
        this.compWidth = 1080;
        this.compHeight = 1920;
        this.fullscreen = false;
        this.frontCamera = false;
        this.bgPath = null;
        this.disablePreview = false;
        this.lastProtectRect = null;
        this.isEnableTouch = true;
        this.x1 = 0.0f;
        this.x2 = 0.0f;
        this.y1 = 0.0f;
        this.y2 = 0.0f;
        this.isClickEvent = false;
        this.isSlideEvent = false;
        this.isZoomEvent = false;
        this.disableZoom = false;
        this.context = context;
    }

    private static boolean fileExist(String str) {
        return str != null && new File(str).exists();
    }

    private static String getFileSuffix(String str) {
        int lastIndexOf;
        return (str != null && (lastIndexOf = str.lastIndexOf(46)) > -1) ? str.substring(lastIndexOf + 1) : "";
    }

    private boolean isBitmapSuffix(String str) {
        return "jpg".equalsIgnoreCase(str) || "JPEG".equalsIgnoreCase(str) || "png".equalsIgnoreCase(str) || "heic".equalsIgnoreCase(str) || "webp".equalsIgnoreCase(str);
    }

    private boolean isGifSuffix(String str) {
        return "gif".equalsIgnoreCase(str);
    }

    public static boolean isSupportFrontCamera() {
        try {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int numberOfCameras = Camera.getNumberOfCameras();
            for (int i = 0; i < numberOfCameras; i++) {
                Camera.getCameraInfo(i, cameraInfo);
                if (cameraInfo.facing == 1) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean isVideoSuffix(String str) {
        return "mp4".equalsIgnoreCase(str) || "mov".equalsIgnoreCase(str);
    }

    private float spacing(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return 0.0f;
        }
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x * x) + (y * y));
    }

    public void addForeGroundLayer(d0 d0Var) {
        n1 n1Var = this.render;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.render.F(d0Var);
    }

    public boolean cancelBackGroundAnimationWhenOut() {
        if (this.render == null) {
            return false;
        }
        s.f("Camera live cancelBackGroundAnimationWhenOut");
        return this.render.O0((List) null, 1000000L);
    }

    public void cancelGreenMattingProtectRect() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.c1(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    public void changeCamera() {
        if (this.render == null || !isSupportFrontCamera()) {
            return;
        }
        this.frontCamera = !this.frontCamera;
        this.render.N();
    }

    public void changeFlash() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.O();
        }
    }

    public void forceRenderUpdate() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.X();
        }
    }

    public LSOAIMattingType getAIMattingType() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.a0();
        }
        return LSOAIMattingType.NONE;
    }

    public o getBackGroundLayer() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.b0();
        }
        return null;
    }

    public String getBackGroundPath() {
        return this.bgPath;
    }

    public Camera getCamera() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.c0();
        }
        return null;
    }

    public m1 getCameraLayer() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.d0();
        }
        return null;
    }

    public LSOCameraSizeType getCameraSize() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.e0();
        }
        return LSOCameraSizeType.TYPE_1080P;
    }

    public List<m1> getForeGroundLayerList() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.h0();
        }
        return null;
    }

    public Rect getGreenMattingProtectRect() {
        m1 cameraLayer = getCameraLayer();
        if (this.lastProtectRect != null && cameraLayer != null) {
            v D = cameraLayer.D();
            float f2 = D.a;
            float f3 = D.c;
            v vVar = this.lastProtectRect;
            int i = (int) ((vVar.a * f3) + f2);
            float f4 = D.b;
            float f5 = D.d;
            return new Rect(i, (int) ((vVar.b * f5) + f4), (int) (f2 + (f3 * vVar.c)), (int) (f4 + (f5 * vVar.d)));
        }
        return new Rect((int) (getViewWidth() * 0.25f), (int) (getViewHeight() * 0.25f), (int) (getViewWidth() * 0.75f), (int) (getViewHeight() * 0.75f));
    }

    public LSOGreenMattingType getGreenMattingType() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.f0();
        }
        return LSOGreenMattingType.NONE;
    }

    public MediaPlayer getMediaPlayer() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.g0();
        }
        return null;
    }

    public long getRenderOneFrameTimeMs() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.i0();
        }
        return 0L;
    }

    public m1 getTouchPointLayer(float f2, float f3) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.j0(f2, f3);
        }
        return null;
    }

    public boolean isAddBackGroundAnimation() {
        n1 n1Var = this.render;
        return n1Var != null && n1Var.p0();
    }

    public boolean isBackGroundAdding() {
        n1 n1Var = this.render;
        return n1Var != null && n1Var.o0();
    }

    public boolean isBackGroundAnimationWorking() {
        n1 n1Var = this.render;
        return n1Var != null && n1Var.q0();
    }

    public boolean isFrontCamera() {
        return this.frontCamera;
    }

    public boolean isRecording() {
        n1 n1Var = this.render;
        return n1Var != null && n1Var.s0() && this.render.r0();
    }

    public boolean isRunning() {
        n1 n1Var = this.render;
        return n1Var != null && n1Var.s0();
    }

    public void onCreateFullScreen(n0 n0Var) {
        this.fullscreen = true;
        if (isTextureAvailable() && n0Var != null) {
            if (this.render == null) {
                this.render = new n1(getContext(), getWidth(), getHeight());
            }
            n0Var.onCreate();
        } else {
            this.onCreateListener = n0Var;
            setOnTextureAvailableListener(new a1() { // from class: com.lansosdk.box.LSOCameraLive.1
                public void onTextureUpdate(int i, int i2) {
                    if (LSOCameraLive.this.render == null) {
                        LSOCameraLive.this.render = new n1(LSOCameraLive.this.getContext(), LSOCameraLive.this.getWidth(), LSOCameraLive.this.getHeight());
                    }
                    LSOCameraLive.this.onCreateListener.onCreate();
                }
            });
        }
    }

    public void onCreateWithSize(n0 n0Var, final int i, final int i2) {
        this.fullscreen = true;
        if (isTextureAvailable() && n0Var != null) {
            if (this.render == null) {
                this.render = new n1(getContext(), i, i2);
            }
            n0Var.onCreate();
        } else {
            this.onCreateListener = n0Var;
            setOnTextureAvailableListener(new a1() { // from class: com.lansosdk.box.LSOCameraLive.2
                public void onTextureUpdate(int i3, int i4) {
                    if (LSOCameraLive.this.render == null) {
                        LSOCameraLive.this.render = new n1(LSOCameraLive.this.getContext(), i, i2);
                    }
                    LSOCameraLive.this.onCreateListener.onCreate();
                }
            });
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onDestroy() {
        super.onDestroy();
        release();
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onPause() {
        super.onPause();
        setOnTextureAvailableListener(new a1() { // from class: com.lansosdk.box.LSOCameraLive.3
            public void onTextureUpdate(int i, int i2) {
                if (LSOCameraLive.this.render != null) {
                    LSOCameraLive.this.render.m1(LSOCameraLive.this.compWidth, LSOCameraLive.this.compHeight, LSOCameraLive.this.getSurfaceTexture(), LSOCameraLive.this.getViewWidth(), LSOCameraLive.this.getViewHeight());
                }
            }
        });
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.F0(true);
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onResumeAsync(x0 x0Var) {
        super.onResumeAsync(x0Var);
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.F0(false);
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public boolean onTextureViewTouchEvent(MotionEvent motionEvent) {
        if (!this.isEnableTouch) {
            return false;
        }
        super.onTextureViewTouchEvent(motionEvent);
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.render == null || !this.isEnableTouch) {
            return false;
        }
        int action = motionEvent.getAction() & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (action == 0) {
            this.isZoomEvent = false;
            this.isClickEvent = true;
            this.isSlideEvent = true;
            this.x1 = motionEvent.getX();
            this.y1 = motionEvent.getY();
            this.downTimeMs = System.currentTimeMillis();
        } else if (action == 1) {
            if (isRunning()) {
                if (this.isClickEvent && System.currentTimeMillis() - this.downTimeMs < 200) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    this.render.S(x, y);
                    j0 j0Var = this.onFocusListener;
                    if (j0Var != null) {
                        j0Var.a(x, y);
                    }
                    this.isClickEvent = false;
                }
                if (!this.isZoomEvent && !this.isClickEvent && this.isSlideEvent) {
                    float x2 = this.x1 - motionEvent.getX();
                    float y2 = this.y1 - motionEvent.getY();
                    float f2 = scaledTouchSlop;
                    if ((Math.abs(x2) >= f2 || Math.abs(y2) >= f2) && Math.abs(Math.abs(x2) - Math.abs(y2)) >= f2) {
                        if (Math.abs(x2) > Math.abs(y2)) {
                            if (x2 > 0.0f) {
                                k0 k0Var = this.onSlideListener;
                                if (k0Var != null) {
                                    k0Var.a(true);
                                }
                            } else {
                                k0 k0Var2 = this.onSlideListener;
                                if (k0Var2 != null) {
                                    k0Var2.a(false);
                                }
                            }
                        } else if (y2 > 0.0f) {
                            k0 k0Var3 = this.onSlideListener;
                            if (k0Var3 != null) {
                                k0Var3.b(true);
                            }
                        } else {
                            k0 k0Var4 = this.onSlideListener;
                            if (k0Var4 != null) {
                                k0Var4.b(false);
                            }
                        }
                    }
                }
            }
            this.isZoomEvent = false;
        } else if (action != 2) {
            if (action != 3) {
                if (action == 5 && isRunning()) {
                    this.touching = spacing(motionEvent);
                    this.isZoomEvent = true;
                    this.isClickEvent = false;
                    this.isSlideEvent = false;
                }
            } else {
                this.isZoomEvent = false;
                this.isClickEvent = false;
            }
        } else if (isRunning() && this.isClickEvent) {
            float f3 = scaledTouchSlop;
            if (Math.abs(this.x1 - motionEvent.getX()) > f3 || Math.abs(this.y1 - motionEvent.getY()) > f3) {
                this.isClickEvent = false;
                this.isSlideEvent = true;
            }
        }
        return true;
    }

    public void release() {
        isCameraOpened = false;
        this.bgPath = null;
        this.fullscreen = false;
        stopRecord();
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.c();
            this.render = null;
        }
    }

    public void releaseLayer(m1 m1Var, v0 v0Var) {
        n1 n1Var = this.render;
        if (n1Var != null && n1Var.s0()) {
            this.render.J0(m1Var, v0Var);
        } else if (v0Var != null) {
            v0Var.onError("releaseLayer error. render is null or not running");
        }
    }

    public void removeBackGroundLayer() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            this.bgPath = null;
            n1Var.K0();
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void sendOnCreateListener() {
        super.sendOnCreateListener();
        if (this.render != null) {
            if (this.fullscreen) {
                DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                this.compWidth = displayMetrics.widthPixels;
                this.compHeight = displayMetrics.heightPixels;
            }
            this.render.m1(this.compWidth, this.compHeight, getSurfaceTexture(), getViewWidth(), getViewHeight());
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void sendOnResumeListener() {
        super.sendOnResumeListener();
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.m1(this.compWidth, this.compHeight, getSurfaceTexture(), getViewWidth(), getViewHeight());
        }
    }

    public void setAIMattingType(LSOAIMattingType lSOAIMattingType) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.M0(lSOAIMattingType);
        } else {
            s.d("setAIMattingType error. render is null");
        }
    }

    public void setAllLayerTouchEnable(boolean z) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.N0(z);
        }
    }

    public boolean setBackGroundAnimationWhenOut(List<String> list, long j) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            return n1Var.O0(list, j);
        }
        return false;
    }

    public void setBackGroundBitmap(Bitmap bitmap, e0 e0Var) {
        if (isRunning()) {
            this.render.P0(bitmap, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("setBackGroundPath error. render is not running");
        }
    }

    public void setBackGroundPath(String str, float f2, e0 e0Var) {
        if (!fileExist(str)) {
            if (e0Var != null) {
                e0Var.onError("setBackGroundPath error. path is not exist. path" + str);
                return;
            }
            return;
        }
        if (!isRunning()) {
            if (e0Var != null) {
                e0Var.onError("setBackGroundPath error. render is not running");
                return;
            }
            return;
        }
        try {
            String fileSuffix = getFileSuffix(str);
            if (isBitmapSuffix(fileSuffix)) {
                this.bgPath = str;
                this.render.Q0(str, e0Var);
            } else if (isGifSuffix(fileSuffix)) {
                this.render.R0(str, e0Var);
            } else {
                this.bgPath = str;
                this.render.S0(str, f2, (AudioAttributes) null, true, e0Var);
            }
        } catch (Exception e) {
            e.printStackTrace();
            s.d("setBackGroundPath error. input is:" + str);
            e0Var.onError("setBackGroundPath error. catch exception:" + Log.getStackTraceString(e));
        }
    }

    public void setBackGroundVideoPath(String str, float f2, AudioAttributes audioAttributes, boolean z, e0 e0Var) {
        if (!fileExist(str)) {
            if (e0Var != null) {
                e0Var.onError("setBackGroundVideoPath error. path is not exist. path" + str);
                return;
            }
            return;
        }
        if (!isRunning()) {
            if (e0Var != null) {
                e0Var.onError("setBackGroundVideoPath error. render is not running");
                return;
            }
            return;
        }
        try {
            this.bgPath = str;
            this.render.S0(str, f2, audioAttributes, z, e0Var);
        } catch (Exception e) {
            e.printStackTrace();
            s.d("setBackGroundVideoPath error. input is:" + str);
            e0Var.onError("setBackGroundVideoPath error. catch exception:" + Log.getStackTraceString(e));
        }
    }

    public void setCameraFocusListener(j0 j0Var) {
        this.onFocusListener = j0Var;
    }

    public void setCameraSize(LSOCameraSizeType lSOCameraSizeType) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.T0(lSOCameraSizeType);
        }
    }

    public void setDataOutAlignType(LSODataAlignType lSODataAlignType) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.U0(lSODataAlignType);
        }
    }

    public void setDisablePreview(boolean z) {
        this.disablePreview = z;
    }

    public void setDisableSystemCamera() {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.V0();
        }
    }

    public void setDisableZoom(boolean z) {
        this.disableZoom = z;
    }

    public void setForceDataOutSize(int i, int i2) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.Y0(i, i2);
        }
    }

    public void setForeGroundLayerList(List<m1> list) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.Z0(list);
        }
    }

    public void setFrameRate(int i) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.a1(i);
        }
    }

    public void setFrontCamera(boolean z) {
        if (!isRunning()) {
            this.frontCamera = z;
        } else {
            s.d("setFrontCamera error render have been setup .");
        }
    }

    public void setGreenMattingProtectRect(int i, int i2, int i3, int i4) {
        m1 cameraLayer;
        if (this.render == null || (cameraLayer = getCameraLayer()) == null) {
            return;
        }
        v D = cameraLayer.D();
        float abs = Math.abs(D.a - i) / D.c;
        float abs2 = Math.abs(D.b - i2);
        float f2 = D.d;
        float f3 = abs2 / f2;
        float f4 = i3 - i;
        float f5 = D.c;
        float f6 = f4 / f5;
        float f7 = (i4 - i2) / f2;
        if (f5 > getViewWidth()) {
            float f8 = D.c;
            getViewWidth();
            float f9 = D.c;
        }
        if (D.d > getViewHeight()) {
            float f10 = D.d;
            getViewHeight();
            float f11 = D.d;
        }
        float f12 = f6 + abs;
        float f13 = f7 + f3;
        this.lastProtectRect = new v(abs, f3, f12, f13);
        this.render.c1(abs, f12, f3, f13);
    }

    public void setGreenMattingType(LSOGreenMattingType lSOGreenMattingType) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.d1(lSOGreenMattingType);
        } else {
            s.d("setGreenMatting error. render is null");
        }
    }

    public void setLayerPosition(m1 m1Var, int i) {
        n1 n1Var = this.render;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.render.e1(m1Var, i);
    }

    public void setOnAfterOneFrameListener(g0 g0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.f1(g0Var);
        }
    }

    public void setOnBeforeOneFrameListener(h0 h0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.g1(h0Var);
        }
    }

    public void setOnCameraLayerTextureOutListener(r0 r0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.i1(r0Var);
        }
    }

    public void setOnCameraResumeErrorListener(l0 l0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.e(l0Var);
        }
    }

    public void setOnCameraSizeChangedListener(m0 m0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.j1(m0Var);
        }
    }

    public void setOnLanSongSDKErrorListener(q0 q0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.f(q0Var);
        }
    }

    public void setOnPlayerDataOutListener(LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.k1(lSODataFormatType, lSODataSizeType, s0Var);
        }
    }

    public void setOnPreviewProgressListener(t0 t0Var) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.g(t0Var);
        }
    }

    public void setOnSlideListener(k0 k0Var) {
        this.onSlideListener = k0Var;
    }

    public void setPlayOutDataAngle(int i) {
        n1 n1Var = this.render;
        if (n1Var != null) {
            n1Var.l1(i);
        }
    }

    public void setTouchEnable(boolean z) {
        this.isEnableTouch = z;
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public boolean start() {
        super.start();
        if (isCameraOpened) {
            s.f(getClass().getName() + "  start error. is opened...");
            return true;
        }
        this.render.b1(this.frontCamera);
        if (this.render != null) {
            if (!this.disablePreview && getSurfaceTexture() != null) {
                this.render.W0(getSurfaceTexture(), getViewWidth(), getViewHeight());
            } else {
                s.f(getClass().getName() + "not set setDisplaySurface.");
            }
            boolean n1 = this.render.n1();
            isCameraOpened = n1;
            if (!n1) {
                s.d(getClass().getName() + " open error.\n");
            } else {
                s.f(getClass().getName() + " start preview...");
            }
        }
        return isCameraOpened;
    }

    public void startRecord(boolean z, u0 u0Var) {
        if (z && this.context.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            s.d("startRecord error. no audio Permission");
            if (u0Var != null) {
                u0Var.onError("startRecord error. no audio Permission");
                return;
            }
            return;
        }
        n1 n1Var = this.render;
        if (n1Var == null || !n1Var.s0() || this.render.r0()) {
            return;
        }
        this.render.o1(z, u0Var);
    }

    public void stopRecord() {
        n1 n1Var = this.render;
        if (n1Var == null || !n1Var.r0()) {
            return;
        }
        this.render.p1();
    }

    public LSOCameraLive(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.compWidth = 1080;
        this.compHeight = 1920;
        this.fullscreen = false;
        this.frontCamera = false;
        this.bgPath = null;
        this.disablePreview = false;
        this.lastProtectRect = null;
        this.isEnableTouch = true;
        this.x1 = 0.0f;
        this.x2 = 0.0f;
        this.y1 = 0.0f;
        this.y2 = 0.0f;
        this.isClickEvent = false;
        this.isSlideEvent = false;
        this.isZoomEvent = false;
        this.disableZoom = false;
        this.context = context;
    }

    public LSOCameraLive(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.compWidth = 1080;
        this.compHeight = 1920;
        this.fullscreen = false;
        this.frontCamera = false;
        this.bgPath = null;
        this.disablePreview = false;
        this.lastProtectRect = null;
        this.isEnableTouch = true;
        this.x1 = 0.0f;
        this.x2 = 0.0f;
        this.y1 = 0.0f;
        this.y2 = 0.0f;
        this.isClickEvent = false;
        this.isSlideEvent = false;
        this.isZoomEvent = false;
        this.disableZoom = false;
        this.context = context;
    }

    public LSOCameraLive(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.compWidth = 1080;
        this.compHeight = 1920;
        this.fullscreen = false;
        this.frontCamera = false;
        this.bgPath = null;
        this.disablePreview = false;
        this.lastProtectRect = null;
        this.isEnableTouch = true;
        this.x1 = 0.0f;
        this.x2 = 0.0f;
        this.y1 = 0.0f;
        this.y2 = 0.0f;
        this.isClickEvent = false;
        this.isSlideEvent = false;
        this.isZoomEvent = false;
        this.disableZoom = false;
        this.context = context;
    }
}
