package com.motion.core.olive.editor.writer;

import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface OLiveWriter {
    boolean writeMpfInfo(MpfInfo mpfInfo);

    boolean writeXmpInfo(PrimaryXmpInfo primaryXmpInfo);
}
