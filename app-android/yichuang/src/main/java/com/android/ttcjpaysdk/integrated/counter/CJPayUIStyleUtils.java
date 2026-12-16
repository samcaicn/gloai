package com.android.ttcjpaysdk.integrated.counter;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.android.ttcjpaysdk.base.CJPayHostInfo;
import com.android.ttcjpaysdk.base.theme.CJPayColorConstants;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.android.ttcjpaysdk.base.utils.CJPayBasicUtils;
import com.android.ttcjpaysdk.integrated.counter.beans.ShareData;
import com.android.ttcjpaysdk.integrated.counter.data.CounterResponseBean;
import com.android.ttcjpaysdk.integrated.counter.data.MultiPayTypeItems;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.k;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: CJPayUIStyleUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/CJPayUIStyleUtils;", "", "()V", "Companion", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayUIStyleUtils {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: CJPayUIStyleUtils.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\rJ\u0006\u0010\u0010\u001a\u00020\rJ\b\u0010\u0011\u001a\u00020\rH\u0002J\u0006\u0010\u0012\u001a\u00020\rJ\b\u0010\u0013\u001a\u00020\rH\u0002J\u0006\u0010\u0014\u001a\u00020\rJ\b\u0010\u0015\u001a\u00020\rH\u0002J\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\rJ,\u0010\u0019\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nJ(\u0010!\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010#\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nJ\u001c\u0010$\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J<\u0010%\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020\u001dH\u0002J*\u0010+\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nJ\u0010\u0010,\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010-¨\u0006."}, d2 = {"Lcom/android/ttcjpaysdk/integrated/counter/CJPayUIStyleUtils$Companion;", "", "()V", "drawViewColor", "", "context", "Landroid/content/Context;", "view", "Landroid/widget/ImageView;", "drawableRes", "", "getAgreementColorFromSettings", "isDouyinResultStyle", "", "isDouyinStyle", "isFullScreenResultStyle", "isFullScreenStyle", "isGResultStyle", "isGStyle", "isIESResultStyle", "isIESStyle", "isIESTwoResultStyle", "isNewDyPayStyle", "isNormalStyle", "isQueryOnlyWithoutUI", "setHollowLabel", "Landroid/widget/TextView;", "maxCorner", "height", "", "setIconColor", "Landroid/graphics/drawable/BitmapDrawable;", "color", "setViewEnable", "isEnable", "isShow", "updateFillLabel", "updateLabel", "textColor", "", "strokeColor", "bgColor", "corner", "updateLabelStyle", "updateViewByButtonColor", "Landroid/view/View;", "integrated-counter_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void updateViewByButtonColor(View view) {
            if (view == null) {
                return;
            }
            view.setBackgroundColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
        }

        public final void setViewEnable(TextView view, boolean isEnable, boolean isShow, int maxCorner) {
            List a2;
            if (view == null) {
                return;
            }
            if (isShow) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
            view.setEnabled(isEnable);
            view.setTextColor(Color.parseColor("#ffffff"));
            Drawable background = view.getBackground();
            if (background == null) {
                throw new u("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            }
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
            if (isEnable) {
                gradientDrawable.setColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                gradientDrawable.setStroke(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0.5f), Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("#4D");
                List c2 = new k("#").c((CharSequence) ZeusTransformUtils.preCheckCast(CJPayColorConstants.CJ_PAY_RED, CharSequence.class, "com.byted.broadcast.lite"), 0);
                if (!c2.isEmpty()) {
                    ListIterator listIterator = c2.listIterator(c2.size());
                    while (listIterator.hasPrevious()) {
                        if (!(((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(listIterator.previous(), String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite")).length() == 0)) {
                            a2 = s.d((Iterable) ZeusTransformUtils.preCheckCast(c2, Iterable.class, "com.byted.broadcast.lite"), listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                }
                a2 = s.a();
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, "com.byted.broadcast.lite");
                if (collection == null) {
                    throw new u("null cannot be cast to non-null type java.util.Collection<T>");
                }
                Object[] array = collection.toArray(new String[collection.size()]);
                if (array != null) {
                    sb.append(((String[]) array)[1]);
                    String sb2 = sb.toString();
                    gradientDrawable.setColor(Color.parseColor(sb2));
                    gradientDrawable.setStroke(CJPayBasicUtils.dipToPX((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 0.5f), Color.parseColor(sb2));
                } else {
                    throw new u("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            float f = 0;
            gradientDrawable.setCornerRadii(new float[]{f, f, f, f, f, f, f, f});
        }

        public final void drawViewColor(Context context, ImageView view, int drawableRes) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            String str = CJPayHostInfo.aid;
            try {
                CJPayThemeManager cJPayThemeManager = CJPayThemeManager.getInstance();
                l.b(cJPayThemeManager, "CJPayThemeManager.getInstance()");
                String str2 = cJPayThemeManager.getThemeInfo().themeType;
                if (!l.a("dark", str2) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    if (view == null) {
                        l.a();
                    }
                    view.setImageResource(drawableRes);
                } else if (view != null) {
                    view.setImageDrawable((Drawable) ZeusTransformUtils.preCheckCast(((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).setIconColor(context2, Color.parseColor("#8A8B90"), drawableRes), Drawable.class, "com.byted.broadcast.lite"));
                }
            } catch (Exception unused) {
                if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) || !(l.a(CJPayBaseConstant.CJ_PAY_DOUYIN_1128, str) || l.a(CJPayBaseConstant.CJ_PAY_DOUYIN_2329, str))) {
                    if (view == null) {
                        l.a();
                    }
                    view.setImageResource(drawableRes);
                } else if (view != null) {
                    view.setImageDrawable((Drawable) ZeusTransformUtils.preCheckCast(((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).setIconColor(context2, Color.parseColor("#8A8B90"), drawableRes), Drawable.class, "com.byted.broadcast.lite"));
                }
            }
        }

        public final BitmapDrawable setIconColor(Context context, int color, int drawableRes) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            if (color == 0) {
                color = -1;
            }
            Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
            BitmapDrawable bitmapDrawable = (BitmapDrawable) ZeusTransformUtils.preCheckCast(ContextCompat.getDrawable(context2, drawableRes), BitmapDrawable.class, "com.byted.broadcast.lite");
            if (bitmapDrawable == null) {
                l.a();
            }
            Bitmap bitmap = bitmapDrawable.getBitmap();
            int dipToPX = CJPayBasicUtils.dipToPX(context2, 24.0f);
            int dipToPX2 = CJPayBasicUtils.dipToPX(context2, 24.0f);
            Bitmap createBitmap = Bitmap.createBitmap(dipToPX, dipToPX2, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            Paint paint = new Paint();
            paint.setColor(color);
            paint.setXfermode((Xfermode) ZeusTransformUtils.preCheckCast(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP), Xfermode.class, "com.byted.broadcast.lite"));
            canvas.drawRect(0.0f, 0.0f, dipToPX, dipToPX2, paint);
            return new BitmapDrawable(resources, createBitmap);
        }

        public final int getAgreementColorFromSettings(Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            l.d(context2, "context");
            try {
                CJPayThemeManager cJPayThemeManager = CJPayThemeManager.getInstance();
                l.b(cJPayThemeManager, "CJPayThemeManager.getInstance()");
                String str = cJPayThemeManager.getThemeInfo().themeType;
                CJPayThemeManager cJPayThemeManager2 = CJPayThemeManager.getInstance();
                l.b(cJPayThemeManager2, "CJPayThemeManager.getInstance()");
                String str2 = cJPayThemeManager2.getThemeInfo().agreementTextInfo.textColor;
                if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                    return Color.parseColor(str2);
                }
                return ContextCompat.getColor(context2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34"));
            } catch (Exception unused) {
                return ContextCompat.getColor(context2, ZeusTransformUtils.mapRes(R.color.cj_pay_color_black_34, "color", "cj_pay_color_black_34"));
            }
        }

        public final void updateLabelStyle(TextView view, Context context, boolean isEnable, int maxCorner) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (ShareData.checkoutResponseBean == null || view == null || context2 == null) {
                return;
            }
            if (isEnable) {
                ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).updateFillLabel(view, context2);
            } else {
                ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).updateLabel(view, context2, "#57404040", "#57c8cad0", "#57c8cad0", 2.0f);
            }
        }

        private final void updateFillLabel(TextView view, Context context) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (view == null || context2 == null) {
                return;
            }
            int dipToPX = CJPayBasicUtils.dipToPX(context2, 2.0f);
            Drawable background = view.getBackground();
            if (!ZeusTransformUtils.instanceOf(background, GradientDrawable.class)) {
                background = null;
            }
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
            view.setGravity(16);
            int dipToPX2 = CJPayBasicUtils.dipToPX(context2, 4.0f);
            view.setPadding(dipToPX2, 0, dipToPX2, 0);
            view.getLayoutParams().height = CJPayBasicUtils.dipToPX(context2, 16.0f);
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor("#0ffe2c55"));
                try {
                    view.setTextColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setStroke(CJPayBasicUtils.dipToPX(context2, 0.0f), Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setCornerRadius(dipToPX);
                } catch (Exception unused) {
                    view.setTextColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setStroke(CJPayBasicUtils.dipToPX(context2, 0.0f), Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setCornerRadius(dipToPX);
                }
            }
        }

        public static /* synthetic */ void setHollowLabel$default(Companion companion, TextView textView, Context context, int i, float f, int i2, Object obj) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if ((i2 & 8) != 0) {
                f = 16.0f;
            }
            companion.setHollowLabel(textView, context2, i, f);
        }

        public final void setHollowLabel(TextView view, Context context, int maxCorner, float height) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (view == null || context2 == null) {
                return;
            }
            int dipToPX = CJPayBasicUtils.dipToPX(context2, 2.0f);
            Drawable background = view.getBackground();
            if (!ZeusTransformUtils.instanceOf(background, GradientDrawable.class)) {
                background = null;
            }
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int dipToPX2 = CJPayBasicUtils.dipToPX(context2, 4.0f);
            view.setPadding(dipToPX2, 0, dipToPX2, 0);
            view.setGravity(16);
            layoutParams.height = CJPayBasicUtils.dipToPX(context2, height);
            if (gradientDrawable != null) {
                gradientDrawable.setColor(Color.parseColor("#ffffff"));
                try {
                    view.setTextColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setStroke(CJPayBasicUtils.dipToPX(context2, 0.5f), Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setCornerRadius(dipToPX);
                } catch (Exception unused) {
                    view.setTextColor(Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setStroke(CJPayBasicUtils.dipToPX(context2, 0.5f), Color.parseColor(CJPayColorConstants.CJ_PAY_RED));
                    gradientDrawable.setCornerRadius(dipToPX);
                }
            }
        }

        private final void updateLabel(TextView view, Context context, String textColor, String strokeColor, String bgColor, float corner) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            if (view == null || context2 == null) {
                return;
            }
            Drawable background = view.getBackground();
            if (!ZeusTransformUtils.instanceOf(background, GradientDrawable.class)) {
                background = null;
            }
            GradientDrawable gradientDrawable = (GradientDrawable) ZeusTransformUtils.preCheckCast(background, GradientDrawable.class, "com.byted.broadcast.lite");
            view.setTextColor(Color.parseColor(textColor));
            if (gradientDrawable != null) {
                gradientDrawable.setStroke(CJPayBasicUtils.dipToPX(context2, 0.5f), Color.parseColor(strokeColor));
                gradientDrawable.setColor(Color.parseColor(bgColor));
                gradientDrawable.setCornerRadius(CJPayBasicUtils.dipToPX(context2, corner));
            }
        }

        public final boolean isNewDyPayStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 6) ? false : true;
        }

        public final boolean isDouyinStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 4) ? false : true;
        }

        public final boolean isIESStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 3) ? false : true;
        }

        public final boolean isGStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 2) ? false : true;
        }

        public final boolean isFullScreenStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 1) ? false : true;
        }

        public final boolean isNormalStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.show_style != 0) ? false : true;
        }

        private final boolean isIESTwoResultStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.result_page_show_style != 5) ? false : true;
        }

        public final boolean isDouyinResultStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.result_page_show_style != 4) ? false : true;
        }

        private final boolean isIESResultStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.result_page_show_style != 3) ? false : true;
        }

        private final boolean isGResultStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.result_page_show_style != 2) ? false : true;
        }

        public final boolean isFullScreenResultStyle() {
            MultiPayTypeItems multiPayTypeItems;
            MultiPayTypeItems.CashDeskShowConf cashDeskShowConf;
            CounterResponseBean counterResponseBean = ShareData.checkoutResponseBean;
            return (counterResponseBean == null || (multiPayTypeItems = counterResponseBean.data) == null || (cashDeskShowConf = multiPayTypeItems.cashdesk_show_conf) == null || cashDeskShowConf.result_page_show_style != 1) ? false : true;
        }

        public final boolean isQueryOnlyWithoutUI() {
            String selectMethod = ShareData.getSelectMethod();
            if (selectMethod == null || ShareData.checkoutResponseBean == null || ShareData.checkoutResponseBean.data.cashdesk_show_conf == null) {
                return false;
            }
            if ((l.a(selectMethod, "wx") || l.a(selectMethod, "alipay")) && (((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isGResultStyle() || ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isIESResultStyle() || ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isIESTwoResultStyle() || ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isNewDyPayStyle() || ShareData.checkoutResponseBean.data.cashdesk_show_conf.remain_time_s == 0)) {
                return true;
            }
            return l.a(selectMethod, "qrcode") && ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).isGResultStyle();
        }
    }
}
