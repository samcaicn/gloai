package android.view;

import android.graphics.BLASTBufferQueue;
import com.oplus.view.OplusRenderNodeAnimator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusSurfaceAnimator extends OplusInterpolatorAnimator {
    public OplusSurfaceAnimator(SurfaceControl surfaceControl, List<OplusRenderNodeAnimator.SurfaceProperty> properties) {
        super(nCreateSurfaceAnimator(surfaceControl.mNativeObject, properties));
        this.mUiThreadHandlesDelay = true;
    }

    public void setBLASTBufferQueue(BLASTBufferQueue queue) {
        nSetQueue(this.mNativePtr.get(), queue.mNativeObject);
    }

    @Override // android.view.OplusRenderNodeAnimator
    public void setTarget(View view) {
        super.setTarget(view);
        setBLASTBufferQueue(view.getViewRootImpl().getWrapper().getBLASTBufferQueue());
    }
}
