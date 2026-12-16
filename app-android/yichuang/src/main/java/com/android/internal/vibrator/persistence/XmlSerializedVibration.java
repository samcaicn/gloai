package com.android.internal.vibrator.persistence;

import com.android.modules.utils.TypedXmlSerializer;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface XmlSerializedVibration<T> {
    T deserialize();

    void write(TypedXmlSerializer typedXmlSerializer) throws IOException;

    void writeContent(TypedXmlSerializer typedXmlSerializer) throws IOException;
}
