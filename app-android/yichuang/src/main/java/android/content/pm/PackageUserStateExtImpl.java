package android.content.pm;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class PackageUserStateExtImpl implements IPackageUserStateExt {
    private boolean mOplusHideState;
    private int oplusFreezeFlag;
    private int oplusFreezeState;
    public boolean pendingDataMig;

    public PackageUserStateExtImpl(Object base) {
    }

    public void setPendingDataMig(boolean pendingDataMig) {
        this.pendingDataMig = pendingDataMig;
    }

    public boolean isPendingDataMig() {
        return this.pendingDataMig;
    }

    public int getFreezeState() {
        return this.oplusFreezeState;
    }

    public int getFreezeFlag() {
        return this.oplusFreezeFlag;
    }

    public void setFreezeState(int oplusFreezeState) {
        this.oplusFreezeState = oplusFreezeState;
    }

    public void setFreezeFlag(int oplusFreezeFlag) {
        this.oplusFreezeFlag = oplusFreezeFlag;
    }

    public void setExtraData(IPackageUserStateExt mExt) {
        this.oplusFreezeState = mExt.getFreezeState();
        this.oplusFreezeFlag = mExt.getFreezeFlag();
        this.mOplusHideState = mExt.getOplusHideState();
    }

    public boolean ignorePackageDisabledInIsEnabled(int enabled, long flags) {
        if (enabled != 2 || this.oplusFreezeState != 2 || (1073741824 & flags) == 0) {
            return false;
        }
        return true;
    }

    public void setOplusHideState(boolean state) {
        this.mOplusHideState = state;
    }

    public boolean getOplusHideState() {
        return this.mOplusHideState;
    }
}
