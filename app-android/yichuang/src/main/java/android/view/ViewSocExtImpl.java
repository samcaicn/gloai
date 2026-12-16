package android.view;

import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.message.MessageScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class ViewSocExtImpl implements IViewSocExt {
    private boolean mIsAudioMsgView = false;
    private MessageScenario mMessageScenario;
    private View mView;

    public ViewSocExtImpl(Object obj) {
        this.mView = null;
        this.mView = (View) obj;
    }

    @Override // android.view.IViewSocExt
    public void hookCheckAudioMsgView() {
        this.mMessageScenario = new MessageScenario();
        this.mIsAudioMsgView = this.mMessageScenario.isAudioMsgView(this.mView.getClass().getName());
    }

    @Override // android.view.IViewSocExt
    public void hookPerfHint(int visibility) {
        if (this.mIsAudioMsgView) {
            this.mMessageScenario.setScenarioInfo(4, 0, this.mView.getClass().getName(), visibility);
            BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mMessageScenario);
        }
    }
}
