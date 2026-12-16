package android.icu.text;

import android.icu.impl.Assert;
import android.icu.impl.RBBIDataWrapper;
import android.icu.impl.number.Padder;
import android.icu.text.RBBIRuleBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class RBBITableBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_STATE_FOR_8BITS_TABLE = 255;
    int[] fLookAheadRuleMap;
    private RBBIRuleBuilder fRB;
    private int fRootIx;
    private List<short[]> fSafeTable;
    int fLASlotsInUse = 1;
    private List<RBBIStateDescriptor> fDStates = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
    public static class RBBIStateDescriptor {
        int fAccepting;
        int[] fDtran;
        int fLookAhead;
        boolean fMarked;
        int fTagsIdx;
        SortedSet<Integer> fTagVals = new TreeSet();
        Set<RBBINode> fPositions = new HashSet();

        RBBIStateDescriptor(int maxInputSymbol) {
            this.fDtran = new int[maxInputSymbol + 1];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RBBITableBuilder(RBBIRuleBuilder rb, int rootNodeIx) {
        this.fRootIx = rootNodeIx;
        this.fRB = rb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void buildForwardTable() {
        if (this.fRB.fTreeRoots[this.fRootIx] == null) {
            return;
        }
        this.fRB.fTreeRoots[this.fRootIx] = this.fRB.fTreeRoots[this.fRootIx].flattenVariables(0);
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("ftree") >= 0) {
            System.out.println("Parse tree after flattening variable references.");
            this.fRB.fTreeRoots[this.fRootIx].printTree(true);
        }
        if (this.fRB.fSetBuilder.sawBOF()) {
            RBBINode bofTop = new RBBINode(8);
            RBBINode bofLeaf = new RBBINode(3);
            bofTop.fLeftChild = bofLeaf;
            bofTop.fRightChild = this.fRB.fTreeRoots[this.fRootIx];
            bofLeaf.fParent = bofTop;
            bofLeaf.fVal = 2;
            this.fRB.fTreeRoots[this.fRootIx] = bofTop;
        }
        RBBINode cn = new RBBINode(8);
        cn.fLeftChild = this.fRB.fTreeRoots[this.fRootIx];
        this.fRB.fTreeRoots[this.fRootIx].fParent = cn;
        RBBINode endMarkerNode = new RBBINode(6);
        cn.fRightChild = endMarkerNode;
        cn.fRightChild.fParent = cn;
        this.fRB.fTreeRoots[this.fRootIx] = cn;
        this.fRB.fTreeRoots[this.fRootIx].flattenSets();
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("stree") >= 0) {
            System.out.println("Parse tree after flattening Unicode Set references.");
            this.fRB.fTreeRoots[this.fRootIx].printTree(true);
        }
        calcNullable(this.fRB.fTreeRoots[this.fRootIx]);
        calcFirstPos(this.fRB.fTreeRoots[this.fRootIx]);
        calcLastPos(this.fRB.fTreeRoots[this.fRootIx]);
        calcFollowPos(this.fRB.fTreeRoots[this.fRootIx]);
        if (this.fRB.fDebugEnv != null && this.fRB.fDebugEnv.indexOf("pos") >= 0) {
            System.out.print("\n");
            printPosSets(this.fRB.fTreeRoots[this.fRootIx]);
        }
        if (this.fRB.fChainRules) {
            calcChainedFollowPos(this.fRB.fTreeRoots[this.fRootIx], endMarkerNode);
        }
        if (this.fRB.fSetBuilder.sawBOF()) {
            bofFixup();
        }
        buildStateTable();
        mapLookAheadRules();
        flagAcceptingStates();
        flagLookAheadStates();
        flagTaggedStates();
        mergeRuleStatusVals();
    }

    void calcNullable(RBBINode n) {
        if (n == null) {
            return;
        }
        if (n.fType == 0 || n.fType == 6) {
            n.fNullable = false;
            return;
        }
        if (n.fType == 4 || n.fType == 5) {
            n.fNullable = true;
            return;
        }
        calcNullable(n.fLeftChild);
        calcNullable(n.fRightChild);
        if (n.fType == 9) {
            n.fNullable = n.fLeftChild.fNullable || n.fRightChild.fNullable;
            return;
        }
        if (n.fType == 8) {
            if (n.fLeftChild.fNullable && n.fRightChild.fNullable) {
                r1 = true;
            }
            n.fNullable = r1;
            return;
        }
        if (n.fType == 10 || n.fType == 12) {
            n.fNullable = true;
        } else {
            n.fNullable = false;
        }
    }

    void calcFirstPos(RBBINode n) {
        if (n == null) {
            return;
        }
        if (n.fType == 3 || n.fType == 6 || n.fType == 4 || n.fType == 5) {
            n.fFirstPosSet.add(n);
            return;
        }
        calcFirstPos(n.fLeftChild);
        calcFirstPos(n.fRightChild);
        if (n.fType == 9) {
            n.fFirstPosSet.addAll(n.fLeftChild.fFirstPosSet);
            n.fFirstPosSet.addAll(n.fRightChild.fFirstPosSet);
            return;
        }
        if (n.fType == 8) {
            n.fFirstPosSet.addAll(n.fLeftChild.fFirstPosSet);
            if (n.fLeftChild.fNullable) {
                n.fFirstPosSet.addAll(n.fRightChild.fFirstPosSet);
                return;
            }
            return;
        }
        if (n.fType == 10 || n.fType == 12 || n.fType == 11) {
            n.fFirstPosSet.addAll(n.fLeftChild.fFirstPosSet);
        }
    }

    void calcLastPos(RBBINode n) {
        if (n == null) {
            return;
        }
        if (n.fType == 3 || n.fType == 6 || n.fType == 4 || n.fType == 5) {
            n.fLastPosSet.add(n);
            return;
        }
        calcLastPos(n.fLeftChild);
        calcLastPos(n.fRightChild);
        if (n.fType == 9) {
            n.fLastPosSet.addAll(n.fLeftChild.fLastPosSet);
            n.fLastPosSet.addAll(n.fRightChild.fLastPosSet);
            return;
        }
        if (n.fType == 8) {
            n.fLastPosSet.addAll(n.fRightChild.fLastPosSet);
            if (n.fRightChild.fNullable) {
                n.fLastPosSet.addAll(n.fLeftChild.fLastPosSet);
                return;
            }
            return;
        }
        if (n.fType == 10 || n.fType == 12 || n.fType == 11) {
            n.fLastPosSet.addAll(n.fLeftChild.fLastPosSet);
        }
    }

    void calcFollowPos(RBBINode n) {
        if (n == null || n.fType == 3 || n.fType == 6) {
            return;
        }
        calcFollowPos(n.fLeftChild);
        calcFollowPos(n.fRightChild);
        if (n.fType == 8) {
            for (RBBINode i : n.fLeftChild.fLastPosSet) {
                i.fFollowPos.addAll(n.fRightChild.fFirstPosSet);
            }
        }
        if (n.fType == 10 || n.fType == 11) {
            for (RBBINode i2 : n.fLastPosSet) {
                i2.fFollowPos.addAll(n.fFirstPosSet);
            }
        }
    }

    void addRuleRootNodes(List<RBBINode> dest, RBBINode node) {
        if (node == null) {
            return;
        }
        if (node.fRuleRoot) {
            dest.add(node);
        } else {
            addRuleRootNodes(dest, node.fLeftChild);
            addRuleRootNodes(dest, node.fRightChild);
        }
    }

    void calcChainedFollowPos(RBBINode tree, RBBINode endMarkNode) {
        List<RBBINode> leafNodes = new ArrayList<>();
        tree.findNodes(leafNodes, 3);
        List<RBBINode> ruleRootNodes = new ArrayList<>();
        addRuleRootNodes(ruleRootNodes, tree);
        Set<RBBINode> matchStartNodes = new HashSet<>();
        for (RBBINode node : ruleRootNodes) {
            if (node.fChainIn) {
                matchStartNodes.addAll(node.fFirstPosSet);
            }
        }
        for (RBBINode endNode : leafNodes) {
            if (endNode.fFollowPos.contains(endMarkNode)) {
                for (RBBINode startNode : matchStartNodes) {
                    if (startNode.fType == 3 && endNode.fVal == startNode.fVal) {
                        endNode.fFollowPos.addAll(startNode.fFollowPos);
                    }
                }
            }
        }
    }

    void bofFixup() {
        RBBINode bofNode = this.fRB.fTreeRoots[this.fRootIx].fLeftChild.fLeftChild;
        Assert.assrt(bofNode.fType == 3);
        Assert.assrt(bofNode.fVal == 2);
        Set<RBBINode> matchStartNodes = this.fRB.fTreeRoots[this.fRootIx].fLeftChild.fRightChild.fFirstPosSet;
        for (RBBINode startNode : matchStartNodes) {
            if (startNode.fType == 3 && startNode.fVal == bofNode.fVal) {
                bofNode.fFollowPos.addAll(startNode.fFollowPos);
            }
        }
    }

    void buildStateTable() {
        int lastInputSymbol = this.fRB.fSetBuilder.getNumCharCategories() - 1;
        RBBIStateDescriptor failState = new RBBIStateDescriptor(lastInputSymbol);
        this.fDStates.add(failState);
        RBBIStateDescriptor initialState = new RBBIStateDescriptor(lastInputSymbol);
        initialState.fPositions.addAll(this.fRB.fTreeRoots[this.fRootIx].fFirstPosSet);
        this.fDStates.add(initialState);
        while (true) {
            RBBIStateDescriptor T = null;
            int tx = 1;
            while (true) {
                if (tx >= this.fDStates.size()) {
                    break;
                }
                RBBIStateDescriptor temp = this.fDStates.get(tx);
                if (temp.fMarked) {
                    tx++;
                } else {
                    T = temp;
                    break;
                }
            }
            if (T != null) {
                T.fMarked = true;
                for (int a = 1; a <= lastInputSymbol; a++) {
                    Set<RBBINode> U = null;
                    for (RBBINode p : T.fPositions) {
                        if (p.fType == 3 && p.fVal == a) {
                            if (U == null) {
                                U = new HashSet();
                            }
                            U.addAll(p.fFollowPos);
                        }
                    }
                    int ux = 0;
                    boolean UinDstates = false;
                    if (U != null) {
                        Assert.assrt(U.size() > 0);
                        int ix = 0;
                        while (true) {
                            if (ix >= this.fDStates.size()) {
                                break;
                            }
                            RBBIStateDescriptor temp2 = this.fDStates.get(ix);
                            if (!U.equals(temp2.fPositions)) {
                                ix++;
                            } else {
                                U = temp2.fPositions;
                                ux = ix;
                                UinDstates = true;
                                break;
                            }
                        }
                        if (!UinDstates) {
                            RBBIStateDescriptor newState = new RBBIStateDescriptor(lastInputSymbol);
                            newState.fPositions = U;
                            this.fDStates.add(newState);
                            ux = this.fDStates.size() - 1;
                        }
                        T.fDtran[a] = ux;
                    }
                }
            } else {
                return;
            }
        }
    }

    void mapLookAheadRules() {
        this.fLookAheadRuleMap = new int[this.fRB.fScanner.numRules() + 1];
        for (RBBIStateDescriptor sd : this.fDStates) {
            int laSlotForState = 0;
            boolean sawLookAheadNode = false;
            for (RBBINode node : sd.fPositions) {
                if (node.fType == 4) {
                    sawLookAheadNode = true;
                    int laSlot = this.fLookAheadRuleMap[node.fVal];
                    if (laSlot != 0 && laSlotForState == 0) {
                        laSlotForState = laSlot;
                    }
                }
            }
            if (sawLookAheadNode) {
                if (laSlotForState == 0) {
                    int i = this.fLASlotsInUse + 1;
                    this.fLASlotsInUse = i;
                    laSlotForState = i;
                }
                for (RBBINode node2 : sd.fPositions) {
                    if (node2.fType == 4) {
                        int ruleNum = node2.fVal;
                        int i2 = this.fLookAheadRuleMap[ruleNum];
                        this.fLookAheadRuleMap[ruleNum] = laSlotForState;
                    }
                }
            }
        }
    }

    void flagAcceptingStates() {
        List<RBBINode> endMarkerNodes = new ArrayList<>();
        this.fRB.fTreeRoots[this.fRootIx].findNodes(endMarkerNodes, 6);
        for (int i = 0; i < endMarkerNodes.size(); i++) {
            RBBINode endMarker = endMarkerNodes.get(i);
            for (int n = 0; n < this.fDStates.size(); n++) {
                RBBIStateDescriptor sd = this.fDStates.get(n);
                if (sd.fPositions.contains(endMarker)) {
                    if (sd.fAccepting == 0) {
                        sd.fAccepting = this.fLookAheadRuleMap[endMarker.fVal];
                        if (sd.fAccepting == 0) {
                            sd.fAccepting = 1;
                        }
                    }
                    if (sd.fAccepting == 1 && endMarker.fVal != 0) {
                        sd.fAccepting = this.fLookAheadRuleMap[endMarker.fVal];
                    }
                }
            }
        }
    }

    void flagLookAheadStates() {
        List<RBBINode> lookAheadNodes = new ArrayList<>();
        this.fRB.fTreeRoots[this.fRootIx].findNodes(lookAheadNodes, 4);
        for (int i = 0; i < lookAheadNodes.size(); i++) {
            RBBINode lookAheadNode = lookAheadNodes.get(i);
            for (int n = 0; n < this.fDStates.size(); n++) {
                RBBIStateDescriptor sd = this.fDStates.get(n);
                if (sd.fPositions.contains(lookAheadNode)) {
                    int lookaheadSlot = this.fLookAheadRuleMap[lookAheadNode.fVal];
                    sd.fLookAhead = lookaheadSlot;
                }
            }
        }
    }

    void flagTaggedStates() {
        List<RBBINode> tagNodes = new ArrayList<>();
        this.fRB.fTreeRoots[this.fRootIx].findNodes(tagNodes, 5);
        for (int i = 0; i < tagNodes.size(); i++) {
            RBBINode tagNode = tagNodes.get(i);
            for (int n = 0; n < this.fDStates.size(); n++) {
                RBBIStateDescriptor sd = this.fDStates.get(n);
                if (sd.fPositions.contains(tagNode)) {
                    sd.fTagVals.add(Integer.valueOf(tagNode.fVal));
                }
            }
        }
    }

    void mergeRuleStatusVals() {
        if (this.fRB.fRuleStatusVals.size() == 0) {
            this.fRB.fRuleStatusVals.add(1);
            this.fRB.fRuleStatusVals.add(0);
            SortedSet<Integer> s0 = new TreeSet<>();
            this.fRB.fStatusSets.put(s0, 0);
            SortedSet<Integer> s1 = new TreeSet<>();
            s1.add(0);
            this.fRB.fStatusSets.put(s1, 0);
        }
        for (int n = 0; n < this.fDStates.size(); n++) {
            RBBIStateDescriptor sd = this.fDStates.get(n);
            Set<Integer> statusVals = sd.fTagVals;
            Integer arrayIndexI = this.fRB.fStatusSets.get(statusVals);
            if (arrayIndexI == null) {
                arrayIndexI = Integer.valueOf(this.fRB.fRuleStatusVals.size());
                this.fRB.fStatusSets.put(statusVals, arrayIndexI);
                this.fRB.fRuleStatusVals.add(Integer.valueOf(statusVals.size()));
                this.fRB.fRuleStatusVals.addAll(statusVals);
            }
            sd.fTagsIdx = arrayIndexI.intValue();
        }
    }

    void printPosSets(RBBINode n) {
        if (n == null) {
            return;
        }
        RBBINode.printNode(n);
        System.out.print("         Nullable:  " + n.fNullable);
        System.out.print("         firstpos:  ");
        printSet(n.fFirstPosSet);
        System.out.print("         lastpos:   ");
        printSet(n.fLastPosSet);
        System.out.print("         followpos: ");
        printSet(n.fFollowPos);
        printPosSets(n.fLeftChild);
        printPosSets(n.fRightChild);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        r4 = r11.first;
        r11.first = r4 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean findDuplCharClassFrom(android.icu.text.RBBIRuleBuilder.IntPair r11) {
        /*
            r10 = this;
            java.util.List<android.icu.text.RBBITableBuilder$RBBIStateDescriptor> r0 = r10.fDStates
            int r0 = r0.size()
            android.icu.text.RBBIRuleBuilder r1 = r10.fRB
            android.icu.text.RBBISetBuilder r1 = r1.fSetBuilder
            int r1 = r1.getNumCharCategories()
            r2 = 0
            r3 = 0
        L10:
            int r4 = r11.first
            int r5 = r1 + (-1)
            if (r4 >= r5) goto L5f
            int r4 = r11.first
            android.icu.text.RBBIRuleBuilder r5 = r10.fRB
            android.icu.text.RBBISetBuilder r5 = r5.fSetBuilder
            int r5 = r5.getDictCategoriesStart()
            if (r4 >= r5) goto L2b
            android.icu.text.RBBIRuleBuilder r4 = r10.fRB
            android.icu.text.RBBISetBuilder r4 = r4.fSetBuilder
            int r4 = r4.getDictCategoriesStart()
            goto L2c
        L2b:
            r4 = r1
        L2c:
            int r5 = r11.first
            r6 = 1
        L2f:
            int r5 = r5 + r6
            r11.second = r5
            int r5 = r11.second
            if (r5 >= r4) goto L59
            r5 = 0
        L37:
            if (r5 >= r0) goto L53
            java.util.List<android.icu.text.RBBITableBuilder$RBBIStateDescriptor> r7 = r10.fDStates
            java.lang.Object r7 = r7.get(r5)
            android.icu.text.RBBITableBuilder$RBBIStateDescriptor r7 = (android.icu.text.RBBITableBuilder.RBBIStateDescriptor) r7
            int[] r8 = r7.fDtran
            int r9 = r11.first
            r2 = r8[r9]
            int[] r8 = r7.fDtran
            int r9 = r11.second
            r3 = r8[r9]
            if (r2 == r3) goto L50
            goto L53
        L50:
            int r5 = r5 + 1
            goto L37
        L53:
            if (r2 != r3) goto L56
            return r6
        L56:
            int r5 = r11.second
            goto L2f
        L59:
            int r4 = r11.first
            int r4 = r4 + r6
            r11.first = r4
            goto L10
        L5f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.RBBITableBuilder.findDuplCharClassFrom(android.icu.text.RBBIRuleBuilder$IntPair):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeColumn(int column) {
        int numStates = this.fDStates.size();
        for (int state = 0; state < numStates; state++) {
            RBBIStateDescriptor sd = this.fDStates.get(state);
            int[] newArray = Arrays.copyOf(sd.fDtran, sd.fDtran.length - 1);
            System.arraycopy(sd.fDtran, column + 1, newArray, column, newArray.length - column);
            sd.fDtran = newArray;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x006e, code lost:
    
        r11.first++;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean findDuplicateState(android.icu.text.RBBIRuleBuilder.IntPair r11) {
        /*
            r10 = this;
            java.util.List<android.icu.text.RBBITableBuilder$RBBIStateDescriptor> r0 = r10.fDStates
            int r0 = r0.size()
            android.icu.text.RBBIRuleBuilder r1 = r10.fRB
            android.icu.text.RBBISetBuilder r1 = r1.fSetBuilder
            int r1 = r1.getNumCharCategories()
        Le:
            int r2 = r11.first
            int r3 = r0 + (-1)
            if (r2 >= r3) goto L74
            java.util.List<android.icu.text.RBBITableBuilder$RBBIStateDescriptor> r2 = r10.fDStates
            int r3 = r11.first
            java.lang.Object r2 = r2.get(r3)
            android.icu.text.RBBITableBuilder$RBBIStateDescriptor r2 = (android.icu.text.RBBITableBuilder.RBBIStateDescriptor) r2
            int r3 = r11.first
            r4 = 1
        L21:
            int r3 = r3 + r4
            r11.second = r3
            int r3 = r11.second
            if (r3 >= r0) goto L6e
            java.util.List<android.icu.text.RBBITableBuilder$RBBIStateDescriptor> r3 = r10.fDStates
            int r5 = r11.second
            java.lang.Object r3 = r3.get(r5)
            android.icu.text.RBBITableBuilder$RBBIStateDescriptor r3 = (android.icu.text.RBBITableBuilder.RBBIStateDescriptor) r3
            int r5 = r2.fAccepting
            int r6 = r3.fAccepting
            if (r5 != r6) goto L6b
            int r5 = r2.fLookAhead
            int r6 = r3.fLookAhead
            if (r5 != r6) goto L6b
            int r5 = r2.fTagsIdx
            int r6 = r3.fTagsIdx
            if (r5 == r6) goto L45
            goto L6b
        L45:
            r5 = 1
            r6 = 0
        L47:
            if (r6 >= r1) goto L68
            int[] r7 = r2.fDtran
            r7 = r7[r6]
            int[] r8 = r3.fDtran
            r8 = r8[r6]
            if (r7 == r8) goto L65
            int r9 = r11.first
            if (r7 == r9) goto L5b
            int r9 = r11.second
            if (r7 != r9) goto L63
        L5b:
            int r9 = r11.first
            if (r8 == r9) goto L65
            int r9 = r11.second
            if (r8 == r9) goto L65
        L63:
            r5 = 0
            goto L68
        L65:
            int r6 = r6 + 1
            goto L47
        L68:
            if (r5 == 0) goto L6b
            return r4
        L6b:
            int r3 = r11.second
            goto L21
        L6e:
            int r2 = r11.first
            int r2 = r2 + r4
            r11.first = r2
            goto Le
        L74:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.RBBITableBuilder.findDuplicateState(android.icu.text.RBBIRuleBuilder$IntPair):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        r11.first++;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean findDuplicateSafeState(android.icu.text.RBBIRuleBuilder.IntPair r11) {
        /*
            r10 = this;
            java.util.List<short[]> r0 = r10.fSafeTable
            int r0 = r0.size()
        L6:
            int r1 = r11.first
            int r2 = r0 + (-1)
            if (r1 >= r2) goto L56
            java.util.List<short[]> r1 = r10.fSafeTable
            int r2 = r11.first
            java.lang.Object r1 = r1.get(r2)
            short[] r1 = (short[]) r1
            int r2 = r11.first
            r3 = 1
        L19:
            int r2 = r2 + r3
            r11.second = r2
            int r2 = r11.second
            if (r2 >= r0) goto L50
            java.util.List<short[]> r2 = r10.fSafeTable
            int r4 = r11.second
            java.lang.Object r2 = r2.get(r4)
            short[] r2 = (short[]) r2
            r4 = 1
            int r5 = r1.length
            r6 = 0
        L2d:
            if (r6 >= r5) goto L4a
            short r7 = r1[r6]
            short r8 = r2[r6]
            if (r7 == r8) goto L47
            int r9 = r11.first
            if (r7 == r9) goto L3d
            int r9 = r11.second
            if (r7 != r9) goto L45
        L3d:
            int r9 = r11.first
            if (r8 == r9) goto L47
            int r9 = r11.second
            if (r8 == r9) goto L47
        L45:
            r4 = 0
            goto L4a
        L47:
            int r6 = r6 + 1
            goto L2d
        L4a:
            if (r4 == 0) goto L4d
            return r3
        L4d:
            int r2 = r11.second
            goto L19
        L50:
            int r1 = r11.first
            int r1 = r1 + r3
            r11.first = r1
            goto L6
        L56:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: android.icu.text.RBBITableBuilder.findDuplicateSafeState(android.icu.text.RBBIRuleBuilder$IntPair):boolean");
    }

    void removeState(RBBIRuleBuilder.IntPair duplStates) {
        int keepState = duplStates.first;
        int duplState = duplStates.second;
        this.fDStates.remove(duplState);
        int numStates = this.fDStates.size();
        int numCols = this.fRB.fSetBuilder.getNumCharCategories();
        for (int state = 0; state < numStates; state++) {
            RBBIStateDescriptor sd = this.fDStates.get(state);
            for (int col = 0; col < numCols; col++) {
                int existingVal = sd.fDtran[col];
                int newVal = existingVal;
                if (existingVal == duplState) {
                    newVal = keepState;
                } else if (existingVal > duplState) {
                    newVal = existingVal - 1;
                }
                sd.fDtran[col] = newVal;
            }
        }
    }

    void removeSafeState(RBBIRuleBuilder.IntPair duplStates) {
        int keepState = duplStates.first;
        int duplState = duplStates.second;
        this.fSafeTable.remove(duplState);
        int numStates = this.fSafeTable.size();
        for (int state = 0; state < numStates; state++) {
            short[] row = this.fSafeTable.get(state);
            for (int col = 0; col < row.length; col++) {
                short s = row[col];
                int newVal = s;
                if (s == duplState) {
                    newVal = keepState;
                } else if (s > duplState) {
                    newVal = s - 1;
                }
                row[col] = (short) newVal;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int removeDuplicateStates() {
        RBBIRuleBuilder.IntPair dupls = new RBBIRuleBuilder.IntPair(3, 0);
        int numStatesRemoved = 0;
        while (findDuplicateState(dupls)) {
            removeState(dupls);
            numStatesRemoved++;
        }
        return numStatesRemoved;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getTableSize() {
        if (this.fRB.fTreeRoots[this.fRootIx] == null) {
            return 0;
        }
        int size = RBBIDataWrapper.RBBIStateTable.fHeaderSize;
        int numRows = this.fDStates.size();
        int numCols = this.fRB.fSetBuilder.getNumCharCategories();
        boolean use8Bits = numRows <= 255;
        int rowSize = (use8Bits ? 1 : 2) * (numCols + 3);
        return (size + (numRows * rowSize) + 7) & (-8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RBBIDataWrapper.RBBIStateTable exportTable() {
        RBBIDataWrapper.RBBIStateTable table = new RBBIDataWrapper.RBBIStateTable();
        if (this.fRB.fTreeRoots[this.fRootIx] == null) {
            return table;
        }
        Assert.assrt(this.fRB.fSetBuilder.getNumCharCategories() < 32767 && this.fDStates.size() < 32767);
        table.fNumStates = this.fDStates.size();
        table.fDictCategoriesStart = this.fRB.fSetBuilder.getDictCategoriesStart();
        table.fLookAheadResultsSize = this.fLASlotsInUse == 1 ? 0 : this.fLASlotsInUse + 1;
        boolean use8Bits = table.fNumStates <= 255;
        int rowLen = this.fRB.fSetBuilder.getNumCharCategories() + 3;
        if (use8Bits) {
            int tableSize = getTableSize() - RBBIDataWrapper.RBBIStateTable.fHeaderSize;
            table.fTable = new char[tableSize];
            table.fRowLen = rowLen;
        } else {
            int tableSize2 = getTableSize();
            table.fTable = new char[(tableSize2 - RBBIDataWrapper.RBBIStateTable.fHeaderSize) / 2];
            table.fRowLen = rowLen * 2;
        }
        if (this.fRB.fLookAheadHardBreak) {
            table.fFlags |= 1;
        }
        if (this.fRB.fSetBuilder.sawBOF()) {
            table.fFlags |= 2;
        }
        if (use8Bits) {
            table.fFlags |= 4;
        }
        int numCharCategories = this.fRB.fSetBuilder.getNumCharCategories();
        for (int state = 0; state < table.fNumStates; state++) {
            RBBIStateDescriptor sd = this.fDStates.get(state);
            int row = state * rowLen;
            if (use8Bits) {
                Assert.assrt(sd.fAccepting >= 0 && sd.fAccepting <= 255);
                Assert.assrt(sd.fLookAhead >= 0 && sd.fLookAhead <= 255);
            } else {
                Assert.assrt(sd.fAccepting >= 0 && sd.fAccepting <= 65535);
                Assert.assrt(sd.fLookAhead >= 0 && sd.fLookAhead <= 65535);
            }
            table.fTable[row + 0] = (char) sd.fAccepting;
            table.fTable[row + 1] = (char) sd.fLookAhead;
            table.fTable[row + 2] = (char) sd.fTagsIdx;
            for (int col = 0; col < numCharCategories; col++) {
                if (use8Bits) {
                    Assert.assrt(sd.fDtran[col] >= 0 && sd.fDtran[col] <= 255);
                }
                table.fTable[row + 3 + col] = (char) sd.fDtran[col];
            }
        }
        return table;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void buildSafeReverseTable() {
        StringBuilder safePairs = new StringBuilder();
        int numCharClasses = this.fRB.fSetBuilder.getNumCharCategories();
        int numStates = this.fDStates.size();
        for (int c1 = 0; c1 < numCharClasses; c1++) {
            for (int c2 = 0; c2 < numCharClasses; c2++) {
                int wantedEndState = -1;
                int endState = 0;
                for (int startState = 1; startState < numStates; startState++) {
                    RBBIStateDescriptor startStateD = this.fDStates.get(startState);
                    int s2 = startStateD.fDtran[c1];
                    RBBIStateDescriptor s2StateD = this.fDStates.get(s2);
                    endState = s2StateD.fDtran[c2];
                    if (wantedEndState < 0) {
                        wantedEndState = endState;
                    } else if (wantedEndState != endState) {
                        break;
                    }
                }
                if (wantedEndState == endState) {
                    safePairs.append((char) c1);
                    safePairs.append((char) c2);
                }
            }
        }
        this.fSafeTable = new ArrayList();
        for (int row = 0; row < numCharClasses + 2; row++) {
            this.fSafeTable.add(new short[numCharClasses]);
        }
        short[] startState2 = this.fSafeTable.get(1);
        for (int charClass = 0; charClass < numCharClasses; charClass++) {
            startState2[charClass] = (short) (charClass + 2);
        }
        for (int row2 = 2; row2 < numCharClasses + 2; row2++) {
            System.arraycopy(startState2, 0, this.fSafeTable.get(row2), 0, startState2.length);
        }
        for (int pairIdx = 0; pairIdx < safePairs.length(); pairIdx += 2) {
            int c12 = safePairs.charAt(pairIdx);
            int c22 = safePairs.charAt(pairIdx + 1);
            short[] rowState = this.fSafeTable.get(c22 + 2);
            rowState[c12] = 0;
        }
        RBBIRuleBuilder.IntPair states = new RBBIRuleBuilder.IntPair(1, 0);
        while (findDuplicateSafeState(states)) {
            removeSafeState(states);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getSafeTableSize() {
        if (this.fSafeTable == null) {
            return 0;
        }
        int size = RBBIDataWrapper.RBBIStateTable.fHeaderSize;
        int numRows = this.fSafeTable.size();
        int numCols = this.fSafeTable.get(0).length;
        boolean use8Bits = numRows <= 255;
        int rowSize = (use8Bits ? 1 : 2) * (numCols + 3);
        return (size + (numRows * rowSize) + 7) & (-8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RBBIDataWrapper.RBBIStateTable exportSafeTable() {
        RBBIDataWrapper.RBBIStateTable table = new RBBIDataWrapper.RBBIStateTable();
        table.fNumStates = this.fSafeTable.size();
        boolean use8Bits = table.fNumStates <= 255;
        int numCharCategories = this.fSafeTable.get(0).length;
        int rowLen = numCharCategories + 3;
        int tableSize = getSafeTableSize() - RBBIDataWrapper.RBBIStateTable.fHeaderSize;
        if (use8Bits) {
            table.fFlags |= 4;
            table.fTable = new char[tableSize];
            table.fRowLen = rowLen;
        } else {
            table.fTable = new char[tableSize / 2];
            table.fRowLen = rowLen * 2;
        }
        for (int state = 0; state < table.fNumStates; state++) {
            short[] rowArray = this.fSafeTable.get(state);
            int row = state * rowLen;
            for (int col = 0; col < numCharCategories; col++) {
                if (use8Bits) {
                    Assert.assrt(rowArray[col] <= 255);
                }
                table.fTable[row + 3 + col] = (char) rowArray[col];
            }
        }
        return table;
    }

    void printSet(Collection<RBBINode> s) {
        for (RBBINode n : s) {
            RBBINode.printInt(n.fSerialNum, 8);
        }
        System.out.println();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void printStates() {
        System.out.print("state |           i n p u t     s y m b o l s \n");
        System.out.print("      | Acc  LA    Tag");
        for (int c = 0; c < this.fRB.fSetBuilder.getNumCharCategories(); c++) {
            RBBINode.printInt(c, 4);
        }
        System.out.print("\n");
        System.out.print("      |---------------");
        for (int c2 = 0; c2 < this.fRB.fSetBuilder.getNumCharCategories(); c2++) {
            System.out.print("----");
        }
        System.out.print("\n");
        for (int n = 0; n < this.fDStates.size(); n++) {
            RBBIStateDescriptor sd = this.fDStates.get(n);
            RBBINode.printInt(n, 5);
            System.out.print(" | ");
            RBBINode.printInt(sd.fAccepting, 3);
            RBBINode.printInt(sd.fLookAhead, 4);
            RBBINode.printInt(sd.fTagsIdx, 6);
            System.out.print(Padder.FALLBACK_PADDING_STRING);
            for (int c3 = 0; c3 < this.fRB.fSetBuilder.getNumCharCategories(); c3++) {
                RBBINode.printInt(sd.fDtran[c3], 4);
            }
            System.out.print("\n");
        }
        System.out.print("\n\n");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void printReverseTable() {
        System.out.printf("    Safe Reverse Table \n", new Object[0]);
        if (this.fSafeTable == null) {
            System.out.printf("   --- nullptr ---\n", new Object[0]);
            return;
        }
        int numCharCategories = this.fSafeTable.get(0).length;
        System.out.printf("state |           i n p u t     s y m b o l s \n", new Object[0]);
        System.out.printf("      | Acc  LA    Tag", new Object[0]);
        for (int c = 0; c < numCharCategories; c++) {
            System.out.printf(" %2d", Integer.valueOf(c));
        }
        System.out.printf("\n", new Object[0]);
        System.out.printf("      |---------------", new Object[0]);
        for (int c2 = 0; c2 < numCharCategories; c2++) {
            System.out.printf("---", new Object[0]);
        }
        System.out.printf("\n", new Object[0]);
        for (int n = 0; n < this.fSafeTable.size(); n++) {
            short[] rowArray = this.fSafeTable.get(n);
            System.out.printf("  %3d | ", Integer.valueOf(n));
            System.out.printf("%3d %3d %5d ", 0, 0, 0);
            for (int c3 = 0; c3 < numCharCategories; c3++) {
                System.out.printf(" %2d", Short.valueOf(rowArray[c3]));
            }
            System.out.printf("\n", new Object[0]);
        }
        System.out.printf("\n\n", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void printRuleStatusTable() {
        int nextRecord = 0;
        List<Integer> tbl = this.fRB.fRuleStatusVals;
        System.out.print("index |  tags \n");
        System.out.print("-------------------\n");
        while (nextRecord < tbl.size()) {
            int thisRecord = nextRecord;
            nextRecord = tbl.get(thisRecord).intValue() + thisRecord + 1;
            RBBINode.printInt(thisRecord, 7);
            for (int i = thisRecord + 1; i < nextRecord; i++) {
                int val = tbl.get(i).intValue();
                RBBINode.printInt(val, 7);
            }
            System.out.print("\n");
        }
        System.out.print("\n\n");
    }
}
