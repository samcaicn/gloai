package org.apache.xpath.axes;

import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xpath.XPathContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ReverseAxesWalker extends AxesWalker {
    static final long serialVersionUID = 2847007647832768941L;
    protected DTMAxisIterator m_iterator;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReverseAxesWalker(LocPathIterator locPathIterator, int axis) {
        super(locPathIterator, axis);
    }

    @Override // org.apache.xpath.axes.AxesWalker
    public void setRoot(int root) {
        super.setRoot(root);
        this.m_iterator = getDTM(root).getAxisIterator(this.m_axis);
        this.m_iterator.setStartNode(root);
    }

    @Override // org.apache.xpath.axes.AxesWalker
    public void detach() {
        this.m_iterator = null;
        super.detach();
    }

    @Override // org.apache.xpath.axes.AxesWalker
    protected int getNextNode() {
        if (this.m_foundLast) {
            return -1;
        }
        int next = this.m_iterator.next();
        if (this.m_isFresh) {
            this.m_isFresh = false;
        }
        if (-1 == next) {
            this.m_foundLast = true;
        }
        return next;
    }

    @Override // org.apache.xpath.axes.PredicatedNodeTest
    public boolean isReverseAxes() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xpath.axes.PredicatedNodeTest
    public int getProximityPosition(int predicateIndex) {
        if (predicateIndex < 0) {
            return -1;
        }
        int count = this.m_proximityPositions[predicateIndex];
        if (count <= 0) {
            AxesWalker savedWalker = wi().getLastUsedWalker();
            try {
                ReverseAxesWalker clone = (ReverseAxesWalker) clone();
                clone.setRoot(getRoot());
                clone.setPredicateCount(predicateIndex);
                clone.setPrevWalker(null);
                clone.setNextWalker(null);
                wi().setLastUsedWalker(clone);
                count++;
                while (-1 != clone.nextNode()) {
                    count++;
                }
                this.m_proximityPositions[predicateIndex] = count;
            } catch (CloneNotSupportedException e) {
            } catch (Throwable th) {
                wi().setLastUsedWalker(savedWalker);
                throw th;
            }
            wi().setLastUsedWalker(savedWalker);
        }
        return count;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xpath.axes.PredicatedNodeTest
    public void countProximityPosition(int i) {
        if (i < this.m_proximityPositions.length) {
            this.m_proximityPositions[i] = r0[i] - 1;
        }
    }

    @Override // org.apache.xpath.axes.AxesWalker, org.apache.xpath.axes.PredicatedNodeTest, org.apache.xpath.axes.SubContextList
    public int getLastPos(XPathContext xctxt) {
        int count = 0;
        AxesWalker savedWalker = wi().getLastUsedWalker();
        try {
            ReverseAxesWalker clone = (ReverseAxesWalker) clone();
            clone.setRoot(getRoot());
            clone.setPredicateCount(this.m_predicateIndex);
            clone.setPrevWalker(null);
            clone.setNextWalker(null);
            wi().setLastUsedWalker(clone);
            while (-1 != clone.nextNode()) {
                count++;
            }
        } catch (CloneNotSupportedException e) {
        } catch (Throwable th) {
            wi().setLastUsedWalker(savedWalker);
            throw th;
        }
        wi().setLastUsedWalker(savedWalker);
        return count;
    }

    @Override // org.apache.xpath.axes.AxesWalker
    public boolean isDocOrdered() {
        return false;
    }
}
