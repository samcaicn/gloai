package com.motion.core.olive.decoder.reader;

import android.util.Log;
import android.util.Pair;
import com.motion.core.olive.decoder.jpeg.JpegSection;
import com.motion.core.olive.decoder.jpeg.JpegSectionParser;
import com.motion.core.olive.decoder.jpeg.JpegXmpParser;
import com.motion.core.olive.decoder.mpf.JpegMpfParser;
import com.motion.core.olive.decoder.mpf.MpfInfo;
import com.motion.core.olive.decoder.source.DecodeSource;
import com.motion.core.olive.decoder.xmp.PrimaryXmpInfo;
import com.motion.core.xmp.XMPMeta;
import java.io.InputStream;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class JpegOLiveReader implements OLiveReader {
    private static final String TAG = "JpegOLiveReader";
    private List<JpegSection> jpegSections;
    private Pair<XMPMeta, PrimaryXmpInfo> primaryPaiXmpInfo = null;
    private DecodeSource readerSource;

    public JpegOLiveReader(DecodeSource readerSource) {
        this.readerSource = null;
        this.jpegSections = null;
        this.readerSource = readerSource;
        try {
            InputStream inputStream = readerSource.getInputStream();
            if (inputStream != null) {
                try {
                    this.jpegSections = JpegSectionParser.parseStream(inputStream);
                } finally {
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (Exception e) {
            Log.e(TAG, "[JpegOLiveReader] fail: " + e.getMessage());
        }
    }

    @Override // com.motion.core.olive.decoder.reader.OLiveReader
    public boolean isLivePhoto() {
        PrimaryXmpInfo primaryXmpInfo = getPrimaryXmpInfo();
        if (primaryXmpInfo != null) {
            return primaryXmpInfo.isLivePhoto();
        }
        return false;
    }

    private Pair<XMPMeta, PrimaryXmpInfo> getPrimaryXmpPairInfo() {
        if (this.primaryPaiXmpInfo != null) {
            return this.primaryPaiXmpInfo;
        }
        if (this.jpegSections != null) {
            for (JpegSection jpegSection : this.jpegSections) {
                Pair<XMPMeta, PrimaryXmpInfo> xmpInfo = JpegXmpParser.parseFromBuffer(jpegSection);
                if (xmpInfo != null) {
                    this.primaryPaiXmpInfo = xmpInfo;
                    return this.primaryPaiXmpInfo;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.motion.core.olive.decoder.reader.OLiveReader
    public PrimaryXmpInfo getPrimaryXmpInfo() {
        Pair<XMPMeta, PrimaryXmpInfo> pairInfo = getPrimaryXmpPairInfo();
        if (pairInfo != null) {
            return (PrimaryXmpInfo) pairInfo.second;
        }
        return null;
    }

    @Override // com.motion.core.olive.decoder.reader.OLiveReader
    public MpfInfo getMpfInfo() {
        if (this.jpegSections != null) {
            for (JpegSection jpegSection : this.jpegSections) {
                MpfInfo mpfInfo = JpegMpfParser.parseFromBuffer(jpegSection.data);
                if (mpfInfo != null) {
                    return mpfInfo;
                }
            }
            return null;
        }
        return null;
    }

    public List<JpegSection> getSections() {
        return this.jpegSections;
    }

    public int getMpEndianOffset() {
        int mpEndianOffset = 0;
        if (this.jpegSections != null) {
            for (JpegSection jpegSection : this.jpegSections) {
                if (jpegSection != null && jpegSection.marker == 226 && JpegMpfParser.isMpfSection(jpegSection.data)) {
                    mpEndianOffset = jpegSection.offset + 2 + 2 + 4;
                }
            }
        }
        return mpEndianOffset;
    }
}
