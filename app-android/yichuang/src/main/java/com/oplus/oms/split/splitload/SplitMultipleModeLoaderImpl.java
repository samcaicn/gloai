package com.oplus.oms.split.splitload;

import android.content.Context;
import java.io.File;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class SplitMultipleModeLoaderImpl extends SplitLoader {
    /* JADX INFO: Access modifiers changed from: package-private */
    public SplitMultipleModeLoaderImpl(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.oplus.oms.split.splitload.SplitLoader
    public SplitDexClassLoader loadCode(ClassLoader parent, String moduleNames, List<String> dexPaths, File optimizedDirectory, File librarySearchPath, List<String> dependencies) throws SplitLoadException {
        try {
            return SplitDexClassLoader.create(parent, moduleNames, dexPaths, optimizedDirectory, librarySearchPath, dependencies);
        } catch (Throwable e) {
            throw new SplitLoadException(-27, e);
        }
    }
}
