package android.operator;

import android.os.Bundle;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IOplusOperator {
    String getActiveSimOperator();

    String getActiveSimRegion();

    Map getConfigMap(String str);

    void grantCustomizedRuntimePermissions();

    boolean isInSimTriggeredSystemBlackList(String str);

    void notifyRegionSwitch(Bundle bundle);

    void notifySimSwitch(Bundle bundle);

    void notifySmartCustomizationStart();

    void testAidl();
}
