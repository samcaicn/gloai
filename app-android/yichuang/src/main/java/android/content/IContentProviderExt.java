package android.content;

import android.net.Uri;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IContentProviderExt {
    default boolean skipMultiappHandleUri(int userId, Uri uri) {
        return false;
    }

    default void init(ContentProvider cp) {
    }

    default String adjustCallingPkg(ContentProvider cp, AttributionSource callingAttributionSource) {
        return null;
    }
}
