package org.apache.xml.dtm.ref;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Vector;
import javax.xml.transform.Source;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMAxisTraverser;
import org.apache.xml.dtm.DTMException;
import org.apache.xml.dtm.DTMFilter;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.dtm.DTMWSFilter;
import org.apache.xml.res.XMLErrorResources;
import org.apache.xml.res.XMLMessages;
import org.apache.xml.utils.BoolStack;
import org.apache.xml.utils.SuballocatedIntVector;
import org.apache.xml.utils.XMLString;
import org.apache.xml.utils.XMLStringFactory;
import org.w3c.dom.Node;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public abstract class DTMDefaultBase implements DTM {
    public static final int DEFAULT_BLOCKSIZE = 512;
    public static final int DEFAULT_NUMBLOCKS = 32;
    public static final int DEFAULT_NUMBLOCKS_SMALL = 4;
    static final boolean JJK_DEBUG = false;
    protected static final int NOTPROCESSED = -2;
    public static final int ROOTNODE = 0;
    protected String m_documentBaseURI;
    protected SuballocatedIntVector m_dtmIdent;
    protected int[][][] m_elemIndexes;
    protected ExpandedNameTable m_expandedNameTable;
    protected SuballocatedIntVector m_exptype;
    protected SuballocatedIntVector m_firstch;
    protected boolean m_indexing;
    public DTMManager m_mgr;
    protected DTMManagerDefault m_mgrDefault;
    protected SuballocatedIntVector m_namespaceDeclSetElements;
    protected Vector m_namespaceDeclSets;
    private Vector m_namespaceLists;
    protected SuballocatedIntVector m_nextsib;
    protected SuballocatedIntVector m_parent;
    protected SuballocatedIntVector m_prevsib;
    protected boolean m_shouldStripWS;
    protected BoolStack m_shouldStripWhitespaceStack;
    protected int m_size;
    protected DTMAxisTraverser[] m_traversers;
    protected DTMWSFilter m_wsfilter;
    protected XMLStringFactory m_xstrf;

    @Override // org.apache.xml.dtm.DTM
    public abstract void dispatchCharactersEvents(int i, ContentHandler contentHandler, boolean z) throws SAXException;

    @Override // org.apache.xml.dtm.DTM
    public abstract void dispatchToEvents(int i, ContentHandler contentHandler) throws SAXException;

    @Override // org.apache.xml.dtm.DTM
    public abstract int getAttributeNode(int i, String str, String str2);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getDocumentTypeDeclarationPublicIdentifier();

    @Override // org.apache.xml.dtm.DTM
    public abstract String getDocumentTypeDeclarationSystemIdentifier();

    @Override // org.apache.xml.dtm.DTM
    public abstract int getElementById(String str);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getLocalName(int i);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getNamespaceURI(int i);

    protected abstract int getNextNodeIdentity(int i);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getNodeName(int i);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getNodeValue(int i);

    protected abstract int getNumberOfNodes();

    @Override // org.apache.xml.dtm.DTM
    public abstract String getPrefix(int i);

    @Override // org.apache.xml.dtm.DTM
    public abstract XMLString getStringValue(int i);

    @Override // org.apache.xml.dtm.DTM
    public abstract String getUnparsedEntityURI(String str);

    @Override // org.apache.xml.dtm.DTM
    public abstract boolean isAttributeSpecified(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract boolean nextNode();

    public DTMDefaultBase(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing) {
        this(mgr, source, dtmIdentity, whiteSpaceFilter, xstringfactory, doIndexing, 512, true, false);
    }

    public DTMDefaultBase(DTMManager mgr, Source source, int dtmIdentity, DTMWSFilter whiteSpaceFilter, XMLStringFactory xstringfactory, boolean doIndexing, int blocksize, boolean usePrevsib, boolean newNameTable) {
        int numblocks;
        this.m_size = 0;
        this.m_namespaceDeclSets = null;
        this.m_namespaceDeclSetElements = null;
        this.m_mgrDefault = null;
        this.m_shouldStripWS = false;
        this.m_namespaceLists = null;
        if (blocksize <= 64) {
            numblocks = 4;
            this.m_dtmIdent = new SuballocatedIntVector(4, 1);
        } else {
            numblocks = 32;
            this.m_dtmIdent = new SuballocatedIntVector(32);
        }
        this.m_exptype = new SuballocatedIntVector(blocksize, numblocks);
        this.m_firstch = new SuballocatedIntVector(blocksize, numblocks);
        this.m_nextsib = new SuballocatedIntVector(blocksize, numblocks);
        this.m_parent = new SuballocatedIntVector(blocksize, numblocks);
        if (usePrevsib) {
            this.m_prevsib = new SuballocatedIntVector(blocksize, numblocks);
        }
        this.m_mgr = mgr;
        if (mgr instanceof DTMManagerDefault) {
            this.m_mgrDefault = (DTMManagerDefault) mgr;
        }
        this.m_documentBaseURI = source != null ? source.getSystemId() : null;
        this.m_dtmIdent.setElementAt(dtmIdentity, 0);
        this.m_wsfilter = whiteSpaceFilter;
        this.m_xstrf = xstringfactory;
        this.m_indexing = doIndexing;
        if (doIndexing) {
            this.m_expandedNameTable = new ExpandedNameTable();
        } else {
            this.m_expandedNameTable = this.m_mgrDefault.getExpandedNameTable(this);
        }
        if (whiteSpaceFilter != null) {
            this.m_shouldStripWhitespaceStack = new BoolStack();
            pushShouldStripWhitespace(false);
        }
    }

    protected void ensureSizeOfIndex(int namespaceID, int LocalNameID) {
        if (this.m_elemIndexes == null) {
            this.m_elemIndexes = new int[namespaceID + 20][];
        } else if (this.m_elemIndexes.length <= namespaceID) {
            int[][][] indexes = this.m_elemIndexes;
            this.m_elemIndexes = new int[namespaceID + 20][];
            System.arraycopy(indexes, 0, this.m_elemIndexes, 0, indexes.length);
        }
        int[][] localNameIndex = this.m_elemIndexes[namespaceID];
        if (localNameIndex == null) {
            localNameIndex = new int[LocalNameID + 100];
            this.m_elemIndexes[namespaceID] = localNameIndex;
        } else if (localNameIndex.length <= LocalNameID) {
            localNameIndex = new int[LocalNameID + 100];
            System.arraycopy(localNameIndex, 0, localNameIndex, 0, localNameIndex.length);
            this.m_elemIndexes[namespaceID] = localNameIndex;
        }
        int[] elemHandles = localNameIndex[LocalNameID];
        if (elemHandles != null) {
            if (elemHandles.length <= elemHandles[0] + 1) {
                int[] elemHandles2 = new int[elemHandles[0] + 1024];
                System.arraycopy(elemHandles, 0, elemHandles2, 0, elemHandles.length);
                localNameIndex[LocalNameID] = elemHandles2;
                return;
            }
            return;
        }
        int[] elemHandles3 = new int[128];
        localNameIndex[LocalNameID] = elemHandles3;
        elemHandles3[0] = 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void indexNode(int expandedTypeID, int identity) {
        ExpandedNameTable ent = this.m_expandedNameTable;
        short type = ent.getType(expandedTypeID);
        if (1 == type) {
            int namespaceID = ent.getNamespaceID(expandedTypeID);
            int localNameID = ent.getLocalNameID(expandedTypeID);
            ensureSizeOfIndex(namespaceID, localNameID);
            int[] index = this.m_elemIndexes[namespaceID][localNameID];
            index[index[0]] = identity;
            index[0] = index[0] + 1;
        }
    }

    protected int findGTE(int[] list, int start, int len, int value) {
        int low = start;
        int high = (len - 1) + start;
        while (low <= high) {
            int mid = (low + high) / 2;
            int c = list[mid];
            if (c > value) {
                high = mid - 1;
            } else if (c < value) {
                low = mid + 1;
            } else {
                return mid;
            }
        }
        if (low > high || list[low] <= value) {
            return -1;
        }
        return low;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int findElementFromIndex(int nsIndex, int lnIndex, int firstPotential) {
        int[][] lnIndexs;
        int[] elems;
        int pos;
        int[][][] indexes = this.m_elemIndexes;
        if (indexes != null && nsIndex < indexes.length && (lnIndexs = indexes[nsIndex]) != null && lnIndex < lnIndexs.length && (elems = lnIndexs[lnIndex]) != null && (pos = findGTE(elems, 1, elems[0], firstPotential)) > -1) {
            return elems[pos];
        }
        return -2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public short _type(int identity) {
        int info = _exptype(identity);
        if (-1 == info) {
            return (short) -1;
        }
        return this.m_expandedNameTable.getType(info);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int _exptype(int identity) {
        if (identity == -1) {
            return -1;
        }
        while (identity >= this.m_size) {
            if (!nextNode() && identity >= this.m_size) {
                return -1;
            }
        }
        return this.m_exptype.elementAt(identity);
    }

    protected int _level(int identity) {
        while (identity >= this.m_size) {
            boolean isMore = nextNode();
            if (!isMore && identity >= this.m_size) {
                return -1;
            }
        }
        int i = 0;
        while (true) {
            int _parent = _parent(identity);
            identity = _parent;
            if (-1 != _parent) {
                i++;
            } else {
                return i;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int _firstch(int identity) {
        int info = identity >= this.m_size ? -2 : this.m_firstch.elementAt(identity);
        while (info == -2) {
            boolean isMore = nextNode();
            if (identity >= this.m_size && !isMore) {
                return -1;
            }
            info = this.m_firstch.elementAt(identity);
            if (info == -2 && !isMore) {
                return -1;
            }
        }
        return info;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int _nextsib(int identity) {
        int info = identity >= this.m_size ? -2 : this.m_nextsib.elementAt(identity);
        while (info == -2) {
            boolean isMore = nextNode();
            if (identity >= this.m_size && !isMore) {
                return -1;
            }
            info = this.m_nextsib.elementAt(identity);
            if (info == -2 && !isMore) {
                return -1;
            }
        }
        return info;
    }

    protected int _prevsib(int identity) {
        if (identity < this.m_size) {
            return this.m_prevsib.elementAt(identity);
        }
        do {
            boolean isMore = nextNode();
            if (identity >= this.m_size && !isMore) {
                return -1;
            }
        } while (identity >= this.m_size);
        return this.m_prevsib.elementAt(identity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int _parent(int identity) {
        if (identity < this.m_size) {
            return this.m_parent.elementAt(identity);
        }
        do {
            boolean isMore = nextNode();
            if (identity >= this.m_size && !isMore) {
                return -1;
            }
        } while (identity >= this.m_size);
        return this.m_parent.elementAt(identity);
    }

    public void dumpDTM(OutputStream os) {
        if (os == null) {
            try {
                File f = new File("DTMDump" + hashCode() + ".txt");
                System.err.println("Dumping... " + f.getAbsolutePath());
                os = new FileOutputStream(f);
            } catch (IOException ioe) {
                ioe.printStackTrace(System.err);
                throw new RuntimeException(ioe.getMessage());
            }
        }
        PrintStream ps = new PrintStream(os);
        do {
        } while (nextNode());
        int nRecords = this.m_size;
        ps.println("Total nodes: " + nRecords);
        for (int index = 0; index < nRecords; index++) {
            int i = makeNodeHandle(index);
            ps.println("=========== index=" + index + " handle=" + i + " ===========");
            ps.println("NodeName: " + getNodeName(i));
            ps.println("NodeNameX: " + getNodeNameX(i));
            ps.println("LocalName: " + getLocalName(i));
            ps.println("NamespaceURI: " + getNamespaceURI(i));
            ps.println("Prefix: " + getPrefix(i));
            int exTypeID = _exptype(index);
            ps.println("Expanded Type ID: " + Integer.toHexString(exTypeID));
            int type = _type(index);
            String typestring = "DOCUMENT_NODE";
            switch (type) {
                case -1:
                    typestring = "NULL";
                    break;
                case 0:
                default:
                    typestring = "Unknown!";
                    break;
                case 1:
                    typestring = "ELEMENT_NODE";
                    break;
                case 2:
                    typestring = "ATTRIBUTE_NODE";
                    break;
                case 3:
                    typestring = "TEXT_NODE";
                    break;
                case 4:
                    typestring = "CDATA_SECTION_NODE";
                    break;
                case 5:
                    typestring = "ENTITY_REFERENCE_NODE";
                    break;
                case 6:
                    typestring = "ENTITY_NODE";
                    break;
                case 7:
                    typestring = "PROCESSING_INSTRUCTION_NODE";
                    break;
                case 8:
                    typestring = "COMMENT_NODE";
                    break;
                case 9:
                    break;
                case 10:
                    break;
                case 11:
                    typestring = "DOCUMENT_FRAGMENT_NODE";
                    break;
                case 12:
                    typestring = "NOTATION_NODE";
                    break;
                case 13:
                    typestring = "NAMESPACE_NODE";
                    break;
            }
            ps.println("Type: " + typestring);
            int firstChild = _firstch(index);
            if (-1 == firstChild) {
                ps.println("First child: DTM.NULL");
            } else if (-2 == firstChild) {
                ps.println("First child: NOTPROCESSED");
            } else {
                ps.println("First child: " + firstChild);
            }
            if (this.m_prevsib != null) {
                int prevSibling = _prevsib(index);
                if (-1 == prevSibling) {
                    ps.println("Prev sibling: DTM.NULL");
                } else if (-2 == prevSibling) {
                    ps.println("Prev sibling: NOTPROCESSED");
                } else {
                    ps.println("Prev sibling: " + prevSibling);
                }
            }
            int nextSibling = _nextsib(index);
            if (-1 == nextSibling) {
                ps.println("Next sibling: DTM.NULL");
            } else if (-2 == nextSibling) {
                ps.println("Next sibling: NOTPROCESSED");
            } else {
                ps.println("Next sibling: " + nextSibling);
            }
            int parent = _parent(index);
            if (-1 == parent) {
                ps.println("Parent: DTM.NULL");
            } else if (-2 == parent) {
                ps.println("Parent: NOTPROCESSED");
            } else {
                ps.println("Parent: " + parent);
            }
            int level = _level(index);
            ps.println("Level: " + level);
            ps.println("Node Value: " + getNodeValue(i));
            ps.println("String Value: " + getStringValue(i));
        }
    }

    public String dumpNode(int nodeHandle) {
        String typestring;
        if (nodeHandle == -1) {
            return "[null]";
        }
        switch (getNodeType(nodeHandle)) {
            case -1:
                typestring = "null";
                break;
            case 0:
            default:
                typestring = "Unknown!";
                break;
            case 1:
                typestring = "ELEMENT";
                break;
            case 2:
                typestring = "ATTR";
                break;
            case 3:
                typestring = "TEXT";
                break;
            case 4:
                typestring = "CDATA";
                break;
            case 5:
                typestring = "ENT_REF";
                break;
            case 6:
                typestring = "ENTITY";
                break;
            case 7:
                typestring = "PI";
                break;
            case 8:
                typestring = "COMMENT";
                break;
            case 9:
                typestring = "DOC";
                break;
            case 10:
                typestring = "DOC_TYPE";
                break;
            case 11:
                typestring = "DOC_FRAG";
                break;
            case 12:
                typestring = "NOTATION";
                break;
            case 13:
                typestring = "NAMESPACE";
                break;
        }
        StringBuffer sb = new StringBuffer();
        sb.append("[" + nodeHandle + ": " + typestring + "(0x" + Integer.toHexString(getExpandedTypeID(nodeHandle)) + ") " + getNodeNameX(nodeHandle) + " {" + getNamespaceURI(nodeHandle) + "}=\"" + getNodeValue(nodeHandle) + "\"]");
        return sb.toString();
    }

    @Override // org.apache.xml.dtm.DTM
    public void setFeature(String featureId, boolean state) {
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean hasChildNodes(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        int firstChild = _firstch(identity);
        return firstChild != -1;
    }

    public final int makeNodeHandle(int nodeIdentity) {
        if (-1 == nodeIdentity) {
            return -1;
        }
        return this.m_dtmIdent.elementAt(nodeIdentity >>> 16) + (65535 & nodeIdentity);
    }

    public final int makeNodeIdentity(int nodeHandle) {
        if (-1 == nodeHandle) {
            return -1;
        }
        if (this.m_mgrDefault != null) {
            int whichDTMindex = nodeHandle >>> 16;
            if (this.m_mgrDefault.m_dtms[whichDTMindex] != this) {
                return -1;
            }
            return this.m_mgrDefault.m_dtm_offsets[whichDTMindex] | (65535 & nodeHandle);
        }
        int whichDTMid = this.m_dtmIdent.indexOf((-65536) & nodeHandle);
        if (whichDTMid == -1) {
            return -1;
        }
        return (whichDTMid << 16) + (65535 & nodeHandle);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getFirstChild(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        int firstChild = _firstch(identity);
        return makeNodeHandle(firstChild);
    }

    public int getTypedFirstChild(int nodeHandle, int nodeType) {
        if (nodeType < 14) {
            int firstChild = _firstch(makeNodeIdentity(nodeHandle));
            while (firstChild != -1) {
                int eType = _exptype(firstChild);
                if (eType != nodeType && (eType < 14 || this.m_expandedNameTable.getType(eType) != nodeType)) {
                    firstChild = _nextsib(firstChild);
                } else {
                    return makeNodeHandle(firstChild);
                }
            }
        } else {
            int firstChild2 = _firstch(makeNodeIdentity(nodeHandle));
            while (firstChild2 != -1) {
                if (_exptype(firstChild2) != nodeType) {
                    firstChild2 = _nextsib(firstChild2);
                } else {
                    return makeNodeHandle(firstChild2);
                }
            }
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getLastChild(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        int child = _firstch(identity);
        int lastChild = -1;
        while (child != -1) {
            lastChild = child;
            child = _nextsib(child);
        }
        return makeNodeHandle(lastChild);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getFirstAttribute(int nodeHandle) {
        int nodeID = makeNodeIdentity(nodeHandle);
        return makeNodeHandle(getFirstAttributeIdentity(nodeID));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0016, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0006, code lost:
    
        if (1 == _type(r4)) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x0008, code lost:
    
        r1 = getNextNodeIdentity(r4);
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if ((-1) == r1) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000f, code lost:
    
        r0 = _type(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r0 != 2) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (13 == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getFirstAttributeIdentity(int r4) {
        /*
            r3 = this;
            short r0 = r3._type(r4)
            r1 = 1
            r2 = -1
            if (r1 != r0) goto L1c
        L8:
            int r1 = r3.getNextNodeIdentity(r4)
            r4 = r1
            if (r2 == r1) goto L1c
            short r0 = r3._type(r4)
            r1 = 2
            if (r0 != r1) goto L17
            return r4
        L17:
            r1 = 13
            if (r1 == r0) goto L8
        L1c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.DTMDefaultBase.getFirstAttributeIdentity(int):int");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getTypedAttribute(int nodeHandle, int attType) {
        if (1 == getNodeType(nodeHandle)) {
            int identity = makeNodeIdentity(nodeHandle);
            while (true) {
                int nextNodeIdentity = getNextNodeIdentity(identity);
                identity = nextNodeIdentity;
                if (-1 == nextNodeIdentity) {
                    break;
                }
                int type = _type(identity);
                if (type == 2) {
                    if (_exptype(identity) == attType) {
                        return makeNodeHandle(identity);
                    }
                } else if (13 != type) {
                    break;
                }
            }
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getNextSibling(int nodeHandle) {
        if (nodeHandle == -1) {
            return -1;
        }
        return makeNodeHandle(_nextsib(makeNodeIdentity(nodeHandle)));
    }

    public int getTypedNextSibling(int nodeHandle, int nodeType) {
        int eType;
        if (nodeHandle == -1) {
            return -1;
        }
        int node = makeNodeIdentity(nodeHandle);
        do {
            int _nextsib = _nextsib(node);
            node = _nextsib;
            if (_nextsib == -1 || (eType = _exptype(node)) == nodeType) {
                break;
            }
        } while (this.m_expandedNameTable.getType(eType) != nodeType);
        if (node == -1) {
            return -1;
        }
        return makeNodeHandle(node);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getPreviousSibling(int nodeHandle) {
        if (nodeHandle == -1) {
            return -1;
        }
        if (this.m_prevsib != null) {
            return makeNodeHandle(_prevsib(makeNodeIdentity(nodeHandle)));
        }
        int nodeID = makeNodeIdentity(nodeHandle);
        int parent = _parent(nodeID);
        int node = _firstch(parent);
        int result = -1;
        while (node != nodeID) {
            result = node;
            node = _nextsib(node);
        }
        return makeNodeHandle(result);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getNextAttribute(int nodeHandle) {
        int nodeID = makeNodeIdentity(nodeHandle);
        if (_type(nodeID) == 2) {
            return makeNodeHandle(getNextAttributeIdentity(nodeID));
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getNextAttributeIdentity(int identity) {
        int type;
        do {
            int nextNodeIdentity = getNextNodeIdentity(identity);
            identity = nextNodeIdentity;
            if (-1 == nextNodeIdentity) {
                break;
            }
            type = _type(identity);
            if (type == 2) {
                return identity;
            }
        } while (type == 13);
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void declareNamespaceInContext(int elementNodeIndex, int namespaceNodeIndex) {
        SuballocatedIntVector nsList = null;
        if (this.m_namespaceDeclSets == null) {
            this.m_namespaceDeclSetElements = new SuballocatedIntVector(32);
            this.m_namespaceDeclSetElements.addElement(elementNodeIndex);
            this.m_namespaceDeclSets = new Vector();
            nsList = new SuballocatedIntVector(32);
            this.m_namespaceDeclSets.addElement(nsList);
        } else {
            int last = this.m_namespaceDeclSetElements.size() - 1;
            if (last >= 0 && elementNodeIndex == this.m_namespaceDeclSetElements.elementAt(last)) {
                nsList = (SuballocatedIntVector) this.m_namespaceDeclSets.elementAt(last);
            }
        }
        if (nsList == null) {
            this.m_namespaceDeclSetElements.addElement(elementNodeIndex);
            SuballocatedIntVector inherited = findNamespaceContext(_parent(elementNodeIndex));
            if (inherited != null) {
                int isize = inherited.size();
                nsList = new SuballocatedIntVector(Math.max(Math.min(isize + 16, DTMFilter.SHOW_NOTATION), 32));
                for (int i = 0; i < isize; i++) {
                    nsList.addElement(inherited.elementAt(i));
                }
            } else {
                nsList = new SuballocatedIntVector(32);
            }
            this.m_namespaceDeclSets.addElement(nsList);
        }
        int newEType = _exptype(namespaceNodeIndex);
        for (int i2 = nsList.size() - 1; i2 >= 0; i2--) {
            if (newEType == getExpandedTypeID(nsList.elementAt(i2))) {
                nsList.setElementAt(makeNodeHandle(namespaceNodeIndex), i2);
                return;
            }
        }
        int i3 = makeNodeHandle(namespaceNodeIndex);
        nsList.addElement(i3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public SuballocatedIntVector findNamespaceContext(int elementNodeIndex) {
        int uppermostNSCandidateID;
        if (this.m_namespaceDeclSetElements != null) {
            int wouldBeAt = findInSortedSuballocatedIntVector(this.m_namespaceDeclSetElements, elementNodeIndex);
            if (wouldBeAt >= 0) {
                return (SuballocatedIntVector) this.m_namespaceDeclSets.elementAt(wouldBeAt);
            }
            if (wouldBeAt != -1) {
                int wouldBeAt2 = ((-1) - wouldBeAt) - 1;
                int candidate = this.m_namespaceDeclSetElements.elementAt(wouldBeAt2);
                int ancestor = _parent(elementNodeIndex);
                if (wouldBeAt2 == 0 && candidate < ancestor) {
                    int rootHandle = getDocumentRoot(makeNodeHandle(elementNodeIndex));
                    int rootID = makeNodeIdentity(rootHandle);
                    if (getNodeType(rootHandle) == 9) {
                        int ch = _firstch(rootID);
                        uppermostNSCandidateID = ch != -1 ? ch : rootID;
                    } else {
                        uppermostNSCandidateID = rootID;
                    }
                    if (candidate == uppermostNSCandidateID) {
                        return (SuballocatedIntVector) this.m_namespaceDeclSets.elementAt(wouldBeAt2);
                    }
                }
                while (wouldBeAt2 >= 0 && ancestor > 0) {
                    if (candidate == ancestor) {
                        return (SuballocatedIntVector) this.m_namespaceDeclSets.elementAt(wouldBeAt2);
                    }
                    if (candidate < ancestor) {
                        do {
                            ancestor = _parent(ancestor);
                        } while (candidate < ancestor);
                    } else {
                        if (wouldBeAt2 <= 0) {
                            break;
                        }
                        wouldBeAt2--;
                        candidate = this.m_namespaceDeclSetElements.elementAt(wouldBeAt2);
                    }
                }
            } else {
                return null;
            }
        }
        return null;
    }

    protected int findInSortedSuballocatedIntVector(SuballocatedIntVector vector, int lookfor) {
        int i = 0;
        if (vector != null) {
            int first = 0;
            int last = vector.size() - 1;
            while (first <= last) {
                i = (first + last) / 2;
                int test = lookfor - vector.elementAt(i);
                if (test == 0) {
                    return i;
                }
                if (test < 0) {
                    last = i - 1;
                } else {
                    first = i + 1;
                }
            }
            if (first > i) {
                i = first;
            }
        }
        int first2 = (-1) - i;
        return first2;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getFirstNamespaceNode(int nodeHandle, boolean inScope) {
        int type;
        SuballocatedIntVector nsContext;
        if (inScope) {
            int identity = makeNodeIdentity(nodeHandle);
            if (_type(identity) != 1 || (nsContext = findNamespaceContext(identity)) == null || nsContext.size() < 1) {
                return -1;
            }
            return nsContext.elementAt(0);
        }
        int identity2 = makeNodeIdentity(nodeHandle);
        if (_type(identity2) != 1) {
            return -1;
        }
        do {
            int nextNodeIdentity = getNextNodeIdentity(identity2);
            identity2 = nextNodeIdentity;
            if (-1 == nextNodeIdentity) {
                break;
            }
            type = _type(identity2);
            if (type == 13) {
                return makeNodeHandle(identity2);
            }
        } while (2 == type);
        return -1;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getNextNamespaceNode(int baseHandle, int nodeHandle, boolean inScope) {
        int type;
        int i;
        if (inScope) {
            SuballocatedIntVector nsContext = findNamespaceContext(makeNodeIdentity(baseHandle));
            if (nsContext == null || (i = nsContext.indexOf(nodeHandle) + 1) <= 0 || i == nsContext.size()) {
                return -1;
            }
            return nsContext.elementAt(i);
        }
        int identity = makeNodeIdentity(nodeHandle);
        do {
            int nextNodeIdentity = getNextNodeIdentity(identity);
            identity = nextNodeIdentity;
            if (-1 == nextNodeIdentity) {
                break;
            }
            type = _type(identity);
            if (type == 13) {
                return makeNodeHandle(identity);
            }
        } while (type == 2);
        return -1;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getParent(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        if (identity > 0) {
            return makeNodeHandle(_parent(identity));
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getDocument() {
        return this.m_dtmIdent.elementAt(0);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getOwnerDocument(int nodeHandle) {
        if (9 == getNodeType(nodeHandle)) {
            return -1;
        }
        return getDocumentRoot(nodeHandle);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getDocumentRoot(int nodeHandle) {
        return getManager().getDTM(nodeHandle).getDocument();
    }

    @Override // org.apache.xml.dtm.DTM
    public int getStringValueChunkCount(int nodeHandle) {
        error(XMLMessages.createXMLMessage(XMLErrorResources.ER_METHOD_NOT_SUPPORTED, null));
        return 0;
    }

    @Override // org.apache.xml.dtm.DTM
    public char[] getStringValueChunk(int nodeHandle, int chunkIndex, int[] startAndLen) {
        error(XMLMessages.createXMLMessage(XMLErrorResources.ER_METHOD_NOT_SUPPORTED, null));
        return null;
    }

    @Override // org.apache.xml.dtm.DTM
    public int getExpandedTypeID(int nodeHandle) {
        int id = makeNodeIdentity(nodeHandle);
        if (id == -1) {
            return -1;
        }
        return _exptype(id);
    }

    @Override // org.apache.xml.dtm.DTM
    public int getExpandedTypeID(String namespace, String localName, int type) {
        ExpandedNameTable ent = this.m_expandedNameTable;
        return ent.getExpandedTypeID(namespace, localName, type);
    }

    @Override // org.apache.xml.dtm.DTM
    public String getLocalNameFromExpandedNameID(int expandedNameID) {
        return this.m_expandedNameTable.getLocalName(expandedNameID);
    }

    @Override // org.apache.xml.dtm.DTM
    public String getNamespaceFromExpandedNameID(int expandedNameID) {
        return this.m_expandedNameTable.getNamespace(expandedNameID);
    }

    public int getNamespaceType(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        int expandedNameID = _exptype(identity);
        return this.m_expandedNameTable.getNamespaceID(expandedNameID);
    }

    @Override // org.apache.xml.dtm.DTM
    public String getNodeNameX(int nodeHandle) {
        error(XMLMessages.createXMLMessage(XMLErrorResources.ER_METHOD_NOT_SUPPORTED, null));
        return null;
    }

    @Override // org.apache.xml.dtm.DTM
    public short getNodeType(int nodeHandle) {
        if (nodeHandle == -1) {
            return (short) -1;
        }
        return this.m_expandedNameTable.getType(_exptype(makeNodeIdentity(nodeHandle)));
    }

    @Override // org.apache.xml.dtm.DTM
    public short getLevel(int nodeHandle) {
        int identity = makeNodeIdentity(nodeHandle);
        return (short) (_level(identity) + 1);
    }

    public int getNodeIdent(int nodeHandle) {
        return makeNodeIdentity(nodeHandle);
    }

    public int getNodeHandle(int nodeId) {
        return makeNodeHandle(nodeId);
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean isSupported(String feature, String version) {
        return false;
    }

    @Override // org.apache.xml.dtm.DTM
    public String getDocumentBaseURI() {
        return this.m_documentBaseURI;
    }

    @Override // org.apache.xml.dtm.DTM
    public void setDocumentBaseURI(String baseURI) {
        this.m_documentBaseURI = baseURI;
    }

    @Override // org.apache.xml.dtm.DTM
    public String getDocumentSystemIdentifier(int nodeHandle) {
        return this.m_documentBaseURI;
    }

    @Override // org.apache.xml.dtm.DTM
    public String getDocumentEncoding(int nodeHandle) {
        return "UTF-8";
    }

    @Override // org.apache.xml.dtm.DTM
    public String getDocumentStandalone(int nodeHandle) {
        return null;
    }

    @Override // org.apache.xml.dtm.DTM
    public String getDocumentVersion(int documentHandle) {
        return null;
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean getDocumentAllDeclarationsProcessed() {
        return true;
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean supportsPreStripping() {
        return true;
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean isNodeAfter(int nodeHandle1, int nodeHandle2) {
        int index1 = makeNodeIdentity(nodeHandle1);
        int index2 = makeNodeIdentity(nodeHandle2);
        return (index1 == -1 || index2 == -1 || index1 > index2) ? false : true;
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean isCharacterElementContentWhitespace(int nodeHandle) {
        return false;
    }

    @Override // org.apache.xml.dtm.DTM
    public boolean isDocumentAllDeclarationsProcessed(int documentHandle) {
        return true;
    }

    @Override // org.apache.xml.dtm.DTM
    public Node getNode(int nodeHandle) {
        return new DTMNodeProxy(this, nodeHandle);
    }

    @Override // org.apache.xml.dtm.DTM
    public void appendChild(int newChild, boolean clone, boolean cloneDepth) {
        error(XMLMessages.createXMLMessage(XMLErrorResources.ER_METHOD_NOT_SUPPORTED, null));
    }

    @Override // org.apache.xml.dtm.DTM
    public void appendTextChild(String str) {
        error(XMLMessages.createXMLMessage(XMLErrorResources.ER_METHOD_NOT_SUPPORTED, null));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void error(String msg) {
        throw new DTMException(msg);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean getShouldStripWhitespace() {
        return this.m_shouldStripWS;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void pushShouldStripWhitespace(boolean shouldStrip) {
        this.m_shouldStripWS = shouldStrip;
        if (this.m_shouldStripWhitespaceStack != null) {
            this.m_shouldStripWhitespaceStack.push(shouldStrip);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void popShouldStripWhitespace() {
        if (this.m_shouldStripWhitespaceStack != null) {
            this.m_shouldStripWS = this.m_shouldStripWhitespaceStack.popAndTop();
        }
    }

    protected void setShouldStripWhitespace(boolean shouldStrip) {
        this.m_shouldStripWS = shouldStrip;
        if (this.m_shouldStripWhitespaceStack != null) {
            this.m_shouldStripWhitespaceStack.setTop(shouldStrip);
        }
    }

    @Override // org.apache.xml.dtm.DTM
    public void documentRegistration() {
    }

    @Override // org.apache.xml.dtm.DTM
    public void documentRelease() {
    }

    @Override // org.apache.xml.dtm.DTM
    public void migrateTo(DTMManager mgr) {
        this.m_mgr = mgr;
        if (mgr instanceof DTMManagerDefault) {
            this.m_mgrDefault = (DTMManagerDefault) mgr;
        }
    }

    public DTMManager getManager() {
        return this.m_mgr;
    }

    public SuballocatedIntVector getDTMIDs() {
        if (this.m_mgr == null) {
            return null;
        }
        return this.m_dtmIdent;
    }
}
