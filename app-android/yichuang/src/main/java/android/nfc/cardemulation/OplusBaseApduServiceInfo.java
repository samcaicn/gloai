package android.nfc.cardemulation;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.service.autofill.SavedDatasetsInfo;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class OplusBaseApduServiceInfo {
    private static final String TAG = "OplusBaseApduServiceInfo";
    protected int mServiceState = 2;
    byte[] mByteArrayBanner = {0};

    public void setUpData(int serviceState, byte[] banner) {
        this.mServiceState = serviceState;
        this.mByteArrayBanner = banner;
    }

    public boolean isServiceEnabled(String category) {
        return !SavedDatasetsInfo.TYPE_OTHER.equals(category) || this.mServiceState == 1 || this.mServiceState == 3;
    }

    public int setServiceState(String category, int state) {
        if (category != SavedDatasetsInfo.TYPE_OTHER) {
            return 1;
        }
        this.mServiceState = state;
        return this.mServiceState;
    }

    public Bitmap getBitmapBanner() {
        if (this.mByteArrayBanner == null) {
            return null;
        }
        Log.d(TAG, "getBitmapBanner++");
        Bitmap bitmap = BitmapFactory.decodeByteArray(this.mByteArrayBanner, 0, this.mByteArrayBanner.length);
        return bitmap;
    }

    public Drawable loadBanner(PackageManager pm, int bannerResourceId, String packageName) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        Resources res = pm.getResourcesForApplication(packageName);
        if (bannerResourceId == -1) {
            Drawable banner = new BitmapDrawable(getBitmapBanner());
            return banner;
        }
        Drawable banner2 = res.getDrawable(bannerResourceId);
        return banner2;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.mServiceState);
        dest.writeByteArray(this.mByteArrayBanner);
    }

    public void readFromParcel(Parcel in) {
        this.mServiceState = in.readInt();
        this.mByteArrayBanner = in.createByteArray();
    }
}
