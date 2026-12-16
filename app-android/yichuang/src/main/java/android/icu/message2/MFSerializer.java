package android.icu.message2;

import android.icu.impl.PatternTokenizer;
import android.icu.message2.MFDataModel;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public class MFSerializer {
    private static final Pattern RE_NUMBER_LITERAL = Pattern.compile("^-?(0|[1-9][0-9]*)(\\.[0-9]+)?([eE][+\\-]?[0-9]+)?$");
    private boolean shouldDoubleQuotePattern = false;
    private boolean needSpace = false;
    private final StringBuilder result = new StringBuilder();

    @Deprecated
    public static String dataModelToString(MFDataModel.Message message) {
        return new MFSerializer().messageToString(message);
    }

    private String messageToString(MFDataModel.Message message) {
        if (message instanceof MFDataModel.PatternMessage) {
            patternMessageToString((MFDataModel.PatternMessage) message);
        } else if (message instanceof MFDataModel.SelectMessage) {
            selectMessageToString((MFDataModel.SelectMessage) message);
        } else {
            errorType("Message", message);
        }
        return this.result.toString();
    }

    private void selectMessageToString(MFDataModel.SelectMessage message) {
        declarationsToString(message.declarations);
        this.shouldDoubleQuotePattern = true;
        addSpaceIfNeeded();
        this.result.append(".match");
        for (MFDataModel.Expression selector : message.selectors) {
            this.result.append(' ');
            expressionToString(selector);
        }
        for (MFDataModel.Variant variant : message.variants) {
            variantToString(variant);
        }
    }

    private void patternMessageToString(MFDataModel.PatternMessage message) {
        declarationsToString(message.declarations);
        patternToString(message.pattern);
    }

    private void patternToString(MFDataModel.Pattern pattern) {
        addSpaceIfNeeded();
        if (this.shouldDoubleQuotePattern) {
            this.result.append("{{");
        }
        for (MFDataModel.PatternPart part : pattern.parts) {
            if (part instanceof MFDataModel.StringPart) {
                stringPartToString((MFDataModel.StringPart) part);
            } else {
                expressionToString((MFDataModel.Expression) part);
            }
        }
        if (this.shouldDoubleQuotePattern) {
            this.result.append("}}");
        }
    }

    private void expressionToString(MFDataModel.Expression expression) {
        if (expression == null) {
            return;
        }
        if (expression instanceof MFDataModel.LiteralExpression) {
            literalExpressionToString((MFDataModel.LiteralExpression) expression);
            return;
        }
        if (expression instanceof MFDataModel.VariableExpression) {
            variableExpressionToString((MFDataModel.VariableExpression) expression);
            return;
        }
        if (expression instanceof MFDataModel.FunctionExpression) {
            functionExpressionToString((MFDataModel.FunctionExpression) expression);
            return;
        }
        if (expression instanceof MFDataModel.Markup) {
            markupToString((MFDataModel.Markup) expression);
        } else if (expression instanceof MFDataModel.UnsupportedExpression) {
            unsupportedExpressionToString((MFDataModel.UnsupportedExpression) expression);
        } else {
            errorType("Expression", expression);
        }
    }

    private void unsupportedExpressionToString(MFDataModel.UnsupportedExpression ue) {
        this.result.append('{');
        annotationToString(ue.annotation);
        attributesToString(ue.attributes);
        this.result.append('}');
    }

    private void markupToString(MFDataModel.Markup markup) {
        this.result.append('{');
        if (markup.kind == MFDataModel.Markup.Kind.CLOSE) {
            this.result.append('/');
        } else {
            this.result.append('#');
        }
        this.result.append(markup.name);
        optionsToString(markup.options);
        attributesToString(markup.attributes);
        if (markup.kind == MFDataModel.Markup.Kind.STANDALONE) {
            this.result.append('/');
        }
        this.result.append('}');
    }

    private void optionsToString(Map<String, MFDataModel.Option> options) {
        for (MFDataModel.Option option : options.values()) {
            this.result.append(' ');
            this.result.append(option.name);
            this.result.append('=');
            literalOrVariableRefToString(option.value);
        }
    }

    private void functionExpressionToString(MFDataModel.FunctionExpression fe) {
        this.result.append('{');
        annotationToString(fe.annotation);
        attributesToString(fe.attributes);
        this.result.append('}');
    }

    private void attributesToString(List<MFDataModel.Attribute> attributes) {
        if (attributes == null) {
            return;
        }
        for (MFDataModel.Attribute attribute : attributes) {
            this.result.append(" @");
            this.result.append(attribute.name);
            if (attribute.value != null) {
                this.result.append('=');
                literalOrVariableRefToString(attribute.value);
            }
        }
    }

    private void annotationToString(MFDataModel.Annotation annotation) {
        if (annotation == null) {
            return;
        }
        if (annotation instanceof MFDataModel.FunctionAnnotation) {
            addSpaceIfNeeded();
            this.result.append(":");
            this.result.append(((MFDataModel.FunctionAnnotation) annotation).name);
            optionsToString(((MFDataModel.FunctionAnnotation) annotation).options);
            return;
        }
        if (annotation instanceof MFDataModel.UnsupportedAnnotation) {
            addSpaceIfNeeded();
            String value = ((MFDataModel.UnsupportedAnnotation) annotation).source;
            for (int i = 0; i < value.length(); i++) {
                char c = value.charAt(i);
                if (c == '\\' || c == '{' || c == '}') {
                    this.result.append(PatternTokenizer.BACK_SLASH);
                }
                this.result.append(c);
            }
            return;
        }
        errorType("Annotation", annotation);
    }

    private void variableExpressionToString(MFDataModel.VariableExpression ve) {
        if (ve == null) {
            return;
        }
        this.result.append('{');
        literalOrVariableRefToString(ve.arg);
        this.needSpace = true;
        annotationToString(ve.annotation);
        attributesToString(ve.attributes);
        this.result.append('}');
        this.needSpace = false;
    }

    private void literalOrVariableRefToString(MFDataModel.LiteralOrVariableRef literalOrVarRef) {
        if (literalOrVarRef instanceof MFDataModel.Literal) {
            literalToString((MFDataModel.Literal) literalOrVarRef);
        } else if (literalOrVarRef instanceof MFDataModel.VariableRef) {
            this.result.append("$" + ((MFDataModel.VariableRef) literalOrVarRef).name);
        } else {
            errorType("LiteralOrVariableRef", literalOrVarRef);
        }
    }

    private void literalToString(MFDataModel.Literal literal) {
        String value = literal.value;
        Matcher matcher = RE_NUMBER_LITERAL.matcher(value);
        if (matcher.find()) {
            this.result.append(value);
            return;
        }
        StringBuilder literalBuffer = new StringBuilder();
        boolean wasName = true;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '\\' || c == '|') {
                literalBuffer.append(PatternTokenizer.BACK_SLASH);
            }
            literalBuffer.append(c);
            if (i == 0 && !StringUtils.isNameStart(c)) {
                wasName = false;
            } else if (!StringUtils.isNameChar(c)) {
                wasName = false;
            }
        }
        if (wasName && literalBuffer.length() != 0) {
            this.result.append((CharSequence) literalBuffer);
            return;
        }
        this.result.append('|');
        this.result.append((CharSequence) literalBuffer);
        this.result.append('|');
    }

    private void literalExpressionToString(MFDataModel.LiteralExpression le) {
        this.result.append('{');
        literalOrVariableRefToString(le.arg);
        this.needSpace = true;
        annotationToString(le.annotation);
        attributesToString(le.attributes);
        this.result.append('}');
    }

    private void stringPartToString(MFDataModel.StringPart part) {
        if (part.value.startsWith(".") && !this.shouldDoubleQuotePattern) {
            this.shouldDoubleQuotePattern = true;
            this.result.append("{{");
        }
        for (int i = 0; i < part.value.length(); i++) {
            char c = part.value.charAt(i);
            if (c == '\\' || c == '{' || c == '}') {
                this.result.append(PatternTokenizer.BACK_SLASH);
            }
            this.result.append(c);
        }
    }

    private void declarationsToString(List<MFDataModel.Declaration> declarations) {
        if (declarations == null || declarations.isEmpty()) {
            return;
        }
        this.shouldDoubleQuotePattern = true;
        for (MFDataModel.Declaration declaration : declarations) {
            if (declaration instanceof MFDataModel.LocalDeclaration) {
                localDeclarationToString((MFDataModel.LocalDeclaration) declaration);
            } else if (declaration instanceof MFDataModel.InputDeclaration) {
                inputDeclarationToString((MFDataModel.InputDeclaration) declaration);
            } else if (declaration instanceof MFDataModel.UnsupportedStatement) {
                unsupportedStatementToString((MFDataModel.UnsupportedStatement) declaration);
            } else {
                errorType("Declaration", declaration);
            }
        }
    }

    private void unsupportedStatementToString(MFDataModel.UnsupportedStatement declaration) {
        addSpaceIfNeeded();
        this.result.append('.');
        this.result.append(declaration.keyword);
        if (!declaration.body.isEmpty()) {
            this.result.append(' ');
        }
        this.result.append('|');
        this.result.append(declaration.body);
        this.result.append('|');
        this.needSpace = true;
        for (MFDataModel.Expression expression : declaration.expressions) {
            addSpaceIfNeeded();
            expressionToString(expression);
            this.needSpace = true;
        }
    }

    private void inputDeclarationToString(MFDataModel.InputDeclaration declaration) {
        addSpaceIfNeeded();
        this.result.append(".input ");
        variableExpressionToString(declaration.value);
        this.needSpace = true;
    }

    private void localDeclarationToString(MFDataModel.LocalDeclaration declaration) {
        addSpaceIfNeeded();
        this.result.append(".local $");
        this.result.append(declaration.name);
        this.result.append(" = ");
        expressionToString(declaration.value);
        this.needSpace = true;
    }

    private void variantToString(MFDataModel.Variant variant) {
        for (MFDataModel.LiteralOrCatchallKey key : variant.keys) {
            this.result.append(' ');
            if (key instanceof MFDataModel.CatchallKey) {
                this.result.append('*');
            } else {
                literalToString((MFDataModel.Literal) key);
            }
        }
        this.result.append(' ');
        patternToString(variant.value);
    }

    private void addSpaceIfNeeded() {
        if (this.needSpace) {
            this.result.append(' ');
            this.needSpace = false;
        }
    }

    private void errorType(String expectedType, Object obj) {
        error("Unexpected '" + expectedType + "' type: ", obj);
    }

    private void error(String text, Object obj) {
        error(text + obj.getClass().getName());
    }

    private void error(String text) {
        throw new RuntimeException(text);
    }
}
