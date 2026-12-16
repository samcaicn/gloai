package android.window;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.SurfaceControl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class OplusStartingWindowExtendedInfo implements Parcelable {
    public static final Parcelable.Creator<OplusStartingWindowExtendedInfo> CREATOR = new Parcelable.Creator<OplusStartingWindowExtendedInfo>() { // from class: android.window.OplusStartingWindowExtendedInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusStartingWindowExtendedInfo createFromParcel(Parcel in) {
            return new OplusStartingWindowExtendedInfo(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OplusStartingWindowExtendedInfo[] newArray(int size) {
            return new OplusStartingWindowExtendedInfo[size];
        }
    };
    private IBinder mAppToken;
    private boolean mForceBigIcon;
    private boolean mForceLightMode;
    private boolean mForceNightMode;
    private boolean mForcePreview;
    private boolean mForceSolidColorSplash;
    private boolean mIsExceptionListApp;
    private boolean mIsSystemApp;
    private boolean mNotSupportNightMode;
    private Bitmap mPreviewBitmap;
    private SurfaceControl mQuickStartingSurface;
    private boolean mShouldDrawBackground;
    private boolean mSupportSplashScreenPreview;

    public OplusStartingWindowExtendedInfo() {
    }

    protected OplusStartingWindowExtendedInfo(Parcel in) {
        this.mAppToken = in.readStrongBinder();
        this.mSupportSplashScreenPreview = in.readBoolean();
        this.mIsSystemApp = in.readBoolean();
        this.mPreviewBitmap = (Bitmap) in.readParcelable(Bitmap.class.getClassLoader());
        this.mIsExceptionListApp = in.readBoolean();
        this.mShouldDrawBackground = in.readBoolean();
        this.mForceSolidColorSplash = in.readBoolean();
        this.mForceLightMode = in.readBoolean();
        this.mForceNightMode = in.readBoolean();
        this.mNotSupportNightMode = in.readBoolean();
        this.mForcePreview = in.readBoolean();
        this.mForceBigIcon = in.readBoolean();
        this.mQuickStartingSurface = (SurfaceControl) in.readParcelable(SurfaceControl.class.getClassLoader(), SurfaceControl.class);
    }

    public void setPreviewBitmap(Bitmap previewBitmap) {
        this.mPreviewBitmap = previewBitmap;
    }

    public Bitmap getPreviewBitmap() {
        return this.mPreviewBitmap;
    }

    public void setSupportSplashScreenPreview(boolean mSupportSplashScreenPreview) {
        this.mSupportSplashScreenPreview = mSupportSplashScreenPreview;
    }

    public boolean isSupportSplashScreenPreview() {
        return this.mSupportSplashScreenPreview;
    }

    public void setAppToken(IBinder token) {
        this.mAppToken = token;
    }

    public IBinder getAppToken() {
        return this.mAppToken;
    }

    public void setSystemApp(boolean systemApp) {
        this.mIsSystemApp = systemApp;
    }

    public boolean isSystemApp() {
        return this.mIsSystemApp;
    }

    public boolean isExceptionListApp() {
        return this.mIsExceptionListApp;
    }

    public void setExceptionListApp(boolean isExceptionListApp) {
        this.mIsExceptionListApp = isExceptionListApp;
    }

    public boolean shouldDrawBackground() {
        return this.mShouldDrawBackground;
    }

    public void setShouldDrawBackground(boolean shouldDrawBackground) {
        this.mShouldDrawBackground = shouldDrawBackground;
    }

    public boolean isForceSolidColorSplash() {
        return this.mForceSolidColorSplash;
    }

    public void setForceSolidColorSplash(boolean solidColor) {
        this.mForceSolidColorSplash = solidColor;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStrongBinder(this.mAppToken);
        dest.writeBoolean(this.mSupportSplashScreenPreview);
        dest.writeBoolean(this.mIsSystemApp);
        dest.writeParcelable(this.mPreviewBitmap, flags);
        dest.writeBoolean(this.mIsExceptionListApp);
        dest.writeBoolean(this.mShouldDrawBackground);
        dest.writeBoolean(this.mForceSolidColorSplash);
        dest.writeBoolean(this.mForceLightMode);
        dest.writeBoolean(this.mForceNightMode);
        dest.writeBoolean(this.mNotSupportNightMode);
        dest.writeBoolean(this.mForcePreview);
        dest.writeBoolean(this.mForceBigIcon);
        dest.writeParcelable(this.mQuickStartingSurface, flags);
    }

    public boolean isForcePreview() {
        return this.mForcePreview;
    }

    public void setForcePreview(boolean forcePreview) {
        this.mForcePreview = forcePreview;
    }

    public boolean isForceBigIcon() {
        return this.mForceBigIcon;
    }

    public void setForceBigIcon(boolean forceBigIcon) {
        this.mForceBigIcon = forceBigIcon;
    }

    public boolean isNotSupportNightMode() {
        return this.mNotSupportNightMode;
    }

    public void setNotSupportNightMode(boolean notSupportNightMode) {
        this.mNotSupportNightMode = notSupportNightMode;
    }

    public boolean isForceLightMode() {
        return this.mForceLightMode;
    }

    public void setForceLightMode(boolean forceLightMode) {
        this.mForceLightMode = forceLightMode;
    }

    public boolean isForceNightMode() {
        return this.mForceNightMode;
    }

    public void setForceNightMode(boolean forceNightMode) {
        this.mForceNightMode = forceNightMode;
    }

    public void setQuickStartingSurface(SurfaceControl surface) {
        this.mQuickStartingSurface = surface;
    }

    public SurfaceControl getQuickStartingSurface() {
        return this.mQuickStartingSurface;
    }

    public String toString() {
        return "OplusStartingWindowExtendedInfo{mAppToken=" + this.mAppToken + ", mSupportSplashScreenPreview=" + this.mSupportSplashScreenPreview + ", mIsSystemApp=" + this.mIsSystemApp + ", mIsExceptionListApp=" + this.mIsExceptionListApp + ", mPreviewBitmap=" + this.mPreviewBitmap + ", mShouldDrawBackground=" + this.mShouldDrawBackground + ", mForceLightMode=" + this.mForceLightMode + ", mForceNightMode=" + this.mForceNightMode + ", mNotSupportNightMode=" + this.mNotSupportNightMode + ", mForcePreview=" + this.mForcePreview + ", mForceBigIcon=" + this.mForceBigIcon + ", mQuickStartingSurface=" + this.mQuickStartingSurface + ", mForceSolidColorSplash=" + this.mForceSolidColorSplash + '}';
    }
}
