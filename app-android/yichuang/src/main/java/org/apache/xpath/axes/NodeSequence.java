package org.apache.xpath.axes;

import java.util.Vector;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xml.dtm.DTMManager;
import org.apache.xml.utils.NodeVector;
import org.apache.xpath.NodeSetDTM;
import org.apache.xpath.XPathContext;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class NodeSequence extends XObject implements DTMIterator, Cloneable, PathComponent {
    static final long serialVersionUID = 3866261934726581044L;
    private IteratorCache m_cache;
    protected DTMManager m_dtmMgr;
    protected DTMIterator m_iter;
    protected int m_last;
    protected int m_next;

    /* JADX INFO: Access modifiers changed from: protected */
    public NodeVector getVector() {
        if (this.m_cache == null) {
            return null;
        }
        NodeVector nv = this.m_cache.getVector();
        return nv;
    }

    private IteratorCache getCache() {
        return this.m_cache;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void SetVector(NodeVector v) {
        setObject(v);
    }

    public boolean hasCache() {
        NodeVector nv = getVector();
        return nv != null;
    }

    private boolean cacheComplete() {
        if (this.m_cache != null) {
            boolean complete = this.m_cache.isComplete();
            return complete;
        }
        return false;
    }

    private void markCacheComplete() {
        NodeVector nv = getVector();
        if (nv != null) {
            this.m_cache.setCacheComplete(true);
        }
    }

    public final void setIter(DTMIterator iter) {
        this.m_iter = iter;
    }

    public final DTMIterator getContainedIter() {
        return this.m_iter;
    }

    private NodeSequence(DTMIterator iter, int context, XPathContext xctxt, boolean shouldCacheNodes) {
        this.m_last = -1;
        this.m_next = 0;
        setIter(iter);
        setRoot(context, xctxt);
        setShouldCacheNodes(shouldCacheNodes);
    }

    public NodeSequence(Object nodeVector) {
        super(nodeVector);
        this.m_last = -1;
        this.m_next = 0;
        if (nodeVector instanceof NodeVector) {
            SetVector((NodeVector) nodeVector);
        }
        if (nodeVector != null) {
            assertion(nodeVector instanceof NodeVector, "Must have a NodeVector as the object for NodeSequence!");
            if (nodeVector instanceof DTMIterator) {
                setIter((DTMIterator) nodeVector);
                this.m_last = ((DTMIterator) nodeVector).getLength();
            }
        }
    }

    private NodeSequence(DTMManager dtmMgr) {
        super(new NodeVector());
        this.m_last = -1;
        this.m_next = 0;
        this.m_last = 0;
        this.m_dtmMgr = dtmMgr;
    }

    public NodeSequence() {
        this.m_last = -1;
        this.m_next = 0;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public DTM getDTM(int nodeHandle) {
        DTMManager mgr = getDTMManager();
        if (mgr != null) {
            return getDTMManager().getDTM(nodeHandle);
        }
        assertion(false, "Can not get a DTM Unless a DTMManager has been set!");
        return null;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public DTMManager getDTMManager() {
        return this.m_dtmMgr;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getRoot() {
        if (this.m_iter != null) {
            return this.m_iter.getRoot();
        }
        return -1;
    }

    public void setRoot(int nodeHandle, Object environment) {
        if (this.m_iter != null) {
            XPathContext xctxt = (XPathContext) environment;
            this.m_dtmMgr = xctxt.getDTMManager();
            this.m_iter.setRoot(nodeHandle, environment);
            if (!this.m_iter.isDocOrdered()) {
                if (!hasCache()) {
                    setShouldCacheNodes(true);
                }
                runTo(-1);
                this.m_next = 0;
                return;
            }
            return;
        }
        assertion(false, "Can not setRoot on a non-iterated NodeSequence!");
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xml.dtm.DTMIterator
    public void reset() {
        this.m_next = 0;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getWhatToShow() {
        if (hasCache()) {
            return -17;
        }
        return this.m_iter.getWhatToShow();
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public boolean getExpandEntityReferences() {
        if (this.m_iter != null) {
            return this.m_iter.getExpandEntityReferences();
        }
        return true;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int nextNode() {
        NodeVector vec = getVector();
        if (vec != null) {
            if (this.m_next < vec.size()) {
                int next = vec.elementAt(this.m_next);
                this.m_next++;
                return next;
            }
            if (cacheComplete() || -1 != this.m_last || this.m_iter == null) {
                this.m_next++;
                return -1;
            }
        }
        if (this.m_iter == null) {
            return -1;
        }
        int next2 = this.m_iter.nextNode();
        if (-1 != next2) {
            if (hasCache()) {
                if (this.m_iter.isDocOrdered()) {
                    getVector().addElement(next2);
                    this.m_next++;
                } else {
                    int insertIndex = addNodeInDocOrder(next2);
                    if (insertIndex >= 0) {
                        this.m_next++;
                    }
                }
            } else {
                this.m_next++;
            }
        } else {
            markCacheComplete();
            this.m_last = this.m_next;
            this.m_next++;
        }
        return next2;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int previousNode() {
        if (hasCache()) {
            if (this.m_next <= 0) {
                return -1;
            }
            this.m_next--;
            return item(this.m_next);
        }
        this.m_iter.previousNode();
        this.m_next = this.m_iter.getCurrentPos();
        return this.m_next;
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xml.dtm.DTMIterator
    public void detach() {
        if (this.m_iter != null) {
            this.m_iter.detach();
        }
        super.detach();
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xml.dtm.DTMIterator
    public void allowDetachToRelease(boolean allowRelease) {
        if (!allowRelease && !hasCache()) {
            setShouldCacheNodes(true);
        }
        if (this.m_iter != null) {
            this.m_iter.allowDetachToRelease(allowRelease);
        }
        super.allowDetachToRelease(allowRelease);
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getCurrentNode() {
        if (hasCache()) {
            int currentIndex = this.m_next - 1;
            NodeVector vec = getVector();
            if (currentIndex < 0 || currentIndex >= vec.size()) {
                return -1;
            }
            return vec.elementAt(currentIndex);
        }
        if (this.m_iter != null) {
            return this.m_iter.getCurrentNode();
        }
        return -1;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public boolean isFresh() {
        return this.m_next == 0;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public void setShouldCacheNodes(boolean b) {
        if (b) {
            if (!hasCache()) {
                SetVector(new NodeVector());
                return;
            }
            return;
        }
        SetVector(null);
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public boolean isMutable() {
        return hasCache();
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getCurrentPos() {
        return this.m_next;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public void runTo(int index) {
        if (-1 == index) {
            int pos = this.m_next;
            do {
            } while (-1 != nextNode());
            this.m_next = pos;
        } else {
            if (this.m_next == index) {
                return;
            }
            if (hasCache() && this.m_next < getVector().size()) {
                this.m_next = index;
                return;
            }
            if (getVector() != null || index >= this.m_next) {
                while (this.m_next < index && -1 != nextNode()) {
                }
                return;
            }
            while (this.m_next >= index && -1 != previousNode()) {
            }
        }
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public void setCurrentPos(int i) {
        runTo(i);
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int item(int index) {
        setCurrentPos(index);
        int n = nextNode();
        this.m_next = index;
        return n;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public void setItem(int node, int index) {
        NodeVector vec = getVector();
        if (vec != null) {
            int oldNode = vec.elementAt(index);
            if (oldNode != node && this.m_cache.useCount() > 1) {
                IteratorCache newCache = new IteratorCache();
                try {
                    NodeVector nv = (NodeVector) vec.clone();
                    newCache.setVector(nv);
                    newCache.setCacheComplete(true);
                    this.m_cache = newCache;
                    vec = nv;
                    super.setObject(nv);
                } catch (CloneNotSupportedException e) {
                    e.printStackTrace();
                    RuntimeException rte = new RuntimeException(e.getMessage());
                    throw rte;
                }
            }
            vec.setElementAt(node, index);
            this.m_last = vec.size();
            return;
        }
        this.m_iter.setItem(node, index);
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getLength() {
        IteratorCache cache = getCache();
        if (cache == null) {
            if (-1 != this.m_last) {
                return this.m_last;
            }
            int length = this.m_iter.getLength();
            this.m_last = length;
            return length;
        }
        if (cache.isComplete()) {
            NodeVector nv = cache.getVector();
            return nv.size();
        }
        if (!(this.m_iter instanceof NodeSetDTM)) {
            if (-1 == this.m_last) {
                int pos = this.m_next;
                runTo(-1);
                this.m_next = pos;
            }
            return this.m_last;
        }
        return this.m_iter.getLength();
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public DTMIterator cloneWithReset() throws CloneNotSupportedException {
        NodeSequence seq = (NodeSequence) super.clone();
        seq.m_next = 0;
        if (this.m_cache != null) {
            this.m_cache.increaseUseCount();
        }
        return seq;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public Object clone() throws CloneNotSupportedException {
        NodeSequence clone = (NodeSequence) super.clone();
        if (this.m_iter != null) {
            clone.m_iter = (DTMIterator) this.m_iter.clone();
        }
        if (this.m_cache != null) {
            this.m_cache.increaseUseCount();
        }
        return clone;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public boolean isDocOrdered() {
        if (this.m_iter != null) {
            return this.m_iter.isDocOrdered();
        }
        return true;
    }

    @Override // org.apache.xml.dtm.DTMIterator
    public int getAxis() {
        if (this.m_iter != null) {
            return this.m_iter.getAxis();
        }
        assertion(false, "Can not getAxis from a non-iterated node sequence!");
        return 0;
    }

    @Override // org.apache.xpath.axes.PathComponent
    public int getAnalysisBits() {
        if (this.m_iter != null && (this.m_iter instanceof PathComponent)) {
            return ((PathComponent) this.m_iter).getAnalysisBits();
        }
        return 0;
    }

    @Override // org.apache.xpath.objects.XObject, org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        super.fixupVariables(vars, globalsSize);
    }

    protected int addNodeInDocOrder(int node) {
        assertion(hasCache(), "addNodeInDocOrder must be done on a mutable sequence!");
        NodeVector vec = getVector();
        int size = vec.size();
        int i = size - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            int child = vec.elementAt(i);
            if (child == node) {
                i = -2;
                break;
            }
            DTM dtm = this.m_dtmMgr.getDTM(node);
            if (!dtm.isNodeAfter(node, child)) {
                break;
            }
            i--;
        }
        if (i == -2) {
            return -1;
        }
        int insertIndex = i + 1;
        vec.insertElementAt(node, insertIndex);
        return insertIndex;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xpath.objects.XObject
    public void setObject(Object obj) {
        if (!(obj instanceof NodeVector)) {
            if (obj instanceof IteratorCache) {
                IteratorCache cache = (IteratorCache) obj;
                this.m_cache = cache;
                this.m_cache.increaseUseCount();
                super.setObject(cache.getVector());
                return;
            }
            super.setObject(obj);
            return;
        }
        super.setObject(obj);
        NodeVector v = (NodeVector) obj;
        if (this.m_cache != null) {
            this.m_cache.setVector(v);
        } else if (v != null) {
            this.m_cache = new IteratorCache();
            this.m_cache.setVector(v);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    public static final class IteratorCache {
        private NodeVector m_vec2 = null;
        private boolean m_isComplete2 = false;
        private int m_useCount2 = 1;

        IteratorCache() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int useCount() {
            return this.m_useCount2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void increaseUseCount() {
            if (this.m_vec2 != null) {
                this.m_useCount2++;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVector(NodeVector nv) {
            this.m_vec2 = nv;
            this.m_useCount2 = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public NodeVector getVector() {
            return this.m_vec2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCacheComplete(boolean b) {
            this.m_isComplete2 = b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isComplete() {
            return this.m_isComplete2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public IteratorCache getIteratorCache() {
        return this.m_cache;
    }
}
