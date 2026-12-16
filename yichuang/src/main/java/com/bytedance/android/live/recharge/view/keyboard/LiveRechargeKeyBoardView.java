package com.bytedance.android.live.recharge.view.keyboard;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.Keyboard;
import android.inputmethodservice.KeyboardView;
import android.text.TextUtils;
import android.util.Log;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveRechargeKeyBoardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u000e\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001HB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002J \u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000eH\u0002J2\u0010&\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\tH\u0002J0\u0010+\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002J\u0018\u0010/\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u00100\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u00101\u001a\u00020\u001cH\u0002J\u0010\u00102\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$H\u0016J\u0018\u00103\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u000206H\u0016J\u0010\u00107\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\tH\u0016J\u0010\u00108\u001a\u00020\u001c2\u0006\u00104\u001a\u00020\tH\u0016J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;H\u0016J\u000e\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020\fJ\u000e\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u000eJ\u000e\u0010@\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020\u0010J\u001e\u0010B\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u0010C\u001a\u00020\u0019J\b\u0010D\u001a\u00020\u001cH\u0016J\b\u0010E\u001a\u00020\u001cH\u0016J\b\u0010F\u001a\u00020\u001cH\u0016J\b\u0010G\u001a\u00020\u001cH\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/bytedance/android/live/recharge/view/keyboard/LiveRechargeKeyBoardView;", "Landroid/inputmethodservice/KeyboardView;", "Landroid/inputmethodservice/KeyboardView$OnKeyboardActionListener;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mDoneLabel", "", "mInputEmpty", "", "mInputListener", "Lcom/bytedance/android/live/recharge/view/keyboard/IKeyboardInputListener;", "mKeyIconRect", "Landroid/graphics/Rect;", "mNumberKeyOffsetX", "mTextColor", "mTextPaint", "Landroid/graphics/Paint;", "mTextSize", "mTypeFace", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "changePaintTextSize", "", "s", "defaultSize", "keyWidth", "drawDoneKeyBackground", "key", "Landroid/inputmethodservice/Keyboard$Key;", "canvas", "Landroid/graphics/Canvas;", "isEmpty", "drawKeyIcon", "iconDrawable", "Landroid/graphics/drawable/Drawable;", "height", "width", "drawKeyLabel", "textSize", "textColor", "offsetX", "drawNumberKeyBackground", "init", "initTextPaint", "onDraw", "onKey", "primaryCode", "keyCodes", "", "onPress", "onRelease", "onText", "text", "", "setDoneLabel", "label", "setInputStatus", "inputEmpty", "setKeyboardListener", "listener", "setResources", "typeFace", "swipeDown", "swipeLeft", "swipeRight", "swipeUp", "Companion", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveRechargeKeyBoardView extends KeyboardView implements KeyboardView.OnKeyboardActionListener {
    public static final a a = new a(null);
    private static final int k = an.a(18.0f);
    private static final int l = an.a(15.0f);
    private static final int m = an.a(20.0f);
    private static final int n = an.a(15.0f);
    private static final int o = an.a(6.0f);
    private static final int p = -1;
    private static final int q = an.b(ZeusTransformUtils.mapRes(R.color.ttlive_recharge_diamond_color, "color", "ttlive_recharge_diamond_color"));
    private Paint b;
    private Rect c;
    private int d;
    private int e;
    private int f;
    private Typeface g;
    private String h;
    private boolean i;
    private IKeyboardInputListener j;

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onRelease(int primaryCode) {
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onText(CharSequence text) {
        l.d((CharSequence) ZeusTransformUtils.wrapperContextForParams(text, CharSequence.class, "com.byted.broadcast.lite"), "text");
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

    /* compiled from: LiveRechargeKeyBoardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u000e\u0010\u0011\u001a\u00020\u0012X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/recharge/view/keyboard/LiveRechargeKeyBoardView$Companion;", "", "()V", "DELETE_ICON_HEIGHT", "", "getDELETE_ICON_HEIGHT", "()I", "DELETE_ICON_WIDTH", "getDELETE_ICON_WIDTH", "DONE_TEXT_COLOR", "getDONE_TEXT_COLOR", "DONE_TEXT_SIZE", "getDONE_TEXT_SIZE", "NUMBER_TEXT_COLOR", "getNUMBER_TEXT_COLOR", "NUMBER_TEXT_SIZE", "getNUMBER_TEXT_SIZE", "TAG", "", "TEXT_MARGIN_LEFT", "getTEXT_MARGIN_LEFT", "liverecharge-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveRechargeKeyBoardView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4)
            r4 = 1099956224(0x41900000, float:18.0)
            int r4 = com.bytedance.android.live.core.utils.an.a(r4)
            r2.e = r4
            int r4 = com.byted.broadcast.lite.R.color.ttlive_recharge_diamond_color
            java.lang.String r0 = "color"
            java.lang.String r1 = "ttlive_recharge_diamond_color"
            int r4 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r4, r0, r1)
            int r4 = com.bytedance.android.live.core.utils.an.b(r4)
            r2.f = r4
            android.graphics.Typeface r4 = android.graphics.Typeface.DEFAULT_BOLD
            r2.g = r4
            java.lang.String r4 = ""
            r2.h = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.view.keyboard.LiveRechargeKeyBoardView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void setKeyboardListener(IKeyboardInputListener iKeyboardInputListener) {
        IKeyboardInputListener iKeyboardInputListener2 = (IKeyboardInputListener) ZeusTransformUtils.wrapperContextForParams(iKeyboardInputListener, IKeyboardInputListener.class, "com.byted.broadcast.lite");
        l.d(iKeyboardInputListener2, "listener");
        this.j = iKeyboardInputListener2;
    }

    public final void setDoneLabel(String label) {
        l.d(label, "label");
        this.h = label;
        invalidate();
    }

    public final void setInputStatus(boolean inputEmpty) {
        this.i = inputEmpty;
    }

    private final void a(Context context) {
        setKeyboard(new Keyboard((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.xml.ttlive_custom_key_board_number, "xml", "ttlive_custom_key_board_number")));
        setEnabled(true);
        setFocusable(true);
        setPreviewEnabled(false);
        setOnKeyboardActionListener((KeyboardView.OnKeyboardActionListener) ZeusTransformUtils.preCheckCast(this, KeyboardView.OnKeyboardActionListener.class, "com.byted.broadcast.lite"));
        a();
    }

    private final void a() {
        Paint paint = new Paint(1);
        this.b = paint;
        if (paint != null) {
            paint.setTextAlign(Paint.Align.CENTER);
        }
        Paint paint2 = this.b;
        if (paint2 != null) {
            paint2.setTextSize(this.e);
        }
        Paint paint3 = this.b;
        if (paint3 != null) {
            paint3.setColor(this.f);
        }
        Paint paint4 = this.b;
        if (paint4 != null) {
            paint4.setTypeface(this.g);
        }
    }

    @Override // android.inputmethodservice.KeyboardView, android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        super.onDraw(canvas);
        Keyboard keyboard = getKeyboard();
        l.b(keyboard, "keyboard");
        Iterator<Keyboard.Key> it = keyboard.getKeys().iterator();
        while (it.hasNext()) {
            Keyboard.Key key = (Keyboard.Key) ZeusTransformUtils.preCheckCast(it.next(), Keyboard.Key.class, "com.byted.broadcast.lite");
            if (key.codes[0] == -5) {
                l.b(key, "key");
                a(key, canvas);
                a(key, canvas, an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_custom_key_board_delete, "drawable", "ttlive_custom_key_board_delete")), n, m);
            } else if (key.codes[0] == -4) {
                if (!n.a((CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, "com.byted.broadcast.lite"))) {
                    key.label = (CharSequence) ZeusTransformUtils.preCheckCast(this.h, CharSequence.class, "com.byted.broadcast.lite");
                }
                l.b(key, "key");
                a(key, canvas, this.i);
                a(key, canvas, l, p, 0);
            } else {
                l.b(key, "key");
                a(key, canvas);
                a(key, canvas, k, q, 0);
            }
        }
    }

    private final void a(Keyboard.Key key, Canvas canvas, int i, int i2, int i3) {
        Paint paint;
        Iterator it;
        String str;
        int i4;
        int i5;
        double abs;
        if (TextUtils.isEmpty(key.label) || (paint = this.b) == null) {
            return;
        }
        paint.setTextSize(i);
        paint.setColor(i2);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = fontMetrics.bottom - fontMetrics.top;
        String str2 = "com.byted.broadcast.lite";
        List b = n.b((CharSequence) ZeusTransformUtils.preCheckCast(key.label.toString(), CharSequence.class, "com.byted.broadcast.lite"), new String[]{"\n"}, false, 0, 6, (Object) null);
        List list = ((Collection) ZeusTransformUtils.preCheckCast(b, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? b : null;
        if (list != null) {
            int i6 = 0;
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                int i7 = i6 + 1;
                if (i6 < 0) {
                    s.b();
                }
                String str3 = (String) ZeusTransformUtils.preCheckCast(next, String.class, str2);
                a(str3, i, key.width);
                if (b.size() % 2 == 1) {
                    it = it2;
                    i4 = i7;
                    str = str2;
                    canvas.drawText(str3, key.x + (key.width / 2) + i3, (float) ((((key.y + (key.height / 2.0d)) + (f / 2)) - fontMetrics.bottom) + ((i6 - (b.size() / 2)) * f)), paint);
                } else {
                    it = it2;
                    str = str2;
                    i4 = i7;
                    if (i6 < b.size() / 2) {
                        abs = ((key.y + (key.height / 2.0d)) - fontMetrics.bottom) - ((((b.size() / 2) - i6) - 1) * f);
                        i5 = 2;
                    } else {
                        i5 = 2;
                        abs = key.y + (key.height / 2.0d) + Math.abs(fontMetrics.top) + ((i6 - (b.size() / 2)) * f);
                    }
                    canvas.drawText(str3, key.x + (key.width / i5) + i3, (float) abs, paint);
                }
                it2 = it;
                i6 = i4;
                str2 = str;
            }
        }
    }

    private final void a(String str, int i, int i2) {
        Paint paint = this.b;
        if (paint != null) {
            paint.setTextSize(i);
            while (paint.measureText(str) > i2 - (o * 2)) {
                paint.setTextSize(paint.getTextSize() - 1);
            }
        }
    }

    private final void a(Keyboard.Key key, Canvas canvas) {
        if (key.codes[0] == 51) {
            this.d = key.x + key.width;
        }
        int i = key.x + key.width;
        if (key.codes[0] == 48) {
            i = this.d;
        }
        Drawable c = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_custom_key_board_key_normal, "drawable", "ttlive_bg_custom_key_board_key_normal"));
        c.setBounds(key.x, key.y, i, key.y + key.height);
        c.draw(canvas);
        Drawable c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_custom_key_board_number, "drawable", "ttlive_bg_custom_key_board_number"));
        c2.setBounds(key.x, key.y, i, key.y + key.height);
        l.b(c2, "drawable");
        c2.setState(key.getCurrentDrawableState());
        c2.draw(canvas);
    }

    private final void a(Keyboard.Key key, Canvas canvas, boolean z) {
        Drawable c = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_custom_key_board_key_normal, "drawable", "ttlive_bg_custom_key_board_key_normal"));
        c.setBounds(key.x, key.y, key.x + key.width, key.y + key.height);
        c.draw(canvas);
        Drawable c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_custom_key_board_done, "drawable", "ttlive_bg_custom_key_board_done"));
        if (z) {
            c2 = an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_custom_key_board_done_shallow, "drawable", "ttlive_bg_custom_key_board_done_shallow"));
        }
        c2.setBounds(key.x, key.y, key.x + key.width, key.y + key.height);
        l.b(c2, "drawable");
        c2.setState(key.getCurrentDrawableState());
        c2.draw(canvas);
    }

    private final void a(Keyboard.Key key, Canvas canvas, Drawable drawable, int i, int i2) {
        if (drawable == null) {
            return;
        }
        Rect rect = this.c;
        if (rect == null || (rect != null && rect.isEmpty())) {
            if (i2 <= 0) {
                i2 = drawable.getIntrinsicWidth();
            }
            if (i <= 0) {
                i = drawable.getIntrinsicHeight();
            }
            if (i2 > key.width) {
                int i3 = key.width;
                i = (int) (((i3 * 1.0f) / i2) * i);
                i2 = i3;
            } else if (i > key.height) {
                int i4 = key.height;
                i2 = (int) (((i4 * 1.0f) / i) * i2);
                i = i4;
            }
            int i5 = (key.x + (key.width / 2)) - (i2 / 2);
            int i6 = (key.y + (key.height / 2)) - (i / 2);
            this.c = new Rect(i5, i6, i2 + i5, i + i6);
        }
        Rect rect2 = this.c;
        if (rect2 == null || rect2.isEmpty()) {
            return;
        }
        drawable.setBounds(this.c);
        drawable.draw(canvas);
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onKey(int primaryCode, int[] keyCodes) {
        l.d(keyCodes, "keyCodes");
        StringBuilder sb = new StringBuilder();
        sb.append("onKey, primaryCode=");
        sb.append(primaryCode);
        sb.append(", toChar=");
        char c = (char) primaryCode;
        sb.append(c);
        Log.i("RechargeKeyBoardView", sb.toString());
        if (primaryCode == -5) {
            IKeyboardInputListener iKeyboardInputListener = this.j;
            if (iKeyboardInputListener != null) {
                iKeyboardInputListener.b();
                return;
            }
            return;
        }
        if (primaryCode == -4) {
            IKeyboardInputListener iKeyboardInputListener2 = this.j;
            if (iKeyboardInputListener2 != null) {
                iKeyboardInputListener2.c();
                return;
            }
            return;
        }
        IKeyboardInputListener iKeyboardInputListener3 = this.j;
        if (iKeyboardInputListener3 != null) {
            iKeyboardInputListener3.a(String.valueOf(c));
        }
    }

    @Override // android.inputmethodservice.KeyboardView.OnKeyboardActionListener
    public void onPress(int primaryCode) {
        IKeyboardInputListener iKeyboardInputListener = this.j;
        if (iKeyboardInputListener != null) {
            iKeyboardInputListener.a();
        }
    }
}
