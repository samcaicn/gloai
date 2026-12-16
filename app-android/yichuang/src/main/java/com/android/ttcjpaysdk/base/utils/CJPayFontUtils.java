package com.android.ttcjpaysdk.base.utils;

import android.content.Context;
import android.graphics.Typeface;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class CJPayFontUtils {
    private static final String BYTE_NUMBER_FONT_BOLD = "font/cj_pay_bytenumber_bold.ttf";
    private static final String BYTE_NUMBER_NOISE_REDUCTION = "font/cj_pay_number_noise_reduction.ttf";
    private static final String DIN_FONT_BOLD = "font/cj_pay_din_bold.ttf";
    private static Typeface byteNumberTypeface;
    private static Typeface dinTypeface;
    private static Typeface numberNoiseReductionTypeface;

    public static Typeface getDinFontTypeface(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (dinTypeface == null) {
                dinTypeface = Typeface.createFromAsset(context2.getAssets(), DIN_FONT_BOLD);
            }
        } catch (Throwable unused) {
        }
        return dinTypeface;
    }

    public static Typeface getByteNumberFontTypeface(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (byteNumberTypeface == null) {
                byteNumberTypeface = Typeface.createFromAsset(context2.getAssets(), BYTE_NUMBER_FONT_BOLD);
            }
        } catch (Throwable unused) {
        }
        return byteNumberTypeface;
    }

    public static Typeface getNumberNoiseReductionFontTypeface(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            if (numberNoiseReductionTypeface == null) {
                numberNoiseReductionTypeface = Typeface.createFromAsset(context2.getAssets(), BYTE_NUMBER_NOISE_REDUCTION);
            }
        } catch (Throwable unused) {
        }
        return numberNoiseReductionTypeface;
    }
}
