package org.apache.xpath.patterns;

import java.util.Vector;
import org.apache.xpath.Expression;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathVisitor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class FunctionPattern extends StepPattern {
    static final long serialVersionUID = -5426793413091209944L;
    Expression m_functionExpr;

    public FunctionPattern(Expression expr, int axis, int predaxis) {
        super(0, null, null, axis, predaxis);
        this.m_functionExpr = expr;
    }

    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest
    public final void calcScore() {
        this.m_score = SCORE_OTHER;
        if (this.m_targetString == null) {
            calcTargetString();
        }
    }

    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest, org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        super.fixupVariables(vars, globalsSize);
        this.m_functionExpr.fixupVariables(vars, globalsSize);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0017, code lost:
    
        r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        r0.detach();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (r0 != null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r2 = r0.nextNode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((-1) == r2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r2 != r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r1 != org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER) goto L16;
     */
    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest, org.apache.xpath.Expression
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xpath.objects.XObject execute(org.apache.xpath.XPathContext r6, int r7) throws javax.xml.transform.TransformerException {
        /*
            r5 = this;
            org.apache.xpath.Expression r0 = r5.m_functionExpr
            org.apache.xml.dtm.DTMIterator r0 = r0.asIterator(r6, r7)
            org.apache.xpath.objects.XNumber r1 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
            if (r0 == 0) goto L20
        La:
            int r2 = r0.nextNode()
            r3 = r2
            r4 = -1
            if (r4 == r2) goto L20
            if (r3 != r7) goto L17
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            goto L19
        L17:
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
        L19:
            r1 = r2
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            if (r1 != r2) goto La
            r7 = r3
        L20:
            r0.detach()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.patterns.FunctionPattern.execute(org.apache.xpath.XPathContext, int):org.apache.xpath.objects.XObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        r0.detach();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0017, code lost:
    
        r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (r0 != null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r2 = r0.nextNode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
    
        if ((-1) == r2) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r2 != r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r1 != org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER) goto L16;
     */
    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest, org.apache.xpath.Expression
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xpath.objects.XObject execute(org.apache.xpath.XPathContext r6, int r7, org.apache.xml.dtm.DTM r8, int r9) throws javax.xml.transform.TransformerException {
        /*
            r5 = this;
            org.apache.xpath.Expression r0 = r5.m_functionExpr
            org.apache.xml.dtm.DTMIterator r0 = r0.asIterator(r6, r7)
            org.apache.xpath.objects.XNumber r1 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
            if (r0 == 0) goto L23
        La:
            int r2 = r0.nextNode()
            r3 = r2
            r4 = -1
            if (r4 == r2) goto L20
            if (r3 != r7) goto L17
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            goto L19
        L17:
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
        L19:
            r1 = r2
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            if (r1 != r2) goto La
            r7 = r3
        L20:
            r0.detach()
        L23:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.patterns.FunctionPattern.execute(org.apache.xpath.XPathContext, int, org.apache.xml.dtm.DTM, int):org.apache.xpath.objects.XObject");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        r1.detach();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001b, code lost:
    
        r3 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x000c, code lost:
    
        if (r1 != null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000e, code lost:
    
        r3 = r1.nextNode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if ((-1) == r3) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0016, code lost:
    
        if (r3 != r0) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        r3 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if (r2 != org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER) goto L16;
     */
    @Override // org.apache.xpath.patterns.StepPattern, org.apache.xpath.patterns.NodeTest, org.apache.xpath.Expression
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.apache.xpath.objects.XObject execute(org.apache.xpath.XPathContext r7) throws javax.xml.transform.TransformerException {
        /*
            r6 = this;
            int r0 = r7.getCurrentNode()
            org.apache.xpath.Expression r1 = r6.m_functionExpr
            org.apache.xml.dtm.DTMIterator r1 = r1.asIterator(r7, r0)
            org.apache.xpath.objects.XNumber r2 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
            if (r1 == 0) goto L27
        Le:
            int r3 = r1.nextNode()
            r4 = r3
            r5 = -1
            if (r5 == r3) goto L24
            if (r4 != r0) goto L1b
            org.apache.xpath.objects.XNumber r3 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            goto L1d
        L1b:
            org.apache.xpath.objects.XNumber r3 = org.apache.xpath.patterns.FunctionPattern.SCORE_NONE
        L1d:
            r2 = r3
            org.apache.xpath.objects.XNumber r3 = org.apache.xpath.patterns.FunctionPattern.SCORE_OTHER
            if (r2 != r3) goto Le
            r0 = r4
        L24:
            r1.detach()
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.xpath.patterns.FunctionPattern.execute(org.apache.xpath.XPathContext):org.apache.xpath.objects.XObject");
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    class FunctionOwner implements ExpressionOwner {
        FunctionOwner() {
        }

        @Override // org.apache.xpath.ExpressionOwner
        public Expression getExpression() {
            return FunctionPattern.this.m_functionExpr;
        }

        @Override // org.apache.xpath.ExpressionOwner
        public void setExpression(Expression exp) {
            exp.exprSetParent(FunctionPattern.this);
            FunctionPattern.this.m_functionExpr = exp;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.xpath.patterns.StepPattern
    public void callSubtreeVisitors(XPathVisitor visitor) {
        this.m_functionExpr.callVisitors(new FunctionOwner(), visitor);
        super.callSubtreeVisitors(visitor);
    }
}
