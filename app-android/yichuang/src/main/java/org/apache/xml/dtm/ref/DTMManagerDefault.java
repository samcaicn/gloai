package org.apache.xml.dtm.ref;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXSource;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMException;
import org.apache.xml.dtm.DTMFilter;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.dtm.ref.dom2dtm.DOM2DTM;
import org.apache.xml.dtm.ref.dom2dtm.DOM2DTMdefaultNamespaceDeclarationNode;
import org.apache.xml.dtm.ref.sax2dtm.SAX2DTM;
import org.apache.xml.res.XMLErrorResources;
import org.apache.xml.res.XMLMessages;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xml.utils.SuballocatedIntVector;
import org.apache.xml.utils.XMLReaderManager;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class DTMManagerDefault extends DTMManager {
    private static final boolean DEBUG = false;
    private static final boolean DUMPTREE = false;
    protected DTM[] m_dtms = new DTM[DTMFilter.SHOW_DOCUMENT];
    int[] m_dtm_offsets = new int[DTMFilter.SHOW_DOCUMENT];
    protected XMLReaderManager m_readerManager = null;
    protected DefaultHandler m_defaultHandler = new DefaultHandler();
    private ExpandedNameTable m_expandedNameTable = new ExpandedNameTable();

    public synchronized void addDTM(DTM dtm, int id) {
        addDTM(dtm, id, 0);
    }

    public synchronized void addDTM(DTM dtm, int id, int offset) {
        if (id >= 65536) {
            throw new DTMException(XMLMessages.createXMLMessage(XMLErrorResources.ER_NO_DTMIDS_AVAIL, null));
        }
        int oldlen = this.m_dtms.length;
        if (oldlen <= id) {
            int newlen = Math.min(id + DTMFilter.SHOW_DOCUMENT, 65536);
            DTM[] new_m_dtms = new DTM[newlen];
            System.arraycopy(this.m_dtms, 0, new_m_dtms, 0, oldlen);
            this.m_dtms = new_m_dtms;
            int[] new_m_dtm_offsets = new int[newlen];
            System.arraycopy(this.m_dtm_offsets, 0, new_m_dtm_offsets, 0, oldlen);
            this.m_dtm_offsets = new_m_dtm_offsets;
        }
        this.m_dtms[id] = dtm;
        this.m_dtm_offsets[id] = offset;
        dtm.documentRegistration();
    }

    public synchronized int getFirstFreeDTMID() {
        int n = this.m_dtms.length;
        for (int i = 1; i < n; i++) {
            if (this.m_dtms[i] == null) {
                return i;
            }
        }
        return n;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:(1:13)(1:182)|14|(1:16)(1:181)|17|(2:21|22)|23|(1:25)(5:162|163|164|(4:167|168|169|170)|166)|(3:159|160|161)(6:30|31|32|33|34|35)|36|(4:(2:38|(7:40|41|(1:43)(1:148)|44|45|46|(1:(4:(3:107|108|109)|112|113|114)(10:115|(1:117)|118|119|121|122|(3:80|81|82)|85|86|87))(5:49|(3:96|97|98)|(1:(1:53)(2:54|55))|56|(4:(3:62|63|64)|67|68|69)(9:70|(1:72)|73|74|75|(4:77|80|81|82)|85|86|87))))|46|(0)|(0)(0))|150|41|(0)(0)|44|45) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0201, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0202, code lost:
    
        r4 = r1;
        r1 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01aa A[Catch: all -> 0x0201, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0201, blocks: (B:45:0x00fe, B:56:0x0133, B:70:0x015e, B:73:0x0167, B:94:0x0172, B:95:0x017a, B:90:0x017c, B:91:0x0182, B:115:0x01aa, B:126:0x01f0, B:127:0x01f8, B:129:0x01fa, B:130:0x0200, B:122:0x01c3, B:75:0x016a), top: B:44:0x00fe, inners: #3, #18, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0214 A[Catch: all -> 0x0235, TRY_ENTER, TryCatch #13 {, blocks: (B:4:0x0005, B:6:0x0011, B:8:0x0015, B:13:0x002d, B:16:0x0034, B:21:0x003e, B:22:0x004d, B:59:0x013b, B:62:0x0141, B:64:0x0150, B:67:0x0159, B:77:0x01ca, B:80:0x01d0, B:82:0x01df, B:85:0x01e8, B:136:0x0214, B:139:0x021a, B:141:0x0229, B:144:0x0231, B:145:0x0234, B:104:0x0188, B:107:0x018e, B:109:0x019d, B:112:0x01a5), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    @Override // org.apache.xml.dtm.DTMManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized org.apache.xml.dtm.DTM getDTM(javax.xml.transform.Source r19, boolean r20, org.apache.xml.dtm.DTMWSFilter r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xml.dtm.ref.DTMManagerDefault.getDTM(javax.xml.transform.Source, boolean, org.apache.xml.dtm.DTMWSFilter, boolean, boolean):org.apache.xml.dtm.DTM");
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized int getDTMHandleFromNode(Node node) {
        int handle;
        int handle2;
        try {
            if (node == null) {
                throw new IllegalArgumentException(XMLMessages.createXMLMessage(XMLErrorResources.ER_NODE_NON_NULL, null));
            }
            if (node instanceof DTMNodeProxy) {
                return ((DTMNodeProxy) node).getDTMNodeNumber();
            }
            int max = this.m_dtms.length;
            for (int i = 0; i < max; i++) {
                DTM thisDTM = this.m_dtms[i];
                if (thisDTM != null && (thisDTM instanceof DOM2DTM) && (handle2 = ((DOM2DTM) thisDTM).getHandleOfNode(node)) != -1) {
                    return handle2;
                }
            }
            Node root = node;
            for (Node p = root.getNodeType() == 2 ? ((Attr) root).getOwnerElement() : root.getParentNode(); p != null; p = p.getParentNode()) {
                root = p;
            }
            DOM2DTM dtm = (DOM2DTM) getDTM(new DOMSource(root), false, null, true, true);
            if (node instanceof DOM2DTMdefaultNamespaceDeclarationNode) {
                int handle3 = dtm.getHandleOfNode(((Attr) node).getOwnerElement());
                handle = dtm.getAttributeNode(handle3, node.getNamespaceURI(), node.getLocalName());
            } else {
                handle = dtm.getHandleOfNode(node);
            }
            if (-1 != handle) {
                return handle;
            }
            throw new RuntimeException(XMLMessages.createXMLMessage(XMLErrorResources.ER_COULD_NOT_RESOLVE_NODE, null));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized XMLReader getXMLReader(Source inputSource) {
        XMLReader reader;
        try {
            reader = inputSource instanceof SAXSource ? ((SAXSource) inputSource).getXMLReader() : null;
            if (reader == null) {
                if (this.m_readerManager == null) {
                    this.m_readerManager = XMLReaderManager.getInstance();
                }
                reader = this.m_readerManager.getXMLReader();
            }
        } catch (SAXException se) {
            throw new DTMException(se.getMessage(), se);
        }
        return reader;
    }

    public synchronized void releaseXMLReader(XMLReader reader) {
        if (this.m_readerManager != null) {
            this.m_readerManager.releaseXMLReader(reader);
        }
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTM getDTM(int nodeHandle) {
        try {
        } catch (ArrayIndexOutOfBoundsException e) {
            if (nodeHandle == -1) {
                return null;
            }
            throw e;
        }
        return this.m_dtms[nodeHandle >>> 16];
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized int getDTMIdentity(DTM dtm) {
        if (dtm instanceof DTMDefaultBase) {
            DTMDefaultBase dtmdb = (DTMDefaultBase) dtm;
            if (dtmdb.getManager() != this) {
                return -1;
            }
            return dtmdb.getDTMIDs().elementAt(0);
        }
        int n = this.m_dtms.length;
        for (int i = 0; i < n; i++) {
            DTM tdtm = this.m_dtms[i];
            if (tdtm == dtm && this.m_dtm_offsets[i] == 0) {
                return i << 16;
            }
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized boolean release(DTM dtm, boolean shouldHardDelete) {
        if (dtm instanceof SAX2DTM) {
            ((SAX2DTM) dtm).clearCoRoutine();
        }
        if (dtm instanceof DTMDefaultBase) {
            SuballocatedIntVector ids = ((DTMDefaultBase) dtm).getDTMIDs();
            for (int i = ids.size() - 1; i >= 0; i--) {
                this.m_dtms[ids.elementAt(i) >>> 16] = null;
            }
        } else {
            int i2 = getDTMIdentity(dtm);
            if (i2 >= 0) {
                this.m_dtms[i2 >>> 16] = null;
            }
        }
        dtm.documentRelease();
        return true;
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTM createDocumentFragment() {
        Node df;
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();
            df = doc.createDocumentFragment();
        } catch (Exception e) {
            throw new DTMException(e);
        }
        return getDTM(new DOMSource(df), true, null, false, false);
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTMIterator createDTMIterator(int whatToShow, DTMFilter filter, boolean entityReferenceExpansion) {
        return null;
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTMIterator createDTMIterator(String xpathString, PrefixResolver presolver) {
        return null;
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTMIterator createDTMIterator(int node) {
        return null;
    }

    @Override // org.apache.xml.dtm.DTMManager
    public synchronized DTMIterator createDTMIterator(Object xpathCompiler, int pos) {
        return null;
    }

    public ExpandedNameTable getExpandedNameTable(DTM dtm) {
        return this.m_expandedNameTable;
    }
}
