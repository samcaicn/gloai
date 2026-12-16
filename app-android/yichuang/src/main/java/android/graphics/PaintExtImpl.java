package android.graphics;

import android.common.OplusFeatureCache;
import android.common.OplusFrameworkFactory;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.IOplusBurmeseZgHooks;
import com.oplus.font.IOplusFontManager;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PaintExtImpl implements IPaintExt {
    private static final int SIZE_HIGH = 20;
    private static final String TAG = "PaintExtImpl";
    private DisplayMetrics mDisplayMetrics;
    private Paint mPaint;
    private static boolean sPreStatus = false;
    private static Map<Integer, String> sOpszParamCache = new HashMap();
    private int mTextSize = 0;
    private IOplusBurmeseZgHooks mBurmeseZgHooks = (IOplusBurmeseZgHooks) OplusFrameworkFactory.getInstance().getFeature(IOplusBurmeseZgHooks.DEFAULT, new Object[0]);
    private IOplusFontManager mFontManager = (IOplusFontManager) OplusFeatureCache.getOrCreate(IOplusFontManager.DEFAULT, new Object[0]);

    private static native void nSetForceZgFont(long j, boolean z);

    static {
        System.loadLibrary("oplusextzawgyi");
        sOpszParamCache.put(1040, "'opsz' 1040");
        sOpszParamCache.put(1060, "'opsz' 1060");
    }

    public PaintExtImpl(Object base) {
        this.mPaint = (Paint) base;
    }

    public boolean getZgFlag() {
        return this.mBurmeseZgHooks.getZgFlag();
    }

    public Typeface flipTypeface(Typeface typeface) {
        return this.mFontManager.flipTypeface(typeface == null ? ITypefaceExt.DEFAULT : typeface.mTypefaceExt, this.mPaint);
    }

    public void injectedByOemOS(Typeface typeface, long paintPtr, Paint paint) {
        replaceTypeface(typeface, paint, paintPtr);
        setForceZgFont(paintPtr);
    }

    public void setForceZgFont(long paintPtr) {
        boolean flag = getZgFlag();
        if (sPreStatus != flag) {
            sPreStatus = flag;
            nSetForceZgFont(paintPtr, flag);
        }
    }

    private void replaceTypeface(Typeface typeface, Paint paint, long paintPtr) {
        IPaintWrapper wrapper;
        Typeface tf = flipTypeface(typeface);
        if (tf != null && (wrapper = paint.getWrapper()) != null) {
            wrapper.getSetTypeface(paintPtr, tf.native_instance);
            wrapper.setTypeface(tf);
        }
    }

    public void hookOnSetTextSize(float textSize) {
        String newFontVariationSettings;
        int textSizeDp = getTextSizeInDp(textSize);
        if (this.mTextSize != 0) {
            if (textSizeDp <= 20 && this.mTextSize <= 20) {
                return;
            }
            if (textSizeDp > 20 && this.mTextSize > 20) {
                return;
            }
        } else {
            this.mTextSize = textSizeDp;
        }
        if (this.mFontManager.isOplusSansEnabled() && this.mFontManager.isOplusStyle() && (newFontVariationSettings = getReplacedFontVariationSettings(textSizeDp)) != null) {
            this.mPaint.getWrapper().setFontVariationSettings(newFontVariationSettings);
            this.mPaint.setTypeface(this.mPaint.getTypeface());
        }
    }

    public void setDisplayMetrics(DisplayMetrics displayMetrics) {
        this.mDisplayMetrics = displayMetrics;
    }

    public String hookOnFontVariationSettingsChanged(String fontVariationSettings) {
        if (!this.mFontManager.isOplusSansEnabled() || !this.mFontManager.isOplusStyle()) {
            return fontVariationSettings;
        }
        if (!TextUtils.isEmpty(fontVariationSettings) && fontVariationSettings.contains("opsz")) {
            return fontVariationSettings;
        }
        int textSizeDp = getTextSizeInDp(this.mPaint.getTextSize());
        String newFontVariationSettings = getReplacedFontVariationSettings(textSizeDp);
        return newFontVariationSettings;
    }

    private String getReplacedFontVariationSettings(int textSizeDp) {
        String fontVariationSettings = this.mPaint.getWrapper().getFontVariationSettings();
        if (fontVariationSettings == null) {
            return fontVariationSettings;
        }
        int opszParam = 1040;
        if (textSizeDp >= 10 && textSizeDp <= 20) {
            opszParam = 1040;
        } else if (textSizeDp > 20) {
            opszParam = 1060;
        }
        if (TextUtils.isEmpty(fontVariationSettings)) {
            return sOpszParamCache.get(Integer.valueOf(opszParam));
        }
        if (fontVariationSettings.contains("opsz")) {
            fontVariationSettings.contains("opsz");
            return fontVariationSettings;
        }
        StringBuilder stringBuilder = new StringBuilder(fontVariationSettings);
        stringBuilder.append(",").append(sOpszParamCache.get(Integer.valueOf(opszParam)));
        return stringBuilder.toString();
    }

    private int getTextSizeInDp(float textSize) {
        try {
            if (this.mDisplayMetrics != null && this.mDisplayMetrics.density != 0.0f) {
                return (int) (textSize / this.mDisplayMetrics.density);
            }
            return (int) (textSize / 3.0f);
        } catch (Exception e) {
            Log.e(TAG, "getTextSizeInDp failed for size " + textSize + " " + e.getMessage());
            return (int) (textSize / 3.0f);
        }
    }
}
