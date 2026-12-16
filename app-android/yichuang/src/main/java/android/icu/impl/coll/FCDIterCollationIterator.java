package android.icu.impl.coll;

import android.icu.impl.Normalizer2Impl;
import android.icu.text.UCharacterIterator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class FCDIterCollationIterator extends IterCollationIterator {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int limit;
    private final Normalizer2Impl nfcImpl;
    private StringBuilder normalized;
    private int pos;
    private StringBuilder s;
    private int start;
    private State state;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public enum State {
        ITER_CHECK_FWD,
        ITER_CHECK_BWD,
        ITER_IN_FCD_SEGMENT,
        IN_NORM_ITER_AT_LIMIT,
        IN_NORM_ITER_AT_START
    }

    public FCDIterCollationIterator(CollationData data, boolean numeric, UCharacterIterator ui, int startIndex) {
        super(data, numeric, ui);
        this.state = State.ITER_CHECK_FWD;
        this.start = startIndex;
        this.nfcImpl = data.nfcImpl;
    }

    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    public void resetToOffset(int newOffset) {
        super.resetToOffset(newOffset);
        this.start = newOffset;
        this.state = State.ITER_CHECK_FWD;
    }

    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    public int getOffset() {
        if (this.state.compareTo(State.ITER_CHECK_BWD) <= 0) {
            return this.iter.getIndex();
        }
        if (this.state == State.ITER_IN_FCD_SEGMENT) {
            return this.pos;
        }
        if (this.pos == 0) {
            return this.start;
        }
        return this.limit;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0039, code lost:
    
        if (isLeadSurrogate(r0) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x003b, code lost:
    
        r1 = r4.iter.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (isTrailSurrogate(r1) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x004d, code lost:
    
        return java.lang.Character.toCodePoint((char) r0, (char) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x004e, code lost:
    
        if (r1 < 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0050, code lost:
    
        r4.iter.previous();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0055, code lost:
    
        return r0;
     */
    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int nextCodePoint() {
        /*
            r4 = this;
        L1:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_CHECK_FWD
            if (r0 != r1) goto L56
            android.icu.text.UCharacterIterator r0 = r4.iter
            int r0 = r0.next()
            if (r0 >= 0) goto L10
            return r0
        L10:
            boolean r1 = android.icu.impl.coll.CollationFCD.hasTccc(r0)
            if (r1 == 0) goto L35
            boolean r1 = android.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel(r0)
            if (r1 != 0) goto L28
            android.icu.text.UCharacterIterator r1 = r4.iter
            int r1 = r1.current()
            boolean r1 = android.icu.impl.coll.CollationFCD.hasLccc(r1)
            if (r1 == 0) goto L35
        L28:
            android.icu.text.UCharacterIterator r1 = r4.iter
            r1.previous()
            boolean r1 = r4.nextSegment()
            if (r1 != 0) goto L1
            r1 = -1
            return r1
        L35:
            boolean r1 = isLeadSurrogate(r0)
            if (r1 == 0) goto L55
            android.icu.text.UCharacterIterator r1 = r4.iter
            int r1 = r1.next()
            boolean r2 = isTrailSurrogate(r1)
            if (r2 == 0) goto L4e
            char r2 = (char) r0
            char r3 = (char) r1
            int r2 = java.lang.Character.toCodePoint(r2, r3)
            return r2
        L4e:
            if (r1 < 0) goto L55
            android.icu.text.UCharacterIterator r2 = r4.iter
            r2.previous()
        L55:
            return r0
        L56:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            if (r0 != r1) goto L73
            int r0 = r4.pos
            int r1 = r4.limit
            if (r0 == r1) goto L73
            android.icu.text.UCharacterIterator r0 = r4.iter
            int r0 = r0.nextCodePoint()
            int r1 = r4.pos
            int r2 = java.lang.Character.charCount(r0)
            int r1 = r1 + r2
            r4.pos = r1
            return r0
        L73:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_LIMIT
            int r0 = r0.compareTo(r1)
            if (r0 < 0) goto L99
            int r0 = r4.pos
            java.lang.StringBuilder r1 = r4.normalized
            int r1 = r1.length()
            if (r0 == r1) goto L99
            java.lang.StringBuilder r0 = r4.normalized
            int r1 = r4.pos
            int r0 = r0.codePointAt(r1)
            int r1 = r4.pos
            int r2 = java.lang.Character.charCount(r0)
            int r1 = r1 + r2
            r4.pos = r1
            return r0
        L99:
            r4.switchToForward()
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.FCDIterCollationIterator.nextCodePoint():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x006b, code lost:
    
        return r0;
     */
    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int previousCodePoint() {
        /*
            r4 = this;
        L1:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_CHECK_BWD
            if (r0 != r1) goto L6c
            android.icu.text.UCharacterIterator r0 = r4.iter
            int r0 = r0.previous()
            r1 = -1
            if (r0 >= 0) goto L1a
            r2 = 0
            r4.pos = r2
            r4.start = r2
            android.icu.impl.coll.FCDIterCollationIterator$State r2 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            r4.state = r2
            return r1
        L1a:
            boolean r2 = android.icu.impl.coll.CollationFCD.hasLccc(r0)
            if (r2 == 0) goto L6b
            r2 = -1
            boolean r3 = android.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel(r0)
            if (r3 != 0) goto L58
            android.icu.text.UCharacterIterator r3 = r4.iter
            int r3 = r3.previous()
            r2 = r3
            boolean r3 = android.icu.impl.coll.CollationFCD.hasTccc(r3)
            if (r3 == 0) goto L35
            goto L58
        L35:
            boolean r1 = isTrailSurrogate(r0)
            if (r1 == 0) goto L50
            if (r2 >= 0) goto L43
            android.icu.text.UCharacterIterator r1 = r4.iter
            int r2 = r1.previous()
        L43:
            boolean r1 = isLeadSurrogate(r2)
            if (r1 == 0) goto L50
            char r1 = (char) r2
            char r3 = (char) r0
            int r1 = java.lang.Character.toCodePoint(r1, r3)
            return r1
        L50:
            if (r2 < 0) goto L6b
            android.icu.text.UCharacterIterator r1 = r4.iter
            r1.next()
            goto L6b
        L58:
            android.icu.text.UCharacterIterator r3 = r4.iter
            r3.next()
            if (r2 < 0) goto L64
            android.icu.text.UCharacterIterator r3 = r4.iter
            r3.next()
        L64:
            boolean r3 = r4.previousSegment()
            if (r3 != 0) goto L1
            return r1
        L6b:
            return r0
        L6c:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            if (r0 != r1) goto L89
            int r0 = r4.pos
            int r1 = r4.start
            if (r0 == r1) goto L89
            android.icu.text.UCharacterIterator r0 = r4.iter
            int r0 = r0.previousCodePoint()
            int r1 = r4.pos
            int r2 = java.lang.Character.charCount(r0)
            int r1 = r1 - r2
            r4.pos = r1
            return r0
        L89:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r4.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_LIMIT
            int r0 = r0.compareTo(r1)
            if (r0 < 0) goto La9
            int r0 = r4.pos
            if (r0 == 0) goto La9
            java.lang.StringBuilder r0 = r4.normalized
            int r1 = r4.pos
            int r0 = r0.codePointBefore(r1)
            int r1 = r4.pos
            int r2 = java.lang.Character.charCount(r0)
            int r1 = r1 - r2
            r4.pos = r1
            return r0
        La9:
            r4.switchToBackward()
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.FCDIterCollationIterator.previousCodePoint():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0081, code lost:
    
        return makeCodePointAndCE32Pair(r0, r3.trie.getFromU16SingleLead((char) r0));
     */
    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected long handleNextCE32() {
        /*
            r3 = this;
        L1:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r3.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_CHECK_FWD
            if (r0 != r1) goto L3c
            android.icu.text.UCharacterIterator r0 = r3.iter
            int r0 = r0.next()
            if (r0 >= 0) goto L15
            r1 = -4294967104(0xffffffff000000c0, double:NaN)
            return r1
        L15:
            boolean r1 = android.icu.impl.coll.CollationFCD.hasTccc(r0)
            if (r1 == 0) goto L76
            boolean r1 = android.icu.impl.coll.CollationFCD.maybeTibetanCompositeVowel(r0)
            if (r1 != 0) goto L2d
            android.icu.text.UCharacterIterator r1 = r3.iter
            int r1 = r1.current()
            boolean r1 = android.icu.impl.coll.CollationFCD.hasLccc(r1)
            if (r1 == 0) goto L76
        L2d:
            android.icu.text.UCharacterIterator r1 = r3.iter
            r1.previous()
            boolean r1 = r3.nextSegment()
            if (r1 != 0) goto L1
            r0 = -1
            r1 = 192(0xc0, double:9.5E-322)
            return r1
        L3c:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r3.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            if (r0 != r1) goto L55
            int r0 = r3.pos
            int r1 = r3.limit
            if (r0 == r1) goto L55
            android.icu.text.UCharacterIterator r0 = r3.iter
            int r0 = r0.next()
            int r1 = r3.pos
            int r1 = r1 + 1
            r3.pos = r1
            goto L76
        L55:
            android.icu.impl.coll.FCDIterCollationIterator$State r0 = r3.state
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_LIMIT
            int r0 = r0.compareTo(r1)
            if (r0 < 0) goto L82
            int r0 = r3.pos
            java.lang.StringBuilder r1 = r3.normalized
            int r1 = r1.length()
            if (r0 == r1) goto L82
            java.lang.StringBuilder r0 = r3.normalized
            int r1 = r3.pos
            int r2 = r1 + 1
            r3.pos = r2
            char r0 = r0.charAt(r1)
        L76:
            android.icu.impl.Trie2_32 r1 = r3.trie
            char r2 = (char) r0
            int r1 = r1.getFromU16SingleLead(r2)
            long r1 = r3.makeCodePointAndCE32Pair(r0, r1)
            return r1
        L82:
            r3.switchToForward()
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.FCDIterCollationIterator.handleNextCE32():long");
    }

    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    protected char handleGetTrailSurrogate() {
        if (this.state.compareTo(State.ITER_IN_FCD_SEGMENT) <= 0) {
            int trail = this.iter.next();
            if (isTrailSurrogate(trail)) {
                if (this.state == State.ITER_IN_FCD_SEGMENT) {
                    this.pos++;
                }
            } else if (trail >= 0) {
                this.iter.previous();
            }
            return (char) trail;
        }
        char trail2 = this.normalized.charAt(this.pos);
        if (Character.isLowSurrogate(trail2)) {
            this.pos++;
        }
        return trail2;
    }

    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    protected void forwardNumCodePoints(int num) {
        while (num > 0 && nextCodePoint() >= 0) {
            num--;
        }
    }

    @Override // android.icu.impl.coll.IterCollationIterator, android.icu.impl.coll.CollationIterator
    protected void backwardNumCodePoints(int num) {
        while (num > 0 && previousCodePoint() >= 0) {
            num--;
        }
    }

    private void switchToForward() {
        if (this.state == State.ITER_CHECK_BWD) {
            int index = this.iter.getIndex();
            this.pos = index;
            this.start = index;
            if (this.pos == this.limit) {
                this.state = State.ITER_CHECK_FWD;
                return;
            } else {
                this.state = State.ITER_IN_FCD_SEGMENT;
                return;
            }
        }
        if (this.state != State.ITER_IN_FCD_SEGMENT) {
            if (this.state == State.IN_NORM_ITER_AT_START) {
                this.iter.moveIndex(this.limit - this.start);
            }
            this.start = this.limit;
        }
        this.state = State.ITER_CHECK_FWD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        r2 = r8.iter.nextCodePoint();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        if (r2 >= 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r8.nfcImpl.getFCD16(r2) > 255) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
    
        r8.s.appendCodePoint(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        r8.iter.previousCodePoint();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        normalize(r8.s);
        r8.start = r8.pos;
        r8.limit = r8.pos + r8.s.length();
        r8.state = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_LIMIT;
        r8.pos = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean nextSegment() {
        /*
            r8 = this;
            android.icu.text.UCharacterIterator r0 = r8.iter
            int r0 = r0.getIndex()
            r8.pos = r0
            java.lang.StringBuilder r0 = r8.s
            r1 = 0
            if (r0 != 0) goto L16
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r8.s = r0
            goto L1b
        L16:
            java.lang.StringBuilder r0 = r8.s
            r0.setLength(r1)
        L1b:
            r0 = 0
        L1c:
            android.icu.text.UCharacterIterator r2 = r8.iter
            int r2 = r2.nextCodePoint()
            r3 = 1
            if (r2 >= 0) goto L26
            goto L8c
        L26:
            android.icu.impl.Normalizer2Impl r4 = r8.nfcImpl
            int r4 = r4.getFCD16(r2)
            int r5 = r4 >> 8
            if (r5 != 0) goto L3e
            java.lang.StringBuilder r6 = r8.s
            int r6 = r6.length()
            if (r6 == 0) goto L3e
            android.icu.text.UCharacterIterator r1 = r8.iter
            r1.previousCodePoint()
            goto L8c
        L3e:
            java.lang.StringBuilder r6 = r8.s
            r6.appendCodePoint(r2)
            if (r5 == 0) goto L87
            if (r0 > r5) goto L4d
            boolean r6 = android.icu.impl.coll.CollationFCD.isFCD16OfTibetanCompositeVowel(r4)
            if (r6 == 0) goto L87
        L4d:
            android.icu.text.UCharacterIterator r6 = r8.iter
            int r2 = r6.nextCodePoint()
            if (r2 >= 0) goto L56
            goto L66
        L56:
            android.icu.impl.Normalizer2Impl r6 = r8.nfcImpl
            int r6 = r6.getFCD16(r2)
            r7 = 255(0xff, float:3.57E-43)
            if (r6 > r7) goto L81
            android.icu.text.UCharacterIterator r6 = r8.iter
            r6.previousCodePoint()
        L66:
            java.lang.StringBuilder r6 = r8.s
            r8.normalize(r6)
            int r6 = r8.pos
            r8.start = r6
            int r6 = r8.pos
            java.lang.StringBuilder r7 = r8.s
            int r7 = r7.length()
            int r6 = r6 + r7
            r8.limit = r6
            android.icu.impl.coll.FCDIterCollationIterator$State r6 = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_LIMIT
            r8.state = r6
            r8.pos = r1
            return r3
        L81:
            java.lang.StringBuilder r6 = r8.s
            r6.appendCodePoint(r2)
            goto L4d
        L87:
            r0 = r4 & 255(0xff, float:3.57E-43)
            if (r0 != 0) goto La9
        L8c:
            int r1 = r8.pos
            java.lang.StringBuilder r2 = r8.s
            int r2 = r2.length()
            int r1 = r1 + r2
            r8.limit = r1
            android.icu.text.UCharacterIterator r1 = r8.iter
            java.lang.StringBuilder r2 = r8.s
            int r2 = r2.length()
            int r2 = -r2
            r1.moveIndex(r2)
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            r8.state = r1
            return r3
        La9:
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.FCDIterCollationIterator.nextSegment():boolean");
    }

    private void switchToBackward() {
        if (this.state == State.ITER_CHECK_FWD) {
            int index = this.iter.getIndex();
            this.pos = index;
            this.limit = index;
            if (this.pos == this.start) {
                this.state = State.ITER_CHECK_BWD;
                return;
            } else {
                this.state = State.ITER_IN_FCD_SEGMENT;
                return;
            }
        }
        if (this.state != State.ITER_IN_FCD_SEGMENT) {
            if (this.state == State.IN_NORM_ITER_AT_LIMIT) {
                this.iter.moveIndex(this.start - this.limit);
            }
            this.limit = this.start;
        }
        this.state = State.ITER_CHECK_BWD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r3 <= 255) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        r1 = r7.iter.previousCodePoint();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r1 >= 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005d, code lost:
    
        r3 = r7.nfcImpl.getFCD16(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0063, code lost:
    
        if (r3 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        r7.s.appendCodePoint(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        r7.iter.nextCodePoint();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        r7.s.reverse();
        normalize(r7.s);
        r7.limit = r7.pos;
        r7.start = r7.pos - r7.s.length();
        r7.state = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_START;
        r7.pos = r7.normalized.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean previousSegment() {
        /*
            r7 = this;
            android.icu.text.UCharacterIterator r0 = r7.iter
            int r0 = r0.getIndex()
            r7.pos = r0
            java.lang.StringBuilder r0 = r7.s
            if (r0 != 0) goto L15
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r7.s = r0
            goto L1b
        L15:
            java.lang.StringBuilder r0 = r7.s
            r1 = 0
            r0.setLength(r1)
        L1b:
            r0 = 0
        L1c:
            android.icu.text.UCharacterIterator r1 = r7.iter
            int r1 = r1.previousCodePoint()
            r2 = 1
            if (r1 >= 0) goto L27
            goto L9c
        L27:
            android.icu.impl.Normalizer2Impl r3 = r7.nfcImpl
            int r3 = r3.getFCD16(r1)
            r4 = r3 & 255(0xff, float:3.57E-43)
            if (r4 != 0) goto L3f
            java.lang.StringBuilder r5 = r7.s
            int r5 = r5.length()
            if (r5 == 0) goto L3f
            android.icu.text.UCharacterIterator r5 = r7.iter
            r5.nextCodePoint()
            goto L9c
        L3f:
            java.lang.StringBuilder r5 = r7.s
            r5.appendCodePoint(r1)
            if (r4 == 0) goto L97
            if (r0 == 0) goto L4a
            if (r4 > r0) goto L50
        L4a:
            boolean r5 = android.icu.impl.coll.CollationFCD.isFCD16OfTibetanCompositeVowel(r3)
            if (r5 == 0) goto L97
        L50:
            r5 = 255(0xff, float:3.57E-43)
            if (r3 <= r5) goto L71
            android.icu.text.UCharacterIterator r5 = r7.iter
            int r1 = r5.previousCodePoint()
            if (r1 >= 0) goto L5d
            goto L71
        L5d:
            android.icu.impl.Normalizer2Impl r5 = r7.nfcImpl
            int r3 = r5.getFCD16(r1)
            if (r3 != 0) goto L6b
            android.icu.text.UCharacterIterator r5 = r7.iter
            r5.nextCodePoint()
            goto L71
        L6b:
            java.lang.StringBuilder r5 = r7.s
            r5.appendCodePoint(r1)
            goto L50
        L71:
            java.lang.StringBuilder r5 = r7.s
            r5.reverse()
            java.lang.StringBuilder r5 = r7.s
            r7.normalize(r5)
            int r5 = r7.pos
            r7.limit = r5
            int r5 = r7.pos
            java.lang.StringBuilder r6 = r7.s
            int r6 = r6.length()
            int r5 = r5 - r6
            r7.start = r5
            android.icu.impl.coll.FCDIterCollationIterator$State r5 = android.icu.impl.coll.FCDIterCollationIterator.State.IN_NORM_ITER_AT_START
            r7.state = r5
            java.lang.StringBuilder r5 = r7.normalized
            int r5 = r5.length()
            r7.pos = r5
            return r2
        L97:
            int r0 = r3 >> 8
            if (r0 != 0) goto Lb8
        L9c:
            int r1 = r7.pos
            java.lang.StringBuilder r3 = r7.s
            int r3 = r3.length()
            int r1 = r1 - r3
            r7.start = r1
            android.icu.text.UCharacterIterator r1 = r7.iter
            java.lang.StringBuilder r3 = r7.s
            int r3 = r3.length()
            r1.moveIndex(r3)
            android.icu.impl.coll.FCDIterCollationIterator$State r1 = android.icu.impl.coll.FCDIterCollationIterator.State.ITER_IN_FCD_SEGMENT
            r7.state = r1
            return r2
        Lb8:
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.impl.coll.FCDIterCollationIterator.previousSegment():boolean");
    }

    private void normalize(CharSequence s) {
        if (this.normalized == null) {
            this.normalized = new StringBuilder();
        }
        this.nfcImpl.decompose(s, this.normalized);
    }
}
