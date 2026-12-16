package android.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.flags.Flags;
import com.android.internal.util.XmlUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class PointerIcon implements Parcelable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final float DEFAULT_POINTER_SCALE = 1.0f;
    public static final float LARGE_POINTER_SCALE = 2.5f;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BEGIN = 0;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BLACK = 0;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_BLUE = 4;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_END = 4;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_GREEN = 1;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_PINK = 3;
    public static final int POINTER_ICON_VECTOR_STYLE_FILL_YELLOW = 2;
    private static final String TAG = "PointerIcon";
    public static final int TYPE_ALIAS = 1010;
    public static final int TYPE_ALL_SCROLL = 1013;
    public static final int TYPE_ARROW = 1000;
    public static final int TYPE_CELL = 1006;
    public static final int TYPE_CONTEXT_MENU = 1001;
    public static final int TYPE_COPY = 1011;
    public static final int TYPE_CROSSHAIR = 1007;
    public static final int TYPE_CUSTOM = -1;
    public static final int TYPE_DEFAULT = 1000;
    public static final int TYPE_GRAB = 1020;
    public static final int TYPE_GRABBING = 1021;
    public static final int TYPE_HAND = 1002;
    public static final int TYPE_HANDWRITING = 1022;
    public static final int TYPE_HELP = 1003;
    public static final int TYPE_HORIZONTAL_DOUBLE_ARROW = 1014;
    public static final int TYPE_NOT_SPECIFIED = 1;
    public static final int TYPE_NO_DROP = 1012;
    public static final int TYPE_NULL = 0;
    private static final int TYPE_OEM_FIRST = 10000;
    public static final int TYPE_SPOT_ANCHOR = 2002;
    public static final int TYPE_SPOT_HOVER = 2000;
    public static final int TYPE_SPOT_TOUCH = 2001;
    public static final int TYPE_TEXT = 1008;
    public static final int TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW = 1017;
    public static final int TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW = 1016;
    public static final int TYPE_VERTICAL_DOUBLE_ARROW = 1015;
    public static final int TYPE_VERTICAL_TEXT = 1009;
    public static final int TYPE_WAIT = 1004;
    public static final int TYPE_ZOOM_IN = 1018;
    public static final int TYPE_ZOOM_OUT = 1019;
    private Bitmap mBitmap;
    private Bitmap[] mBitmapFrames;
    private boolean mDrawNativeDropShadow;
    private int mDurationPerFrame;
    private float mHotSpotX;
    private float mHotSpotY;
    private final int mType;
    private static final SparseArray<PointerIcon> SYSTEM_ICONS = new SparseArray<>();
    public static final Parcelable.Creator<PointerIcon> CREATOR = new Parcelable.Creator<PointerIcon>() { // from class: android.view.PointerIcon.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PointerIcon createFromParcel(Parcel in) {
            int type = in.readInt();
            if (type != -1) {
                return PointerIcon.getSystemIcon(type);
            }
            PointerIcon icon = PointerIcon.create((Bitmap) Bitmap.CREATOR.createFromParcel(in), in.readFloat(), in.readFloat());
            icon.mDrawNativeDropShadow = in.readBoolean();
            return icon;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PointerIcon[] newArray(int size) {
            return new PointerIcon[size];
        }
    };

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public @interface PointerIconVectorStyleFill {
    }

    private PointerIcon(int type) {
        this.mType = type;
    }

    public static PointerIcon getSystemIcon(Context context, int type) {
        if (context == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        return getSystemIcon(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PointerIcon getSystemIcon(int type) {
        if (type == -1) {
            throw new IllegalArgumentException("cannot get system icon for TYPE_CUSTOM");
        }
        PointerIcon icon = SYSTEM_ICONS.get(type);
        if (icon == null) {
            PointerIcon icon2 = new PointerIcon(type);
            SYSTEM_ICONS.put(type, icon2);
            return icon2;
        }
        return icon;
    }

    public static PointerIcon getLoadedSystemIcon(Context context, int type, boolean useLargeIcons, float pointerScale) {
        int defStyle;
        if (type == 1) {
            throw new IllegalStateException("Cannot load icon for type TYPE_NOT_SPECIFIED");
        }
        if (type == -1) {
            throw new IllegalArgumentException("Custom icons must be loaded when they're created");
        }
        int typeIndex = getSystemIconTypeIndex(type);
        if (typeIndex < 0) {
            typeIndex = getSystemIconTypeIndex(1000);
        }
        if (Flags.enableVectorCursorA11ySettings()) {
            defStyle = R.style.Widget.DeviceDefault.Light.GestureOverlayView;
        } else if (useLargeIcons) {
            defStyle = R.style.Preference;
        } else if (Flags.enableVectorCursors()) {
            defStyle = R.style.Widget.DeviceDefault.Light.GestureOverlayView;
        } else {
            defStyle = R.style.Preference.DeviceDefault.DialogPreference.EditTextPreference;
        }
        TypedArray a = context.obtainStyledAttributes(null, com.android.internal.R.styleable.Pointer, 0, defStyle);
        int resourceId = a.getResourceId(typeIndex, -1);
        a.recycle();
        if (resourceId == -1) {
            Log.w(TAG, "Missing theme resources for pointer icon type " + type);
            if (type == 1000) {
                return getSystemIcon(0);
            }
            return getLoadedSystemIcon(context, 1000, useLargeIcons, pointerScale);
        }
        PointerIcon icon = new PointerIcon(type);
        icon.loadResource(context.getResources(), resourceId, context.getTheme(), pointerScale);
        return icon;
    }

    private boolean isLoaded() {
        return this.mBitmap != null && this.mHotSpotX >= 0.0f && this.mHotSpotX < ((float) this.mBitmap.getWidth()) && this.mHotSpotY >= 0.0f && this.mHotSpotY < ((float) this.mBitmap.getHeight());
    }

    public static PointerIcon create(Bitmap bitmap, float hotSpotX, float hotSpotY) {
        if (bitmap == null) {
            throw new IllegalArgumentException("bitmap must not be null");
        }
        validateHotSpot(bitmap, hotSpotX, hotSpotY, false);
        PointerIcon icon = new PointerIcon(-1);
        icon.mBitmap = bitmap;
        icon.mHotSpotX = hotSpotX;
        icon.mHotSpotY = hotSpotY;
        return icon;
    }

    public static PointerIcon load(Resources resources, int resourceId) {
        if (resources == null) {
            throw new IllegalArgumentException("resources must not be null");
        }
        PointerIcon icon = new PointerIcon(-1);
        icon.loadResource(resources, resourceId, null, 1.0f);
        return icon;
    }

    public int getType() {
        return this.mType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int flags) {
        out.writeInt(this.mType);
        if (this.mType != -1) {
            return;
        }
        if (!isLoaded()) {
            throw new IllegalStateException("Custom icon should be loaded upon creation");
        }
        this.mBitmap.writeToParcel(out, flags);
        out.writeFloat(this.mHotSpotX);
        out.writeFloat(this.mHotSpotY);
        out.writeBoolean(this.mDrawNativeDropShadow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof PointerIcon)) {
            return false;
        }
        PointerIcon otherIcon = (PointerIcon) other;
        if (this.mType == otherIcon.mType && this.mBitmap == otherIcon.mBitmap && this.mHotSpotX == otherIcon.mHotSpotX && this.mHotSpotY == otherIcon.mHotSpotY) {
            return true;
        }
        return false;
    }

    private Bitmap getBitmapFromDrawable(BitmapDrawable bitmapDrawable) {
        Bitmap bitmap = bitmapDrawable.getBitmap();
        int scaledWidth = bitmapDrawable.getIntrinsicWidth();
        int scaledHeight = bitmapDrawable.getIntrinsicHeight();
        if (scaledWidth == bitmap.getWidth() && scaledHeight == bitmap.getHeight()) {
            return bitmap;
        }
        Rect src = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF dst = new RectF(0.0f, 0.0f, scaledWidth, scaledHeight);
        Bitmap scaled = Bitmap.createBitmap(scaledWidth, scaledHeight, bitmap.getConfig());
        Canvas canvas = new Canvas(scaled);
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        canvas.drawBitmap(bitmap, src, dst, paint);
        return scaled;
    }

    private BitmapDrawable getBitmapDrawableFromVectorDrawable(Resources resources, VectorDrawable vectorDrawable, float pointerScale) {
        Bitmap bitmap = Bitmap.createBitmap(resources.getDisplayMetrics(), (int) (vectorDrawable.getIntrinsicWidth() * pointerScale), (int) (vectorDrawable.getIntrinsicHeight() * pointerScale), Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        vectorDrawable.draw(canvas);
        return new BitmapDrawable(resources, bitmap);
    }

    private void loadResource(Resources resources, int resourceId, Resources.Theme theme, float pointerScale) {
        Drawable drawable;
        int bitmapRes;
        XmlResourceParser parser = resources.getXml(resourceId);
        try {
            XmlUtils.beginDocument(parser, "pointer-icon");
            TypedArray a = resources.obtainAttributes(parser, com.android.internal.R.styleable.PointerIcon);
            int bitmapRes2 = a.getResourceId(0, 0);
            float hotSpotX = a.getDimension(1, 0.0f) * pointerScale;
            float hotSpotY = a.getDimension(2, 0.0f) * pointerScale;
            a.recycle();
            parser.close();
            if (bitmapRes2 == 0) {
                throw new IllegalArgumentException("<pointer-icon> is missing bitmap attribute.");
            }
            Drawable drawable2 = resources.getDrawable(bitmapRes2, theme);
            if (drawable2 instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawable2;
                int frames = animationDrawable.getNumberOfFrames();
                Drawable drawable3 = animationDrawable.getFrame(0);
                if (frames != 1) {
                    this.mDurationPerFrame = animationDrawable.getDuration(0);
                    this.mBitmapFrames = new Bitmap[frames - 1];
                    int width = drawable3.getIntrinsicWidth();
                    int height = drawable3.getIntrinsicHeight();
                    boolean isVectorAnimation = drawable3 instanceof VectorDrawable;
                    this.mDrawNativeDropShadow = isVectorAnimation;
                    int i = 1;
                    while (i < frames) {
                        Drawable drawableFrame = animationDrawable.getFrame(i);
                        Drawable drawable4 = drawable3;
                        if (drawableFrame instanceof BitmapDrawable) {
                            bitmapRes = bitmapRes2;
                        } else {
                            if (!(drawableFrame instanceof VectorDrawable)) {
                                throw new IllegalArgumentException("Frame of an animated pointer icon must refer to a bitmap drawable or vector drawable.");
                            }
                            bitmapRes = bitmapRes2;
                        }
                        if (isVectorAnimation != (drawableFrame instanceof VectorDrawable)) {
                            throw new IllegalArgumentException("The drawable of the " + i + "-th frame is a different type from the others. All frames should be the same type.");
                        }
                        if (drawableFrame.getIntrinsicWidth() == width && drawableFrame.getIntrinsicHeight() == height) {
                            if (isVectorAnimation) {
                                drawableFrame = getBitmapDrawableFromVectorDrawable(resources, (VectorDrawable) drawableFrame, pointerScale);
                            }
                            this.mBitmapFrames[i - 1] = getBitmapFromDrawable((BitmapDrawable) drawableFrame);
                            i++;
                            drawable3 = drawable4;
                            bitmapRes2 = bitmapRes;
                            width = width;
                        }
                        throw new IllegalArgumentException("The bitmap size of " + i + "-th frame is different. All frames should have the exact same size and share the same hotspot.");
                    }
                    drawable = drawable3;
                } else {
                    Log.w(TAG, "Animation icon with single frame -- simply treating the first frame as a normal bitmap icon.");
                    drawable = drawable3;
                }
                drawable2 = drawable;
            }
            if (drawable2 instanceof VectorDrawable) {
                this.mDrawNativeDropShadow = true;
                drawable2 = getBitmapDrawableFromVectorDrawable(resources, (VectorDrawable) drawable2, pointerScale);
            }
            if (!(drawable2 instanceof BitmapDrawable)) {
                throw new IllegalArgumentException("<pointer-icon> bitmap attribute must refer to a bitmap drawable.");
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable2;
            Bitmap bitmap = getBitmapFromDrawable(bitmapDrawable);
            validateHotSpot(bitmap, hotSpotX, hotSpotY, true);
            this.mBitmap = bitmap;
            this.mHotSpotX = hotSpotX;
            this.mHotSpotY = hotSpotY;
        } catch (Exception ex) {
            try {
                throw new IllegalArgumentException("Exception parsing pointer icon resource.", ex);
            } catch (Throwable th) {
                ex = th;
                parser.close();
                throw ex;
            }
        } catch (Throwable th2) {
            ex = th2;
            parser.close();
            throw ex;
        }
    }

    public String toString() {
        return "PointerIcon{type=" + typeToString(this.mType) + ", hotspotX=" + this.mHotSpotX + ", hotspotY=" + this.mHotSpotY + "}";
    }

    private static void validateHotSpot(Bitmap bitmap, float hotSpotX, float hotSpotY, boolean isScaled) {
        if (hotSpotX < 0.0f || (!isScaled ? hotSpotX >= bitmap.getWidth() : ((int) hotSpotX) > bitmap.getWidth())) {
            throw new IllegalArgumentException("x hotspot lies outside of the bitmap area");
        }
        if (hotSpotY >= 0.0f) {
            if (isScaled) {
                if (((int) hotSpotY) <= bitmap.getHeight()) {
                    return;
                }
            } else if (hotSpotY < bitmap.getHeight()) {
                return;
            }
        }
        throw new IllegalArgumentException("y hotspot lies outside of the bitmap area");
    }

    private static int getSystemIconTypeIndex(int type) {
        switch (type) {
            case 1000:
                return 2;
            case 1001:
                return 4;
            case 1002:
                return 9;
            case 1003:
                return 11;
            case 1004:
                return 22;
            case TYPE_CELL /* 1006 */:
                return 3;
            case TYPE_CROSSHAIR /* 1007 */:
                return 6;
            case TYPE_TEXT /* 1008 */:
                return 17;
            case TYPE_VERTICAL_TEXT /* 1009 */:
                return 21;
            case TYPE_ALIAS /* 1010 */:
                return 0;
            case TYPE_COPY /* 1011 */:
                return 5;
            case TYPE_NO_DROP /* 1012 */:
                return 13;
            case TYPE_ALL_SCROLL /* 1013 */:
                return 1;
            case TYPE_HORIZONTAL_DOUBLE_ARROW /* 1014 */:
                return 12;
            case TYPE_VERTICAL_DOUBLE_ARROW /* 1015 */:
                return 20;
            case TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW /* 1016 */:
                return 19;
            case 1017:
                return 18;
            case TYPE_ZOOM_IN /* 1018 */:
                return 23;
            case TYPE_ZOOM_OUT /* 1019 */:
                return 24;
            case TYPE_GRAB /* 1020 */:
                return 7;
            case TYPE_GRABBING /* 1021 */:
                return 8;
            case TYPE_HANDWRITING /* 1022 */:
                return 10;
            case 2000:
                return 15;
            case 2001:
                return 16;
            case 2002:
                return 14;
            default:
                return -1;
        }
    }

    public static String typeToString(int type) {
        switch (type) {
            case -1:
                return "CUSTOM";
            case 0:
                return "NULL";
            case 1:
                return "NOT_SPECIFIED";
            case 1000:
                return "ARROW";
            case 1001:
                return "CONTEXT_MENU";
            case 1002:
                return "HAND";
            case 1003:
                return "HELP";
            case 1004:
                return "WAIT";
            case TYPE_CELL /* 1006 */:
                return "CELL";
            case TYPE_CROSSHAIR /* 1007 */:
                return "CROSSHAIR";
            case TYPE_TEXT /* 1008 */:
                return "TEXT";
            case TYPE_VERTICAL_TEXT /* 1009 */:
                return "VERTICAL_TEXT";
            case TYPE_ALIAS /* 1010 */:
                return "ALIAS";
            case TYPE_COPY /* 1011 */:
                return "COPY";
            case TYPE_NO_DROP /* 1012 */:
                return "NO_DROP";
            case TYPE_ALL_SCROLL /* 1013 */:
                return "ALL_SCROLL";
            case TYPE_HORIZONTAL_DOUBLE_ARROW /* 1014 */:
                return "HORIZONTAL_DOUBLE_ARROW";
            case TYPE_VERTICAL_DOUBLE_ARROW /* 1015 */:
                return "VERTICAL_DOUBLE_ARROW";
            case TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW /* 1016 */:
                return "TOP_RIGHT_DIAGONAL_DOUBLE_ARROW";
            case 1017:
                return "TOP_LEFT_DIAGONAL_DOUBLE_ARROW";
            case TYPE_ZOOM_IN /* 1018 */:
                return "ZOOM_IN";
            case TYPE_ZOOM_OUT /* 1019 */:
                return "ZOOM_OUT";
            case TYPE_GRAB /* 1020 */:
                return "GRAB";
            case TYPE_GRABBING /* 1021 */:
                return "GRABBING";
            case TYPE_HANDWRITING /* 1022 */:
                return "HANDWRITING";
            case 2000:
                return "SPOT_HOVER";
            case 2001:
                return "SPOT_TOUCH";
            case 2002:
                return "SPOT_ANCHOR";
            default:
                return Integer.toString(type);
        }
    }

    public static int vectorFillStyleToResource(int fillStyle) {
        switch (fillStyle) {
            case 0:
            default:
                return R.style.Preference.DeviceDefault.DialogPreference.YesNoPreference;
            case 1:
                return R.style.Preference.DeviceDefault.PreferenceScreen;
            case 2:
                return R.style.Preference.DeviceDefault.SeekBarPreference;
            case 3:
                return R.style.Preference.DeviceDefault.RingtonePreference;
            case 4:
                return R.style.Preference.DeviceDefault.Information;
        }
    }

    public void setDrawNativeDropShadow(boolean drawNativeDropShadow) {
        this.mDrawNativeDropShadow = drawNativeDropShadow;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }
}
