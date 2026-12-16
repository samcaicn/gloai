package com.bytedance.android.livesdk.gift.effect.entry.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.graphics.ColorUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.utils.z;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class UserEnterView extends View {
    private static final int COLOR_ALPHA_128 = 128;
    private static final int COLOR_ALPHA_180 = 180;
    private static final int COLOR_ALPHA_240 = 240;
    private static final float COLOR_POSITION_05 = 0.5f;
    private static final int LIGHT_MASK_HEIGHT = 7;
    private static final int LIGHT_MASK_WIDTH = 30;
    private static final float LIGHT_MATRIX_TRANSLATE_STEP = 30.0f;
    private static final float LINE_MATRIX_TRANSLATE_STEP = 60.0f;
    private static final int LINE_STEP = 6;
    private static final float MATRIX_TRANSLATE_RAGE = 1.5f;
    private static final int NUM_1 = 1;
    private static final int NUM_2 = 2;
    private static final int NUM_3 = 3;
    private static final int NUM_4 = 4;
    private static final int NUM_5 = 5;
    private static final float PATH_START_ANGLE = 90.0f;
    private static final float PATH_SWEEP_ANGLE = 180.0f;
    private static final int POST_DELAY_TIME = 20;
    private static final int USER_LEVEL_32 = 32;
    private int baseLineY;
    private Bitmap bgBitmap;
    private RectF bgRectF;
    private Paint clearPaint;
    private ComposeShader composeLightShader;
    private int descTextColor;
    private String descriptionStr;
    private int grade;
    private Bitmap honorLevelBm;
    private RectF honorLevelDrawRect;
    private Rect honorLevelRect;
    private float honorPaddingLeft;
    private float honorPaddingTop;
    private boolean isPlayLight;
    private boolean isPlayLine;
    private boolean isRTL;
    private boolean isStopDraw;
    private Bitmap lightComposeBm;
    private Canvas lightComposeCanvas;
    private Shader lightMaskShader;
    private Shader lightShader;
    private Bitmap lineBitmap;
    private Shader lineBitmapShader;
    private Canvas lineCanvas;
    private int lineColor;
    private Paint linePaint;
    private Shader lineShader;
    private Matrix mGradientMatrix;
    private float mLightTranslate;
    private Matrix mLineMatrix;
    private float mLineTranslate;
    private Paint mPaint;
    private Path mPathBg;
    private NinePatch ninePatch;
    private Bitmap starBm;
    private RectF starDrawRect;
    private float starPadding;
    private Rect starRect;
    private Paint textPaint;
    private float textWidth;
    private float viewHeight;
    private float viewWidth;

    public UserEnterView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    public UserEnterView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UserEnterView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            java.lang.String r4 = ""
            r2.descriptionStr = r4
            r4 = 0
            r2.isRTL = r4
            r2.isStopDraw = r4
            r2.isPlayLine = r4
            r2.isPlayLight = r4
            r2.init(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.effect.entry.view.UserEnterView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void init(Context context) {
        this.isRTL = false;
        this.mPathBg = new Path();
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.textPaint = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.clearPaint = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint();
        this.linePaint = paint4;
        paint4.setAntiAlias(true);
        this.viewWidth = measureViewWidth();
        this.viewHeight = measureViewHeight();
        this.descTextColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_normal, "color", "ttlive_user_enter_text_color_normal"));
        this.honorPaddingLeft = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_padding_6, "dimen", "ttlive_user_enter_padding_6"));
        this.starPadding = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_padding_4, "dimen", "ttlive_user_enter_padding_4"));
        this.honorPaddingTop = (this.viewHeight - ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height"))) / 2.0f;
        initBitmap();
        initPath(this.viewWidth, this.viewHeight);
    }

    private void initBitmap() {
        this.honorLevelBm = Bitmap.createBitmap((int) ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")), (int) ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height")), Bitmap.Config.ARGB_8888);
        this.honorLevelRect = new Rect(0, 0, this.honorLevelBm.getWidth(), this.honorLevelBm.getHeight());
        this.starBm = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        this.starRect = new Rect(0, 0, this.starBm.getWidth(), this.starBm.getHeight());
        Bitmap decodeResource = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_mid, "drawable", "ttlive_bg_user_entry_level_mid"));
        this.bgBitmap = decodeResource;
        byte[] ninePatchChunk = decodeResource.getNinePatchChunk();
        this.bgRectF = new RectF(0.0f, 0.0f, this.viewWidth, this.viewHeight);
        if (this.isRTL) {
            this.starBm = com.bytedance.android.livesdk.gift.effect.c.a.a.c(this.starBm);
            this.bgBitmap = com.bytedance.android.livesdk.gift.effect.c.a.a.c(this.bgBitmap);
            float f = this.starPadding;
            this.starDrawRect = new RectF(f, f, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_width, "dimen", "ttlive_user_enter_star_width")) + f, this.starPadding + ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_height, "dimen", "ttlive_user_enter_star_height")));
            this.honorLevelDrawRect = new RectF((this.viewWidth - this.honorPaddingLeft) - ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")), this.honorPaddingTop, this.viewWidth - this.honorPaddingLeft, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height")) + this.honorPaddingTop);
        } else {
            float dimension = (this.viewWidth - this.starPadding) - ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_width, "dimen", "ttlive_user_enter_star_width"));
            float f2 = this.starPadding;
            this.starDrawRect = new RectF(dimension, f2, this.viewWidth - f2, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_height, "dimen", "ttlive_user_enter_star_height")) + f2);
            this.honorLevelDrawRect = new RectF(this.honorPaddingLeft, this.honorPaddingTop, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")) + this.honorPaddingLeft, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height")) + this.honorPaddingTop);
        }
        this.ninePatch = new NinePatch(this.bgBitmap, ninePatchChunk, null);
    }

    private void initPath(float f, float f2) {
        int i = ((int) f2) / 2;
        float f3 = f2 - 1.0f;
        RectF rectF = new RectF(1.0f, 1.0f, f3, f3);
        this.mPathBg.moveTo(f, 1.0f);
        this.mPathBg.lineTo(i, 1.0f);
        this.mPathBg.arcTo(rectF, PATH_START_ANGLE, PATH_SWEEP_ANGLE, true);
        this.mPathBg.lineTo(f, 1.0f);
        this.mPathBg.lineTo(f, f3);
        this.mPathBg.close();
    }

    public void setupUI(com.bytedance.android.livesdk.gift.effect.entry.e.a aVar) {
        this.grade = aVar.i();
        initDescription(aVar.b());
        this.viewWidth = measureViewWidth();
        this.viewHeight = measureViewHeight();
        int i = this.grade;
        if (i == 0) {
            this.bgBitmap = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_top, "drawable", "ttlive_bg_user_entry_level_top"));
            this.starBm = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        } else if (i == 2) {
            this.bgBitmap = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_high, "drawable", "ttlive_bg_user_entry_level_high"));
            this.starBm = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_gold, "drawable", "ttlive_ic_star_gold"));
        } else {
            this.bgBitmap = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_user_entry_level_mid, "drawable", "ttlive_bg_user_entry_level_mid"));
            this.starBm = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_star_white, "drawable", "ttlive_ic_star_white"));
        }
        byte[] ninePatchChunk = this.bgBitmap.getNinePatchChunk();
        this.bgRectF = new RectF(0.0f, 0.0f, this.viewWidth, this.viewHeight);
        if (this.isRTL) {
            this.starBm = com.bytedance.android.livesdk.gift.effect.c.a.a.c(this.starBm);
            this.bgBitmap = com.bytedance.android.livesdk.gift.effect.c.a.a.c(this.bgBitmap);
            float f = this.starPadding;
            this.starDrawRect = new RectF(f, f, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_width, "dimen", "ttlive_user_enter_star_width")) + f, this.starPadding + ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_height, "dimen", "ttlive_user_enter_star_height")));
            this.honorLevelDrawRect = new RectF((this.viewWidth - this.honorPaddingLeft) - ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")), this.honorPaddingTop, this.viewWidth - this.honorPaddingLeft, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height")) + this.honorPaddingTop);
        } else {
            float dimension = (this.viewWidth - this.starPadding) - ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_width, "dimen", "ttlive_user_enter_star_width"));
            float f2 = this.starPadding;
            this.starDrawRect = new RectF(dimension, f2, this.viewWidth - f2, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_height, "dimen", "ttlive_user_enter_star_height")) + f2);
            this.honorLevelDrawRect = new RectF(this.honorPaddingLeft, this.honorPaddingTop, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")) + this.honorPaddingLeft, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_height, "dimen", "ttlive_user_enter_honor_height")) + this.honorPaddingTop);
        }
        this.ninePatch = new NinePatch(this.bgBitmap, ninePatchChunk, null);
        if (this.grade == 0) {
            this.honorLevelBm = BitmapFactory.decodeResource(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_user_entry_top_10_cn, "drawable", "ttlive_ic_user_entry_top_10_cn"));
            this.honorLevelRect = new Rect(0, 0, this.honorLevelBm.getWidth(), this.honorLevelBm.getHeight());
        } else {
            x.a(aVar.h(), 0, 0, new z.b() { // from class: com.bytedance.android.livesdk.gift.effect.entry.view.UserEnterView.1
                public void a(Exception exc) {
                }

                public void a(Bitmap bitmap) {
                    if (bitmap != null) {
                        UserEnterView.this.honorLevelBm = bitmap;
                        UserEnterView.this.honorLevelRect = new Rect(0, 0, UserEnterView.this.honorLevelBm.getWidth(), UserEnterView.this.honorLevelBm.getHeight());
                    }
                }
            });
        }
        initPath(this.viewWidth, this.viewHeight);
        requestLayout();
    }

    private void initDescription(String str) {
        this.descriptionStr = str;
        this.textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_description_text_size, "dimen", "ttlive_user_enter_description_text_size")));
        float measureText = this.textPaint.measureText(this.descriptionStr);
        float dimension = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_description_max_length, "dimen", "ttlive_user_enter_description_max_length"));
        if (measureText > dimension) {
            while (measureText > dimension) {
                String str2 = this.descriptionStr;
                String subString = subString(this.descriptionStr, 0, str2.codePointCount(0, str2.length()) - 1);
                this.descriptionStr = subString;
                measureText = this.textPaint.measureText(subString);
            }
            this.descriptionStr += "…";
        }
        if (this.grade == 2) {
            this.descriptionStr += " " + ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_high, "string", "ttlive_entry_description_level_high"));
            this.descTextColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_gold, "color", "ttlive_user_enter_text_color_gold"));
            return;
        }
        this.descriptionStr += " " + ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_entry_description_level_mid, "string", "ttlive_entry_description_level_mid"));
        this.descTextColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_normal, "color", "ttlive_user_enter_text_color_normal"));
    }

    private String subString(String str, int i, int i2) {
        return str.substring(str.offsetByCodePoints(0, i), str.offsetByCodePoints(0, i2));
    }

    private float measureViewWidth() {
        float dimension = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_padding_6, "dimen", "ttlive_user_enter_padding_6"));
        this.textPaint.setTextSize(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_description_text_size, "dimen", "ttlive_user_enter_description_text_size")));
        float dimension2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")) + dimension + dimension + this.textPaint.measureText(this.descriptionStr) + dimension + ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_star_width, "dimen", "ttlive_user_enter_star_width")) + dimension;
        if (dimension2 <= ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_bg_width_min, "dimen", "ttlive_user_enter_bg_width_min"))) {
            dimension2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_bg_width_min, "dimen", "ttlive_user_enter_bg_width_min"));
        }
        this.textPaint.setTextAlign(Paint.Align.LEFT);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f = fontMetrics.top;
        this.baseLineY = ((int) ((this.viewHeight - f) - fontMetrics.bottom)) / 2;
        this.textWidth = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_honor_width, "dimen", "ttlive_user_enter_honor_width")) + dimension + dimension;
        return dimension2;
    }

    private float measureViewHeight() {
        return ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_bg_height, "dimen", "ttlive_user_enter_bg_height"));
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.viewWidth = measureViewWidth();
        float measureViewHeight = measureViewHeight();
        this.viewHeight = measureViewHeight;
        setMeasuredDimension((int) this.viewWidth, (int) measureViewHeight);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isStopDraw) {
            return;
        }
        this.ninePatch.draw(canvas, this.bgRectF);
        this.mPaint.reset();
        this.mPaint.setAntiAlias(true);
        canvas.drawBitmap(this.honorLevelBm, this.honorLevelRect, this.honorLevelDrawRect, this.mPaint);
        this.textPaint.setColor(this.descTextColor);
        canvas.drawText(this.descriptionStr, this.textWidth, this.baseLineY, this.textPaint);
        canvas.drawBitmap(this.starBm, this.starRect, this.starDrawRect, this.mPaint);
        if (this.isPlayLight) {
            this.lightComposeCanvas.drawPaint(this.clearPaint);
            if (this.isRTL) {
                this.mLightTranslate -= LIGHT_MATRIX_TRANSLATE_STEP;
            } else {
                this.mLightTranslate += LIGHT_MATRIX_TRANSLATE_STEP;
            }
            this.mGradientMatrix.setTranslate(this.mLightTranslate, 0.0f);
            this.lightMaskShader.setLocalMatrix(this.mGradientMatrix);
            ComposeShader composeShader = new ComposeShader(this.lightShader, this.lightMaskShader, PorterDuff.Mode.DST_ATOP);
            this.composeLightShader = composeShader;
            this.mPaint.setShader(composeShader);
            this.lightComposeCanvas.drawPath(this.mPathBg, this.mPaint);
            this.mPaint.setAlpha(COLOR_ALPHA_128);
            canvas.drawBitmap(this.lightComposeBm, 0.0f, 0.0f, this.mPaint);
            float f = this.mLightTranslate;
            float f2 = this.viewWidth;
            if (f >= f2 * MATRIX_TRANSLATE_RAGE) {
                this.isPlayLight = false;
                this.mLightTranslate = (-f2) / 2.0f;
            }
        }
        if (this.isPlayLine) {
            if (this.isRTL) {
                this.mLineTranslate -= LINE_MATRIX_TRANSLATE_STEP;
            } else {
                this.mLineTranslate += LINE_MATRIX_TRANSLATE_STEP;
            }
            this.mLineMatrix.setTranslate(this.mLineTranslate, 0.0f);
            this.lineBitmapShader.setLocalMatrix(this.mLineMatrix);
            this.mPaint.setAlpha(COLOR_ALPHA_240);
            this.mPaint.setShader(this.lineBitmapShader);
            canvas.drawPath(this.mPathBg, this.mPaint);
            float f3 = this.mLineTranslate;
            float f4 = this.viewWidth;
            if (f3 >= f4 * 4.0f) {
                this.isPlayLine = false;
                this.mLineTranslate = -f4;
            }
        }
        if (this.isPlayLight || this.isPlayLine) {
            float f5 = this.mLightTranslate;
            float f6 = this.viewWidth;
            if (f5 <= MATRIX_TRANSLATE_RAGE * f6 || this.mLineTranslate <= f6 * 4.0f) {
                postInvalidateDelayed(20L);
            }
        }
    }

    public void playAnim() {
        if (this.grade == 2) {
            playLineAnim();
        } else {
            playLightAnim();
        }
    }

    public void playLightAnim() {
        if (this.isPlayLight) {
            return;
        }
        this.isPlayLight = true;
        int color = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_light_white, "color", "ttlive_user_enter_light_white"));
        int color2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_ff, "color", "ttlive_user_enter_mask_alpha_ff"));
        int color3 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_mask_alpha_00, "color", "ttlive_user_enter_mask_alpha_00"));
        this.mGradientMatrix = new Matrix();
        this.mLightTranslate = this.isRTL ? this.viewWidth : 0.0f;
        this.lightShader = new LinearGradient(0.0f, 0.0f, this.viewWidth, this.viewHeight, color, color, Shader.TileMode.CLAMP);
        this.lightMaskShader = new LinearGradient(0.0f, 0.0f, LIGHT_MATRIX_TRANSLATE_STEP, 7.0f, new int[]{color3, color2, color3}, new float[]{0.0f, COLOR_POSITION_05, 1.0f}, Shader.TileMode.CLAMP);
        this.composeLightShader = new ComposeShader(this.lightShader, this.lightMaskShader, PorterDuff.Mode.DST_ATOP);
        this.lightComposeBm = Bitmap.createBitmap((int) this.viewWidth, (int) this.viewHeight, Bitmap.Config.ARGB_8888);
        this.lightComposeCanvas = new Canvas(this.lightComposeBm);
        invalidate();
    }

    public void playLineAnim() {
        if (this.isPlayLine) {
            return;
        }
        this.isPlayLine = true;
        this.mLineMatrix = new Matrix();
        this.mLineTranslate = (this.isRTL ? this.viewWidth : -this.viewWidth) * 3.0f;
        this.lineColor = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_user_enter_text_color_gold, "color", "ttlive_user_enter_text_color_gold"));
        this.lineShader = new LinearGradient(0.0f, 0.0f, this.viewWidth * 4.0f, 0.0f, ColorUtils.setAlphaComponent(this.lineColor, 180), ColorUtils.setAlphaComponent(this.lineColor, 180), Shader.TileMode.CLAMP);
        this.lineBitmap = Bitmap.createBitmap((int) (this.viewWidth * 4.0f), (int) this.viewHeight, Bitmap.Config.ARGB_8888);
        this.lineCanvas = new Canvas(this.lineBitmap);
        this.lineBitmapShader = new BitmapShader(this.lineBitmap, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        float f = this.viewWidth / 4.0f;
        float f2 = this.viewHeight / 4.0f;
        float dimension = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_line_width, "dimen", "ttlive_user_enter_line_width"));
        float dimension2 = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDimension(ZeusTransformUtils.mapRes(R.dimen.ttlive_user_enter_line_height, "dimen", "ttlive_user_enter_line_height"));
        float f3 = f * 2.0f;
        float f4 = f2 * 2.0f;
        float f5 = f3 + dimension;
        float f6 = f * 1.0f;
        float f7 = f2 * 3.0f;
        float f8 = 0.0f * f;
        float f9 = this.viewWidth;
        float f10 = f8 + dimension;
        float f11 = f * 3.0f;
        float f12 = f2 * 1.0f;
        float f13 = dimension + f11;
        this.lineCanvas.drawPaint(this.clearPaint);
        this.linePaint.setShader(this.lineShader);
        this.linePaint.setStrokeWidth(dimension2);
        this.lineCanvas.drawLines(new float[]{f3, f4, f5, f4, f6, f7, f6 + dimension, f7, f8 + f9, f4, f10 + f9, f4, f3 + f9, f7, f5 + f9, f7, f11 + f9, f12, f13 + f9, f12, (f9 * 2.0f) + f8, f7, f10 + (f9 * 2.0f), f7, (f9 * 2.0f) + f11, f12, (2.0f * f9) + f13, f12, f8 + (f9 * 3.0f), f7, f10 + (f9 * 3.0f), f7, f11 + (f9 * 3.0f), f12, f13 + (f9 * 3.0f), f12}, this.linePaint);
        invalidate();
    }

    public void stopDraw() {
        this.isStopDraw = true;
    }
}
