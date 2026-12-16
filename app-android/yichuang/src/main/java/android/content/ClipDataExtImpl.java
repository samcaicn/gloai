package android.content;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ClipDataExtImpl implements IClipDataExt {
    private boolean mIsWriteByUser = true;
    private String mPrimaryClipPackage;

    public ClipDataExtImpl(Object base) {
    }

    public void readFromParcel(Parcel in) {
        this.mIsWriteByUser = in.readBoolean();
        this.mPrimaryClipPackage = in.readString();
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeBoolean(this.mIsWriteByUser);
        dest.writeString(this.mPrimaryClipPackage);
    }

    public void setIsWriteByUser(boolean isWriteByUser) {
        this.mIsWriteByUser = isWriteByUser;
    }

    public boolean isWriteByUser() {
        return this.mIsWriteByUser;
    }

    public void setPrimaryClipPackage(String mPrimaryClipPackage) {
        this.mPrimaryClipPackage = mPrimaryClipPackage;
    }

    public String getPrimaryClipPackage() {
        return this.mPrimaryClipPackage;
    }
}
