package android.content.res;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class AssetManagerSocExtImpl implements IAssetManagerSocExt {
    private AssetManager mAssetManager;

    public AssetManagerSocExtImpl(Object obj) {
        this.mAssetManager = null;
        if (obj != null) {
            this.mAssetManager = (AssetManager) obj;
        }
    }

    @Override // android.content.res.IAssetManagerSocExt
    public void loadSocFrameworkRes(ArrayList<ApkAssets> apkAssets) {
        if (apkAssets != null) {
            try {
                apkAssets.add(ApkAssets.loadFromPath("/system_ext/app/mediatek-res/mediatek-res.apk", 1));
            } catch (IOException e) {
                Log.d("AssetManagerSocExtImpl ", "loadSocFrameworkRes failed " + e.getMessage());
            }
        }
    }
}
