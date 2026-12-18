package com.luxin.yichuang.pop;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.faceunity.FURenderer;
import com.faceunity.fulivedemo.renderer.BaseCameraRenderer;
import com.faceunity.fulivedemo.ui.SwitchConfig;
import com.faceunity.fulivedemo.ui.control.BeautyControlView;
import com.faceunity.fulivedemo.utils.CameraUtils;
import com.faceunity.utils.Constant;
import com.faceunity.utils.FileUtils;
import com.luxin.yichuang.R;
import com.six.meishelibrary.ui.MsBeautyControlView;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.json.JSONException;
import org.json.JSONObject;
import razerdp.basepopup.BasePopupWindow;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BeautyPop extends BasePopupWindow {

    @BindView(2131362243)
    public FrameLayout flRoot;
    public MsBeautyControlView k;
    public BeautyControlView l;
    public FURenderer m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public f r;
    public boolean s;
    public boolean t;
    public int u;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements FURenderer.OnTrackingStatusChangedListener {
        public a(BeautyPop beautyPop) {
        }

        public void onTrackStatusChanged(int i, int i2) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements BeautyControlView.OnIsOpenMy {
        public b() {
        }

        public void isOpenMy(boolean z) {
            BeautyPop.this.q = z;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements BeautyControlView.onUseCourseListener {
        public c() {
        }

        public void onClick() {
            glide.r_.a.p.h0.a.b(BeautyPop.this.i(), "beauty_use_course");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d implements MsBeautyControlView.v {
        public d(BeautyPop beautyPop) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends Thread {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ Bitmap b;

        public e(boolean z, Bitmap bitmap) {
            this.a = z;
            this.b = bitmap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            String sb;
            String str;
            if (this.a) {
                String absolutePath = BeautyPop.this.i().getExternalFilesDir("rxTs").getAbsolutePath();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(absolutePath);
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append(System.currentTimeMillis());
                sb2.append(".png");
                sb = sb2.toString();
                str = BeautyPop.this.i0() + str2 + System.currentTimeMillis() + ".png";
                glide.w_.a.m.c.Q(this.b, sb);
                glide.w_.a.m.c.Q(this.b, str);
            } else {
                String absolutePath2 = BeautyPop.this.i().getExternalFilesDir("bg_file").getAbsolutePath();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(absolutePath2);
                String str3 = File.separator;
                sb3.append(str3);
                sb3.append(System.currentTimeMillis());
                sb3.append(".jpg");
                sb = sb3.toString();
                str = BeautyPop.this.i0() + str3 + System.currentTimeMillis() + ".jpg";
                glide.w_.a.m.c.O(this.b, sb);
                glide.w_.a.m.c.O(this.b, str);
            }
            if (BeautyPop.this.r != null) {
                BeautyPop.this.r.a(sb, str, this.a, BeautyPop.this.u);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface f {
        void a(String str, String str2, boolean z, int i);
    }

    public BeautyPop(Context context) {
        super(context);
        this.o = false;
        this.p = 0;
        W(80);
        P(true);
        T(true);
        Q(context.getResources().getColor(2131099961));
        l().setFocusable(false);
    }

    public View b() {
        View e2 = e(R.layout.pop_beauty);
        ButterKnife.bind(this, e2);
        if (glide.w_.a.b.b.l) {
            this.n = CameraUtils.getFrontCameraOrientation();
            j0();
            FURenderer build = new FURenderer.Builder(i()).maxFaces(4).inputImageOrientation(this.n).setExternalInputType(1).setOnTrackingStatusChangedListener(new a(this)).build();
            this.m = build;
            build.fuFaceProcessorSetMinFaceRatio(0.1f);
            BeautyControlView beautyControlView = new BeautyControlView(i());
            this.l = beautyControlView;
            beautyControlView.setOnFUControlListener(this.m);
            this.l.setOnIsOpenMy(new b());
            this.l.setOnUseCourseListener(new c());
            this.flRoot.addView(this.l);
        } else {
            MsBeautyControlView msBeautyControlView = new MsBeautyControlView(i());
            this.k = msBeautyControlView;
            msBeautyControlView.setOnUseCourseListener(new d(this));
            this.flRoot.addView(this.k);
        }
        return e2;
    }

    public void h0(int i, int i2, int i3) {
        if (this.s) {
            this.s = false;
            p0(i2, i3, i, true);
        }
        if (this.t) {
            this.t = false;
            p0(i2, i3, i, false);
        }
    }

    public String i0() {
        String str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/DCIM";
        if (Build.BRAND.equalsIgnoreCase("vivo") && !new File(str).exists()) {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/相机";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append(glide.w_.a.m.c.m());
        sb.append(str2);
        sb.append("人像替身");
        String sb2 = sb.toString();
        glide.w_.a.m.c.f(sb2);
        return sb2;
    }

    public final void j0() {
        File file = new File(Constant.EXTERNAL_FILE_PATH, "switch_config.json");
        if (file.exists()) {
            try {
                JSONObject jSONObject = new JSONObject(FileUtils.readStringFromFile(file));
                BaseCameraRenderer.ENABLE_DRAW_LANDMARKS = jSONObject.optInt("draw_landmarks", 0) == 1;
                SwitchConfig.ENABLE_LOAD_EXTERNAL_FILE_TO_EFFECT = jSONObject.optInt("sticker_import_file", 0) == 1;
                SwitchConfig.ENABLE_LOAD_EXTERNAL_FILE_TO_MAKEUP = jSONObject.optInt("makeup_import_file", 0) == 1;
                SwitchConfig.ENABLE_LOAD_EXTERNAL_FILE_TO_HAIR = jSONObject.optInt("hair_import_file", 0) == 1;
                SwitchConfig.ENABLE_LOAD_EXTERNAL_FILE_TO_BODY = jSONObject.optInt("body_import_file", 0) == 1;
                SwitchConfig.ENABLE_LOAD_EXTERNAL_FILE_TO_LIGHT_MAKEUP = jSONObject.optInt("light_makeup_import_file", 0) == 1;
                SwitchConfig.VIDEO_RECORD_DURATION = jSONObject.optInt("video_record_duration", 10000);
            } catch (IOException | JSONException unused) {
            }
        }
    }

    public void k0(int i, int i2) {
        FURenderer fURenderer = this.m;
        if (fURenderer == null) {
            return;
        }
        fURenderer.onCameraChange(i, i2);
        this.p = 0;
    }

    public void l0() {
        MsBeautyControlView msBeautyControlView = this.k;
        if (msBeautyControlView != null) {
            msBeautyControlView.g0();
        }
        BeautyControlView beautyControlView = this.l;
        if (beautyControlView != null) {
            beautyControlView.onResume();
        }
    }

    public void m0() {
        MsBeautyControlView msBeautyControlView = this.k;
        if (msBeautyControlView != null) {
            msBeautyControlView.h0();
        }
        BeautyControlView beautyControlView = this.l;
        if (beautyControlView != null) {
            beautyControlView.refreshVip();
        }
    }

    public void n0() {
        FURenderer fURenderer = this.m;
        if (fURenderer == null) {
            return;
        }
        this.o = false;
        fURenderer.onSurfaceDestroyed();
    }

    public int o0(int i, int i2, int i3) {
        FURenderer fURenderer;
        if (!this.q || (fURenderer = this.m) == null) {
            return i;
        }
        if (!this.o) {
            this.o = true;
            fURenderer.onSurfaceCreated();
            this.m.setBeautificationOn(true);
            k0(0, 90);
        }
        int i4 = this.p + 1;
        this.p = i4;
        if (i4 < 4) {
            this.m.setLanSongEvent(0);
        } else if (i4 > 5) {
            this.p = 5;
        }
        int onDrawFrame = this.m.onDrawFrame(i, i2, i3);
        if (this.s) {
            this.s = false;
            p0(i2, i3, onDrawFrame, true);
        }
        if (this.t) {
            this.t = false;
            p0(i2, i3, onDrawFrame, false);
        }
        return onDrawFrame;
    }

    @OnClick({R.id.tv_close, R.id.iv_help})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == 2131362526) {
            glide.r_.a.h.c.a(glide.r_.a.h.c.c);
        } else {
            if (id != 2131364615) {
                return;
            }
            f();
        }
    }

    public final void p0(int i, int i2, int i3, boolean z) {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr));
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        int i4 = iArr2[0];
        GLES20.glBindFramebuffer(36160, i4);
        int[] iArr3 = new int[1];
        GLES20.glGenRenderbuffers(1, iArr3, 0);
        int i5 = iArr3[0];
        GLES20.glBindRenderbuffer(36161, i5);
        GLES20.glRenderbufferStorage(36161, 33189, i, i2);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i3, 0);
        GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, i5);
        if (GLES20.glCheckFramebufferStatus(36160) != 36053) {
            glide.w_.a.m.a.b("aaat", "Framebuffer error");
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i * i2 * 4);
        allocateDirect.position(0);
        GLES20.glReadPixels(0, 0, i, i2, 6408, 5121, allocateDirect);
        allocateDirect.rewind();
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(allocateDirect);
        GLES20.glDeleteRenderbuffers(1, IntBuffer.wrap(iArr2));
        GLES20.glDeleteFramebuffers(1, IntBuffer.allocate(i4));
        GLES20.glBindFramebuffer(36160, iArr[0]);
        new e(z, createBitmap).start();
    }

    public void q0(String str) {
        BeautyControlView beautyControlView = this.l;
        if (beautyControlView != null) {
            beautyControlView.setAvtName(str);
        }
        MsBeautyControlView msBeautyControlView = this.k;
        if (msBeautyControlView != null) {
            msBeautyControlView.setAvtName(str);
        }
    }

    public void r0(f fVar) {
        this.r = fVar;
    }

    public void s0(boolean z, int i) {
        this.t = z;
        switch (i) {
            case 924:
                this.u = 1;
                return;
            case 925:
                this.u = 2;
                return;
            case 926:
                this.u = 3;
                return;
            case 927:
            default:
                return;
            case 928:
                this.u = 4;
                return;
        }
    }

    public Animation t() {
        return m(0.0f, 1.0f, 200);
    }

    public void t0(boolean z) {
        this.s = z;
    }

    public Animation x() {
        return m(1.0f, 0.0f, 200);
    }
}
