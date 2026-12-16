package com.android.internal.util;

import com.android.modules.utils.BinaryXmlSerializer;
import com.android.modules.utils.FastDataOutput;
import java.io.OutputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public class ArtBinaryXmlSerializer extends BinaryXmlSerializer {
    @Override // com.android.modules.utils.BinaryXmlSerializer
    protected FastDataOutput obtainFastDataOutput(OutputStream os) {
        return ArtFastDataOutput.obtain(os);
    }
}
