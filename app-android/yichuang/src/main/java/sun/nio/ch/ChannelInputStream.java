package sun.nio.ch;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.IllegalBlockingModeException;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.SelectableChannel;
import java.util.Objects;
import java.util.zip.ZipUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ChannelInputStream extends InputStream {
    protected final ReadableByteChannel ch;
    private ByteBuffer bb = null;
    private byte[] bs = null;
    private byte[] b1 = null;

    /* JADX WARN: Multi-variable type inference failed */
    public static int read(ReadableByteChannel readableByteChannel, ByteBuffer bb, boolean block) throws IOException {
        int n;
        if (readableByteChannel instanceof SelectableChannel) {
            SelectableChannel sc = (SelectableChannel) readableByteChannel;
            synchronized (sc.blockingLock()) {
                boolean bm = sc.isBlocking();
                if (!bm) {
                    throw new IllegalBlockingModeException();
                }
                if (bm != block) {
                    sc.configureBlocking(block);
                }
                n = readableByteChannel.read(bb);
                if (bm != block) {
                    sc.configureBlocking(bm);
                }
            }
            return n;
        }
        return readableByteChannel.read(bb);
    }

    public ChannelInputStream(ReadableByteChannel ch) {
        this.ch = ch;
    }

    @Override // java.io.InputStream
    public synchronized int read() throws IOException {
        if (this.b1 == null) {
            this.b1 = new byte[1];
        }
        int n = read(this.b1);
        if (n != 1) {
            return -1;
        }
        return this.b1[0] & Character.DIRECTIONALITY_UNDEFINED;
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bs, int off, int len) throws IOException {
        ByteBuffer bb;
        Objects.checkFromIndexSize(off, len, bs.length);
        if (len == 0) {
            return 0;
        }
        if (this.bs == bs) {
            bb = this.bb;
        } else {
            bb = ByteBuffer.wrap(bs);
        }
        bb.limit(Math.min(off + len, bb.capacity()));
        bb.position(off);
        this.bb = bb;
        this.bs = bs;
        return read(bb);
    }

    protected int read(ByteBuffer bb) throws IOException {
        return read(this.ch, bb, true);
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.ch instanceof SeekableByteChannel) {
            SeekableByteChannel sbc = (SeekableByteChannel) this.ch;
            long rem = Math.max(0L, sbc.size() - sbc.position());
            if (rem > ZipUtils.UPPER_UNIXTIME_BOUND) {
                return Integer.MAX_VALUE;
            }
            return (int) rem;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public synchronized long skip(long n) throws IOException {
        long newPos;
        if (this.ch instanceof SeekableByteChannel) {
            SeekableByteChannel sbc = (SeekableByteChannel) this.ch;
            long pos = sbc.position();
            if (n > 0) {
                newPos = pos + n;
                long size = sbc.size();
                if (newPos < 0 || newPos > size) {
                    newPos = size;
                }
            } else {
                long newPos2 = pos + n;
                newPos = Long.max(newPos2, 0L);
            }
            sbc.position(newPos);
            return newPos - pos;
        }
        return super.skip(n);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.ch.close();
    }
}
