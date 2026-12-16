package com.motion.core.video.mediainfo;

import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Mp4Util {
    private static final int FULL_BOX_SIZE = 4;
    private static final String TAG = "Mp4Util";

    public static String getLivePhotoExtension(File file) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        try {
            String livePhotoExtension = getLivePhotoExtension(NioUtil.wrapFileChannel(fis));
            fis.close();
            return livePhotoExtension;
        } catch (Throwable th) {
            try {
                fis.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String getLivePhotoExtension(File file, long offset) throws IOException {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(Files.readAllBytes(file.toPath()));
        if (inputStream.available() == 0) {
            throw new IOException("Input stream is illegal.");
        }
        long skipNum = inputStream.skip(offset);
        if (skipNum != offset) {
            Log.w(TAG, "Skipped bytes not match. expected[" + offset + "], actual[" + skipNum + "]");
        }
        return getLivePhotoExtension(NioUtil.wrapByteArrayChannel(inputStream));
    }

    public static String getLivePhotoExtension(ByteArrayInputStream is) throws IOException {
        if (is == null || is.available() == 0) {
            throw new IOException("Input stream is illegal.");
        }
        return getLivePhotoExtension(NioUtil.wrapByteArrayChannel(is));
    }

    public static String getLivePhotoExtension(SeekableByteChannel input) throws IOException {
        try {
            Atom moovAtom = AtomParser.getMoov(input);
            if (moovAtom == null) {
                throw new IOException("Failed to find moov box.");
            }
            List<Atom> moovChildAtoms = AtomParser.getChildAtoms(input, moovAtom);
            Atom lpexAtom = AtomParser.findFirstAtom(Atom.TYPE_LPEX, moovChildAtoms);
            if (lpexAtom != null) {
                ByteBuffer lpexBuffer = AtomParser.fetchBox(input, lpexAtom);
                lpexBuffer.position(lpexAtom.getHeader().headerSize());
                String lpexCheckContent = NioUtil.readString(lpexBuffer, 18);
                if (StringUtil.isEmpty(lpexCheckContent)) {
                    throw new IOException("Failed to find lpex data.");
                }
                if (lpexCheckContent.equals("LivePhotoExtension")) {
                    return NioUtil.readString(lpexBuffer, lpexBuffer.remaining());
                }
            }
            NioUtil.closeQuietly(input);
            return null;
        } finally {
            NioUtil.closeQuietly(input);
        }
    }

    public static String getTitle(File file) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        try {
            String title = getTitle(new FileChannelWrapper(fis.getChannel()));
            fis.close();
            return title;
        } catch (Throwable th) {
            try {
                fis.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static String getTitle(SeekableByteChannel input) throws IOException {
        try {
            Atom moovAtom = AtomParser.getMoov(input);
            if (moovAtom == null) {
                throw new IOException("Failed to find moov box.");
            }
            List<Atom> moovChildAtoms = AtomParser.getChildAtoms(input, moovAtom);
            Atom titlAtom = AtomParser.findFirstAtom(Atom.TYPE_TITL, moovChildAtoms);
            if (titlAtom != null) {
                ByteBuffer titlBuffer = AtomParser.fetchBox(input, titlAtom);
                titlBuffer.position(titlAtom.getHeader().headerSize());
                return NioUtil.readString(titlBuffer, titlBuffer.remaining());
            }
            NioUtil.closeQuietly(input);
            return null;
        } finally {
            NioUtil.closeQuietly(input);
        }
    }

    public static long getCreationTime(File file) throws IOException {
        FileInputStream fis = new FileInputStream(file);
        try {
            long creationTime = getCreationTime(NioUtil.wrapFileChannel(fis));
            fis.close();
            return creationTime;
        } catch (Throwable th) {
            try {
                fis.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static long getCreationTime(SeekableByteChannel input) throws IOException {
        long creationTime;
        try {
            Atom moovAtom = AtomParser.getMoov(input);
            if (moovAtom == null) {
                throw new IOException("Failed to find moov box.");
            }
            ByteBuffer moovBuffer = AtomParser.fetchBox(input, moovAtom);
            int mvhdEndOffset = NioUtil.sundaySearchStrByStr(NioUtil.toArray(moovBuffer), NioUtil.getBytes(Atom.TYPE_MVHD));
            if (mvhdEndOffset < 0) {
                throw new IOException("Failed to find mvhd box.");
            }
            moovBuffer.position(mvhdEndOffset + 1);
            int version = Atom.parseFullAtomVersion(moovBuffer.getInt());
            if (version == 0) {
                creationTime = TimeUtil.fromMovTime(moovBuffer.getInt());
                TimeUtil.fromMovTime(moovBuffer.getInt());
            } else if (version == 1) {
                creationTime = TimeUtil.fromMovTime((int) moovBuffer.getLong());
                TimeUtil.fromMovTime((int) moovBuffer.getLong());
            } else {
                throw new IOException("Unsupported version");
            }
            return creationTime;
        } finally {
            NioUtil.closeQuietly(input);
        }
    }

    public static void modifyCreationTime(File file, long modifyTime) throws IOException {
        RandomAccessFile raf = new RandomAccessFile(file, "rw");
        try {
            modifyCreationTime(NioUtil.wrapFileChannel(raf), modifyTime);
            raf.close();
        } catch (Throwable th) {
            try {
                raf.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void modifyCreationTime(SeekableByteChannel input, long modifyTime) throws IOException {
        try {
            Atom moovAtom = AtomParser.getMoov(input);
            if (moovAtom == null) {
                throw new IOException("Failed to find moov box.");
            }
            ByteBuffer moovBuffer = AtomParser.fetchBox(input, moovAtom);
            int mvhdEndOffset = NioUtil.sundaySearchStrByStr(NioUtil.toArray(moovBuffer), NioUtil.getBytes(Atom.TYPE_MVHD));
            if (mvhdEndOffset < 0) {
                throw new IOException("Failed to find mvhd box.");
            }
            int mvhdEndOffset2 = mvhdEndOffset + 1;
            moovBuffer.position(mvhdEndOffset2);
            int version = Atom.parseFullAtomVersion(moovBuffer.getInt());
            ByteBuffer out = ByteBuffer.allocate(version == 0 ? 8 : 16);
            if (version == 0) {
                out.putInt(TimeUtil.toMovTime(modifyTime));
                out.putInt(TimeUtil.toMovTime(modifyTime));
            } else if (version == 1) {
                out.putLong(TimeUtil.toMovTime(modifyTime));
                out.putLong(TimeUtil.toMovTime(modifyTime));
            } else {
                throw new IOException("Unsupported version");
            }
            out.flip();
            input.position(moovAtom.getOffset() + mvhdEndOffset2 + 4);
            input.write(out);
        } finally {
            NioUtil.closeQuietly(input);
        }
    }
}
