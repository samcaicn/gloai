package android.os;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IZygoteProcessExt {
    default void setBase(Object base) {
    }

    default void addArgsInStartViaZygote(String packageName, ArrayList<String> argsForZygote) {
    }

    default boolean isZygoteOcompEnable() {
        return false;
    }

    default boolean isInOcompWhiteList(String packageName) {
        return false;
    }

    default boolean isOcompSupportedABI(String abi) {
        return false;
    }

    default boolean shouldAttemptZygoteOcomp(String packageName, String abi) {
        return false;
    }

    default void clearOcompLaunchMap() {
    }

    default void updateOcompLaunchMap(List<String> zygoteOcompAppList) {
    }

    default void onAppCrashed(Context context, String packageName, long versionCode) {
    }

    default boolean shouldAllowUSAP() {
        return true;
    }

    default boolean shouldAttemptApp32Boost(int zygotePolicyFlags, int runtimeFlags) {
        return false;
    }
}
