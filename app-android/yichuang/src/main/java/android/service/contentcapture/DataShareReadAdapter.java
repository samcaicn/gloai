package android.service.contentcapture;

import android.annotation.SystemApi;
import android.os.ParcelFileDescriptor;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface DataShareReadAdapter {
    void onError(int i);

    void onStart(ParcelFileDescriptor parcelFileDescriptor);
}
