package WV;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Callable;
import org.chromium.base.PathUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vH, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class CallableC2043vH implements Callable {
    @Override // java.util.concurrent.Callable
    public final Object call() {
        File file;
        File file2;
        File cacheDir;
        String[] strArr = new String[3];
        Context context = AbstractC0721ah.a;
        if (PathUtils.e == null) {
            file = context.getDir(PathUtils.c, 0);
            file2 = context.getDir("textures", 0);
        } else {
            file = new File(PathUtils.e, PathUtils.c);
            file.mkdirs();
            File file3 = new File(PathUtils.e, "textures");
            file3.mkdirs();
            file2 = file3;
        }
        if (PathUtils.f != null) {
            cacheDir = new File(PathUtils.f);
        } else {
            cacheDir = context.getCacheDir();
        }
        if (cacheDir != null) {
            if (PathUtils.d != null) {
                cacheDir = new File(cacheDir, PathUtils.d);
            }
            if (PathUtils.f != null || PathUtils.d != null) {
                cacheDir.mkdirs();
                PathUtils.a(1472, cacheDir.getPath());
            }
            strArr[2] = cacheDir.getPath();
        }
        String path = file.getPath();
        strArr[0] = path;
        PathUtils.a(448, path);
        strArr[1] = file2.getPath();
        return strArr;
    }
}
