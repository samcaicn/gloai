package org.apache.xml.dtm.ref.sax2dtm;

import java.util.Vector;
import javax.xml.transform.Source;
import org.apache.xalan.templates.Constants;
import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xml.dtm.DTMException;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.dtm.DTMWSFilter;
import org.apache.xml.dtm.ref.DTMDefaultBaseIterators;
import org.apache.xml.dtm.ref.ExtendedType;
import org.apache.xml.res.XMLErrorResources;
import org.apache.xml.res.XMLMessages;
import org.apache.xml.serializer.SerializationHandler;
import org.apache.xml.utils.FastStringBuffer;
import org.apache.xml.utils.SuballocatedIntVector;
import org.apache.xml.utils.XMLString;
import org.apache.xml.utils.XMLStringDefault;
import org.apache.xml.utils.XMLStringFactory;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class SAX2DTM2 extends SAX2DTM {
    private static final String EMPTY_STR = "";
    private static final XMLString EMPTY_XML_STR = new XMLStringDefault("");
    protected static final int TEXT_LENGTH_BITS = 10;
    protected static final int TEXT_LENGTH_MAX = 1023;
    protected static final int TEXT_OFFSET_BITS = 21;
    protected static final int TEXT_OFFSET_MAX = 2097151;
    protected int m_MASK;
    protected int m_SHIFT;
    protected int m_blocksize;
    protected boolean m_buildIdIndex;
    private int[][] m_exptype_map;
    private int[] m_exptype_map0;
    protected ExtendedType[] m_extendedTypes;
    private int[][] m_firstch_map;
    private int[] m_firstch_map0;
    private int m_maxNodeIndex;
    private int[][] m_nextsib_map;
    private int[] m_nextsib_map0;
    private int[][] m_parent_map;
    private int[] m_parent_map0;
    private int m_valueIndex;
    protected Vector m_values;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class ChildrenIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        public ChildrenIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int i = -1;
                if (node != -1) {
                    i = SAX2DTM2.this._firstch2(SAX2DTM2.this.makeNodeIdentity(node));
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
            this._currentNode = SAX2DTM2.this._nextsib2(node);
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class ParentIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        private int _nodeType;

        public ParentIterator() {
            super();
            this._nodeType = -1;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                if (node != -1) {
                    this._currentNode = SAX2DTM2.this._parent2(SAX2DTM2.this.makeNodeIdentity(node));
                } else {
                    this._currentNode = -1;
                }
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
            if (result == -1) {
                return -1;
            }
            if (this._nodeType == -1) {
                this._currentNode = -1;
                return returnNode(SAX2DTM2.this.makeNodeHandle(result));
            }
            if (this._nodeType >= 14) {
                if (this._nodeType == SAX2DTM2.this._exptype2(result)) {
                    this._currentNode = -1;
                    return returnNode(SAX2DTM2.this.makeNodeHandle(result));
                }
            } else if (this._nodeType == SAX2DTM2.this._type2(result)) {
                this._currentNode = -1;
                return returnNode(SAX2DTM2.this.makeNodeHandle(result));
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedChildrenIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        private final int _nodeType;

        public TypedChildrenIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int i = -1;
                if (node != -1) {
                    i = SAX2DTM2.this._firstch2(SAX2DTM2.this.makeNodeIdentity(this._startNode));
                }
                this._currentNode = i;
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
            int nodeType = this._nodeType;
            if (nodeType != 1) {
                while (node != -1 && SAX2DTM2.this._exptype2(node) != nodeType) {
                    node = SAX2DTM2.this._nextsib2(node);
                }
            } else {
                while (node != -1) {
                    int eType = SAX2DTM2.this._exptype2(node);
                    if (eType >= 14) {
                        break;
                    }
                    node = SAX2DTM2.this._nextsib2(node);
                }
            }
            if (node == -1) {
                this._currentNode = -1;
                return -1;
            }
            this._currentNode = SAX2DTM2.this._nextsib2(node);
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public int getNodeByPosition(int position) {
            if (position <= 0) {
                return -1;
            }
            int node = this._currentNode;
            int pos = 0;
            int nodeType = this._nodeType;
            if (nodeType != 1) {
                while (node != -1) {
                    if (SAX2DTM2.this._exptype2(node) == nodeType && (pos = pos + 1) == position) {
                        return SAX2DTM2.this.makeNodeHandle(node);
                    }
                    node = SAX2DTM2.this._nextsib2(node);
                }
                return -1;
            }
            while (node != -1) {
                if (SAX2DTM2.this._exptype2(node) >= 14 && (pos = pos + 1) == position) {
                    return SAX2DTM2.this.makeNodeHandle(node);
                }
                node = SAX2DTM2.this._nextsib2(node);
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class TypedRootIterator extends DTMDefaultBaseIterators.RootIterator {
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
            int node = this._startNode;
            int expType = SAX2DTM2.this._exptype2(SAX2DTM2.this.makeNodeIdentity(node));
            this._currentNode = node;
            if (this._nodeType >= 14) {
                if (this._nodeType == expType) {
                    return returnNode(node);
                }
            } else if (expType < 14) {
                if (expType == this._nodeType) {
                    return returnNode(node);
                }
            } else if (SAX2DTM2.this.m_extendedTypes[expType].getNodeType() == this._nodeType) {
                return returnNode(node);
            }
            return -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingSiblingIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        public FollowingSiblingIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = SAX2DTM2.this.makeNodeIdentity(node);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            this._currentNode = this._currentNode != -1 ? SAX2DTM2.this._nextsib2(this._currentNode) : -1;
            return returnNode(SAX2DTM2.this.makeNodeHandle(this._currentNode));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedFollowingSiblingIterator extends FollowingSiblingIterator {
        private final int _nodeType;

        public TypedFollowingSiblingIterator(int type) {
            super();
            this._nodeType = type;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        
            if (r5.this$0._exptype2(r0) == r2) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
        
            r5._currentNode = r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
        
            if (r0 != (-1)) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        
            return returnNode(r5.this$0.makeNodeHandle(r0));
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x001f, code lost:
        
            r3 = r5.this$0._nextsib2(r0);
            r0 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0026, code lost:
        
            if (r3 == (-1)) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
        
            if (r5.this$0._exptype2(r0) >= 14) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x000b, code lost:
        
            if (r2 != 1) goto L7;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        
            r3 = r5.this$0._nextsib2(r0);
            r0 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
        
            if (r3 == (-1)) goto L22;
         */
        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.FollowingSiblingIterator, org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r5 = this;
                int r0 = r5._currentNode
                r1 = -1
                if (r0 != r1) goto L6
                return r1
            L6:
                int r0 = r5._currentNode
                int r2 = r5._nodeType
                r3 = 1
                if (r2 == r3) goto L1f
            Ld:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._nextsib2(r0)
                r0 = r3
                if (r3 == r1) goto L33
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._exptype2(r0)
                if (r3 == r2) goto L33
                goto Ld
            L1f:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._nextsib2(r0)
                r0 = r3
                if (r3 == r1) goto L33
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._exptype2(r0)
                r4 = 14
                if (r3 >= r4) goto L33
                goto L1f
            L33:
                r5._currentNode = r0
                if (r0 != r1) goto L38
                goto L42
            L38:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r1 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r1 = r1.makeNodeHandle(r0)
                int r1 = r5.returnNode(r1)
            L42:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.TypedFollowingSiblingIterator.next():int");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class AttributeIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        public AttributeIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = SAX2DTM2.this.getFirstAttributeIdentity(SAX2DTM2.this.makeNodeIdentity(node));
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
            this._currentNode = SAX2DTM2.this.getNextAttributeIdentity(node);
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedAttributeIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        private final int _nodeType;

        public TypedAttributeIterator(int nodeType) {
            super();
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (this._isRestartable) {
                this._startNode = node;
                this._currentNode = SAX2DTM2.this.getTypedAttribute(node, this._nodeType);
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
    public class PrecedingSiblingIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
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
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int node2 = SAX2DTM2.this.makeNodeIdentity(node);
                this._startNodeID = node2;
                if (node2 == -1) {
                    this._currentNode = node2;
                    return resetPosition();
                }
                int type = SAX2DTM2.this._type2(node2);
                if (2 == type || 13 == type) {
                    this._currentNode = node2;
                } else {
                    this._currentNode = SAX2DTM2.this._parent2(node2);
                    if (-1 != this._currentNode) {
                        this._currentNode = SAX2DTM2.this._firstch2(this._currentNode);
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
            this._currentNode = SAX2DTM2.this._nextsib2(node);
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedPrecedingSiblingIterator extends PrecedingSiblingIterator {
        private final int _nodeType;

        public TypedPrecedingSiblingIterator(int type) {
            super();
            this._nodeType = type;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
        
            if (r0 != r2) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        
            r6._currentNode = r6.this$0._nextsib2(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0049, code lost:
        
            return returnNode(r6.this$0.makeNodeHandle(r0));
         */
        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.PrecedingSiblingIterator, org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r6 = this;
                int r0 = r6._currentNode
                int r1 = r6._nodeType
                int r2 = r6._startNodeID
                r3 = 1
                r4 = -1
                if (r1 == r3) goto L1d
            La:
                if (r0 == r4) goto L32
                if (r0 == r2) goto L32
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._exptype2(r0)
                if (r3 == r1) goto L32
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r0 = r3._nextsib2(r0)
                goto La
            L1d:
                if (r0 == r4) goto L32
                if (r0 == r2) goto L32
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._exptype2(r0)
                r5 = 14
                if (r3 >= r5) goto L32
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r0 = r3._nextsib2(r0)
                goto L1d
            L32:
                if (r0 == r4) goto L4a
                if (r0 != r2) goto L37
                goto L4a
            L37:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3._nextsib2(r0)
                r6._currentNode = r3
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3.makeNodeHandle(r0)
                int r3 = r6.returnNode(r3)
                return r3
            L4a:
                r6._currentNode = r4
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.TypedPrecedingSiblingIterator.next():int");
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public int getLast() {
            if (this._last != -1) {
                return this._last;
            }
            setMark();
            int node = this._currentNode;
            int nodeType = this._nodeType;
            int startNodeID = this._startNodeID;
            int last = 0;
            if (nodeType != 1) {
                while (node != -1 && node != startNodeID) {
                    if (SAX2DTM2.this._exptype2(node) == nodeType) {
                        last++;
                    }
                    node = SAX2DTM2.this._nextsib2(node);
                }
            } else {
                while (node != -1 && node != startNodeID) {
                    if (SAX2DTM2.this._exptype2(node) >= 14) {
                        last++;
                    }
                    node = SAX2DTM2.this._nextsib2(node);
                }
            }
            gotoMark();
            this._last = last;
            return last;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class PrecedingIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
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
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                int node2 = SAX2DTM2.this.makeNodeIdentity(node);
                if (SAX2DTM2.this._type2(node2) == 2) {
                    node2 = SAX2DTM2.this._parent2(node2);
                }
                this._startNode = node2;
                int index = 0;
                this._stack[0] = node2;
                int parent = node2;
                while (true) {
                    int _parent2 = SAX2DTM2.this._parent2(parent);
                    parent = _parent2;
                    if (_parent2 == -1) {
                        break;
                    }
                    index++;
                    if (index == this._stack.length) {
                        int[] stack = new int[index * 2];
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
            int i = this._currentNode;
            while (true) {
                this._currentNode = i + 1;
                if (this._sp >= 0) {
                    if (this._currentNode < this._stack[this._sp]) {
                        int type = SAX2DTM2.this._type2(this._currentNode);
                        if (type != 2 && type != 13) {
                            return returnNode(SAX2DTM2.this.makeNodeHandle(this._currentNode));
                        }
                    } else {
                        this._sp--;
                    }
                    i = this._currentNode;
                } else {
                    return -1;
                }
            }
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

        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.PrecedingIterator, org.apache.xml.dtm.DTMAxisIterator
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
                    } else if (SAX2DTM2.this._exptype2(node) == nodeType) {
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
                        int expType = SAX2DTM2.this._exptype2(node);
                        if (expType < 14) {
                            if (expType == nodeType) {
                                break;
                            }
                        } else if (SAX2DTM2.this.m_extendedTypes[expType].getNodeType() == nodeType) {
                            break;
                        }
                    }
                }
            }
            this._currentNode = node;
            if (node == -1) {
                return -1;
            }
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class FollowingIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        public FollowingIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            int first;
            int first2;
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                this._startNode = node;
                int node2 = SAX2DTM2.this.makeNodeIdentity(node);
                int type = SAX2DTM2.this._type2(node2);
                if ((2 == type || 13 == type) && -1 != (first = SAX2DTM2.this._firstch2((node2 = SAX2DTM2.this._parent2(node2))))) {
                    this._currentNode = SAX2DTM2.this.makeNodeHandle(first);
                    return resetPosition();
                }
                do {
                    first2 = SAX2DTM2.this._nextsib2(node2);
                    if (-1 == first2) {
                        node2 = SAX2DTM2.this._parent2(node2);
                    }
                    if (-1 != first2) {
                        break;
                    }
                } while (-1 != node2);
                this._currentNode = SAX2DTM2.this.makeNodeHandle(first2);
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int node = this._currentNode;
            int current = SAX2DTM2.this.makeNodeIdentity(node);
            while (true) {
                current++;
                int type = SAX2DTM2.this._type2(current);
                if (-1 == type) {
                    this._currentNode = -1;
                    return returnNode(node);
                }
                if (2 != type && 13 != type) {
                    this._currentNode = SAX2DTM2.this.makeNodeHandle(current);
                    return returnNode(node);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedFollowingIterator extends FollowingIterator {
        private final int _nodeType;

        public TypedFollowingIterator(int type) {
            super();
            this._nodeType = type;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
        
            if (r7 == (-1)) goto L11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        
            r8 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
        
            r1 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (r2 == (-1)) goto L37;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        
            if (r9.this$0._exptype2(r2) != r0) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
        
            r9._currentNode = r9.this$0.makeNodeHandle(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0063, code lost:
        
            if (r2 != (-1)) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        
            return returnNode(r9.this$0.makeNodeHandle(r2));
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0026, code lost:
        
            r8 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:2:0x0010, code lost:
        
            if (r0 >= 14) goto L4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0033, code lost:
        
            r2 = r1;
            r6 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0035, code lost:
        
            r6 = r6 + 1;
            r7 = r9.this$0._type2(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x003d, code lost:
        
            if (r7 == (-1)) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x003f, code lost:
        
            if (2 == r7) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0041, code lost:
        
            if (13 == r7) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0043, code lost:
        
            if (r7 == (-1)) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0045, code lost:
        
            r8 = r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0048, code lost:
        
            r1 = r8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:3:0x0012, code lost:
        
            r2 = r1;
            r6 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0049, code lost:
        
            if (r2 == (-1)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0051, code lost:
        
            if (r9.this$0._exptype2(r2) == r0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0059, code lost:
        
            if (r9.this$0._type2(r2) != r0) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0047, code lost:
        
            r8 = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
        
            r6 = r6 + 1;
            r7 = r9.this$0._type2(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
        
            if (r7 == (-1)) goto L39;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
        
            if (2 == r7) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
        
            if (13 == r7) goto L44;
         */
        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.FollowingIterator, org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r9 = this;
                int r0 = r9._nodeType
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r1 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r2 = r9._currentNode
                int r1 = r1.makeNodeIdentity(r2)
                r2 = 14
                r3 = 13
                r4 = 2
                r5 = -1
                if (r0 < r2) goto L33
            L12:
                r2 = r1
                r6 = r2
            L14:
                int r6 = r6 + 1
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r7 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r7 = r7._type2(r6)
                if (r7 == r5) goto L22
                if (r4 == r7) goto L14
                if (r3 == r7) goto L14
            L22:
                if (r7 == r5) goto L26
                r8 = r6
                goto L27
            L26:
                r8 = r5
            L27:
                r1 = r8
                if (r2 == r5) goto L5b
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r8 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r8 = r8._exptype2(r2)
                if (r8 != r0) goto L12
                goto L5b
            L33:
                r2 = r1
                r6 = r2
            L35:
                int r6 = r6 + 1
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r7 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r7 = r7._type2(r6)
                if (r7 == r5) goto L43
                if (r4 == r7) goto L35
                if (r3 == r7) goto L35
            L43:
                if (r7 == r5) goto L47
                r8 = r6
                goto L48
            L47:
                r8 = r5
            L48:
                r1 = r8
                if (r2 == r5) goto L5b
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r8 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r8 = r8._exptype2(r2)
                if (r8 == r0) goto L5b
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r8 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r8 = r8._type2(r2)
                if (r8 != r0) goto L33
            L5b:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3.makeNodeHandle(r1)
                r9._currentNode = r3
                if (r2 != r5) goto L66
                goto L70
            L66:
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r3 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r3 = r3.makeNodeHandle(r2)
                int r5 = r9.returnNode(r3)
            L70:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.TypedFollowingIterator.next():int");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class AncestorIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        private static final int m_blocksize = 32;
        int[] m_ancestors;
        int m_ancestorsPos;
        int m_markedPos;
        int m_realStartNode;
        int m_size;

        public AncestorIterator() {
            super();
            this.m_ancestors = new int[32];
            this.m_size = 0;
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
                node = SAX2DTM2.this.getDocument();
            }
            this.m_realStartNode = node;
            if (this._isRestartable) {
                int nodeID = SAX2DTM2.this.makeNodeIdentity(node);
                this.m_size = 0;
                int i = -1;
                if (nodeID == -1) {
                    this._currentNode = -1;
                    this.m_ancestorsPos = 0;
                    return this;
                }
                if (!this._includeSelf) {
                    nodeID = SAX2DTM2.this._parent2(nodeID);
                    node = SAX2DTM2.this.makeNodeHandle(nodeID);
                }
                this._startNode = node;
                while (nodeID != -1) {
                    if (this.m_size >= this.m_ancestors.length) {
                        int[] newAncestors = new int[this.m_size * 2];
                        System.arraycopy(this.m_ancestors, 0, newAncestors, 0, this.m_ancestors.length);
                        this.m_ancestors = newAncestors;
                    }
                    int[] newAncestors2 = this.m_ancestors;
                    int i2 = this.m_size;
                    this.m_size = i2 + 1;
                    newAncestors2[i2] = node;
                    nodeID = SAX2DTM2.this._parent2(nodeID);
                    node = SAX2DTM2.this.makeNodeHandle(nodeID);
                }
                this.m_ancestorsPos = this.m_size - 1;
                if (this.m_ancestorsPos >= 0) {
                    i = this.m_ancestors[this.m_ancestorsPos];
                }
                this._currentNode = i;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            this.m_ancestorsPos = this.m_size - 1;
            this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors[this.m_ancestorsPos] : -1;
            return resetPosition();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int next = this._currentNode;
            int pos = this.m_ancestorsPos - 1;
            this.m_ancestorsPos = pos;
            this._currentNode = pos >= 0 ? this.m_ancestors[this.m_ancestorsPos] : -1;
            return returnNode(next);
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void setMark() {
            this.m_markedPos = this.m_ancestorsPos;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.InternalAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public void gotoMark() {
            this.m_ancestorsPos = this.m_markedPos;
            this._currentNode = this.m_ancestorsPos >= 0 ? this.m_ancestors[this.m_ancestorsPos] : -1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedAncestorIterator extends AncestorIterator {
        private final int _nodeType;

        public TypedAncestorIterator(int type) {
            super();
            this._nodeType = type;
        }

        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.AncestorIterator, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            this.m_realStartNode = node;
            if (this._isRestartable) {
                int nodeID = SAX2DTM2.this.makeNodeIdentity(node);
                this.m_size = 0;
                int i = -1;
                if (nodeID == -1) {
                    this._currentNode = -1;
                    this.m_ancestorsPos = 0;
                    return this;
                }
                int nodeType = this._nodeType;
                if (!this._includeSelf) {
                    nodeID = SAX2DTM2.this._parent2(nodeID);
                    node = SAX2DTM2.this.makeNodeHandle(nodeID);
                }
                this._startNode = node;
                if (nodeType >= 14) {
                    while (nodeID != -1) {
                        if (SAX2DTM2.this._exptype2(nodeID) == nodeType) {
                            if (this.m_size >= this.m_ancestors.length) {
                                int[] newAncestors = new int[this.m_size * 2];
                                System.arraycopy(this.m_ancestors, 0, newAncestors, 0, this.m_ancestors.length);
                                this.m_ancestors = newAncestors;
                            }
                            int[] newAncestors2 = this.m_ancestors;
                            int i2 = this.m_size;
                            this.m_size = i2 + 1;
                            newAncestors2[i2] = SAX2DTM2.this.makeNodeHandle(nodeID);
                        }
                        nodeID = SAX2DTM2.this._parent2(nodeID);
                    }
                } else {
                    while (nodeID != -1) {
                        int eType = SAX2DTM2.this._exptype2(nodeID);
                        if ((eType < 14 && eType == nodeType) || (eType >= 14 && SAX2DTM2.this.m_extendedTypes[eType].getNodeType() == nodeType)) {
                            if (this.m_size >= this.m_ancestors.length) {
                                int[] newAncestors3 = new int[this.m_size * 2];
                                System.arraycopy(this.m_ancestors, 0, newAncestors3, 0, this.m_ancestors.length);
                                this.m_ancestors = newAncestors3;
                            }
                            int[] newAncestors4 = this.m_ancestors;
                            int i3 = this.m_size;
                            this.m_size = i3 + 1;
                            newAncestors4[i3] = SAX2DTM2.this.makeNodeHandle(nodeID);
                        }
                        nodeID = SAX2DTM2.this._parent2(nodeID);
                    }
                }
                this.m_ancestorsPos = this.m_size - 1;
                if (this.m_ancestorsPos >= 0) {
                    i = this.m_ancestors[this.m_ancestorsPos];
                }
                this._currentNode = i;
                return resetPosition();
            }
            return this;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public int getNodeByPosition(int position) {
            if (position > 0 && position <= this.m_size) {
                return this.m_ancestors[position - 1];
            }
            return -1;
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public int getLast() {
            return this.m_size;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public class DescendantIterator extends DTMDefaultBaseIterators.InternalAxisIteratorBase {
        public DescendantIterator() {
            super();
        }

        @Override // org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator setStartNode(int node) {
            if (node == 0) {
                node = SAX2DTM2.this.getDocument();
            }
            if (this._isRestartable) {
                int node2 = SAX2DTM2.this.makeNodeIdentity(node);
                this._startNode = node2;
                if (this._includeSelf) {
                    node2--;
                }
                this._currentNode = node2;
                return resetPosition();
            }
            return this;
        }

        protected final boolean isDescendant(int identity) {
            return SAX2DTM2.this._parent2(identity) >= this._startNode || this._startNode == identity;
        }

        /* JADX WARN: Code restructure failed: missing block: B:46:0x006c, code lost:
        
            r9._currentNode = -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x006e, code lost:
        
            return -1;
         */
        @Override // org.apache.xml.dtm.DTMAxisIterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int next() {
            /*
                r9 = this;
                int r0 = r9._startNode
                r1 = -1
                if (r0 != r1) goto L6
                return r1
            L6:
                boolean r2 = r9._includeSelf
                if (r2 == 0) goto L21
                int r2 = r9._currentNode
                int r2 = r2 + 1
                if (r2 != r0) goto L21
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r1 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r2 = r9._currentNode
                int r2 = r2 + 1
                r9._currentNode = r2
                int r1 = r1.makeNodeHandle(r2)
                int r1 = r9.returnNode(r1)
                return r1
            L21:
                int r2 = r9._currentNode
                r3 = 13
                r4 = 2
                r5 = 3
                if (r0 != 0) goto L48
            L29:
                int r2 = r2 + 1
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r6 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r6 = r6._exptype2(r2)
                if (r1 != r6) goto L36
                r9._currentNode = r1
                return r1
            L36:
                if (r6 == r5) goto L29
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r7 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                org.apache.xml.dtm.ref.ExtendedType[] r7 = r7.m_extendedTypes
                r7 = r7[r6]
                int r7 = r7.getNodeType()
                r8 = r7
                if (r7 == r4) goto L29
                if (r8 == r3) goto L29
                goto L5f
            L48:
                int r2 = r2 + 1
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r6 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r8 = r6._type2(r2)
                if (r1 == r8) goto L6c
                boolean r6 = r9.isDescendant(r2)
                if (r6 != 0) goto L59
                goto L6c
            L59:
                if (r4 == r8) goto L48
                if (r5 == r8) goto L48
                if (r3 == r8) goto L48
            L5f:
                r9._currentNode = r2
                org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2 r1 = org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.this
                int r1 = r1.makeNodeHandle(r2)
                int r1 = r9.returnNode(r1)
                return r1
            L6c:
                r9._currentNode = r1
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.DescendantIterator.next():int");
        }

        @Override // org.apache.xml.dtm.ref.DTMAxisIteratorBase, org.apache.xml.dtm.DTMAxisIterator
        public DTMAxisIterator reset() {
            boolean temp = this._isRestartable;
            this._isRestartable = true;
            setStartNode(SAX2DTM2.this.makeNodeHandle(this._startNode));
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

        @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.DescendantIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int expType;
            int startNode = this._startNode;
            if (this._startNode == -1) {
                return -1;
            }
            int node = this._currentNode;
            int nodeType = this._nodeType;
            if (nodeType == 1) {
                if (startNode != 0) {
                    while (true) {
                        node++;
                        int expType2 = SAX2DTM2.this._exptype2(node);
                        if (-1 != expType2 && (SAX2DTM2.this._parent2(node) >= startNode || startNode == node)) {
                            if (expType2 >= 14 && SAX2DTM2.this.m_extendedTypes[expType2].getNodeType() == 1) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    this._currentNode = -1;
                    return -1;
                }
                while (true) {
                    node++;
                    int expType3 = SAX2DTM2.this._exptype2(node);
                    if (-1 == expType3) {
                        this._currentNode = -1;
                        return -1;
                    }
                    if (expType3 >= 14 && SAX2DTM2.this.m_extendedTypes[expType3].getNodeType() == 1) {
                        break;
                    }
                }
                this._currentNode = node;
                return returnNode(SAX2DTM2.this.makeNodeHandle(node));
            }
            do {
                node++;
                expType = SAX2DTM2.this._exptype2(node);
                if (-1 == expType || (SAX2DTM2.this._parent2(node) < startNode && startNode != node)) {
                    this._currentNode = -1;
                    return -1;
                }
            } while (expType != nodeType);
            this._currentNode = node;
            return returnNode(SAX2DTM2.this.makeNodeHandle(node));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public final class TypedSingletonIterator extends DTMDefaultBaseIterators.SingletonIterator {
        private final int _nodeType;

        public TypedSingletonIterator(int nodeType) {
            super(SAX2DTM2.this);
            this._nodeType = nodeType;
        }

        @Override // org.apache.xml.dtm.ref.DTMDefaultBaseIterators.SingletonIterator, org.apache.xml.dtm.DTMAxisIterator
        public int next() {
            int result = this._currentNode;
            if (result == -1) {
                return -1;
            }
            this._currentNode = -1;
            if (this._nodeType >= 14) {
                if (SAX2DTM2.this._exptype2(SAX2DTM2.this.makeNodeIdentity(result)) == this._nodeType) {
                    return returnNode(result);
                }
            } else if (SAX2DTM2.this._type2(SAX2DTM2.this.makeNodeIdentity(result)) == this._nodeType) {
                return returnNode(result);
            }
            return -1;
        }
    }

    public SAX2DTM2(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing) {
        this(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing, 512, true, true, false);
    }

    public SAX2DTM2(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing, int blocksize, boolean usePrevsib, boolean buildIdIndex, boolean newNameTable) {
        super(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing, blocksize, usePrevsib, newNameTable);
        this.m_valueIndex = 0;
        this.m_buildIdIndex = true;
        int shift = 0;
        int blocksize2 = blocksize;
        while (true) {
            int i = blocksize2 >>> 1;
            blocksize2 = i;
            if (i == 0) {
                this.m_blocksize = 1 << shift;
                this.m_SHIFT = shift;
                this.m_MASK = this.m_blocksize - 1;
                this.m_buildIdIndex = buildIdIndex;
                this.m_values = new Vector(32, 512);
                this.m_maxNodeIndex = 65536;
                this.m_exptype_map0 = this.m_exptype.getMap0();
                this.m_nextsib_map0 = this.m_nextsib.getMap0();
                this.m_firstch_map0 = this.m_firstch.getMap0();
                this.m_parent_map0 = this.m_parent.getMap0();
                return;
            }
            shift++;
        }
    }

    @Override // org.apache.xml.dtm.ref.DTMDefaultBase
    public final int _exptype(int identity) {
        return this.m_exptype.elementAt(identity);
    }

    public final int _exptype2(int identity) {
        if (identity < this.m_blocksize) {
            return this.m_exptype_map0[identity];
        }
        return this.m_exptype_map[identity >>> this.m_SHIFT][this.m_MASK & identity];
    }

    public final int _nextsib2(int identity) {
        if (identity < this.m_blocksize) {
            return this.m_nextsib_map0[identity];
        }
        return this.m_nextsib_map[identity >>> this.m_SHIFT][this.m_MASK & identity];
    }

    public final int _firstch2(int identity) {
        if (identity < this.m_blocksize) {
            return this.m_firstch_map0[identity];
        }
        return this.m_firstch_map[identity >>> this.m_SHIFT][this.m_MASK & identity];
    }

    public final int _parent2(int identity) {
        if (identity < this.m_blocksize) {
            return this.m_parent_map0[identity];
        }
        return this.m_parent_map[identity >>> this.m_SHIFT][this.m_MASK & identity];
    }

    public final int _type2(int identity) {
        int eType;
        if (identity < this.m_blocksize) {
            eType = this.m_exptype_map0[identity];
        } else {
            eType = this.m_exptype_map[identity >>> this.m_SHIFT][this.m_MASK & identity];
        }
        if (-1 == eType) {
            return -1;
        }
        return this.m_extendedTypes[eType].getNodeType();
    }

    public final int getExpandedTypeID2(int nodeHandle) {
        int nodeID = makeNodeIdentity(nodeHandle);
        if (nodeID == -1) {
            return -1;
        }
        if (nodeID < this.m_blocksize) {
            return this.m_exptype_map0[nodeID];
        }
        return this.m_exptype_map[nodeID >>> this.m_SHIFT][this.m_MASK & nodeID];
    }

    public final int _exptype2Type(int exptype) {
        if (-1 == exptype) {
            return -1;
        }
        return this.m_extendedTypes[exptype].getNodeType();
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM
    public int getIdForNamespace(String uri) {
        int index = this.m_values.indexOf(uri);
        if (index < 0) {
            this.m_values.addElement(uri);
            int i = this.m_valueIndex;
            this.m_valueIndex = i + 1;
            return i;
        }
        return index;
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ContentHandler
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        boolean z;
        int nodeType;
        String valString;
        int val;
        int prefixIndex;
        int nDecls;
        int elemNode;
        charactersFlush();
        int exName = this.m_expandedNameTable.getExpandedTypeID(uri, localName, 1);
        int prefixIndex2 = qName.length() != localName.length() ? this.m_valuesOrPrefixes.stringToIndex(qName) : 0;
        int elemNode2 = addNode(1, exName, this.m_parents.peek(), this.m_previous, prefixIndex2, true);
        if (this.m_indexing) {
            indexNode(exName, elemNode2);
        }
        this.m_parents.push(elemNode2);
        int startDecls = this.m_contextIndexes.peek();
        int nDecls2 = this.m_prefixMappings.size();
        if (!this.m_pastFirstElement) {
            int exName2 = this.m_expandedNameTable.getExpandedTypeID(null, "xml", 13);
            this.m_values.addElement("http://www.w3.org/XML/1998/namespace");
            int val2 = this.m_valueIndex;
            this.m_valueIndex = val2 + 1;
            addNode(13, exName2, elemNode2, -1, val2, false);
            this.m_pastFirstElement = true;
            exName = exName2;
        }
        for (int i = startDecls; i < nDecls2; i += 2) {
            String prefix = (String) this.m_prefixMappings.elementAt(i);
            if (prefix != null) {
                String declURL = (String) this.m_prefixMappings.elementAt(i + 1);
                int exName3 = this.m_expandedNameTable.getExpandedTypeID(null, prefix, 13);
                this.m_values.addElement(declURL);
                int val3 = this.m_valueIndex;
                this.m_valueIndex = val3 + 1;
                addNode(13, exName3, elemNode2, -1, val3, false);
                exName = exName3;
            }
        }
        int n = attributes.getLength();
        int exName4 = 0;
        while (exName4 < n) {
            String attrUri = attributes.getURI(exName4);
            String attrQName = attributes.getQName(exName4);
            String valString2 = attributes.getValue(exName4);
            String attrLocalName = attributes.getLocalName(exName4);
            if (attrQName != null && (attrQName.equals("xmlns") || attrQName.startsWith(Constants.ATTRNAME_XMLNS))) {
                if (declAlreadyDeclared(getPrefix(attrQName, attrUri))) {
                    nDecls = nDecls2;
                    elemNode = elemNode2;
                    exName4++;
                    nDecls2 = nDecls;
                    elemNode2 = elemNode;
                } else {
                    nodeType = 13;
                }
            } else {
                if (this.m_buildIdIndex && attributes.getType(exName4).equalsIgnoreCase("ID")) {
                    setIDAttribute(valString2, elemNode2);
                }
                nodeType = 2;
            }
            if (valString2 != null) {
                valString = valString2;
            } else {
                valString = "";
            }
            this.m_values.addElement(valString);
            int val4 = this.m_valueIndex;
            this.m_valueIndex = val4 + 1;
            if (attrLocalName.length() == attrQName.length()) {
                val = val4;
                prefixIndex = prefixIndex2;
            } else {
                int prefixIndex3 = this.m_valuesOrPrefixes.stringToIndex(attrQName);
                int dataIndex = this.m_data.size();
                this.m_data.addElement(prefixIndex3);
                this.m_data.addElement(val4);
                val = -dataIndex;
                prefixIndex = prefixIndex3;
            }
            nDecls = nDecls2;
            elemNode = elemNode2;
            addNode(nodeType, this.m_expandedNameTable.getExpandedTypeID(attrUri, attrLocalName, nodeType), elemNode2, -1, val, false);
            prefixIndex2 = prefixIndex;
            exName4++;
            nDecls2 = nDecls;
            elemNode2 = elemNode;
        }
        int elemNode3 = elemNode2;
        if (this.m_wsfilter != null) {
            short wsv = this.m_wsfilter.getShouldStripSpace(makeNodeHandle(elemNode3), this);
            if (3 == wsv) {
                z = getShouldStripWhitespace();
            } else {
                z = 2 == wsv;
            }
            boolean shouldStrip = z;
            pushShouldStripWhitespace(shouldStrip);
        }
        this.m_previous = -1;
        this.m_contextIndexes.push(this.m_prefixMappings.size());
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ContentHandler
    public void endElement(String uri, String localName, String qName) throws SAXException {
        charactersFlush();
        this.m_contextIndexes.quickPop(1);
        int topContextIndex = this.m_contextIndexes.peek();
        if (topContextIndex != this.m_prefixMappings.size()) {
            this.m_prefixMappings.setSize(topContextIndex);
        }
        this.m_previous = this.m_parents.pop();
        popShouldStripWhitespace();
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ext.LexicalHandler
    public void comment(char[] ch, int start, int length) throws SAXException {
        if (this.m_insideDTD) {
            return;
        }
        charactersFlush();
        this.m_values.addElement(new String(ch, start, length));
        int dataIndex = this.m_valueIndex;
        this.m_valueIndex = dataIndex + 1;
        this.m_previous = addNode(8, 8, this.m_parents.peek(), this.m_previous, dataIndex, false);
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        int doc = addNode(9, 9, -1, -1, 0, true);
        this.m_parents.push(doc);
        this.m_previous = -1;
        this.m_contextIndexes.push(this.m_prefixMappings.size());
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        super.endDocument();
        this.m_exptype.addElement(-1);
        this.m_parent.addElement(-1);
        this.m_nextsib.addElement(-1);
        this.m_firstch.addElement(-1);
        this.m_extendedTypes = this.m_expandedNameTable.getExtendedTypes();
        this.m_exptype_map = this.m_exptype.getMap();
        this.m_nextsib_map = this.m_nextsib.getMap();
        this.m_firstch_map = this.m_firstch.getMap();
        this.m_parent_map = this.m_parent.getMap();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        return r0;
     */
    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final int addNode(int r4, int r5, int r6, int r7, int r8, boolean r9) {
        /*
            r3 = this;
            int r0 = r3.m_size
            int r1 = r0 + 1
            r3.m_size = r1
            int r1 = r3.m_maxNodeIndex
            if (r0 != r1) goto L14
            r3.addNewDTMID(r0)
            int r1 = r3.m_maxNodeIndex
            r2 = 65536(0x10000, float:9.18355E-41)
            int r1 = r1 + r2
            r3.m_maxNodeIndex = r1
        L14:
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_firstch
            r2 = -1
            r1.addElement(r2)
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_nextsib
            r1.addElement(r2)
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_parent
            r1.addElement(r6)
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_exptype
            r1.addElement(r5)
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_dataOrQName
            r1.addElement(r8)
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_prevsib
            if (r1 == 0) goto L37
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_prevsib
            r1.addElement(r7)
        L37:
            org.xml.sax.Locator r1 = r3.m_locator
            if (r1 == 0) goto L42
            boolean r1 = r3.m_useSourceLocationProperty
            if (r1 == 0) goto L42
            r3.setSourceLocation()
        L42:
            switch(r4) {
                case 2: goto L51;
                case 13: goto L4d;
                default: goto L45;
            }
        L45:
            if (r2 == r7) goto L52
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_nextsib
            r1.setElementAt(r0, r7)
            goto L59
        L4d:
            r3.declareNamespaceInContext(r6, r0)
            goto L59
        L51:
            goto L59
        L52:
            if (r2 == r6) goto L59
            org.apache.xml.utils.SuballocatedIntVector r1 = r3.m_firstch
            r1.setElementAt(r0, r6)
        L59:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.addNode(int, int, int, int, int, boolean):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM
    public final void charactersFlush() {
        if (this.m_textPendingStart >= 0) {
            int length = this.m_chars.size() - this.m_textPendingStart;
            boolean doStrip = false;
            if (getShouldStripWhitespace()) {
                doStrip = this.m_chars.isWhitespace(this.m_textPendingStart, length);
            }
            if (doStrip) {
                this.m_chars.setLength(this.m_textPendingStart);
            } else if (length > 0) {
                if (length <= TEXT_LENGTH_MAX && this.m_textPendingStart <= TEXT_OFFSET_MAX) {
                    this.m_previous = addNode(this.m_coalescedTextType, 3, this.m_parents.peek(), this.m_previous, length + (this.m_textPendingStart << 10), false);
                } else {
                    int dataIndex = this.m_data.size();
                    this.m_previous = addNode(this.m_coalescedTextType, 3, this.m_parents.peek(), this.m_previous, -dataIndex, false);
                    this.m_data.addElement(this.m_textPendingStart);
                    this.m_data.addElement(length);
                }
            }
            this.m_textPendingStart = -1;
            this.m_coalescedTextType = 3;
            this.m_textType = 3;
        }
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.xml.sax.ContentHandler
    public void processingInstruction(String target, String data) throws SAXException {
        charactersFlush();
        int dataIndex = this.m_data.size();
        this.m_previous = addNode(7, 7, this.m_parents.peek(), this.m_previous, -dataIndex, false);
        this.m_data.addElement(this.m_valuesOrPrefixes.stringToIndex(target));
        this.m_values.addElement(data);
        SuballocatedIntVector suballocatedIntVector = this.m_data;
        int i = this.m_valueIndex;
        this.m_valueIndex = i + 1;
        suballocatedIntVector.addElement(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
    
        if (13 == r2) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        return makeNodeHandle(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0021, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (1 != _type2(r0)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        r0 = r0 + 1;
        r2 = _type2(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r2 != 2) goto L11;
     */
    @Override // org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getFirstAttribute(int r6) {
        /*
            r5 = this;
            int r0 = r5.makeNodeIdentity(r6)
            r1 = -1
            if (r0 != r1) goto L8
            return r1
        L8:
            int r2 = r5._type2(r0)
            r3 = 1
            if (r3 != r2) goto L21
        Lf:
            int r0 = r0 + r3
            int r2 = r5._type2(r0)
            r4 = 2
            if (r2 != r4) goto L1c
            int r1 = r5.makeNodeHandle(r0)
            return r1
        L1c:
            r4 = 13
            if (r4 == r2) goto Lf
        L21:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.getFirstAttribute(int):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if (13 == r1) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0013, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0019, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
    
        if (1 != _type2(r5)) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
    
        r5 = r5 + 1;
        r1 = _type2(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0011, code lost:
    
        if (r1 != 2) goto L10;
     */
    @Override // org.apache.xml.dtm.ref.DTMDefaultBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getFirstAttributeIdentity(int r5) {
        /*
            r4 = this;
            r0 = -1
            if (r5 != r0) goto L4
            return r0
        L4:
            int r1 = r4._type2(r5)
            r2 = 1
            if (r2 != r1) goto L19
        Lb:
            int r5 = r5 + r2
            int r1 = r4._type2(r5)
            r3 = 2
            if (r1 != r3) goto L14
            return r5
        L14:
            r3 = 13
            if (r3 == r1) goto Lb
        L19:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.sax2dtm.SAX2DTM2.getFirstAttributeIdentity(int):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xml.dtm.ref.DTMDefaultBase
    public int getNextAttributeIdentity(int identity) {
        int type;
        do {
            identity++;
            type = _type2(identity);
            if (type == 2) {
                return identity;
            }
        } while (type == 13);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xml.dtm.ref.DTMDefaultBase
    public final int getTypedAttribute(int nodeHandle, int attType) {
        int nodeID = makeNodeIdentity(nodeHandle);
        if (nodeID != -1 && 1 == _type2(nodeID)) {
            while (true) {
                nodeID++;
                int expType = _exptype2(nodeID);
                if (expType == -1) {
                    return -1;
                }
                int type = this.m_extendedTypes[expType].getNodeType();
                if (type == 2) {
                    if (expType == attType) {
                        return makeNodeHandle(nodeID);
                    }
                } else if (13 != type) {
                    break;
                }
            }
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public String getLocalName(int nodeHandle) {
        int expType = _exptype(makeNodeIdentity(nodeHandle));
        if (expType == 7) {
            int dataIndex = _dataOrQName(makeNodeIdentity(nodeHandle));
            return this.m_valuesOrPrefixes.indexToString(this.m_data.elementAt(-dataIndex));
        }
        return this.m_expandedNameTable.getLocalName(expType);
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public final String getNodeNameX(int nodeHandle) {
        int nodeID = makeNodeIdentity(nodeHandle);
        int eType = _exptype2(nodeID);
        if (eType == 7) {
            int dataIndex = _dataOrQName(nodeID);
            return this.m_valuesOrPrefixes.indexToString(this.m_data.elementAt(-dataIndex));
        }
        ExtendedType extType = this.m_extendedTypes[eType];
        if (extType.getNamespace().length() == 0) {
            return extType.getLocalName();
        }
        int qnameIndex = this.m_dataOrQName.elementAt(nodeID);
        if (qnameIndex == 0) {
            return extType.getLocalName();
        }
        if (qnameIndex < 0) {
            qnameIndex = this.m_data.elementAt(-qnameIndex);
        }
        return this.m_valuesOrPrefixes.indexToString(qnameIndex);
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public String getNodeName(int nodeHandle) {
        int nodeID = makeNodeIdentity(nodeHandle);
        int eType = _exptype2(nodeID);
        ExtendedType extType = this.m_extendedTypes[eType];
        if (extType.getNamespace().length() == 0) {
            int type = extType.getNodeType();
            String localName = extType.getLocalName();
            if (type == 13) {
                if (localName.length() == 0) {
                    return "xmlns";
                }
                return Constants.ATTRNAME_XMLNS + localName;
            }
            if (type == 7) {
                int dataIndex = _dataOrQName(nodeID);
                return this.m_valuesOrPrefixes.indexToString(this.m_data.elementAt(-dataIndex));
            }
            int dataIndex2 = localName.length();
            if (dataIndex2 == 0) {
                return getFixedNames(type);
            }
            return localName;
        }
        int qnameIndex = this.m_dataOrQName.elementAt(nodeID);
        if (qnameIndex == 0) {
            return extType.getLocalName();
        }
        if (qnameIndex < 0) {
            qnameIndex = this.m_data.elementAt(-qnameIndex);
        }
        return this.m_valuesOrPrefixes.indexToString(qnameIndex);
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public XMLString getStringValue(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        if (identity == -1) {
            return EMPTY_XML_STR;
        }
        int type = _type2(identity);
        if (type == 1 || type == 9) {
            int identity2 = _firstch2(identity);
            if (-1 != identity2) {
                int offset = -1;
                int length = 0;
                do {
                    int type2 = _exptype2(identity2);
                    if (type2 == 3 || type2 == 4) {
                        int dataIndex = this.m_dataOrQName.elementAt(identity2);
                        if (dataIndex >= 0) {
                            if (-1 == offset) {
                                offset = dataIndex >>> 10;
                            }
                            length += dataIndex & TEXT_LENGTH_MAX;
                        } else {
                            if (-1 == offset) {
                                offset = this.m_data.elementAt(-dataIndex);
                            }
                            length += this.m_data.elementAt((-dataIndex) + 1);
                        }
                    }
                    identity2++;
                } while (_parent2(identity2) >= identity);
                if (length > 0) {
                    if (this.m_xstrf != null) {
                        return this.m_xstrf.newstr(this.m_chars, offset, length);
                    }
                    return new XMLStringDefault(this.m_chars.getString(offset, length));
                }
                return EMPTY_XML_STR;
            }
            return EMPTY_XML_STR;
        }
        if (3 == type || 4 == type) {
            int dataIndex2 = this.m_dataOrQName.elementAt(identity);
            if (dataIndex2 >= 0) {
                if (this.m_xstrf != null) {
                    return this.m_xstrf.newstr(this.m_chars, dataIndex2 >>> 10, dataIndex2 & TEXT_LENGTH_MAX);
                }
                return new XMLStringDefault(this.m_chars.getString(dataIndex2 >>> 10, dataIndex2 & TEXT_LENGTH_MAX));
            }
            if (this.m_xstrf != null) {
                return this.m_xstrf.newstr(this.m_chars, this.m_data.elementAt(-dataIndex2), this.m_data.elementAt((-dataIndex2) + 1));
            }
            return new XMLStringDefault(this.m_chars.getString(this.m_data.elementAt(-dataIndex2), this.m_data.elementAt((-dataIndex2) + 1)));
        }
        int dataIndex3 = this.m_dataOrQName.elementAt(identity);
        if (dataIndex3 < 0) {
            dataIndex3 = this.m_data.elementAt((-dataIndex3) + 1);
        }
        if (this.m_xstrf != null) {
            return this.m_xstrf.newstr((String) this.m_values.elementAt(dataIndex3));
        }
        return new XMLStringDefault((String) this.m_values.elementAt(dataIndex3));
    }

    public final String getStringValueX(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        if (identity == -1) {
            return "";
        }
        int type = _type2(identity);
        if (type == 1 || type == 9) {
            int identity2 = _firstch2(identity);
            if (-1 == identity2) {
                return "";
            }
            int offset = -1;
            int length = 0;
            do {
                int type2 = _exptype2(identity2);
                if (type2 == 3 || type2 == 4) {
                    int dataIndex = this.m_dataOrQName.elementAt(identity2);
                    if (dataIndex >= 0) {
                        if (-1 == offset) {
                            offset = dataIndex >>> 10;
                        }
                        length += dataIndex & TEXT_LENGTH_MAX;
                    } else {
                        if (-1 == offset) {
                            offset = this.m_data.elementAt(-dataIndex);
                        }
                        length += this.m_data.elementAt((-dataIndex) + 1);
                    }
                }
                identity2++;
            } while (_parent2(identity2) >= identity);
            if (length <= 0) {
                return "";
            }
            return this.m_chars.getString(offset, length);
        }
        if (3 == type || 4 == type) {
            int dataIndex2 = this.m_dataOrQName.elementAt(identity);
            if (dataIndex2 >= 0) {
                return this.m_chars.getString(dataIndex2 >>> 10, dataIndex2 & TEXT_LENGTH_MAX);
            }
            return this.m_chars.getString(this.m_data.elementAt(-dataIndex2), this.m_data.elementAt((-dataIndex2) + 1));
        }
        int dataIndex3 = this.m_dataOrQName.elementAt(identity);
        if (dataIndex3 < 0) {
            dataIndex3 = this.m_data.elementAt((-dataIndex3) + 1);
        }
        return (String) this.m_values.elementAt(dataIndex3);
    }

    public String getStringValue() {
        int child = _firstch2(0);
        if (child == -1) {
            return "";
        }
        if (_exptype2(child) == 3 && _nextsib2(child) == -1) {
            int dataIndex = this.m_dataOrQName.elementAt(child);
            if (dataIndex >= 0) {
                return this.m_chars.getString(dataIndex >>> 10, dataIndex & TEXT_LENGTH_MAX);
            }
            return this.m_chars.getString(this.m_data.elementAt(-dataIndex), this.m_data.elementAt((-dataIndex) + 1));
        }
        return getStringValueX(getDocument());
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public final void dispatchCharactersEvents(int nodeHandle, ContentHandler ch, boolean normalize) throws SAXException {
        int identity = makeNodeIdentity(nodeHandle);
        if (identity == -1) {
            return;
        }
        int type = _type2(identity);
        if (type == 1 || type == 9) {
            int identity2 = _firstch2(identity);
            if (-1 != identity2) {
                int offset = -1;
                int length = 0;
                do {
                    int type2 = _exptype2(identity2);
                    if (type2 == 3 || type2 == 4) {
                        int dataIndex = this.m_dataOrQName.elementAt(identity2);
                        if (dataIndex >= 0) {
                            if (-1 == offset) {
                                offset = dataIndex >>> 10;
                            }
                            length += dataIndex & TEXT_LENGTH_MAX;
                        } else {
                            if (-1 == offset) {
                                offset = this.m_data.elementAt(-dataIndex);
                            }
                            length += this.m_data.elementAt((-dataIndex) + 1);
                        }
                    }
                    identity2++;
                } while (_parent2(identity2) >= identity);
                if (length > 0) {
                    if (normalize) {
                        this.m_chars.sendNormalizedSAXcharacters(ch, offset, length);
                        return;
                    } else {
                        this.m_chars.sendSAXcharacters(ch, offset, length);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (3 == type || 4 == type) {
            int dataIndex2 = this.m_dataOrQName.elementAt(identity);
            if (dataIndex2 >= 0) {
                if (normalize) {
                    this.m_chars.sendNormalizedSAXcharacters(ch, dataIndex2 >>> 10, dataIndex2 & TEXT_LENGTH_MAX);
                    return;
                } else {
                    this.m_chars.sendSAXcharacters(ch, dataIndex2 >>> 10, dataIndex2 & TEXT_LENGTH_MAX);
                    return;
                }
            }
            if (normalize) {
                this.m_chars.sendNormalizedSAXcharacters(ch, this.m_data.elementAt(-dataIndex2), this.m_data.elementAt((-dataIndex2) + 1));
                return;
            } else {
                this.m_chars.sendSAXcharacters(ch, this.m_data.elementAt(-dataIndex2), this.m_data.elementAt((-dataIndex2) + 1));
                return;
            }
        }
        int dataIndex3 = this.m_dataOrQName.elementAt(identity);
        if (dataIndex3 < 0) {
            dataIndex3 = this.m_data.elementAt((-dataIndex3) + 1);
        }
        String str = (String) this.m_values.elementAt(dataIndex3);
        if (!normalize) {
            ch.characters(str.toCharArray(), 0, str.length());
        } else {
            FastStringBuffer.sendNormalizedSAXcharacters(str.toCharArray(), 0, str.length(), ch);
        }
    }

    @Override // org.apache.xml.dtm.ref.sax2dtm.SAX2DTM, org.apache.xml.dtm.ref.DTMDefaultBase, org.apache.xml.dtm.DTM
    public String getNodeValue(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        int type = _type2(identity);
        if (type == 3 || type == 4) {
            int dataIndex = _dataOrQName(identity);
            if (dataIndex > 0) {
                return this.m_chars.getString(dataIndex >>> 10, dataIndex & TEXT_LENGTH_MAX);
            }
            return this.m_chars.getString(this.m_data.elementAt(-dataIndex), this.m_data.elementAt((-dataIndex) + 1));
        }
        if (1 == type || 11 == type || 9 == type) {
            return null;
        }
        int dataIndex2 = this.m_dataOrQName.elementAt(identity);
        if (dataIndex2 < 0) {
            dataIndex2 = this.m_data.elementAt((-dataIndex2) + 1);
        }
        return (String) this.m_values.elementAt(dataIndex2);
    }

    protected final void copyTextNode(int nodeID, SerializationHandler handler) throws SAXException {
        if (nodeID != -1) {
            int dataIndex = this.m_dataOrQName.elementAt(nodeID);
            if (dataIndex >= 0) {
                this.m_chars.sendSAXcharacters(handler, dataIndex >>> 10, dataIndex & TEXT_LENGTH_MAX);
            } else {
                this.m_chars.sendSAXcharacters(handler, this.m_data.elementAt(-dataIndex), this.m_data.elementAt((-dataIndex) + 1));
            }
        }
    }

    protected final String copyElement(int nodeID, int exptype, SerializationHandler handler) throws SAXException {
        String prefix;
        ExtendedType extType = this.m_extendedTypes[exptype];
        String uri = extType.getNamespace();
        String name = extType.getLocalName();
        if (uri.length() == 0) {
            handler.startElement(name);
            return name;
        }
        int qnameIndex = this.m_dataOrQName.elementAt(nodeID);
        if (qnameIndex == 0) {
            handler.startElement(name);
            handler.namespaceAfterStartElement("", uri);
            return name;
        }
        if (qnameIndex < 0) {
            qnameIndex = this.m_data.elementAt(-qnameIndex);
        }
        String qName = this.m_valuesOrPrefixes.indexToString(qnameIndex);
        handler.startElement(qName);
        int prefixIndex = qName.indexOf(58);
        if (prefixIndex > 0) {
            prefix = qName.substring(0, prefixIndex);
        } else {
            prefix = null;
        }
        handler.namespaceAfterStartElement(prefix, uri);
        return qName;
    }

    protected final void copyNS(int nodeID, SerializationHandler handler, boolean inScope) throws SAXException {
        int nextNSNode;
        if (this.m_namespaceDeclSetElements != null && this.m_namespaceDeclSetElements.size() == 1 && this.m_namespaceDeclSets != null && ((SuballocatedIntVector) this.m_namespaceDeclSets.elementAt(0)).size() == 1) {
            return;
        }
        SuballocatedIntVector nsContext = null;
        if (inScope) {
            nsContext = findNamespaceContext(nodeID);
            if (nsContext == null || nsContext.size() < 1) {
                return;
            } else {
                nextNSNode = makeNodeIdentity(nsContext.elementAt(0));
            }
        } else {
            nextNSNode = getNextNamespaceNode2(nodeID);
        }
        int nsIndex = 1;
        while (nextNSNode != -1) {
            int eType = _exptype2(nextNSNode);
            String nodeName = this.m_extendedTypes[eType].getLocalName();
            int dataIndex = this.m_dataOrQName.elementAt(nextNSNode);
            if (dataIndex < 0) {
                dataIndex = this.m_data.elementAt((-dataIndex) + 1);
            }
            String nodeValue = (String) this.m_values.elementAt(dataIndex);
            handler.namespaceAfterStartElement(nodeName, nodeValue);
            if (inScope) {
                if (nsIndex < nsContext.size()) {
                    nextNSNode = makeNodeIdentity(nsContext.elementAt(nsIndex));
                    nsIndex++;
                } else {
                    return;
                }
            } else {
                nextNSNode = getNextNamespaceNode2(nextNSNode);
            }
        }
    }

    protected final int getNextNamespaceNode2(int baseID) {
        int type;
        do {
            baseID++;
            type = _type2(baseID);
        } while (type == 2);
        if (type == 13) {
            return baseID;
        }
        return -1;
    }

    protected final void copyAttributes(int nodeID, SerializationHandler handler) throws SAXException {
        int current = getFirstAttributeIdentity(nodeID);
        while (current != -1) {
            int eType = _exptype2(current);
            copyAttribute(current, eType, handler);
            current = getNextAttributeIdentity(current);
        }
    }

    protected final void copyAttribute(int nodeID, int exptype, SerializationHandler handler) throws SAXException {
        ExtendedType extType = this.m_extendedTypes[exptype];
        String uri = extType.getNamespace();
        String localName = extType.getLocalName();
        String prefix = null;
        String qname = null;
        int dataIndex = _dataOrQName(nodeID);
        int valueIndex = dataIndex;
        if (dataIndex <= 0) {
            int prefixIndex = this.m_data.elementAt(-dataIndex);
            valueIndex = this.m_data.elementAt((-dataIndex) + 1);
            qname = this.m_valuesOrPrefixes.indexToString(prefixIndex);
            int colonIndex = qname.indexOf(58);
            if (colonIndex > 0) {
                prefix = qname.substring(0, colonIndex);
            }
        }
        int prefixIndex2 = uri.length();
        if (prefixIndex2 != 0) {
            handler.namespaceAfterStartElement(prefix, uri);
        }
        String nodeName = prefix != null ? qname : localName;
        String nodeValue = (String) this.m_values.elementAt(valueIndex);
        handler.addAttribute(nodeName, nodeValue);
    }
}
