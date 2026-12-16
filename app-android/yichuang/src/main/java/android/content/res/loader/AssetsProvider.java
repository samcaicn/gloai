package android.content.res.loader;

import android.content.res.AssetFileDescriptor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface AssetsProvider {
    default AssetFileDescriptor loadAssetFd(String path, int accessMode) {
        return null;
    }
}
