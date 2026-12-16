package android.webkit;

import android.R;
import android.content.Context;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
class LegacyErrorStrings {
    private static final String LOGTAG = "Http";

    private LegacyErrorStrings() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getString(int errorCode, Context context) {
        return context.getText(getResource(errorCode)).toString();
    }

    private static int getResource(int errorCode) {
        switch (errorCode) {
            case WebViewClient.ERROR_TOO_MANY_REQUESTS /* -15 */:
                return R.string.mediasize_iso_c6;
            case -14:
                return R.string.mediasize_iso_c0;
            case WebViewClient.ERROR_FILE /* -13 */:
                return R.string.mediasize_iso_b9;
            case WebViewClient.ERROR_BAD_URL /* -12 */:
                return R.string.httpErrorBadUrl;
            case -11:
                return R.string.mediasize_iso_b8;
            case -10:
                return R.string.httpErrorUnsupportedScheme;
            case -9:
                return R.string.mediasize_iso_c4;
            case -8:
                return R.string.mediasize_iso_c5;
            case -7:
                return R.string.mediasize_iso_c1;
            case -6:
                return R.string.mediasize_iso_b7;
            case -5:
                return R.string.mediasize_iso_c3;
            case -4:
                return R.string.mediasize_iso_b6;
            case -3:
                return R.string.mediasize_iso_c7;
            case -2:
                return R.string.mediasize_iso_c10;
            case -1:
                return R.string.mediasize_iso_b5;
            case 0:
                return R.string.mediasize_iso_c2;
            default:
                Log.w(LOGTAG, "Using generic message for unknown error code: " + errorCode);
                return R.string.mediasize_iso_b5;
        }
    }
}
