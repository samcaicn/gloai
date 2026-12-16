package android.os.strictmode;

import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public final class ContentUriWithoutPermissionViolation extends Violation {
    public ContentUriWithoutPermissionViolation(Uri uri, String location) {
        super(uri + " exposed beyond app through " + location + " without permission grant flags; did you forget FLAG_GRANT_READ_URI_PERMISSION?");
    }
}
