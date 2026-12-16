package com.bytedance.android.livesdk.gift.platform.business.normal.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.gift.platform.core.strategy.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class NormalGiftView extends View implements com.bytedance.android.livesdk.gift.effect.a.a {
    public static final int ALPHA_00 = 0;
    public static final int ALPHA_180 = 180;
    public static final int ALPHA_255 = 255;
    public static final int INVALIDATE_DELAYED_TIME = 25;
    public static final float MASK_TRANSLATE_MARGIN = 0.2f;
    public static final float MASK_TRANSLATE_STEP = 45.0f;
    public static final int MASK_TRANSLATE_VALUE = 150;
    public static final float SHADER_ANCHOR_09F = 0.9f;
    private Paint alphaPaint;
    private float bgHeight;
    private float bgMarginStart;
    private Paint clearPaint;
    private ComposeShader composeGiftShader;
    private ComposeShader composeLightShader;
    private int endColor;
    private Bitmap giftComposeBm;
    private Canvas giftComposeCanvas;
    private Shader giftMaskShader;
    private com.bytedance.android.livesdk.gift.platform.business.normal.e.b giftMsg;
    private BitmapShader giftShader;
    private RectF grayBackgroundRectF;
    private Shader grayShader;
    private boolean isNeedDrawGrayLayer;
    private boolean isPlayLight;
    private boolean isRTL;
    private boolean isStopDraw;
    private Bitmap lightComposeBm;
    private Canvas lightComposeCanvas;
    private Shader lightMaskShader;
    private Shader lightShader;
    private a mBaseGiftView;
    private Matrix mDefaultTranslateMatrix;
    private Bitmap mGiftBaseViewBitmap;
    private float mGiftTranslate;
    private Matrix mGradientMatrix;
    private float mLightTranslate;
    private Paint mPaint;
    private float rectRadio;
    private int startColor;
    private float viewHeight;
    private float viewWidth;
    private RectF wholeBackgroundRectF;

    public NormalGiftView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public NormalGiftView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    public NormalGiftView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.isPlayLight = false;
        this.isStopDraw = false;
        this.isRTL = false;
        this.isNeedDrawGrayLayer = false;
        init();
    }

    private void init() {
        this.isRTL = com.bytedance.android.live.uikit.c.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        a aVar = new a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.mBaseGiftView = aVar;
        aVar.setDrawingCacheListener(this);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.clearPaint = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint3 = new Paint();
        this.alphaPaint = paint3;
        paint3.setAlpha(ALPHA_180);
        this.mGradientMatrix = new Matrix();
        Matrix matrix = new Matrix();
        this.mDefaultTranslateMatrix = matrix;
        matrix.setTranslate(1.0f, 0.0f);
        this.bgMarginStart = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_margin_start, "dimen", "ttlive_gift_anim_bg_margin_start"));
        this.bgHeight = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_height, "dimen", "ttlive_gift_anim_bg_height"));
        this.rectRadio = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_gift_anim_bg_radius, "dimen", "ttlive_gift_anim_bg_radius"));
        this.viewWidth = this.mBaseGiftView.getWidth();
        this.viewHeight = this.mBaseGiftView.getHeight();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_grey_color, "color", "ttlive_gift_anim_grey_color")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_grey_color, "color", "ttlive_gift_anim_grey_color")), Shader.TileMode.CLAMP);
        this.grayShader = linearGradient;
        linearGradient.setLocalMatrix(this.mDefaultTranslateMatrix);
    }

    private void initLightCanvas() {
        Resources resources;
        int mapRes;
        Resources resources2;
        int mapRes2;
        if (this.isRTL) {
            float f = this.viewWidth;
            this.mLightTranslate = f + 150.0f;
            this.mGiftTranslate = f + 150.0f;
        } else {
            float f2 = this.viewWidth;
            this.mLightTranslate = -(f2 + 150.0f);
            this.mGiftTranslate = -(f2 + 150.0f);
        }
        this.giftComposeBm = Bitmap.createBitmap((int) this.viewWidth, (int) this.viewHeight, Bitmap.Config.ARGB_8888);
        this.lightComposeBm = Bitmap.createBitmap((int) this.viewWidth, (int) this.viewHeight, Bitmap.Config.ARGB_8888);
        this.giftComposeCanvas = new Canvas(this.giftComposeBm);
        this.lightComposeCanvas = new Canvas(this.lightComposeBm);
        float f3 = this.viewHeight;
        float f4 = f3 / 2.0f;
        float f5 = this.viewWidth;
        float f6 = f3 / 2.0f;
        if (this.isRTL) {
            resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
            mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_00, "color", "ttlive_gift_anim_mask_alpha_00");
        } else {
            resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
            mapRes = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_ff, "color", "ttlive_gift_anim_mask_alpha_ff");
        }
        int color = resources.getColor(mapRes);
        if (this.isRTL) {
            resources2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
            mapRes2 = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_ff, "color", "ttlive_gift_anim_mask_alpha_ff");
        } else {
            resources2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
            mapRes2 = ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_00, "color", "ttlive_gift_anim_mask_alpha_00");
        }
        this.giftMaskShader = new LinearGradient(0.0f, f4, f5, f6, color, resources2.getColor(mapRes2), Shader.TileMode.CLAMP);
        this.lightShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, ColorUtils.setAlphaComponent(this.startColor, ALPHA_255), ColorUtils.setAlphaComponent(this.endColor, ALPHA_255), Shader.TileMode.CLAMP);
        float f7 = this.viewHeight;
        this.lightMaskShader = new LinearGradient(0.0f, f7 / 2.0f, this.viewWidth, f7 / 2.0f, new int[]{ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_00, "color", "ttlive_gift_anim_mask_alpha_00")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_ff, "color", "ttlive_gift_anim_mask_alpha_ff")), ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_gift_anim_mask_alpha_00, "color", "ttlive_gift_anim_mask_alpha_00"))}, new float[]{0.0f, 0.9f, 1.0f}, Shader.TileMode.CLAMP);
        this.giftShader = new BitmapShader(this.mGiftBaseViewBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        this.composeGiftShader = new ComposeShader(this.giftShader, this.giftMaskShader, PorterDuff.Mode.DST_ATOP);
        this.composeLightShader = new ComposeShader(this.lightShader, this.lightMaskShader, PorterDuff.Mode.DST_ATOP);
        this.giftShader.setLocalMatrix(this.mDefaultTranslateMatrix);
        this.lightShader.setLocalMatrix(this.mDefaultTranslateMatrix);
        this.composeGiftShader.setLocalMatrix(this.mDefaultTranslateMatrix);
        this.composeLightShader.setLocalMatrix(this.mDefaultTranslateMatrix);
    }

    public void settingUi(com.bytedance.android.livesdk.gift.platform.business.normal.e.b bVar, boolean z) {
        this.isRTL = z;
        this.giftMsg = bVar;
        if (bVar.o() * this.giftMsg.a() > 60) {
            this.isPlayLight = true;
        }
        this.isPlayLight = false;
        int[] d = c.CC.a().d(this.giftMsg.o() * this.giftMsg.a());
        if (d != null && d.length >= 2) {
            this.startColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(d[0]);
            this.endColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(d[1]);
        }
        this.mBaseGiftView.setUI(bVar);
        this.mGiftBaseViewBitmap = com.bytedance.android.livesdk.gift.effect.c.a.a.a((View) this.mBaseGiftView);
        this.viewWidth = this.mBaseGiftView.getWidth();
        this.viewHeight = this.mBaseGiftView.getHeight();
        this.wholeBackgroundRectF = new RectF(0.0f, 0.0f, this.viewWidth, this.viewHeight);
        float f = (this.viewHeight - this.bgHeight) / 2.0f;
        this.grayBackgroundRectF = new RectF(this.bgMarginStart, f, this.viewWidth, this.viewHeight - f);
        requestLayout();
    }

    public void resetUI() {
        this.isPlayLight = false;
        this.isStopDraw = false;
        this.isRTL = false;
        this.isNeedDrawGrayLayer = false;
        this.mLightTranslate = 0.0f;
        this.mGiftTranslate = 0.0f;
        Canvas canvas = this.giftComposeCanvas;
        if (canvas != null) {
            canvas.drawPaint(this.clearPaint);
        }
        Canvas canvas2 = this.lightComposeCanvas;
        if (canvas2 != null) {
            canvas2.drawPaint(this.clearPaint);
        }
        this.mBaseGiftView.a();
    }

    public void setOrientation(int i) {
        a aVar = this.mBaseGiftView;
        if (aVar != null) {
            aVar.setOrientation(i);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.effect.a.a
    public void updateDrawingCache(View view) {
        Bitmap a = com.bytedance.android.livesdk.gift.effect.c.a.a.a((View) this.mBaseGiftView);
        this.mGiftBaseViewBitmap = a;
        if (a != null) {
            this.giftShader = new BitmapShader(this.mGiftBaseViewBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = this.mBaseGiftView.getWidth();
        float height = this.mBaseGiftView.getHeight();
        this.viewHeight = height;
        setMeasuredDimension((int) this.viewWidth, (int) height);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Bitmap bitmap;
        super.onDraw(canvas);
        if (this.isStopDraw || (bitmap = this.mGiftBaseViewBitmap) == null || bitmap.isRecycled()) {
            return;
        }
        if (this.isPlayLight) {
            try {
                drawLightGift(canvas);
                return;
            } catch (Exception unused) {
                drawNormalGift(canvas);
                return;
            }
        }
        drawNormalGift(canvas);
    }

    public void playAnimation() {
        if (this.isPlayLight) {
            initLightCanvas();
        }
        invalidate();
    }

    private void drawNormalGift(Canvas canvas) {
        canvas.drawBitmap(this.mGiftBaseViewBitmap, 0.0f, 0.0f, this.mPaint);
    }

    private void drawLightGift(Canvas canvas) {
        this.giftComposeCanvas.drawPaint(this.clearPaint);
        this.lightComposeCanvas.drawPaint(this.clearPaint);
        if (this.isRTL) {
            float f = this.mLightTranslate - 45.0f;
            this.mLightTranslate = f;
            float f2 = this.mGiftTranslate - f;
            float f3 = this.viewWidth;
            if (f2 >= f3 * 0.2f) {
                this.mGiftTranslate = f + (f3 * 0.2f);
            }
        } else {
            float f4 = this.mLightTranslate + 45.0f;
            this.mLightTranslate = f4;
            float f5 = f4 - this.mGiftTranslate;
            float f6 = this.viewWidth;
            if (f5 >= f6 * 0.2f) {
                this.mGiftTranslate = f4 - (f6 * 0.2f);
            }
        }
        if (this.isNeedDrawGrayLayer) {
            this.mPaint.setShader(this.grayShader);
            RectF rectF = this.grayBackgroundRectF;
            float f7 = this.rectRadio;
            canvas.drawRoundRect(rectF, f7, f7, this.mPaint);
        }
        this.mGradientMatrix.setTranslate(this.mGiftTranslate, 0.0f);
        this.giftMaskShader.setLocalMatrix(this.mGradientMatrix);
        ComposeShader composeShader = new ComposeShader(this.giftShader, this.giftMaskShader, PorterDuff.Mode.DST_IN);
        this.composeGiftShader = composeShader;
        composeShader.setLocalMatrix(this.mDefaultTranslateMatrix);
        this.mPaint.setShader(this.composeGiftShader);
        Canvas canvas2 = this.giftComposeCanvas;
        RectF rectF2 = this.wholeBackgroundRectF;
        float f8 = this.rectRadio;
        canvas2.drawRoundRect(rectF2, f8, f8, this.mPaint);
        canvas.drawBitmap(this.giftComposeBm, 0.0f, 0.0f, this.alphaPaint);
        this.mGradientMatrix.setTranslate(this.mLightTranslate, 0.0f);
        this.lightMaskShader.setLocalMatrix(this.mGradientMatrix);
        ComposeShader composeShader2 = new ComposeShader(this.lightShader, this.lightMaskShader, PorterDuff.Mode.DST_ATOP);
        this.composeLightShader = composeShader2;
        composeShader2.setLocalMatrix(this.mDefaultTranslateMatrix);
        this.mPaint.setShader(this.composeLightShader);
        Canvas canvas3 = this.lightComposeCanvas;
        RectF rectF3 = this.grayBackgroundRectF;
        float f9 = this.rectRadio;
        canvas3.drawRoundRect(rectF3, f9, f9, this.mPaint);
        canvas.drawBitmap(this.lightComposeBm, 0.0f, 0.0f, this.mPaint);
        if (this.isRTL) {
            if (this.mGiftTranslate >= (-this.viewWidth)) {
                postInvalidateDelayed(25L);
            }
        } else if (this.mGiftTranslate <= this.viewWidth) {
            postInvalidateDelayed(25L);
        }
    }

    public com.bytedance.android.livesdk.gift.platform.business.normal.e.b getGiftMsg() {
        return this.giftMsg;
    }

    public void stopDraw() {
        this.isStopDraw = true;
    }
}
