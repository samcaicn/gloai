package com.android.ttcjpaysdk.base.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.ttcjpaysdk.base.imageloader.ImageLoader;
import com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration;
import com.android.ttcjpaysdk.base.theme.CJPayThemeManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;

/* compiled from: InsuranceTipsView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0011H\u0002R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/android/ttcjpaysdk/base/ui/widget/InsuranceTipsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "containerView", "insuranceConfiguration", "Lcom/android/ttcjpaysdk/base/settings/bean/InsuranceConfiguration;", "ivInsurance", "Landroid/widget/ImageView;", "showULPay", "", "themeType", "tvULPay", "Landroid/widget/TextView;", "initViews", "", "setVisibility", "showInsurance", "Companion", "base-ui_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InsuranceTipsView extends LinearLayout {
    public static final int THEME_TYPE_DEFAULT = -1;
    public static final int THEME_TYPE_LIGHT = 0;
    public static final int THEME_TYPE_NIGHT = 1;
    private HashMap _$_findViewCache;
    private LinearLayout containerView;
    private InsuranceConfiguration insuranceConfiguration;
    private ImageView ivInsurance;
    private boolean showULPay;
    private int themeType;
    private TextView tvULPay;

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
    public InsuranceTipsView(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r0 = 0
            r2.<init>(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.InsuranceTipsView.<init>(android.content.Context):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InsuranceTipsView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r0 = 0
            r2.<init>(r3, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.InsuranceTipsView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public InsuranceTipsView(android.content.Context r6, android.util.AttributeSet r7, int r8) {
        /*
            r5 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.content.Context r6 = (android.content.Context) r6
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            android.util.AttributeSet r7 = (android.util.AttributeSet) r7
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r6, r0)
            r5.<init>(r6, r7, r8)
            com.android.ttcjpaysdk.base.settings.CJPaySettingsManager r8 = com.android.ttcjpaysdk.base.settings.CJPaySettingsManager.getInstance()
            java.lang.String r0 = "CJPaySettingsManager.getInstance()"
            kotlin.jvm.internal.l.b(r8, r0)
            com.android.ttcjpaysdk.base.settings.bean.InsuranceConfiguration r8 = r8.getInsuranceConfig()
            java.lang.String r0 = "CJPaySettingsManager.getInstance().insuranceConfig"
            kotlin.jvm.internal.l.b(r8, r0)
            r5.insuranceConfiguration = r8
            r8 = -1
            r5.themeType = r8
            android.content.Context r0 = r5.getContext()
            android.content.Context r0 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r0, r1)
            java.lang.Class<android.content.Context> r2 = android.content.Context.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.content.Context r0 = (android.content.Context) r0
            int r2 = com.byted.broadcast.lite.R.layout.cj_pay_view_insurance_tips
            java.lang.String r3 = "layout"
            java.lang.String r4 = "cj_pay_view_insurance_tips"
            int r2 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r3, r4)
            java.lang.Class<android.view.ViewGroup> r3 = android.view.ViewGroup.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r3, r1)
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            com.volcengine.zeus.transform.ZeusTransformUtils.inflate(r0, r2, r3, r1)
            int r0 = com.byted.broadcast.lite.R.id.root_container
            java.lang.String r2 = "id"
            java.lang.String r3 = "root_container"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r0 = r5.findViewById(r0)
            java.lang.String r3 = "findViewById(R.id.root_container)"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Class<android.widget.LinearLayout> r3 = android.widget.LinearLayout.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r5.containerView = r0
            int r0 = com.byted.broadcast.lite.R.id.iv_logo
            java.lang.String r3 = "iv_logo"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r0 = r5.findViewById(r0)
            java.lang.String r3 = "findViewById(R.id.iv_logo)"
            kotlin.jvm.internal.l.b(r0, r3)
            java.lang.Class<android.widget.ImageView> r3 = android.widget.ImageView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r3, r1)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r5.ivInsurance = r0
            int r0 = com.byted.broadcast.lite.R.id.tv_ulpay
            java.lang.String r3 = "tv_ulpay"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.view.View r0 = r5.findViewById(r0)
            java.lang.String r2 = "findViewById(R.id.tv_ulpay)"
            kotlin.jvm.internal.l.b(r0, r2)
            java.lang.Class<android.widget.TextView> r2 = android.widget.TextView.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r5.tvULPay = r0
            int[] r0 = com.byted.broadcast.lite.R.styleable.InsuranceTipsView
            android.content.res.TypedArray r6 = r6.obtainStyledAttributes(r7, r0)
            java.lang.String r7 = "context.obtainStyledAttr…leable.InsuranceTipsView)"
            kotlin.jvm.internal.l.b(r6, r7)
            int r7 = com.byted.broadcast.lite.R.styleable.InsuranceTipsView_show_ulpay
            java.lang.String r0 = "styleable"
            java.lang.String r1 = "InsuranceTipsView_show_ulpay"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r1)
            r1 = 0
            boolean r7 = r6.getBoolean(r7, r1)
            r5.showULPay = r7
            int r7 = com.byted.broadcast.lite.R.styleable.InsuranceTipsView_theme_type
            java.lang.String r1 = "InsuranceTipsView_theme_type"
            int r7 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r7, r0, r1)
            int r7 = r6.getInt(r7, r8)
            r5.themeType = r7
            r6.recycle()
            r5.initViews()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.ttcjpaysdk.base.ui.widget.InsuranceTipsView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private final void initViews() {
        String str;
        if (this.insuranceConfiguration.show) {
            int i = this.themeType;
            if (i == 0) {
                str = this.insuranceConfiguration.light_icon;
            } else if (i == 1) {
                str = this.insuranceConfiguration.dark_icon;
            } else {
                str = CJPayThemeManager.getInstance().isThemeLight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? this.insuranceConfiguration.light_icon : this.insuranceConfiguration.dark_icon;
            }
            ImageLoader.INSTANCE.getInstance().loadImage(str, (ImageLoader.OnImageLoaderStatusListener) ZeusTransformUtils.preCheckCast(new ImageLoader.OnImageLoaderStatusListener() { // from class: com.android.ttcjpaysdk.base.ui.widget.InsuranceTipsView$initViews$1
                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadSuccess(Bitmap bitmap) {
                    ImageView imageView;
                    if (bitmap != null) {
                        if ((bitmap.isRecycled() ^ true ? bitmap : null) != null) {
                            imageView = InsuranceTipsView.this.ivInsurance;
                            imageView.setImageBitmap(bitmap);
                            InsuranceTipsView.this.setVisibility(true);
                        }
                    }
                }

                @Override // com.android.ttcjpaysdk.base.imageloader.ImageLoader.OnImageLoaderStatusListener
                public void loadError(Bitmap bitmap) {
                    InsuranceTipsView.this.setVisibility(8);
                }
            }, ImageLoader.OnImageLoaderStatusListener.class, "com.byted.broadcast.lite"));
            return;
        }
        setVisibility(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setVisibility(boolean showInsurance) {
        setVisibility(0);
        this.containerView.setVisibility(0);
        if (showInsurance) {
            this.ivInsurance.setVisibility(0);
            this.tvULPay.setVisibility(8);
        } else if (this.showULPay) {
            this.ivInsurance.setVisibility(8);
            this.tvULPay.setVisibility(0);
        } else {
            setVisibility(8);
        }
    }
}
