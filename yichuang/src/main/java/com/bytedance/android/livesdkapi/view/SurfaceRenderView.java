package com.bytedance.android.livesdkapi.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.StrictMeasureData;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SurfaceRenderView extends SurfaceView implements IRenderView {
    private final float DEFAULT_RESOLUTION;
    private boolean foldScreenAdapter;
    private Set<IRenderView.LayoutListener> mLayoutListenerSet;
    private Set<IRenderView.MeasureListener> mMeasureListenerSet;
    private int mVideoHeight;
    private int mVideoWidth;
    private Set<IRenderView.VisibilityChangeListener> mVisibilityChangeListenerSet;
    private IPlayerLogger playerLogger;
    private StrictMeasureData strictMeasureData;
    private int textureLayout;

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public Bitmap getBitmap() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public View getSelfView() {
        return this;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceTexture getSurfaceTexture() {
        return null;
    }

    public SurfaceRenderView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.textureLayout = 2;
        this.DEFAULT_RESOLUTION = 1.7777778f;
        this.mMeasureListenerSet = new HashSet();
        this.mLayoutListenerSet = new HashSet();
        this.foldScreenAdapter = false;
        this.mVisibilityChangeListenerSet = new HashSet();
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.textureLayout = 2;
        this.DEFAULT_RESOLUTION = 1.7777778f;
        this.mMeasureListenerSet = new HashSet();
        this.mLayoutListenerSet = new HashSet();
        this.foldScreenAdapter = false;
        this.mVisibilityChangeListenerSet = new HashSet();
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        this.textureLayout = 2;
        this.DEFAULT_RESOLUTION = 1.7777778f;
        this.mMeasureListenerSet = new HashSet();
        this.mLayoutListenerSet = new HashSet();
        this.foldScreenAdapter = false;
        this.mVisibilityChangeListenerSet = new HashSet();
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, int i, int i2) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2);
        this.textureLayout = 2;
        this.DEFAULT_RESOLUTION = 1.7777778f;
        this.mMeasureListenerSet = new HashSet();
        this.mLayoutListenerSet = new HashSet();
        this.foldScreenAdapter = false;
        this.mVisibilityChangeListenerSet = new HashSet();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        float f;
        int i3;
        int i4;
        int i5;
        StrictMeasureData strictMeasureData;
        int suggestedMinimumWidth = getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight();
        int suggestedMinimumHeight = getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            suggestedMinimumWidth = size;
        } else if (mode == Integer.MIN_VALUE) {
            suggestedMinimumWidth = Math.min(suggestedMinimumWidth, size);
        }
        if (mode2 == 1073741824) {
            suggestedMinimumHeight = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            suggestedMinimumHeight = Math.min(suggestedMinimumHeight, size2);
        }
        int i6 = this.textureLayout;
        if (i6 == 2 || (i4 = this.mVideoWidth) == 0 || (i5 = this.mVideoHeight) == 0) {
            float f2 = suggestedMinimumHeight;
            float f3 = suggestedMinimumWidth;
            float f4 = f2 / f3;
            int i7 = this.mVideoWidth;
            if (i7 == 0 || (i3 = this.mVideoHeight) == 0) {
                f = 1.7777778f;
                i7 = 9;
                i3 = 16;
            } else {
                f = i3 / i7;
            }
            if (f > f4) {
                suggestedMinimumHeight = (int) (i3 * ((f3 * 1.0f) / i7));
            } else {
                suggestedMinimumWidth = (int) (i7 * ((f2 * 1.0f) / i3));
            }
        } else if (i6 != 1) {
            if (i6 == 0) {
                int i8 = (int) (i5 * ((suggestedMinimumWidth * 1.0f) / i4));
                boolean z = i5 > i4;
                if (i8 <= suggestedMinimumHeight || (this.foldScreenAdapter && !z && isPortraitOrientation())) {
                    suggestedMinimumHeight = i8;
                } else {
                    suggestedMinimumWidth = (int) (this.mVideoWidth * ((suggestedMinimumHeight * 1.0f) / this.mVideoHeight));
                }
            } else if (i6 == 3) {
                suggestedMinimumHeight = (int) (i5 * ((suggestedMinimumWidth * 1.0f) / i4));
            } else if (i6 != 4 || (strictMeasureData = this.strictMeasureData) == null) {
                suggestedMinimumWidth = 0;
                suggestedMinimumHeight = 0;
            } else {
                suggestedMinimumWidth = strictMeasureData.getWidth();
                suggestedMinimumHeight = strictMeasureData.getHeight();
            }
        }
        logPlayer("SurfaceRenderView onMeasure width:" + suggestedMinimumWidth + " height:" + suggestedMinimumHeight + " ; widthMode : " + mode + " heightMode : " + mode2);
        Iterator<IRenderView.MeasureListener> it = this.mMeasureListenerSet.iterator();
        while (it.hasNext()) {
            ((IRenderView.MeasureListener) ZeusTransformUtils.preCheckCast(it.next(), IRenderView.MeasureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onMeasureReady(suggestedMinimumWidth, suggestedMinimumHeight, this.mVideoWidth, this.mVideoHeight);
        }
        setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Iterator<IRenderView.LayoutListener> it = this.mLayoutListenerSet.iterator();
        while (it.hasNext()) {
            ((IRenderView.LayoutListener) ZeusTransformUtils.preCheckCast(it.next(), IRenderView.LayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onLayoutReady(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setVideoSize(int i, int i2) {
        logPlayer("SurfaceRenderView setVideoSize width:" + i + " height:" + i2);
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.mVideoWidth = i;
        this.mVideoHeight = i2;
        requestLayout();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setScaleType(int i) {
        this.textureLayout = i;
        logPlayer("SurfaceRenderView setScaleType :" + i);
        if (i != 4) {
            this.strictMeasureData = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public int getScaleType() {
        return this.textureLayout;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setStrictMeasureData(StrictMeasureData strictMeasureData) {
        this.strictMeasureData = strictMeasureData;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void reset() {
        logPlayer("SurfaceRenderView reset");
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.textureLayout = 2;
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public SurfaceHolder getSurfaceHolder() {
        return getHolder();
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void addRenderViewMeasureListener(IRenderView.MeasureListener measureListener) {
        this.mMeasureListenerSet.add((IRenderView.MeasureListener) ZeusTransformUtils.wrapperContextForParams(measureListener, IRenderView.MeasureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void removeRenderViewMeasureListener(IRenderView.MeasureListener measureListener) {
        this.mMeasureListenerSet.remove((IRenderView.MeasureListener) ZeusTransformUtils.wrapperContextForParams(measureListener, IRenderView.MeasureListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.android.livesdkapi.view.IRenderView
    public void setPlayerLogger(IPlayerLogger iPlayerLogger) {
        IPlayerLogger iPlayerLogger2 = (IPlayerLogger) ZeusTransformUtils.wrapperContextForParams(iPlayerLogger, IPlayerLogger.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.playerLogger == iPlayerLogger2) {
            return;
        }
        this.playerLogger = iPlayerLogger2;
        if (iPlayerLogger2 != null) {
            ILivePlayerHostService hostService = LivePlayer.playerService().hostService();
            boolean z = false;
            boolean isFoldScreen = hostService != null ? hostService.isFoldScreen() : false;
            PlayerConfig playerConfig = (PlayerConfig) ZeusTransformUtils.preCheckCast(LivePlayer.playerService().getConfig(PlayerConfig.class), PlayerConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if ((playerConfig != null ? playerConfig.getFoldScreenAdapt() : false) && isFoldScreen) {
                z = true;
            }
            this.foldScreenAdapter = z;
        }
    }

    private void logPlayer(String str) {
        IPlayerLogger iPlayerLogger = this.playerLogger;
        if (iPlayerLogger != null) {
            iPlayerLogger.logPlayerView(str, null, false);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        Iterator<IRenderView.VisibilityChangeListener> it = this.mVisibilityChangeListenerSet.iterator();
        while (it.hasNext()) {
            ((IRenderView.VisibilityChangeListener) ZeusTransformUtils.preCheckCast(it.next(), IRenderView.VisibilityChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onVisibilityChange(view, i);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        logPlayer("SurfaceRenderView onAttachedFromWindow");
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        logPlayer("SurfaceRenderView onDetachedFromWindow");
    }

    public void addRenderViewLayoutListener(IRenderView.LayoutListener layoutListener) {
        this.mLayoutListenerSet.add((IRenderView.LayoutListener) ZeusTransformUtils.wrapperContextForParams(layoutListener, IRenderView.LayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void removeRenderViewLayoutListener(IRenderView.LayoutListener layoutListener) {
        this.mLayoutListenerSet.remove((IRenderView.LayoutListener) ZeusTransformUtils.wrapperContextForParams(layoutListener, IRenderView.LayoutListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void addRenderViewVisibilityChangeListener(IRenderView.VisibilityChangeListener visibilityChangeListener) {
        this.mVisibilityChangeListenerSet.add((IRenderView.VisibilityChangeListener) ZeusTransformUtils.wrapperContextForParams(visibilityChangeListener, IRenderView.VisibilityChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void removeRenderViewVisibilityChangeListener(IRenderView.VisibilityChangeListener visibilityChangeListener) {
        this.mVisibilityChangeListenerSet.remove((IRenderView.VisibilityChangeListener) ZeusTransformUtils.wrapperContextForParams(visibilityChangeListener, IRenderView.VisibilityChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // android.view.SurfaceView, android.view.View, com.bytedance.android.livesdkapi.view.IRenderView
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 8) {
            logPlayer("gone render view! ");
        }
        IPlayerLogger iPlayerLogger = this.playerLogger;
        if (iPlayerLogger != null) {
            iPlayerLogger.logCallStack("SurfaceRenderView.setVisibility: " + Integer.toString(i));
        }
    }

    @Override // android.view.View, com.bytedance.android.livesdkapi.view.IRenderView
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        IPlayerLogger iPlayerLogger = this.playerLogger;
        if (iPlayerLogger != null) {
            iPlayerLogger.logCallStack("surface view set layout params");
        }
    }

    private boolean isPortraitOrientation() {
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(getParent(), ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Resources resources = viewGroup != null ? ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(viewGroup.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        return resources == null || resources.getConfiguration().orientation == 1;
    }
}
