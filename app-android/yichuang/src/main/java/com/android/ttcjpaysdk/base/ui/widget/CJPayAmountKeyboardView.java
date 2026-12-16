package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.theme.CJPayThemeUtils;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayAmountKeyboardView extends KeyboardView implements KeyboardView.OnKeyboardActionListener {
    private static final int KEY_EMPTY = -9999;
    private static final int KEY_INSURANCE_TIPS = -600;
    private static final String TAG = "AmountKeyboardView";
    public static final int THEME_MODE_DARK = 1;
    public static final int THEME_MODE_LIGHT = 0;
    private boolean enablePressed;
    private InsuranceConfiguration insuranceConfiguration;
    private Bitmap insuranceIcon;
    private OnKeyListener listener;
    private float mDisableAlpha;
    private OnDoneListener onDoneListener;
    private Paint textPaint;
    private int themeMode;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDoneListener {
        void onDone();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnKeyListener {
        void onDelete();

        void onInput(String str);
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onPress(int i) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onRelease(int i) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onText(CharSequence charSequence) {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeDown() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeLeft() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeRight() {
    }

    @Override // android.inputmethodservice.KeyboardView, android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void swipeUp() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayAmountKeyboardView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r0 = 0
            r2.enablePressed = r0
            r1 = 1056964608(0x3f000000, float:0.5)
            r2.mDisableAlpha = r1
            r2.themeMode = r0
            r2.initTheme(r3)
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayAmountKeyboardView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayAmountKeyboardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r5 = 0
            r2.enablePressed = r5
            r0 = 1056964608(0x3f000000, float:0.5)
            r2.mDisableAlpha = r0
            r2.themeMode = r5
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayAmountKeyboardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void initTheme(Context context) {
        if (CJPayThemeManager.getInstance().isThemeLight((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"))) {
            this.themeMode = 0;
        } else {
            this.themeMode = 1;
        }
    }

    private void init(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        setKeyboard(new Keyboard(context2, ZeusTransformUtils.mapRes(R.xml.cj_pay_amount_key_board_number, "xml", "cj_pay_amount_key_board_number")));
        setEnabled(true);
        setFocusable(true);
        setPreviewEnabled(false);
        setOnKeyboardActionListener(this);
        initTextPaint();
    }

    public void setEnableDone(boolean z) {
        this.enablePressed = z;
        invalidate();
    }

    private void setInsuranceImage() {
        String str;
        InsuranceConfiguration insuranceConfig = CJPaySettingsManager.getInstance().getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (insuranceConfig.show) {
            int i = this.themeMode;
            if (i == 0) {
                if (!TextUtils.isEmpty(this.insuranceConfiguration.light_amount_keyboard_icon)) {
                    str = this.insuranceConfiguration.light_amount_keyboard_icon;
                }
                str = null;
            } else if (i == 1) {
                if (!TextUtils.isEmpty(this.insuranceConfiguration.dark_amount_keyboard_icon)) {
                    str = this.insuranceConfiguration.dark_amount_keyboard_icon;
                }
                str = null;
            } else {
                if (!TextUtils.isEmpty(this.insuranceConfiguration.light_amount_keyboard_icon)) {
                    str = this.insuranceConfiguration.light_amount_keyboard_icon;
                }
                str = null;
            }
            ImageLoader.INSTANCE.getInstance().loadImage(str, new ImageLoader.OnImageLoaderStatusListener() { // from class: com.android.ttcjpaysdk.base.ui.widget.CJPayAmountKeyboardView.1
                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadError(Bitmap bitmap) {
                }

                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadSuccess(Bitmap bitmap) {
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    CJPayAmountKeyboardView.this.insuranceIcon = bitmap;
                    CJPayAmountKeyboardView.this.invalidate();
                }
            });
        }
    }

    public void showInsurance() {
        InsuranceConfiguration insuranceConfig = CJPaySettingsManager.getInstance().getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (!insuranceConfig.show || TextUtils.isEmpty(this.insuranceConfiguration.keyboard_icon)) {
            return;
        }
        setKeyboard(new Keyboard((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.xml.cj_pay_amount_key_board_number_with_insurance, "xml", "cj_pay_amount_key_board_number_with_insurance")));
        setInsuranceImage();
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<Keyboard.Key> it = getKeyboard().getKeys().iterator();
        while (it.hasNext()) {
            Keyboard.Key key = (Keyboard.Key) ZeusTransformUtils.preCheckCast(it.next(), Keyboard.Key.class, "com.byted.broadcast.lite");
            if (key.codes[0] != -4 && key.codes[0] != -5 && key.codes[0] != KEY_EMPTY && key.codes[0] != KEY_INSURANCE_TIPS) {
                drawKeyBackground(key, canvas);
                drawKeyLabel(key, canvas);
            }
            if (key.codes[0] == -4) {
                drawDoneKeyBackground(key, canvas, this.enablePressed);
                drawKeyWriteLabel(key, canvas, this.enablePressed);
            }
            if (key.codes[0] == -5) {
                drawKeyBackground(key, canvas);
                if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
                    drawKeyIcon(key, canvas, CJPayThemeUtils.getDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.attr.cj_pay_keyboard_delete, "attr", "cj_pay_keyboard_delete")));
                }
            }
            if (key.codes[0] == KEY_INSURANCE_TIPS && this.insuranceConfiguration.show) {
                drawInsuranceView(canvas, this.insuranceIcon);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void drawDoneKeyBackground(android.inputmethodservice.Keyboard.Key r15, android.graphics.Canvas r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayAmountKeyboardView.drawDoneKeyBackground(android.inputmethodservice.Keyboard$Key, android.graphics.Canvas, boolean):void");
    }

    private void drawInsuranceView(Canvas canvas, Bitmap bitmap) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null || bitmap == null) {
            return;
        }
        int dipToPX = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 182.0f);
        int dipToPX2 = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f);
        int screenWidth = (CJPayBasicUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) - dipToPX) / 2;
        int dipToPX3 = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 15.0f);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite"), bitmap);
        bitmapDrawable.setBounds(screenWidth, dipToPX3, dipToPX + screenWidth, dipToPX2 + dipToPX3);
        bitmapDrawable.draw(canvas);
    }

    private void drawKeyBackground(Keyboard.Key key, Canvas canvas) {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) != null) {
            StateListDrawable drawable = getDrawable(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 5.0f), CJPayThemeUtils.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.attr.cj_pay_keyboard_bg_normal_amount, "attr", "cj_pay_keyboard_bg_normal_amount")), CJPayThemeUtils.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.attr.cj_pay_keyboard_bg_pressed_amount, "attr", "cj_pay_keyboard_bg_pressed_amount")), 2);
            int[] currentDrawableState = key.getCurrentDrawableState();
            if (key.codes[0] != 0) {
                drawable.setState(currentDrawableState);
            }
            drawable.setBounds(key.x, key.y, key.x + key.width, key.y + key.height);
            drawable.draw(canvas);
        }
    }

    private void drawKeyIcon(Keyboard.Key key, Canvas canvas, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int dipToPX = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f);
        int dipToPX2 = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f);
        int i = key.x + ((key.width - dipToPX) / 2);
        int i2 = key.y + ((key.height - dipToPX2) / 2);
        Rect rect = new Rect(i, i2, dipToPX + i, dipToPX2 + i2);
        if (rect.isEmpty()) {
            return;
        }
        drawable.setBounds(rect.left, rect.top, rect.right, rect.bottom);
        drawable.draw(canvas);
    }

    private void drawKeyLabel(Keyboard.Key key, Canvas canvas) {
        if (key.label != null) {
            this.textPaint.setColor(CJPayThemeUtils.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.attr.cj_pay_keyboard_text_color, "attr", "cj_pay_keyboard_text_color")));
            this.textPaint.setAntiAlias(true);
            this.textPaint.setTextSize(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f));
            Rect rect = new Rect(key.x, key.y, key.x + key.width, key.y + key.height);
            Paint.FontMetricsInt fontMetricsInt = this.textPaint.getFontMetricsInt();
            canvas.drawText(key.label.toString(), rect.centerX(), (((rect.bottom + rect.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.textPaint);
        }
    }

    private void drawKeyWriteLabel(Keyboard.Key key, Canvas canvas, boolean z) {
        if (key.label != null) {
            this.textPaint.setColor(z ? ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.cj_pay_color_white, "color", "cj_pay_color_white")) : getColorWithAlpha(this.mDisableAlpha, ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.cj_pay_color_white, "color", "cj_pay_color_white"))));
            this.textPaint.setAntiAlias(true);
            this.textPaint.setFakeBoldText(true);
            this.textPaint.setTextSize(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 18.0f));
            Rect rect = new Rect(key.x, key.y, key.x + key.width, key.y + key.height);
            Paint.FontMetricsInt fontMetricsInt = this.textPaint.getFontMetricsInt();
            canvas.drawText(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getString(ZeusTransformUtils.mapRes(R.string.cj_pay_amount_key_board_view, "string", "cj_pay_amount_key_board_view")), rect.centerX(), (((rect.bottom + rect.top) - fontMetricsInt.bottom) - fontMetricsInt.top) / 2, this.textPaint);
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onKey(int i, int[] iArr) {
        OnKeyListener onKeyListener = this.listener;
        if (onKeyListener == null || i == KEY_INSURANCE_TIPS) {
            return;
        }
        if (i == -5) {
            onKeyListener.onDelete();
            return;
        }
        if (i == -4) {
            OnDoneListener onDoneListener = this.onDoneListener;
            if (onDoneListener == null || !this.enablePressed) {
                return;
            }
            onDoneListener.onDone();
            return;
        }
        onKeyListener.onInput(String.valueOf((char) i));
    }

    public void setOnKeyListener(OnKeyListener onKeyListener) {
        this.listener = (OnKeyListener) ZeusTransformUtils.wrapperContextForParams(onKeyListener, OnKeyListener.class, "com.byted.broadcast.lite");
    }

    public void setOnDoneListener(OnDoneListener onDoneListener) {
        this.onDoneListener = (OnDoneListener) ZeusTransformUtils.wrapperContextForParams(onDoneListener, OnDoneListener.class, "com.byted.broadcast.lite");
    }

    private void initTextPaint() {
        Paint paint = new Paint(1);
        this.textPaint = paint;
        paint.setTextAlign(Paint.Align.CENTER);
    }

    private int getColorWithAlpha(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255.0f))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK);
    }

    public StateListDrawable getDrawable(String str, int i, int i2, int i3, int i4, int i5) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (!TextUtils.isEmpty(str)) {
            GradientDrawable createDrawable = createDrawable(i, i2, 5);
            GradientDrawable createDrawable2 = createDrawable(i3, i4, 5);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_window_focused}, createDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed, -16842908}, createDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, createDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, createDrawable2);
            stateListDrawable.addState(new int[0], createDrawable);
            return stateListDrawable;
        }
        GradientDrawable createDrawable3 = createDrawable(i, i2, 5);
        GradientDrawable createDrawable4 = createDrawable(i3, i4, 5);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_window_focused}, createDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, -16842908}, createDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, createDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_focused}, createDrawable4);
        stateListDrawable.addState(new int[0], createDrawable3);
        return stateListDrawable;
    }

    public static StateListDrawable getDrawable(int i, int i2, int i3, int i4) {
        float[] fArr;
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (i != 0) {
            if (i4 == -1) {
                float f = i;
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else if (i4 == 0) {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
            } else if (i4 == 1) {
                float f2 = i;
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, 0.0f, 0.0f};
            } else if (i4 == 2) {
                float f3 = i;
                fArr = new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
            } else {
                float f4 = i;
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f, f4, f4, f4, f4};
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setColor(i2);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadii(fArr);
            gradientDrawable2.setColor(i3);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_window_focused}, gradientDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed, -16842908}, gradientDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, gradientDrawable2);
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable);
            return stateListDrawable;
        }
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(i2);
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setColor(i3);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, android.R.attr.state_window_focused}, gradientDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed, -16842908}, gradientDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_selected}, gradientDrawable4);
        stateListDrawable.addState(new int[]{android.R.attr.state_focused}, gradientDrawable4);
        stateListDrawable.addState(new int[0], gradientDrawable3);
        return stateListDrawable;
    }

    public GradientDrawable createDrawable(int i, int i2, int i3) {
        float dipToPX = CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i3);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i, i2});
        gradientDrawable.setCornerRadii(new float[]{dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX, dipToPX});
        return gradientDrawable;
    }
}
