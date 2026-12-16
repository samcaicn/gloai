package com.motion.core.utils;

import android.util.Pair;
import com.motion.core.olive.decoder.jpeg.JpegSection;
import com.motion.core.olive.decoder.jpeg.JpegXmpParser;
import com.motion.core.olive.decoder.mpf.JpegMpfParser;
import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.xmp.XMPMeta;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegSectionUtils {
    public static Pair<XMPMeta, PrimaryXmpInfo> getPrimaryXmpInfo(List<JpegSection> jpegSections) {
        if (jpegSections != null) {
            for (JpegSection jpegSection : jpegSections) {
                Pair<XMPMeta, PrimaryXmpInfo> pair = JpegXmpParser.parseFromBuffer(jpegSection);
                if (pair != null) {
                    return pair;
                }
            }
            return null;
        }
        return null;
    }

    public static Pair<JpegSection, MpfInfo> getMpfInfoPair(List<JpegSection> jpegSections) {
        if (jpegSections != null) {
            for (JpegSection jpegSection : jpegSections) {
                MpfInfo mpfInfo = JpegMpfParser.parseFromBuffer(jpegSection.data);
                if (mpfInfo != null) {
                    return new Pair<>(jpegSection, mpfInfo);
                }
            }
            return null;
        }
        return null;
    }

    public static MpfInfo getMpfInfo(List<JpegSection> jpegSections) {
        MpfInfo mpfInfo = null;
        if (jpegSections != null) {
            for (JpegSection jpegSection : jpegSections) {
                mpfInfo = JpegMpfParser.parseFromBuffer(jpegSection.getData());
                if (mpfInfo != null) {
                    break;
                }
            }
        }
        return mpfInfo;
    }
}
