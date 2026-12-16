package android.view.autolayout;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AutoLayoutSpecialPolicy implements IAutoLayoutPolicy {
    private IAutoLayoutDrawPolicy mDrawPolicy;

    @Override // android.view.autolayout.IAutoLayoutPolicy
    public IAutoLayoutDrawPolicy getDrawPolicy() {
        if (this.mDrawPolicy == null) {
            this.mDrawPolicy = new AutoLayoutSpecialDrawPolicy();
        }
        return this.mDrawPolicy;
    }
}
