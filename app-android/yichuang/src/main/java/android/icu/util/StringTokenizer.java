package android.icu.util;

import android.icu.text.UTF16;
import android.icu.text.UnicodeSet;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public final class StringTokenizer implements Enumeration<Object> {
    private static final UnicodeSet DEFAULT_DELIMITERS_ = new UnicodeSet(9, 10, 12, 13, 32, 32);
    private static final UnicodeSet EMPTY_DELIMITER_ = UnicodeSet.EMPTY;
    private static final int TOKEN_SIZE_ = 100;
    private boolean[] delims;
    private boolean m_coalesceDelimiters_;
    private UnicodeSet m_delimiters_;
    private int m_length_;
    private int m_nextOffset_;
    private boolean m_returnDelimiters_;
    private String m_source_;
    private int[] m_tokenLimit_;
    private int m_tokenOffset_;
    private int m_tokenSize_;
    private int[] m_tokenStart_;

    public StringTokenizer(String str, UnicodeSet delim, boolean returndelims) {
        this(str, delim, returndelims, false);
    }

    @Deprecated
    public StringTokenizer(String str, UnicodeSet delim, boolean returndelims, boolean coalescedelims) {
        this.m_source_ = str;
        this.m_length_ = str.length();
        if (delim == null) {
            this.m_delimiters_ = EMPTY_DELIMITER_;
        } else {
            this.m_delimiters_ = delim;
        }
        this.m_returnDelimiters_ = returndelims;
        this.m_coalesceDelimiters_ = coalescedelims;
        this.m_tokenOffset_ = -1;
        this.m_tokenSize_ = -1;
        if (this.m_length_ == 0) {
            this.m_nextOffset_ = -1;
            return;
        }
        this.m_nextOffset_ = 0;
        if (!returndelims) {
            this.m_nextOffset_ = getNextNonDelimiter(0);
        }
    }

    public StringTokenizer(String str, UnicodeSet delim) {
        this(str, delim, false, false);
    }

    public StringTokenizer(String str, String delim, boolean returndelims) {
        this(str, delim, returndelims, false);
    }

    @Deprecated
    public StringTokenizer(String str, String delim, boolean returndelims, boolean coalescedelims) {
        this.m_delimiters_ = EMPTY_DELIMITER_;
        if (delim != null && delim.length() > 0) {
            this.m_delimiters_ = new UnicodeSet();
            this.m_delimiters_.addAll(delim);
            checkDelimiters();
        }
        this.m_coalesceDelimiters_ = coalescedelims;
        this.m_source_ = str;
        this.m_length_ = str.length();
        this.m_returnDelimiters_ = returndelims;
        this.m_tokenOffset_ = -1;
        this.m_tokenSize_ = -1;
        if (this.m_length_ == 0) {
            this.m_nextOffset_ = -1;
            return;
        }
        this.m_nextOffset_ = 0;
        if (!returndelims) {
            this.m_nextOffset_ = getNextNonDelimiter(0);
        }
    }

    public StringTokenizer(String str, String delim) {
        this(str, delim, false, false);
    }

    public StringTokenizer(String str) {
        this(str, DEFAULT_DELIMITERS_, false, false);
    }

    public boolean hasMoreTokens() {
        return this.m_nextOffset_ >= 0;
    }

    public String nextToken() {
        String result;
        int tokenlimit;
        String result2;
        boolean contains = true;
        if (this.m_tokenOffset_ < 0) {
            if (this.m_nextOffset_ < 0) {
                throw new NoSuchElementException("No more tokens in String");
            }
            if (this.m_returnDelimiters_) {
                int c = UTF16.charAt(this.m_source_, this.m_nextOffset_);
                if (this.delims == null) {
                    contains = this.m_delimiters_.contains(c);
                } else if (c >= this.delims.length || !this.delims[c]) {
                    contains = false;
                }
                if (contains) {
                    if (this.m_coalesceDelimiters_) {
                        tokenlimit = getNextNonDelimiter(this.m_nextOffset_);
                    } else {
                        tokenlimit = this.m_nextOffset_ + UTF16.getCharCount(c);
                        if (tokenlimit == this.m_length_) {
                            tokenlimit = -1;
                        }
                    }
                } else {
                    tokenlimit = getNextDelimiter(this.m_nextOffset_);
                }
                if (tokenlimit < 0) {
                    result2 = this.m_source_.substring(this.m_nextOffset_);
                } else {
                    String result3 = this.m_source_;
                    result2 = result3.substring(this.m_nextOffset_, tokenlimit);
                }
                this.m_nextOffset_ = tokenlimit;
                return result2;
            }
            int tokenlimit2 = getNextDelimiter(this.m_nextOffset_);
            if (tokenlimit2 < 0) {
                String result4 = this.m_source_.substring(this.m_nextOffset_);
                this.m_nextOffset_ = tokenlimit2;
                return result4;
            }
            String result5 = this.m_source_;
            String result6 = result5.substring(this.m_nextOffset_, tokenlimit2);
            this.m_nextOffset_ = getNextNonDelimiter(tokenlimit2);
            return result6;
        }
        if (this.m_tokenOffset_ >= this.m_tokenSize_) {
            throw new NoSuchElementException("No more tokens in String");
        }
        if (this.m_tokenLimit_[this.m_tokenOffset_] >= 0) {
            result = this.m_source_.substring(this.m_tokenStart_[this.m_tokenOffset_], this.m_tokenLimit_[this.m_tokenOffset_]);
        } else {
            String result7 = this.m_source_;
            result = result7.substring(this.m_tokenStart_[this.m_tokenOffset_]);
        }
        this.m_tokenOffset_++;
        this.m_nextOffset_ = -1;
        if (this.m_tokenOffset_ < this.m_tokenSize_) {
            this.m_nextOffset_ = this.m_tokenStart_[this.m_tokenOffset_];
        }
        return result;
    }

    public String nextToken(String delim) {
        this.m_delimiters_ = EMPTY_DELIMITER_;
        if (delim != null && delim.length() > 0) {
            this.m_delimiters_ = new UnicodeSet();
            this.m_delimiters_.addAll(delim);
        }
        return nextToken(this.m_delimiters_);
    }

    public String nextToken(UnicodeSet delim) {
        this.m_delimiters_ = delim;
        checkDelimiters();
        this.m_tokenOffset_ = -1;
        this.m_tokenSize_ = -1;
        if (!this.m_returnDelimiters_) {
            this.m_nextOffset_ = getNextNonDelimiter(this.m_nextOffset_);
        }
        return nextToken();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return hasMoreTokens();
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        return nextToken();
    }

    public int countTokens() {
        boolean contains;
        int result = 0;
        if (hasMoreTokens()) {
            if (this.m_tokenOffset_ >= 0) {
                return this.m_tokenSize_ - this.m_tokenOffset_;
            }
            if (this.m_tokenStart_ == null) {
                this.m_tokenStart_ = new int[100];
                this.m_tokenLimit_ = new int[100];
            }
            do {
                if (this.m_tokenStart_.length == result) {
                    int[] temptokenindex = this.m_tokenStart_;
                    int[] temptokensize = this.m_tokenLimit_;
                    int originalsize = temptokenindex.length;
                    int newsize = originalsize + 100;
                    this.m_tokenStart_ = new int[newsize];
                    this.m_tokenLimit_ = new int[newsize];
                    System.arraycopy(temptokenindex, 0, this.m_tokenStart_, 0, originalsize);
                    System.arraycopy(temptokensize, 0, this.m_tokenLimit_, 0, originalsize);
                }
                this.m_tokenStart_[result] = this.m_nextOffset_;
                if (this.m_returnDelimiters_) {
                    int c = UTF16.charAt(this.m_source_, this.m_nextOffset_);
                    if (this.delims == null) {
                        contains = this.m_delimiters_.contains(c);
                    } else {
                        contains = c < this.delims.length && this.delims[c];
                    }
                    if (contains) {
                        if (this.m_coalesceDelimiters_) {
                            this.m_tokenLimit_[result] = getNextNonDelimiter(this.m_nextOffset_);
                        } else {
                            int p = this.m_nextOffset_ + 1;
                            if (p == this.m_length_) {
                                p = -1;
                            }
                            this.m_tokenLimit_[result] = p;
                        }
                    } else {
                        this.m_tokenLimit_[result] = getNextDelimiter(this.m_nextOffset_);
                    }
                    this.m_nextOffset_ = this.m_tokenLimit_[result];
                } else {
                    this.m_tokenLimit_[result] = getNextDelimiter(this.m_nextOffset_);
                    this.m_nextOffset_ = getNextNonDelimiter(this.m_tokenLimit_[result]);
                }
                result++;
            } while (this.m_nextOffset_ >= 0);
            this.m_tokenOffset_ = 0;
            this.m_tokenSize_ = result;
            this.m_nextOffset_ = this.m_tokenStart_[0];
        }
        return result;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r0 >= r3.m_length_) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        r1 = android.icu.text.UTF16.charAt(r3.m_source_, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (r1 >= r3.delims.length) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r3.delims[r1] == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0030, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        if (r0 < r3.m_length_) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        if (r3.delims == null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r3.m_delimiters_.contains(android.icu.text.UTF16.charAt(r3.m_source_, r0)) == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 < r3.m_length_) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getNextDelimiter(int r4) {
        /*
            r3 = this;
            if (r4 < 0) goto L3b
            r0 = r4
            r1 = 0
            boolean[] r2 = r3.delims
            if (r2 != 0) goto L1e
        L8:
            java.lang.String r2 = r3.m_source_
            int r1 = android.icu.text.UTF16.charAt(r2, r0)
            android.icu.text.UnicodeSet r2 = r3.m_delimiters_
            boolean r2 = r2.contains(r1)
            if (r2 == 0) goto L17
            goto L36
        L17:
            int r0 = r0 + 1
            int r2 = r3.m_length_
            if (r0 < r2) goto L8
            goto L36
        L1e:
            java.lang.String r2 = r3.m_source_
            int r1 = android.icu.text.UTF16.charAt(r2, r0)
            boolean[] r2 = r3.delims
            int r2 = r2.length
            if (r1 >= r2) goto L30
            boolean[] r2 = r3.delims
            boolean r2 = r2[r1]
            if (r2 == 0) goto L30
            goto L36
        L30:
            int r0 = r0 + 1
            int r2 = r3.m_length_
            if (r0 < r2) goto L1e
        L36:
            int r2 = r3.m_length_
            if (r0 >= r2) goto L3b
            return r0
        L3b:
            int r0 = r3.m_length_
            int r0 = (-1) - r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.StringTokenizer.getNextDelimiter(int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r0 >= r3.m_length_) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003a, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        r1 = android.icu.text.UTF16.charAt(r3.m_source_, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if (r1 >= r3.delims.length) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r3.delims[r1] != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r0 < r3.m_length_) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0006, code lost:
    
        if (r3.delims == null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r3.m_delimiters_.contains(android.icu.text.UTF16.charAt(r3.m_source_, r0)) != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
    
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        if (r0 < r3.m_length_) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getNextNonDelimiter(int r4) {
        /*
            r3 = this;
            if (r4 < 0) goto L3b
            r0 = r4
            r1 = 0
            boolean[] r2 = r3.delims
            if (r2 != 0) goto L1e
        L8:
            java.lang.String r2 = r3.m_source_
            int r1 = android.icu.text.UTF16.charAt(r2, r0)
            android.icu.text.UnicodeSet r2 = r3.m_delimiters_
            boolean r2 = r2.contains(r1)
            if (r2 != 0) goto L17
            goto L36
        L17:
            int r0 = r0 + 1
            int r2 = r3.m_length_
            if (r0 < r2) goto L8
            goto L36
        L1e:
            java.lang.String r2 = r3.m_source_
            int r1 = android.icu.text.UTF16.charAt(r2, r0)
            boolean[] r2 = r3.delims
            int r2 = r2.length
            if (r1 >= r2) goto L36
            boolean[] r2 = r3.delims
            boolean r2 = r2[r1]
            if (r2 != 0) goto L30
            goto L36
        L30:
            int r0 = r0 + 1
            int r2 = r3.m_length_
            if (r0 < r2) goto L1e
        L36:
            int r2 = r3.m_length_
            if (r0 >= r2) goto L3b
            return r0
        L3b:
            int r0 = r3.m_length_
            int r0 = (-1) - r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.util.StringTokenizer.getNextNonDelimiter(int):int");
    }

    void checkDelimiters() {
        if (this.m_delimiters_ == null || this.m_delimiters_.size() == 0) {
            this.delims = new boolean[0];
            return;
        }
        int maxChar = this.m_delimiters_.getRangeEnd(this.m_delimiters_.getRangeCount() - 1);
        if (maxChar < 127) {
            this.delims = new boolean[maxChar + 1];
            int i = 0;
            while (true) {
                int ch = this.m_delimiters_.charAt(i);
                if (-1 != ch) {
                    this.delims[ch] = true;
                    i++;
                } else {
                    return;
                }
            }
        } else {
            this.delims = null;
        }
    }
}
