package WV;

import android.media.MediaCodec;
import android.util.Log;
import android.util.SparseArray;
import java.nio.ByteBuffer;
import org.chromium.media.MediaCodecBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OB extends MediaCodecBridge {
    public SparseArray r;
    public ByteBuffer s;

    @Override // org.chromium.media.MediaCodecBridge
    public final int d(MediaCodec.BufferInfo bufferInfo, long j) {
        int i;
        ByteBuffer byteBuffer;
        MediaCodec mediaCodec = this.a;
        try {
            i = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
            if (i >= 0) {
                try {
                    if ((bufferInfo.flags & 2) != 0) {
                        ByteBuffer outputBuffer = super.getOutputBuffer(i);
                        if (outputBuffer != null) {
                            outputBuffer.position(bufferInfo.offset);
                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
                            this.s = allocateDirect;
                            allocateDirect.put(outputBuffer);
                            StringBuilder sb = new StringBuilder();
                            int i2 = 0;
                            while (true) {
                                int i3 = bufferInfo.size;
                                if (i3 >= 8) {
                                    i3 = 8;
                                }
                                if (i2 >= i3) {
                                    break;
                                }
                                sb.append(Integer.toHexString(this.s.get(i2) & 255));
                                sb.append(" ");
                                i2++;
                            }
                            String str = "cr_MediaCodecEncoder";
                            Log.i(str, "spsData: " + sb.toString());
                            mediaCodec.releaseOutputBuffer(i, false);
                            i = mediaCodec.dequeueOutputBuffer(bufferInfo, j);
                        } else {
                            throw new IllegalStateException("Got null output buffer");
                        }
                    }
                } catch (IllegalStateException e) {
                    e = e;
                    Log.e("cr_MediaCodecEncoder", "Failed to dequeue output buffer", e);
                    return i;
                }
            }
            if (i >= 0) {
                ByteBuffer outputBuffer2 = super.getOutputBuffer(i);
                if (outputBuffer2 != null) {
                    outputBuffer2.position(bufferInfo.offset);
                    outputBuffer2.limit(bufferInfo.offset + bufferInfo.size);
                    boolean z = true;
                    if ((bufferInfo.flags & 1) == 0) {
                        z = false;
                    }
                    SparseArray sparseArray = this.r;
                    if (z && (byteBuffer = this.s) != null) {
                        byteBuffer.capacity();
                        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(this.s.capacity() + bufferInfo.size);
                        this.s.rewind();
                        allocateDirect2.put(this.s);
                        allocateDirect2.put(outputBuffer2);
                        allocateDirect2.rewind();
                        bufferInfo.offset = 0;
                        bufferInfo.size += this.s.capacity();
                        sparseArray.put(i, allocateDirect2);
                        return i;
                    }
                    sparseArray.put(i, outputBuffer2);
                    return i;
                }
                throw new IllegalStateException("Got null output buffer");
            }
            return i;
        } catch (IllegalStateException e2) {
            e = e2;
            i = -1;
        }
    }

    @Override // org.chromium.media.MediaCodecBridge
    public final ByteBuffer getOutputBuffer(int i) {
        return (ByteBuffer) this.r.get(i);
    }

    @Override // org.chromium.media.MediaCodecBridge
    public final void releaseOutputBuffer(int i, boolean z) {
        try {
            this.a.releaseOutputBuffer(i, z);
            this.r.remove(i);
        } catch (IllegalStateException e) {
            Log.e("cr_MediaCodecEncoder", "Failed to release output buffer", e);
        }
    }
}
