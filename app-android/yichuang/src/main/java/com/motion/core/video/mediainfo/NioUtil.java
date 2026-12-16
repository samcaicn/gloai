package com.motion.core.video.mediainfo;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class NioUtil {
    public static FileChannelWrapper wrapFileChannel(FileInputStream fis) throws IOException {
        return new FileChannelWrapper(fis.getChannel());
    }

    public static FileChannelWrapper wrapFileChannel(RandomAccessFile raf) throws IOException {
        return new FileChannelWrapper(raf.getChannel());
    }

    public static ByteArrayChannelWrapper wrapByteArrayChannel(ByteArrayInputStream bis) throws IOException {
        return new ByteArrayChannelWrapper(bis);
    }

    public static String stringFromBytes(byte[] bytes) {
        return new String(bytes, StandardCharsets.ISO_8859_1);
    }

    public static byte[] getBytes(String fourcc) {
        if (fourcc == null) {
            return null;
        }
        return fourcc.getBytes(StandardCharsets.ISO_8859_1);
    }

    public static byte[] toArray(ByteBuffer buffer) {
        byte[] result = new byte[buffer.remaining()];
        buffer.duplicate().get(result);
        return result;
    }

    public static ByteBuffer read(ByteBuffer buffer, int count) {
        ByteBuffer slice = buffer.duplicate();
        int limit = buffer.position() + count;
        slice.limit(limit);
        buffer.position(limit);
        return slice;
    }

    public static String readString(ByteBuffer buffer, int len) {
        return stringFromBytes(toArray(read(buffer, len)));
    }

    public static ByteBuffer from(ByteBuffer buffer, int offset) {
        ByteBuffer dup = buffer.duplicate();
        dup.position(dup.position() + offset);
        return dup;
    }

    public static int skip(ByteBuffer buffer, int count) {
        int toSkip = Math.min(buffer.remaining(), count);
        buffer.position(buffer.position() + toSkip);
        return toSkip;
    }

    public static long unsignedInt(int signed) {
        return signed & 4294967295L;
    }

    public static ByteBuffer fetchFromChannel(ReadableByteChannel ch, int size) throws IOException {
        ByteBuffer buf = ByteBuffer.allocate(size);
        readFromChannel(ch, buf);
        buf.flip();
        return buf;
    }

    public static int readFromChannel(ReadableByteChannel channel, ByteBuffer buffer) throws IOException {
        int rem = buffer.position();
        while (channel.read(buffer) != -1 && buffer.hasRemaining()) {
        }
        return buffer.position() - rem;
    }

    public static int sundaySearchStrByStr(byte[] charTotal, byte[] charSearch) {
        int totalIndex = 0;
        int searchIndex = 0;
        while (searchIndex < charSearch.length && totalIndex < charTotal.length) {
            if (charSearch[searchIndex] == charTotal[totalIndex]) {
                if (searchIndex + 1 != charSearch.length) {
                    searchIndex++;
                    totalIndex++;
                } else {
                    int finalSuccessIndex = totalIndex;
                    return finalSuccessIndex;
                }
            } else {
                int num = (charSearch.length - searchIndex) + totalIndex;
                int index = -1;
                if (num >= charTotal.length) {
                    return -1;
                }
                int i = 0;
                while (true) {
                    if (i >= charSearch.length) {
                        break;
                    }
                    if (charTotal[num] != charSearch[i]) {
                        i++;
                    } else {
                        index = i;
                        break;
                    }
                }
                if (index != -1) {
                    totalIndex = num - index;
                    searchIndex = 0;
                } else {
                    totalIndex = num + 1;
                    searchIndex = 0;
                }
            }
            if (totalIndex >= charTotal.length) {
                return -1;
            }
        }
        return -1;
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }
}
