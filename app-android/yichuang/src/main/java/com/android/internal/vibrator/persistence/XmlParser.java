package com.android.internal.vibrator.persistence;

import com.android.modules.utils.TypedXmlPullParser;
import java.io.IOException;

@FunctionalInterface
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface XmlParser<T> {
    XmlSerializedVibration<T> parseTag(TypedXmlPullParser typedXmlPullParser) throws XmlParserException, IOException;
}
