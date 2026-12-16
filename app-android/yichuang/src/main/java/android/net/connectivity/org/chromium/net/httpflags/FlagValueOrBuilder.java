package android.net.connectivity.org.chromium.net.httpflags;

import android.net.connectivity.com.google.protobuf.MessageLiteOrBuilder;
import android.net.connectivity.org.chromium.net.httpflags.FlagValue;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface FlagValueOrBuilder extends MessageLiteOrBuilder {
    FlagValue.ConstrainedValue getConstrainedValues(int i);

    int getConstrainedValuesCount();

    List<FlagValue.ConstrainedValue> getConstrainedValuesList();
}
