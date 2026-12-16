package android.icu.text;

import android.icu.impl.Assert;
import android.icu.impl.locale.LanguageTag;
import android.icu.impl.number.Padder;
import android.icu.text.RBBIRuleBuilder;
import android.icu.util.CodePointTrie;
import android.icu.util.MutableCodePointTrie;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RBBISetBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_CHAR_CATEGORIES_FOR_8BITS_TRIE = 255;
    int fDictCategoriesStart;
    CodePointTrie fFrozenTrie;
    int fGroupCount;
    RBBIRuleBuilder fRB;
    RangeDescriptor fRangeList;
    boolean fSawBOF;
    MutableCodePointTrie fTrie;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class RangeDescriptor {
        int fEndChar;
        boolean fFirstInGroup;
        boolean fIncludesDict;
        List<RBBINode> fIncludesSets;
        RangeDescriptor fNext;
        int fNum;
        int fStartChar;

        RangeDescriptor() {
            this.fStartChar = 0;
            this.fEndChar = 0;
            this.fNum = 0;
            this.fIncludesDict = false;
            this.fFirstInGroup = false;
            this.fIncludesSets = new ArrayList();
        }

        RangeDescriptor(RangeDescriptor other) {
            this.fStartChar = 0;
            this.fEndChar = 0;
            this.fNum = 0;
            this.fIncludesDict = false;
            this.fFirstInGroup = false;
            this.fStartChar = other.fStartChar;
            this.fEndChar = other.fEndChar;
            this.fNum = other.fNum;
            this.fIncludesDict = other.fIncludesDict;
            this.fFirstInGroup = other.fFirstInGroup;
            this.fIncludesSets = new ArrayList(other.fIncludesSets);
        }

        void split(int where) {
            Assert.assrt(where > this.fStartChar && where <= this.fEndChar);
            RangeDescriptor nr = new RangeDescriptor(this);
            nr.fStartChar = where;
            this.fEndChar = where - 1;
            nr.fNext = this.fNext;
            this.fNext = nr;
        }

        boolean isDictionaryRange() {
            RBBINode varRef;
            for (int i = 0; i < this.fIncludesSets.size(); i++) {
                RBBINode usetNode = this.fIncludesSets.get(i);
                String setName = "";
                RBBINode setRef = usetNode.fParent;
                if (setRef != null && (varRef = setRef.fParent) != null && varRef.fType == 2) {
                    setName = varRef.fText;
                }
                if (setName.equals("dictionary")) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RBBISetBuilder(RBBIRuleBuilder rb) {
        this.fRB = rb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void buildRanges() {
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("usets") >= 0) {
            printSets();
        }
        this.fRangeList = new RangeDescriptor();
        this.fRangeList.fStartChar = 0;
        this.fRangeList.fEndChar = 1114111;
        for (RBBINode usetNode : this.fRB.fUSetNodes) {
            UnicodeSet inputSet = usetNode.fInputSet;
            int inputSetRangeCount = inputSet.getRangeCount();
            int inputSetRangeIndex = 0;
            RangeDescriptor rlRange = this.fRangeList;
            while (inputSetRangeIndex < inputSetRangeCount) {
                int inputSetRangeBegin = inputSet.getRangeStart(inputSetRangeIndex);
                int inputSetRangeEnd = inputSet.getRangeEnd(inputSetRangeIndex);
                while (rlRange.fEndChar < inputSetRangeBegin) {
                    rlRange = rlRange.fNext;
                }
                if (rlRange.fStartChar < inputSetRangeBegin) {
                    rlRange.split(inputSetRangeBegin);
                } else {
                    if (rlRange.fEndChar > inputSetRangeEnd) {
                        rlRange.split(inputSetRangeEnd + 1);
                    }
                    if (rlRange.fIncludesSets.indexOf(usetNode) == -1) {
                        rlRange.fIncludesSets.add(usetNode);
                    }
                    if (inputSetRangeEnd == rlRange.fEndChar) {
                        inputSetRangeIndex++;
                    }
                    rlRange = rlRange.fNext;
                }
            }
        }
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("range") >= 0) {
            printRanges();
        }
        int dictGroupCount = 0;
        for (RangeDescriptor rlRange2 = this.fRangeList; rlRange2 != null; rlRange2 = rlRange2.fNext) {
            RangeDescriptor rlSearchRange = this.fRangeList;
            while (true) {
                if (rlSearchRange == rlRange2) {
                    break;
                }
                if (!rlRange2.fIncludesSets.equals(rlSearchRange.fIncludesSets)) {
                    rlSearchRange = rlSearchRange.fNext;
                } else {
                    rlRange2.fNum = rlSearchRange.fNum;
                    rlRange2.fIncludesDict = rlSearchRange.fIncludesDict;
                    break;
                }
            }
            if (rlRange2.fNum == 0) {
                rlRange2.fFirstInGroup = true;
                if (rlRange2.isDictionaryRange()) {
                    dictGroupCount++;
                    rlRange2.fNum = dictGroupCount;
                    rlRange2.fIncludesDict = true;
                } else {
                    this.fGroupCount++;
                    rlRange2.fNum = this.fGroupCount + 2;
                    addValToSets(rlRange2.fIncludesSets, this.fGroupCount + 2);
                }
            }
        }
        this.fDictCategoriesStart = this.fGroupCount + 3;
        for (RangeDescriptor rlRange3 = this.fRangeList; rlRange3 != null; rlRange3 = rlRange3.fNext) {
            if (rlRange3.fIncludesDict) {
                rlRange3.fNum += this.fDictCategoriesStart - 1;
                if (rlRange3.fFirstInGroup) {
                    addValToSets(rlRange3.fIncludesSets, rlRange3.fNum);
                }
            }
        }
        this.fGroupCount += dictGroupCount;
        for (RBBINode usetNode2 : this.fRB.fUSetNodes) {
            UnicodeSet inputSet2 = usetNode2.fInputSet;
            if (inputSet2.contains("eof")) {
                addValToSet(usetNode2, 1);
            }
            if (inputSet2.contains("bof")) {
                addValToSet(usetNode2, 2);
                this.fSawBOF = true;
            }
        }
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("rgroup") >= 0) {
            printRangeGroups();
        }
        if (this.fRB.fDebugEnv == null || this.fRB.fDebugEnv.indexOf("esets") < 0) {
            return;
        }
        printSets();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void buildTrie() {
        this.fTrie = new MutableCodePointTrie(0, 0);
        for (RangeDescriptor rlRange = this.fRangeList; rlRange != null; rlRange = rlRange.fNext) {
            this.fTrie.setRange(rlRange.fStartChar, rlRange.fEndChar, rlRange.fNum);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void mergeCategories(RBBIRuleBuilder.IntPair categories) {
        for (RangeDescriptor rd = this.fRangeList; rd != null; rd = rd.fNext) {
            int rangeNum = rd.fNum;
            if (rangeNum == categories.second) {
                rd.fNum = categories.first;
            } else if (rangeNum > categories.second) {
                rd.fNum--;
            }
        }
        this.fGroupCount--;
        if (categories.second <= this.fDictCategoriesStart) {
            this.fDictCategoriesStart--;
        }
    }

    void freezeTrieIfNotYet() {
        CodePointTrie.ValueWidth valueWidth;
        if (this.fFrozenTrie == null) {
            boolean use8Bits = getNumCharCategories() <= 255;
            MutableCodePointTrie mutableCodePointTrie = this.fTrie;
            CodePointTrie.Type type = CodePointTrie.Type.FAST;
            if (use8Bits) {
                valueWidth = CodePointTrie.ValueWidth.BITS_8;
            } else {
                valueWidth = CodePointTrie.ValueWidth.BITS_16;
            }
            this.fFrozenTrie = mutableCodePointTrie.buildImmutable(type, valueWidth);
            this.fTrie = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTrieSize() {
        freezeTrieIfNotYet();
        return this.fFrozenTrie.toBinary(new ByteArrayOutputStream());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void serializeTrie(OutputStream os) throws IOException {
        freezeTrieIfNotYet();
        this.fFrozenTrie.toBinary(os);
    }

    void addValToSets(List<RBBINode> sets, int val) {
        for (RBBINode usetNode : sets) {
            addValToSet(usetNode, val);
        }
    }

    void addValToSet(RBBINode usetNode, int val) {
        RBBINode leafNode = new RBBINode(3);
        leafNode.fVal = val;
        if (usetNode.fLeftChild == null) {
            usetNode.fLeftChild = leafNode;
            leafNode.fParent = usetNode;
            return;
        }
        RBBINode orNode = new RBBINode(9);
        orNode.fLeftChild = usetNode.fLeftChild;
        orNode.fRightChild = leafNode;
        orNode.fLeftChild.fParent = orNode;
        orNode.fRightChild.fParent = orNode;
        usetNode.fLeftChild = orNode;
        orNode.fParent = usetNode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getNumCharCategories() {
        return this.fGroupCount + 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getDictCategoriesStart() {
        return this.fDictCategoriesStart;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean sawBOF() {
        return this.fSawBOF;
    }

    int getFirstChar(int category) {
        for (RangeDescriptor rlRange = this.fRangeList; rlRange != null; rlRange = rlRange.fNext) {
            if (rlRange.fNum == category) {
                int retVal = rlRange.fStartChar;
                return retVal;
            }
        }
        return -1;
    }

    void printRanges() {
        RBBINode varRef;
        System.out.print("\n\n Nonoverlapping Ranges ...\n");
        for (RangeDescriptor rlRange = this.fRangeList; rlRange != null; rlRange = rlRange.fNext) {
            System.out.printf("%04x-%04x ", Integer.valueOf(rlRange.fStartChar), Integer.valueOf(rlRange.fEndChar));
            for (int i = 0; i < rlRange.fIncludesSets.size(); i++) {
                RBBINode usetNode = rlRange.fIncludesSets.get(i);
                String setName = "anon";
                RBBINode setRef = usetNode.fParent;
                if (setRef != null && (varRef = setRef.fParent) != null && varRef.fType == 2) {
                    setName = varRef.fText;
                }
                System.out.print(setName);
                System.out.print("  ");
            }
            System.out.println("");
        }
    }

    void printRangeGroups() {
        RBBINode varRef;
        System.out.print("\nRanges grouped by Unicode Set Membership...\n");
        for (RangeDescriptor rlRange = this.fRangeList; rlRange != null; rlRange = rlRange.fNext) {
            if (rlRange.fFirstInGroup) {
                int groupNum = rlRange.fNum;
                if (groupNum < 10) {
                    System.out.print(Padder.FALLBACK_PADDING_STRING);
                }
                System.out.print(groupNum + Padder.FALLBACK_PADDING_STRING);
                if (groupNum >= this.fDictCategoriesStart) {
                    System.out.print(" <DICT> ");
                }
                for (int i = 0; i < rlRange.fIncludesSets.size(); i++) {
                    RBBINode usetNode = rlRange.fIncludesSets.get(i);
                    String setName = "anon";
                    RBBINode setRef = usetNode.fParent;
                    if (setRef != null && (varRef = setRef.fParent) != null && varRef.fType == 2) {
                        setName = varRef.fText;
                    }
                    System.out.print(setName);
                    System.out.print(Padder.FALLBACK_PADDING_STRING);
                }
                int i2 = 0;
                for (RangeDescriptor tRange = rlRange; tRange != null; tRange = tRange.fNext) {
                    if (tRange.fNum == rlRange.fNum) {
                        int i3 = i2 + 1;
                        if (i2 % 5 == 0) {
                            System.out.print("\n    ");
                        }
                        RBBINode.printHex(tRange.fStartChar, -1);
                        System.out.print(LanguageTag.SEP);
                        RBBINode.printHex(tRange.fEndChar, 0);
                        i2 = i3;
                    }
                }
                System.out.print("\n");
            }
        }
        System.out.print("\n");
    }

    void printSets() {
        RBBINode varRef;
        System.out.print("\n\nUnicode Sets List\n------------------\n");
        for (int i = 0; i < this.fRB.fUSetNodes.size(); i++) {
            RBBINode usetNode = this.fRB.fUSetNodes.get(i);
            RBBINode.printInt(2, i);
            String setName = "anonymous";
            RBBINode setRef = usetNode.fParent;
            if (setRef != null && (varRef = setRef.fParent) != null && varRef.fType == 2) {
                setName = varRef.fText;
            }
            System.out.print("  " + setName);
            System.out.print("   ");
            System.out.print(usetNode.fText);
            System.out.print("\n");
            if (usetNode.fLeftChild != null) {
                usetNode.fLeftChild.printTree(true);
            }
        }
        System.out.print("\n");
    }
}
