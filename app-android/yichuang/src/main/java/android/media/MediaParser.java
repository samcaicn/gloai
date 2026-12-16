package android.media;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.media.DrmInitData;
import android.media.MediaCodec;
import android.media.internal.exo.C;
import android.media.internal.exo.Format;
import android.media.internal.exo.ParserException;
import android.media.internal.exo.drm.DrmInitData;
import android.media.internal.exo.extractor.ChunkIndex;
import android.media.internal.exo.extractor.DefaultExtractorInput;
import android.media.internal.exo.extractor.Extractor;
import android.media.internal.exo.extractor.ExtractorInput;
import android.media.internal.exo.extractor.ExtractorOutput;
import android.media.internal.exo.extractor.PositionHolder;
import android.media.internal.exo.extractor.SeekMap;
import android.media.internal.exo.extractor.TrackOutput;
import android.media.internal.exo.extractor.amr.AmrExtractor;
import android.media.internal.exo.extractor.flac.FlacExtractor;
import android.media.internal.exo.extractor.flv.FlvExtractor;
import android.media.internal.exo.extractor.mkv.MatroskaExtractor;
import android.media.internal.exo.extractor.mp3.Mp3Extractor;
import android.media.internal.exo.extractor.mp4.FragmentedMp4Extractor;
import android.media.internal.exo.extractor.mp4.Mp4Extractor;
import android.media.internal.exo.extractor.ogg.OggExtractor;
import android.media.internal.exo.extractor.ts.Ac3Extractor;
import android.media.internal.exo.extractor.ts.Ac4Extractor;
import android.media.internal.exo.extractor.ts.AdtsExtractor;
import android.media.internal.exo.extractor.ts.DefaultTsPayloadReaderFactory;
import android.media.internal.exo.extractor.ts.PsExtractor;
import android.media.internal.exo.extractor.ts.TsExtractor;
import android.media.internal.exo.extractor.wav.WavExtractor;
import android.media.internal.exo.upstream.DataReader;
import android.media.internal.exo.util.ParsableByteArray;
import android.media.internal.exo.util.TimestampAdjuster;
import android.media.internal.exo.video.ColorInfo;
import android.media.internal.guava_common.base.Ascii;
import android.media.internal.utils.build.SdkLevel;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.RequiresApi;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BinaryOperator;
import java.util.function.Function;

