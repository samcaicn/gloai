package com.bytedance.android.livesdkapi.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.livesdkapi.model.StrictMeasureData;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRenderView {
    public static final int CENTER_CROP = 2;
    public static final int CENTER_INSIDE = 0;
    public static final int FILL_PARENT = 1;
    public static final int FIT_WIDTH = 3;
    public static final int STRICT = 4;

    /* renamed from: com.bytedance.android.livesdkapi.view.IRenderView$-CC, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final /* synthetic */ class CC {
        public static void $default$setStrictMeasureData(IRenderView iRenderView, StrictMeasureData strictMeasureData) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface LayoutListener {
        void onLayoutReady(int i, int i2, int i3, int i4);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface MeasureListener {
        void onMeasureReady(int i, int i2, int i3, int i4);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface VisibilityChangeListener {
        void onVisibilityChange(View view, int i);
    }

    void addRenderViewMeasureListener(MeasureListener measureListener);

    Bitmap getBitmap();

    Context getContext();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    ViewParent getParent();

    int getScaleType();

    View getSelfView();

    SurfaceHolder getSurfaceHolder();

    SurfaceTexture getSurfaceTexture();

    int getVisibility();

    int getWidth();

    void removeRenderViewMeasureListener(MeasureListener measureListener);

    void reset();

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setPlayerLogger(IPlayerLogger iPlayerLogger);

    void setScaleType(int i);

    void setStrictMeasureData(StrictMeasureData strictMeasureData);

    void setVideoSize(int i, int i2);

    void setVisibility(int i);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum RenderViewType {
        TEXTURE_VIEW,
        SURFACE_VIEW,
        KEEP_TEXTURE_RENDER_VIEW;

        public static RenderViewType valueOf(String str) {
            return (RenderViewType) ZeusTransformUtils.preCheckCast(Enum.valueOf(RenderViewType.class, str), RenderViewType.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }
}
