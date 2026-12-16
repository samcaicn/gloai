package android.content;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IIntentExt extends Parcelable {
    public static final String EXTEND_DISPLAY_ID = "displayId";
    public static final int FLAG_RECEIVER_OPLUSQUEUE = 524288;
    public static final int FLAG_RECEIVER_QUEUE_PRIOR = 1048576;
    public static final int OPLUS_FLAG_APP_START_CONFIRM_SKIP = 131072;
    public static final int OPLUS_FLAG_KEEP_CHOOSER_LABEL_FOR_MULTI_APP = 8192;
    public static final int OPLUS_FLAG_MULTI_APP_DIRECT_MULTI_APP = 4096;
    public static final int OPLUS_FLAG_MULTI_APP_SKIP_CHOOSER = 2048;
    public static final int OPLUS_FLAG_MUTIL_APP = 1024;
    public static final int OPLUS_FLAG_MUTIL_CHOOSER = 512;
    public static final int OPLUS_FLAG_POCKET_STUDIO_CANVAS = 16384;
    public static final int OPLUS_FlAG_APP_STARTUP_CALL_FROM_ALARM = 65536;
    public static final int OPLUS_FlAG_APP_STARTUP_NOTIFICATION_CANCEL = 262144;
    public static final String OPLUS_INTENT_CATEGORY_MINI_LAUNCHER = "oplus.intent.category.MINI_LAUNCHER";

    default int fillIn(IIntentExt other, int flags) {
        return 0;
    }

    @Override // android.os.Parcelable
    default void writeToParcel(Parcel out, int flags) {
    }

    default void readFromParcel(Parcel in) {
    }

    default void readIntentExt(Intent intent) {
    }

    default int getOplusUserId() {
        return -1;
    }

    default void setOplusUserId(int oplusUserId) {
    }

    default int getIsFromGameSpace() {
        return -1;
    }

    default void setIsFromGameSpace(int isFromGameSpace) {
    }

    default int getIsForFreeForm() {
        return -1;
    }

    default void setIsForFreeForm(int isForFreeForm) {
    }

    default int getLaunchStackId() {
        return -1;
    }

    default void setLaunchStackId(int stackId) {
    }

    default int getOplusFlags() {
        return -1;
    }

    default void setOplusFlags(int oplusFlags) {
    }

    default void addOplusFlags(int oplusFlags) {
    }

    default void removeOplusFlags(int oplusFlags) {
    }

    default void setPid(int pid) {
    }

    default int getPid() {
        return -1;
    }

    default void setUid(int uid) {
    }

    default int getUid() {
        return -1;
    }

    default void setCallingUid(int uid) {
    }

    default int getCallingUid() {
        return -1;
    }

    default int getStartFromOcar() {
        return -1;
    }

    default void setStartFromOcar(int startFromOcar) {
    }

    default void setPairLaunchWindowingMode(int windowingMode) {
    }

    default int getPairLaunchWindowingMode() {
        return -1;
    }

    default void setStartFromSafeController(boolean startFromSafeController) {
    }

    default boolean getStartFromSafeController() {
        return false;
    }

    default void setRealCallingUid(int realCallingUid) {
    }

    default int getRealCallingUid() {
        return -1;
    }
}
