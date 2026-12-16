package android.util;

import android.R;
import android.app.ActivityThread;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.LayerDrawable;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class LauncherIcons {
    private static final int AMBIENT_SHADOW_ALPHA = 30;
    private static final float ICON_SIZE_BLUR_FACTOR = 0.010416667f;
    private static final float ICON_SIZE_KEY_SHADOW_DELTA_FACTOR = 0.020833334f;
    private static final int KEY_SHADOW_ALPHA = 61;
    private final Context mContext;
    private final int mIconSize;
    private final Resources mRes;
    private final SparseArray<Bitmap> mShadowCache = new SparseArray<>();
    private ILauncherIconsExt mLauncherIconsExt = (ILauncherIconsExt) ExtLoader.type(ILauncherIconsExt.class).base(this).create();

    public LauncherIcons(Context context) {
        this.mRes = context.getResources();
        this.mIconSize = this.mRes.getDimensionPixelSize(R.dimen.app_icon_size);
        this.mContext = context;
    }

    public Drawable wrapIconDrawableWithShadow(Drawable drawable) {
        if (!(drawable instanceof AdaptiveIconDrawable)) {
            return drawable;
        }
        Bitmap shadow = getShadowBitmap((AdaptiveIconDrawable) drawable);
        return new ShadowDrawable(shadow, drawable);
    }

    private Bitmap getShadowBitmap(AdaptiveIconDrawable d) {
        int shadowSize = Math.max(this.mIconSize, d.getIntrinsicHeight());
        synchronized (this.mShadowCache) {
            Bitmap shadow = this.mShadowCache.get(shadowSize);
            if (shadow != null) {
                return shadow;
            }
            d.setBounds(0, 0, shadowSize, shadowSize);
            float blur = shadowSize * ICON_SIZE_BLUR_FACTOR;
            float keyShadowDistance = shadowSize * ICON_SIZE_KEY_SHADOW_DELTA_FACTOR;
            int bitmapSize = (int) (shadowSize + (blur * 2.0f) + keyShadowDistance);
            Bitmap shadow2 = Bitmap.createBitmap(bitmapSize, bitmapSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(shadow2);
            canvas.translate((keyShadowDistance / 2.0f) + blur, blur);
            Paint paint = new Paint(1);
            paint.setColor(0);
            paint.setShadowLayer(blur, 0.0f, 0.0f, 503316480);
            canvas.drawPath(d.getIconMask(), paint);
            canvas.translate(0.0f, keyShadowDistance);
            paint.setShadowLayer(blur, 0.0f, 0.0f, 1023410176);
            canvas.drawPath(d.getIconMask(), paint);
            canvas.setBitmap(null);
            synchronized (this.mShadowCache) {
                this.mShadowCache.put(shadowSize, shadow2);
            }
            return shadow2;
        }
    }

    public Drawable getBadgeDrawable(Drawable badgeForeground, int backgroundColor) {
        return getBadgedDrawable(null, badgeForeground, backgroundColor);
    }

    public Drawable getBadgedDrawable(Drawable base, Drawable badgeForeground, int backgroundColor) {
        Drawable[] drawables;
        Resources overlayableRes = ActivityThread.currentActivityThread().getApplication().getResources();
        Drawable badgeShadow = overlayableRes.getDrawable(R.drawable.ic_lock_silent_mode_vibrate);
        Drawable oplusBadgeShadow = this.mLauncherIconsExt.getCorpIconBadgeShadow(overlayableRes);
        if (oplusBadgeShadow != null) {
            badgeShadow = oplusBadgeShadow;
        }
        Drawable badgeColor = overlayableRes.getDrawable(R.drawable.ic_lock_ringer_on_alpha).getConstantState().newDrawable().mutate();
        Drawable oplusBadgeColor = this.mLauncherIconsExt.getCorpIconBadgeColor(overlayableRes);
        if (oplusBadgeColor != null) {
            badgeColor = oplusBadgeColor;
        }
        badgeForeground.setTint(backgroundColor);
        if (base == null) {
            drawables = new Drawable[]{badgeShadow, badgeColor, badgeForeground};
        } else {
            drawables = new Drawable[]{base, badgeShadow, badgeColor, badgeForeground};
        }
        return new LayerDrawable(drawables);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private static class ShadowDrawable extends DrawableWrapper {
        final MyConstantState mState;

        public ShadowDrawable(Bitmap shadow, Drawable dr) {
            super(dr);
            this.mState = new MyConstantState(shadow, dr.getConstantState());
        }

        ShadowDrawable(MyConstantState state) {
            super(state.mChildState.newDrawable());
            this.mState = state;
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public Drawable.ConstantState getConstantState() {
            return this.mState;
        }

        @Override // android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            canvas.drawBitmap(this.mState.mShadow, (Rect) null, bounds, this.mState.mPaint);
            canvas.save();
            canvas.translate(bounds.width() * 0.9599999f * LauncherIcons.ICON_SIZE_KEY_SHADOW_DELTA_FACTOR, bounds.height() * 0.9599999f * LauncherIcons.ICON_SIZE_BLUR_FACTOR);
            canvas.scale(0.9599999f, 0.9599999f);
            super.draw(canvas);
            canvas.restore();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
        private static class MyConstantState extends Drawable.ConstantState {
            final Drawable.ConstantState mChildState;
            final Paint mPaint = new Paint(2);
            final Bitmap mShadow;

            MyConstantState(Bitmap shadow, Drawable.ConstantState childState) {
                this.mShadow = shadow;
                this.mChildState = childState;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return new ShadowDrawable(this);
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return this.mChildState.getChangingConfigurations();
            }
        }
    }
}
