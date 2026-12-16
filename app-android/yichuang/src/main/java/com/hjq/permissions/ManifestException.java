package com.hjq.permissions;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class ManifestException extends RuntimeException {
    public ManifestException() {
        super("No permissions are registered in the manifest file");
    }

    public ManifestException(String str) {
        super(str + ": Permissions are not registered in the manifest file");
    }
}
