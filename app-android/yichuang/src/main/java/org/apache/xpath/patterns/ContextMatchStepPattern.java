package org.apache.xpath.patterns;

import javax.xml.transform.TransformerException;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMAxisTraverser;
import org.apache.xpath.XPathContext;
import org.apache.xpath.axes.WalkerFactory;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class ContextMatchStepPattern extends StepPattern {
    static final long serialVersionUID = -1888092779313211942L;

    public ContextMatchStepPattern(int axis, int paxis) {
        super(-1, axis, paxis);
    }

    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest, org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        if (xctxt.getIteratorRoot() == xctxt.getCurrentNode()) {
            return getStaticScore();
        }
        return SCORE_NONE;
    }

    public XObject executeRelativePathPattern(XPathContext xctxt, StepPattern prevStep) throws TransformerException {
        XObject score = NodeTest.SCORE_NONE;
        int context = xctxt.getCurrentNode();
        DTM dtm = xctxt.getDTM(context);
        if (dtm == null) {
            return score;
        }
        xctxt.getCurrentNode();
        int axis = this.m_axis;
        boolean needToTraverseAttrs = WalkerFactory.isDownwardAxisOfMany(axis);
        int i = 2;
        short s = 1;
        boolean iterRootIsAttr = dtm.getNodeType(xctxt.getIteratorRoot()) == 2;
        if (11 == axis && iterRootIsAttr) {
            axis = 15;
        }
        DTMAxisTraverser traverser = dtm.getAxisTraverser(axis);
        int relative = traverser.first(context);
        XObject score2 = score;
        while (true) {
            int i2 = -1;
            if (-1 == relative) {
                return score2;
            }
            try {
                xctxt.pushCurrentNode(relative);
                score2 = execute(xctxt);
                if (score2 != NodeTest.SCORE_NONE) {
                    if (executePredicates(xctxt, dtm, context)) {
                        return score2;
                    }
                    score2 = NodeTest.SCORE_NONE;
                }
                if (needToTraverseAttrs && iterRootIsAttr && s == dtm.getNodeType(relative)) {
                    int xaxis = 2;
                    int i3 = 0;
                    while (i3 < i) {
                        DTMAxisTraverser atraverser = dtm.getAxisTraverser(xaxis);
                        int arelative = atraverser.first(relative);
                        while (i2 != arelative) {
                            xctxt.pushCurrentNode(arelative);
                            score2 = execute(xctxt);
                            if (score2 != NodeTest.SCORE_NONE && score2 != NodeTest.SCORE_NONE) {
                                xctxt.popCurrentNode();
                                return score2;
                            }
                            xctxt.popCurrentNode();
                            arelative = atraverser.next(relative, arelative);
                            i2 = -1;
                        }
                        xaxis = 9;
                        i3++;
                        i2 = -1;
                        i = 2;
                    }
                }
                xctxt.popCurrentNode();
                relative = traverser.next(context, relative);
                i = 2;
                s = 1;
            } catch (Throwable th) {
                throw th;
            } finally {
                xctxt.popCurrentNode();
            }
        }
    }
}
