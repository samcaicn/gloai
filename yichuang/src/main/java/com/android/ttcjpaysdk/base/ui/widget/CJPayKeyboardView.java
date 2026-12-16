package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayKeyboardView extends KeyboardView implements KeyboardView.OnKeyboardActionListener {
    private static final int KEY_EMPTY = -300;
    private static final int KEY_INSURANCE_TIPS = -500;
    private static final int KEY_X = -10;
    private static final String TAG = "PwdKeyboardView";
    private InsuranceConfiguration insuranceConfiguration;
    private Bitmap insuranceIcon;
    private Rect keyIconRect;
    private OnKeyListener listener;
    private OnDoneListener onDoneListener;
    private boolean showX;
    private Paint textPaint;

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
    public CJPayKeyboardView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayKeyboardView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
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
            r2.init(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void init(Context context, AttributeSet attributeSet) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AttributeSet attributeSet2 = (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite");
        setKeyboard(new Keyboard(context2, ZeusTransformUtils.mapRes(R.xml.cj_pay_key_board_number, "xml", "cj_pay_key_board_number")));
        setEnabled(true);
        setFocusable(true);
        setPreviewEnabled(false);
        setOnKeyboardActionListener(this);
        initTextPaint();
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, R.styleable.CJPayKeyboardView);
        this.showX = obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.CJPayKeyboardView_CJPayShowX, "styleable", "CJPayKeyboardView_CJPayShowX"), false);
        obtainStyledAttributes.recycle();
    }

    private void setInsuranceImage() {
        InsuranceConfiguration insuranceConfig = CJPaySettingsManager.getInstance().getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (!insuranceConfig.show || TextUtils.isEmpty(this.insuranceConfiguration.keyboard_icon)) {
            return;
        }
        ImageLoader.INSTANCE.getInstance().loadImage(this.insuranceConfiguration.keyboard_icon, new ImageLoader.OnImageLoaderStatusListener() { // from class: com.android.ttcjpaysdk.base.ui.widget.CJPayKeyboardView.1
            @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
            public void loadError(Bitmap bitmap) {
            }

            @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
            public void loadSuccess(Bitmap bitmap) {
                if (bitmap == null || bitmap.isRecycled()) {
                    return;
                }
                CJPayKeyboardView.this.insuranceIcon = bitmap;
                CJPayKeyboardView.this.invalidate();
            }
        });
    }

    public void showDone() {
        setKeyboard(new Keyboard((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.xml.cj_pay_key_board_number_contains_done, "xml", "cj_pay_key_board_number_contains_done")));
        setInsuranceImage();
    }

    public void showInsurance() {
        InsuranceConfiguration insuranceConfig = CJPaySettingsManager.getInstance().getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (!insuranceConfig.show || TextUtils.isEmpty(this.insuranceConfiguration.keyboard_icon)) {
            return;
        }
        setKeyboard(new Keyboard((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.xml.cj_pay_key_board_number_with_insurance, "xml", "cj_pay_key_board_number_with_insurance")));
        setInsuranceImage();
    }

    public void showX() {
        this.showX = true;
        invalidate();
    }

    public void hideX() {
        this.showX = false;
        invalidate();
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<Keyboard.Key> it = getKeyboard().getKeys().iterator();
        while (it.hasNext()) {
            Keyboard.Key key = (Keyboard.Key) ZeusTransformUtils.preCheckCast(it.next(), Keyboard.Key.class, "com.byted.broadcast.lite");
            if (key.codes[0] == KEY_X) {
                drawKeyBackground(key, canvas);
                if (this.showX) {
                    drawKeyLabel(key, canvas, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 22.0f), 0);
                }
            }
            if (key.codes[0] == -4) {
                drawKeyBackground(key, canvas);
                drawKeyLabel(key, canvas, CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 16.0f), key.width / 3);
            }
            if (key.codes[0] == KEY_EMPTY) {
                drawKeyBackground(key, canvas);
            }
            if (key.codes[0] == -5) {
                drawKeyBackground(key, canvas);
                drawKeyIcon(key, canvas, ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_icon_pwd_delete, "drawable", "cj_pay_icon_pwd_delete")));
            }
            if (key.codes[0] == KEY_INSURANCE_TIPS) {
                drawKeyBackground(key, canvas);
                if (this.insuranceConfiguration.show) {
                    drawInsuranceView(canvas, this.insuranceIcon);
                }
            }
        }
    }

    private void drawKeyBackground(Keyboard.Key key, Canvas canvas) {
        Drawable drawable = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDrawable(ZeusTransformUtils.mapRes(R.drawable.cj_pay_bg_pwd_delete_and_empty_key_board, "drawable", "cj_pay_bg_pwd_delete_and_empty_key_board"));
        drawable.setBounds(key.x, key.y, key.x + key.width, key.y + key.height);
        drawable.draw(canvas);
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

    private void drawKeyIcon(Keyboard.Key key, Canvas canvas, Drawable drawable) {
        if (drawable == null) {
            return;
        }
        Rect rect = this.keyIconRect;
        if (rect == null || rect.isEmpty()) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > key.width) {
                int i = key.width;
                intrinsicHeight = (int) (((i * 1.0f) / intrinsicWidth) * intrinsicHeight);
                intrinsicWidth = i;
            } else if (intrinsicHeight > key.height) {
                int i2 = key.height;
                intrinsicWidth = (int) (((i2 * 1.0f) / intrinsicHeight) * intrinsicWidth);
                intrinsicHeight = i2;
            }
            int i3 = (key.x + (key.width / 2)) - (intrinsicWidth / 2);
            int i4 = (key.y + (key.height / 2)) - (intrinsicHeight / 2);
            this.keyIconRect = new Rect(i3, i4, intrinsicWidth + i3, intrinsicHeight + i4);
        }
        Rect rect2 = this.keyIconRect;
        if (rect2 == null || rect2.isEmpty()) {
            return;
        }
        drawable.setBounds(this.keyIconRect);
        drawable.draw(canvas);
    }

    private void drawKeyLabel(Keyboard.Key key, Canvas canvas, int i, int i2) {
        if (key.label != null) {
            this.textPaint.setTextSize(i);
            Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
            canvas.drawText(key.label.toString(), key.x + (key.width / 2) + i2, (float) (((key.y + (key.height / 2.0d)) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f)) - fontMetrics.bottom), this.textPaint);
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onKey(int i, int[] iArr) {
        if (i == KEY_INSURANCE_TIPS) {
            return;
        }
        if (i == KEY_X) {
            if (this.showX) {
                this.listener.onInput("X");
                return;
            }
            return;
        }
        OnKeyListener onKeyListener = this.listener;
        if (onKeyListener != null) {
            if (i == -5) {
                onKeyListener.onDelete();
                return;
            }
            if (i != -4) {
                if (i != KEY_EMPTY) {
                    onKeyListener.onInput(String.valueOf((char) i));
                }
            } else {
                OnDoneListener onDoneListener = this.onDoneListener;
                if (onDoneListener != null) {
                    onDoneListener.onDone();
                }
            }
        }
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
        this.textPaint.setTextSize(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 24.0f));
        this.textPaint.setColor(ContextCompat.getColor((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34")));
    }
}
