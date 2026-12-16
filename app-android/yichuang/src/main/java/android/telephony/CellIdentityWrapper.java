package android.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class CellIdentityWrapper {
    public static int getType(CellIdentity cellIdentity) {
        return cellIdentity.getType();
    }

    public static String getPlmn(CellIdentity cellIdentity) {
        return cellIdentity.getPlmn();
    }

    public static String getMccString(CellIdentity cellIdentity) {
        return cellIdentity.getMccString();
    }

    public static String getMncString(CellIdentity cellIdentity) {
        return cellIdentity.getMncString();
    }

    public static int getChannelNumber(CellIdentity cellIdentity) {
        return cellIdentity.getChannelNumber();
    }

    public static String getGlobalCellId(CellIdentity cellIdentity) {
        return cellIdentity.getGlobalCellId();
    }

    public static CellLocation asCellLocation(CellIdentity cellIdentity) {
        return cellIdentity.asCellLocation();
    }
}
