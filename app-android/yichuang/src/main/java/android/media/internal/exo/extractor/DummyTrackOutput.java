package android.media.internal.exo.extractor;

import android.media.internal.exo.Format;
import android.media.internal.exo.extractor.TrackOutput;
import android.media.internal.exo.upstream.DataReader;
import android.media.internal.exo.util.ParsableByteArray;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public final class DummyTrackOutput implements TrackOutput {
    private final byte[] readBuffer = new byte[4096];

    @Override // android.media.internal.exo.extractor.TrackOutput
    public void format(Format format) {
    }

    @Override // android.media.internal.exo.extractor.TrackOutput
    public void sampleMetadata(long j, int i, int i2, int i3, @Nullable TrackOutput.CryptoData cryptoData) {
    }

    @Override // android.media.internal.exo.extractor.TrackOutput
    public int sampleData(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        int read = dataReader.read(this.readBuffer, 0, Math.min(this.readBuffer.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // android.media.internal.exo.extractor.TrackOutput
    public void sampleData(ParsableByteArray parsableByteArray, int i, int i2) {
        parsableByteArray.skipBytes(i);
    }
}
