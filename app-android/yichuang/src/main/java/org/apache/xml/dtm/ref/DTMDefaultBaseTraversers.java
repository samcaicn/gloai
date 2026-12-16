package org.apache.xml.dtm.ref;

import javax.xml.transform.Source;
import org.apache.xml.dtm.Axis;
import org.apache.xml.dtm.DTMAxisTraverser;
import org.apache.xml.dtm.DTMException;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.dtm.DTMWSFilter;
import org.apache.xml.res.XMLErrorResources;
import org.apache.xml.res.XMLMessages;
import org.apache.xml.utils.XMLStringFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public abstract class DTMDefaultBaseTraversers extends DTMDefaultBase {
    public DTMDefaultBaseTraversers(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing) {
        super(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing);
    }

    public DTMDefaultBaseTraversers(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing, int blocksize, boolean usePrevsib, boolean newNameTable) {
        super(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing, blocksize, usePrevsib, newNameTable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v10, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$ParentTraverser] */
    /* JADX WARN: Type inference failed for: r2v11, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$PrecedingTraverser] */
    /* JADX WARN: Type inference failed for: r2v12, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$PrecedingSiblingTraverser] */
    /* JADX WARN: Type inference failed for: r2v13, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$SelfTraverser] */
    /* JADX WARN: Type inference failed for: r2v14, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$AllFromNodeTraverser] */
    /* JADX WARN: Type inference failed for: r2v15, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$PrecedingAndAncestorTraverser] */
    /* JADX WARN: Type inference failed for: r2v16, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$AllFromRootTraverser] */
    /* JADX WARN: Type inference failed for: r2v17, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$DescendantFromRootTraverser] */
    /* JADX WARN: Type inference failed for: r2v18, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$DescendantOrSelfFromRootTraverser] */
    /* JADX WARN: Type inference failed for: r2v19, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$RootTraverser] */
    /* JADX WARN: Type inference failed for: r2v2, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$AttributeTraverser] */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$ChildTraverser] */
    /* JADX WARN: Type inference failed for: r2v4, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$DescendantTraverser] */
    /* JADX WARN: Type inference failed for: r2v5, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$DescendantOrSelfTraverser] */
    /* JADX WARN: Type inference failed for: r2v6, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$FollowingTraverser] */
    /* JADX WARN: Type inference failed for: r2v7, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$FollowingSiblingTraverser] */
    /* JADX WARN: Type inference failed for: r2v8, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$NamespaceDeclsTraverser] */
    /* JADX WARN: Type inference failed for: r2v9, types: [org.apache.xml.dtm.ref.DTMDefaultBaseTraversers$NamespaceTraverser] */
    @Override // org.apache.xml.dtm.DTM
    public DTMAxisTraverser getAxisTraverser(int i) {
        AncestorTraverser ancestorTraverser;
        if (this.m_traversers == null) {
            this.m_traversers = new DTMAxisTraverser[Axis.getNamesLength()];
        } else {
            DTMAxisTraverser dTMAxisTraverser = this.m_traversers[i];
            if (dTMAxisTraverser != null) {
                return dTMAxisTraverser;
            }
        }
        ?? r1 = 0;
        ?? r12 = 0;
        ?? r13 = 0;
        ?? r14 = 0;
        ?? r15 = 0;
        ?? r16 = 0;
        ?? r17 = 0;
        ?? r18 = 0;
        ?? r19 = 0;
        ?? r110 = 0;
        ?? r111 = 0;
        ?? r112 = 0;
        ?? r113 = 0;
        ?? r114 = 0;
        ?? r115 = 0;
        ?? r116 = 0;
        ?? r117 = 0;
        ?? r118 = 0;
        ?? r119 = 0;
        switch (i) {
            case 0:
                ancestorTraverser = new AncestorTraverser();
                break;
            case 1:
                ancestorTraverser = new AncestorOrSelfTraverser();
                break;
            case 2:
                ancestorTraverser = new AttributeTraverser();
                break;
            case 3:
                ancestorTraverser = new ChildTraverser();
                break;
            case 4:
                ancestorTraverser = new DescendantTraverser();
                break;
            case 5:
                ancestorTraverser = new DescendantOrSelfTraverser();
                break;
            case 6:
                ancestorTraverser = new FollowingTraverser();
                break;
            case 7:
                ancestorTraverser = new FollowingSiblingTraverser();
                break;
            case 8:
                ancestorTraverser = new NamespaceDeclsTraverser();
                break;
            case 9:
                ancestorTraverser = new NamespaceTraverser();
                break;
            case 10:
                ancestorTraverser = new ParentTraverser();
                break;
            case 11:
                ancestorTraverser = new PrecedingTraverser();
                break;
            case 12:
                ancestorTraverser = new PrecedingSiblingTraverser();
                break;
            case 13:
                ancestorTraverser = new SelfTraverser();
                break;
            case 14:
                ancestorTraverser = new AllFromNodeTraverser();
                break;
            case 15:
                ancestorTraverser = new PrecedingAndAncestorTraverser();
                break;
            case 16:
                ancestorTraverser = new AllFromRootTraverser();
                break;
            case 17:
                ancestorTraverser = new DescendantFromRootTraverser();
                break;
            case 18:
                ancestorTraverser = new DescendantOrSelfFromRootTraverser();
                break;
            case 19:
                ancestorTraverser = new RootTraverser();
                break;
            case 20:
                return null;
            default:
                throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_UNKNOWN_AXIS_TYPE, new Object[]{Integer.toString(i)}));
        }
        this.m_traversers[i] = ancestorTraverser;
        return ancestorTraverser;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AncestorTraverser extends DTMAxisTraverser {
        private AncestorTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return DTMDefaultBaseTraversers.this.getParent(current);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            do {
                int elementAt = DTMDefaultBaseTraversers.this.m_parent.elementAt(current2);
                current2 = elementAt;
                if (-1 == elementAt) {
                    return -1;
                }
            } while (DTMDefaultBaseTraversers.this.m_exptype.elementAt(current2) != expandedTypeID);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AncestorOrSelfTraverser extends AncestorTraverser {
        private AncestorOrSelfTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return context;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            return DTMDefaultBaseTraversers.this.getExpandedTypeID(context) == expandedTypeID ? context : next(context, context, expandedTypeID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AttributeTraverser extends DTMAxisTraverser {
        private AttributeTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return context == current ? DTMDefaultBaseTraversers.this.getFirstAttribute(context) : DTMDefaultBaseTraversers.this.getNextAttribute(current);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int current2 = context == current ? DTMDefaultBaseTraversers.this.getFirstAttribute(context) : DTMDefaultBaseTraversers.this.getNextAttribute(current);
            while (DTMDefaultBaseTraversers.this.getExpandedTypeID(current2) != expandedTypeID) {
                int nextAttribute = DTMDefaultBaseTraversers.this.getNextAttribute(current2);
                current2 = nextAttribute;
                if (-1 == nextAttribute) {
                    return -1;
                }
            }
            return current2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class ChildTraverser extends DTMAxisTraverser {
        private ChildTraverser() {
        }

        protected int getNextIndexed(int axisRoot, int nextPotential, int expandedTypeID) {
            int nsIndex = DTMDefaultBaseTraversers.this.m_expandedNameTable.getNamespaceID(expandedTypeID);
            int lnIndex = DTMDefaultBaseTraversers.this.m_expandedNameTable.getLocalNameID(expandedTypeID);
            while (true) {
                int nextID = DTMDefaultBaseTraversers.this.findElementFromIndex(nsIndex, lnIndex, nextPotential);
                if (-2 != nextID) {
                    int parentID = DTMDefaultBaseTraversers.this.m_parent.elementAt(nextID);
                    if (parentID == axisRoot) {
                        return nextID;
                    }
                    if (parentID < axisRoot) {
                        return -1;
                    }
                    do {
                        parentID = DTMDefaultBaseTraversers.this.m_parent.elementAt(parentID);
                        if (parentID < axisRoot) {
                            return -1;
                        }
                    } while (parentID > axisRoot);
                    nextPotential = nextID + 1;
                } else {
                    DTMDefaultBaseTraversers.this.nextNode();
                    if (DTMDefaultBaseTraversers.this.m_nextsib.elementAt(axisRoot) != -2) {
                        return -1;
                    }
                }
            }
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return DTMDefaultBaseTraversers.this.getFirstChild(context);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            int identity = DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            int firstMatch = getNextIndexed(identity, DTMDefaultBaseTraversers.this._firstch(identity), expandedTypeID);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(firstMatch);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return DTMDefaultBaseTraversers.this.getNextSibling(current);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int current2 = DTMDefaultBaseTraversers.this._nextsib(DTMDefaultBaseTraversers.this.makeNodeIdentity(current));
            while (-1 != current2) {
                if (DTMDefaultBaseTraversers.this.m_exptype.elementAt(current2) != expandedTypeID) {
                    current2 = DTMDefaultBaseTraversers.this._nextsib(current2);
                } else {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public abstract class IndexedDTMAxisTraverser extends DTMAxisTraverser {
        protected abstract boolean axisHasBeenProcessed(int i);

        protected abstract boolean isAfterAxis(int i, int i2);

        private IndexedDTMAxisTraverser() {
        }

        protected final boolean isIndexed(int expandedTypeID) {
            return DTMDefaultBaseTraversers.this.m_indexing && 1 == DTMDefaultBaseTraversers.this.m_expandedNameTable.getType(expandedTypeID);
        }

        protected int getNextIndexed(int axisRoot, int nextPotential, int expandedTypeID) {
            int nsIndex = DTMDefaultBaseTraversers.this.m_expandedNameTable.getNamespaceID(expandedTypeID);
            int lnIndex = DTMDefaultBaseTraversers.this.m_expandedNameTable.getLocalNameID(expandedTypeID);
            while (true) {
                int next = DTMDefaultBaseTraversers.this.findElementFromIndex(nsIndex, lnIndex, nextPotential);
                if (-2 != next) {
                    if (isAfterAxis(axisRoot, next)) {
                        return -1;
                    }
                    return next;
                }
                if (axisHasBeenProcessed(axisRoot)) {
                    return -1;
                }
                DTMDefaultBaseTraversers.this.nextNode();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantTraverser extends IndexedDTMAxisTraverser {
        private DescendantTraverser() {
            super();
        }

        protected int getFirstPotential(int identity) {
            return identity + 1;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.IndexedDTMAxisTraverser
        protected boolean axisHasBeenProcessed(int axisRoot) {
            return DTMDefaultBaseTraversers.this.m_nextsib.elementAt(axisRoot) != -2;
        }

        protected int getSubtreeRoot(int handle) {
            return DTMDefaultBaseTraversers.this.makeNodeIdentity(handle);
        }

        protected boolean isDescendant(int subtreeRootIdentity, int identity) {
            return DTMDefaultBaseTraversers.this._parent(identity) >= subtreeRootIdentity;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.IndexedDTMAxisTraverser
        protected boolean isAfterAxis(int axisRoot, int identity) {
            while (identity != axisRoot) {
                identity = DTMDefaultBaseTraversers.this.m_parent.elementAt(identity);
                if (identity < axisRoot) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            if (isIndexed(expandedTypeID)) {
                int identity = getSubtreeRoot(context);
                int firstPotential = getFirstPotential(identity);
                return DTMDefaultBaseTraversers.this.makeNodeHandle(getNextIndexed(identity, firstPotential, expandedTypeID));
            }
            return next(context, context, expandedTypeID);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            int subtreeRootIdent = getSubtreeRoot(context);
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            while (true) {
                current2++;
                int type = DTMDefaultBaseTraversers.this._type(current2);
                if (!isDescendant(subtreeRootIdent, current2)) {
                    return -1;
                }
                if (2 != type && 13 != type) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int subtreeRootIdent = getSubtreeRoot(context);
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) + 1;
            if (isIndexed(expandedTypeID)) {
                return DTMDefaultBaseTraversers.this.makeNodeHandle(getNextIndexed(subtreeRootIdent, current2, expandedTypeID));
            }
            while (true) {
                int exptype = DTMDefaultBaseTraversers.this._exptype(current2);
                if (!isDescendant(subtreeRootIdent, current2)) {
                    return -1;
                }
                if (exptype != expandedTypeID) {
                    current2++;
                } else {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantOrSelfTraverser extends DescendantTraverser {
        private DescendantOrSelfTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser
        protected int getFirstPotential(int identity) {
            return identity;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AllFromNodeTraverser extends DescendantOrSelfTraverser {
        private AllFromNodeTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            int subtreeRootIdent = DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) + 1;
            DTMDefaultBaseTraversers.this._exptype(current2);
            if (!isDescendant(subtreeRootIdent, current2)) {
                return -1;
            }
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingTraverser extends DescendantTraverser {
        private FollowingTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            int first;
            int first2;
            int context2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            int type = DTMDefaultBaseTraversers.this._type(context2);
            if ((2 == type || 13 == type) && -1 != (first = DTMDefaultBaseTraversers.this._firstch((context2 = DTMDefaultBaseTraversers.this._parent(context2))))) {
                return DTMDefaultBaseTraversers.this.makeNodeHandle(first);
            }
            do {
                first2 = DTMDefaultBaseTraversers.this._nextsib(context2);
                if (-1 == first2) {
                    context2 = DTMDefaultBaseTraversers.this._parent(context2);
                }
                if (-1 != first2) {
                    break;
                }
            } while (-1 != context2);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(first2);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            int first;
            int first2;
            int type = DTMDefaultBaseTraversers.this.getNodeType(context);
            if ((2 == type || 13 == type) && -1 != (first = DTMDefaultBaseTraversers.this.getFirstChild((context = DTMDefaultBaseTraversers.this.getParent(context))))) {
                if (DTMDefaultBaseTraversers.this.getExpandedTypeID(first) == expandedTypeID) {
                    return first;
                }
                return next(context, first, expandedTypeID);
            }
            do {
                first2 = DTMDefaultBaseTraversers.this.getNextSibling(context);
                if (-1 == first2) {
                    context = DTMDefaultBaseTraversers.this.getParent(context);
                    if (-1 != first2) {
                        break;
                    }
                } else {
                    if (DTMDefaultBaseTraversers.this.getExpandedTypeID(first2) == expandedTypeID) {
                        return first2;
                    }
                    return next(context, first2, expandedTypeID);
                }
            } while (-1 != context);
            return first2;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            while (true) {
                current2++;
                int type = DTMDefaultBaseTraversers.this._type(current2);
                if (-1 == type) {
                    return -1;
                }
                if (2 != type && 13 != type) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int etype;
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            do {
                current2++;
                etype = DTMDefaultBaseTraversers.this._exptype(current2);
                if (-1 == etype) {
                    return -1;
                }
            } while (etype != expandedTypeID);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingSiblingTraverser extends DTMAxisTraverser {
        private FollowingSiblingTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return DTMDefaultBaseTraversers.this.getNextSibling(current);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            do {
                int nextSibling = DTMDefaultBaseTraversers.this.getNextSibling(current);
                current = nextSibling;
                if (-1 == nextSibling) {
                    return -1;
                }
            } while (DTMDefaultBaseTraversers.this.getExpandedTypeID(current) != expandedTypeID);
            return current;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class NamespaceDeclsTraverser extends DTMAxisTraverser {
        private NamespaceDeclsTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return context == current ? DTMDefaultBaseTraversers.this.getFirstNamespaceNode(context, false) : DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current, false);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int current2 = context == current ? DTMDefaultBaseTraversers.this.getFirstNamespaceNode(context, false) : DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current, false);
            while (DTMDefaultBaseTraversers.this.getExpandedTypeID(current2) != expandedTypeID) {
                int nextNamespaceNode = DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current2, false);
                current2 = nextNamespaceNode;
                if (-1 == nextNamespaceNode) {
                    return -1;
                }
            }
            return current2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class NamespaceTraverser extends DTMAxisTraverser {
        private NamespaceTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return context == current ? DTMDefaultBaseTraversers.this.getFirstNamespaceNode(context, true) : DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current, true);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int current2 = context == current ? DTMDefaultBaseTraversers.this.getFirstNamespaceNode(context, true) : DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current, true);
            while (DTMDefaultBaseTraversers.this.getExpandedTypeID(current2) != expandedTypeID) {
                int nextNamespaceNode = DTMDefaultBaseTraversers.this.getNextNamespaceNode(context, current2, true);
                current2 = nextNamespaceNode;
                if (-1 == nextNamespaceNode) {
                    return -1;
                }
            }
            return current2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class ParentTraverser extends DTMAxisTraverser {
        private ParentTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return DTMDefaultBaseTraversers.this.getParent(context);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int current, int expandedTypeID) {
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            do {
                int elementAt = DTMDefaultBaseTraversers.this.m_parent.elementAt(current2);
                current2 = elementAt;
                if (-1 == elementAt) {
                    return -1;
                }
            } while (DTMDefaultBaseTraversers.this.m_exptype.elementAt(current2) != expandedTypeID);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingTraverser extends DTMAxisTraverser {
        private PrecedingTraverser() {
        }

        protected boolean isAncestor(int contextIdent, int currentIdent) {
            int contextIdent2 = DTMDefaultBaseTraversers.this.m_parent.elementAt(contextIdent);
            while (-1 != contextIdent2) {
                if (contextIdent2 != currentIdent) {
                    contextIdent2 = DTMDefaultBaseTraversers.this.m_parent.elementAt(contextIdent2);
                } else {
                    return true;
                }
            }
            return false;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            int subtreeRootIdent = DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            for (int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) - 1; current2 >= 0; current2--) {
                short type = DTMDefaultBaseTraversers.this._type(current2);
                if (2 != type && 13 != type && !isAncestor(subtreeRootIdent, current2)) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int subtreeRootIdent = DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            for (int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) - 1; current2 >= 0; current2--) {
                int exptype = DTMDefaultBaseTraversers.this.m_exptype.elementAt(current2);
                if (exptype == expandedTypeID && !isAncestor(subtreeRootIdent, current2)) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingAndAncestorTraverser extends DTMAxisTraverser {
        private PrecedingAndAncestorTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            for (int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) - 1; current2 >= 0; current2--) {
                short type = DTMDefaultBaseTraversers.this._type(current2);
                if (2 != type && 13 != type) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            for (int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) - 1; current2 >= 0; current2--) {
                int exptype = DTMDefaultBaseTraversers.this.m_exptype.elementAt(current2);
                if (exptype == expandedTypeID) {
                    return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingSiblingTraverser extends DTMAxisTraverser {
        private PrecedingSiblingTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return DTMDefaultBaseTraversers.this.getPreviousSibling(current);
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            do {
                int previousSibling = DTMDefaultBaseTraversers.this.getPreviousSibling(current);
                current = previousSibling;
                if (-1 == previousSibling) {
                    return -1;
                }
            } while (DTMDefaultBaseTraversers.this.getExpandedTypeID(current) != expandedTypeID);
            return current;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class SelfTraverser extends DTMAxisTraverser {
        private SelfTraverser() {
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return context;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            if (DTMDefaultBaseTraversers.this.getExpandedTypeID(context) == expandedTypeID) {
                return context;
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AllFromRootTraverser extends AllFromNodeTraverser {
        private AllFromRootTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantOrSelfTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return DTMDefaultBaseTraversers.this.getDocumentRoot(context);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            return DTMDefaultBaseTraversers.this.getExpandedTypeID(DTMDefaultBaseTraversers.this.getDocumentRoot(context)) == expandedTypeID ? context : next(context, context, expandedTypeID);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.AllFromNodeTraverser, org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current) + 1;
            int type = DTMDefaultBaseTraversers.this._type(current2);
            if (type == -1) {
                return -1;
            }
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            int exptype;
            DTMDefaultBaseTraversers.this.makeNodeIdentity(context);
            int current2 = DTMDefaultBaseTraversers.this.makeNodeIdentity(current);
            do {
                current2++;
                exptype = DTMDefaultBaseTraversers.this._exptype(current2);
                if (exptype == -1) {
                    return -1;
                }
            } while (exptype != expandedTypeID);
            return DTMDefaultBaseTraversers.this.makeNodeHandle(current2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class RootTraverser extends AllFromRootTraverser {
        private RootTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.AllFromRootTraverser, org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            int root = DTMDefaultBaseTraversers.this.getDocumentRoot(context);
            if (DTMDefaultBaseTraversers.this.getExpandedTypeID(root) == expandedTypeID) {
                return root;
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.AllFromRootTraverser, org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.AllFromNodeTraverser, org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current) {
            return -1;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.AllFromRootTraverser, org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int next(int context, int current, int expandedTypeID) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantOrSelfFromRootTraverser extends DescendantTraverser {
        private DescendantOrSelfFromRootTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser
        protected int getFirstPotential(int identity) {
            return identity;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser
        protected int getSubtreeRoot(int handle) {
            return DTMDefaultBaseTraversers.this.makeNodeIdentity(DTMDefaultBaseTraversers.this.getDocument());
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return DTMDefaultBaseTraversers.this.getDocumentRoot(context);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            if (isIndexed(expandedTypeID)) {
                int firstPotential = getFirstPotential(0);
                return DTMDefaultBaseTraversers.this.makeNodeHandle(getNextIndexed(0, firstPotential, expandedTypeID));
            }
            int root = first(context);
            return next(root, root, expandedTypeID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantFromRootTraverser extends DescendantTraverser {
        private DescendantFromRootTraverser() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser
        protected int getFirstPotential(int identity) {
            return DTMDefaultBaseTraversers.this._firstch(0);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser
        protected int getSubtreeRoot(int handle) {
            return 0;
        }

        @Override // org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context) {
            return DTMDefaultBaseTraversers.this.makeNodeHandle(DTMDefaultBaseTraversers.this._firstch(0));
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseTraversers.DescendantTraverser, org.apache.xml.dtm.DTMAxisTraverser
        public int first(int context, int expandedTypeID) {
            if (isIndexed(expandedTypeID)) {
                int firstPotential = getFirstPotential(0);
                return DTMDefaultBaseTraversers.this.makeNodeHandle(getNextIndexed(0, firstPotential, expandedTypeID));
            }
            int root = DTMDefaultBaseTraversers.this.getDocumentRoot(context);
            return next(root, root, expandedTypeID);
        }
    }
}
