package sun.net.www;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.StringJoiner;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class MessageHeader {
    private String[] keys;
    private int nkeys;
    private String[] values;

    public MessageHeader() {
        grow();
    }

    public MessageHeader(InputStream is) throws IOException {
        parseHeader(is);
    }

    public synchronized String getHeaderNamesInList() {
        StringJoiner joiner;
        joiner = new StringJoiner(",");
        for (int i = 0; i < this.nkeys; i++) {
            joiner.add(this.keys[i]);
        }
        return joiner.toString();
    }

    public synchronized void reset() {
        this.keys = null;
        this.values = null;
        this.nkeys = 0;
        grow();
    }

    public synchronized String findValue(String k) {
        if (k == null) {
            int i = this.nkeys;
            do {
                i--;
                if (i >= 0) {
                }
            } while (this.keys[i] != null);
            return this.values[i];
        }
        int i2 = this.nkeys;
        do {
            i2--;
            if (i2 >= 0) {
            }
        } while (!k.equalsIgnoreCase(this.keys[i2]));
        return this.values[i2];
        return null;
    }

    public synchronized int getKey(String k) {
        int i = this.nkeys;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.keys[i] == k || (k != null && k.equalsIgnoreCase(this.keys[i]))) {
                break;
            }
        }
        return i;
    }

    public synchronized String getKey(int n) {
        if (n >= 0) {
            if (n < this.nkeys) {
                return this.keys[n];
            }
        }
        return null;
    }

    public synchronized String getValue(int n) {
        if (n >= 0) {
            if (n < this.nkeys) {
                return this.values[n];
            }
        }
        return null;
    }

    public synchronized String findNextValue(String k, String v) {
        boolean foundV = false;
        if (k == null) {
            int i = this.nkeys;
            while (true) {
                i--;
                if (i < 0) {
                    break;
                }
                if (this.keys[i] == null) {
                    if (foundV) {
                        return this.values[i];
                    }
                    if (this.values[i] == v) {
                        foundV = true;
                    }
                }
            }
        } else {
            int i2 = this.nkeys;
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                if (k.equalsIgnoreCase(this.keys[i2])) {
                    if (foundV) {
                        return this.values[i2];
                    }
                    if (this.values[i2] == v) {
                        foundV = true;
                    }
                }
            }
        }
        return null;
    }

    public boolean filterNTLMResponses(String k) {
        boolean found = false;
        int i = 0;
        while (true) {
            if (i >= this.nkeys) {
                break;
            }
            if (!k.equalsIgnoreCase(this.keys[i]) || this.values[i] == null || this.values[i].length() <= 5 || !this.values[i].substring(0, 5).equalsIgnoreCase("NTLM ")) {
                i++;
            } else {
                found = true;
                break;
            }
        }
        if (found) {
            int j = 0;
            for (int i2 = 0; i2 < this.nkeys; i2++) {
                if (!k.equalsIgnoreCase(this.keys[i2]) || (!"Negotiate".equalsIgnoreCase(this.values[i2]) && !"Kerberos".equalsIgnoreCase(this.values[i2]))) {
                    if (i2 != j) {
                        this.keys[j] = this.keys[i2];
                        this.values[j] = this.values[i2];
                    }
                    j++;
                }
            }
            int i3 = this.nkeys;
            if (j != i3) {
                this.nkeys = j;
                return true;
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    class HeaderIterator implements Iterator<String> {
        String key;
        Object lock;
        int index = 0;
        int next = -1;
        boolean haveNext = false;

        public HeaderIterator(String k, Object lock) {
            this.key = k;
            this.lock = lock;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            synchronized (this.lock) {
                if (this.haveNext) {
                    return true;
                }
                while (this.index < MessageHeader.this.nkeys) {
                    if (this.key.equalsIgnoreCase(MessageHeader.this.keys[this.index])) {
                        this.haveNext = true;
                        int i = this.index;
                        this.index = i + 1;
                        this.next = i;
                        return true;
                    }
                    this.index++;
                }
                return false;
            }
        }

        @Override // java.util.Iterator
        public String next() {
            synchronized (this.lock) {
                if (this.haveNext) {
                    this.haveNext = false;
                    return MessageHeader.this.values[this.next];
                }
                if (hasNext()) {
                    return next();
                }
                throw new NoSuchElementException("No more elements");
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove not allowed");
        }
    }

    public Iterator<String> multiValueIterator(String k) {
        return new HeaderIterator(k, this);
    }

    public synchronized Map<String, List<String>> getHeaders() {
        return getHeaders(null);
    }

    public synchronized Map<String, List<String>> getHeaders(String[] excludeList) {
        return filterAndAddHeaders(excludeList, null);
    }

    public synchronized Map<String, List<String>> filterAndAddHeaders(String[] excludeList, Map<String, List<String>> include) {
        Map<String, List<String>> m;
        boolean skipIt = false;
        m = new HashMap<>();
        int i = this.nkeys;
        while (true) {
            i--;
            if (i < 0) {
                break;
            }
            if (excludeList != null) {
                int j = 0;
                while (true) {
                    if (j >= excludeList.length) {
                        break;
                    }
                    if (excludeList[j] == null || !excludeList[j].equalsIgnoreCase(this.keys[i])) {
                        j++;
                    } else {
                        skipIt = true;
                        break;
                    }
                }
            }
            if (!skipIt) {
                List<String> l = m.get(this.keys[i]);
                if (l == null) {
                    l = new ArrayList<>();
                    m.put(this.keys[i], l);
                }
                l.add(this.values[i]);
            } else {
                skipIt = false;
            }
        }
        if (include != null) {
            for (Map.Entry<String, List<String>> entry : include.entrySet()) {
                List<String> l2 = m.get(entry.getKey());
                if (l2 == null) {
                    l2 = new ArrayList<>();
                    m.put(entry.getKey(), l2);
                }
                l2.addAll(entry.getValue());
            }
        }
        for (String key : m.keySet()) {
            m.put(key, Collections.unmodifiableList(m.get(key)));
        }
        return Collections.unmodifiableMap(m);
    }

    public synchronized void print(PrintStream p) {
        for (int i = 0; i < this.nkeys; i++) {
            if (this.keys[i] != null) {
                p.print(this.keys[i] + (this.values[i] != null ? ": " + this.values[i] : String.EMPTY) + "\r\n");
            }
        }
        p.print("\r\n");
        p.flush();
    }

    public synchronized void add(String k, String v) {
        grow();
        this.keys[this.nkeys] = k;
        this.values[this.nkeys] = v;
        this.nkeys++;
    }

    public synchronized void prepend(String k, String v) {
        grow();
        for (int i = this.nkeys; i > 0; i--) {
            this.keys[i] = this.keys[i - 1];
            this.values[i] = this.values[i - 1];
        }
        this.keys[0] = k;
        this.values[0] = v;
        this.nkeys++;
    }

    public synchronized void set(int i, String k, String v) {
        grow();
        if (i < 0) {
            return;
        }
        if (i >= this.nkeys) {
            add(k, v);
        } else {
            this.keys[i] = k;
            this.values[i] = v;
        }
    }

    private void grow() {
        if (this.keys == null || this.nkeys >= this.keys.length) {
            String[] nk = new String[this.nkeys + 4];
            String[] nv = new String[this.nkeys + 4];
            if (this.keys != null) {
                System.arraycopy(this.keys, 0, nk, 0, this.nkeys);
            }
            if (this.values != null) {
                System.arraycopy(this.values, 0, nv, 0, this.nkeys);
            }
            this.keys = nk;
            this.values = nv;
        }
    }

    public synchronized void remove(String k) {
        if (k == null) {
            for (int i = 0; i < this.nkeys; i++) {
                while (this.keys[i] == null && i < this.nkeys) {
                    for (int j = i; j < this.nkeys - 1; j++) {
                        this.keys[j] = this.keys[j + 1];
                        this.values[j] = this.values[j + 1];
                    }
                    int j2 = this.nkeys;
                    this.nkeys = j2 - 1;
                }
            }
        } else {
            for (int i2 = 0; i2 < this.nkeys; i2++) {
                while (k.equalsIgnoreCase(this.keys[i2]) && i2 < this.nkeys) {
                    for (int j3 = i2; j3 < this.nkeys - 1; j3++) {
                        this.keys[j3] = this.keys[j3 + 1];
                        this.values[j3] = this.values[j3 + 1];
                    }
                    int j4 = this.nkeys;
                    this.nkeys = j4 - 1;
                }
            }
        }
    }

    public synchronized void set(String k, String v) {
        int i = this.nkeys;
        do {
            i--;
            if (i < 0) {
                add(k, v);
                return;
            }
        } while (!k.equalsIgnoreCase(this.keys[i]));
        this.values[i] = v;
    }

    public synchronized void setIfNotSet(String k, String v) {
        if (findValue(k) == null) {
            add(k, v);
        }
    }

    public static String canonicalID(String id) {
        int c;
        if (id == null) {
            return String.EMPTY;
        }
        int st = 0;
        int len = id.length();
        boolean substr = false;
        while (st < len && ((c = id.charAt(st)) == 60 || c <= 32)) {
            st++;
            substr = true;
        }
        while (st < len) {
            int c2 = id.charAt(len - 1);
            if (c2 != 62 && c2 > 32) {
                break;
            }
            len--;
            substr = true;
        }
        return substr ? id.substring(st, len) : id;
    }

    public void parseHeader(InputStream is) throws IOException {
        synchronized (this) {
            this.nkeys = 0;
        }
        mergeHeader(is);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0029. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mergeHeader(java.io.InputStream r13) throws java.io.IOException {
        /*
            r12 = this;
            if (r13 != 0) goto L3
            return
        L3:
            r0 = 10
            char[] r1 = new char[r0]
            int r2 = r13.read()
        Lb:
            if (r2 == r0) goto La4
            r3 = 13
            if (r2 == r3) goto La4
            if (r2 < 0) goto La4
            r4 = 0
            r5 = -1
            r6 = 0
            r7 = 32
            if (r2 <= r7) goto L1c
            r8 = 1
            goto L1d
        L1c:
            r8 = r6
        L1d:
            int r9 = r4 + 1
            char r10 = (char) r2
            r1[r4] = r10
        L22:
            int r4 = r13.read()
            r10 = r4
            if (r4 < 0) goto L68
            switch(r10) {
                case 9: goto L51;
                case 10: goto L35;
                case 13: goto L35;
                case 32: goto L53;
                case 58: goto L2d;
                default: goto L2c;
            }
        L2c:
            goto L55
        L2d:
            if (r8 == 0) goto L32
            if (r9 <= 0) goto L32
            r5 = r9
        L32:
            r4 = 0
            r8 = r4
            goto L55
        L35:
            int r2 = r13.read()
            if (r10 != r3) goto L47
            if (r2 != r0) goto L47
            int r2 = r13.read()
            if (r2 != r3) goto L47
            int r2 = r13.read()
        L47:
            if (r2 == r0) goto L69
            if (r2 == r3) goto L69
            if (r2 <= r7) goto L4e
            goto L69
        L4e:
            r10 = 32
            goto L55
        L51:
            r10 = 32
        L53:
            r4 = 0
            r8 = r4
        L55:
            int r4 = r1.length
            if (r9 < r4) goto L61
            int r4 = r1.length
            int r4 = r4 * 2
            char[] r4 = new char[r4]
            java.lang.System.arraycopy(r1, r6, r4, r6, r9)
            r1 = r4
        L61:
            int r4 = r9 + 1
            char r11 = (char) r10
            r1[r9] = r11
            r9 = r4
            goto L22
        L68:
            r2 = -1
        L69:
            if (r9 <= 0) goto L74
            int r3 = r9 + (-1)
            char r3 = r1[r3]
            if (r3 > r7) goto L74
            int r9 = r9 + (-1)
            goto L69
        L74:
            if (r5 > 0) goto L79
            r3 = 0
            r4 = 0
            goto L91
        L79:
            java.lang.String r3 = java.lang.String.copyValueOf(r1, r6, r5)
            if (r5 >= r9) goto L87
            char r4 = r1[r5]
            r6 = 58
            if (r4 != r6) goto L87
            int r5 = r5 + 1
        L87:
            if (r5 >= r9) goto L90
            char r4 = r1[r5]
            if (r4 > r7) goto L90
            int r5 = r5 + 1
            goto L87
        L90:
            r4 = r5
        L91:
            if (r4 < r9) goto L99
            java.lang.String r5 = new java.lang.String
            r5.<init>()
            goto L9f
        L99:
            int r5 = r9 - r4
            java.lang.String r5 = java.lang.String.copyValueOf(r1, r4, r5)
        L9f:
            r12.add(r3, r5)
            goto Lb
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sun.net.www.MessageHeader.mergeHeader(java.io.InputStream):void");
    }

    public synchronized String toString() {
        String result;
        result = super.toString() + this.nkeys + " pairs: ";
        for (int i = 0; i < this.keys.length && i < this.nkeys; i++) {
            result = result + "{" + this.keys[i] + ": " + this.values[i] + "}";
        }
        return result;
    }
}
