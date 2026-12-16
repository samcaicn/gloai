package com.oplus.permission;

import android.common.IOplusCommonFeature;
import android.common.OplusFeatureList;
import android.content.ContentProviderOperation;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusPermissionCheckInjector extends IOplusCommonFeature {
    public static final IOplusPermissionCheckInjector DEFAULT = new IOplusPermissionCheckInjector() { // from class: com.oplus.permission.IOplusPermissionCheckInjector.1
    };

    default IOplusPermissionCheckInjector getDefault() {
        return DEFAULT;
    }

    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusPermissionCheckInjector;
    }

    default boolean checkPermission(String permission, int pid, int uid, String access) {
        return true;
    }

    default boolean checkPermission(Intent intent, int pid, int uid, String access) {
        return true;
    }

    default boolean checkUriPermission(Uri uri, int pid, int uid, String access) {
        return true;
    }

    default boolean checkApplyBatchPermission(ArrayList<ContentProviderOperation> operations, int pid, int uid, String access) {
        return true;
    }
}
