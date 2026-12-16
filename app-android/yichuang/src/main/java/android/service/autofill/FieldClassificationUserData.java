package android.service.autofill;

import android.os.Bundle;
import android.util.ArrayMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface FieldClassificationUserData {
    String[] getCategoryIds();

    Bundle getDefaultFieldClassificationArgs();

    String getFieldClassificationAlgorithm();

    String getFieldClassificationAlgorithmForCategory(String str);

    ArrayMap<String, String> getFieldClassificationAlgorithms();

    ArrayMap<String, Bundle> getFieldClassificationArgs();

    String[] getValues();
}
