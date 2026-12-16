package com.motion.core.video.mediainfo;

import com.motion.core.video.mediainfo.Atom;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class AtomParser {
    AtomParser() {
    }

    public static ByteBuffer fetchBox(SeekableByteChannel input, Atom atom) throws IOException {
        input.position(atom.getOffset());
        return NioUtil.fetchFromChannel(input, (int) atom.getHeader().getSize());
    }

    public static Atom getMoov(SeekableByteChannel input) throws IOException {
        List<Atom> rootAtoms = getRootAtoms(input);
        return findFirstAtom(Atom.TYPE_MOOV, rootAtoms);
    }

    @Deprecated
    public static Atom findFirstBox(SeekableByteChannel input, Atom atom, String path) throws IOException {
        List<Atom> result = findAllBox(input, atom, path);
        if (result != null && !result.isEmpty()) {
            return result.get(0);
        }
        return null;
    }

    @Deprecated
    public static List<Atom> findAllBox(SeekableByteChannel input, Atom atom, String path) throws IOException {
        List<String> paths = new ArrayList<>(Arrays.asList(StringUtil.splitC(path, '.')));
        List<Atom> result = new ArrayList<>();
        findBox(input, atom, paths, result);
        if (result.isEmpty()) {
            return null;
        }
        return result;
    }

    @Deprecated
    public static void findBox(SeekableByteChannel input, Atom atom, List<String> path, Collection<Atom> result) throws IOException {
        if (!path.isEmpty()) {
            String head = path.remove(0);
            List<Atom> atoms = getChildAtoms(input, atom);
            for (Atom candidate : atoms) {
                if (head == null || head.equals(candidate.getHeader().getFourcc())) {
                    findBox(input, candidate, path, result);
                }
            }
            path.add(0, head);
            return;
        }
        result.add(atom);
    }

    public static Atom findFirstAtom(String fourcc, List<Atom> atoms) throws IOException {
        for (Atom atom : atoms) {
            if (fourcc.equals(atom.getHeader().getFourcc())) {
                return atom;
            }
        }
        return null;
    }

    public static List<Atom> getRootAtoms(SeekableByteChannel input) throws IOException {
        return getAtoms(input, 0L, input.size());
    }

    public static List<Atom> getChildAtoms(SeekableByteChannel input, Atom parentAtom) throws IOException {
        long offset = parentAtom.getOffset() + parentAtom.getHeader().headerSize();
        return getAtoms(input, offset, parentAtom.getHeader().getBodySize());
    }

    public static List<Atom> getAtoms(SeekableByteChannel input, long offset, long length) throws IOException {
        long end = offset + length;
        input.position(offset);
        List<Atom> result = new ArrayList<>();
        long currOffset = offset;
        while (currOffset < end) {
            input.position(currOffset);
            Atom.Header atom = Atom.readAtomHeader(NioUtil.fetchFromChannel(input, 16));
            if (atom == null) {
                break;
            }
            result.add(new Atom(atom, currOffset));
            currOffset += atom.getSize();
        }
        return result;
    }
}
