package com.oplus.darkmode;

import android.app.ActivityThread;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.ComposeShader;
import android.graphics.IBaseCanvasExt;
import android.graphics.LinearGradient;
import android.graphics.NinePatch;
import android.graphics.OplusDarkModeThirdPartyFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.SumEntity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.internal.graphics.ColorUtils;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusDarkModeThirdInvertManager {
    private static final int COLORFUL_BITMAP = 8;
    private static final int FOREGROUND_ICON_SIZE = 40;
    private static final int FULL_DARK_BITMAP = 2;
    private static final int FULL_LIGHT_BITMAP = 1;
    private static final int HAS_WHITE_BITMAP = 7;
    private static final ColorFilter INVERT_FILTER = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    private static final int MORE_BLACK_BITMAP = 5;
    private static final int MORE_WHITE_BITMAP = 4;
    private static final int WHITE_BLACK_BALANCE_BITMAP = 6;
    private static final boolean isDebug = false;
    private final Application mApplication;
    private float mBackgroundMaxL;
    private RectF mBounds;
    private OplusDarkModeThirdPartyFilter[] mCacheThirdPartyFilter;
    private RectF mDrawnBounds;
    private float mForegroundMinL;
    private boolean mIsAppSupportDarkMode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class Holder {
        static final OplusDarkModeThirdInvertManager INSTANCE = new OplusDarkModeThirdInvertManager();

        private Holder() {
        }
    }

    public static OplusDarkModeThirdInvertManager getInstance() {
        return Holder.INSTANCE;
    }

    private OplusDarkModeThirdInvertManager() {
        this.mIsAppSupportDarkMode = false;
        this.mBackgroundMaxL = -1.0f;
        this.mForegroundMinL = -1.0f;
        this.mCacheThirdPartyFilter = new OplusDarkModeThirdPartyFilter[5];
        this.mDrawnBounds = new RectF();
        this.mBounds = new RectF();
        this.mApplication = ActivityThread.currentApplication();
    }

    public void setBackgroundMaxL(float value) {
        this.mBackgroundMaxL = value;
        if (OplusDarkModeUtils.adjustBackGroundMaxL(this.mApplication) && this.mBackgroundMaxL == 0.0f) {
            this.mBackgroundMaxL = 8.0f;
        }
    }

    public float getBackgroundMaxL() {
        return this.mBackgroundMaxL;
    }

    public float getForegroundMinL() {
        return this.mForegroundMinL;
    }

    public void setForegroundMinL(float value) {
        this.mForegroundMinL = value;
    }

    public static void attachApplication(Application application) {
    }

    public void setIsSupportDarkModeStatus(int isSupportDarkMode) {
        this.mIsAppSupportDarkMode = isSupportDarkMode == 1;
    }

    private ColorFilter getBitmapFilter(int type) {
        OplusDarkModeThirdPartyFilter colorFilter = this.mCacheThirdPartyFilter[type];
        boolean createColorFilter = (colorFilter != null && colorFilter.getLABBgMaxL() == this.mBackgroundMaxL && colorFilter.getLABFgMinL() == this.mForegroundMinL) ? false : true;
        if (createColorFilter) {
            int bgColor = ColorUtils.LABToColor(this.mBackgroundMaxL, 0.0d, 0.0d);
            float[] hsl = new float[3];
            ColorUtils.colorToHSL(bgColor, hsl);
            float bgL = hsl[2];
            int fgColor = ColorUtils.LABToColor(this.mForegroundMinL, 0.0d, 0.0d);
            ColorUtils.colorToHSL(fgColor, hsl);
            OplusDarkModeThirdPartyFilter newColorFilter = new OplusDarkModeThirdPartyFilter(type, bgL, hsl[2], this.mBackgroundMaxL, this.mForegroundMinL);
            this.mCacheThirdPartyFilter[type] = newColorFilter;
            return newColorFilter;
        }
        return colorFilter;
    }

    public boolean isInDarkMode() {
        return this.mIsAppSupportDarkMode;
    }

    public boolean isInDarkMode(boolean isHardware) {
        return this.mIsAppSupportDarkMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void calculateBitmapColor(android.graphics.Bitmap r52, boolean r53, android.graphics.RectF r54, int r55) {
        /*
            Method dump skipped, instructions count: 859
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.darkmode.OplusDarkModeThirdInvertManager.calculateBitmapColor(android.graphics.Bitmap, boolean, android.graphics.RectF, int):void");
    }

    private Paint changePaintWhenDrawBitmap(Paint paint, Bitmap bitmap, RectF rectF, boolean isNinePatch, IBaseCanvasExt canvas) {
        Paint paint2;
        Paint paint3;
        Paint paint4;
        Paint paint5;
        Paint paint6;
        Paint paint7;
        Paint paint8;
        Paint paint9;
        Paint paint10;
        if (bitmap == null || bitmap.isRecycled()) {
            return paint;
        }
        if (paint != null) {
            if (makeColorFilterColor(paint.getColorFilter(), canvas != null ? canvas.getTransformType() : 2, canvas)) {
                OplusDarkModeUtils.setHasCalculatedColor(bitmap, true);
                return paint;
            }
        }
        int transformType = canvas != null ? canvas.getTransformType() : 2;
        calculateBitmapColor(bitmap, isNinePatch, rectF, transformType);
        int bitmapState = OplusDarkModeUtils.getColorState(bitmap);
        if (isNinePatch && (bitmapState == 1 || bitmapState == 4 || bitmapState == 7 || bitmapState == 6)) {
            if (paint != null) {
                paint10 = paint;
            } else {
                paint10 = new Paint();
            }
            paint10.setColorFilter(getBitmapFilter(3));
            return paint10;
        }
        int bitmapWidth = bitmap.getWidth();
        int bitmapHeight = bitmap.getHeight();
        double bitmapDensity = (bitmap.getDensity() * 1.0d) / 160.0d;
        double bitmapWidthDp = bitmapWidth / bitmapDensity;
        double bitmapHeightDp = bitmapHeight / bitmapDensity;
        float screenWidth = OplusDarkModeUtils.getScreenWidth(this.mApplication);
        switch (transformType) {
            case 1:
                if (bitmapHeightDp <= 40.0d && bitmapWidthDp <= 40.0d) {
                    if (bitmapState == 2 || bitmapState == 5) {
                        if (paint != null) {
                            paint3 = paint;
                        } else {
                            paint3 = new Paint();
                        }
                        paint3.setColorFilter(getBitmapFilter(4));
                        return paint3;
                    }
                    if (bitmapState == 1 || bitmapState == 4) {
                        if (paint != null) {
                            paint4 = paint;
                        } else {
                            paint4 = new Paint();
                        }
                        paint4.setColorFilter(getBitmapFilter(3));
                        return paint4;
                    }
                    if (bitmapState == 7 || bitmapState == 6) {
                        if (paint != null) {
                            paint5 = paint;
                        } else {
                            paint5 = new Paint();
                        }
                        paint5.setColorFilter(getBitmapFilter(2));
                        return paint5;
                    }
                } else if (bitmapState == 1) {
                    if (paint != null) {
                        paint2 = paint;
                    } else {
                        paint2 = new Paint();
                    }
                    paint2.setColorFilter(getBitmapFilter(3));
                    return paint2;
                }
                break;
            case 2:
                if (bitmapHeightDp <= 40.0d && bitmapWidthDp <= 40.0d) {
                    if (bitmapState == 2 || bitmapState == 5) {
                        if (paint != null) {
                            paint7 = paint;
                        } else {
                            paint7 = new Paint();
                        }
                        paint7.setColorFilter(getBitmapFilter(4));
                        return paint7;
                    }
                    if (bitmapState != 6) {
                        break;
                    } else {
                        if (paint != null) {
                            paint8 = paint;
                        } else {
                            paint8 = new Paint();
                        }
                        paint8.setColorFilter(getBitmapFilter(1));
                        return paint8;
                    }
                } else if (bitmapWidth >= screenWidth * 0.8d && bitmapState == 1) {
                    if (paint != null) {
                        paint6 = paint;
                    } else {
                        paint6 = new Paint();
                    }
                    paint6.setColorFilter(getBitmapFilter(3));
                    return paint6;
                }
                break;
            case 3:
                if (paint != null) {
                    paint9 = paint;
                } else {
                    paint9 = new Paint();
                }
                paint9.setColorFilter(getBitmapFilter(3));
                return paint9;
        }
        return paint;
    }

    public void changePaintWhenDrawText(Paint paint, IBaseCanvasExt canvas) {
        if (isInDarkMode() && canvas != null && canvas.getTransformType() != -1) {
            int color = paint.getColor();
            paint.setColor(getDarkModeColor(color, 2));
        }
    }

    public int changeWhenDrawColor(int color, boolean isDarkMode, IBaseCanvasExt canvas) {
        if (isDarkMode && canvas != null && canvas.getTransformType() != -1) {
            return getDarkModeColor(color, 1);
        }
        return color;
    }

    public void changePaintWhenDrawArea(Paint paint, RectF rectF, Path path, IBaseCanvasExt canvas) {
        if (canvas != null && canvas.getTransformType() == -1) {
            return;
        }
        Shader shader = paint.getShader();
        if (shader != null) {
            handleShader(paint, rectF, shader, canvas);
            return;
        }
        if (!makeColorFilterColor(paint.getColorFilter(), path != null ? 2 : 1, canvas)) {
            handleAreaColor(paint, rectF, path, canvas);
        }
    }

    public void changePaintWhenDrawArea(Paint paint, RectF rectF, IBaseCanvasExt canvas) {
        changePaintWhenDrawArea(paint, rectF, null, canvas);
    }

    private void handleAreaColor(Paint paint, RectF rectF, Path path, IBaseCanvasExt canvas) {
        int color = paint.getColor();
        boolean hasPath = path != null;
        int transformType = canvas != null ? canvas.getTransformType() : 2;
        if (hasPath) {
            if (OplusDarkModeUtils.isMaybeWhiteColor(paint.getColor()) && transformType == 2) {
                transformType = 1;
            }
            paint.setColor(getDarkModeColor(color, transformType));
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() <= OplusDarkModeUtils.getDpDensity(this.mApplication) * 3.0f) {
            paint.setColor(getDarkModeColor(paint.getColor(), 2));
            return;
        }
        int transformType2 = changeAreaTransformType(rectF, canvas, transformType);
        if (OplusDarkModeUtils.isMaybeWhiteColor(paint.getColor()) && transformType2 == 2) {
            transformType2 = 1;
        }
        paint.setColor(getDarkModeColor(color, transformType2));
    }

    private int changeAreaTransformType(RectF rectF, IBaseCanvasExt canvas, int transformType) {
        int viewType = canvas != null ? canvas.getOplusViewType() : 0;
        if (viewType != 2) {
            return transformType;
        }
        return 1;
    }

    private void handleShader(Paint paint, RectF rectF, Shader shader, IBaseCanvasExt canvas) {
        long[] colors;
        List<long[]> colors2;
        if (shader instanceof BitmapShader) {
            Bitmap bitmap = ((BitmapShader) shader).getWrapper().getBitmap();
            changePaintWhenDrawBitmap(paint, bitmap, rectF, canvas);
            return;
        }
        if ((shader instanceof LinearGradient) || (shader instanceof SweepGradient) || (shader instanceof RadialGradient)) {
            if (shader != null && shader.mShaderExt != null && (colors = shader.mShaderExt.getColorLongs()) != null) {
                long[] newColors = (long[]) colors.clone();
                int transformType = changeAreaTransformType(rectF, canvas, canvas != null ? canvas.getTransformType() : 2);
                getShaderDarkModeColors(newColors, transformType);
                shader.mShaderExt.setColors(newColors);
                return;
            }
            return;
        }
        if ((shader instanceof ComposeShader) && shader != null && shader.mShaderExt != null && (colors2 = shader.mShaderExt.getComposeShaderColor()) != null && colors2.size() == 2) {
            int transformType2 = changeAreaTransformType(rectF, canvas, canvas != null ? canvas.getTransformType() : 2);
            List<long[]> newColors2 = new ArrayList<>(colors2);
            for (int i = 0; i < newColors2.size(); i++) {
                getShaderDarkModeColors(newColors2.get(i), transformType2);
            }
            shader.mShaderExt.setComposeShaderColor(newColors2);
        }
    }

    public Paint changePaintWhenDrawBitmap(Paint paint, Bitmap bitmap, RectF rectF, IBaseCanvasExt canvas) {
        return changePaintWhenDrawBitmap(paint, bitmap, rectF, false, canvas);
    }

    public Paint changePaintWhenDrawPatch(NinePatch ninePatch, Paint paint, RectF rectF, IBaseCanvasExt canvas) {
        return changePaintWhenDrawBitmap(paint, ninePatch.getBitmap(), rectF, true, canvas);
    }

    public void changeColorFilterInDarkMode(ColorFilter colorFilter) {
        makeColorFilterColor(colorFilter, 2);
    }

    public void changeColorFilterInDarkMode(Canvas canvas, ColorFilter colorFilter) {
        IBaseCanvasExt baseCanvas = null;
        if (canvas != null) {
            baseCanvas = OplusDarkModeUtils.getOplusCanvas(canvas);
        }
        int defaultTransform = 2;
        if (baseCanvas != null && baseCanvas.getTransformType() == -1) {
            defaultTransform = -1;
        }
        makeColorFilterColor(colorFilter, defaultTransform);
    }

    private boolean makeColorFilterColor(ColorFilter colorFilter, int transformType) {
        return makeColorFilterColor(colorFilter, transformType, null);
    }

    private boolean makeColorFilterColor(ColorFilter colorFilter, int transformType, IBaseCanvasExt canvas) {
        boolean shouldInvert = false;
        int originColor = -1;
        if (colorFilter instanceof PorterDuffColorFilter) {
            originColor = ((PorterDuffColorFilter) colorFilter).getColor();
            shouldInvert = true;
        } else if (colorFilter instanceof BlendModeColorFilter) {
            originColor = ((BlendModeColorFilter) colorFilter).getColor();
            shouldInvert = true;
        }
        if (shouldInvert) {
            int newColor = originColor;
            if (canvas != null) {
                int viewType = canvas.getOplusViewType();
                switch (viewType) {
                    case 1:
                        if (transformType == 1 && OplusDarkModeUtils.isMaybeBlackColor(originColor)) {
                            transformType = 2;
                            break;
                        }
                        break;
                }
            }
            switch (transformType) {
                case 1:
                    newColor = OplusDarkModeUtils.makeSVGColorBackground(originColor, this.mBackgroundMaxL);
                    break;
                case 2:
                    newColor = OplusDarkModeUtils.makeSVGColorForeground(originColor, this.mForegroundMinL);
                    break;
            }
            if (newColor != originColor) {
                OplusDarkModeUtils.setColorFilterColor(colorFilter, newColor);
            }
        }
        return shouldInvert;
    }

    public void getShaderDarkModeColors(long[] colors, int transformType) {
        if (colors == null) {
            return;
        }
        int size = colors.length;
        for (int i = 0; i < size; i++) {
            long color = colors[i];
            colors[i] = Color.pack(getDarkModeColor(Color.argb(Color.alpha(color), Color.red(color), Color.green(color), Color.blue(color)), transformType));
        }
    }

    public int[] getDarkModeColors(int[] colors, IBaseCanvasExt canvas) {
        if (colors == null) {
            return null;
        }
        int[] darkModeColor = (int[]) colors.clone();
        for (int i = 0; i < colors.length; i++) {
            darkModeColor[i] = getDarkModeColor(darkModeColor[i], canvas != null ? canvas.getTransformType() : 2);
        }
        return darkModeColor;
    }

    private int getDarkModeColor(int color, int transformType) {
        switch (transformType) {
            case 1:
                return OplusDarkModeUtils.makeColorBackground(color, this.mBackgroundMaxL);
            case 2:
                return OplusDarkModeUtils.makeColorForeground(color, this.mForegroundMinL);
            default:
                return color;
        }
    }

    public IBaseCanvasExt.RealPaintState getRealPaintState(Paint paint) {
        if (paint == null) {
            return null;
        }
        IBaseCanvasExt.RealPaintState realPaintState = new IBaseCanvasExt.RealPaintState();
        realPaintState.color = paint.getColor();
        realPaintState.colorFilter = paint.getColorFilter();
        Shader shader = paint.getShader();
        if ((shader instanceof LinearGradient) || (shader instanceof SweepGradient) || (shader instanceof RadialGradient)) {
            if (shader != null && shader.mShaderExt != null) {
                realPaintState.shaderColors = shader.mShaderExt.getColorLongs();
            }
        } else if ((shader instanceof ComposeShader) && shader != null && shader.mShaderExt != null) {
            realPaintState.composeShaderColors = shader.mShaderExt.getComposeShaderColor();
        }
        if (paint.getColorFilter() instanceof PorterDuffColorFilter) {
            realPaintState.colorFilterColor = ((PorterDuffColorFilter) paint.getColorFilter()).getColor();
        } else if (paint.getColorFilter() instanceof BlendModeColorFilter) {
            realPaintState.colorFilterColor = ((BlendModeColorFilter) paint.getColorFilter()).getColor();
        }
        return realPaintState;
    }

    public void resetRealPaintIfNeed(Paint paint, IBaseCanvasExt.RealPaintState realPaintState) {
        if (paint == null || realPaintState == null) {
            return;
        }
        paint.setColor(realPaintState.color);
        paint.setColorFilter(realPaintState.colorFilter);
        Shader shader = paint.getShader();
        if ((shader instanceof LinearGradient) || (shader instanceof SweepGradient) || (shader instanceof RadialGradient)) {
            if (shader != null && shader.mShaderExt != null && realPaintState.shaderColors != null) {
                shader.mShaderExt.setColors(realPaintState.shaderColors);
            }
        } else if ((shader instanceof ComposeShader) && shader != null && shader.mShaderExt != null && realPaintState.composeShaderColors != null) {
            shader.mShaderExt.setComposeShaderColor(realPaintState.composeShaderColors);
        }
        if (paint.getColorFilter() instanceof PorterDuffColorFilter) {
            OplusDarkModeUtils.setColorFilterColor(paint.getColorFilter(), realPaintState.colorFilterColor);
        } else if (paint.getColorFilter() instanceof BlendModeColorFilter) {
            OplusDarkModeUtils.setColorFilterColor(paint.getColorFilter(), realPaintState.colorFilterColor);
        }
    }

    private boolean isCrudeView(View view, Canvas canvas) {
        if (OplusDarkModeUtils.getCrudeState(view) == 1) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        return viewGroup.getChildCount() > 0;
    }

    public void markBackground(View view, Canvas canvas) {
        if (this.mIsAppSupportDarkMode) {
            OplusDarkModeUtils.setViewType(canvas, OplusDarkModeUtils.getViewType(view));
            OplusDarkModeUtils.setCanvasTransformType(canvas, 1, view.getWidth(), view.getHeight());
        }
    }

    private void markCrude(View view, Canvas canvas) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            this.mBounds.setEmpty();
            this.mDrawnBounds.setEmpty();
            if (childCount > 1) {
                for (int i = childCount - 1; i >= 0; i--) {
                    View child = viewGroup.getChildAt(i);
                    this.mBounds.set(child.getX(), child.getY(), child.getX() + child.getWidth(), child.getY() + child.getHeight());
                    if (!this.mDrawnBounds.isEmpty() && this.mBounds.contains(this.mDrawnBounds)) {
                        OplusDarkModeUtils.setCrudeState(child, 1);
                    }
                    this.mDrawnBounds.union(this.mBounds);
                }
            }
        }
    }

    public void markDispatchDraw(ViewGroup viewGroup, Canvas canvas) {
        if (this.mIsAppSupportDarkMode) {
            markCrude(viewGroup, canvas);
        }
    }

    public void markViewTypeBySize(View view) {
        if (!this.mIsAppSupportDarkMode) {
            return;
        }
        float density = OplusDarkModeUtils.getDpDensity(view);
        float screenWidth = OplusDarkModeUtils.getScreenWidth(view);
        int viewHeight = view.getHeight();
        int viewWidth = view.getWidth();
        if (viewHeight <= 80.0f * density && viewWidth <= screenWidth / 2.0f) {
            OplusDarkModeUtils.setViewType(view, 1);
        } else if (viewWidth >= screenWidth * 0.8d) {
            if (viewHeight >= 8.0f * density) {
                OplusDarkModeUtils.setViewType(view, 2);
            } else {
                OplusDarkModeUtils.setViewType(view, 3);
            }
        }
    }

    public void markDrawChild(ViewGroup viewGroup, View view, Canvas canvas) {
        if (this.mIsAppSupportDarkMode) {
            OplusDarkModeUtils.setViewType(canvas, OplusDarkModeUtils.getViewType(view));
            OplusDarkModeUtils.setCanvasTransformType(canvas, 1, view.getWidth(), view.getHeight());
        }
    }

    public void markForeground(View view, Canvas canvas) {
        int type;
        if (this.mIsAppSupportDarkMode) {
            OplusDarkModeUtils.setViewType(canvas, OplusDarkModeUtils.getViewType(view));
            if (isCrudeView(view, canvas)) {
                type = 1;
            } else {
                type = 2;
            }
            if ((view instanceof ImageView) && OplusDarkModeUtils.isWeiBo(this.mApplication)) {
                try {
                    String viewName = view.getResources().getResourceEntryName(view.getId());
                    if (OplusDarkModeUtils.FORCE_DARK_VIEW_ID.contains(viewName)) {
                        type = 3;
                    }
                } catch (Exception e) {
                }
            }
            OplusDarkModeUtils.setCanvasTransformType(canvas, type, view.getWidth(), view.getHeight());
        }
    }

    public void markOnDraw(View view, Canvas canvas) {
        if (checkHasDrawnInSysProc(view)) {
            IBaseCanvasExt baseCanvas = null;
            if (canvas != null) {
                baseCanvas = OplusDarkModeUtils.getOplusCanvas(canvas);
            }
            if (baseCanvas != null) {
                baseCanvas.setTransformType(-1);
            }
        }
        markForeground(view, canvas);
    }

    private boolean checkHasDrawnInSysProc(View view) {
        if (view == null) {
            return false;
        }
        if (view.getViewWrapper().getViewExt().hasDrawnInSysProc()) {
            return true;
        }
        Context context = view.getContext();
        if (context == null || (context.getApplicationInfo().flags & 1) <= 0) {
            return false;
        }
        view.getViewWrapper().getViewExt().setDrawnInSysProc();
        return true;
    }

    public void markDrawFadingEdge(View view, Canvas canvas) {
        if (this.mIsAppSupportDarkMode) {
            OplusDarkModeUtils.setCanvasTransformType(canvas, 1, view.getWidth(), view.getHeight());
        }
    }

    public ColorFilter getColorFilterWhenDrawVectorDrawable(Canvas canvas, SumEntity HEntity, SumEntity SEntity, SumEntity LEntity) {
        IBaseCanvasExt baseCanvas = null;
        if (canvas != null) {
            baseCanvas = OplusDarkModeUtils.getOplusCanvas(canvas);
        }
        if (LEntity.count() > 0) {
            if ((baseCanvas == null || (baseCanvas != null && baseCanvas.getTransformType() != -1)) && HEntity.delta() <= 20.0f && SEntity.delta() <= 0.1f && LEntity.average() <= 0.5f) {
                return INVERT_FILTER;
            }
            return null;
        }
        return null;
    }
}
