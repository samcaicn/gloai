package android.content;

import android.os.Parcel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class OplusBaseIntent {
    public static final int FLAG_RECEIVER_OPLUSQUEUE = 524288;
    public static final int FLAG_RECEIVER_QUEUE_PRIOR = 1048576;
    public static final int OPLUS_FLAG_ACTIVITY_CONTINUE_PRIVACY = 536870912;
    public static final int OPLUS_FLAG_ACTIVITY_CONTINUE_REQUIRED = 268435456;
    public static final int OPLUS_FLAG_ACTIVITY_KEEP_RESUM_WHEN_SLEEPING = 1073741824;
    public static final int OPLUS_FLAG_ACTIVITY_SECURE_POLICY = Integer.MIN_VALUE;
    public static final int OPLUS_FLAG_BELONG_TASKVIEW = 262144;
    public static final int OPLUS_FLAG_KEEP_CHOOSER_LABEL_FOR_MULTI_APP = 8192;
    public static final int OPLUS_FLAG_MULTI_APP_DIRECT_MULTI_APP = 4096;
    public static final int OPLUS_FLAG_MULTI_APP_SKIP_CHOOSER = 2048;
    public static final int OPLUS_FLAG_MUTIL_APP = 1024;
    public static final int OPLUS_FLAG_MUTIL_CHOOSER = 512;
    public static final int OPLUS_FLAG_RECEIVER_OPLUSQUEUE = 2;
    public static final int OPLUS_FLAG_RECEIVER_QUEUE_PRIOR = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OplusBaseIntent() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OplusBaseIntent(OplusBaseIntent o, int copyMode) {
    }

    public int fillIn(OplusBaseIntent other, int flags) {
        ((Intent) this).getIntentExt().fillIn(((Intent) other).getIntentExt(), flags);
        return 0;
    }

    public void writeToParcel(Parcel out, int flags) {
        IIntentExt intentExt = ((Intent) this).getIntentExt();
        intentExt.writeToParcel(out, flags);
    }

    public void readFromParcel(Parcel in) {
        ((Intent) this).getIntentExt().readFromParcel(in);
    }

    public int getOplusUserId() {
        return ((Intent) this).getIntentExt().getOplusUserId();
    }

    public void setOplusUserId(int oplusUserId) {
        ((Intent) this).getIntentExt().setOplusUserId(oplusUserId);
    }

    public int getIsFromGameSpace() {
        return ((Intent) this).getIntentExt().getIsFromGameSpace();
    }

    public void setIsFromGameSpace(int isFromGameSpace) {
        ((Intent) this).getIntentExt().setIsFromGameSpace(isFromGameSpace);
    }

    public int getIsForFreeForm() {
        return ((Intent) this).getIntentExt().getIsForFreeForm();
    }

    public void setIsForFreeForm(int isForFreeForm) {
        ((Intent) this).getIntentExt().setIsForFreeForm(isForFreeForm);
    }

    public int getOplusFlags() {
        return ((Intent) this).getIntentExt().getOplusFlags();
    }

    public void setOplusFlags(int oplusFlags) {
        ((Intent) this).getIntentExt().setOplusFlags(oplusFlags);
    }

    public void addOplusFlags(int oplusFlags) {
        ((Intent) this).getIntentExt().addOplusFlags(oplusFlags);
    }

    public void removeOplusFlags(int oplusFlags) {
        ((Intent) this).getIntentExt().removeOplusFlags(oplusFlags);
    }

    public void setPid(int pid) {
        ((Intent) this).getIntentExt().setPid(pid);
    }

    public int getPid() {
        return ((Intent) this).getIntentExt().getPid();
    }

    public void setUid(int uid) {
        ((Intent) this).getIntentExt().setUid(uid);
    }

    public int getUid() {
        return ((Intent) this).getIntentExt().getUid();
    }

    public void setCallingUid(int uid) {
        ((Intent) this).getIntentExt().setCallingUid(uid);
    }

    public int getCallingUid() {
        return ((Intent) this).getIntentExt().getCallingUid();
    }

    public int getStartFromOcar() {
        return ((Intent) this).getIntentExt().getStartFromOcar();
    }

    public void setStartFromOcar(int startFromOcar) {
        ((Intent) this).getIntentExt().setStartFromOcar(startFromOcar);
    }

    public void setPairLaunchWindowingMode(int windowingMode) {
        ((Intent) this).getIntentExt().setPairLaunchWindowingMode(windowingMode);
    }

    public int getPairLaunchWindowingMode() {
        return ((Intent) this).getIntentExt().getPairLaunchWindowingMode();
    }

    public String toString() {
        return ((Intent) this).getIntentExt().toString();
    }
}
