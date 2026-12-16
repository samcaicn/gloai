package org.apache.xml.dtm.ref;

import javax.xml.transform.Source;
import org.apache.xml.dtm.Axis;
import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xml.dtm.DTMAxisTraverser;
import org.apache.xml.dtm.DTMException;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.dtm.DTMWSFilter;
import org.apache.xml.res.XMLErrorResources;
import org.apache.xml.res.XMLMessages;
import org.apache.xml.utils.NodeVector;
import org.apache.xml.utils.XMLStringFactory;
import org.apache.xpath.axes.WalkerFactory;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public abstract class DTMDefaultBaseIterators extends DTMDefaultBaseTraversers {
    public DTMDefaultBaseIterators(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing) {
        super(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing);
    }

    public DTMDefaultBaseIterators(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing, int blocksize, boolean usePrevsib, boolean newNameTable) {
        super(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing, blocksize, usePrevsib, newNameTable);
    }

    @Override // org.apache.xml.dtm.DTM
    public DTMAxisIterator getTypedAxisIterator(int axis, int type) {
        switch (axis) {
            case 0:
                return new TypedAncestorIterator(type);
            case 1:
                return new TypedAncestorIterator(type).includeSelf();
            case 2:
                return new TypedAttributeIterator(type);
            case 3:
                DTMAxisIterator iterator = new TypedChildrenIterator(type);
                return iterator;
            case 4:
                DTMAxisIterator iterator2 = new TypedDescendantIterator(type);
                return iterator2;
            case 5:
                DTMAxisIterator iterator3 = new TypedDescendantIterator(type).includeSelf();
                return iterator3;
            case 6:
                DTMAxisIterator iterator4 = new TypedFollowingIterator(type);
                return iterator4;
            case 7:
                DTMAxisIterator iterator5 = new TypedFollowingSiblingIterator(type);
                return iterator5;
            case 8:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            default:
                throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_TYPED_ITERATOR_AXIS_NOT_IMPLEMENTED, new Object[]{Axis.getNames(axis)}));
            case 9:
                DTMAxisIterator iterator6 = new TypedNamespaceIterator(type);
                return iterator6;
            case 10:
                return new ParentIterator().setNodeType(type);
            case 11:
                DTMAxisIterator iterator7 = new TypedPrecedingIterator(type);
                return iterator7;
            case 12:
                DTMAxisIterator iterator8 = new TypedPrecedingSiblingIterator(type);
                return iterator8;
            case 13:
                DTMAxisIterator iterator9 = new TypedSingletonIterator(type);
                return iterator9;
            case 19:
                DTMAxisIterator iterator10 = new TypedRootIterator(type);
                return iterator10;
        }
    }

    @Override // org.apache.xml.dtm.DTM
    public DTMAxisIterator getAxisIterator(int axis) {
        switch (axis) {
            case 0:
                return new AncestorIterator();
            case 1:
                return new AncestorIterator().includeSelf();
            case 2:
                return new AttributeIterator();
            case 3:
                DTMAxisIterator iterator = new ChildrenIterator();
                return iterator;
            case 4:
                DTMAxisIterator iterator2 = new DescendantIterator();
                return iterator2;
            case 5:
                DTMAxisIterator iterator3 = new DescendantIterator().includeSelf();
                return iterator3;
            case 6:
                DTMAxisIterator iterator4 = new FollowingIterator();
                return iterator4;
            case 7:
                DTMAxisIterator iterator5 = new FollowingSiblingIterator();
                return iterator5;
            case 8:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            default:
                throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_ITERATOR_AXIS_NOT_IMPLEMENTED, new Object[]{Axis.getNames(axis)}));
            case 9:
                DTMAxisIterator iterator6 = new NamespaceIterator();
                return iterator6;
            case 10:
                return new ParentIterator();
            case 11:
                DTMAxisIterator iterator7 = new PrecedingIterator();
                return iterator7;
            case 12:
                DTMAxisIterator iterator8 = new PrecedingSiblingIterator();
                return iterator8;
            case 13:
                DTMAxisIterator iterator9 = new SingletonIterator(this);
                return iterator9;
            case 19:
                DTMAxisIterator iterator10 = new RootIterator();
                return iterator10;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public abstract class InternalAxisIteratorBase extends DTMAxisIteratorBase {
        protected int _currentNode;

        public InternalAxisIteratorBase() {
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public void setMark() {
            this._markedNode = this._currentNode;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public void gotoMark() {
            this._currentNode = this._markedNode;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class ChildrenIterator extends InternalAxisIteratorBase {
        public ChildrenIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int i = -1;
                if (node != -1) {
                    i = DTMDefaultBaseIterators.this._firstch(DTMDefaultBaseIterators.this.makeNodeIdentity(node));
                }
                this._currentNode = i;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            if (this._currentNode == -1) {
                return -1;
            }
            int node = this._currentNode;
            this._currentNode = DTMDefaultBaseIterators.this._nextsib(node);
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class ParentIterator extends InternalAxisIteratorBase {
        private int _nodeType;

        public ParentIterator() {
            super();
            this._nodeType = -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.getParent(node);
                return resetPosition();
            }
            return this;
        }

        public DTMAxisIterator setNodeType(int type) {
            this._nodeType = type;
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int result = this._currentNode;
            if (this._nodeType >= 14) {
                if (this._nodeType != DTMDefaultBaseIterators.this.getExpandedTypeID(this._currentNode)) {
                    result = -1;
                }
            } else if (this._nodeType != -1 && this._nodeType != DTMDefaultBaseIterators.this.getNodeType(this._currentNode)) {
                result = -1;
            }
            this._currentNode = -1;
            return returnNode(result);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedChildrenIterator extends InternalAxisIteratorBase {
        private final int _nodeType;

        public TypedChildrenIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int i = -1;
                if (node != -1) {
                    i = DTMDefaultBaseIterators.this._firstch(DTMDefaultBaseIterators.this.makeNodeIdentity(this._startNode));
                }
                this._currentNode = i;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            int nodeType = this._nodeType;
            if (nodeType >= 14) {
                while (node != -1 && DTMDefaultBaseIterators.this._exptype(node) != nodeType) {
                    node = DTMDefaultBaseIterators.this._nextsib(node);
                }
            } else {
                while (node != -1) {
                    int eType = DTMDefaultBaseIterators.this._exptype(node);
                    if (eType < 14) {
                        if (eType == nodeType) {
                            break;
                        }
                        node = DTMDefaultBaseIterators.this._nextsib(node);
                    } else {
                        if (DTMDefaultBaseIterators.this.m_expandedNameTable.getType(eType) == nodeType) {
                            break;
                        }
                        node = DTMDefaultBaseIterators.this._nextsib(node);
                    }
                }
            }
            if (node == -1) {
                this._currentNode = -1;
                return -1;
            }
            this._currentNode = DTMDefaultBaseIterators.this._nextsib(node);
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class NamespaceChildrenIterator extends InternalAxisIteratorBase {
        private final int _nsType;

        public NamespaceChildrenIterator(int type) {
            super();
            this._nsType = type;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = node != -1 ? -2 : -1;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node;
            if (this._currentNode != -1) {
                if (-2 == this._currentNode) {
                    node = DTMDefaultBaseIterators.this._firstch(DTMDefaultBaseIterators.this.makeNodeIdentity(this._startNode));
                } else {
                    node = DTMDefaultBaseIterators.this._nextsib(this._currentNode);
                }
                while (node != -1) {
                    if (DTMDefaultBaseIterators.this.m_expandedNameTable.getNamespaceID(DTMDefaultBaseIterators.this._exptype(node)) != this._nsType) {
                        node = DTMDefaultBaseIterators.this._nextsib(node);
                    } else {
                        this._currentNode = node;
                        return returnNode(node);
                    }
                }
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class NamespaceIterator extends InternalAxisIteratorBase {
        public NamespaceIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.getFirstNamespaceNode(node, true);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            if (-1 != node) {
                this._currentNode = DTMDefaultBaseIterators.this.getNextNamespaceNode(this._startNode, node, true);
            }
            return returnNode(node);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class TypedNamespaceIterator extends NamespaceIterator {
        private final int _nodeType;

        public TypedNamespaceIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.NamespaceIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            while (node != -1) {
                if (DTMDefaultBaseIterators.this.getExpandedTypeID(node) != this._nodeType && DTMDefaultBaseIterators.this.getNodeType(node) != this._nodeType && DTMDefaultBaseIterators.this.getNamespaceType(node) != this._nodeType) {
                    node = DTMDefaultBaseIterators.this.getNextNamespaceNode(this._startNode, node, true);
                } else {
                    this._currentNode = node;
                    return returnNode(node);
                }
            }
            this._currentNode = -1;
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class RootIterator extends InternalAxisIteratorBase {
        public RootIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (this._isRestartable) {
                this._startNode = DTMDefaultBaseIterators.this.getDocumentRoot(node);
                this._currentNode = -1;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            if (this._startNode == this._currentNode) {
                return -1;
            }
            this._currentNode = this._startNode;
            return returnNode(this._startNode);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class TypedRootIterator extends RootIterator {
        private final int _nodeType;

        public TypedRootIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.RootIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            if (this._startNode == this._currentNode) {
                return -1;
            }
            int nodeType = this._nodeType;
            int node = this._startNode;
            int expType = DTMDefaultBaseIterators.this.getExpandedTypeID(node);
            this._currentNode = node;
            if (nodeType >= 14) {
                if (nodeType == expType) {
                    return returnNode(node);
                }
            } else if (expType < 14) {
                if (expType == nodeType) {
                    return returnNode(node);
                }
            } else if (DTMDefaultBaseIterators.this.m_expandedNameTable.getType(expType) == nodeType) {
                return returnNode(node);
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class NamespaceAttributeIterator extends InternalAxisIteratorBase {
        private final int _nsType;

        public NamespaceAttributeIterator(int nsType) {
            super();
            this._nsType = nsType;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.getFirstNamespaceNode(node, false);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            if (-1 != node) {
                this._currentNode = DTMDefaultBaseIterators.this.getNextNamespaceNode(this._startNode, node, false);
            }
            return returnNode(node);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingSiblingIterator extends InternalAxisIteratorBase {
        public FollowingSiblingIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            this._currentNode = this._currentNode != -1 ? DTMDefaultBaseIterators.this._nextsib(this._currentNode) : -1;
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(this._currentNode));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedFollowingSiblingIterator extends FollowingSiblingIterator {
        private final int _nodeType;

        public TypedFollowingSiblingIterator(int type) {
            super();
            this._nodeType = type;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.FollowingSiblingIterator, org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r6 = this;
                int r0 = r6._currentNode
                r1 = -1
                if (r0 != r1) goto L6
                return r1
            L6:
                int r0 = r6._currentNode
                int r2 = r6._nodeType
                r3 = 14
                if (r2 < r3) goto L1f
            Le:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r3 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r0 = r3._nextsib(r0)
                if (r0 == r1) goto L3e
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r3 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r3 = r3._exptype(r0)
                if (r3 != r2) goto Le
                goto L3e
            L1f:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r4 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r4 = r4._nextsib(r0)
                r0 = r4
                if (r4 == r1) goto L3e
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r4 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r4 = r4._exptype(r0)
                if (r4 >= r3) goto L33
                if (r4 != r2) goto L1f
                goto L3e
            L33:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r5 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                org.apache.xml.dtm.ref.ExpandedNameTable r5 = r5.m_expandedNameTable
                short r5 = r5.getType(r4)
                if (r5 != r2) goto L1f
            L3e:
                r6._currentNode = r0
                int r3 = r6._currentNode
                if (r3 != r1) goto L45
                goto L51
            L45:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r1 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r3 = r6._currentNode
                int r1 = r1.makeNodeHandle(r3)
                int r1 = r6.returnNode(r1)
            L51:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.DTMDefaultBaseIterators.TypedFollowingSiblingIterator.next():int");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class AttributeIterator extends InternalAxisIteratorBase {
        public AttributeIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.getFirstAttributeIdentity(DTMDefaultBaseIterators.this.makeNodeIdentity(node));
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            if (node == -1) {
                return -1;
            }
            this._currentNode = DTMDefaultBaseIterators.this.getNextAttributeIdentity(node);
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedAttributeIterator extends InternalAxisIteratorBase {
        private final int _nodeType;

        public TypedAttributeIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = DTMDefaultBaseIterators.this.getTypedAttribute(node, this._nodeType);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            this._currentNode = -1;
            return returnNode(node);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingSiblingIterator extends InternalAxisIteratorBase {
        protected int _startNodeID;

        public PrecedingSiblingIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public boolean isReverse() {
            return true;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int node2 = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                this._startNodeID = node2;
                if (node2 == -1) {
                    this._currentNode = node2;
                    return resetPosition();
                }
                int type = DTMDefaultBaseIterators.this.m_expandedNameTable.getType(DTMDefaultBaseIterators.this._exptype(node2));
                if (2 == type || 13 == type) {
                    this._currentNode = node2;
                } else {
                    this._currentNode = DTMDefaultBaseIterators.this._parent(node2);
                    if (-1 != this._currentNode) {
                        this._currentNode = DTMDefaultBaseIterators.this._firstch(this._currentNode);
                    } else {
                        this._currentNode = node2;
                    }
                }
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            if (this._currentNode == this._startNodeID || this._currentNode == -1) {
                return -1;
            }
            int node = this._currentNode;
            this._currentNode = DTMDefaultBaseIterators.this._nextsib(node);
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedPrecedingSiblingIterator extends PrecedingSiblingIterator {
        private final int _nodeType;

        public TypedPrecedingSiblingIterator(int type) {
            super();
            this._nodeType = type;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0043, code lost:
        
            if (r0 != r7._startNodeID) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
        
            r7._currentNode = r7.this$0._nextsib(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
        
            return returnNode(r7.this$0.makeNodeHandle(r0));
         */
        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.PrecedingSiblingIterator, org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r7 = this;
                int r0 = r7._currentNode
                int r1 = r7._nodeType
                int r2 = r7._startNodeID
                r3 = -1
                r4 = 14
                if (r1 < r4) goto L1e
            Lb:
                if (r0 == r3) goto L3f
                if (r0 == r2) goto L3f
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r4 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r4 = r4._exptype(r0)
                if (r4 == r1) goto L3f
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r4 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r0 = r4._nextsib(r0)
                goto Lb
            L1e:
                if (r0 == r3) goto L3f
                if (r0 == r2) goto L3f
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r5 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r5 = r5._exptype(r0)
                if (r5 >= r4) goto L2d
                if (r5 != r1) goto L38
                goto L3f
            L2d:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r6 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                org.apache.xml.dtm.ref.ExpandedNameTable r6 = r6.m_expandedNameTable
                short r6 = r6.getType(r5)
                if (r6 != r1) goto L38
                goto L3f
            L38:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r6 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r0 = r6._nextsib(r0)
                goto L1e
            L3f:
                if (r0 == r3) goto L59
                int r4 = r7._startNodeID
                if (r0 != r4) goto L46
                goto L59
            L46:
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r3 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r3 = r3._nextsib(r0)
                r7._currentNode = r3
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r3 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r3 = r3.makeNodeHandle(r0)
                int r3 = r7.returnNode(r3)
                return r3
            L59:
                r7._currentNode = r3
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.DTMDefaultBaseIterators.TypedPrecedingSiblingIterator.next():int");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingIterator extends InternalAxisIteratorBase {
        protected int _markedDescendant;
        protected int _markedNode;
        protected int _markedsp;
        private final int _maxAncestors;
        protected int _oldsp;
        protected int _sp;
        protected int[] _stack;

        public PrecedingIterator() {
            super();
            this._maxAncestors = 8;
            this._stack = new int[8];
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public boolean isReverse() {
            return true;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator cloneIterator() {
            this._isRestartable = false;
            try {
                PrecedingIterator clone = (PrecedingIterator) super.clone();
                int[] stackCopy = new int[this._stack.length];
                System.arraycopy(this._stack, 0, stackCopy, 0, this._stack.length);
                clone._stack = stackCopy;
                return clone;
            } catch (CloneNotSupportedException e) {
                throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_ITERATOR_CLONE_NOT_SUPPORTED, null));
            }
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                int node2 = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                if (DTMDefaultBaseIterators.this._type(node2) == 2) {
                    node2 = DTMDefaultBaseIterators.this._parent(node2);
                }
                this._startNode = node2;
                int index = 0;
                this._stack[0] = node2;
                int parent = node2;
                while (true) {
                    int _parent = DTMDefaultBaseIterators.this._parent(parent);
                    parent = _parent;
                    if (_parent == -1) {
                        break;
                    }
                    index++;
                    if (index == this._stack.length) {
                        int[] stack = new int[index + 4];
                        System.arraycopy(this._stack, 0, stack, 0, index);
                        this._stack = stack;
                    }
                    this._stack[index] = parent;
                }
                if (index > 0) {
                    index--;
                }
                this._currentNode = this._stack[index];
                this._sp = index;
                this._oldsp = index;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            this._currentNode++;
            while (this._sp >= 0) {
                if (this._currentNode < this._stack[this._sp]) {
                    if (DTMDefaultBaseIterators.this._type(this._currentNode) != 2 && DTMDefaultBaseIterators.this._type(this._currentNode) != 13) {
                        return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(this._currentNode));
                    }
                } else {
                    this._sp--;
                }
                this._currentNode++;
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            this._sp = this._oldsp;
            return resetPosition();
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void setMark() {
            this._markedsp = this._sp;
            this._markedNode = this._currentNode;
            this._markedDescendant = this._stack[0];
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void gotoMark() {
            this._sp = this._markedsp;
            this._currentNode = this._markedNode;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedPrecedingIterator extends PrecedingIterator {
        private final int _nodeType;

        public TypedPrecedingIterator(int type) {
            super();
            this._nodeType = type;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.PrecedingIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            int nodeType = this._nodeType;
            if (nodeType >= 14) {
                while (true) {
                    node++;
                    if (this._sp < 0) {
                        node = -1;
                        break;
                    }
                    if (node >= this._stack[this._sp]) {
                        int i = this._sp - 1;
                        this._sp = i;
                        if (i < 0) {
                            node = -1;
                            break;
                        }
                    } else if (DTMDefaultBaseIterators.this._exptype(node) == nodeType) {
                        break;
                    }
                }
            } else {
                while (true) {
                    node++;
                    if (this._sp < 0) {
                        node = -1;
                        break;
                    }
                    if (node >= this._stack[this._sp]) {
                        int i2 = this._sp - 1;
                        this._sp = i2;
                        if (i2 < 0) {
                            node = -1;
                            break;
                        }
                    } else {
                        int expType = DTMDefaultBaseIterators.this._exptype(node);
                        if (expType < 14) {
                            if (expType == nodeType) {
                                break;
                            }
                        } else if (DTMDefaultBaseIterators.this.m_expandedNameTable.getType(expType) == nodeType) {
                            break;
                        }
                    }
                }
            }
            this._currentNode = node;
            if (node == -1) {
                return -1;
            }
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingIterator extends InternalAxisIteratorBase {
        DTMAxisTraverser m_traverser;

        public FollowingIterator() {
            super();
            this.m_traverser = DTMDefaultBaseIterators.this.getAxisTraverser(6);
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = this.m_traverser.first(node);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            this._currentNode = this.m_traverser.next(this._startNode, this._currentNode);
            return returnNode(node);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedFollowingIterator extends FollowingIterator {
        private final int _nodeType;

        public TypedFollowingIterator(int type) {
            super();
            this._nodeType = type;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.FollowingIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node;
            do {
                node = this._currentNode;
                this._currentNode = this.m_traverser.next(this._startNode, this._currentNode);
                if (node == -1 || DTMDefaultBaseIterators.this.getExpandedTypeID(node) == this._nodeType) {
                    break;
                }
            } while (DTMDefaultBaseIterators.this.getNodeType(node) != this._nodeType);
            if (node == -1) {
                return -1;
            }
            return returnNode(node);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AncestorIterator extends InternalAxisIteratorBase {
        NodeVector m_ancestors;
        int m_ancestorsPos;
        int m_markedPos;
        int m_realStartNode;

        public AncestorIterator() {
            super();
            this.m_ancestors = new NodeVector();
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public int getStartNode() {
            return this.m_realStartNode;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public final boolean isReverse() {
            return true;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator cloneIterator() {
            this._isRestartable = false;
            try {
                AncestorIterator clone = (AncestorIterator) super.clone();
                clone._startNode = this._startNode;
                return clone;
            } catch (CloneNotSupportedException e) {
                throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_ITERATOR_CLONE_NOT_SUPPORTED, null));
            }
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            this.m_realStartNode = node;
            if (this._isRestartable) {
                int nodeID = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                if (!this._includeSelf && node != -1) {
                    nodeID = DTMDefaultBaseIterators.this._parent(nodeID);
                    node = DTMDefaultBaseIterators.this.makeNodeHandle(nodeID);
                }
                this._startNode = node;
                while (nodeID != -1) {
                    this.m_ancestors.addElement(node);
                    nodeID = DTMDefaultBaseIterators.this._parent(nodeID);
                    node = DTMDefaultBaseIterators.this.makeNodeHandle(nodeID);
                }
                this.m_ancestorsPos = this.m_ancestors.size() - 1;
                this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors.elementAt(this.m_ancestorsPos) : -1;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            this.m_ancestorsPos = this.m_ancestors.size() - 1;
            this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors.elementAt(this.m_ancestorsPos) : -1;
            return resetPosition();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int next = this._currentNode;
            int pos = this.m_ancestorsPos - 1;
            this.m_ancestorsPos = pos;
            this._currentNode = pos >= 0 ? this.m_ancestors.elementAt(this.m_ancestorsPos) : -1;
            return returnNode(next);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void setMark() {
            this.m_markedPos = this.m_ancestorsPos;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void gotoMark() {
            this.m_ancestorsPos = this.m_markedPos;
            this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors.elementAt(this.m_ancestorsPos) : -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedAncestorIterator extends AncestorIterator {
        private final int _nodeType;

        public TypedAncestorIterator(int type) {
            super();
            this._nodeType = type;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.AncestorIterator, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            this.m_realStartNode = node;
            if (this._isRestartable) {
                int nodeID = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                int nodeType = this._nodeType;
                if (!this._includeSelf && node != -1) {
                    nodeID = DTMDefaultBaseIterators.this._parent(nodeID);
                }
                this._startNode = node;
                if (nodeType >= 14) {
                    while (nodeID != -1) {
                        if (DTMDefaultBaseIterators.this._exptype(nodeID) == nodeType) {
                            this.m_ancestors.addElement(DTMDefaultBaseIterators.this.makeNodeHandle(nodeID));
                        }
                        nodeID = DTMDefaultBaseIterators.this._parent(nodeID);
                    }
                } else {
                    while (nodeID != -1) {
                        int eType = DTMDefaultBaseIterators.this._exptype(nodeID);
                        if ((eType >= 14 && DTMDefaultBaseIterators.this.m_expandedNameTable.getType(eType) == nodeType) || (eType < 14 && eType == nodeType)) {
                            this.m_ancestors.addElement(DTMDefaultBaseIterators.this.makeNodeHandle(nodeID));
                        }
                        nodeID = DTMDefaultBaseIterators.this._parent(nodeID);
                    }
                }
                this.m_ancestorsPos = this.m_ancestors.size() - 1;
                this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors.elementAt(this.m_ancestorsPos) : -1;
                return resetPosition();
            }
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantIterator extends InternalAxisIteratorBase {
        public DescendantIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isRestartable) {
                int node2 = DTMDefaultBaseIterators.this.makeNodeIdentity(node);
                this._startNode = node2;
                if (this._includeSelf) {
                    node2--;
                }
                this._currentNode = node2;
                return resetPosition();
            }
            return this;
        }

        protected boolean isDescendant(int identity) {
            return DTMDefaultBaseIterators.this._parent(identity) >= this._startNode || this._startNode == identity;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x004d, code lost:
        
            r4._currentNode = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
        
            return -1;
         */
        @Override // org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r4 = this;
                int r0 = r4._startNode
                r1 = -1
                if (r0 != r1) goto L6
                return r1
            L6:
                boolean r0 = r4._includeSelf
                if (r0 == 0) goto L23
                int r0 = r4._currentNode
                int r0 = r0 + 1
                int r2 = r4._startNode
                if (r0 != r2) goto L23
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r0 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r1 = r4._currentNode
                int r1 = r1 + 1
                r4._currentNode = r1
                int r0 = r0.makeNodeHandle(r1)
                int r0 = r4.returnNode(r0)
                return r0
            L23:
                int r0 = r4._currentNode
            L25:
                int r0 = r0 + 1
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r2 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                short r2 = r2._type(r0)
                if (r1 == r2) goto L4d
                boolean r3 = r4.isDescendant(r0)
                if (r3 != 0) goto L36
                goto L4d
            L36:
                r3 = 2
                if (r3 == r2) goto L25
                r3 = 3
                if (r3 == r2) goto L25
                r3 = 13
                if (r3 == r2) goto L25
                r4._currentNode = r0
                org.apache.xml.dtm.ref.DTMDefaultBaseIterators r1 = org.apache.xml.dtm.ref.DTMDefaultBaseIterators.this
                int r1 = r1.makeNodeHandle(r0)
                int r1 = r4.returnNode(r1)
                return r1
            L4d:
                r4._currentNode = r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.DTMDefaultBaseIterators.DescendantIterator.next():int");
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            boolean temp = this._isRestartable;
            this._isRestartable = true;
            setStartNode(DTMDefaultBaseIterators.this.makeNodeHandle(this._startNode));
            this._isRestartable = temp;
            return this;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedDescendantIterator extends DescendantIterator {
        private final int _nodeType;

        public TypedDescendantIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.DescendantIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            if (this._startNode == -1) {
                return -1;
            }
            int node = this._currentNode;
            do {
                node++;
                int type = DTMDefaultBaseIterators.this._type(node);
                if (-1 == type || !isDescendant(node)) {
                    this._currentNode = -1;
                    return -1;
                }
                if (type == this._nodeType) {
                    break;
                }
            } while (DTMDefaultBaseIterators.this._exptype(node) != this._nodeType);
            this._currentNode = node;
            return returnNode(DTMDefaultBaseIterators.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class NthDescendantIterator extends DescendantIterator {
        int _pos;

        public NthDescendantIterator(int pos) {
            super();
            this._pos = pos;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.DescendantIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node;
            int child;
            int _nextsib;
            do {
                int node2 = super.next();
                if (node2 == -1) {
                    return -1;
                }
                node = DTMDefaultBaseIterators.this.makeNodeIdentity(node2);
                int parent = DTMDefaultBaseIterators.this._parent(node);
                child = DTMDefaultBaseIterators.this._firstch(parent);
                int pos = 0;
                do {
                    int type = DTMDefaultBaseIterators.this._type(child);
                    if (1 == type) {
                        pos++;
                    }
                    int type2 = this._pos;
                    if (pos >= type2) {
                        break;
                    }
                    _nextsib = DTMDefaultBaseIterators.this._nextsib(child);
                    child = _nextsib;
                } while (_nextsib != -1);
            } while (node != child);
            return node;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class SingletonIterator extends InternalAxisIteratorBase {
        private boolean _isConstant;

        public SingletonIterator(DTMDefaultBaseIterators this$0) {
            this(WalkerFactory.BIT_MATCH_PATTERN, false);
        }

        public SingletonIterator(DTMDefaultBaseIterators this$0, int node) {
            this(node, false);
        }

        public SingletonIterator(int node, boolean constant) {
            super();
            this._startNode = node;
            this._currentNode = node;
            this._isConstant = constant;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = DTMDefaultBaseIterators.this.getDocument();
            }
            if (this._isConstant) {
                this._currentNode = this._startNode;
                return resetPosition();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = node;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            if (this._isConstant) {
                this._currentNode = this._startNode;
                return resetPosition();
            }
            boolean temp = this._isRestartable;
            this._isRestartable = true;
            setStartNode(this._startNode);
            this._isRestartable = temp;
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int result = this._currentNode;
            this._currentNode = -1;
            return returnNode(result);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedSingletonIterator extends SingletonIterator {
        private final int _nodeType;

        public TypedSingletonIterator(int nodeType) {
            super(DTMDefaultBaseIterators.this);
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.SingletonIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int result = this._currentNode;
            int nodeType = this._nodeType;
            this._currentNode = -1;
            if (nodeType >= 14) {
                if (DTMDefaultBaseIterators.this.getExpandedTypeID(result) == nodeType) {
                    return returnNode(result);
                }
            } else if (DTMDefaultBaseIterators.this.getNodeType(result) == nodeType) {
                return returnNode(result);
            }
            return -1;
        }
    }
}