@RequiresApi(30)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class MediaParser {
    private static final int BYTES_PER_SUBSAMPLE_ENCRYPTION_ENTRY = 6;
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    private static final Map<String, Class> EXPECTED_TYPE_BY_PARAMETER_NAME;
    private static final Map<String, ExtractorFactory> EXTRACTOR_FACTORIES_BY_NAME;
    private static final String JNI_LIBRARY_NAME = "mediaparser-jni";
    private static final float MEDIAMETRICS_DITHER = 0.02f;
    private static final String MEDIAMETRICS_ELEMENT_SEPARATOR = "|";
    private static final int MEDIAMETRICS_MAX_STRING_SIZE = 200;
    private static final int MEDIAMETRICS_PARAMETER_LIST_MAX_LENGTH;
    public static final String PARAMETER_ADTS_ENABLE_CBR_SEEKING = "android.media.mediaparser.adts.enableCbrSeeking";
    public static final String PARAMETER_AMR_ENABLE_CBR_SEEKING = "android.media.mediaparser.amr.enableCbrSeeking";
    public static final String PARAMETER_EAGERLY_EXPOSE_TRACKTYPE = "android.media.mediaparser.eagerlyExposeTrackType";
    public static final String PARAMETER_EXPOSE_CAPTION_FORMATS = "android.media.mediaParser.exposeCaptionFormats";
    public static final String PARAMETER_EXPOSE_CHUNK_INDEX_AS_MEDIA_FORMAT = "android.media.mediaParser.exposeChunkIndexAsMediaFormat";
    public static final String PARAMETER_EXPOSE_DUMMY_SEEKMAP = "android.media.mediaparser.exposeDummySeekMap";
    public static final String PARAMETER_EXPOSE_EMSG_TRACK = "android.media.mediaParser.exposeEmsgTrack";
    public static final String PARAMETER_FLAC_DISABLE_ID3 = "android.media.mediaparser.flac.disableId3";
    public static final String PARAMETER_IGNORE_TIMESTAMP_OFFSET = "android.media.mediaparser.ignoreTimestampOffset";
    public static final String PARAMETER_INCLUDE_SUPPLEMENTAL_DATA = "android.media.mediaparser.includeSupplementalData";
    public static final String PARAMETER_IN_BAND_CRYPTO_INFO = "android.media.mediaparser.inBandCryptoInfo";
    public static final String PARAMETER_MATROSKA_DISABLE_CUES_SEEKING = "android.media.mediaparser.matroska.disableCuesSeeking";
    public static final String PARAMETER_MP3_DISABLE_ID3 = "android.media.mediaparser.mp3.disableId3";
    public static final String PARAMETER_MP3_ENABLE_CBR_SEEKING = "android.media.mediaparser.mp3.enableCbrSeeking";
    public static final String PARAMETER_MP3_ENABLE_INDEX_SEEKING = "android.media.mediaparser.mp3.enableIndexSeeking";
    public static final String PARAMETER_MP4_IGNORE_EDIT_LISTS = "android.media.mediaparser.mp4.ignoreEditLists";
    public static final String PARAMETER_MP4_IGNORE_TFDT_BOX = "android.media.mediaparser.mp4.ignoreTfdtBox";
    public static final String PARAMETER_MP4_TREAT_VIDEO_FRAMES_AS_KEYFRAMES = "android.media.mediaparser.mp4.treatVideoFramesAsKeyframes";
    public static final String PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS = "android.media.mediaParser.overrideInBandCaptionDeclarations";
    public static final String PARAMETER_TS_ALLOW_NON_IDR_AVC_KEYFRAMES = "android.media.mediaparser.ts.allowNonIdrAvcKeyframes";
    public static final String PARAMETER_TS_DETECT_ACCESS_UNITS = "android.media.mediaparser.ts.ignoreDetectAccessUnits";
    public static final String PARAMETER_TS_ENABLE_HDMV_DTS_AUDIO_STREAMS = "android.media.mediaparser.ts.enableHdmvDtsAudioStreams";
    public static final String PARAMETER_TS_IGNORE_AAC_STREAM = "android.media.mediaparser.ts.ignoreAacStream";
    public static final String PARAMETER_TS_IGNORE_AVC_STREAM = "android.media.mediaparser.ts.ignoreAvcStream";
    public static final String PARAMETER_TS_IGNORE_SPLICE_INFO_STREAM = "android.media.mediaparser.ts.ignoreSpliceInfoStream";
    public static final String PARAMETER_TS_MODE = "android.media.mediaparser.ts.mode";
    public static final String PARSER_NAME_AC3 = "android.media.mediaparser.Ac3Parser";
    public static final String PARSER_NAME_AC4 = "android.media.mediaparser.Ac4Parser";
    public static final String PARSER_NAME_ADTS = "android.media.mediaparser.AdtsParser";
    public static final String PARSER_NAME_AMR = "android.media.mediaparser.AmrParser";
    public static final String PARSER_NAME_FLAC = "android.media.mediaparser.FlacParser";
    public static final String PARSER_NAME_FLV = "android.media.mediaparser.FlvParser";
    public static final String PARSER_NAME_FMP4 = "android.media.mediaparser.FragmentedMp4Parser";
    public static final String PARSER_NAME_MATROSKA = "android.media.mediaparser.MatroskaParser";
    public static final String PARSER_NAME_MP3 = "android.media.mediaparser.Mp3Parser";
    public static final String PARSER_NAME_MP4 = "android.media.mediaparser.Mp4Parser";
    public static final String PARSER_NAME_OGG = "android.media.mediaparser.OggParser";
    public static final String PARSER_NAME_PS = "android.media.mediaparser.PsParser";
    public static final String PARSER_NAME_TS = "android.media.mediaparser.TsParser";
    public static final String PARSER_NAME_UNKNOWN = "android.media.mediaparser.UNKNOWN";
    public static final String PARSER_NAME_WAV = "android.media.mediaparser.WavParser";
    public static final int SAMPLE_FLAG_DECODE_ONLY = Integer.MIN_VALUE;
    public static final int SAMPLE_FLAG_ENCRYPTED = 1073741824;
    public static final int SAMPLE_FLAG_HAS_SUPPLEMENTAL_DATA = 268435456;
    public static final int SAMPLE_FLAG_KEY_FRAME = 1;
    public static final int SAMPLE_FLAG_LAST_SAMPLE = 536870912;
    private static final int STATE_READING_INIT_VECTOR = 1;
    private static final int STATE_READING_SIGNAL_BYTE = 0;
    private static final int STATE_READING_SUBSAMPLE_ENCRYPTION_DATA = 3;
    private static final int STATE_READING_SUBSAMPLE_ENCRYPTION_SIZE = 2;
    private static final String TAG = "MediaParser";
    private static final String TS_MODE_HLS = "hls";
    private static final String TS_MODE_MULTI_PMT = "multi_pmt";
    private static final String TS_MODE_SINGLE_PMT = "single_pmt";
    private final boolean mCreatedByName;
    private long mDurationMillis;
    private boolean mEagerlyExposeTrackType;
    private final InputReadingDataReader mExoDataReader;
    private boolean mExposeChunkIndexAsMediaFormat;
    private boolean mExposeDummySeekMap;
    private Extractor mExtractor;
    private ExtractorInput mExtractorInput;
    private boolean mIgnoreTimestampOffset;
    private boolean mInBandCryptoInfo;
    private boolean mIncludeSupplementalData;
    private String mLastObservedExceptionName;

    @Nullable
    private LogSessionId mLogSessionId;
    private boolean mLoggedSchemeInitDataCreationException;
    private final ArrayList<Format> mMuxedCaptionFormats;
    private final OutputConsumer mOutputConsumer;
    private String mParserName;
    private final String[] mParserNamesPool;
    private final Map<String, Object> mParserParameters;
    private boolean mPendingExtractorInit;
    private long mPendingSeekPosition;
    private long mPendingSeekTimeMicros;
    private final PositionHolder mPositionHolder;
    private boolean mReleased;
    private long mResourceByteCount;

    @Nullable
    private final Constructor<DrmInitData.SchemeInitData> mSchemeInitDataConstructor;
    private final DataReaderAdapter mScratchDataReaderAdapter;
    private final ParsableByteArrayAdapter mScratchParsableByteArrayAdapter;
    private final SparseArray<Format> mTrackFormats;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private @interface EncryptionDataReadState {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public interface ExtractorFactory {
        Extractor createInstance();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public interface InputReader {
        long getLength();

        long getPosition();

        int read(@NonNull byte[] bArr, int i, int i2) throws IOException;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public interface OutputConsumer {
        void onSampleCompleted(int i, long j, int i2, int i3, int i4, @Nullable MediaCodec.CryptoInfo cryptoInfo);

        void onSampleDataFound(int i, @NonNull InputReader inputReader) throws IOException;

        void onSeekMapFound(@NonNull SeekMap seekMap);

        void onTrackCountFound(int i);

        void onTrackDataFound(int i, @NonNull TrackData trackData);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public @interface ParameterName {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public @interface ParserName {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public @interface SampleFlags {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public interface SeekableInputReader extends InputReader {
        void seekToPosition(long j);
    }

    private native void nativeSubmitMetrics(String str, String str2, boolean z, String str3, String str4, long j, long j2, String str5, String str6, String str7, int i, int i2);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class SeekMap {
        public static final SeekMap DUMMY = new SeekMap(new DummyExoPlayerSeekMap());
        public static final int UNKNOWN_DURATION = Integer.MIN_VALUE;
        private final android.media.internal.exo.extractor.SeekMap mExoPlayerSeekMap;

        private SeekMap(android.media.internal.exo.extractor.SeekMap seekMap) {
            this.mExoPlayerSeekMap = seekMap;
        }

        public boolean isSeekable() {
            return this.mExoPlayerSeekMap.isSeekable();
        }

        public long getDurationMicros() {
            long durationUs = this.mExoPlayerSeekMap.getDurationUs();
            if (durationUs != -9223372036854775807L) {
                return durationUs;
            }
            return -2147483648L;
        }

        @NonNull
        public Pair<SeekPoint, SeekPoint> getSeekPoints(long j) {
            SeekMap.SeekPoints seekPoints = this.mExoPlayerSeekMap.getSeekPoints(j);
            return new Pair<>(MediaParser.toSeekPoint(seekPoints.first), MediaParser.toSeekPoint(seekPoints.second));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class TrackData {

        @Nullable
        public final DrmInitData drmInitData;

        @NonNull
        public final MediaFormat mediaFormat;

        private TrackData(MediaFormat mediaFormat, DrmInitData drmInitData) {
            this.mediaFormat = mediaFormat;
            this.drmInitData = drmInitData;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class SeekPoint {

        @NonNull
        public static final SeekPoint START = new SeekPoint(0, 0);
        public final long position;
        public final long timeMicros;

        private SeekPoint(long j, long j2) {
            this.timeMicros = j;
            this.position = j2;
        }

        @NonNull
        public String toString() {
            return "[timeMicros=" + this.timeMicros + ", position=" + this.position + "]";
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SeekPoint.class != obj.getClass()) {
                return false;
            }
            SeekPoint seekPoint = (SeekPoint) obj;
            return this.timeMicros == seekPoint.timeMicros && this.position == seekPoint.position;
        }

        public int hashCode() {
            return (((int) this.timeMicros) * 31) + ((int) this.position);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class UnrecognizedInputFormatException extends IOException {
        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public static UnrecognizedInputFormatException createForExtractors(@NonNull String... strArr) {
            StringBuilder sb = new StringBuilder();
            sb.append("None of the available parsers ( ");
            sb.append(strArr[0]);
            for (int i = 1; i < strArr.length; i++) {
                sb.append(", ");
                sb.append(strArr[i]);
            }
            sb.append(") could read the stream.");
            return new UnrecognizedInputFormatException(sb.toString());
        }

        private UnrecognizedInputFormatException(String str) {
            super(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class ParsingException extends IOException {
        private ParsingException(ParserException parserException) {
            super(parserException);
        }
    }

    static {
        System.loadLibrary(JNI_LIBRARY_NAME);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PARSER_NAME_MATROSKA, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda0
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new MatroskaExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_FMP4, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda7
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new FragmentedMp4Extractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_MP4, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda8
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new Mp4Extractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_MP3, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda9
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new Mp3Extractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_ADTS, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda10
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new AdtsExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_AC3, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda11
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new Ac3Extractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_TS, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda12
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new TsExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_FLV, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda13
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new FlvExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_OGG, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda14
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new OggExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_PS, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda15
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new PsExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_WAV, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda1
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new WavExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_AMR, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda2
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new AmrExtractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_AC4, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda3
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new Ac4Extractor();
            }
        });
        linkedHashMap.put(PARSER_NAME_FLAC, new ExtractorFactory() { // from class: android.media.MediaParser$$ExternalSyntheticLambda4
            @Override // android.media.MediaParser.ExtractorFactory
            public final Extractor createInstance() {
                return new FlacExtractor();
            }
        });
        EXTRACTOR_FACTORIES_BY_NAME = Collections.unmodifiableMap(linkedHashMap);
        HashMap hashMap = new HashMap();
        hashMap.put(PARAMETER_ADTS_ENABLE_CBR_SEEKING, Boolean.class);
        hashMap.put(PARAMETER_AMR_ENABLE_CBR_SEEKING, Boolean.class);
        hashMap.put(PARAMETER_FLAC_DISABLE_ID3, Boolean.class);
        hashMap.put(PARAMETER_MP4_IGNORE_EDIT_LISTS, Boolean.class);
        hashMap.put(PARAMETER_MP4_IGNORE_TFDT_BOX, Boolean.class);
        hashMap.put(PARAMETER_MP4_TREAT_VIDEO_FRAMES_AS_KEYFRAMES, Boolean.class);
        hashMap.put(PARAMETER_MATROSKA_DISABLE_CUES_SEEKING, Boolean.class);
        hashMap.put(PARAMETER_MP3_DISABLE_ID3, Boolean.class);
        hashMap.put(PARAMETER_MP3_ENABLE_CBR_SEEKING, Boolean.class);
        hashMap.put(PARAMETER_MP3_ENABLE_INDEX_SEEKING, Boolean.class);
        hashMap.put(PARAMETER_TS_MODE, String.class);
        hashMap.put(PARAMETER_TS_ALLOW_NON_IDR_AVC_KEYFRAMES, Boolean.class);
        hashMap.put(PARAMETER_TS_IGNORE_AAC_STREAM, Boolean.class);
        hashMap.put(PARAMETER_TS_IGNORE_AVC_STREAM, Boolean.class);
        hashMap.put(PARAMETER_TS_IGNORE_SPLICE_INFO_STREAM, Boolean.class);
        hashMap.put(PARAMETER_TS_DETECT_ACCESS_UNITS, Boolean.class);
        hashMap.put(PARAMETER_TS_ENABLE_HDMV_DTS_AUDIO_STREAMS, Boolean.class);
        hashMap.put(PARAMETER_IN_BAND_CRYPTO_INFO, Boolean.class);
        hashMap.put(PARAMETER_INCLUDE_SUPPLEMENTAL_DATA, Boolean.class);
        hashMap.put(PARAMETER_IGNORE_TIMESTAMP_OFFSET, Boolean.class);
        hashMap.put(PARAMETER_EAGERLY_EXPOSE_TRACKTYPE, Boolean.class);
        hashMap.put(PARAMETER_EXPOSE_DUMMY_SEEKMAP, Boolean.class);
        hashMap.put(PARAMETER_EXPOSE_CHUNK_INDEX_AS_MEDIA_FORMAT, Boolean.class);
        hashMap.put(PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS, Boolean.class);
        hashMap.put(PARAMETER_EXPOSE_EMSG_TRACK, Boolean.class);
        MEDIAMETRICS_PARAMETER_LIST_MAX_LENGTH = ((Integer) hashMap.keySet().stream().map(new Function() { // from class: android.media.MediaParser$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((String) obj).length());
            }
        }).reduce(0, new BinaryOperator() { // from class: android.media.MediaParser$$ExternalSyntheticLambda6
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
            }
        })).intValue() + 46 + hashMap.size();
        EXPECTED_TYPE_BY_PARAMETER_NAME = Collections.unmodifiableMap(hashMap);
    }

    @NonNull
    public static MediaParser createByName(@NonNull String str, @NonNull OutputConsumer outputConsumer) {
        assertValidNames(new String[]{str});
        return new MediaParser(outputConsumer, true, str);
    }

    @NonNull
    public static MediaParser create(@NonNull OutputConsumer outputConsumer, @NonNull String... strArr) {
        assertValidNames(strArr);
        if (strArr.length == 0) {
            strArr = (String[]) EXTRACTOR_FACTORIES_BY_NAME.keySet().toArray(new String[0]);
        }
        return new MediaParser(outputConsumer, false, strArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @NonNull
    public static List<String> getParserNames(@NonNull MediaFormat mediaFormat) {
        char c;
        String string = mediaFormat.getString("mime");
        String lowerCase = string == null ? null : Ascii.toLowerCase(string);
        if (TextUtils.isEmpty(lowerCase)) {
            return Collections.unmodifiableList(new ArrayList(EXTRACTOR_FACTORIES_BY_NAME.keySet()));
        }
        ArrayList arrayList = new ArrayList();
        switch (lowerCase.hashCode()) {
            case -1662384039:
                if (lowerCase.equals("video/mp1s")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case -1662384011:
                if (lowerCase.equals("video/mp2p")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -1662384007:
                if (lowerCase.equals("video/mp2t")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1248337486:
                if (lowerCase.equals("application/mp4")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1248335792:
                if (lowerCase.equals("application/ogg")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -1007807498:
                if (lowerCase.equals("audio/x-flac")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -1007307737:
                if (lowerCase.equals("audio/x-webm")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -586683234:
                if (lowerCase.equals("audio/x-wav")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case -387023398:
                if (lowerCase.equals("audio/x-matroska")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 13915911:
                if (lowerCase.equals("video/x-flv")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 187078282:
                if (lowerCase.equals("audio/aac")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 187078296:
                if (lowerCase.equals("audio/ac3")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 187078297:
                if (lowerCase.equals("audio/ac4")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case 187078669:
                if (lowerCase.equals("audio/amr")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 187090232:
                if (lowerCase.equals("audio/mp4")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 187091926:
                if (lowerCase.equals("audio/ogg")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 187099443:
                if (lowerCase.equals("audio/wav")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 413287700:
                if (lowerCase.equals("audio/vnd.wave")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 431892450:
                if (lowerCase.equals("video/x-webm")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1331848029:
                if (lowerCase.equals("video/mp4")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1331849723:
                if (lowerCase.equals("video/ogg")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 1504619009:
                if (lowerCase.equals("audio/flac")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1504829950:
                if (lowerCase.equals("audio/mp2t")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 1504831518:
                if (lowerCase.equals("audio/mpeg")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 1505115538:
                if (lowerCase.equals("audio/wave")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 2039520277:
                if (lowerCase.equals("video/x-matroska")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
                arrayList.add(PARSER_NAME_MATROSKA);
                break;
            case 4:
            case IMediaTranscodingService.ERROR_TIMED_OUT /* 5 */:
            case 6:
                arrayList.add(PARSER_NAME_MP4);
                arrayList.add(PARSER_NAME_FMP4);
                break;
            case IMediaTranscodingService.ERROR_INVALID_OPERATION /* 7 */:
                arrayList.add(PARSER_NAME_MP3);
                break;
            case '\b':
                arrayList.add(PARSER_NAME_ADTS);
                break;
            case '\t':
                arrayList.add(PARSER_NAME_AC3);
                break;
            case '\n':
            case 11:
                arrayList.add(PARSER_NAME_TS);
                break;
            case '\f':
                arrayList.add(PARSER_NAME_FLV);
                break;
            case '\r':
            case 14:
            case 15:
                arrayList.add(PARSER_NAME_OGG);
                break;
            case 16:
            case 17:
                arrayList.add(PARSER_NAME_PS);
                break;
            case 18:
            case 19:
            case 20:
            case TranscodingSessionPriority.kNormal /* 21 */:
                arrayList.add(PARSER_NAME_WAV);
                break;
            case 22:
                arrayList.add(PARSER_NAME_AMR);
                break;
            case 23:
                arrayList.add(PARSER_NAME_AC4);
                break;
            case 24:
            case 25:
                arrayList.add(PARSER_NAME_FLAC);
                break;
        }
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    public MediaParser setParameter(@NonNull String str, @NonNull Object obj) {
        if (this.mExtractor != null) {
            throw new IllegalStateException("setParameters() must be called before the first advance() call.");
        }
        Class cls = EXPECTED_TYPE_BY_PARAMETER_NAME.get(str);
        if (cls != null && !cls.isInstance(obj)) {
            throw new IllegalArgumentException(str + " expects a " + cls.getSimpleName() + " but a " + obj.getClass().getSimpleName() + " was passed.");
        }
        if (PARAMETER_TS_MODE.equals(str) && !TS_MODE_SINGLE_PMT.equals(obj) && !TS_MODE_HLS.equals(obj) && !TS_MODE_MULTI_PMT.equals(obj)) {
            throw new IllegalArgumentException("android.media.mediaparser.ts.mode does not accept: " + obj);
        }
        if (PARAMETER_IN_BAND_CRYPTO_INFO.equals(str)) {
            this.mInBandCryptoInfo = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_INCLUDE_SUPPLEMENTAL_DATA.equals(str)) {
            this.mIncludeSupplementalData = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_IGNORE_TIMESTAMP_OFFSET.equals(str)) {
            this.mIgnoreTimestampOffset = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_EAGERLY_EXPOSE_TRACKTYPE.equals(str)) {
            this.mEagerlyExposeTrackType = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_EXPOSE_DUMMY_SEEKMAP.equals(str)) {
            this.mExposeDummySeekMap = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_EXPOSE_CHUNK_INDEX_AS_MEDIA_FORMAT.equals(str)) {
            this.mExposeChunkIndexAsMediaFormat = ((Boolean) obj).booleanValue();
        }
        if (PARAMETER_EXPOSE_CAPTION_FORMATS.equals(str)) {
            setMuxedCaptionFormats((List) obj);
        }
        this.mParserParameters.put(str, obj);
        return this;
    }

    public boolean supportsParameter(@NonNull String str) {
        return EXPECTED_TYPE_BY_PARAMETER_NAME.containsKey(str);
    }

    @NonNull
    public String getParserName() {
        return this.mParserName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean advance(@NonNull SeekableInputReader seekableInputReader) throws IOException {
        if (this.mExtractorInput == null) {
            long length = seekableInputReader.getLength();
            if (this.mResourceByteCount == 0) {
                this.mResourceByteCount = length;
            }
            this.mExtractorInput = new DefaultExtractorInput(this.mExoDataReader, seekableInputReader.getPosition(), length);
        }
        this.mExoDataReader.mInputReader = seekableInputReader;
        int i = 0;
        if (this.mExtractor == null) {
            this.mPendingExtractorInit = true;
            if (!this.mParserName.equals(PARSER_NAME_UNKNOWN)) {
                this.mExtractor = createExtractor(this.mParserName);
            } else {
                String[] strArr = this.mParserNamesPool;
                int length2 = strArr.length;
                while (true) {
                    if (i >= length2) {
                        break;
                    }
                    String str = strArr[i];
                    Extractor createExtractor = createExtractor(str);
                    try {
                        if (createExtractor.sniff(this.mExtractorInput)) {
                            this.mParserName = str;
                            this.mExtractor = createExtractor;
                            this.mPendingExtractorInit = true;
                            this.mExtractorInput.resetPeekPosition();
                            break;
                        }
                    } catch (EOFException unused) {
                    } catch (Throwable th) {
                        this.mExtractorInput.resetPeekPosition();
                        throw th;
                    }
                    this.mExtractorInput.resetPeekPosition();
                    i++;
                }
                if (this.mExtractor != null) {
                    return true;
                }
                UnrecognizedInputFormatException createForExtractors = UnrecognizedInputFormatException.createForExtractors(this.mParserNamesPool);
                this.mLastObservedExceptionName = createForExtractors.getClass().getName();
                throw createForExtractors;
            }
        }
        Object[] objArr = 0;
        if (this.mPendingExtractorInit) {
            if (this.mExposeDummySeekMap) {
                this.mOutputConsumer.onSeekMapFound(SeekMap.DUMMY);
            }
            this.mExtractor.init(new ExtractorOutputAdapter());
            this.mPendingExtractorInit = false;
            return true;
        }
        if (isPendingSeek()) {
            this.mExtractor.seek(this.mPendingSeekPosition, this.mPendingSeekTimeMicros);
            removePendingSeek();
        }
        this.mPositionHolder.position = seekableInputReader.getPosition();
        try {
            int read = this.mExtractor.read(this.mExtractorInput, this.mPositionHolder);
            if (read == -1) {
                this.mExtractorInput = null;
                return false;
            }
            if (read == 1) {
                this.mExtractorInput = null;
                seekableInputReader.seekToPosition(this.mPositionHolder.position);
            }
            return true;
        } catch (Exception e) {
            this.mLastObservedExceptionName = e.getClass().getName();
            if (e instanceof ParserException) {
                throw new ParsingException((ParserException) e);
            }
            throw e;
        }
    }

    public void seek(@NonNull SeekPoint seekPoint) {
        Extractor extractor = this.mExtractor;
        if (extractor == null) {
            this.mPendingSeekPosition = seekPoint.position;
            this.mPendingSeekTimeMicros = seekPoint.timeMicros;
        } else {
            extractor.seek(seekPoint.position, seekPoint.timeMicros);
        }
    }

    public void release() {
        int i;
        int i2;
        int i3;
        this.mExtractorInput = null;
        this.mExtractor = null;
        if (this.mReleased) {
            return;
        }
        this.mReleased = true;
        String buildMediaMetricsString = buildMediaMetricsString(new Function() { // from class: android.media.MediaParser$$ExternalSyntheticLambda16
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str;
                str = ((Format) obj).sampleMimeType;
                return str;
            }
        });
        String buildMediaMetricsString2 = buildMediaMetricsString(new Function() { // from class: android.media.MediaParser$$ExternalSyntheticLambda17
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String str;
                str = ((Format) obj).codecs;
                return str;
            }
        });
        int i4 = 0;
        while (true) {
            if (i4 >= this.mTrackFormats.size()) {
                i = -1;
                i2 = -1;
                break;
            }
            Format valueAt = this.mTrackFormats.valueAt(i4);
            int i5 = valueAt.width;
            if (i5 != -1 && (i3 = valueAt.height) != -1) {
                i2 = i3;
                i = i5;
                break;
            }
            i4++;
        }
        String join = String.join(MEDIAMETRICS_ELEMENT_SEPARATOR, (CharSequence[]) this.mParserParameters.keySet().toArray(new String[0]));
        nativeSubmitMetrics(SdkLevel.isAtLeastS() ? getLogSessionIdStringV31() : "", this.mParserName, this.mCreatedByName, String.join(MEDIAMETRICS_ELEMENT_SEPARATOR, this.mParserNamesPool), this.mLastObservedExceptionName, addDither(this.mResourceByteCount), addDither(this.mDurationMillis), buildMediaMetricsString, buildMediaMetricsString2, join.substring(0, Math.min(join.length(), MEDIAMETRICS_PARAMETER_LIST_MAX_LENGTH)), i, i2);
    }

    @RequiresApi(TranscodingSessionPriority.kHigh)
    public void setLogSessionId(@NonNull LogSessionId logSessionId) {
        Objects.requireNonNull(logSessionId);
        this.mLogSessionId = logSessionId;
    }

    @NonNull
    @RequiresApi(TranscodingSessionPriority.kHigh)
    public LogSessionId getLogSessionId() {
        LogSessionId logSessionId = this.mLogSessionId;
        return logSessionId != null ? logSessionId : LogSessionId.LOG_SESSION_ID_NONE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private MediaParser(OutputConsumer outputConsumer, boolean z, String... strArr) {
        if (Build.VERSION.SDK_INT < 30) {
            throw new UnsupportedOperationException("Android version must be R or greater.");
        }
        this.mParserParameters = new HashMap();
        this.mOutputConsumer = outputConsumer;
        this.mParserNamesPool = strArr;
        this.mCreatedByName = z;
        this.mParserName = z ? strArr[0] : PARSER_NAME_UNKNOWN;
        this.mPositionHolder = new PositionHolder();
        this.mExoDataReader = new InputReadingDataReader();
        removePendingSeek();
        this.mScratchDataReaderAdapter = new DataReaderAdapter();
        this.mScratchParsableByteArrayAdapter = new ParsableByteArrayAdapter();
        this.mSchemeInitDataConstructor = getSchemeInitDataConstructor();
        this.mMuxedCaptionFormats = new ArrayList<>();
        this.mTrackFormats = new SparseArray<>();
        this.mLastObservedExceptionName = "";
        this.mDurationMillis = -1L;
    }

    private String buildMediaMetricsString(Function<Format, String> function) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.mTrackFormats.size(); i++) {
            if (i > 0) {
                sb.append(MEDIAMETRICS_ELEMENT_SEPARATOR);
            }
            String apply = function.apply(this.mTrackFormats.valueAt(i));
            if (apply == null) {
                apply = "";
            }
            sb.append(apply);
        }
        return sb.substring(0, Math.min(sb.length(), MEDIAMETRICS_MAX_STRING_SIZE));
    }

    private void setMuxedCaptionFormats(List<MediaFormat> list) {
        this.mMuxedCaptionFormats.clear();
        Iterator<MediaFormat> it = list.iterator();
        while (it.hasNext()) {
            this.mMuxedCaptionFormats.add(toExoPlayerCaptionFormat(it.next()));
        }
    }

    private boolean isPendingSeek() {
        return this.mPendingSeekPosition >= 0;
    }

    private void removePendingSeek() {
        this.mPendingSeekPosition = -1L;
        this.mPendingSeekTimeMicros = -1L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Extractor createExtractor(String str) {
        char c;
        TimestampAdjuster timestampAdjuster = this.mIgnoreTimestampOffset ? new TimestampAdjuster(Long.MAX_VALUE) : null;
        int i = 1;
        switch (str.hashCode()) {
            case -2063506020:
                if (str.equals(PARSER_NAME_MP4)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1870824006:
                if (str.equals(PARSER_NAME_OGG)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1566427438:
                if (str.equals(PARSER_NAME_TS)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -900207883:
                if (str.equals(PARSER_NAME_ADTS)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -589864617:
                if (str.equals(PARSER_NAME_WAV)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case 52265814:
                if (str.equals(PARSER_NAME_PS)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 116768877:
                if (str.equals(PARSER_NAME_FMP4)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 376876796:
                if (str.equals(PARSER_NAME_AC3)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 703268017:
                if (str.equals(PARSER_NAME_AMR)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 768643067:
                if (str.equals(PARSER_NAME_FLAC)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case 965962719:
                if (str.equals(PARSER_NAME_MATROSKA)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1264380477:
                if (str.equals(PARSER_NAME_AC4)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1343957595:
                if (str.equals(PARSER_NAME_MP3)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 2063134683:
                if (str.equals(PARSER_NAME_FLV)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return new MatroskaExtractor(getBooleanParameter(PARAMETER_MATROSKA_DISABLE_CUES_SEEKING) ? 1 : 0);
            case 1:
                return new FragmentedMp4Extractor((getBooleanParameter(PARAMETER_EXPOSE_EMSG_TRACK) ? 4 : 0) | (getBooleanParameter(PARAMETER_MP4_IGNORE_EDIT_LISTS) ? 16 : 0) | (getBooleanParameter(PARAMETER_MP4_IGNORE_TFDT_BOX) ? 2 : 0) | (getBooleanParameter(PARAMETER_MP4_TREAT_VIDEO_FRAMES_AS_KEYFRAMES) ? 1 : 0), timestampAdjuster, null, this.mMuxedCaptionFormats);
            case 2:
                return new Mp4Extractor(getBooleanParameter(PARAMETER_MP4_IGNORE_EDIT_LISTS) ? 1 : 0);
            case 3:
                return new Mp3Extractor((getBooleanParameter(PARAMETER_MP3_ENABLE_CBR_SEEKING) ? 1 : 0) | (getBooleanParameter(PARAMETER_MP3_DISABLE_ID3) ? 8 : 0));
            case 4:
                return new AdtsExtractor(getBooleanParameter(PARAMETER_ADTS_ENABLE_CBR_SEEKING) ? 1 : 0);
            case IMediaTranscodingService.ERROR_TIMED_OUT /* 5 */:
                return new Ac3Extractor();
            case 6:
                int i2 = (getBooleanParameter(PARAMETER_TS_ALLOW_NON_IDR_AVC_KEYFRAMES) ? 1 : 0) | (getBooleanParameter(PARAMETER_TS_DETECT_ACCESS_UNITS) ? 8 : 0) | (getBooleanParameter(PARAMETER_TS_ENABLE_HDMV_DTS_AUDIO_STREAMS) ? 64 : 0) | (getBooleanParameter(PARAMETER_TS_IGNORE_AAC_STREAM) ? 2 : 0) | (getBooleanParameter(PARAMETER_TS_IGNORE_AVC_STREAM) ? 4 : 0) | (getBooleanParameter(PARAMETER_TS_IGNORE_SPLICE_INFO_STREAM) ? 16 : 0) | (getBooleanParameter(PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS) ? 32 : 0);
                String stringParameter = getStringParameter(PARAMETER_TS_MODE, TS_MODE_SINGLE_PMT);
                if (!TS_MODE_SINGLE_PMT.equals(stringParameter)) {
                    i = TS_MODE_HLS.equals(stringParameter) ? 2 : 0;
                }
                if (timestampAdjuster == null) {
                    timestampAdjuster = new TimestampAdjuster(0L);
                }
                return new TsExtractor(i, timestampAdjuster, new DefaultTsPayloadReaderFactory(i2, this.mMuxedCaptionFormats));
            case IMediaTranscodingService.ERROR_INVALID_OPERATION /* 7 */:
                return new FlvExtractor();
            case '\b':
                return new OggExtractor();
            case '\t':
                return new PsExtractor();
            case '\n':
                return new WavExtractor();
            case 11:
                return new AmrExtractor(getBooleanParameter(PARAMETER_AMR_ENABLE_CBR_SEEKING) ? 1 : 0);
            case '\f':
                return new Ac4Extractor();
            case '\r':
                return new FlacExtractor(getBooleanParameter(PARAMETER_FLAC_DISABLE_ID3) ? 1 : 0);
            default:
                throw new IllegalStateException("Unexpected attempt to create: " + str);
        }
    }

    private boolean getBooleanParameter(String str) {
        return ((Boolean) this.mParserParameters.getOrDefault(str, Boolean.FALSE)).booleanValue();
    }

    private String getStringParameter(String str, String str2) {
        return (String) this.mParserParameters.getOrDefault(str, str2);
    }

    @RequiresApi(TranscodingSessionPriority.kHigh)
    private String getLogSessionIdStringV31() {
        LogSessionId logSessionId = this.mLogSessionId;
        return logSessionId != null ? logSessionId.getStringId() : "";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private static final class InputReadingDataReader implements DataReader {
        public InputReader mInputReader;

        private InputReadingDataReader() {
        }

        @Override // android.media.internal.exo.upstream.DataReader
        public int read(byte[] bArr, int i, int i2) throws IOException {
            return this.mInputReader.read(bArr, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public final class MediaParserDrmInitData extends DrmInitData {
        private final DrmInitData.SchemeInitData[] mSchemeDatas;

        private MediaParserDrmInitData(android.media.internal.exo.drm.DrmInitData drmInitData) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            this.mSchemeDatas = new DrmInitData.SchemeInitData[drmInitData.schemeDataCount];
            int i = 0;
            while (true) {
                DrmInitData.SchemeInitData[] schemeInitDataArr = this.mSchemeDatas;
                if (i >= schemeInitDataArr.length) {
                    return;
                }
                schemeInitDataArr[i] = toFrameworkSchemeInitData(drmInitData.get(i));
                i++;
            }
        }

        @Override // android.media.DrmInitData
        @Nullable
        public DrmInitData.SchemeInitData get(UUID uuid) {
            for (DrmInitData.SchemeInitData schemeInitData : this.mSchemeDatas) {
                if (schemeInitData.uuid.equals(uuid)) {
                    return schemeInitData;
                }
            }
            return null;
        }

        @Override // android.media.DrmInitData
        public DrmInitData.SchemeInitData getSchemeInitDataAt(int i) {
            return this.mSchemeDatas[i];
        }

        @Override // android.media.DrmInitData
        public int getSchemeInitDataCount() {
            return this.mSchemeDatas.length;
        }

        private DrmInitData.SchemeInitData toFrameworkSchemeInitData(DrmInitData.SchemeData schemeData) throws IllegalAccessException, InvocationTargetException, InstantiationException {
            return (DrmInitData.SchemeInitData) MediaParser.this.mSchemeInitDataConstructor.newInstance(schemeData.uuid, schemeData.mimeType, schemeData.data);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private final class ExtractorOutputAdapter implements ExtractorOutput {
        private final SparseArray<TrackOutput> mTrackOutputAdapters;
        private boolean mTracksEnded;

        private ExtractorOutputAdapter() {
            this.mTrackOutputAdapters = new SparseArray<>();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.media.internal.exo.extractor.ExtractorOutput
        public TrackOutput track(int i, int i2) {
            TrackOutput trackOutput = this.mTrackOutputAdapters.get(i);
            if (trackOutput != null) {
                return trackOutput;
            }
            int size = this.mTrackOutputAdapters.size();
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            TrackOutputAdapter trackOutputAdapter = new TrackOutputAdapter(size);
            this.mTrackOutputAdapters.put(i, trackOutputAdapter);
            if (MediaParser.this.mEagerlyExposeTrackType) {
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setString("track-type-string", MediaParser.toTypeString(i2));
                MediaParser.this.mOutputConsumer.onTrackDataFound(size, new TrackData(mediaFormat, objArr2 == true ? 1 : 0));
            }
            return trackOutputAdapter;
        }

        @Override // android.media.internal.exo.extractor.ExtractorOutput
        public void endTracks() {
            MediaParser.this.mOutputConsumer.onTrackCountFound(this.mTrackOutputAdapters.size());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.media.internal.exo.extractor.ExtractorOutput
        public void seekMap(android.media.internal.exo.extractor.SeekMap seekMap) {
            long durationUs = seekMap.getDurationUs();
            if (durationUs != -9223372036854775807L) {
                MediaParser.this.mDurationMillis = C.usToMs(durationUs);
            }
            DrmInitData drmInitData = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (MediaParser.this.mExposeChunkIndexAsMediaFormat && (seekMap instanceof ChunkIndex)) {
                ChunkIndex chunkIndex = (ChunkIndex) seekMap;
                MediaFormat mediaFormat = new MediaFormat();
                mediaFormat.setByteBuffer("chunk-index-int-sizes", MediaParser.toByteBuffer(chunkIndex.sizes));
                mediaFormat.setByteBuffer("chunk-index-long-offsets", MediaParser.toByteBuffer(chunkIndex.offsets));
                mediaFormat.setByteBuffer("chunk-index-long-us-durations", MediaParser.toByteBuffer(chunkIndex.durationsUs));
                mediaFormat.setByteBuffer("chunk-index-long-us-times", MediaParser.toByteBuffer(chunkIndex.timesUs));
                MediaParser.this.mOutputConsumer.onTrackDataFound(0, new TrackData(mediaFormat, drmInitData));
            }
            MediaParser.this.mOutputConsumer.onSeekMapFound(new SeekMap(seekMap));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private class TrackOutputAdapter implements TrackOutput {

        @EncryptionDataReadState
        private int mEncryptionDataReadState;
        private int mEncryptionDataSizeToSubtractFromSampleDataSize;
        private int mEncryptionVectorSize;
        private boolean mHasSubsampleEncryptionData;
        private MediaCodec.CryptoInfo mLastOutputCryptoInfo;
        private MediaCodec.CryptoInfo.Pattern mLastOutputEncryptionPattern;
        private TrackOutput.CryptoData mLastReceivedCryptoData;
        private byte[] mScratchIvSpace;
        private int[] mScratchSubsampleClearBytesCount;
        private int[] mScratchSubsampleEncryptedBytesCount;
        private int mSkippedSupplementalDataBytes;
        private int mSubsampleEncryptionDataSize;
        private final int mTrackIndex;

        @Override // android.media.internal.exo.extractor.TrackOutput
        public /* bridge */ /* synthetic */ int sampleData(DataReader dataReader, int i, boolean z) throws IOException {
            return super.sampleData(dataReader, i, z);
        }

        @Override // android.media.internal.exo.extractor.TrackOutput
        public /* bridge */ /* synthetic */ void sampleData(ParsableByteArray parsableByteArray, int i) {
            super.sampleData(parsableByteArray, i);
        }

        private TrackOutputAdapter(int i) {
            this.mTrackIndex = i;
            this.mScratchIvSpace = new byte[16];
            this.mScratchSubsampleEncryptedBytesCount = new int[32];
            this.mScratchSubsampleClearBytesCount = new int[32];
            this.mEncryptionDataReadState = 0;
            this.mLastOutputEncryptionPattern = new MediaCodec.CryptoInfo.Pattern(0, 0);
        }

        @Override // android.media.internal.exo.extractor.TrackOutput
        public void format(Format format) {
            MediaParser.this.mTrackFormats.put(this.mTrackIndex, format);
            MediaParser.this.mOutputConsumer.onTrackDataFound(this.mTrackIndex, new TrackData(MediaParser.toMediaFormat(format), MediaParser.this.toFrameworkDrmInitData(format.drmInitData)));
        }

        @Override // android.media.internal.exo.extractor.TrackOutput
        public int sampleData(DataReader dataReader, int i, boolean z, int i2) throws IOException {
            MediaParser.this.mScratchDataReaderAdapter.setDataReader(dataReader, i);
            long position = MediaParser.this.mScratchDataReaderAdapter.getPosition();
            MediaParser.this.mOutputConsumer.onSampleDataFound(this.mTrackIndex, MediaParser.this.mScratchDataReaderAdapter);
            return (int) (MediaParser.this.mScratchDataReaderAdapter.getPosition() - position);
        }

        @Override // android.media.internal.exo.extractor.TrackOutput
        public void sampleData(ParsableByteArray parsableByteArray, int i, int i2) {
            int i3;
            if (i2 != 1 || MediaParser.this.mInBandCryptoInfo) {
                if (i2 == 2 && !MediaParser.this.mIncludeSupplementalData) {
                    this.mSkippedSupplementalDataBytes += i;
                    parsableByteArray.skipBytes(i);
                    return;
                } else {
                    outputSampleData(parsableByteArray, i);
                    return;
                }
            }
            while (i > 0) {
                int i4 = this.mEncryptionDataReadState;
                if (i4 == 0) {
                    int readUnsignedByte = parsableByteArray.readUnsignedByte();
                    i--;
                    this.mHasSubsampleEncryptionData = ((readUnsignedByte >> 7) & 1) != 0;
                    int i5 = readUnsignedByte & 127;
                    this.mEncryptionVectorSize = i5;
                    this.mEncryptionDataSizeToSubtractFromSampleDataSize = i5 + 1;
                    this.mEncryptionDataReadState = 1;
                } else if (i4 == 1) {
                    Arrays.fill(this.mScratchIvSpace, (byte) 0);
                    parsableByteArray.readBytes(this.mScratchIvSpace, 0, this.mEncryptionVectorSize);
                    i -= this.mEncryptionVectorSize;
                    if (this.mHasSubsampleEncryptionData) {
                        this.mEncryptionDataReadState = 2;
                    } else {
                        this.mSubsampleEncryptionDataSize = 0;
                        this.mEncryptionDataReadState = 0;
                    }
                } else if (i4 == 2) {
                    int readUnsignedShort = parsableByteArray.readUnsignedShort();
                    this.mSubsampleEncryptionDataSize = readUnsignedShort;
                    if (this.mScratchSubsampleClearBytesCount.length < readUnsignedShort) {
                        this.mScratchSubsampleClearBytesCount = new int[readUnsignedShort];
                        this.mScratchSubsampleEncryptedBytesCount = new int[readUnsignedShort];
                    }
                    i -= 2;
                    this.mEncryptionDataSizeToSubtractFromSampleDataSize += (readUnsignedShort * 6) + 2;
                    this.mEncryptionDataReadState = 3;
                } else if (i4 == 3) {
                    int i6 = 0;
                    while (true) {
                        i3 = this.mSubsampleEncryptionDataSize;
                        if (i6 >= i3) {
                            break;
                        }
                        this.mScratchSubsampleClearBytesCount[i6] = parsableByteArray.readUnsignedShort();
                        this.mScratchSubsampleEncryptedBytesCount[i6] = parsableByteArray.readInt();
                        i6++;
                    }
                    i -= i3 * 6;
                    this.mEncryptionDataReadState = 0;
                    if (i != 0) {
                        throw new IllegalStateException();
                    }
                } else {
                    throw new IllegalStateException();
                }
            }
        }

        @Override // android.media.internal.exo.extractor.TrackOutput
        public void sampleMetadata(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
            int i4 = i2 - this.mSkippedSupplementalDataBytes;
            this.mSkippedSupplementalDataBytes = 0;
            MediaParser.this.mOutputConsumer.onSampleCompleted(this.mTrackIndex, j, MediaParser.this.getMediaParserFlags(i), i4 - this.mEncryptionDataSizeToSubtractFromSampleDataSize, i3, getPopulatedCryptoInfo(cryptoData));
            this.mEncryptionDataReadState = 0;
            this.mEncryptionDataSizeToSubtractFromSampleDataSize = 0;
        }

        @Nullable
        private MediaCodec.CryptoInfo getPopulatedCryptoInfo(@Nullable TrackOutput.CryptoData cryptoData) {
            int i;
            if (cryptoData == null) {
                return null;
            }
            if (MediaParser.this.mInBandCryptoInfo) {
                if (cryptoData != this.mLastReceivedCryptoData) {
                    MediaCodec.CryptoInfo createNewCryptoInfoAndPopulateWithCryptoData = createNewCryptoInfoAndPopulateWithCryptoData(cryptoData);
                    this.mLastOutputCryptoInfo = createNewCryptoInfoAndPopulateWithCryptoData;
                    createNewCryptoInfoAndPopulateWithCryptoData.iv = MediaParser.EMPTY_BYTE_ARRAY;
                }
            } else {
                MediaCodec.CryptoInfo createNewCryptoInfoAndPopulateWithCryptoData2 = createNewCryptoInfoAndPopulateWithCryptoData(cryptoData);
                byte[] bArr = this.mScratchIvSpace;
                createNewCryptoInfoAndPopulateWithCryptoData2.iv = Arrays.copyOf(bArr, bArr.length);
                MediaCodec.CryptoInfo cryptoInfo = this.mLastOutputCryptoInfo;
                boolean z = cryptoInfo != null && cryptoInfo.numSubSamples == this.mSubsampleEncryptionDataSize;
                int i2 = 0;
                while (true) {
                    i = this.mSubsampleEncryptionDataSize;
                    if (i2 >= i || !z) {
                        break;
                    }
                    MediaCodec.CryptoInfo cryptoInfo2 = this.mLastOutputCryptoInfo;
                    z = cryptoInfo2.numBytesOfClearData[i2] == this.mScratchSubsampleClearBytesCount[i2] && cryptoInfo2.numBytesOfEncryptedData[i2] == this.mScratchSubsampleEncryptedBytesCount[i2];
                    i2++;
                }
                createNewCryptoInfoAndPopulateWithCryptoData2.numSubSamples = i;
                if (z) {
                    MediaCodec.CryptoInfo cryptoInfo3 = this.mLastOutputCryptoInfo;
                    createNewCryptoInfoAndPopulateWithCryptoData2.numBytesOfClearData = cryptoInfo3.numBytesOfClearData;
                    createNewCryptoInfoAndPopulateWithCryptoData2.numBytesOfEncryptedData = cryptoInfo3.numBytesOfEncryptedData;
                } else {
                    createNewCryptoInfoAndPopulateWithCryptoData2.numBytesOfClearData = Arrays.copyOf(this.mScratchSubsampleClearBytesCount, i);
                    createNewCryptoInfoAndPopulateWithCryptoData2.numBytesOfEncryptedData = Arrays.copyOf(this.mScratchSubsampleEncryptedBytesCount, this.mSubsampleEncryptionDataSize);
                }
                this.mLastOutputCryptoInfo = createNewCryptoInfoAndPopulateWithCryptoData2;
            }
            this.mLastReceivedCryptoData = cryptoData;
            return this.mLastOutputCryptoInfo;
        }

        private MediaCodec.CryptoInfo createNewCryptoInfoAndPopulateWithCryptoData(TrackOutput.CryptoData cryptoData) {
            MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
            cryptoInfo.key = cryptoData.encryptionKey;
            cryptoInfo.mode = cryptoData.cryptoMode;
            if (cryptoData.clearBlocks != this.mLastOutputEncryptionPattern.getSkipBlocks() || cryptoData.encryptedBlocks != this.mLastOutputEncryptionPattern.getEncryptBlocks()) {
                this.mLastOutputEncryptionPattern = new MediaCodec.CryptoInfo.Pattern(cryptoData.encryptedBlocks, cryptoData.clearBlocks);
            }
            cryptoInfo.setPattern(this.mLastOutputEncryptionPattern);
            return cryptoInfo;
        }

        private void outputSampleData(ParsableByteArray parsableByteArray, int i) {
            MediaParser.this.mScratchParsableByteArrayAdapter.resetWithByteArray(parsableByteArray, i);
            while (MediaParser.this.mScratchParsableByteArrayAdapter.getLength() > 0) {
                try {
                    MediaParser.this.mOutputConsumer.onSampleDataFound(this.mTrackIndex, MediaParser.this.mScratchParsableByteArrayAdapter);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private static final class DataReaderAdapter implements InputReader {
        private int mCurrentPosition;
        private DataReader mDataReader;
        private long mLength;

        private DataReaderAdapter() {
        }

        public void setDataReader(DataReader dataReader, long j) {
            this.mDataReader = dataReader;
            this.mCurrentPosition = 0;
            this.mLength = j;
        }

        @Override // android.media.MediaParser.InputReader
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int read = this.mDataReader.read(bArr, i, i2);
            this.mCurrentPosition += read;
            return read;
        }

        @Override // android.media.MediaParser.InputReader
        public long getPosition() {
            return this.mCurrentPosition;
        }

        @Override // android.media.MediaParser.InputReader
        public long getLength() {
            return this.mLength - this.mCurrentPosition;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static final class ParsableByteArrayAdapter implements InputReader {
        private ParsableByteArray mByteArray;
        private int mCurrentPosition;
        private long mLength;

        private ParsableByteArrayAdapter() {
        }

        public void resetWithByteArray(ParsableByteArray parsableByteArray, long j) {
            this.mByteArray = parsableByteArray;
            this.mCurrentPosition = 0;
            this.mLength = j;
        }

        @Override // android.media.MediaParser.InputReader
        public int read(byte[] bArr, int i, int i2) {
            this.mByteArray.readBytes(bArr, i, i2);
            this.mCurrentPosition += i2;
            return i2;
        }

        @Override // android.media.MediaParser.InputReader
        public long getPosition() {
            return this.mCurrentPosition;
        }

        @Override // android.media.MediaParser.InputReader
        public long getLength() {
            return this.mLength - this.mCurrentPosition;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    private static final class DummyExoPlayerSeekMap implements android.media.internal.exo.extractor.SeekMap {
        @Override // android.media.internal.exo.extractor.SeekMap
        public long getDurationUs() {
            return -9223372036854775807L;
        }

        @Override // android.media.internal.exo.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }

        private DummyExoPlayerSeekMap() {
        }

        @Override // android.media.internal.exo.extractor.SeekMap
        public SeekMap.SeekPoints getSeekPoints(long j) {
            android.media.internal.exo.extractor.SeekPoint seekPoint = new android.media.internal.exo.extractor.SeekPoint(j, 0L);
            return new SeekMap.SeekPoints(seekPoint, seekPoint);
        }
    }

    private static Format toExoPlayerCaptionFormat(MediaFormat mediaFormat) {
        Format.Builder sampleMimeType = new Format.Builder().setSampleMimeType(mediaFormat.getString("mime"));
        if (mediaFormat.containsKey("caption-service-number")) {
            sampleMimeType.setAccessibilityChannel(mediaFormat.getInteger("caption-service-number"));
        }
        return sampleMimeType.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static MediaFormat toMediaFormat(Format format) {
        int i;
        MediaFormat mediaFormat = new MediaFormat();
        setOptionalMediaFormatInt(mediaFormat, "bitrate", format.bitrate);
        setOptionalMediaFormatInt(mediaFormat, "channel-count", format.channelCount);
        ColorInfo colorInfo = format.colorInfo;
        if (colorInfo != null) {
            setOptionalMediaFormatInt(mediaFormat, "color-transfer", colorInfo.colorTransfer);
            setOptionalMediaFormatInt(mediaFormat, "color-range", colorInfo.colorRange);
            setOptionalMediaFormatInt(mediaFormat, "color-standard", colorInfo.colorSpace);
            byte[] bArr = format.colorInfo.hdrStaticInfo;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        setOptionalMediaFormatString(mediaFormat, "mime", format.sampleMimeType);
        setOptionalMediaFormatString(mediaFormat, "codecs-string", format.codecs);
        float f = format.frameRate;
        if (f != -1.0f) {
            mediaFormat.setFloat("frame-rate", f);
        }
        setOptionalMediaFormatInt(mediaFormat, "width", format.width);
        setOptionalMediaFormatInt(mediaFormat, "height", format.height);
        List<byte[]> list = format.initializationData;
        for (int i2 = 0; i2 < list.size(); i2++) {
            mediaFormat.setByteBuffer("csd-" + i2, ByteBuffer.wrap(list.get(i2)));
        }
        setPcmEncoding(format, mediaFormat);
        setOptionalMediaFormatString(mediaFormat, "language", format.language);
        setOptionalMediaFormatInt(mediaFormat, "max-input-size", format.maxInputSize);
        setOptionalMediaFormatInt(mediaFormat, "rotation-degrees", format.rotationDegrees);
        setOptionalMediaFormatInt(mediaFormat, "sample-rate", format.sampleRate);
        setOptionalMediaFormatInt(mediaFormat, "caption-service-number", format.accessibilityChannel);
        int i3 = format.selectionFlags;
        mediaFormat.setInteger("is-autoselect", i3 & 4);
        mediaFormat.setInteger("is-default", i3 & 1);
        mediaFormat.setInteger("is-forced-subtitle", i3 & 2);
        setOptionalMediaFormatInt(mediaFormat, "encoder-delay", format.encoderDelay);
        setOptionalMediaFormatInt(mediaFormat, "encoder-padding", format.encoderPadding);
        float f2 = format.pixelWidthHeightRatio;
        if (f2 != -1.0f && f2 != 0.0f) {
            int i4 = SAMPLE_FLAG_ENCRYPTED;
            if (f2 < 1.0f) {
                i4 = (int) (f2 * SAMPLE_FLAG_ENCRYPTED);
                i = 1073741824;
            } else if (f2 > 1.0f) {
                i = (int) (SAMPLE_FLAG_ENCRYPTED / f2);
            } else {
                i4 = 1;
                i = 1;
            }
            mediaFormat.setInteger("sar-width", i4);
            mediaFormat.setInteger("sar-height", i);
            mediaFormat.setFloat("pixel-width-height-ratio-float", format.pixelWidthHeightRatio);
        }
        android.media.internal.exo.drm.DrmInitData drmInitData = format.drmInitData;
        if (drmInitData != null) {
            mediaFormat.setString("crypto-mode-fourcc", drmInitData.schemeType);
        }
        long j = format.subsampleOffsetUs;
        if (j != Long.MAX_VALUE) {
            mediaFormat.setLong("subsample-offset-us-long", j);
        }
        return mediaFormat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteBuffer toByteBuffer(long[] jArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(jArr.length * 8);
        for (long j : jArr) {
            allocateDirect.putLong(j);
        }
        allocateDirect.flip();
        return allocateDirect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteBuffer toByteBuffer(int[] iArr) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(iArr.length * 4);
        for (int i : iArr) {
            allocateDirect.putInt(i);
        }
        allocateDirect.flip();
        return allocateDirect;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toTypeString(int i) {
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 5) {
            return "metadata";
        }
        return "unknown";
    }

    private static void setPcmEncoding(Format format, MediaFormat mediaFormat) {
        int i = format.pcmEncoding;
        setOptionalMediaFormatInt(mediaFormat, "exo-pcm-encoding", i);
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    return;
                }
            }
        }
        mediaFormat.setInteger("pcm-encoding", i2);
    }

    private static void setOptionalMediaFormatInt(MediaFormat mediaFormat, String str, int i) {
        if (i != -1) {
            mediaFormat.setInteger(str, i);
        }
    }

    private static void setOptionalMediaFormatString(MediaFormat mediaFormat, String str, @Nullable String str2) {
        if (str2 != null) {
            mediaFormat.setString(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DrmInitData toFrameworkDrmInitData(android.media.internal.exo.drm.DrmInitData drmInitData) {
        if (drmInitData == null) {
            return null;
        }
        try {
            if (this.mSchemeInitDataConstructor != null) {
                return new MediaParserDrmInitData(drmInitData);
            }
            return null;
        } catch (Throwable unused) {
            if (this.mLoggedSchemeInitDataCreationException) {
                return null;
            }
            this.mLoggedSchemeInitDataCreationException = true;
            Log.e(TAG, "Unable to create SchemeInitData instance.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SeekPoint toSeekPoint(android.media.internal.exo.extractor.SeekPoint seekPoint) {
        return new SeekPoint(seekPoint.timeUs, seekPoint.position);
    }

    private static long addDither(long j) {
        double nextFloat = (ThreadLocalRandom.current().nextFloat() * 0.03999999910593033d) + 0.9800000190734863d;
        if (j != -1) {
            return (long) (j * nextFloat);
        }
        return -1L;
    }

    private static void assertValidNames(@NonNull String[] strArr) {
        for (String str : strArr) {
            Map<String, ExtractorFactory> map = EXTRACTOR_FACTORIES_BY_NAME;
            if (!map.containsKey(str)) {
                throw new IllegalArgumentException("Invalid extractor name: " + str + ". Supported parsers are: " + TextUtils.join(", ", map.keySet()) + ".");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMediaParserFlags(int i) {
        int i2 = SAMPLE_FLAG_ENCRYPTED;
        if ((i & SAMPLE_FLAG_ENCRYPTED) == 0) {
            i2 = 0;
        }
        int i3 = i2 | ((i & 1) != 0 ? 1 : 0) | ((i & Integer.MIN_VALUE) == 0 ? 0 : Integer.MIN_VALUE);
        int i4 = SAMPLE_FLAG_HAS_SUPPLEMENTAL_DATA;
        if ((i & SAMPLE_FLAG_HAS_SUPPLEMENTAL_DATA) == 0 || !this.mIncludeSupplementalData) {
            i4 = 0;
        }
        return i3 | i4 | ((i & SAMPLE_FLAG_LAST_SAMPLE) != 0 ? 536870912 : 0);
    }

    @Nullable
    private static Constructor<DrmInitData.SchemeInitData> getSchemeInitDataConstructor() {
        try {
            return DrmInitData.SchemeInitData.class.getConstructor(UUID.class, String.class, byte[].class);
        } catch (Throwable unused) {
            Log.e(TAG, "Unable to get SchemeInitData constructor.");
            return null;
        }
    }
}
