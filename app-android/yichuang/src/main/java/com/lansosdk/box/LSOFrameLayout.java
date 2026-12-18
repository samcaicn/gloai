package com.lansosdk.box;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import glide.a_.c_.a1;
import glide.a_.c_.b1;
import glide.a_.c_.n0;
import glide.a_.c_.s;
import glide.a_.c_.x0;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOFrameLayout extends FrameLayout {
    private int compHeight;
    private int compWidth;
    private boolean hasSendOnCreate;
    private int inputHeight;
    private int inputWidth;
    private boolean isLayoutOk;
    private boolean needResumeSend;
    private n0 onCreateListener;
    private b1 onLanSongSDKTextureUpdateListener;
    private x0 onResumeListener;
    private a1 onTextureAvailableListener;
    private boolean sizeReady;
    private SurfaceTexture surfaceTexture;
    private boolean textureAvailable;
    private LSOTextureView textureRenderView;
    private int viewHeight;
    private int viewWidth;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class SurfaceCallback implements TextureView.SurfaceTextureListener {
        private SurfaceCallback() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            LSOFrameLayout.this.surfaceTexture = surfaceTexture;
            LSOFrameLayout.this.viewWidth = i;
            LSOFrameLayout.this.viewHeight = i2;
            LSOFrameLayout lSOFrameLayout = LSOFrameLayout.this;
            lSOFrameLayout.textureAvailable = i > 0 && i2 > 0 && lSOFrameLayout.surfaceTexture != null;
            if (LSOFrameLayout.this.onTextureAvailableListener != null) {
                LSOFrameLayout.this.onTextureAvailableListener.onTextureUpdate(i, i2);
            } else {
                LSOFrameLayout.this.checkLayoutSize();
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            LSOFrameLayout.this.surfaceTexture = null;
            LSOFrameLayout.this.isLayoutOk = false;
            LSOFrameLayout.this.needResumeSend = true;
            LSOFrameLayout.this.textureAvailable = false;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            LSOFrameLayout.this.surfaceTexture = surfaceTexture;
            LSOFrameLayout.this.viewWidth = i;
            LSOFrameLayout.this.viewHeight = i2;
            LSOFrameLayout.this.checkLayoutSize();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            if (LSOFrameLayout.this.onLanSongSDKTextureUpdateListener != null) {
                LSOFrameLayout.this.onLanSongSDKTextureUpdateListener.a();
            }
        }
    }

    public LSOFrameLayout(Context context) {
        super(context);
        this.surfaceTexture = null;
        this.onResumeListener = null;
        this.onLanSongSDKTextureUpdateListener = null;
        this.isLayoutOk = false;
        this.textureAvailable = false;
        this.sizeReady = false;
        this.compWidth = 0;
        this.compHeight = 0;
        this.inputWidth = 0;
        this.inputHeight = 0;
        this.needResumeSend = false;
        this.hasSendOnCreate = false;
        initVideoView(context);
    }

    public LSOFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.surfaceTexture = null;
        this.onResumeListener = null;
        this.onLanSongSDKTextureUpdateListener = null;
        this.isLayoutOk = false;
        this.textureAvailable = false;
        this.sizeReady = false;
        this.compWidth = 0;
        this.compHeight = 0;
        this.inputWidth = 0;
        this.inputHeight = 0;
        this.needResumeSend = false;
        this.hasSendOnCreate = false;
        initVideoView(context);
    }

    public LSOFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.surfaceTexture = null;
        this.onResumeListener = null;
        this.onLanSongSDKTextureUpdateListener = null;
        this.isLayoutOk = false;
        this.textureAvailable = false;
        this.sizeReady = false;
        this.compWidth = 0;
        this.compHeight = 0;
        this.inputWidth = 0;
        this.inputHeight = 0;
        this.needResumeSend = false;
        this.hasSendOnCreate = false;
        initVideoView(context);
    }

    @TargetApi(21)
    public LSOFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.surfaceTexture = null;
        this.onResumeListener = null;
        this.onLanSongSDKTextureUpdateListener = null;
        this.isLayoutOk = false;
        this.textureAvailable = false;
        this.sizeReady = false;
        this.compWidth = 0;
        this.compHeight = 0;
        this.inputWidth = 0;
        this.inputHeight = 0;
        this.needResumeSend = false;
        this.hasSendOnCreate = false;
        initVideoView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLayoutSize() {
        float f2 = this.compWidth / this.compHeight;
        float f3 = this.viewWidth / this.viewHeight;
        if (f2 == f3) {
            if (!this.sizeReady) {
                sendOnCreateListener();
            }
            if (this.onResumeListener == null || !this.needResumeSend) {
                return;
            }
            sendOnResumeListener();
            return;
        }
        if (Math.abs(f2 - f3) * 1000.0f < 16.0f) {
            sendOnCreateListener();
            sendOnResumeListener();
            return;
        }
        this.textureRenderView.setVideoSize(this.compWidth, this.compHeight);
        this.textureRenderView.setVideoSampleAspectRatio(1, 1);
        s.f("checkLayoutSize no  right, Do not re-layout, return listener directly. Maybe cause picture distortion..");
        sendOnCreateListener();
        sendOnResumeListener();
    }

    private void initVideoView(Context context) {
        setTextureView();
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
    }

    private static int make16Next(int i) {
        return i % 16 == 0 ? i : ((int) ((i / 16.0f) + 1.0f)) * 16;
    }

    private static int make4Next(int i) {
        return i % 16 == 0 ? i : ((int) ((i / 16.0f) + 1.0f)) * 16;
    }

    private void setTextureView() {
        LSOTextureView lSOTextureView = new LSOTextureView(getContext());
        this.textureRenderView = lSOTextureView;
        lSOTextureView.setSurfaceTextureListener(new SurfaceCallback());
        this.textureRenderView.setDisplayRatio(0);
        this.textureRenderView.setOpaque(false);
        View view = this.textureRenderView.getView();
        view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        addView(view);
        this.textureRenderView.setVideoRotation(0);
        this.textureRenderView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lansosdk.box.LSOFrameLayout.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return LSOFrameLayout.this.onTextureViewTouchEvent(motionEvent);
            }
        });
    }

    public int getCompHeight() {
        return this.compHeight;
    }

    public int getCompWidth() {
        return this.compWidth;
    }

    public int getInputCompHeight() {
        return this.inputHeight;
    }

    public int getInputCompWidth() {
        return this.inputWidth;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public int getViewHeight() {
        return this.viewHeight;
    }

    public int getViewWidth() {
        return this.viewWidth;
    }

    public boolean isLayoutValid() {
        return this.isLayoutOk;
    }

    public boolean isTextureAvailable() {
        return this.textureAvailable;
    }

    public void onDestroy() {
        s.f(getClass().getName() + " onDestroy...");
    }

    public void onPause() {
        s.f(getClass().getName() + " onPause...");
        this.needResumeSend = true;
        this.hasSendOnCreate = true;
    }

    public void onResumeAsync(x0 x0Var) {
        int i;
        int i2;
        int i3;
        s.f(getClass().getName() + " onResume..");
        this.onResumeListener = x0Var;
        if (this.surfaceTexture == null) {
            if (this.hasSendOnCreate) {
                sendOnResumeListener();
                return;
            } else {
                s.f("onResumeAsync ... not work.  hasSendOnCreate=false");
                return;
            }
        }
        int i4 = this.viewHeight;
        if (i4 <= 0 || (i = this.viewWidth) <= 0 || (i2 = this.compWidth) <= 0 || (i3 = this.compHeight) <= 0) {
            return;
        }
        float f2 = i2 / i3;
        float f3 = i / i4;
        if (f2 == f3) {
            this.isLayoutOk = true;
            sendOnResumeListener();
        } else if (Math.abs(f2 - f3) * 1000.0f < 16.0f) {
            this.isLayoutOk = true;
            sendOnResumeListener();
        } else {
            this.textureRenderView.setVideoSize(this.compWidth, this.compHeight);
            this.textureRenderView.setVideoSampleAspectRatio(1, 1);
            s.f("setOnViewAvailable layout again...");
            requestLayout();
        }
    }

    public boolean onTextureViewTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void sendOnCreateListener() {
        this.isLayoutOk = true;
        this.needResumeSend = false;
        this.sizeReady = true;
        if (this.onCreateListener != null) {
            s.f(getClass().getName() + " sendOnCreateListener... ");
            this.hasSendOnCreate = true;
            post(new Runnable() { // from class: com.lansosdk.box.LSOFrameLayout.2
                @Override // java.lang.Runnable
                public void run() {
                    if (LSOFrameLayout.this.onCreateListener == null) {
                        s.d("onCreateListener is null. error.");
                    } else {
                        LSOFrameLayout.this.onCreateListener.onCreate();
                        LSOFrameLayout.this.onCreateListener = null;
                    }
                }
            });
        }
    }

    public void sendOnResumeListener() {
        if (this.onResumeListener == null || !this.needResumeSend) {
            return;
        }
        s.f(getClass().getName() + " sendOnResumeListener... ");
        this.onResumeListener.onResume();
    }

    public void setOnLanSongSDKTextureUpdateListener(b1 b1Var) {
        this.onLanSongSDKTextureUpdateListener = b1Var;
    }

    public void setOnTextureAvailableListener(a1 a1Var) {
        this.onTextureAvailableListener = a1Var;
    }

    public void setPlayerSizeAsync(int i, int i2, n0 n0Var) {
        int i3;
        int i4;
        this.inputWidth = i;
        this.inputHeight = i2;
        this.sizeReady = false;
        this.compWidth = make16Next(i);
        this.compHeight = make16Next(this.inputHeight);
        this.onCreateListener = n0Var;
        int i5 = this.inputWidth;
        if (i5 == 0 || (i3 = this.inputHeight) == 0) {
            return;
        }
        int i6 = this.viewWidth;
        if (i6 == 0 || (i4 = this.viewHeight) == 0) {
            this.textureRenderView.setVideoSize(i5, i3);
            this.textureRenderView.setVideoSampleAspectRatio(1, 1);
        } else {
            float f2 = i5 / i3;
            float f3 = i6 / i4;
            if (f2 == f3) {
                sendOnCreateListener();
            } else if (Math.abs(f2 - f3) * 1000.0f < 16.0f) {
                sendOnCreateListener();
            } else {
                LSOTextureView lSOTextureView = this.textureRenderView;
                if (lSOTextureView != null) {
                    lSOTextureView.setVideoSize(this.inputWidth, this.inputHeight);
                    this.textureRenderView.setVideoSampleAspectRatio(1, 1);
                }
            }
        }
        requestLayout();
    }

    public boolean start() {
        this.onCreateListener = null;
        this.onResumeListener = null;
        return true;
    }
}
