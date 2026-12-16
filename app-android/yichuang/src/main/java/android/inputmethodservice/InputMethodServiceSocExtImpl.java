package android.inputmethodservice;

import android.view.Window;
import com.mediatek.boostfwk.BoostFwkFactory;
import com.mediatek.boostfwk.scenario.frame.FrameScenario;
import com.mediatek.boostfwk.scenario.ime.IMEScenario;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public class InputMethodServiceSocExtImpl implements IInputMethodServiceSocExt {
    private InputMethodService mIms;
    private IMEScenario mImeScenario = null;
    private int mIMSHash = -10000;
    private FrameScenario mFrameScenario = new FrameScenario();

    public InputMethodServiceSocExtImpl(Object obj) {
        this.mIms = (InputMethodService) obj;
    }

    @Override // android.inputmethodservice.IInputMethodServiceSocExt
    public void perfHintInit(Window window) {
        if (this.mImeScenario == null) {
            this.mImeScenario = new IMEScenario();
        }
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mImeScenario.setAction(3).setWindow(window));
    }

    @Override // android.inputmethodservice.IInputMethodServiceSocExt
    public void perfHintShow() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mImeScenario.setAction(1));
    }

    @Override // android.inputmethodservice.IInputMethodServiceSocExt
    public void perfHintHide() {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mImeScenario.setAction(2));
    }

    @Override // android.inputmethodservice.IInputMethodServiceSocExt
    public void hookFrameTrackingPerfHint(boolean z, String str) {
        BoostFwkFactory.getInstance().makeBoostFwkManager().perfHint(this.mFrameScenario.setAction(8).setBoostStatus(!z ? 1 : 0).setCheckPiont(0.5f).setPackageName(str).setObjectHash(this.mIMSHash));
    }
}
