package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.settings.CJPaySettingsManager;
import com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: CJPayTalkbackKeyboardView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0002<=B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u0010/\u001a\u0004\u0018\u0001002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u00101\u001a\u00020\bH\u0016J\u0006\u00102\u001a\u000203J\b\u00104\u001a\u000203H\u0002J\u0010\u00105\u001a\u0002032\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u0002032\b\u0010\u0018\u001a\u0004\u0018\u00010+J\u0010\u00109\u001a\u0002032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0006\u0010:\u001a\u000203J\u0006\u0010;\u001a\u000203J\u0006\u0010,\u001a\u000203R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTalkbackKeyboardView;", "Landroid/widget/LinearLayout;", "Landroid/view/View$OnClickListener;", "mContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "canVibrate", "", "getCanVibrate", "()Z", "setCanVibrate", "(Z)V", "doneTextView", "Landroid/widget/TextView;", "insuranceConfiguration", "Lcom/android/ttcjpaysdk/base/settings/bean/InsuranceConfiguration;", "insuranceIcon", "Landroid/graphics/Bitmap;", "insuranceImage", "Landroid/widget/ImageView;", "listener", "Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTalkbackKeyboardView$OnKeyListener;", "mDeleteBtn", "Landroid/widget/ImageButton;", "mKeyboardTitleLayout", "Landroid/widget/RelativeLayout;", "mLable0", "mLable1", "mLable2", "mLable3", "mLable4", "mLable5", "mLable6", "mLable7", "mLable8", "mLable9", "mLableX", "mRootView", "onDoneListener", "Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTalkbackKeyboardView$OnDoneListener;", "showX", "vibrator", "Landroid/os/Vibrator;", "getKeyboard", "", "getLayoutId", "hideX", "", "loadInsuranceImage", "onClick", "v", "Landroid/view/View;", "setOnDoneListener", "setOnKeyListener", "showDone", "showInsurance", "OnDoneListener", "OnKeyListener", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayTalkbackKeyboardView extends LinearLayout implements View.OnClickListener {
    private HashMap _$_findViewCache;
    private boolean canVibrate;
    private TextView doneTextView;
    private InsuranceConfiguration insuranceConfiguration;
    private Bitmap insuranceIcon;
    private ImageView insuranceImage;
    private OnKeyListener listener;
    private final Context mContext;
    private ImageButton mDeleteBtn;
    private RelativeLayout mKeyboardTitleLayout;
    private TextView mLable0;
    private TextView mLable1;
    private TextView mLable2;
    private TextView mLable3;
    private TextView mLable4;
    private TextView mLable5;
    private TextView mLable6;
    private TextView mLable7;
    private TextView mLable8;
    private TextView mLable9;
    private TextView mLableX;
    private LinearLayout mRootView;
    private OnDoneListener onDoneListener;
    private final boolean showX;
    private Vibrator vibrator;

    /* compiled from: CJPayTalkbackKeyboardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTalkbackKeyboardView$OnDoneListener;", "", "onDone", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnDoneListener {
        void onDone();
    }

    /* compiled from: CJPayTalkbackKeyboardView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u0007"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/CJPayTalkbackKeyboardView$OnKeyListener;", "", "onDelete", "", "onInput", "text", "", "base-ui_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnKeyListener {
        void onDelete();

        void onInput(String text);
    }

    public CJPayTalkbackKeyboardView(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null, 0, 6, null);
    }

    public CJPayTalkbackKeyboardView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CJPayTalkbackKeyboardView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.CJPayTalkbackKeyboardView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ CJPayTalkbackKeyboardView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    public final boolean getCanVibrate() {
        return this.canVibrate;
    }

    public final void setCanVibrate(boolean z) {
        this.canVibrate = z;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.cj_pay_view_keyboard, "layout", "cj_pay_view_keyboard");
    }

    public String getKeyboard(InsuranceConfiguration insuranceConfiguration) {
        if (insuranceConfiguration != null) {
            return insuranceConfiguration.keyboard_icon;
        }
        return null;
    }

    public final void showDone() {
        RelativeLayout relativeLayout = this.mKeyboardTitleLayout;
        boolean z = false;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        TextView textView = this.doneTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        InsuranceConfiguration insuranceConfig = cJPaySettingsManager.getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (insuranceConfig != null) {
            if (insuranceConfig.show && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(getKeyboard(insuranceConfig), CharSequence.class, "com.byted.broadcast.lite"))) {
                z = true;
            }
            if (!z) {
                insuranceConfig = null;
            }
            if (insuranceConfig != null) {
                loadInsuranceImage();
            }
        }
    }

    public final void showInsurance() {
        CJPaySettingsManager cJPaySettingsManager = CJPaySettingsManager.getInstance();
        l.b(cJPaySettingsManager, "CJPaySettingsManager.getInstance()");
        InsuranceConfiguration insuranceConfig = cJPaySettingsManager.getInsuranceConfig();
        this.insuranceConfiguration = insuranceConfig;
        if (insuranceConfig != null) {
            if (!(insuranceConfig.show && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(getKeyboard(insuranceConfig), CharSequence.class, "com.byted.broadcast.lite")))) {
                insuranceConfig = null;
            }
            if (insuranceConfig != null) {
                TextView textView = this.doneTextView;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                RelativeLayout relativeLayout = this.mKeyboardTitleLayout;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                loadInsuranceImage();
                if (insuranceConfig != null) {
                    return;
                }
            }
        }
        RelativeLayout relativeLayout2 = ((CJPayTalkbackKeyboardView) ZeusTransformUtils.preCheckCast(this, CJPayTalkbackKeyboardView.class, "com.byted.broadcast.lite")).mKeyboardTitleLayout;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        ab abVar = ab.a;
    }

    public final void showX() {
        TextView textView = this.mLableX;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }

    public final void hideX() {
        TextView textView = this.mLableX;
        if (textView != null) {
            textView.setVisibility(4);
        }
    }

    public final void setOnKeyListener(OnKeyListener listener) {
        this.listener = (OnKeyListener) ZeusTransformUtils.wrapperContextForParams(listener, OnKeyListener.class, "com.byted.broadcast.lite");
    }

    public final void setOnDoneListener(OnDoneListener listener) {
        this.onDoneListener = (OnDoneListener) ZeusTransformUtils.wrapperContextForParams(listener, OnDoneListener.class, "com.byted.broadcast.lite");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        OnKeyListener onKeyListener;
        Vibrator vibrator;
        l.d(v, "v");
        if (this.canVibrate && (vibrator = this.vibrator) != null) {
            vibrator.vibrate(40L);
        }
        if (v.getId() == ZeusTransformUtils.mapRes(R.id.keyboard_done_btn, "id", "keyboard_done_btn")) {
            OnDoneListener onDoneListener = this.onDoneListener;
            if (onDoneListener != null) {
                onDoneListener.onDone();
                return;
            }
            return;
        }
        if (v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_1, "id", "key_lable_1") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_2, "id", "key_lable_2") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_3, "id", "key_lable_3") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_4, "id", "key_lable_4") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_5, "id", "key_lable_5") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_6, "id", "key_lable_6") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_7, "id", "key_lable_7") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_8, "id", "key_lable_8") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_9, "id", "key_lable_9") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_0, "id", "key_lable_0") || v.getId() == ZeusTransformUtils.mapRes(R.id.key_lable_X, "id", "key_lable_X")) {
            OnKeyListener onKeyListener2 = this.listener;
            if (onKeyListener2 != null) {
                onKeyListener2.onInput(v.getTag().toString());
                return;
            }
            return;
        }
        if (v.getId() != ZeusTransformUtils.mapRes(R.id.key_lable_delete, "id", "key_lable_delete") || (onKeyListener = this.listener) == null) {
            return;
        }
        onKeyListener.onDelete();
    }

    private final void loadInsuranceImage() {
        InsuranceConfiguration insuranceConfiguration = this.insuranceConfiguration;
        if (insuranceConfiguration != null) {
            ImageLoader.INSTANCE.getInstance().loadImage(getKeyboard(insuranceConfiguration), (ImageLoader.OnImageLoaderStatusListener) ZeusTransformUtils.preCheckCast(new ImageLoader.OnImageLoaderStatusListener() { // from class: com.android.ttcjpaysdk.base.ui.widget.CJPayTalkbackKeyboardView$loadInsuranceImage$$inlined$apply$lambda$1
                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadSuccess(Bitmap bitmap) {
                    ImageView imageView;
                    ImageView imageView2;
                    Bitmap bitmap2;
                    if (bitmap == null || bitmap.isRecycled()) {
                        return;
                    }
                    CJPayTalkbackKeyboardView.this.insuranceIcon = bitmap;
                    imageView = CJPayTalkbackKeyboardView.this.insuranceImage;
                    if (imageView != null) {
                        bitmap2 = CJPayTalkbackKeyboardView.this.insuranceIcon;
                        imageView.setImageBitmap(bitmap2);
                    }
                    imageView2 = CJPayTalkbackKeyboardView.this.insuranceImage;
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                }

                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadError(Bitmap bitmap) {
                    ImageView imageView;
                    imageView = CJPayTalkbackKeyboardView.this.insuranceImage;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
            }, ImageLoader.OnImageLoaderStatusListener.class, "com.byted.broadcast.lite"));
        }
    }
}
