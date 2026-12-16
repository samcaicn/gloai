package android.permission;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface PermissionManagerInternal {
    byte[] backupRuntimePermissions(int i);

    void restoreDelayedRuntimePermissions(String str, int i);

    void restoreRuntimePermissions(byte[] bArr, int i);
}
