package android.media.internal.exo.extractor.mp3;

import android.media.internal.exo.extractor.SeekMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
interface Seeker extends SeekMap {
    long getDataEndPosition();

    long getTimeUs(long j);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class UnseekableSeeker extends SeekMap.Unseekable implements Seeker {
        @Override // android.media.internal.exo.extractor.mp3.Seeker
        public long getDataEndPosition() {
            return -1L;
        }

        @Override // android.media.internal.exo.extractor.mp3.Seeker
        public long getTimeUs(long j) {
            return 0L;
        }

        public UnseekableSeeker() {
            super(-9223372036854775807L);
        }
    }
}
