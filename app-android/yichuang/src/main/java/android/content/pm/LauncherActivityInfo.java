package android.content.pm;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.icu.text.UnicodeSet;
import android.os.UserHandle;
import android.text.TextUtils;
import com.android.internal.hidden_from_bootclasspath.android.content.pm.Flags;
import java.util.Objects;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class LauncherActivityInfo {
    private static final UnicodeSet TRIMMABLE_CHARACTERS = new UnicodeSet("[[:White_Space:][:Default_Ignorable_Code_Point:][:gc=Cc:]]", false).freeze();
    private final LauncherActivityInfoInternal mInternal;
    private ILauncherActivityInfoExt mLauncherActivityInfoExt = (ILauncherActivityInfoExt) ExtLoader.type(ILauncherActivityInfoExt.class).base(this).create();
    private final PackageManager mPm;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LauncherActivityInfo(Context context, LauncherActivityInfoInternal internal) {
        this.mPm = context.getPackageManager();
        this.mInternal = internal;
    }

    public ComponentName getComponentName() {
        return this.mInternal.getComponentName();
    }

    public UserHandle getUser() {
        return this.mInternal.getUser();
    }

    public CharSequence getLabel() {
        if (!Flags.lightweightInvisibleLabelDetection()) {
            return getActivityInfo().loadLabel(this.mPm);
        }
        CharSequence label = trim(getActivityInfo().loadLabel(this.mPm));
        if (TextUtils.isEmpty(label)) {
            CharSequence label2 = trim(getApplicationInfo().loadLabel(this.mPm));
            if (TextUtils.isEmpty(label2)) {
                return getComponentName().getPackageName();
            }
            return label2;
        }
        return label;
    }

    public float getLoadingProgress() {
        return this.mInternal.getIncrementalStatesInfo().getProgress();
    }

    public Drawable getIcon(int density) {
        int iconRes = getActivityInfo().getIconResource();
        Drawable icon = null;
        if (density != 0 && iconRes != 0 && !this.mLauncherActivityInfoExt.isOplusIcons()) {
            try {
                Resources resources = this.mPm.getResourcesForApplication(getActivityInfo().applicationInfo);
                icon = resources.getDrawableForDensity(iconRes, density);
            } catch (PackageManager.NameNotFoundException | Resources.NotFoundException e) {
            }
        }
        if (icon == null) {
            return getActivityInfo().loadIcon(this.mPm);
        }
        return icon;
    }

    public int getApplicationFlags() {
        return getActivityInfo().flags;
    }

    public ActivityInfo getActivityInfo() {
        return this.mInternal.getActivityInfo();
    }

    public ApplicationInfo getApplicationInfo() {
        return getActivityInfo().applicationInfo;
    }

    public long getFirstInstallTime() {
        try {
            return this.mPm.getPackageInfo(getActivityInfo().packageName, 8192).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e) {
            return 0L;
        }
    }

    public String getName() {
        return getActivityInfo().name;
    }

    public Drawable getBadgedIcon(int density) {
        getIcon(density);
        return this.mLauncherActivityInfoExt.getBadgedIcon(density, this.mPm, this.mInternal.getUser(), this.mInternal.getActivityInfo());
    }

    private static boolean isTrimmable(Paint paint, CharSequence ch) {
        Objects.requireNonNull(paint);
        Objects.requireNonNull(ch);
        if (TextUtils.isEmpty(ch) || Character.codePointCount(ch, 0, ch.length()) != 1) {
            return false;
        }
        return TRIMMABLE_CHARACTERS.contains(ch) || !paint.hasGlyph(ch.toString());
    }

    public static CharSequence trimStart(CharSequence sequence) {
        Objects.requireNonNull(sequence);
        if (TextUtils.isEmpty(sequence)) {
            return sequence;
        }
        Paint paint = new Paint();
        int trimCount = 0;
        int[] codePoints = sequence.codePoints().toArray();
        for (int i : codePoints) {
            String ch = new String(new int[]{i}, 0, 1);
            if (!isTrimmable(paint, ch)) {
                break;
            }
            trimCount += ch.length();
        }
        if (trimCount == 0) {
            return sequence;
        }
        return sequence.subSequence(trimCount, sequence.length());
    }

    public static CharSequence trimEnd(CharSequence sequence) {
        Objects.requireNonNull(sequence);
        if (TextUtils.isEmpty(sequence)) {
            return sequence;
        }
        Paint paint = new Paint();
        int trimCount = 0;
        int[] codePoints = sequence.codePoints().toArray();
        for (int i = codePoints.length - 1; i >= 0; i--) {
            String ch = new String(new int[]{codePoints[i]}, 0, 1);
            if (!isTrimmable(paint, ch)) {
                break;
            }
            trimCount += ch.length();
        }
        if (trimCount == 0) {
            return sequence;
        }
        return sequence.subSequence(0, sequence.length() - trimCount);
    }

    public static CharSequence trim(CharSequence sequence) {
        Objects.requireNonNull(sequence);
        if (TextUtils.isEmpty(sequence)) {
            return sequence;
        }
        CharSequence result = trimStart(sequence);
        if (TextUtils.isEmpty(result)) {
            return result;
        }
        return trimEnd(result);
    }
}
