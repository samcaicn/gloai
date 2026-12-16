package android.view;

import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.os.Process;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;
import com.mediatek.boostfwk.scenario.scroll.ScrollScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ViewRootImplSocExtImpl implements IViewRootImplSocExt {
    private FrameScenario mFrameScenario = new FrameScenario();
    private ScrollScenario mScrollScenario = new ScrollScenario();
    private ViewRootImpl mViewRootImpl;

    public ViewRootImplSocExtImpl(Object obj) {
        this.mViewRootImpl = null;
        this.mViewRootImpl = (ViewRootImpl) obj;
    }

    @Override // android.view.IViewRootImplSocExt
    public void setBLASTBufferQueue(BLASTBufferQueue bLASTBufferQueue) {
    }

    @Override // android.view.IViewRootImplSocExt
    public void setHaveMoveEvent(MotionEvent event) {
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookScrollPerfHint(Context context) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(new ScrollScenario(1, 1, 0, context));
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookMotionEventPerfHint(MotionEvent event, Context context) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScrollScenario.setBoostStatus(1).setMotionEvent(event));
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookFinishDrawingPerfHint() {
        if (this.mFrameScenario.canInitRenderThreadId()) {
            if (this.mViewRootImpl.isHardwareEnabled()) {
                this.mFrameScenario.setThreadedRenderer(this.mViewRootImpl.mAttachInfo.mThreadedRenderer);
            }
            Context ctx = this.mViewRootImpl.getView() == null ? null : this.mViewRootImpl.getView().getContext();
            BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(3).setPackageName(ctx == null ? "" : ctx.getPackageName()));
        }
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookOnFrameDrawPerfHint() {
        this.mFrameScenario.setAction(3).setRenderThreadId(Process.myTid());
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookInputBegin(MotionEvent event, Context context) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mScrollScenario.setAction(0).setBoostStatus(0).setMotionEvent(event).setContext(context));
    }

    @Override // android.view.IViewRootImplSocExt
    public void hookRealDrawPerfHint() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(6).setBoostStatus(0));
    }
}
