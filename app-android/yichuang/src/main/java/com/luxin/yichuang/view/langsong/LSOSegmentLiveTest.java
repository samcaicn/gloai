package com.luxin.yichuang.view.langsong;

import android.content.Context;
import android.hardware.Camera;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import com.LanSongSDK.box.LSOCopyNodeType;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.lansosdk.box.LSOFrameLayout;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.zb.ZbSettingConfig;
import glide.a_.c_.a1;
import glide.a_.c_.d0;
import glide.a_.c_.e0;
import glide.a_.c_.i0;
import glide.a_.c_.l0;
import glide.a_.c_.m0;
import glide.a_.c_.m1;
import glide.a_.c_.n0;
import glide.a_.c_.n1;
import glide.a_.c_.o;
import glide.a_.c_.q0;
import glide.a_.c_.r0;
import glide.a_.c_.s;
import glide.a_.c_.s0;
import glide.a_.c_.u0;
import glide.a_.c_.v0;
import glide.a_.c_.x0;
import glide.w_.a.m.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOSegmentLiveTest extends LSOFrameLayout implements GestureDetector.OnGestureListener {
    public static boolean m;
    public final int a;
    public int b;
    public final GestureDetector c;
    public n1 d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public n0 f241f;
    public boolean g;
    public String h;
    public Timer i;
    public boolean j;
    public boolean k;
    public g l;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements a1 {
        public a() {
        }

        public void onTextureUpdate(int i, int i2) {
            if (LSOSegmentLiveTest.this.d == null) {
                glide.w_.a.m.a.a("_onCreateFullScreen:getHeight():" + LSOSegmentLiveTest.this.getHeight());
                LSOSegmentLiveTest.this.d = new n1(LSOSegmentLiveTest.this.getContext(), LSOSegmentLiveTest.this.getWidth(), LSOSegmentLiveTest.this.b);
            }
            LSOSegmentLiveTest.this.f241f.onCreate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements a1 {
        public b() {
        }

        public void onTextureUpdate(int i, int i2) {
            if (LSOSegmentLiveTest.this.d != null) {
                glide.w_.a.m.a.a("onPause_onTextureUpdate:getViewHeight():" + LSOSegmentLiveTest.this.getViewHeight());
                LSOSegmentLiveTest.this.d.m1(LSOSegmentLiveTest.this.a, LSOSegmentLiveTest.this.b, LSOSegmentLiveTest.this.getSurfaceTexture(), LSOSegmentLiveTest.this.getViewWidth(), LSOSegmentLiveTest.this.b);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends TimerTask {
        public final /* synthetic */ e0 a;
        public final /* synthetic */ o b;

        public c(e0 e0Var, o oVar) {
            this.a = e0Var;
            this.b = oVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            e0 e0Var = this.a;
            if (e0Var != null) {
                e0Var.a(this.b);
            }
            LSOSegmentLiveTest.this.i = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TimerTask {
        public final /* synthetic */ String a;
        public final /* synthetic */ e0 b;

        public d(String str, e0 e0Var) {
            this.a = str;
            this.b = e0Var;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LSOSegmentLiveTest.this.d.Q0(this.a, this.b);
            LSOSegmentLiveTest.this.i = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends TimerTask {
        public final /* synthetic */ String a;
        public final /* synthetic */ float b;
        public final /* synthetic */ AudioAttributes c;
        public final /* synthetic */ e0 d;

        public e(String str, float f2, AudioAttributes audioAttributes, e0 e0Var) {
            this.a = str;
            this.b = f2;
            this.c = audioAttributes;
            this.d = e0Var;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            LSOSegmentLiveTest.this.d.S0(this.a, this.b, this.c, true, this.d);
            LSOSegmentLiveTest.this.i = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface g {
        void a(int i);
    }

    public LSOSegmentLiveTest(Context context) {
        this(context, null);
    }

    public LSOSegmentLiveTest(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LSOSegmentLiveTest(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = glide.w_.a.m.c.y();
        this.b = glide.w_.a.m.c.x();
        this.g = false;
        this.h = null;
        this.j = true;
        this.k = true;
        this.c = new GestureDetector(getContext(), this);
    }

    public static boolean fileExist(String str) {
        return str != null && new File(str).exists();
    }

    public static String getFileSuffix(String str) {
        int lastIndexOf;
        return (str != null && (lastIndexOf = str.lastIndexOf(46)) > -1) ? str.substring(lastIndexOf + 1) : "";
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
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return false;
    }

    public void addForeGroundLayer(d0 d0Var) {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.d.F(d0Var);
    }

    public void changeCamera() {
        if (this.d == null || !isSupportFrontCamera()) {
            return;
        }
        this.g = !this.g;
        this.d.N();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        LSOLayerTouchViewCustom lSOLayerTouchViewCustom = null;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof LSOLayerTouchViewCustom) {
                lSOLayerTouchViewCustom = (LSOLayerTouchViewCustom) getChildAt(i);
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = true;
        } else if (action == 5) {
            this.e = false;
        }
        if (motionEvent.getPointerCount() > 1) {
            this.e = false;
        }
        if (lSOLayerTouchViewCustom != null && !lSOLayerTouchViewCustom.h0() && this.e) {
            this.c.onTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public LSOAIMattingType getAIMattingType() {
        n1 n1Var = this.d;
        return n1Var != null ? n1Var.a0() : LSOAIMattingType.NONE;
    }

    public o getBackGroundLayer() {
        n1 n1Var = this.d;
        if (n1Var != null) {
            return n1Var.b0();
        }
        return null;
    }

    public String getBackGroundPath() {
        return this.h;
    }

    public Camera getCamera() {
        n1 n1Var = this.d;
        if (n1Var != null) {
            return n1Var.c0();
        }
        return null;
    }

    public m1 getCameraLayer() {
        n1 n1Var = this.d;
        if (n1Var != null) {
            return n1Var.d0();
        }
        return null;
    }

    public LSOCameraSizeType getCameraSize() {
        n1 n1Var = this.d;
        return n1Var != null ? n1Var.e0() : LSOCameraSizeType.TYPE_1080P;
    }

    public LSOGreenMattingType getGreenMattingType() {
        n1 n1Var = this.d;
        return n1Var != null ? n1Var.f0() : LSOGreenMattingType.NONE;
    }

    public MediaPlayer getMediaPlayer() {
        n1 n1Var = this.d;
        if (n1Var != null) {
            return n1Var.g0();
        }
        return null;
    }

    public List<m1> getOverLayerList() {
        return this.d != null ? new ArrayList(this.d.h0()) : new ArrayList();
    }

    public m1 getTouchPointLayer(float f2, float f3) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            return n1Var.j0(f2, f3);
        }
        return null;
    }

    public void h(m1 m1Var, LSOCopyNodeType lSOCopyNodeType, d0 d0Var) {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.d.P(m1Var, lSOCopyNodeType, d0Var);
    }

    public void i() {
        j();
        m = false;
        this.h = null;
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.M();
            this.d = null;
        }
    }

    public boolean isBackGroundAdding() {
        n1 n1Var = this.d;
        return n1Var != null && n1Var.o0();
    }

    public final boolean isBitmapSuffix(String str) {
        return "jpg".equalsIgnoreCase(str) || "JPEG".equalsIgnoreCase(str) || "png".equalsIgnoreCase(str) || "heic".equalsIgnoreCase(str);
    }

    public boolean isFrontCamera() {
        return this.g;
    }

    public boolean isRunning() {
        n1 n1Var = this.d;
        return n1Var != null && n1Var.s0();
    }

    public final void j() {
        Timer timer = this.i;
        if (timer != null) {
            timer.cancel();
            this.i = null;
        }
    }

    public void k() {
        this.b = glide.r_.a.g.a.b;
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.c();
            this.d = null;
            m = false;
        }
    }

    public void l() {
        this.b = glide.w_.a.m.c.x();
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.c();
            this.d = null;
            m = false;
        }
    }

    public boolean m(ZbSettingConfig zbSettingConfig) {
        super.start();
        if (m) {
            s.c("LSOCamera  start error. is opened...");
            return true;
        }
        if (getSurfaceTexture() != null) {
            this.d.b1(this.g);
            if (this.d != null) {
                glide.w_.a.m.a.a("start:getViewHeight():" + getViewHeight());
                this.d.W0(getSurfaceTexture(), getViewWidth(), this.b);
                boolean n1 = this.d.n1();
                m = n1;
                if (n1) {
                    s.c("LSOCameraLive start preview...");
                } else {
                    s.d("open LSOCamera error.\n");
                }
            }
        } else {
            s.k("mSurfaceTexture error.");
        }
        return m;
    }

    public void onCreateFullScreen(n0 n0Var) {
        if (!isTextureAvailable() || n0Var == null) {
            this.f241f = n0Var;
            setOnTextureAvailableListener(new a());
            return;
        }
        if (this.d == null) {
            glide.w_.a.m.a.a("isTextureAvailable() && listener != null_onCreateFullScreen:getHeight():" + getHeight());
            this.d = new n1(getContext(), getWidth(), this.b);
        }
        n0Var.onCreate();
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onDestroy() {
        super.onDestroy();
        i();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        if (this.l != null) {
            boolean z = Math.abs(motionEvent.getX() - motionEvent2.getX()) > Math.abs(motionEvent.getY() - motionEvent2.getY());
            float f4 = 60;
            if (motionEvent.getX() - motionEvent2.getX() > f4 && z) {
                this.l.a(2);
            }
            if (motionEvent2.getX() - motionEvent.getX() > f4 && z) {
                this.l.a(3);
            }
            if (motionEvent.getY() - motionEvent2.getY() > f4 && !z && motionEvent.getY() < glide.w_.a.m.c.x() - glide.w_.a.m.c.i(60.0f)) {
                this.l.a(0);
            }
            if (motionEvent2.getY() - motionEvent.getY() > f4 && !z && motionEvent.getY() > glide.w_.a.m.c.i(60.0f)) {
                this.l.a(1);
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onPause() {
        super.onPause();
        setOnTextureAvailableListener(new b());
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.F0(true);
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void onResumeAsync(x0 x0Var) {
        super.onResumeAsync(x0Var);
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.F0(false);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public boolean onTextureViewTouchEvent(MotionEvent motionEvent) {
        if (!this.k) {
            return false;
        }
        super.onTextureViewTouchEvent(motionEvent);
        return onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.c.onTouchEvent(motionEvent);
        return true;
    }

    public void releaseLayer(m1 m1Var, v0 v0Var) {
        n1 n1Var = this.d;
        if (n1Var != null && n1Var.s0()) {
            this.d.J0(m1Var, v0Var);
        } else if (v0Var != null) {
            v0Var.onError("releaseLayer error. render is null or not running");
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void sendOnCreateListener() {
        super.sendOnCreateListener();
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.m1(this.a, this.b, getSurfaceTexture(), getViewWidth(), this.b);
        }
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public void sendOnResumeListener() {
        super.sendOnResumeListener();
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.m1(this.a, this.b, getSurfaceTexture(), getViewWidth(), this.b);
        }
    }

    public void setAIMattingType(LSOAIMattingType lSOAIMattingType) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.M0(lSOAIMattingType);
        } else {
            s.d("setAIMattingType error. render is null");
        }
    }

    public void setBackGroundPath(o oVar, boolean z, String str, float f2, List<PendantCustomEntity> list, e0 e0Var) {
        long j;
        long j2;
        float f3;
        float f4;
        glide.w_.a.m.a.b("aaav", "setBackGroundPath：" + str);
        if (!fileExist(str)) {
            if (e0Var != null) {
                e0Var.onError("setBackGroundPath error. path is not exist. path" + str);
                return;
            }
            return;
        }
        Iterator<PendantCustomEntity> it = list.iterator();
        long j3 = 0;
        while (it.hasNext()) {
            float length = ((((float) new File(it.next().getPendantBgPath()).length()) * 1.0f) / 1024.0f) / 1024.0f;
            glide.w_.a.m.a.b("aaau", "挂件size:" + length);
            if (length > 30.0f) {
                f3 = (float) j3;
                f4 = 14.0f;
            } else {
                f3 = (float) j3;
                f4 = 16.0f;
            }
            j3 = f3 + (length * f4);
        }
        glide.w_.a.m.a.b("aaau", "挂件加载预估时间_loadGjPredictTime:" + j3);
        if (j3 > 1400) {
            j3 = 1400;
        }
        int size = list.size();
        if (size > 0 && j3 < 100) {
            j3 = 120;
        }
        if (z && oVar != null) {
            j();
            if (j3 > 1200) {
                j3 = 1200;
            }
            Timer timer = new Timer();
            this.i = timer;
            timer.schedule(new c(e0Var, oVar), j3);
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
            if (!isBitmapSuffix(getFileSuffix(str))) {
                float length2 = ((((float) new File(str).length()) * 1.0f) / 1024.0f) / 1024.0f;
                glide.w_.a.m.a.b("aaau", "切换背景视频文件大小:" + length2 + "MB，路径：" + str);
                long j4 = length2 * (length2 > 20.0f ? 4.0f : 5.0f);
                if (j4 <= 800) {
                    r17 = j4;
                }
                long j5 = j3 - r17;
                if (j5 <= 1000) {
                    r15 = j5;
                }
                if (r15 < 0) {
                    r15 = 0;
                }
                long j6 = size == 0 ? 0L : r15;
                if (this.j) {
                    this.j = false;
                    j = 0;
                } else {
                    j = j6;
                }
                glide.w_.a.m.a.b("aaau", "延时设置视频_delayedTime:" + j);
                this.h = str;
                AudioAttributes build = i.a("is_open_voice_alarm") ? new AudioAttributes.Builder().setUsage(4).setContentType(2).build() : null;
                if (j <= 0) {
                    this.d.S0(str, f2, build, true, e0Var);
                    return;
                }
                j();
                Timer timer2 = new Timer();
                this.i = timer2;
                timer2.schedule(new e(str, f2, build, e0Var), j);
                return;
            }
            try {
                float length3 = ((((float) new File(str).length()) * 1.0f) / 1024.0f) / 1024.0f;
                glide.w_.a.m.a.b("aaau", "切换背景图片文件大小:" + length3 + "MB，路径：" + str);
                long j7 = length3 * (length3 > 20.0f ? 6.0f : 7.0f);
                long j8 = j3 - (j7 <= 800 ? j7 : 800L);
                r15 = j8 <= 1000 ? j8 : 1000L;
                if (r15 < 0) {
                    r15 = 0;
                }
                if (size == 0) {
                    r15 = 0;
                }
                if (this.j) {
                    this.j = false;
                    j2 = 0;
                } else {
                    j2 = r15;
                }
                this.h = str;
                glide.w_.a.m.a.b("aaau", "延时设置图片_delayedTime:" + j2);
                if (j2 <= 0) {
                    this.d.Q0(str, e0Var);
                    return;
                }
                j();
                Timer timer3 = new Timer();
                this.i = timer3;
                timer3.schedule(new d(str, e0Var), j2);
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                s.d("setBackGroundPath error. input is:" + str);
                e0Var.onError("setBackGroundPath error. catch exception:" + Log.getStackTraceString(e));
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void setBackGroundPath(String str, float f2, e0 e0Var) {
        glide.w_.a.m.a.b("aaav", "setBackGroundPath：" + str);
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
            if (isBitmapSuffix(getFileSuffix(str))) {
                this.h = str;
                this.d.Q0(str, e0Var);
            } else {
                this.h = str;
                this.d.S0(str, f2, i.a("is_open_voice_alarm") ? new AudioAttributes.Builder().setUsage(4).setContentType(2).build() : null, true, e0Var);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            s.d("setBackGroundPath error. input is:" + str);
            e0Var.onError("setBackGroundPath error. catch exception:" + Log.getStackTraceString(e2));
        }
    }

    public void setBeautyLevel(float f2) {
    }

    public void setCameraFocusListener(f fVar) {
    }

    public void setCameraSize(LSOCameraSizeType lSOCameraSizeType) {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.d.T0(lSOCameraSizeType);
    }

    public void setFilter(glide.a_.b_.c cVar) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.X0(cVar);
        }
    }

    public void setFrameRate(int i) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.a1(i);
        }
    }

    public void setFrontCamera(boolean z) {
        if (isRunning()) {
            s.d("setFrontCamera error render have been setup .");
        } else {
            this.g = z;
        }
    }

    public void setGreenMattingProtectRect(float f2, float f3, float f4, float f5) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.c1(f2, f3, f4, f5);
        }
    }

    public void setGreenMattingType(LSOGreenMattingType lSOGreenMattingType) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.d1(lSOGreenMattingType);
        } else {
            s.d("setGreenMatting error. render is null");
        }
    }

    public void setLayerPosition(m1 m1Var, int i) {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.s0()) {
            return;
        }
        this.d.e1(m1Var, i);
    }

    public void setOnCameraChangedListener(i0 i0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.h1(i0Var);
        }
    }

    public void setOnCameraLayerTextureOutListener(r0 r0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.i1(r0Var);
        }
    }

    public void setOnCameraResumeErrorListener(l0 l0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.e(l0Var);
        }
    }

    public void setOnCameraSizeChangedListener(m0 m0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.j1(m0Var);
        }
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        GestureDetector gestureDetector = this.c;
        if (gestureDetector != null) {
            gestureDetector.setOnDoubleTapListener(onDoubleTapListener);
        }
    }

    public void setOnLanSongSDKErrorListener(q0 q0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.f(q0Var);
        }
    }

    public void setOnPlayerDataOutListener(LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.k1(lSODataFormatType, lSODataSizeType, s0Var);
        }
    }

    public void setOnScrollListener(g gVar) {
        this.l = gVar;
    }

    public void setOverLayList(List<m1> list) {
        n1 n1Var = this.d;
        if (n1Var != null) {
            n1Var.Z0(list);
        }
    }

    public void setTouchEnable(boolean z) {
        this.k = z;
    }

    @Override // com.lansosdk.box.LSOFrameLayout
    public boolean start() {
        super.start();
        if (m) {
            s.c("LSOCamera  start error. is opened...");
            return true;
        }
        if (getSurfaceTexture() != null) {
            this.d.b1(this.g);
            if (this.d != null) {
                glide.w_.a.m.a.a("start:getViewHeight():" + getViewHeight());
                this.d.W0(getSurfaceTexture(), getViewWidth(), this.b);
                boolean n1 = this.d.n1();
                m = n1;
                if (n1) {
                    s.c("LSOCameraLive start preview...");
                } else {
                    s.d("open LSOCamera error.\n");
                }
            }
        } else {
            s.k("mSurfaceTexture error.");
        }
        return m;
    }

    public void startRecord(boolean z, u0 u0Var) {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.s0() || this.d.r0()) {
            return;
        }
        this.d.o1(z, u0Var);
    }

    public void stopRecord() {
        n1 n1Var = this.d;
        if (n1Var == null || !n1Var.r0()) {
            return;
        }
        this.d.p1();
    }
}
