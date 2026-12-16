package com.lansosdk.box;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import f.a.c.e0;
import f.a.c.f0;
import f.a.c.g0;
import f.a.c.h0;
import f.a.c.o;
import f.a.c.p;
import f.a.c.q0;
import f.a.c.r;
import f.a.c.s;
import f.a.c.s0;
import f.a.c.t0;
import f.a.c.v0;
import f.a.c.w0;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOLayerRender {
    private int compHeight;
    private int compWidth;
    private r render;

    public LSOLayerRender(Context context, int i, int i2) {
        this.render = new r(context, i, i2);
        this.compWidth = i;
        this.compHeight = i2;
    }

    private boolean fileExist(String str) {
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

    private boolean isVideoSuffix(String str) {
        return "mp4".equalsIgnoreCase(str) || "mov".equalsIgnoreCase(str);
    }

    public void addBitmapLayer(String str, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0() && str != null) {
            this.render.p(str, false, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("addBitmapLayer Error.");
        }
    }

    public void addCopyLayer(o oVar, boolean z, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.q(oVar, z, e0Var);
        } else if (e0Var != null) {
            if (this.render != null) {
                e0Var.onError("copySurfaceLayer error. render is not run. must be called after running");
            } else {
                e0Var.onError("copySurfaceLayer error. render is null");
            }
        }
    }

    public void addGifLayer(String str, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.t(str, e0Var);
        } else {
            e0Var.onError("render is null or isRunning is false");
        }
    }

    public void addGreenFileLayer(String str, e0 e0Var) {
        r rVar = this.render;
        if (rVar == null || !rVar.b0()) {
            return;
        }
        this.render.u(str, e0Var);
    }

    public void addLayerDisplayView(SurfaceTexture surfaceTexture, int i, int i2, List<o> list, p pVar) {
        r rVar = this.render;
        if (rVar == null || surfaceTexture == null) {
            return;
        }
        rVar.r(surfaceTexture, i, i2, list, pVar);
    }

    public void addNv12Layer(int i, int i2, int i3, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.v(i, i2, i3, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("addNv12Layer error. render is null. or not running...");
        }
    }

    public void addNv21Layer(int i, int i2, int i3, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.w(i, i2, i3, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("addNv21Layer error. render is null. or not running...");
        }
    }

    public void addRGBALayer(int i, int i2, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0() && i > 0 && i2 > 0) {
            this.render.x(i, i2, e0Var);
            return;
        }
        if (e0Var != null) {
            e0Var.onError("addRGBALayer error.maybe  not running or width or height not 4x. set is :" + i + " x " + i2);
        }
    }

    public void addSurfaceLayer(int i, int i2, f0 f0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.z(i, i2, f0Var);
        } else if (f0Var != null) {
            s.d("addSurfaceLayer error, 先调用start()开启容器, 然后才可以执行add操作.");
            f0Var.d("addSurfaceLayer error, 先调用start()开启容器, 然后才可以执行add操作.");
        }
    }

    public void addVideoLayer(String str, e0 e0Var) {
        r rVar = this.render;
        if (rVar == null || !rVar.b0()) {
            return;
        }
        this.render.A(str, e0Var);
    }

    public void addYuv420Layer(int i, int i2, int i3, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.B(i, i2, i3, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("addYuv420Layer error. render is null. or not running...");
        }
    }

    public void forceRenderOnlyWindows() {
        r rVar = this.render;
        if (rVar != null) {
            rVar.O();
        }
    }

    public o getBackGroundLayer() {
        r rVar = this.render;
        if (rVar != null) {
            return rVar.R();
        }
        return null;
    }

    public int getCompHeight() {
        return this.compHeight;
    }

    public int getCompWidth() {
        return this.compWidth;
    }

    public long getConvertOneFrameTimeMs() {
        r rVar = this.render;
        if (rVar != null) {
            return rVar.S();
        }
        return 0L;
    }

    public long getRenderOneFrameTimeMs() {
        r rVar = this.render;
        if (rVar != null) {
            return rVar.T();
        }
        return 0L;
    }

    public o getTouchPointLayer(float f2, float f3) {
        r rVar = this.render;
        if (rVar != null) {
            return rVar.U(f2, f3);
        }
        return null;
    }

    public boolean isBackGroundAdding() {
        r rVar = this.render;
        return rVar != null && rVar.Z();
    }

    public boolean isContainDisplayView(SurfaceTexture surfaceTexture) {
        r rVar = this.render;
        return rVar != null && rVar.a0(surfaceTexture);
    }

    public boolean isRunning() {
        r rVar = this.render;
        return rVar != null && rVar.b0();
    }

    public void release() {
        r rVar = this.render;
        if (rVar != null) {
            rVar.m0();
            this.render = null;
        }
    }

    public void releaseLayer(o oVar, v0 v0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0() && oVar != null) {
            this.render.n0(oVar, v0Var);
        } else if (v0Var != null) {
            v0Var.onError("releaseLayer error. layer is :" + oVar);
        }
    }

    public void removeLayerDisplayView(SurfaceTexture surfaceTexture) {
        r rVar = this.render;
        if (rVar == null || surfaceTexture == null) {
            return;
        }
        rVar.o0(surfaceTexture);
    }

    public void requestRender() {
        r rVar = this.render;
        if (rVar != null) {
            rVar.p0();
        }
    }

    public void resetPreviewTempSize() {
        r rVar = this.render;
        if (rVar != null) {
            rVar.q0();
        }
    }

    public void setBackGroundBitmap(Bitmap bitmap, e0 e0Var) {
        if (isRunning()) {
            this.render.r0(bitmap, e0Var);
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
                this.render.s0(str, e0Var);
            } else if (isGifSuffix(fileSuffix)) {
                this.render.t0(str, e0Var);
            } else {
                this.render.u0(str, f2, true, e0Var);
            }
        } catch (Exception e) {
            e.printStackTrace();
            s.d("setBackGroundPath error. input is:" + str);
            e0Var.onError("setBackGroundPath error. catch exception:" + Log.getStackTraceString(e));
        }
    }

    public void setBackGroundVideoPath(String str, float f2, boolean z, e0 e0Var) {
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
            this.render.u0(str, f2, z, e0Var);
        } catch (Exception e) {
            e.printStackTrace();
            s.d("setBackGroundPath error. input is:" + str);
            e0Var.onError("setBackGroundPath error. catch exception:" + Log.getStackTraceString(e));
        }
    }

    public void setOnAfterOneFrameListener(g0 g0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.v0(g0Var);
        }
    }

    public void setOnBeforeOneFrameListener(h0 h0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.w0(h0Var);
        }
    }

    public void setOnLanSongSDKErrorListener(q0 q0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.x0(q0Var);
        }
    }

    public void setOnPlayerDataOutListener(LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.y0(lSODataFormatType, lSODataSizeType, s0Var);
        }
    }

    public void setOnPlayerOutLayers(List<o> list) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.z0(list);
        }
    }

    public void setOnPreviewProgressListener(t0 t0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.A0(t0Var);
        }
    }

    public void setOnRenderTextureOutListener(LSODataSizeType lSODataSizeType, w0 w0Var) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.B0(lSODataSizeType, w0Var);
        }
    }

    public void setPlayOutDataAngle(int i) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.C0(i);
        }
    }

    public void setPreviewTempSize(int i, int i2) {
        r rVar = this.render;
        if (rVar != null) {
            rVar.D0(i, i2);
        }
    }

    public boolean start() {
        r rVar = this.render;
        if (rVar != null && rVar.E0()) {
            s.f(getClass().getName() + " start preview success.");
            return true;
        }
        s.d(getClass().getName() + " start preview..ERROR..");
        return false;
    }

    public void updateLayerDisplayView(SurfaceTexture surfaceTexture, List<o> list) {
        r rVar = this.render;
        if (rVar == null || surfaceTexture == null) {
            return;
        }
        rVar.F0(surfaceTexture, list);
    }

    public void addLayerDisplayView(Surface surface, int i, int i2, List<o> list, p pVar) {
        r rVar = this.render;
        if (rVar == null || surface == null) {
            return;
        }
        rVar.s(surface, i, i2, list, pVar);
    }

    public void addBitmapLayer(Bitmap bitmap, e0 e0Var) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            this.render.o(bitmap, e0Var);
        } else if (e0Var != null) {
            e0Var.onError("add BitmapLayer from bmp error. running is no.");
        }
    }

    @Deprecated
    public o addSurfaceLayer(int i, int i2) {
        r rVar = this.render;
        if (rVar != null && rVar.b0()) {
            return this.render.y(i, i2);
        }
        s.d("addSurfaceLayer error, 先调用start()开启容器, 然后才可以执行add操作.");
        return null;
    }
}
