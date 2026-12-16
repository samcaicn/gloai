package org.apache.xpath.compiler;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xml.utils.ObjectVector;
import org.apache.xml.utils.PrefixResolver;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class Lexer {
    static final int TARGETEXTRA = 10000;
    private Compiler m_compiler;
    PrefixResolver m_namespaceContext;
    private int[] m_patternMap = new int[100];
    private int m_patternMapSize;
    XPathParser m_processor;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Lexer(Compiler compiler, PrefixResolver resolver, XPathParser xpathProcessor) {
        this.m_compiler = compiler;
        this.m_namespaceContext = resolver;
        this.m_processor = xpathProcessor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void tokenize(String pat) throws TransformerException {
        tokenize(pat, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x003c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:105:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void tokenize(java.lang.String r17, java.util.Vector r18) throws javax.xml.transform.TransformerException {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.compiler.Lexer.tokenize(java.lang.String, java.util.Vector):void");
    }

    private boolean mapPatternElemPos(int i, boolean z, boolean z2) {
        if (i == 0) {
            if (this.m_patternMapSize >= this.m_patternMap.length) {
                int[] iArr = this.m_patternMap;
                int length = this.m_patternMap.length;
                this.m_patternMap = new int[this.m_patternMapSize + 100];
                System.arraycopy(iArr, 0, this.m_patternMap, 0, length);
            }
            if (!z) {
                this.m_patternMap[this.m_patternMapSize - 1] = r0[r1] - 10000;
            }
            this.m_patternMap[this.m_patternMapSize] = (this.m_compiler.getTokenQueueSize() - (z2 ? 1 : 0)) + TARGETEXTRA;
            this.m_patternMapSize++;
            return false;
        }
        return z;
    }

    private int getTokenQueuePosFromMap(int i) {
        int pos = this.m_patternMap[i];
        return pos >= TARGETEXTRA ? pos - 10000 : pos;
    }

    private final void resetTokenMark(int mark) {
        int i;
        int qsz = this.m_compiler.getTokenQueueSize();
        XPathParser xPathParser = this.m_processor;
        if (mark > 0) {
            i = mark <= qsz ? mark - 1 : mark;
        } else {
            i = 0;
        }
        xPathParser.m_queueMark = i;
        if (this.m_processor.m_queueMark < qsz) {
            XPathParser xPathParser2 = this.m_processor;
            ObjectVector tokenQueue = this.m_compiler.getTokenQueue();
            XPathParser xPathParser3 = this.m_processor;
            int i2 = xPathParser3.m_queueMark;
            xPathParser3.m_queueMark = i2 + 1;
            xPathParser2.m_token = (String) tokenQueue.elementAt(i2);
            this.m_processor.m_tokenChar = this.m_processor.m_token.charAt(0);
            return;
        }
        this.m_processor.m_token = null;
        this.m_processor.m_tokenChar = (char) 0;
    }

    final int getKeywordToken(String key) {
        try {
            Integer itok = (Integer) Keywords.getKeyWord(key);
            int tok = itok != null ? itok.intValue() : 0;
            return tok;
        } catch (ClassCastException e) {
            return 0;
        } catch (NullPointerException e2) {
            return 0;
        }
    }

    private void recordTokenString(Vector targetStrings) {
        int tokPos = getTokenQueuePosFromMap(this.m_patternMapSize - 1);
        resetTokenMark(tokPos + 1);
        if (this.m_processor.lookahead('(', 1)) {
            int tok = getKeywordToken(this.m_processor.m_token);
            switch (tok) {
                case 35:
                    targetStrings.addElement(PsuedoNames.PSEUDONAME_ROOT);
                    return;
                case 36:
                    targetStrings.addElement("*");
                    return;
                case OpCodes.NODETYPE_COMMENT /* 1030 */:
                    targetStrings.addElement(PsuedoNames.PSEUDONAME_COMMENT);
                    return;
                case OpCodes.NODETYPE_TEXT /* 1031 */:
                    targetStrings.addElement(PsuedoNames.PSEUDONAME_TEXT);
                    return;
                case OpCodes.NODETYPE_PI /* 1032 */:
                    targetStrings.addElement("*");
                    return;
                case OpCodes.NODETYPE_NODE /* 1033 */:
                    targetStrings.addElement("*");
                    return;
                default:
                    targetStrings.addElement("*");
                    return;
            }
        }
        if (this.m_processor.tokenIs('@')) {
            tokPos++;
            resetTokenMark(tokPos + 1);
        }
        if (this.m_processor.lookahead(':', 1)) {
            tokPos += 2;
        }
        targetStrings.addElement(this.m_compiler.getTokenQueue().elementAt(tokPos));
    }

    private final void addToTokenQueue(String s) {
        this.m_compiler.getTokenQueue().addElement(s);
    }

    private int mapNSTokens(String pat, int startSubstring, int posOfNSSep, int posOfScan) throws TransformerException {
        String uName;
        String prefix = "";
        if (startSubstring >= 0 && posOfNSSep >= 0) {
            prefix = pat.substring(startSubstring, posOfNSSep);
        }
        if (this.m_namespaceContext != null && !prefix.equals("*") && !prefix.equals("xmlns")) {
            try {
                if (prefix.length() > 0) {
                    uName = this.m_namespaceContext.getNamespaceForPrefix(prefix);
                } else {
                    uName = this.m_namespaceContext.getNamespaceForPrefix(prefix);
                }
            } catch (ClassCastException e) {
                uName = this.m_namespaceContext.getNamespaceForPrefix(prefix);
            }
        } else {
            uName = prefix;
        }
        if (uName != null && uName.length() > 0) {
            addToTokenQueue(uName);
            addToTokenQueue(":");
            String s = pat.substring(posOfNSSep + 1, posOfScan);
            if (s.length() > 0) {
                addToTokenQueue(s);
                return -1;
            }
            return -1;
        }
        this.m_processor.errorForDOM3("ER_PREFIX_MUST_RESOLVE", new String[]{prefix});
        return -1;
    }
}
