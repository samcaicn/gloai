package com.ss.android.videoshop.mediaview;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import com.ss.android.videoshop.entity.PlayEntity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface IVideoView {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface ISurfaceCallback {
        void onSurfaceChanged();

        void onSurfaceCreated();

        void onSurfaceDestroyed();
    }

    @Deprecated
    Bitmap getBitmap();

    @Deprecated
    Bitmap getBitmap(int i, int i2);

    @Deprecated
    Bitmap getBitmap(Bitmap bitmap);

    int getHeight();

    Surface getSurface();

    SurfaceHolder getSurfaceHolder();

    View getView();

    int getWidth();

    void setPlayEntity(PlayEntity playEntity);

    void setSurfaceCallback(ISurfaceCallback iSurfaceCallback);
}
