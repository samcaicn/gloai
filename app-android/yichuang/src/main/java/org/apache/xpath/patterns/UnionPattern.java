package org.apache.xpath.patterns;

import java.util.Vector;
import javax.xml.transform.TransformerException;
import org.apache.xpath.Expression;
import org.apache.xpath.ExpressionOwner;
import org.apache.xpath.XPathContext;
import org.apache.xpath.XPathVisitor;
import org.apache.xpath.objects.XObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
public class UnionPattern extends Expression {
    static final long serialVersionUID = -6670449967116905820L;
    private StepPattern[] m_patterns;

    @Override // org.apache.xpath.Expression
    public void fixupVariables(Vector vars, int globalsSize) {
        for (int i = 0; i < this.m_patterns.length; i++) {
            this.m_patterns[i].fixupVariables(vars, globalsSize);
        }
    }

    @Override // org.apache.xpath.Expression
    public boolean canTraverseOutsideSubtree() {
        if (this.m_patterns != null) {
            int n = this.m_patterns.length;
            for (int i = 0; i < n; i++) {
                if (this.m_patterns[i].canTraverseOutsideSubtree()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public void setPatterns(StepPattern[] patterns) {
        this.m_patterns = patterns;
        if (patterns != null) {
            for (StepPattern stepPattern : patterns) {
                stepPattern.exprSetParent(this);
            }
        }
    }

    public StepPattern[] getPatterns() {
        return this.m_patterns;
    }

    @Override // org.apache.xpath.Expression
    public XObject execute(XPathContext xctxt) throws TransformerException {
        XObject bestScore = null;
        int n = this.m_patterns.length;
        for (int i = 0; i < n; i++) {
            XObject score = this.m_patterns[i].execute(xctxt);
            if (score != NodeTest.SCORE_NONE) {
                if (bestScore == null) {
                    bestScore = score;
                } else if (score.num() > bestScore.num()) {
                    bestScore = score;
                }
            }
        }
        if (bestScore == null) {
            XObject bestScore2 = NodeTest.SCORE_NONE;
            return bestScore2;
        }
        return bestScore;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_38_039.dex */
    class UnionPathPartOwner implements ExpressionOwner {
        int m_index;

        UnionPathPartOwner(int index) {
            this.m_index = index;
        }

        @Override // org.apache.xpath.ExpressionOwner
        public Expression getExpression() {
            return UnionPattern.this.m_patterns[this.m_index];
        }

        @Override // org.apache.xpath.ExpressionOwner
        public void setExpression(Expression exp) {
            exp.exprSetParent(UnionPattern.this);
            UnionPattern.this.m_patterns[this.m_index] = (StepPattern) exp;
        }
    }

    @Override // org.apache.xpath.XPathVisitable
    public void callVisitors(ExpressionOwner owner, XPathVisitor visitor) {
        visitor.visitUnionPattern(owner, this);
        if (this.m_patterns != null) {
            int n = this.m_patterns.length;
            for (int i = 0; i < n; i++) {
                this.m_patterns[i].callVisitors(new UnionPathPartOwner(i), visitor);
            }
        }
    }

    @Override // org.apache.xpath.Expression
    public boolean deepEquals(Expression expr) {
        if (!isSameClass(expr)) {
            return false;
        }
        UnionPattern up = (UnionPattern) expr;
        if (this.m_patterns == null) {
            return up.m_patterns == null;
        }
        int n = this.m_patterns.length;
        if (up.m_patterns == null || up.m_patterns.length != n) {
            return false;
        }
        for (int i = 0; i < n; i++) {
            if (!this.m_patterns[i].deepEquals(up.m_patterns[i])) {
                return false;
            }
        }
        return true;
    }
}
