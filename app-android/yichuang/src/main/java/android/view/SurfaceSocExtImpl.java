package android.view;

import android.util.Slog;
import com.mediatek.view.SurfaceExt;
import com.mediatek.view.SurfaceFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class SurfaceSocExtImpl implements ISurfaceSocExt {
    private static final String TAG = "SurfaceSocExtImpl";
    private Surface mSurface;
    private SurfaceExt mSurfaceExt;

    public SurfaceSocExtImpl(Object obj) {
        this.mSurface = null;
        this.mSurfaceExt = null;
        this.mSurface = (Surface) obj;
        this.mSurfaceExt = SurfaceFactory.getInstance().getSurfaceExt();
    }

    @Override // android.view.ISurfaceSocExt
    public boolean hookLockCanvas() {
        if (this.mSurfaceExt != null && this.mSurfaceExt.isInWhiteList()) {
            Slog.d(TAG, "mediatek lockCanvas");
            return true;
        }
        return false;
    }
}
