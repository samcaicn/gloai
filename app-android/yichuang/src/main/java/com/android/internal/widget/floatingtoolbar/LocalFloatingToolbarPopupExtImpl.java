package com.android.internal.widget.floatingtoolbar;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.OplusThemeManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.widget.IconUtil;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.oplus.deepthinker.OplusDeepThinkerManager;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.graphics.OplusOutline;
import com.oplus.grid.OplusGridHelper;
import com.oplus.icon.OplusUxIconManager;
import com.oplus.theme.OplusConvertIcon;
import com.oplus.theme.OplusThirdPartUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplus.view.OplusView;
import com.oplus.view.ViewRootManager;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LocalFloatingToolbarPopupExtImpl implements ILocalFloatingToolbarPopupExt {
    private static final int ANIMATION_LEVEL_HIGH = 1;
    private static final int ANIMATION_LEVEL_MID = 2;
    private static final int ANIMATION_LEVEL_UNSET = -1;
    private static final int BLUR_DELAY_TIME = 130;
    private static final int BLUR_RADIUS = 720;
    private static final float BLUR_R_LEVEL3_DP = 24.666666f;
    private static final float ELEVATION_ALPHA = 1.0f;
    private static final int ELEVATION_VALUE = 6;
    private static final float LIGHT_R_LEVEL3_DP = 800.0f;
    private static final float LIGHT_Y_LEVEL3_DP = -116.666664f;
    private static final float LIGHT_Z_LEVEL3_DP = 1300.0f;
    private static final int MAX_OVER_SCROLL_SIZE = 4;
    private static final String MENU_TEXT_AIGC = "menu_text_aigc";
    private static final int MIN_OVER_SCROLL_SIZE = 3;
    private static final float NUM_0_5 = 0.5f;
    private static final int OVER_FLOW_BTN_MARGIN_START = 3;
    private static final int OVER_FLOW_FIRST_ITEM_PADDING_TOP_DP = 12;
    private static final int OVER_FLOW_NORMAL_ITEM_HEIGHT_DP = 40;
    private static final String TAG = "LocalFloatingToolbarPopupExtImpl";
    private Boolean mSupportUxOnline;
    private ViewRootManager mViewManager;
    private float mWeight;
    private WindowManager mWindowManager;
    private static final String OPLUS_ANIMATION_LEVEL_PROP = "persist.sys.oplus.anim_level";
    private static final int S_ANIMATION_LEVEL = SystemProperties.getInt(OPLUS_ANIMATION_LEVEL_PROP, -1);
    private final List<String> mBlockIconOfIntentPackList = Arrays.asList("com.heytap.browser");
    private final List<String> mShowIconOfCurrentPackList = Arrays.asList("com.coloros.note", "com.oneplus.note");
    private final Map<String, Integer> mShowIconOfCurrentItemIdMap = new HashMap();
    private IOverflowPanelViewHelperExt mOverflowPanelViewHelperExt = IOverflowPanelViewHelperExt.DEFAULT;

    public LocalFloatingToolbarPopupExtImpl(Object base) {
    }

    public Integer hookMinOverflowSize() {
        return 3;
    }

    public Integer hookMaxOverflowSize() {
        return 4;
    }

    public int hookFloatingToolbarPopupForLineHeight(Context context, int defaultFloatingToolBarHeightRes) {
        return context.getResources().getDimensionPixelSize(201654403);
    }

    public Drawable hookFloatingToolbarPopupForArrow(Context context, int defaultArrowDrawableId) {
        return context.getResources().getDrawable(201850966, context.getTheme());
    }

    public Drawable hookFloatingToolbarPopupForOverflow(Context context, int defaultOverflowDrawableId) {
        return context.getResources().getDrawable(201850956, context.getTheme());
    }

    public AnimatedVectorDrawable hookFloatingToolbarPopupForToArrow(Context context, int defaultToArrowAnimId) {
        return (AnimatedVectorDrawable) context.getResources().getDrawable(201850957, context.getTheme());
    }

    public AnimatedVectorDrawable hookFloatingToolbarPopupForToOverflow(Context context, int defaultToOverflowAnimId) {
        return (AnimatedVectorDrawable) context.getResources().getDrawable(201850969, context.getTheme());
    }

    public void hookFloatingToolbarPopupAfterOverflowPanelViewHelper(IOverflowPanelViewHelperExt overflowPanelViewHelperExt) {
        this.mOverflowPanelViewHelperExt = overflowPanelViewHelperExt;
    }

    public int hookGetFirstItemPaddingStart(Context context, int paddingStart) {
        int paddingStartExtra = context.getResources().getDimensionPixelSize(201654397);
        return paddingStartExtra + paddingStart;
    }

    public int hookGetLastItemPaddingEnd(Context context, int paddingEnd) {
        int paddingEndExtra = context.getResources().getDimensionPixelSize(201654398);
        return paddingEndExtra + paddingEnd;
    }

    private void setOverflowMenuCount(int count) {
        this.mOverflowPanelViewHelperExt.setOverflowMenuCount(count);
    }

    public void hookLayoutOverflowPanelItems(int overflowMenuCount) {
        setOverflowMenuCount(overflowMenuCount);
    }

    public void hookClearPanels(int overflowMenuCount) {
        setOverflowMenuCount(overflowMenuCount);
    }

    public int hookCalculateOverflowExtension(ViewGroup contentContainerView, int lineHeight) {
        if (contentContainerView != null) {
            return contentContainerView.getPaddingTop() + contentContainerView.getPaddingBottom();
        }
        return (int) (lineHeight * 0.5f);
    }

    public ImageButton hookCreateOverflowButton(Context context, int defaultOverflowButtonRes) {
        return (ImageButton) LayoutInflater.from(context).inflate(201917457, (ViewGroup) null);
    }

    private void setListViewBackground(ListView listview) {
        ColorDrawable color = new ColorDrawable(16777215);
        listview.setSelector(color);
    }

    private void setOverflowScrollBarSize(ListView listview) {
        setListViewBackground(listview);
        Context context = listview.getContext();
        int scrollBarSize = context.getResources().getDimensionPixelSize(201654401);
        listview.setScrollBarSize(scrollBarSize);
    }

    public void hookCreateOverflowPanelAfterOverflowPanel(ListView listview) {
        setOverflowScrollBarSize(listview);
    }

    public void hookCreateOverflowPanelAtAdapterGetView(int position, boolean upward) {
        this.mOverflowPanelViewHelperExt.setConvertViewPosition(position);
        this.mOverflowPanelViewHelperExt.setOverflowDirection(upward);
    }

    public int hookGetMarginVertical(int defaultValue) {
        return 201654465;
    }

    public int hookGetOverflowBtnExtraStartX(View overflowButton) {
        return dp2px(overflowButton.getContext(), 3);
    }

    public int hookCalOverflowTotalItemHeight(Context context, int itemCount, int itemHeight) {
        int lineHeight = dp2px(context, 40);
        int firstItemExtraPaddingTop = dp2px(context, 12);
        return (itemCount * lineHeight) + firstItemExtraPaddingTop;
    }

    public int hookCalOverflowGridMaximumWidth(Context context, int screenWidth) {
        return (int) OplusGridHelper.calculateColumnWidth(context, screenWidth, context.getResources().getInteger(202178606), false);
    }

    public void hookSetElevation(View view) {
        if (view != null) {
            try {
                final int cornerSize = view.getResources().getDimensionPixelSize(201654396);
                final float weight = getWeight(view.getResources(), 201654548);
                ViewOutlineProvider viewOutlineProvider = new ViewOutlineProvider() { // from class: com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopupExtImpl.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view2, Outline outline) {
                        outline.setAlpha(1.0f);
                        OplusOutline oplusOutline = new OplusOutline(outline);
                        oplusOutline.setSmoothRoundRect(0, 0, view2.getWidth(), view2.getHeight(), cornerSize, weight);
                    }
                };
                view.setOutlineProvider(viewOutlineProvider);
                int lightY = dp2px(view.getContext(), -116);
                int lightZ = dp2px(view.getContext(), 1300);
                int lightR = dp2px(view.getContext(), 800);
                int blurR = dp2px(view.getContext(), 24);
                int elevation = dp2px(view.getContext(), 37);
                int shadowColor = view.getResources().getColor(201719905);
                view.setElevation(elevation);
                view.setOutlineSpotShadowColor(shadowColor);
                view.setOutlineAmbientShadowColor(shadowColor);
                OplusView secondOv = new OplusView(view);
                secondOv.setOverrideLightSourceGeometry(-1.0f, lightY, lightZ, lightR, blurR);
            } catch (Exception e) {
                Log.e(TAG, "hook set elevation occur error --- " + e);
            }
        }
    }

    private int dp2px(Context context, int dp) {
        return (int) ((context.getResources().getDisplayMetrics().density * dp) + 0.5f);
    }

    public View hookCreateMenuItemButton(Context context) {
        if (context != null) {
            View menuItemButton = LayoutInflater.from(context).inflate(201917459, (ViewGroup) null);
            return menuItemButton;
        }
        return null;
    }

    public TextView hookUpdateMenuItemButtonForText(View menuItemButton) {
        if (menuItemButton != null) {
            TextView buttonText = (TextView) menuItemButton.findViewById(R.id.inbox_text6);
            return buttonText;
        }
        return null;
    }

    public ImageView hookUpdateMenuItemButtonForIcon(View menuItemButton) {
        if (menuItemButton != null) {
            ImageView buttonIcon = (ImageView) menuItemButton.findViewById(R.id.inbox_text4);
            return buttonIcon;
        }
        return null;
    }

    public ViewGroup hookCreateContentContainer(Context context) {
        if (context != null) {
            ViewGroup contentContainer = (ViewGroup) LayoutInflater.from(context).inflate(201917458, (ViewGroup) null);
            return contentContainer;
        }
        return null;
    }

    public void loadAppIcon(MenuItem menuItem, ImageView imageView, TextView textView) {
        if (imageView == null || menuItem == null) {
            return;
        }
        try {
            Context context = imageView.getContext();
            Intent menuIntent = menuItem.getIntent();
            String intentPackageName = getPackageNameFromIntent(menuIntent);
            String currentPackageName = context.getPackageName();
            if (blockIconOfIntentPackage(intentPackageName)) {
                return;
            }
            Drawable iconDrawable = null;
            if (showIconOfCurrentPackage(currentPackageName) && showIconOfCurrentId(context, currentPackageName, menuItem.getItemId())) {
                iconDrawable = menuItem.getIcon();
            }
            if (iconDrawable == null) {
                PackageManager packageManager = context.getPackageManager();
                ApplicationInfo info = packageManager.getApplicationInfo(intentPackageName, 0);
                iconDrawable = info.loadIcon(packageManager);
                checkSupportUxOnline(packageManager, currentPackageName);
                if (!this.mSupportUxOnline.booleanValue()) {
                    if (OplusThirdPartUtil.getDefaultTheme(context.getUserId())) {
                        iconDrawable = OplusUxIconManager.getUxIconDrawable(packageManager, intentPackageName, iconDrawable, false);
                    } else {
                        IconUtil.initConvertIcon(context);
                        Bitmap uxBitmap = OplusConvertIcon.convertIconBitmap(iconDrawable, context.getResources(), true);
                        iconDrawable = new BitmapDrawable(context.getResources(), uxBitmap);
                    }
                }
            }
            if (iconDrawable != null) {
                imageView.setVisibility(0);
                imageView.setImageDrawable(iconDrawable);
                int paddingStart = (int) ((context.getResources().getConfiguration().densityDpi * 8) / 160.0f);
                textView.setPaddingRelative(paddingStart, 0, 0, 0);
            }
        } catch (Exception e) {
        }
    }

    private void checkSupportUxOnline(PackageManager packageManager, String currentPackageName) {
        if (this.mSupportUxOnline == null) {
            this.mSupportUxOnline = Boolean.valueOf(OplusThemeManager.getInstance().supportUxOnline(packageManager, currentPackageName));
        }
    }

    public void addRoundCornerAnimation(AnimationSet animationSet, Interpolator interpolator, int duration, final boolean isOpening, final ViewGroup container) {
        if (container == null) {
            return;
        }
        final int overflowCornerRadius = container.getResources().getDimensionPixelSize(201654396);
        final float weight = getWeight(container.getResources(), 201654548);
        Animation animation = new Animation() { // from class: com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopupExtImpl.2
            @Override // android.view.animation.Animation
            protected void applyTransformation(float interpolatedTime, Transformation t) {
                int cornerRadius;
                if (isOpening) {
                    cornerRadius = overflowCornerRadius - ((int) ((overflowCornerRadius - 48) * interpolatedTime));
                } else {
                    int cornerRadius2 = overflowCornerRadius;
                    cornerRadius = ((int) ((cornerRadius2 - 48) * interpolatedTime)) + 48;
                }
                final int cornerRadius3 = cornerRadius;
                if (interpolatedTime >= 1.0f) {
                    LocalFloatingToolbarPopupExtImpl.this.updateBlurDrawableCornerRadius(container, cornerRadius3);
                }
                container.setOutlineProvider(new ViewOutlineProvider() { // from class: com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopupExtImpl.2.1
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setAlpha(1.0f);
                        OplusOutline oplusOutline = new OplusOutline(outline);
                        oplusOutline.setSmoothRoundRect(0, 0, container.getWidth(), container.getHeight(), cornerRadius3, weight);
                    }
                });
                container.invalidateOutline();
            }
        };
        animation.setDuration(duration);
        animation.setInterpolator(interpolator);
        animationSet.addAnimation(animation);
    }

    private boolean blockIconOfIntentPackage(String packageName) {
        return this.mBlockIconOfIntentPackList.contains(packageName);
    }

    private boolean showIconOfCurrentPackage(String packageName) {
        return this.mShowIconOfCurrentPackList.contains(packageName);
    }

    private boolean showIconOfCurrentId(Context context, String packageName, int id) {
        if (this.mShowIconOfCurrentItemIdMap.containsKey(packageName)) {
            return id == this.mShowIconOfCurrentItemIdMap.get(packageName).intValue();
        }
        int resId = context.getResources().getIdentifier(MENU_TEXT_AIGC, OplusDeepThinkerManager.ARG_ID, packageName);
        if (resId <= 0) {
            return false;
        }
        this.mShowIconOfCurrentItemIdMap.put(packageName, Integer.valueOf(resId));
        return resId == id;
    }

    private String getPackageNameFromIntent(Intent intent) {
        ComponentName componentName;
        if (intent == null || (componentName = intent.getComponent()) == null) {
            return "";
        }
        return componentName.getPackageName();
    }

    public void hookSetBlurDrawable(final View view) {
        if (view == null) {
            return;
        }
        if (!view.isHardwareAccelerated()) {
            Log.w(TAG, " Software rendering doesn't support background blur!");
            return;
        }
        try {
            if (this.mWindowManager == null) {
                this.mWindowManager = (WindowManager) view.getContext().getSystemService("window");
            }
            boolean blurEnabled = this.mWindowManager.isCrossWindowBlurEnabled();
            if (view != null && blurEnabled && isHighPerformanceLevel()) {
                view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.android.internal.widget.floatingtoolbar.LocalFloatingToolbarPopupExtImpl.3
                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewAttachedToWindow(View v) {
                        LocalFloatingToolbarPopupExtImpl.this.setBlurDrawable(view);
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public void onViewDetachedFromWindow(View v) {
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "hook set hookSetBlurDrawable error --- " + e + "," + Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBlurDrawable(View view) {
        try {
            this.mViewManager = new ViewRootManager(view);
            Drawable mbackgroundBlurDrawable = this.mViewManager.getBackgroundBlurDrawable();
            OplusBlurParam blurParam = new OplusBlurParam();
            int cornerSize = view.getResources().getDimensionPixelSize(201654396);
            float weight = getWeight(view.getResources(), 201654548);
            int blendBlur = view.getResources().getColor(201719907);
            int mixdnBlur = view.getResources().getColor(201719908);
            int colorBlur = view.getResources().getColor(201719909);
            boolean isNight = OplusDarkModeUtil.isNightMode(view.getContext());
            int mode = isNight ? 2 : 3;
            float rBlend = ((blendBlur >> 16) & 255) / 255.0f;
            float gBlend = ((blendBlur >> 8) & 255) / 255.0f;
            float bBlend = (blendBlur & 255) / 255.0f;
            float aBlend = ((blendBlur >> 24) & 255) / 255.0f;
            float[] blend = {rBlend, gBlend, bBlend, aBlend};
            float rMix = ((mixdnBlur >> 16) & 255) / 255.0f;
            float gMix = ((mixdnBlur >> 8) & 255) / 255.0f;
            float bMix = (mixdnBlur & 255) / 255.0f;
            float aMix = ((mixdnBlur >> 24) & 255) / 255.0f;
            float[] mix = {rMix, gMix, bMix, aMix};
            blurParam.setBlurType(2);
            blurParam.setMaterialParams(mode, blend, mix);
            blurParam.setSmoothCornerWeight(weight);
            this.mViewManager.setBlurParams(blurParam);
            this.mViewManager.setCornerRadius(cornerSize);
            this.mViewManager.setBlurRadius(BLUR_RADIUS);
            this.mViewManager.setColor(colorBlur);
            view.setBackground(mbackgroundBlurDrawable);
        } catch (Exception e) {
            Log.e(TAG, "setBlurDrawable error --- " + e + "," + Log.getStackTraceString(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBlurDrawableCornerRadius(View view, int cornerSize) {
        if (this.mViewManager != null) {
            Drawable backgroundBlurDrawable = this.mViewManager.getBackgroundBlurDrawable();
            this.mViewManager.setCornerRadius(cornerSize);
            view.setBackground(backgroundBlurDrawable);
        }
    }

    public int hookGetShadowSize(Context context) {
        try {
            return context.getResources().getDimensionPixelSize(201654540);
        } catch (Exception e) {
            Log.e(TAG, "hookGetShadowSize error --- " + e + "," + Log.getStackTraceString(e));
            return 0;
        }
    }

    public int hookGetMarginHorizontal(int defaultValue) {
        return 201654501;
    }

    private boolean isHighPerformanceLevel() {
        return S_ANIMATION_LEVEL == 1 || S_ANIMATION_LEVEL == 2;
    }

    private float getWeight(Resources resources, int id) {
        if (this.mWeight == 0.0f) {
            this.mWeight = getFloat(resources, id);
        }
        return this.mWeight;
    }

    private float getFloat(Resources resources, int id) {
        TypedValue outValue = new TypedValue();
        try {
            resources.getValue(id, outValue, true);
            float result = outValue.getFloat();
            return result;
        } catch (Resources.NotFoundException | NumberFormatException e) {
            Log.e(TAG, "getFloat: failed error=" + e);
            return 0.0f;
        }
    }
}
